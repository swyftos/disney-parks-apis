package com.disney.wdpro.facilityui.viewmodels;

import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/s2;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/facilityui/manager/g;", "calendarSchedulesFacilityManager", "<init>", "(Lcom/disney/wdpro/facilityui/manager/g;)V", "Lcom/disney/wdpro/facilityui/manager/g;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/facilityui/viewmodels/r2;", "_uiState", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "uiState", "Landroidx/lifecycle/m0;", "getUiState", "()Landroidx/lifecycle/m0;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class s2 extends androidx.lifecycle.r1 {

    @NotNull
    private final androidx.lifecycle.r0<r2> _uiState;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.g calendarSchedulesFacilityManager;

    @NotNull
    private final androidx.lifecycle.m0<r2> uiState;

    @Inject
    public s2(@NotNull com.disney.wdpro.facilityui.manager.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "calendarSchedulesFacilityManager");
        this.calendarSchedulesFacilityManager = gVar;
        androidx.lifecycle.r0<r2> r0Var = new androidx.lifecycle.r0<>(r2.a.INSTANCE);
        this._uiState = r0Var;
        this.uiState = r0Var;
    }
}
