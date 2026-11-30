package com.disney.wdpro.hybrid_framework.model.zootopia;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0006J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\b\u001a\u0004\b\u0002\u0010\u0006\"\u0004\b\u0007\u0010\u0005¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/zootopia/IsFirstEnterZootopiaData;", "Ljava/io/Serializable;", HybridActionConstants.ACTION_ZOOTOPIA_IS_FIRST_ENTER, "", "<init>", "(Ljava/lang/Boolean;)V", "()Ljava/lang/Boolean;", "setFirstEnterZootopia", "Ljava/lang/Boolean;", "component1", UIProperty.action_type_copy, "(Ljava/lang/Boolean;)Lcom/disney/wdpro/hybrid_framework/model/zootopia/IsFirstEnterZootopiaData;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class IsFirstEnterZootopiaData implements Serializable {
    private Boolean isFirstEnterZootopia;

    /* JADX WARN: Multi-variable type inference failed */
    public IsFirstEnterZootopiaData() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public IsFirstEnterZootopiaData(Boolean bool) {
        this.isFirstEnterZootopia = bool;
    }

    public /* synthetic */ IsFirstEnterZootopiaData(Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Boolean.TRUE : bool);
    }

    public static /* synthetic */ IsFirstEnterZootopiaData copy$default(IsFirstEnterZootopiaData isFirstEnterZootopiaData, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = isFirstEnterZootopiaData.isFirstEnterZootopia;
        }
        return isFirstEnterZootopiaData.copy(bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsFirstEnterZootopia() {
        return this.isFirstEnterZootopia;
    }

    public final IsFirstEnterZootopiaData copy(Boolean isFirstEnterZootopia) {
        return new IsFirstEnterZootopiaData(isFirstEnterZootopia);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof IsFirstEnterZootopiaData) && Intrinsics.areEqual(this.isFirstEnterZootopia, ((IsFirstEnterZootopiaData) other).isFirstEnterZootopia);
    }

    public int hashCode() {
        Boolean bool = this.isFirstEnterZootopia;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final Boolean isFirstEnterZootopia() {
        return this.isFirstEnterZootopia;
    }

    public final void setFirstEnterZootopia(Boolean bool) {
        this.isFirstEnterZootopia = bool;
    }

    public String toString() {
        return "IsFirstEnterZootopiaData(isFirstEnterZootopia=" + this.isFirstEnterZootopia + ")";
    }
}
