package com.example.animalwelfareapp;


import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class AdoptionActivity extends AppCompatActivity {

    int[] animalImages = {
            R.drawable.dog, R.drawable.cat, R.drawable.rabbit,
            R.drawable.bird, R.drawable.hamster, R.drawable.turtle
    }; // Add more as needed

    String[] animalNames = {
            "Dog", "Cat", "Rabbit", "Bird", "Hamster", "Turtle"
    };

    String[] animalDescriptions = {
            "Friendly dog looking for a home.",
            "Cute cat who loves to cuddle.",
            "Adorable rabbit, very playful.",
            "Colorful bird that loves to sing.",
            "Small hamster full of energy.",
            "Calm turtle looking for a pond."
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adoption);

        GridView gridView = findViewById(R.id.gridView);
        gridView.setAdapter(new AnimalAdapter());
    }

    class AnimalAdapter extends BaseAdapter {
        @Override
        public int getCount() { return animalImages.length; }
        @Override
        public Object getItem(int position) { return null; }
        @Override
        public long getItemId(int position) { return position; }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(parent.getContext()).inflate(R.layout.grid_item, parent, false);
            }

            ImageView animalImage = convertView.findViewById(R.id.animalImage);
            LinearLayout expandableLayout = convertView.findViewById(R.id.expandableLayout);
            TextView animalName = convertView.findViewById(R.id.animalName);
            TextView animalDescription = convertView.findViewById(R.id.animalDescription);

            animalImage.setImageResource(animalImages[position]);
            animalName.setText(animalNames[position]);
            animalDescription.setText(animalDescriptions[position]);

            animalImage.setOnClickListener(v -> {
                if (expandableLayout.getVisibility() == View.GONE) {
                    expandableLayout.setVisibility(View.VISIBLE);
                } else {
                    expandableLayout.setVisibility(View.GONE);
                }
            });

            return convertView;
        }
    }
}
