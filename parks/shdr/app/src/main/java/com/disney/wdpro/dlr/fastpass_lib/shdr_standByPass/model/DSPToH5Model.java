package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/DSPToH5Model;", "Ljava/io/Serializable;", "navigationFlag", "", "<init>", "(Ljava/lang/String;)V", "getNavigationFlag", "()Ljava/lang/String;", "setNavigationFlag", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DSPToH5Model implements Serializable {
    private String navigationFlag;

    /* JADX WARN: Multi-variable type inference failed */
    public DSPToH5Model() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public DSPToH5Model(String navigationFlag) {
        Intrinsics.checkNotNullParameter(navigationFlag, "navigationFlag");
        this.navigationFlag = navigationFlag;
    }

    public /* synthetic */ DSPToH5Model(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? DSPToH5Enum.DSP_TO_PARTY.getValue() : str);
    }

    public static /* synthetic */ DSPToH5Model copy$default(DSPToH5Model dSPToH5Model, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dSPToH5Model.navigationFlag;
        }
        return dSPToH5Model.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNavigationFlag() {
        return this.navigationFlag;
    }

    public final DSPToH5Model copy(String navigationFlag) {
        Intrinsics.checkNotNullParameter(navigationFlag, "navigationFlag");
        return new DSPToH5Model(navigationFlag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DSPToH5Model) && Intrinsics.areEqual(this.navigationFlag, ((DSPToH5Model) other).navigationFlag);
    }

    public final String getNavigationFlag() {
        return this.navigationFlag;
    }

    public int hashCode() {
        return this.navigationFlag.hashCode();
    }

    public final void setNavigationFlag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.navigationFlag = str;
    }

    public String toString() {
        return "DSPToH5Model(navigationFlag=" + this.navigationFlag + ")";
    }
}
