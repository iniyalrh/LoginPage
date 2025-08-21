package com.example.loginpage.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.loginpage.Adapter.ItemAdapter;
import com.example.loginpage.DataModel.DataModel;
import com.example.loginpage.R;
import com.example.loginpage.api.ApiCall;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.ResponseBody;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RegisterActivity extends AppCompatActivity {
    ItemAdapter.OnItemClickListener listener;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_register);

        getUsers();
    }

    public void getUsers(){

                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                builder.writeTimeout(2, TimeUnit.MINUTES)
                        .connectTimeout(2, TimeUnit.MINUTES)
                        .readTimeout(2, TimeUnit.MINUTES);

//        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
                HttpLoggingInterceptor interceptor = new HttpLoggingInterceptor();
                interceptor.setLevel(HttpLoggingInterceptor.Level.HEADERS);
                interceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
                builder.addInterceptor(interceptor);
//        }

                OkHttpClient okHttpClient = builder.build();

        String BASE_URL = "https://randomuser.me/";
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .client(okHttpClient)
                .build();

        ApiCall apiClient = retrofit.create(ApiCall.class);
        Call<ResponseBody> call = apiClient.getUsers("25");

        call.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse( Call<ResponseBody> call,  Response<ResponseBody> response) {
                try {

                    String res = response.body().string();

                    if (!res.isEmpty()) {

                        JSONObject responseObject = new JSONObject(res);
                        JSONArray jsonArray = responseObject.getJSONArray("results");
                        List<DataModel> users = new ArrayList<>();

                        if (jsonArray.length() > 0) {
                            for (int i = 0; i < jsonArray.length(); i++) {
                              JSONObject jsonObject = jsonArray.getJSONObject(i);

                                DataModel dataModel = new DataModel();
                                dataModel.setgender(jsonObject.getString("gender"));
                                dataModel.setemail(jsonObject.getString("email"));
                                dataModel.setcity(jsonObject.getString("phone"));
                                users.add(dataModel);
                            }
                        }
                        RecyclerView recyclerView = findViewById(R.id.rv_device_list);
                        ItemAdapter adapter;
                        adapter = new ItemAdapter(RegisterActivity.this,users, (position, task) ->{
                            Intent intent = new Intent(RegisterActivity.this,  ReportActivity.class);
                            startActivity(intent);
                        } );
                        RecyclerView.LayoutManager mLayoutManager = new LinearLayoutManager(RegisterActivity.this, RecyclerView.VERTICAL, false);
                        recyclerView.setLayoutManager(mLayoutManager);
                        recyclerView.setAdapter(adapter);

                    }

                } catch (Exception e) {
                    e.printStackTrace();
                    Log.d(this.toString(),"Error: $e.printStackTrace()");

                }
            }



            @Override
            public void onFailure(Call<ResponseBody> call,  Throwable t) {
             //   ProgressDialog.cancel();

                t.printStackTrace();
            }
        });
            }


}

