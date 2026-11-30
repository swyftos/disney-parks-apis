package com.go.disney.disneycruise.onboard.pin.ui.adapter.delegate;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.onboard.pin.R;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: classes5.dex */
public class PinDescriptionTextDelegate implements Delegate<ViewHolder, Void> {
    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder viewHolder, Void r2) {
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(viewGroup);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.delegate_pin_description_text, viewGroup, false));
        }
    }
}
