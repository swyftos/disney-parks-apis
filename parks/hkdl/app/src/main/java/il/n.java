package il;

import com.disney.hkdlcore.domain.UiConfigUseCase;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class n implements dl0.e<m> {
    private final dl0.j<UiConfigUseCase> a;

    private n(dl0.j<UiConfigUseCase> jVar) {
        this.a = jVar;
    }

    public static n a(dl0.j<UiConfigUseCase> jVar) {
        return new n(jVar);
    }

    public static m c(UiConfigUseCase uiConfigUseCase) {
        return new m(uiConfigUseCase);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m get() {
        return c((UiConfigUseCase) this.a.get());
    }
}
