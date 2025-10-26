package com.example.listakrajow;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class countryAdapter extends RecyclerView.Adapter<countryAdapter.coutnryViewHolder> {
    private List<Lista_krajow> countryList;

    public countryAdapter(List<Lista_krajow> countryList){
        this.countryList = countryList;
    }

    @NonNull
    @Override
    public coutnryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_list_item_country, parent, false);
        return new coutnryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull coutnryViewHolder holder, int position){
        Lista_krajow currentCountry = countryList.get(position);
        holder.country_Textview.setText(currentCountry.getName());
    }

    @Override
    public int getItemCount(){
        return countryList.size();
    }


    public static class coutnryViewHolder extends RecyclerView.ViewHolder {
        public TextView country_Textview;

        public coutnryViewHolder(@NonNull View itemView) {
            super(itemView);
            country_Textview = itemView.findViewById(R.id.country_Textview);
        }
    }
}
