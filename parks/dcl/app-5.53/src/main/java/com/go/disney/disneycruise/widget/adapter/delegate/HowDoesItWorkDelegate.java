package com.go.disney.disneycruise.widget.adapter.delegate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.go.disney.disneycruise.widget.adapter.delegate.model.HowDoesItWorkItem;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class HowDoesItWorkDelegate implements Delegate<ViewHolder, HowDoesItWorkItem> {
    private HowDoesItWorkListener listener;
    private int placeholder;

    public interface HowDoesItWorkListener {
        void onHowDoesItWorkCtaClicked();
    }

    public HowDoesItWorkDelegate(HowDoesItWorkListener howDoesItWorkListener, int i) {
        this.listener = howDoesItWorkListener;
        this.placeholder = i;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(viewGroup);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder viewHolder, HowDoesItWorkItem howDoesItWorkItem) {
        viewHolder.bind(howDoesItWorkItem);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView howDoesItWorkButton;
        private final LinearLayout howDoesItWorkCta;
        private final TextView howDoesItWorkDescription;
        private final ImageView howDoesItWorkImageView;
        private final TextView howDoesItWorkTitle;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.view_how_does_it_work, viewGroup, false));
            this.howDoesItWorkImageView = (ImageView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.how_does_it_work_hero_image_view);
            this.howDoesItWorkCta = (LinearLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.how_does_it_work_ll);
            this.howDoesItWorkTitle = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.how_does_it_work_title);
            this.howDoesItWorkDescription = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.how_does_it_work_subtitle);
            this.howDoesItWorkButton = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.how_does_it_work_button);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bind(HowDoesItWorkItem howDoesItWorkItem) {
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.widget.adapter.delegate.HowDoesItWorkDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$bind$0(view);
                }
            });
            this.howDoesItWorkTitle.setText(howDoesItWorkItem.getTitle());
            this.howDoesItWorkDescription.setText(howDoesItWorkItem.getDescription());
            this.howDoesItWorkButton.setText(howDoesItWorkItem.getCtaText());
            this.howDoesItWorkCta.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.widget.adapter.delegate.HowDoesItWorkDelegate$ViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$bind$1(view);
                }
            });
            this.howDoesItWorkCta.setContentDescription(howDoesItWorkItem.getCtaText() + ", " + ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.accessibility_future_cruise_button));
            setHowDoesItWorkImage(howDoesItWorkItem);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$0(View view) {
            HowDoesItWorkDelegate.this.listener.onHowDoesItWorkCtaClicked();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$1(View view) {
            HowDoesItWorkDelegate.this.listener.onHowDoesItWorkCtaClicked();
        }

        private void setHowDoesItWorkImage(HowDoesItWorkItem howDoesItWorkItem) {
            Glide.with(((RecyclerView.ViewHolder) this).itemView.getContext()).setDefaultRequestOptions(new RequestOptions().placeholder(HowDoesItWorkDelegate.this.placeholder)).load(howDoesItWorkItem.getImageUrl()).into(this.howDoesItWorkImageView);
        }
    }
}
