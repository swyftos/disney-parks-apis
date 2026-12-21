package com.disney.cruise.disneycruise.hybrid.plugin;

import com.braze.Constants;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NativeOfflineSDUICmdData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/cruise/disneycruise/hybrid/plugin/NativeOfflineSDUICmdData;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", Constants.BRAZE_WEBVIEW_URL_EXTRA, "Ljava/lang/String;", "getUrl", "Lcom/google/gson/JsonObject;", Guest.DATA, "Lcom/google/gson/JsonObject;", "getData", "()Lcom/google/gson/JsonObject;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class NativeOfflineSDUICmdData {
    private final JsonObject data;
    private final String url;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NativeOfflineSDUICmdData)) {
            return false;
        }
        NativeOfflineSDUICmdData nativeOfflineSDUICmdData = (NativeOfflineSDUICmdData) other;
        return Intrinsics.areEqual(this.url, nativeOfflineSDUICmdData.url) && Intrinsics.areEqual(this.data, nativeOfflineSDUICmdData.data);
    }

    public int hashCode() {
        return (this.url.hashCode() * 31) + this.data.hashCode();
    }

    public String toString() {
        return "NativeOfflineSDUICmdData(url=" + this.url + ", data=" + this.data + ")";
    }

    public final String getUrl() {
        return this.url;
    }

    public final JsonObject getData() {
        return this.data;
    }
}
