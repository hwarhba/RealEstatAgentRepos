package com.example.realestateagent;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link HomePage#newInstance} factory method to
 * create an instance of this fragment.
 */
public class HomePage extends Fragment {
    private RecyclerView recyclerView;
    private PropertyAdapter adapter; // Replace with your actual Adapter class
    private List<Property> dataList; // Replace String with your data model

    public HomePage() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_home_page, container, false);

        // Initialize RecyclerView
        recyclerView = view.findViewById(R.id.recyclerViewProperties);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Generate dummy data
        dataList = new ArrayList<>();
        for (int i = 1; i <= 20; i++)
        {
            Property prop = new Property();
            prop.setTitle("Property1");
            dataList.add(prop);
        }

        // Set Adapter
        adapter = new PropertyAdapter(getContext(), dataList);
        recyclerView.setAdapter(adapter);

        return view;
    }
    private void loadPropertiesFromMongoDB()
    {

    }
}