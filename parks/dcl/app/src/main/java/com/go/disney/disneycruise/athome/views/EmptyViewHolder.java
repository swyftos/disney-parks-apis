package com.go.disney.disneycruise.athome.views;

import com.disney.wdpro.commons.adapter.RecyclerViewType;

/* JADX INFO: loaded from: classes5.dex */
public class EmptyViewHolder implements RecyclerViewType {
    private String icon;
    private String text;

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return 23;
    }

    public EmptyViewHolder(final String icon, final String text) {
        this.icon = icon;
        this.text = text;
    }

    public EmptyViewHolder(final String text) {
        this(null, text);
    }

    public String getIcon() {
        return this.icon;
    }

    public String getText() {
        return this.text;
    }
}
