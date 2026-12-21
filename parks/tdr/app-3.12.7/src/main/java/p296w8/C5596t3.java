package p296w8;

import Ca.e;
import java.io.IOException;
import p036c8.i;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p283v8.ActionCreate;
import p335z8.K;
import p337za.G;
import p337za.s;

/* JADX INFO: renamed from: w8.t3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NewsListScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lw8/t3;", "", "Lc8/i;", "newsLogic", "<init>", "(Lc8/i;)V", "Lv8/b;", "b", "()Lv8/b;", "", "id", "c", "(J)Lv8/b;", "a", "Lc8/i;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C5596t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i newsLogic;

    /* JADX INFO: renamed from: w8.t3$a */
    /* JADX INFO: compiled from: NewsListScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.NewsListScreenActionCreator$loadNewsList$1", f = "NewsListScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class a extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59627j;

        a(e<? super a> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return C5596t3.this.new a(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws IOException {
            Da.b.f();
            if (this.f59627j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            C5596t3.this.newsLogic.r();
            return new K.NewsListGot(C5596t3.this.newsLogic.g());
        }
    }

    /* JADX INFO: renamed from: w8.t3$b */
    /* JADX INFO: compiled from: NewsListScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.NewsListScreenActionCreator$read$1", f = "NewsListScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class b extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59629j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ long f59631l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(long j10, e<? super b> eVar) {
            super(1, eVar);
            this.f59631l = j10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return C5596t3.this.new b(this.f59631l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws IOException {
            Da.b.f();
            if (this.f59629j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            C5596t3.this.newsLogic.l(this.f59631l);
            return new K.NewsListGot(C5596t3.this.newsLogic.g());
        }
    }

    public C5596t3(i newsLogic) {
        C4448t.f(newsLogic, "newsLogic");
        this.newsLogic = newsLogic;
    }

    public final ActionCreate b() {
        return new ActionCreate(new a(null));
    }

    public final ActionCreate c(long id) {
        return new ActionCreate(new b(id, null));
    }
}
