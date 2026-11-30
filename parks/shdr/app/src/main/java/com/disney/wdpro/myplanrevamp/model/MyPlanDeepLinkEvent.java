package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/MyPlanDeepLinkEvent;", "Ljava/io/Serializable;", "PfcOrderActiveEvent", "Undefined", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanDeepLinkEvent$PfcOrderActiveEvent;", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanDeepLinkEvent$Undefined;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface MyPlanDeepLinkEvent extends Serializable {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/MyPlanDeepLinkEvent$PfcOrderActiveEvent;", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanDeepLinkEvent;", "isSuccess", "", "showToast", "refresh", "<init>", "(ZZZ)V", "()Z", "getShowToast", "getRefresh", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class PfcOrderActiveEvent implements MyPlanDeepLinkEvent {
        private final boolean isSuccess;
        private final boolean refresh;
        private final boolean showToast;

        public PfcOrderActiveEvent(boolean z, boolean z2, boolean z3) {
            this.isSuccess = z;
            this.showToast = z2;
            this.refresh = z3;
        }

        public static /* synthetic */ PfcOrderActiveEvent copy$default(PfcOrderActiveEvent pfcOrderActiveEvent, boolean z, boolean z2, boolean z3, int i, Object obj) {
            if ((i & 1) != 0) {
                z = pfcOrderActiveEvent.isSuccess;
            }
            if ((i & 2) != 0) {
                z2 = pfcOrderActiveEvent.showToast;
            }
            if ((i & 4) != 0) {
                z3 = pfcOrderActiveEvent.refresh;
            }
            return pfcOrderActiveEvent.copy(z, z2, z3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsSuccess() {
            return this.isSuccess;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getShowToast() {
            return this.showToast;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getRefresh() {
            return this.refresh;
        }

        public final PfcOrderActiveEvent copy(boolean isSuccess, boolean showToast, boolean refresh) {
            return new PfcOrderActiveEvent(isSuccess, showToast, refresh);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PfcOrderActiveEvent)) {
                return false;
            }
            PfcOrderActiveEvent pfcOrderActiveEvent = (PfcOrderActiveEvent) other;
            return this.isSuccess == pfcOrderActiveEvent.isSuccess && this.showToast == pfcOrderActiveEvent.showToast && this.refresh == pfcOrderActiveEvent.refresh;
        }

        public final boolean getRefresh() {
            return this.refresh;
        }

        public final boolean getShowToast() {
            return this.showToast;
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.isSuccess) * 31) + Boolean.hashCode(this.showToast)) * 31) + Boolean.hashCode(this.refresh);
        }

        public final boolean isSuccess() {
            return this.isSuccess;
        }

        public String toString() {
            return "PfcOrderActiveEvent(isSuccess=" + this.isSuccess + ", showToast=" + this.showToast + ", refresh=" + this.refresh + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/MyPlanDeepLinkEvent$Undefined;", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanDeepLinkEvent;", "<init>", "()V", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Undefined implements MyPlanDeepLinkEvent {
        public static final Undefined INSTANCE = new Undefined();

        private Undefined() {
        }
    }
}
