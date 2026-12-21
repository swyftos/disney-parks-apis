package com.disney.wdpro.service.model;

import com.braze.Constants;
import com.couchbase.lite.internal.core.C4Constants;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: compiled from: Media.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/service/model/Media;", "Ljava/io/Serializable;", Constants.BRAZE_WEBVIEW_URL_EXTRA, "", "(Ljava/lang/String;)V", "type", "getType", "()Ljava/lang/String;", "getUrl", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class Media implements Serializable {
    private final String type;
    private final String url;

    public Media(String str) {
        this.url = str;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getType() {
        return this.type;
    }
}
