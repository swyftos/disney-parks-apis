package com.disney.wdpro.facilityui.viewmodels;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectBean;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/NavigationInputState;", "", "startSelectBean", "Lcom/disney/wdpro/facilityui/fragments/navigation/NavigationSelectBean;", "endSelectBean", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/navigation/NavigationSelectBean;Lcom/disney/wdpro/facilityui/fragments/navigation/NavigationSelectBean;)V", "getStartSelectBean", "()Lcom/disney/wdpro/facilityui/fragments/navigation/NavigationSelectBean;", "setStartSelectBean", "(Lcom/disney/wdpro/facilityui/fragments/navigation/NavigationSelectBean;)V", "getEndSelectBean", "setEndSelectBean", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NavigationInputState {
    private NavigationSelectBean endSelectBean;
    private NavigationSelectBean startSelectBean;

    /* JADX WARN: Multi-variable type inference failed */
    public NavigationInputState() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public NavigationInputState(NavigationSelectBean navigationSelectBean, NavigationSelectBean navigationSelectBean2) {
        this.startSelectBean = navigationSelectBean;
        this.endSelectBean = navigationSelectBean2;
    }

    public /* synthetic */ NavigationInputState(NavigationSelectBean navigationSelectBean, NavigationSelectBean navigationSelectBean2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : navigationSelectBean, (i & 2) != 0 ? null : navigationSelectBean2);
    }

    public static /* synthetic */ NavigationInputState copy$default(NavigationInputState navigationInputState, NavigationSelectBean navigationSelectBean, NavigationSelectBean navigationSelectBean2, int i, Object obj) {
        if ((i & 1) != 0) {
            navigationSelectBean = navigationInputState.startSelectBean;
        }
        if ((i & 2) != 0) {
            navigationSelectBean2 = navigationInputState.endSelectBean;
        }
        return navigationInputState.copy(navigationSelectBean, navigationSelectBean2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final NavigationSelectBean getStartSelectBean() {
        return this.startSelectBean;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final NavigationSelectBean getEndSelectBean() {
        return this.endSelectBean;
    }

    public final NavigationInputState copy(NavigationSelectBean startSelectBean, NavigationSelectBean endSelectBean) {
        return new NavigationInputState(startSelectBean, endSelectBean);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigationInputState)) {
            return false;
        }
        NavigationInputState navigationInputState = (NavigationInputState) other;
        return Intrinsics.areEqual(this.startSelectBean, navigationInputState.startSelectBean) && Intrinsics.areEqual(this.endSelectBean, navigationInputState.endSelectBean);
    }

    public final NavigationSelectBean getEndSelectBean() {
        return this.endSelectBean;
    }

    public final NavigationSelectBean getStartSelectBean() {
        return this.startSelectBean;
    }

    public int hashCode() {
        NavigationSelectBean navigationSelectBean = this.startSelectBean;
        int iHashCode = (navigationSelectBean == null ? 0 : navigationSelectBean.hashCode()) * 31;
        NavigationSelectBean navigationSelectBean2 = this.endSelectBean;
        return iHashCode + (navigationSelectBean2 != null ? navigationSelectBean2.hashCode() : 0);
    }

    public final void setEndSelectBean(NavigationSelectBean navigationSelectBean) {
        this.endSelectBean = navigationSelectBean;
    }

    public final void setStartSelectBean(NavigationSelectBean navigationSelectBean) {
        this.startSelectBean = navigationSelectBean;
    }

    public String toString() {
        return "NavigationInputState(startSelectBean=" + this.startSelectBean + ", endSelectBean=" + this.endSelectBean + ")";
    }
}
