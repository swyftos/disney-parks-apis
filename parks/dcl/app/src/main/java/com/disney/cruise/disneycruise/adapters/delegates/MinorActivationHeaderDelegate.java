package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: classes3.dex */
public class MinorActivationHeaderDelegate implements Delegate {
    private static boolean pushNotificationsEnabled;

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(RecyclerView.ViewHolder holder, Object o) {
    }

    public MinorActivationHeaderDelegate(boolean pushNotificationsEnabled2) {
        pushNotificationsEnabled = pushNotificationsEnabled2;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R$layout.minor_activation_header, parent, false));
            if (MinorActivationHeaderDelegate.pushNotificationsEnabled) {
                return;
            }
            ((TextView) this.itemView.findViewById(R$id.text_view_minor_activation_disclaimer)).setText(R$string.minor_activation_disclaimer_pn_disabled);
        }
    }
}
