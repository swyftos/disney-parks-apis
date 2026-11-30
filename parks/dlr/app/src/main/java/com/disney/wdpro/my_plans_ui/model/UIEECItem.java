package com.disney.wdpro.my_plans_ui.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.my_plans_ui.util.RecyclerViewConstants;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.itinerary.Link;
import java.io.Serializable;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class UIEECItem extends UIItineraryItem implements g, Serializable {
    private static final long serialVersionUID = -7647978372282712094L;
    private String confirmationNumber;
    private boolean creditCardGuaranteed;
    private Map<String, String> guestAvatarURLsById;
    private List<Guest> guestList;

    public static class Builder extends UIItineraryItem.Builder<Builder> {
        private String confirmationNumber;
        private boolean creditCardGuaranteed;
        private List<Guest> guestList;

        public Builder confirmationNumber(String str) {
            this.confirmationNumber = str;
            return this;
        }

        public Builder creditCardGuaranteed(boolean z) {
            this.creditCardGuaranteed = z;
            return this;
        }

        public Builder guestList(List<Guest> list) {
            this.guestList = list;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.disney.wdpro.my_plans_ui.model.UIItineraryItem.Builder
        public Builder self() {
            return this;
        }

        @Override // com.disney.wdpro.my_plans_ui.model.UIItineraryItem.Builder
        public UIEECItem build() {
            return new UIEECItem(this);
        }
    }

    public UIEECItem(Builder builder) {
        super(builder);
        this.confirmationNumber = builder.confirmationNumber;
        this.creditCardGuaranteed = builder.creditCardGuaranteed;
        this.guestList = builder.guestList;
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int getCommitmentLevel() {
        return 1;
    }

    public String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    public Map<String, String> getGuestAvatarURLsById() {
        return this.guestAvatarURLsById;
    }

    public List<Guest> getGuestList() {
        return this.guestList;
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int getPriorityLevel() {
        return 6;
    }

    public String getTrimmedName() {
        return getName() != null ? Pattern.compile("–", 16).split(getName())[0] : getName();
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int getViewType() {
        return RecyclerViewConstants.EEC_VIEW_TYPE;
    }

    public boolean isCreditCardGuaranteed() {
        return this.creditCardGuaranteed;
    }

    public boolean isReservationCancelable(x xVar) {
        if (getLinks() == null || getLinks().isEmpty() || getLinks().get("cancel") == null) {
            return false;
        }
        Link link = getLinks().get("cancel");
        if (link.getUntil() == null) {
            return true;
        }
        Calendar calendar = (Calendar) xVar.i().clone();
        calendar.setTime(link.getUntil());
        return xVar.i().getTime().before(calendar.getTime());
    }

    public void setGuestAvatarURLsById(Map<String, String> map) {
        this.guestAvatarURLsById = map;
    }
}
