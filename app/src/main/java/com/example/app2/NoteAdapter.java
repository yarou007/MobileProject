package com.example.app2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class NoteAdapter extends ArrayAdapter<Note> {

    public NoteAdapter(@NonNull Context context, @NonNull List<Note> notes) {
        super(context, 0, notes);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.note_item, parent, false);
        }

        Note note = getItem(position);

        TextView titleView = convertView.findViewById(R.id.textTitle);
        TextView dateView = convertView.findViewById(R.id.textDate);
        TextView descriptionView = convertView.findViewById(R.id.textDescription);

        if (note != null) {
            titleView.setText(note.getTitle());
            dateView.setText(note.getDate());
            descriptionView.setText(note.getDescription());
        }

        return convertView;
    }
}