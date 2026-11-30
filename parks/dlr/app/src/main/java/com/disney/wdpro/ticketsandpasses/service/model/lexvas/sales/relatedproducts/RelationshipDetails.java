package com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.relatedproducts;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class RelationshipDetails {
    private String id;
    private Type type;
    private View view;

    public enum Type {
        ADDON,
        UPGRADE,
        CROSS_SELL,
        UNKNOWN
    }

    public enum View {
        ADDON,
        UPGRADE,
        NONE,
        UNKNOWN
    }

    public String getId() {
        return this.id;
    }

    public Type getType() {
        return this.type;
    }

    public View getView() {
        if (this.view == null) {
            this.view = View.UNKNOWN;
        }
        return this.view;
    }
}
