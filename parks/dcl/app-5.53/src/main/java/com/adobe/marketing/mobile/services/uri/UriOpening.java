package com.adobe.marketing.mobile.services.uri;

import kotlin.Metadata;

/* JADX INFO: compiled from: UriOpening.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/adobe/marketing/mobile/services/uri/UriOpening;", "", "openUri", "", "uri", "", "setUriHandler", "", "handler", "Lcom/adobe/marketing/mobile/services/uri/URIHandler;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface UriOpening {
    boolean openUri(String uri);

    void setUriHandler(URIHandler handler);
}
