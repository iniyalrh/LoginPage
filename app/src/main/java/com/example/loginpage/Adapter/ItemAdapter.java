package com.example.loginpage.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.loginpage.DataModel.DataModel;
import com.example.loginpage.R;
import com.example.loginpage.Activity.RegisterActivity;

import org.json.JSONException;

import java.util.List;

public class ItemAdapter extends RecyclerView.Adapter<ItemAdapter.MyViewHolder> {

    private  List<DataModel>users;
    private  OnItemClickListener listener;
    private Context context ;
    public  ItemAdapter(Context context, List<DataModel>users, OnItemClickListener listener ){
        this.users=users;
        this.context=context;
        this.listener = listener;
    }

    public ItemAdapter(List<DataModel> users, RegisterActivity registerActivity) {

    }


    public interface OnItemClickListener {
        void onItemClick(DataModel dataModel,int position) throws JSONException;
    }


    @Override
    public MyViewHolder onCreateViewHolder( ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_register,parent,false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder( MyViewHolder holder, int position) {
        DataModel dataModel = users.get(position);
        try{
            holder.gender.setText(dataModel.getgender());
            holder.email.setText(dataModel.getemail());
            holder.city.setText(dataModel.getcity());
        }catch (Exception e){
            e.printStackTrace();
        }

holder.itemView.setOnClickListener(v -> {
    if(listener !=null) {
        try {
            listener.onItemClick(dataModel, holder.getAdapterPosition());
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }
});

    }

    @Override
    public int getItemCount() {
        return users.size();
    }
    public static class MyViewHolder extends RecyclerView.ViewHolder {
        TextView gender , email, city;

        public MyViewHolder( View itemView) {

            super(itemView);

            gender = itemView.findViewById(R.id.tv_gender);
            email = itemView.findViewById(R.id.tv_email);
            city = itemView.findViewById(R.id.tv_city);


        }
    }
}