package com.example.skillswapmvp.screens.explore

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.skillswapmvp.R
import com.example.skillswapmvp.data.models.SkillMatch

class ExploreActivity : AppCompatActivity(), ExploreContract.View {

    private lateinit var presenter: ExploreContract.Presenter
    private lateinit var adapter: SkillMatchAdapter

    private lateinit var etSearch: EditText
    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var tvEmptyState: TextView
    private lateinit var btnAll: Button
    private lateinit var btnTech: Button
    private lateinit var btnCreative: Button
    private lateinit var btnMusic: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_explore)

        // Bind views
        etSearch = findViewById(R.id.etSearch)
        recyclerView = findViewById(R.id.recyclerView)
        progressBar = findViewById(R.id.progressBar)
        tvEmptyState = findViewById(R.id.tvEmptyState)
        btnAll = findViewById(R.id.btnFilterAll)
        btnTech = findViewById(R.id.btnFilterTech)
        btnCreative = findViewById(R.id.btnFilterCreative)
        btnMusic = findViewById(R.id.btnFilterMusic)

        // Set up RecyclerView
        adapter = SkillMatchAdapter(emptyList()) { match ->
            presenter.onRequestSwapClicked(match)
        }
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        // Attach presenter
        presenter = ExplorePresenter(this, ExploreModel())

        // Search listener
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                presenter.onSearchQueryChanged(s.toString())
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        // Category filter listeners
        btnAll.setOnClickListener { presenter.onCategorySelected("All") }
        btnTech.setOnClickListener { presenter.onCategorySelected("Tech") }
        btnCreative.setOnClickListener { presenter.onCategorySelected("Creative") }
        btnMusic.setOnClickListener { presenter.onCategorySelected("Music") }

        // Load initial data
        presenter.loadAllMatches()
    }

    // --- ExploreContract.View implementations ---

    override fun showMatches(matches: List<SkillMatch>) {
        adapter.updateData(matches)
        recyclerView.visibility = View.VISIBLE
    }

    override fun showEmptyState(message: String) {
        tvEmptyState.text = message
        tvEmptyState.visibility = View.VISIBLE
        recyclerView.visibility = View.GONE
    }

    override fun hideEmptyState() {
        tvEmptyState.visibility = View.GONE
    }

    override fun showLoading(isLoading: Boolean) {
        progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
    }

    override fun showRequestSentMessage(userName: String) {
        Toast.makeText(this, "Swap request sent to $userName!", Toast.LENGTH_SHORT).show()
    }

    override fun onDestroy() {
        presenter.detachView()
        super.onDestroy()
    }
}