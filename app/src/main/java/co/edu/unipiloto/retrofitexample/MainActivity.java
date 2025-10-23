package co.edu.unipiloto.retrofitexample;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.util.List;

import co.edu.unipiloto.retrofitexample.model.Post;
import co.edu.unipiloto.retrofitexample.network.ApiClient;
import co.edu.unipiloto.retrofitexample.network.ApiService;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private TextView tvResult;
    private Button btnGet, btnPost;
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvResult = findViewById(R.id.tvResult);
        btnGet = findViewById(R.id.btnGet);
        btnPost = findViewById(R.id.btnPost);

        apiService = ApiClient.getClient().create(ApiService.class);

        btnGet.setOnClickListener(v -> obtenerPosts());
        btnPost.setOnClickListener(v -> crearPost());
    }

    private void obtenerPosts() {
        Call<List<Post>> call = apiService.getPosts();

        call.enqueue(new Callback<List<Post>>() {
            @Override
            public void onResponse(Call<List<Post>> call, Response<List<Post>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    StringBuilder builder = new StringBuilder();
                    for (Post post : response.body().subList(0, 5)) { // mostramos los primeros 5
                        builder.append("ID: ").append(post.getId())
                                .append("\nTítulo: ").append(post.getTitle())
                                .append("\nContenido: ").append(post.getBody())
                                .append("\n\n");
                    }
                    tvResult.setText(builder.toString());
                }
            }

            @Override
            public void onFailure(Call<List<Post>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void crearPost() {
        Post nuevoPost = new Post();
        nuevoPost.setUserId(1);
        nuevoPost.setTitle("Envío creado desde Android");
        nuevoPost.setBody("Este es un post enviado mediante Retrofit desde la app.");

        Call<Post> call = apiService.createPost(nuevoPost);

        call.enqueue(new Callback<Post>() {
            @Override
            public void onResponse(Call<Post> call, Response<Post> response) {
                if (response.isSuccessful()) {
                    Post p = response.body();
                    tvResult.setText("Post creado exitosamente:\n\nTítulo: " + p.getTitle() + "\nContenido: " + p.getBody());
                }
            }

            @Override
            public void onFailure(Call<Post> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Error al enviar: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
