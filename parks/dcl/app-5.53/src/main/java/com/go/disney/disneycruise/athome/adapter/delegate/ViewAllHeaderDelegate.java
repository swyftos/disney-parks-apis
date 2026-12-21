package com.go.disney.disneycruise.athome.adapter.delegate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ViewAllHeaderDelegate implements Delegate<ViewHolder, int[]> {
    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.view_all_header, viewGroup, false));
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder viewHolder, int[] headerStrings) {
        viewHolder.icon.setText(headerStrings[0]);
        viewHolder.title.setText(headerStrings[1]);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        private TextView icon;
        private TextView title;

        public ViewHolder(View itemView) {
            super(itemView);
            this.icon = (TextView) itemView.findViewById(R.id.icon);
            this.title = (TextView) itemView.findViewById(R.id.title);
        }
    }
}
