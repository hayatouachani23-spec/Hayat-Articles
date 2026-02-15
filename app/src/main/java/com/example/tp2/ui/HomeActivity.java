package com.example.tp2.ui;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.example.tp2.R;
import com.example.tp2.adapters.ArticleAdapter;
import com.example.tp2.helpers.GsonHelper;
import com.example.tp2.helpers.VolleyHelper;
import com.example.tp2.models.Article;

import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ArticleAdapter adapter;
    private List<Article> articleList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Initialisation RecyclerView
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Initialiser la liste vide
        articleList = new ArrayList<>();
        adapter = new ArticleAdapter(articleList);
        recyclerView.setAdapter(adapter);

        // Charger les données
        loadData();
    }

    private void loadData() {

        String url = "https://jsonplaceholder.typicode.com/posts";

        StringRequest request = new StringRequest(
                Request.Method.GET,
                url,

                // Succès
                response -> {

                    List<Article> articles =
                            GsonHelper.parseJson(response);

                    articleList.clear();
                    articleList.addAll(articles);
                    adapter.notifyDataSetChanged();
                },

                // Erreur
                error -> Toast.makeText(
                        HomeActivity.this,
                        "Erreur réseau",
                        Toast.LENGTH_SHORT
                ).show()
        );

        VolleyHelper.getInstance(this)
                .addToRequestQueue(request);
    }
}
