package p296w8;

import Ca.e;
import Da.b;
import p036c8.i;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p283v8.ActionCreate;
import p335z8.J;
import p337za.G;
import p337za.s;

/* JADX INFO: renamed from: w8.s3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NewsDetailScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lw8/s3;", "", "Lc8/i;", "newsLogic", "<init>", "(Lc8/i;)V", "", "newsId", "Lv8/b;", "b", "(J)Lv8/b;", "a", "Lc8/i;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C5590s3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i newsLogic;

    /* JADX INFO: renamed from: w8.s3$a */
    /* JADX INFO: compiled from: NewsDetailScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.NewsDetailScreenActionCreator$getNews$1", f = "NewsDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class a extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59617j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ long f59619l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(long j10, e<? super a> eVar) {
            super(1, eVar);
            this.f59619l = j10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return C5590s3.this.new a(this.f59619l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.f59617j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new J.NewsGot(C5590s3.this.newsLogic.f(this.f59619l));
        }
    }

    public C5590s3(i newsLogic) {
        C4448t.f(newsLogic, "newsLogic");
        this.newsLogic = newsLogic;
    }

    public final ActionCreate b(long newsId) {
        return new ActionCreate(new a(newsId, null));
    }
}
