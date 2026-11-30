package com.disney.wdpro.dine.mvvm.restaurant;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/restaurant/ViewMenuModel;", "", "facilityId", "", "facilityName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFacilityId", "()Ljava/lang/String;", "getFacilityName", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ViewMenuModel {

    @NotNull
    private final String facilityId;

    @NotNull
    private final String facilityName;

    public ViewMenuModel(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "facilityId");
        Intrinsics.checkNotNullParameter(str2, "facilityName");
        this.facilityId = str;
        this.facilityName = str2;
    }

    @NotNull
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final String getFacilityName() {
        return this.facilityName;
    }
}
