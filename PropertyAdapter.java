package com.example.realestateagent;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class PropertyAdapter extends RecyclerView.Adapter<PropertyAdapter.ViewHolder> {

    private Context context;
    private List<Property> propertyList;

    public PropertyAdapter(Context context, List<Property> propertyList) {
        this.context = context;
        this.propertyList = propertyList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_property, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int viewType) {
        Property property = propertyList.get(viewType);
        holder.title.setText(property.getTitle());
        holder.address.setText(property.getAddress());
        //holder.price.setText(property.getPrice());

        //Glide.with(context).load(property.getImageUrl()).into(holder.image);
    }

    @Override
    public int getItemCount() { return propertyList.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView title, address, price;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            //image = itemView.findViewById(R.id.property_image);
            //title = itemView.findViewById(R.id.property_title);
            //address = itemView.findViewById(R.id.property_location);
            // price = itemView.findViewById(R.id.property_price);
        }
    }
}
