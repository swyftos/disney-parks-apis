package com.disney.cruise.disneycruise.model;

import com.disney.cruise.disneycruise.adapters.ViewType;
import com.disney.wdpro.commons.adapter.RecyclerViewType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class EmptyPlaceHolder implements RecyclerViewType {
    private String icon;
    private String text;

    public EmptyPlaceHolder(final String icon, final String text) {
        this.icon = icon;
        this.text = text;
    }

    public EmptyPlaceHolder(final String text) {
        this(null, text);
    }

    public String getIcon() {
        return this.icon;
    }

    public String getText() {
        return this.text;
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return ViewType.NO_DATA_ITEM.ordinal();
    }
}
