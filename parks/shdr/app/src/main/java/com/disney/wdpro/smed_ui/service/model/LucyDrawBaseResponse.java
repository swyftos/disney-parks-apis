package com.disney.wdpro.smed_ui.service.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\b\u0016\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\n\"\u0004\b\u0013\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/smed_ui/service/model/LucyDrawBaseResponse;", "Ljava/io/Serializable;", "request_id", "", "server_time", "", "result_code", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "getRequest_id", "()Ljava/lang/String;", "setRequest_id", "(Ljava/lang/String;)V", "getServer_time", "()Ljava/lang/Long;", "setServer_time", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getResult_code", "setResult_code", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class LucyDrawBaseResponse implements Serializable {
    private String request_id;
    private String result_code;
    private Long server_time;

    public LucyDrawBaseResponse() {
        this(null, null, null, 7, null);
    }

    public LucyDrawBaseResponse(String str, Long l, String str2) {
        this.request_id = str;
        this.server_time = l;
        this.result_code = str2;
    }

    public /* synthetic */ LucyDrawBaseResponse(String str, Long l, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : l, (i & 4) != 0 ? null : str2);
    }

    public final String getRequest_id() {
        return this.request_id;
    }

    public final String getResult_code() {
        return this.result_code;
    }

    public final Long getServer_time() {
        return this.server_time;
    }

    public final void setRequest_id(String str) {
        this.request_id = str;
    }

    public final void setResult_code(String str) {
        this.result_code = str;
    }

    public final void setServer_time(Long l) {
        this.server_time = l;
    }
}
