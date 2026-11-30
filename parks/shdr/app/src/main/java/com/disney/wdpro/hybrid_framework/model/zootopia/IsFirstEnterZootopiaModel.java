package com.disney.wdpro.hybrid_framework.model.zootopia;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/zootopia/IsFirstEnterZootopiaModel;", "Ljava/io/Serializable;", "data", "Lcom/disney/wdpro/hybrid_framework/model/zootopia/IsFirstEnterZootopiaData;", "<init>", "(Lcom/disney/wdpro/hybrid_framework/model/zootopia/IsFirstEnterZootopiaData;)V", "getData", "()Lcom/disney/wdpro/hybrid_framework/model/zootopia/IsFirstEnterZootopiaData;", "setData", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class IsFirstEnterZootopiaModel implements Serializable {
    private IsFirstEnterZootopiaData data;

    /* JADX WARN: Multi-variable type inference failed */
    public IsFirstEnterZootopiaModel() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public IsFirstEnterZootopiaModel(IsFirstEnterZootopiaData isFirstEnterZootopiaData) {
        this.data = isFirstEnterZootopiaData;
    }

    public /* synthetic */ IsFirstEnterZootopiaModel(IsFirstEnterZootopiaData isFirstEnterZootopiaData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : isFirstEnterZootopiaData);
    }

    public static /* synthetic */ IsFirstEnterZootopiaModel copy$default(IsFirstEnterZootopiaModel isFirstEnterZootopiaModel, IsFirstEnterZootopiaData isFirstEnterZootopiaData, int i, Object obj) {
        if ((i & 1) != 0) {
            isFirstEnterZootopiaData = isFirstEnterZootopiaModel.data;
        }
        return isFirstEnterZootopiaModel.copy(isFirstEnterZootopiaData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final IsFirstEnterZootopiaData getData() {
        return this.data;
    }

    public final IsFirstEnterZootopiaModel copy(IsFirstEnterZootopiaData data) {
        return new IsFirstEnterZootopiaModel(data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof IsFirstEnterZootopiaModel) && Intrinsics.areEqual(this.data, ((IsFirstEnterZootopiaModel) other).data);
    }

    public final IsFirstEnterZootopiaData getData() {
        return this.data;
    }

    public int hashCode() {
        IsFirstEnterZootopiaData isFirstEnterZootopiaData = this.data;
        if (isFirstEnterZootopiaData == null) {
            return 0;
        }
        return isFirstEnterZootopiaData.hashCode();
    }

    public final void setData(IsFirstEnterZootopiaData isFirstEnterZootopiaData) {
        this.data = isFirstEnterZootopiaData;
    }

    public String toString() {
        return "IsFirstEnterZootopiaModel(data=" + this.data + ")";
    }
}
