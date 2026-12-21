package p296w8;

import C8.D;
import Ea.b;
import java.io.IOException;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.InformationResponseV4;
import p036c8.i;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p283v8.j;

/* JADX INFO: renamed from: w8.r3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NewsActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lw8/r3;", "", "Lc8/i;", "newsLogic", "<init>", "(Lc8/i;)V", "Lkotlin/Function0;", "Lv8/i;", "LC8/D;", "d", "()LKa/a;", "", "id", "h", "(J)LKa/a;", "f", "a", "Lc8/i;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C5584r3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i newsLogic;

    /* JADX INFO: renamed from: w8.r3$a */
    /* JADX INFO: compiled from: NewsActionCreator.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lw8/r3$a;", "Lv8/j;", "", "<init>", "(Ljava/lang/String;I)V", "a", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum a implements j {
        UPDATE,
        IGNORE;


        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ Ea.a f59604d = b.a(a());
    }

    public C5584r3(i newsLogic) {
        C4448t.f(newsLogic, "newsLogic");
        this.newsLogic = newsLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p283v8.i e(C5584r3 c5584r3) throws ServerErrorException, IOException {
        InformationResponseV4 informationResponseV4Body = c5584r3.newsLogic.getNewsService().requestNews().execute().body();
        if (informationResponseV4Body == null) {
            throw new ServerErrorException(null, null, 3, null);
        }
        c5584r3.newsLogic.p(informationResponseV4Body);
        return new p283v8.i(new D(p217q7.a.SUCCEEDED, c5584r3.newsLogic.g(), null, 4, null), a.UPDATE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p283v8.i g(C5584r3 c5584r3, long j10) throws IOException {
        c5584r3.newsLogic.j(j10);
        return new p283v8.i(new D(p217q7.a.SUCCEEDED, c5584r3.newsLogic.g(), null, 4, null), a.UPDATE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p283v8.i i(C5584r3 c5584r3, long j10) throws IOException {
        c5584r3.newsLogic.l(j10);
        return new p283v8.i(new D(p217q7.a.SUCCEEDED, c5584r3.newsLogic.g(), null, 4, null), a.UPDATE);
    }

    public final Ka.a<p283v8.i<D>> d() {
        return new Ka.a() { // from class: w8.q3
            @Override // Ka.a
            public final Object invoke() {
                return C5584r3.e(this.f59567a);
            }
        };
    }

    public final Ka.a<p283v8.i<D>> f(final long id) {
        return new Ka.a() { // from class: w8.o3
            @Override // Ka.a
            public final Object invoke() {
                return C5584r3.g(this.f59488a, id);
            }
        };
    }

    public final Ka.a<p283v8.i<D>> h(final long id) {
        return new Ka.a() { // from class: w8.p3
            @Override // Ka.a
            public final Object invoke() {
                return C5584r3.i(this.f59540a, id);
            }
        };
    }
}
