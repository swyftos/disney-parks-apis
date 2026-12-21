package com.go.disney.disneycruise.athome.adapter.delegate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.squareup.picasso.Picasso;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ViewAllLottieDelegate implements Delegate<ViewHolder, Void> {
    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.view_all_lottie, viewGroup, false));
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder viewHolder, Void aVoid) {
        Picasso.get().load(R.drawable.ic_view_all).fit().into((ImageView) ((RecyclerView.ViewHolder) viewHolder).itemView.findViewById(R.id.img_view_all));
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public ViewHolder(View itemView) {
            super(itemView);
        }
    }
}
