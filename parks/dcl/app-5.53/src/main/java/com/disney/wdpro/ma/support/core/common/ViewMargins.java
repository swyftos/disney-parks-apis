package com.disney.wdpro.ma.support.core.common;

import kotlin.Metadata;

/* JADX INFO: compiled from: ViewMargins.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B-\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "", "leftMargin", "", "topMargin", "rightMargin", "bottomMargin", "(IIII)V", "getBottomMargin", "()I", "getLeftMargin", "getRightMargin", "getTopMargin", "ma-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ViewMargins {
    private final int bottomMargin;
    private final int leftMargin;
    private final int rightMargin;
    private final int topMargin;

    public ViewMargins(int i, int i2, int i3, int i4) {
        this.leftMargin = i;
        this.topMargin = i2;
        this.rightMargin = i3;
        this.bottomMargin = i4;
    }

    public final int getLeftMargin() {
        return this.leftMargin;
    }

    public final int getTopMargin() {
        return this.topMargin;
    }

    public final int getRightMargin() {
        return this.rightMargin;
    }

    public final int getBottomMargin() {
        return this.bottomMargin;
    }
}
