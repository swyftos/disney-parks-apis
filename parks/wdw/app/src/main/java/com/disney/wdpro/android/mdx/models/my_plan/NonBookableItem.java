package com.disney.wdpro.android.mdx.models.my_plan;

/* JADX INFO: loaded from: classes33.dex */
public class NonBookableItem extends ItineraryItem {
    private static final long serialVersionUID = 1;
    private String name;
    private String selfLink;

    @Override // com.disney.wdpro.android.mdx.models.my_plan.ItineraryItem
    public jl.a.a getItineraryType() {
        return jl.a.a.NON_BOOKABLE_ITINERARY_TYPE;
    }

    @Override // com.disney.wdpro.android.mdx.models.my_plan.ItineraryItem
    public String getName() {
        return this.name;
    }

    @Override // com.disney.wdpro.android.mdx.models.my_plan.ItineraryItem
    public String getSelfLink() {
        return this.selfLink;
    }

    @Override // com.disney.wdpro.android.mdx.models.my_plan.ItineraryItem
    public void setName(String str) {
        this.name = str;
    }

    @Override // com.disney.wdpro.android.mdx.models.my_plan.ItineraryItem
    public void setSelfLink(String str) {
        this.selfLink = str;
    }
}
