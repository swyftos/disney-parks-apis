package com.disney.wdpro.hybrid_framework.model.zootopia;

import androidx.annotation.Keep;
import com.disney.wdpro.hybrid_framework.model.response.base.HybridResponse;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/zootopia/GetVSRedDotInfoResponse;", "Lcom/disney/wdpro/hybrid_framework/model/response/base/HybridResponse;", "Ljava/io/Serializable;", "data", "", "<init>", "(Ljava/lang/String;)V", "getData", "()Ljava/lang/String;", "setData", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GetVSRedDotInfoResponse extends HybridResponse implements Serializable {
    private String data;

    /* JADX WARN: Multi-variable type inference failed */
    public GetVSRedDotInfoResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public GetVSRedDotInfoResponse(String str) {
        this.data = str;
    }

    public /* synthetic */ GetVSRedDotInfoResponse(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str);
    }

    public final String getData() {
        return this.data;
    }

    public final void setData(String str) {
        this.data = str;
    }
}
