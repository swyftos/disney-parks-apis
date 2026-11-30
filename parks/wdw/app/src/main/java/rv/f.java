package rv;

import android.content.Context;
import com.disney.wdpro.hawkeye.domain.media.mbp.db.HawkeyeTokenListConverter;

/* JADX INFO: loaded from: classes37.dex */
public final class f implements jm0.e<com.disney.wdpro.hawkeye.domain.media.mbp.db.b> {
    private final jm0.j<Context> contextProvider;
    private final d module;
    private final jm0.j<HawkeyeTokenListConverter> tokenListConverterProvider;

    private f(d dVar, jm0.j<Context> jVar, jm0.j<HawkeyeTokenListConverter> jVar2) {
        this.module = dVar;
        this.contextProvider = jVar;
        this.tokenListConverterProvider = jVar2;
    }

    public static f a(d dVar, jm0.j<Context> jVar, jm0.j<HawkeyeTokenListConverter> jVar2) {
        return new f(dVar, jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.domain.media.mbp.db.b c(d dVar, Context context, HawkeyeTokenListConverter hawkeyeTokenListConverter) {
        return (com.disney.wdpro.hawkeye.domain.media.mbp.db.b) jm0.i.e(dVar.b(context, hawkeyeTokenListConverter));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.media.mbp.db.b get() {
        return c(this.module, (Context) this.contextProvider.get(), (HawkeyeTokenListConverter) this.tokenListConverterProvider.get());
    }
}
