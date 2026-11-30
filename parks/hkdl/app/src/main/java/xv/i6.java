package xv;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class i6 implements dl0.e<com.disney.wdpro.commons.settings.b> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<ap.f> decryptionHandlerProvider;
    private final dl0.j<jw.g> hkdlEnvironmentInstanceCreatorProvider;
    private final dl0.j<jw.j> hkdlSecretConfigProvider;
    private final a6 module;

    private i6(a6 a6Var, dl0.j<Context> jVar, dl0.j<jw.j> jVar2, dl0.j<ap.f> jVar3, dl0.j<jw.g> jVar4) {
        this.module = a6Var;
        this.contextProvider = jVar;
        this.hkdlSecretConfigProvider = jVar2;
        this.decryptionHandlerProvider = jVar3;
        this.hkdlEnvironmentInstanceCreatorProvider = jVar4;
    }

    public static i6 a(a6 a6Var, dl0.j<Context> jVar, dl0.j<jw.j> jVar2, dl0.j<ap.f> jVar3, dl0.j<jw.g> jVar4) {
        return new i6(a6Var, jVar, jVar2, jVar3, jVar4);
    }

    public static com.disney.wdpro.commons.settings.b c(a6 a6Var, Context context, jw.j jVar, ap.f fVar, jw.g gVar) {
        return (com.disney.wdpro.commons.settings.b) dl0.i.e(a6Var.h(context, jVar, fVar, gVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.settings.b get() {
        return c(this.module, (Context) this.contextProvider.get(), (jw.j) this.hkdlSecretConfigProvider.get(), (ap.f) this.decryptionHandlerProvider.get(), (jw.g) this.hkdlEnvironmentInstanceCreatorProvider.get());
    }
}
