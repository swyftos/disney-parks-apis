package xv;

import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class v implements tk0.e<OkHttpClient> {
    private final s module;

    private v(s sVar) {
        this.module = sVar;
    }

    public static v a(s sVar) {
        return new v(sVar);
    }

    public static OkHttpClient c(s sVar) {
        return (OkHttpClient) tk0.i.e(sVar.c());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OkHttpClient get() {
        return c(this.module);
    }
}
