package il;

import com.disney.hkdlcore.domain.UiConfigUseCase;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class b implements dl0.e<a> {
    private final dl0.j<UiConfigUseCase> a;

    private b(dl0.j<UiConfigUseCase> jVar) {
        this.a = jVar;
    }

    public static b a(dl0.j<UiConfigUseCase> jVar) {
        return new b(jVar);
    }

    public static a c(UiConfigUseCase uiConfigUseCase) {
        return new a(uiConfigUseCase);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((UiConfigUseCase) this.a.get());
    }
}
