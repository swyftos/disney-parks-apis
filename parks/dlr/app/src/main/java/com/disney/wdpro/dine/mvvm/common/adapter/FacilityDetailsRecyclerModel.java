package com.disney.wdpro.dine.mvvm.common.adapter;

import com.disney.wdpro.commons.adapter.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", "facilityName", "ancestorParkName", "ancestorLandName", "facilityImageUrl", "defaultIcon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "Ljava/lang/String;", "getFacilityName", "()Ljava/lang/String;", "getAncestorParkName", "getAncestorLandName", "getFacilityImageUrl", "getDefaultIcon", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FacilityDetailsRecyclerModel implements g {

    @NotNull
    private final String ancestorLandName;

    @NotNull
    private final String ancestorParkName;

    @Nullable
    private final String defaultIcon;

    @Nullable
    private final String facilityImageUrl;

    @NotNull
    private final String facilityName;

    public FacilityDetailsRecyclerModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5) {
        Intrinsics.checkNotNullParameter(str, "facilityName");
        Intrinsics.checkNotNullParameter(str2, "ancestorParkName");
        Intrinsics.checkNotNullParameter(str3, "ancestorLandName");
        this.facilityName = str;
        this.ancestorParkName = str2;
        this.ancestorLandName = str3;
        this.facilityImageUrl = str4;
        this.defaultIcon = str5;
    }

    @NotNull
    public final String getAncestorLandName() {
        return this.ancestorLandName;
    }

    @NotNull
    public final String getAncestorParkName() {
        return this.ancestorParkName;
    }

    @Nullable
    public final String getDefaultIcon() {
        return this.defaultIcon;
    }

    @Nullable
    public final String getFacilityImageUrl() {
        return this.facilityImageUrl;
    }

    @NotNull
    public final String getFacilityName() {
        return this.facilityName;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 101;
    }
}
