package com.disney.wdpro.hybrid_framework.model;

import com.disney.wdpro.hybrid_framework.model.response.base.HybridResponse;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/GetDataFromNativeStorageModel;", "Lcom/disney/wdpro/hybrid_framework/model/response/base/HybridResponse;", "<init>", "()V", "data", "", "", "", "getData", "()Ljava/util/Map;", "setData", "(Ljava/util/Map;)V", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GetDataFromNativeStorageModel extends HybridResponse {
    private Map<String, ? extends Object> data;

    public final Map<String, Object> getData() {
        return this.data;
    }

    public final void setData(Map<String, ? extends Object> map) {
        this.data = map;
    }
}
