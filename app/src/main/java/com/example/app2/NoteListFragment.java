package com.example.app2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import java.util.ArrayList;

public class NoteListFragment extends Fragment {

    ListView listView;
    ArrayList<Note> listNotes;

    public NoteListFragment() {
        // Constructeur vide obligatoire
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_note_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        listView = view.findViewById(R.id.listViewNotes);

        listNotes = new ArrayList<>();
        listNotes.add(new Note("Cours de Java", "24/05/2024", "Les bases de la POO : classes, objets, héritage, polymorphisme. Réviser pour l'examen du 15 mai."));
        listNotes.add(new Note("Liste de courses", "22/05/2024", "Acheter du lait, du pain, des fruits et du café."));
        listNotes.add(new Note("Idées projet", "22/05/2024", "Application mobile, site web, gestion de notes."));
        listNotes.add(new Note("Réunion lundi", "20/05/2024", "Sujets : budget, planning et organisation du travail."));

        NoteAdapter adapter = new NoteAdapter(requireContext(), listNotes);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, itemView, pos, id) -> {
            Note selectedNote = listNotes.get(pos);

            Bundle bundle = new Bundle();
            bundle.putString("titre", selectedNote.getTitle());
            bundle.putString("contenu", selectedNote.getDescription());
            bundle.putString("date", selectedNote.getDate());

            NavController navController = Navigation.findNavController(view);
            navController.navigate(R.id.action_list_to_detail, bundle);
        });
    }
}