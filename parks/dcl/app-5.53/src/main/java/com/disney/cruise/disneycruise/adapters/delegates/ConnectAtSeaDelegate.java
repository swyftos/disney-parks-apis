package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ConnectAtSeaDelegate implements Delegate {
    private OnInteractionListener listener;

    public interface OnInteractionListener {
        void onConnectAtSeaLearnMoreButtonClicked();
    }

    public void onBindViewHolder(RecyclerView.ViewHolder holder, Object o) {
    }

    public ConnectAtSeaDelegate(OnInteractionListener listener) {
        this.listener = listener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R$layout.view_connect_at_sea_info, parent, false));
            ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.connect_at_sea_learn_more).setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.ConnectAtSeaDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$new$0(view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(View view) {
            ConnectAtSeaDelegate.this.listener.onConnectAtSeaLearnMoreButtonClicked();
        }
    }
}
