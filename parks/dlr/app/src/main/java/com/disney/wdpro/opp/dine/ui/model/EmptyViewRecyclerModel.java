package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/EmptyViewRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", OppStringUtils.EMPTY_STRING, "heightPixel", "<init>", "(I)V", "getViewType", "()I", "I", "getHeightPixel", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EmptyViewRecyclerModel implements com.disney.wdpro.commons.adapter.g {
    public static final int $stable = 0;
    private final int heightPixel;

    public EmptyViewRecyclerModel() {
        this(0, 1, null);
    }

    public final int getHeightPixel() {
        return this.heightPixel;
    }

    public int getViewType() {
        return 801;
    }

    public EmptyViewRecyclerModel(int i) {
        this.heightPixel = i;
    }

    public /* synthetic */ EmptyViewRecyclerModel(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i);
    }
}
