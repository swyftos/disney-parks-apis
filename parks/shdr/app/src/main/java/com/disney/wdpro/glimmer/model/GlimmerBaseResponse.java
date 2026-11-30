package com.disney.wdpro.glimmer.model;

import androidx.annotation.Keep;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0017\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u000f\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/glimmer/model/GlimmerBaseResponse;", "T", "", "<init>", "()V", "code", "", "getCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "success", "", "getSuccess", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "data", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "glimmer-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class GlimmerBaseResponse<T> {
    private final Integer code;
    private final T data;
    private final Boolean success;

    public final Integer getCode() {
        return this.code;
    }

    public final T getData() {
        return this.data;
    }

    public final Boolean getSuccess() {
        return this.success;
    }
}
