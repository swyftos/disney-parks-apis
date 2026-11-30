package kw;

import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes3.dex */
public final class v implements jm0.e<OkHttpClient> {
    private final s module;

    private v(s sVar) {
        this.module = sVar;
    }

    public static v a(s sVar) {
        return new v(sVar);
    }

    public static OkHttpClient c(s sVar) {
        return (OkHttpClient) jm0.i.e(sVar.c());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OkHttpClient get() {
        return c(this.module);
    }
}
