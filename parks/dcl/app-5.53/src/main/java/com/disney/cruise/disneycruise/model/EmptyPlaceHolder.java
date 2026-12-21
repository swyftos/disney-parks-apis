package com.disney.cruise.disneycruise.model;

import com.disney.cruise.disneycruise.adapters.ViewType;
import com.disney.wdpro.commons.adapter.RecyclerViewType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
