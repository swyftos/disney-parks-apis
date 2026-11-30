package com.disney.wdpro.facilityui.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/facilityui/model/FacilityCollectStatusResponse;", "Lcom/disney/wdpro/facilityui/model/BaseFacilityResult;", "data", "", "<init>", "(Ljava/lang/Boolean;)V", "getData", "()Ljava/lang/Boolean;", "setData", "Ljava/lang/Boolean;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacilityCollectStatusResponse extends BaseFacilityResult {
    private Boolean data;

    /* JADX WARN: Multi-variable type inference failed */
    public FacilityCollectStatusResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public FacilityCollectStatusResponse(Boolean bool) {
        this.data = bool;
    }

    public /* synthetic */ FacilityCollectStatusResponse(Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool);
    }

    public final Boolean getData() {
        return this.data;
    }

    public final void setData(Boolean bool) {
        this.data = bool;
    }
}
