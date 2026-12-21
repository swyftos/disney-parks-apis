package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.model.VenueHeader;
import com.disney.cruise.disneycruise.utils.Utils;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class VenueHeaderDelegate implements Delegate<ViewHolder, VenueHeader> {
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(viewGroup);
    }

    public void onBindViewHolder(ViewHolder viewHolder, VenueHeader venueHeader) {
        viewHolder.bind(venueHeader);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView header;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R$layout.venue_header_view, parent, false));
            this.header = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.header);
        }

        public void bind(VenueHeader venueHeader) {
            this.header.setText(venueHeader.getName());
            if (venueHeader.isPast()) {
                setAlphaInViews(Utils.UNAVAILABLE_ALPHA_COLOR);
            } else {
                setAlphaInViews(Utils.AVAILABLE_ALPHA_COLOR);
            }
        }

        private void setAlphaInViews(float alpha) {
            this.header.setAlpha(alpha);
        }
    }
}
