package rv;

import com.disney.wdpro.hawkeye.domain.media.mbp.db.HawkeyeTokenListConverter;

/* JADX INFO: loaded from: classes37.dex */
public final class g implements jm0.e<HawkeyeTokenListConverter> {
    private final d module;

    private g(d dVar) {
        this.module = dVar;
    }

    public static g a(d dVar) {
        return new g(dVar);
    }

    public static HawkeyeTokenListConverter c(d dVar) {
        return (HawkeyeTokenListConverter) jm0.i.e(dVar.c());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HawkeyeTokenListConverter get() {
        return c(this.module);
    }
}
