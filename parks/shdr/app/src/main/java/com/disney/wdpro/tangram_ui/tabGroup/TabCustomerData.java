package com.disney.wdpro.tangram_ui.tabGroup;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/tangram_ui/tabGroup/TabCustomerData;", "", "defaultSelect", "", "<init>", "(Ljava/lang/String;)V", "getDefaultSelect", "()Ljava/lang/String;", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final /* data */ class TabCustomerData {
    private final String defaultSelect;

    /* JADX WARN: Multi-variable type inference failed */
    public TabCustomerData() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public TabCustomerData(String str) {
        this.defaultSelect = str;
    }

    public /* synthetic */ TabCustomerData(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }

    public static /* synthetic */ TabCustomerData copy$default(TabCustomerData tabCustomerData, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tabCustomerData.defaultSelect;
        }
        return tabCustomerData.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDefaultSelect() {
        return this.defaultSelect;
    }

    public final TabCustomerData copy(String defaultSelect) {
        return new TabCustomerData(defaultSelect);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TabCustomerData) && Intrinsics.areEqual(this.defaultSelect, ((TabCustomerData) other).defaultSelect);
    }

    public final String getDefaultSelect() {
        return this.defaultSelect;
    }

    public int hashCode() {
        String str = this.defaultSelect;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "TabCustomerData(defaultSelect=" + this.defaultSelect + ")";
    }
}
