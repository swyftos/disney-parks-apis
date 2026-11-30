package w2;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\" \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\" \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000b¨\u0006\u000f"}, d2 = {"Lw2/c;", "", "e", "(Lw2/c;)Z", "w2/d$a", "a", "Lw2/d$a;", "DetachedModifierLocalReadScope", "Lkotlin/Function1;", "", "b", "Lkotlin/jvm/functions/Function1;", "onDrawCacheReadsChanged", "c", "updateModifierLocalConsumer", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f22415a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Function1<w2.c, Unit> f22416b = b.f22418a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Function1<w2.c, Unit> f22417c = c.f22419a;

    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R$\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"w2/d$a", "Lv2/k;", "T", "Lv2/c;", "t", "(Lv2/c;)Ljava/lang/Object;", "current", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements v2.k {
        a() {
        }

        @Override // v2.k
        public <T> T t(v2.c<T> cVar) {
            return (T) cVar.a().invoke();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lw2/c;", "it", "", "a", "(Lw2/c;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends Lambda implements Function1<w2.c, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f22418a = new b();

        b() {
            super(1);
        }

        public final void a(w2.c cVar) {
            cVar.Q2();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((w2.c) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lw2/c;", "it", "", "a", "(Lw2/c;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends Lambda implements Function1<w2.c, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f22419a = new c();

        c() {
            super(1);
        }

        public final void a(w2.c cVar) {
            cVar.U2();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((w2.c) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(w2.c cVar) {
        Modifier.c tail = k.p(cVar).getNodes().getTail();
        Intrinsics.checkNotNull(tail, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
        return ((g2) tail).getAttachHasBeenRun();
    }
}
