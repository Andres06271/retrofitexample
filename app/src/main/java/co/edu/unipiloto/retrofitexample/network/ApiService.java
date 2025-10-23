package co.edu.unipiloto.retrofitexample.network;

import java.util.List;

import co.edu.unipiloto.retrofitexample.model.Post;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ApiService {

    // GET - obtener lista de posts
    @GET("posts")
    Call<List<Post>> getPosts();

    // POST - crear un nuevo post
    @POST("posts")
    Call<Post> createPost(@Body Post post);
}
