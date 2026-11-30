package ev;

import android.content.Context;

/* JADX INFO: loaded from: classes31.dex */
public final class e implements tk0.e<com.disney.wdpro.hawkeye.domain.media.mbp.db.b> {
    private final tk0.j<Context> contextProvider;
    private final c module;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.db.d> tokenListConverterProvider;

    private e(c cVar, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.db.d> jVar2) {
        this.module = cVar;
        this.contextProvider = jVar;
        this.tokenListConverterProvider = jVar2;
    }

    public static e a(c cVar, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.db.d> jVar2) {
        return new e(cVar, jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.domain.media.mbp.db.b c(c cVar, Context context, com.disney.wdpro.hawkeye.domain.media.mbp.db.d dVar) {
        return (com.disney.wdpro.hawkeye.domain.media.mbp.db.b) tk0.i.e(cVar.b(context, dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.media.mbp.db.b get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.db.d) this.tokenListConverterProvider.get());
    }
}
