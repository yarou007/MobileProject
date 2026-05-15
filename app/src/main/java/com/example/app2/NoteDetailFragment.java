package com.example.app2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class NoteDetailFragment extends Fragment {

    public NoteDetailFragment() {
        // Constructeur vide obligatoire
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        return inflater.inflate(R.layout.fragment_note_detail, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        String titre = "";
        String contenu = "";

        if (getArguments() != null) {
            titre = getArguments().getString("titre");
            contenu = getArguments().getString("contenu");
        }

        TextView tvTitre = view.findViewById(R.id.tvTitre);
        TextView tvContenu = view.findViewById(R.id.tvContenu);

        tvTitre.setText(titre);
        tvContenu.setText(contenu);
    }
}