package com.disney.wdpro.my_plans_ui.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.model.UIItineraryItem;
import com.disney.wdpro.support.views.AnimatedImageView;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class ItineraryItemViewHolder<T extends UIItineraryItem> extends RecyclerView.g0 {
    public final AnimatedImageView animatedImageView;
    public final AnimatedImageView dScribeHeaderIcon;
    public final TextView itineraryDASTitle;
    public final LinearLayout itineraryExtraAttributesContainer;
    public final View itineraryExtraAttributesSeparator;
    public final LinearLayout itineraryExtraViewContainer;
    public final View itineraryExtraViewSeparator;
    public final TextView itineraryHeaderText;
    public final CardView itineraryImageViewContainer;
    private T itineraryItem;
    public final TextView itineraryLand;
    public final TextView itineraryName;
    public final TextView itineraryPark;

    public ItineraryItemViewHolder(ViewGroup viewGroup) {
        super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.row_my_plans_itinerary_card, viewGroup, false));
        this.dScribeHeaderIcon = ((RecyclerView.g0) this).itemView.findViewById(R.id.iv_header_icon);
        this.itineraryHeaderText = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_card_header);
        this.itineraryDASTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_itinerary_das_title);
        this.itineraryName = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_itinerary_name);
        this.itineraryPark = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_itinerary_park_name);
        this.itineraryLand = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_itinerary_land_name);
        this.itineraryImageViewContainer = ((RecyclerView.g0) this).itemView.findViewById(R.id.image_view_container);
        this.animatedImageView = ((RecyclerView.g0) this).itemView.findViewById(R.id.itinerary_animated_image_view);
        this.itineraryExtraAttributesSeparator = ((RecyclerView.g0) this).itemView.findViewById(R.id.view_itinerary_card_attributes_separator);
        this.itineraryExtraAttributesContainer = (LinearLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.container_itinerary_card_attributes);
        this.itineraryExtraViewSeparator = ((RecyclerView.g0) this).itemView.findViewById(R.id.view_itinerary_card_extra_view_separator);
        this.itineraryExtraViewContainer = (LinearLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.container_itinerary_card_view);
    }

    public T getItineraryItem() {
        return this.itineraryItem;
    }

    public void setItineraryItem(T t) {
        this.itineraryItem = t;
    }
}
