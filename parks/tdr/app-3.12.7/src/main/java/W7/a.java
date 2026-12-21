package W7;

import Ca.e;
import Ka.p;
import Xa.C2057k;
import Xa.L;
import jp.tokyodisneyresort.portalapp.utils.Q;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: BackgroundTaskLauncher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"LW7/a;", "", "LXa/L;", "backgroundScope", "<init>", "(LXa/L;)V", "", "tag", "Lkotlin/Function1;", "LCa/e;", "Lza/G;", "task", "a", "(Ljava/lang/String;LKa/l;)V", "LXa/L;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final L backgroundScope;

    /* JADX INFO: renamed from: W7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BackgroundTaskLauncher.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.domain.loading.coroutines.BackgroundTaskLauncher$launch$1", f = "BackgroundTaskLauncher.kt", l = {29}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/L;", "Lza/G;", "<anonymous>", "(LXa/L;)V"}, k = 3, mv = {2, 1, 0})
    static final class C0147a extends l implements p<L, e<? super G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12753j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f12754k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Ka.l<e<? super G>, Object> f12755l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C0147a(String str, Ka.l<? super e<? super G>, ? extends Object> lVar, e<? super C0147a> eVar) {
            super(2, eVar);
            this.f12754k = str;
            this.f12755l = lVar;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(Object obj, e<?> eVar) {
            return new C0147a(this.f12754k, this.f12755l, eVar);
        }

        @Override // Ka.p
        public final Object invoke(L l10, e<? super G> eVar) {
            return ((C0147a) create(l10, eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = Da.b.f();
            int i10 = this.f12753j;
            if (i10 == 0) {
                s.b(obj);
                String str = this.f12754k;
                Ka.l<e<? super G>, Object> lVar = this.f12755l;
                this.f12753j = 1;
                if (Q.c(str, lVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            return G.f62060a;
        }
    }

    public a(L backgroundScope) {
        C4448t.f(backgroundScope, "backgroundScope");
        this.backgroundScope = backgroundScope;
    }

    public final void a(String tag, Ka.l<? super e<? super G>, ? extends Object> task) {
        C4448t.f(tag, "tag");
        C4448t.f(task, "task");
        C2057k.d(this.backgroundScope, null, null, new C0147a(tag, task, null), 3, null);
    }
}
