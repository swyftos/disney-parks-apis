package com.disney.wdpro.guestphotolib.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.guestphotolib.R;
import com.disney.wdpro.guestphotolib.model.GuestPhotoTicketTypes;
import com.disney.wdpro.guestphotolib.utils.GuestPhotoConstants;
import com.disney.wdpro.guestphotolib.utils.RemoteConfigUtil;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.LinkTicket;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class GuestPhotoDescriptionAdapter implements DelegateAdapter<GuestPhotoDescriptionViewHolder, RecyclerViewType> {
    private ACPUtils acpUtils;
    private boolean isNickNameEmpty;
    private GuestPhotoTicketTypes ticketType;

    public class GuestPhotoDescriptionViewHolder extends RecyclerView.ViewHolder {
        public final TextView photoDescriptionTextView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GuestPhotoDescriptionViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.guest_photo_view_photo_description, viewGroup, false));
            int i = 0;
            this.photoDescriptionTextView = (TextView) this.itemView.findViewById(R.id.fp_view_photo_description);
            View view = this.itemView;
            if (!RemoteConfigUtil.getEnableGuestPhoto(viewGroup.getContext()) && !GuestPhotoDescriptionAdapter.this.isNickNameEmpty) {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    public static class GuestPhotoDescriptionViewType implements RecyclerViewType {
        @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
        public int getViewType() {
            return GuestPhotoConstants.GUEST_PHOTO_DESCRIPTION_TYPE;
        }
    }

    public GuestPhotoDescriptionAdapter(GuestPhotoTicketTypes guestPhotoTicketTypes, boolean z, ACPUtils aCPUtils) {
        this.ticketType = guestPhotoTicketTypes;
        this.isNickNameEmpty = z;
        this.acpUtils = aCPUtils;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(GuestPhotoDescriptionViewHolder guestPhotoDescriptionViewHolder, RecyclerViewType recyclerViewType) {
        if (this.ticketType != GuestPhotoTicketTypes.TICKET) {
            guestPhotoDescriptionViewHolder.photoDescriptionTextView.setText(R.string.view_annual_pass_ticket_photo_description);
            return;
        }
        LinkTicket linkTicket = this.acpUtils.getLinkTicket();
        if (linkTicket == null) {
            guestPhotoDescriptionViewHolder.photoDescriptionTextView.setText(R.string.view_ticket_photo_description);
        } else {
            guestPhotoDescriptionViewHolder.photoDescriptionTextView.setText(linkTicket.getTermsAndConditionsWithPhoto());
        }
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public GuestPhotoDescriptionViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new GuestPhotoDescriptionViewHolder(viewGroup);
    }
}
