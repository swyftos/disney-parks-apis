package com.go.disney.disneycruise.widget.adapter.delegate;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.go.disney.disneycruise.R$attr;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.util.ResourceUtils;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.go.disney.disneycruise.widget.adapter.delegate.model.HowDoesItWorkItemSection;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class HowDoesItWorkItemDelegate implements Delegate<ViewHolder, HowDoesItWorkItemSection> {
    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(viewGroup);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder viewHolder, HowDoesItWorkItemSection howDoesItWorkItemSection) {
        viewHolder.bind(howDoesItWorkItemSection);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final ConstraintLayout container;
        private final TextView description;
        private final ImageView image;
        private final TextView title;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.view_how_does_it_work_item, viewGroup, false));
            this.title = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.how_does_it_work_item_title);
            this.description = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.how_does_it_work_item_description);
            this.image = (ImageView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.how_does_it_work_item_image);
            this.container = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.how_does_it_work_item_layout);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bind(HowDoesItWorkItemSection howDoesItWorkItemSection) {
            if (howDoesItWorkItemSection != null) {
                this.title.setText(howDoesItWorkItemSection.getTitle());
                this.description.setText(howDoesItWorkItemSection.getDescription());
                setImageAspectRatio(howDoesItWorkItemSection.getAspectRatio());
                setItemImage(howDoesItWorkItemSection.getUrl(), ((RecyclerView.ViewHolder) this).itemView.getContext());
            }
        }

        private void setImageAspectRatio(String str) {
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(this.container);
            constraintSet.setDimensionRatio(this.image.getId(), str);
            constraintSet.applyTo(this.container);
        }

        private void setItemImage(String str, Context context) {
            Glide.with(((RecyclerView.ViewHolder) this).itemView.getContext()).setDefaultRequestOptions(new RequestOptions().placeholder(ResourceUtils.getColorFromThemeAttribute(context, R$attr.imagesPlaceholderColor)).centerCrop()).load(str).into(this.image);
        }
    }
}
