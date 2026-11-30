package h10;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class b implements dl0.e<a> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<h> enablementPolicyProvider;
    private final dl0.j<k> screenMappingsProvider;
    private final dl0.j<c> sdkProvider;

    private b(dl0.j<Context> jVar, dl0.j<k> jVar2, dl0.j<h> jVar3, dl0.j<c> jVar4) {
        this.contextProvider = jVar;
        this.screenMappingsProvider = jVar2;
        this.enablementPolicyProvider = jVar3;
        this.sdkProvider = jVar4;
    }

    public static b a(dl0.j<Context> jVar, dl0.j<k> jVar2, dl0.j<h> jVar3, dl0.j<c> jVar4) {
        return new b(jVar, jVar2, jVar3, jVar4);
    }

    public static a c(Context context, k kVar, h hVar, c cVar) {
        return new a(context, kVar, hVar, cVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((Context) this.contextProvider.get(), (k) this.screenMappingsProvider.get(), (h) this.enablementPolicyProvider.get(), (c) this.sdkProvider.get());
    }
}
