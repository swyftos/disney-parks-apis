package si;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import gj.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0019\b&\u0018\u0000  2\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ^\u0010\u0014\u001a\u00020\u00112O\u0010\u0013\u001aK\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\tj\u0002`\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\"\u0010#\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\b\"\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010%R\u0016\u0010*\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)Rc\u0010-\u001aO\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\tj\u0004\u0018\u0001`\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0014\u00100\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010/R\u0014\u00101\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010/¨\u00062"}, d2 = {"Lsi/a;", ResidentOffersDataFactory.EMPTY_STRING, "Lgj/f;", "debouncer", "<init>", "(Lgj/f;)V", ResidentOffersDataFactory.EMPTY_STRING, "g", "()Z", "Lkotlin/Function3;", ResidentOffersDataFactory.EMPTY_STRING, "Lkotlin/ParameterName;", "name", "dx", "dy", ResidentOffersDataFactory.EMPTY_STRING, "dt", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/contentsquare/android/core/communication/analytics/exposuremetrics/scroll/ScrollWatcherListener;", "listener", "k", "(Lkotlin/jvm/functions/Function3;)V", "i", "()V", "d", ResidentOffersDataFactory.EMPTY_STRING, "toString", "()Ljava/lang/String;", "a", "Lgj/f;", "b", "Z", "h", "j", "(Z)V", "isMain", "c", "I", "lastViewScrollXNotified", "lastViewScrollYNotified", "e", "J", "startScrollTime", "f", "Lkotlin/jvm/functions/Function3;", "scrollListener", "lastScrollTime", "()I", "viewScrollX", "viewScrollY", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final f debouncer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private boolean isMain;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int lastViewScrollXNotified;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int lastViewScrollYNotified;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private long startScrollTime;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private Function3<? super Integer, ? super Integer, ? super Long, Unit> scrollListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private long lastScrollTime;

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", ResidentOffersDataFactory.EMPTY_STRING, "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function3<Integer, Integer, Long, Unit> l;
        final /* synthetic */ int p;
        final /* synthetic */ int q;
        final /* synthetic */ long r;
        final /* synthetic */ a s;
        final /* synthetic */ int t;
        final /* synthetic */ int u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function3<? super Integer, ? super Integer, ? super Long, Unit> function3, int i, int i2, long j, a aVar, int i3, int i4) {
            super(0);
            this.l = function3;
            this.p = i;
            this.q = i2;
            this.r = j;
            this.s = aVar;
            this.t = i3;
            this.u = i4;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m64invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m64invoke() {
            this.l.invoke(Integer.valueOf(this.p), Integer.valueOf(this.q), Long.valueOf(this.r));
            this.s.lastViewScrollXNotified = this.t;
            this.s.lastViewScrollYNotified = this.u;
            this.s.startScrollTime = 0L;
        }
    }

    public a(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "debouncer");
        this.debouncer = fVar;
    }

    public void d() {
        this.startScrollTime = 0L;
        this.lastScrollTime = 0L;
    }

    public abstract int e();

    public abstract int f();

    public final boolean g() {
        return System.currentTimeMillis() - this.lastScrollTime < 300;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsMain() {
        return this.isMain;
    }

    public void i() {
        Function3<? super Integer, ? super Integer, ? super Long, Unit> function3 = this.scrollListener;
        if (function3 != null) {
            if (this.startScrollTime == 0) {
                this.startScrollTime = System.currentTimeMillis();
            }
            int iE = e();
            int iF = f();
            int i = iE - this.lastViewScrollXNotified;
            int i2 = iF - this.lastViewScrollYNotified;
            if (i == 0 && i2 == 0) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - this.startScrollTime;
            this.lastScrollTime = jCurrentTimeMillis;
            this.debouncer.c(new b(function3, i, i2, j, this, iE, iF));
        }
    }

    public final void j(boolean z) {
        this.isMain = z;
    }

    public final void k(Function3<? super Integer, ? super Integer, ? super Long, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.scrollListener = listener;
        i();
    }

    @NotNull
    public String toString() {
        return getClass().getSimpleName() + "(viewScrollX=" + e() + ", viewScrollY=" + f() + ", isMain=" + this.isMain + ')';
    }
}
