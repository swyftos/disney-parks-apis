package com.disney.wdpro.service.model;

import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: compiled from: Media.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/service/model/Media;", "Ljava/io/Serializable;", "url", "", "(Ljava/lang/String;)V", "type", "getType", "()Ljava/lang/String;", "getUrl", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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
