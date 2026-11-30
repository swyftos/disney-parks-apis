package com.disney.wdpro.glimmer.action.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/glimmer/action/model/OpenGiftModel;", "Lcom/disney/wdpro/glimmer/action/model/BaseModel;", "data", "Lcom/disney/wdpro/glimmer/action/model/OpenGiftData;", "<init>", "(Lcom/disney/wdpro/glimmer/action/model/OpenGiftData;)V", "getData", "()Lcom/disney/wdpro/glimmer/action/model/OpenGiftData;", "setData", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "glimmer-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OpenGiftModel extends BaseModel {
    private OpenGiftData data;

    public OpenGiftModel(OpenGiftData openGiftData) {
        super(0, null, 3, null);
        this.data = openGiftData;
    }

    public static /* synthetic */ OpenGiftModel copy$default(OpenGiftModel openGiftModel, OpenGiftData openGiftData, int i, Object obj) {
        if ((i & 1) != 0) {
            openGiftData = openGiftModel.data;
        }
        return openGiftModel.copy(openGiftData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OpenGiftData getData() {
        return this.data;
    }

    public final OpenGiftModel copy(OpenGiftData data) {
        return new OpenGiftModel(data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OpenGiftModel) && Intrinsics.areEqual(this.data, ((OpenGiftModel) other).data);
    }

    public final OpenGiftData getData() {
        return this.data;
    }

    public int hashCode() {
        OpenGiftData openGiftData = this.data;
        if (openGiftData == null) {
            return 0;
        }
        return openGiftData.hashCode();
    }

    public final void setData(OpenGiftData openGiftData) {
        this.data = openGiftData;
    }

    public String toString() {
        return "OpenGiftModel(data=" + this.data + ")";
    }
}
