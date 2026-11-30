package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\b\u0017\u0018\u00002\u00020\u0001B3\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0006\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/FacilityDetailRecyclerModel;", "Lcom/disney/wdpro/fnb/commons/adapter/b;", OppStringUtils.EMPTY_STRING, "facilityName", "formattedLocationText", OppStringUtils.EMPTY_STRING, "isHideClock", "mealPeriodName", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", OppStringUtils.EMPTY_STRING, "getViewType", "()I", "Ljava/lang/String;", "getFacilityName", "()Ljava/lang/String;", "getFormattedLocationText", "Z", "()Z", "getMealPeriodName", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class FacilityDetailRecyclerModel extends com.disney.wdpro.fnb.commons.adapter.b {
    public static final int $stable = com.disney.wdpro.fnb.commons.adapter.b.$stable;

    @Nullable
    private final String facilityName;

    @Nullable
    private final String formattedLocationText;
    private final boolean isHideClock;

    @Nullable
    private final String mealPeriodName;

    @JvmOverloads
    public FacilityDetailRecyclerModel(@Nullable String str, @Nullable String str2) {
        this(str, str2, false, null, 12, null);
    }

    @Nullable
    public final String getFacilityName() {
        return this.facilityName;
    }

    @Nullable
    public final String getFormattedLocationText() {
        return this.formattedLocationText;
    }

    @Nullable
    public final String getMealPeriodName() {
        return this.mealPeriodName;
    }

    public int getViewType() {
        return 2008;
    }

    /* JADX INFO: renamed from: isHideClock, reason: from getter */
    public final boolean getIsHideClock() {
        return this.isHideClock;
    }

    @JvmOverloads
    public FacilityDetailRecyclerModel(@Nullable String str, @Nullable String str2, boolean z) {
        this(str, str2, z, null, 8, null);
    }

    @JvmOverloads
    public FacilityDetailRecyclerModel(@Nullable String str, @Nullable String str2, boolean z, @Nullable String str3) {
        super(false, 1, (DefaultConstructorMarker) null);
        this.facilityName = str;
        this.formattedLocationText = str2;
        this.isHideClock = z;
        this.mealPeriodName = str3;
    }

    public /* synthetic */ FacilityDetailRecyclerModel(String str, String str2, boolean z, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : str3);
    }
}
