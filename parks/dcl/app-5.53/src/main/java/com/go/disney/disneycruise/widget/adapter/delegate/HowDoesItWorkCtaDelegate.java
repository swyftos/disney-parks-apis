package com.go.disney.disneycruise.widget.adapter.delegate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.go.disney.disneycruise.widget.adapter.delegate.model.HowDoesItWorkCtaSectionItem;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class HowDoesItWorkCtaDelegate implements Delegate<ViewHolder, HowDoesItWorkCtaSectionItem> {
    private HowDoesItWorkCtaListener listener;

    public interface HowDoesItWorkCtaListener {
        void onHowDoesItWorkCtaClicked();
    }

    public HowDoesItWorkCtaDelegate(HowDoesItWorkCtaListener howDoesItWorkCtaListener) {
        this.listener = howDoesItWorkCtaListener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(viewGroup);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder viewHolder, HowDoesItWorkCtaSectionItem howDoesItWorkCtaSectionItem) {
        viewHolder.bind(howDoesItWorkCtaSectionItem);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final Button howDoesItWorkCta;
        private final View howDoesItWorkDivider;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.view_how_does_it_work_cta, viewGroup, false));
            this.howDoesItWorkCta = (Button) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.how_does_it_work_button);
            this.howDoesItWorkDivider = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.how_does_it_work_cta_divider);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bind(HowDoesItWorkCtaSectionItem howDoesItWorkCtaSectionItem) {
            this.howDoesItWorkCta.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.widget.adapter.delegate.HowDoesItWorkCtaDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$bind$0(view);
                }
            });
            this.howDoesItWorkCta.setText(howDoesItWorkCtaSectionItem.getCtaText());
            this.howDoesItWorkDivider.setVisibility(howDoesItWorkCtaSectionItem.shouldShowDivider() ? 0 : 8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$0(View view) {
            HowDoesItWorkCtaDelegate.this.listener.onHowDoesItWorkCtaClicked();
        }
    }
}
