package com.disney.wdpro.hybrid_framework.model.response;

import com.disney.wdpro.hybrid_framework.model.response.base.HybridResponse;
import com.sensorsdata.sf.core.data.SFDbParams;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/response/OcrResponse;", "Lcom/disney/wdpro/hybrid_framework/model/response/base/HybridResponse;", SFDbParams.SFDiagnosticInfo.INFO, "Lcom/disney/wdpro/hybrid_framework/model/response/UserOcrInfo;", "<init>", "(Lcom/disney/wdpro/hybrid_framework/model/response/UserOcrInfo;)V", "getInfo", "()Lcom/disney/wdpro/hybrid_framework/model/response/UserOcrInfo;", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OcrResponse extends HybridResponse {
    private final UserOcrInfo info;

    public OcrResponse(UserOcrInfo userOcrInfo) {
        this.info = userOcrInfo;
    }

    public final UserOcrInfo getInfo() {
        return this.info;
    }
}
