package com.disney.cruise.disneycruise.model;

import com.disney.cruise.disneycruise.adapters.ViewType;
import com.disney.wdpro.commons.adapter.RecyclerViewType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class PositionInLine implements RecyclerViewType {
    private int errorMessage;
    private int position;
    private boolean removeCtaEnabled;

    public PositionInLine() {
        this(-1);
    }

    public PositionInLine(int position) {
        this(position, true);
    }

    public PositionInLine(int position, boolean removeCtaEnabled) {
        this(position, removeCtaEnabled, 0);
    }

    public PositionInLine(int position, boolean removeCtaEnabled, int errorMessage) {
        this.position = position;
        this.removeCtaEnabled = removeCtaEnabled;
        this.errorMessage = errorMessage;
    }

    public boolean isPositionValid() {
        return this.position > -1;
    }

    public int getPosition() {
        return this.position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return ViewType.POSITION_IN_LINE.ordinal();
    }
}
