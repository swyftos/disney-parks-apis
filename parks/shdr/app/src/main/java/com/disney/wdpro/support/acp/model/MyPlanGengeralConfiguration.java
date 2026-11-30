package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/support/acp/model/MyPlanGengeralConfiguration;", "Ljava/io/Serializable;", "historyPlanAlert", "Lcom/disney/wdpro/support/acp/model/HistoryPlanAlert;", "noFacilityPageManualChooseButtonIsPrimary", "", "noPlanPageManualChooseButtonIsPrimary", "<init>", "(Lcom/disney/wdpro/support/acp/model/HistoryPlanAlert;ZZ)V", "getHistoryPlanAlert", "()Lcom/disney/wdpro/support/acp/model/HistoryPlanAlert;", "getNoFacilityPageManualChooseButtonIsPrimary", "()Z", "getNoPlanPageManualChooseButtonIsPrimary", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MyPlanGengeralConfiguration implements Serializable {
    private final HistoryPlanAlert historyPlanAlert;
    private final boolean noFacilityPageManualChooseButtonIsPrimary;
    private final boolean noPlanPageManualChooseButtonIsPrimary;

    public MyPlanGengeralConfiguration(HistoryPlanAlert historyPlanAlert, boolean z, boolean z2) {
        this.historyPlanAlert = historyPlanAlert;
        this.noFacilityPageManualChooseButtonIsPrimary = z;
        this.noPlanPageManualChooseButtonIsPrimary = z2;
    }

    public /* synthetic */ MyPlanGengeralConfiguration(HistoryPlanAlert historyPlanAlert, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(historyPlanAlert, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2);
    }

    public static /* synthetic */ MyPlanGengeralConfiguration copy$default(MyPlanGengeralConfiguration myPlanGengeralConfiguration, HistoryPlanAlert historyPlanAlert, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            historyPlanAlert = myPlanGengeralConfiguration.historyPlanAlert;
        }
        if ((i & 2) != 0) {
            z = myPlanGengeralConfiguration.noFacilityPageManualChooseButtonIsPrimary;
        }
        if ((i & 4) != 0) {
            z2 = myPlanGengeralConfiguration.noPlanPageManualChooseButtonIsPrimary;
        }
        return myPlanGengeralConfiguration.copy(historyPlanAlert, z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HistoryPlanAlert getHistoryPlanAlert() {
        return this.historyPlanAlert;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getNoFacilityPageManualChooseButtonIsPrimary() {
        return this.noFacilityPageManualChooseButtonIsPrimary;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getNoPlanPageManualChooseButtonIsPrimary() {
        return this.noPlanPageManualChooseButtonIsPrimary;
    }

    public final MyPlanGengeralConfiguration copy(HistoryPlanAlert historyPlanAlert, boolean noFacilityPageManualChooseButtonIsPrimary, boolean noPlanPageManualChooseButtonIsPrimary) {
        return new MyPlanGengeralConfiguration(historyPlanAlert, noFacilityPageManualChooseButtonIsPrimary, noPlanPageManualChooseButtonIsPrimary);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyPlanGengeralConfiguration)) {
            return false;
        }
        MyPlanGengeralConfiguration myPlanGengeralConfiguration = (MyPlanGengeralConfiguration) other;
        return Intrinsics.areEqual(this.historyPlanAlert, myPlanGengeralConfiguration.historyPlanAlert) && this.noFacilityPageManualChooseButtonIsPrimary == myPlanGengeralConfiguration.noFacilityPageManualChooseButtonIsPrimary && this.noPlanPageManualChooseButtonIsPrimary == myPlanGengeralConfiguration.noPlanPageManualChooseButtonIsPrimary;
    }

    public final HistoryPlanAlert getHistoryPlanAlert() {
        return this.historyPlanAlert;
    }

    public final boolean getNoFacilityPageManualChooseButtonIsPrimary() {
        return this.noFacilityPageManualChooseButtonIsPrimary;
    }

    public final boolean getNoPlanPageManualChooseButtonIsPrimary() {
        return this.noPlanPageManualChooseButtonIsPrimary;
    }

    public int hashCode() {
        HistoryPlanAlert historyPlanAlert = this.historyPlanAlert;
        return ((((historyPlanAlert == null ? 0 : historyPlanAlert.hashCode()) * 31) + Boolean.hashCode(this.noFacilityPageManualChooseButtonIsPrimary)) * 31) + Boolean.hashCode(this.noPlanPageManualChooseButtonIsPrimary);
    }

    public String toString() {
        return "MyPlanGengeralConfiguration(historyPlanAlert=" + this.historyPlanAlert + ", noFacilityPageManualChooseButtonIsPrimary=" + this.noFacilityPageManualChooseButtonIsPrimary + ", noPlanPageManualChooseButtonIsPrimary=" + this.noPlanPageManualChooseButtonIsPrimary + ")";
    }
}
