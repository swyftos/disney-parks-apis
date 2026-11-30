package com.disney.wdpro.popup.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u001a\u0010\u0011\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/popup/model/TempParam;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "equals", "(Ljava/lang/Object;)Z", "name", "Ljava/lang/String;", "getName", "dataType", "getDataType", UIProperty.action_value, "getValue", "popup_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TempParam {

    @SerializedName("data_type")
    private final String dataType;

    @SerializedName("name")
    private final String name;

    @SerializedName(UIProperty.action_value)
    private final String value;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TempParam)) {
            return false;
        }
        TempParam tempParam = (TempParam) other;
        return Intrinsics.areEqual(this.name, tempParam.name) && Intrinsics.areEqual(this.dataType, tempParam.dataType) && Intrinsics.areEqual(this.value, tempParam.value);
    }

    public final String getName() {
        return this.name;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + this.dataType.hashCode()) * 31) + this.value.hashCode();
    }

    public String toString() {
        return "TempParam(name=" + this.name + ", dataType=" + this.dataType + ", value=" + this.value + ")";
    }
}
