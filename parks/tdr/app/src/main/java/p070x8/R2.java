package p070x8;

import D8.C;
import Ea.b;
import d8.i;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.InformationResponseV4;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p066w8.h;

/* JADX INFO: compiled from: NewsActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lx8/R2;", "", "Ld8/i;", "newsLogic", "<init>", "(Ld8/i;)V", "Lkotlin/Function0;", "Lw8/h;", "LD8/C;", "d", "()LKa/a;", "", "id", "h", "(J)LKa/a;", "f", "a", "Ld8/i;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class R2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final i newsLogic;

    /* JADX INFO: compiled from: NewsActionCreator.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lx8/R2$a;", "Lw8/i;", "", "<init>", "(Ljava/lang/String;I)V", "a", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public enum a implements p066w8.i {
        UPDATE,
        IGNORE;

        private static final /* synthetic */ Ea.a d = b.a(a());
    }

    public R2(i newsLogic) {
        C1346t.f(newsLogic, "newsLogic");
        this.newsLogic = newsLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException */
    public static final h e(R2 r2) throws ServerErrorException {
        InformationResponseV4 informationResponseV4 = (InformationResponseV4) r2.newsLogic.h().requestNews().execute().body();
        if (informationResponseV4 == null) {
            throw new ServerErrorException();
        }
        r2.newsLogic.p(informationResponseV4);
        return new h(new C(u7.a.d, r2.newsLogic.g(), null, 4, null), a.UPDATE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h g(R2 r2, long j) {
        r2.newsLogic.j(j);
        return new h(new C(u7.a.d, r2.newsLogic.g(), null, 4, null), a.UPDATE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h i(R2 r2, long j) {
        r2.newsLogic.l(j);
        return new h(new C(u7.a.d, r2.newsLogic.g(), null, 4, null), a.UPDATE);
    }

    public final Ka.a<h<C>> d() {
        return new Ka.a() { // from class: x8.Q2
            @Override // Ka.a
            public final Object invoke() {
                return R2.e(this.a);
            }
        };
    }

    public final Ka.a<h<C>> f(final long id) {
        return new Ka.a() { // from class: x8.O2
            @Override // Ka.a
            public final Object invoke() {
                return R2.g(this.a, id);
            }
        };
    }

    public final Ka.a<h<C>> h(final long id) {
        return new Ka.a() { // from class: x8.P2
            @Override // Ka.a
            public final Object invoke() {
                return R2.i(this.a, id);
            }
        };
    }
}
