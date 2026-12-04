package p002ab;

import Ca.e;
import Ca.i;
import Xa.C0550n;
import Xa.C0554p;
import Xa.C0572y0;
import Xa.InterfaceC0529c0;
import Xa.InterfaceC0568w0;
import java.util.Arrays;
import kotlin.j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p007cb.B;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.coroutines.jvm.internal.d;
import p032kotlin.coroutines.jvm.internal.f;
import p032kotlin.coroutines.jvm.internal.h;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import p079za.r;
import p079za.s;

/* JADX INFO: compiled from: SharedFlow.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0012\u0004\u0012\u00028\u00000\u00052\b\u0012\u0004\u0012\u00028\u00000\u0006:\u0001CB\u001f\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ9\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u001d2\u0010\u0010\u001e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u001d2\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\"J\u0018\u0010#\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00132\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J/\u0010-\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u00162\u0006\u0010+\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\u0016H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0013H\u0002¢\u0006\u0004\b/\u0010\u0015J\u0019\u00101\u001a\u0004\u0018\u00010\u00052\u0006\u00100\u001a\u00020\u0003H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00162\u0006\u00100\u001a\u00020\u0003H\u0002¢\u0006\u0004\b3\u00104J\u0019\u00106\u001a\u0004\u0018\u00010\u00052\u0006\u00105\u001a\u00020\u0016H\u0002¢\u0006\u0004\b6\u00107J\u0018\u00108\u001a\u00020\u00132\u0006\u00100\u001a\u00020\u0003H\u0082@¢\u0006\u0004\b8\u00109J3\u0010<\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010:0\u001d2\u0014\u0010;\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010:0\u001dH\u0002¢\u0006\u0004\b<\u0010=J\u001e\u0010A\u001a\u00020@2\f\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000>H\u0096@¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0004\bC\u0010\u0011J\u0018\u0010D\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00028\u0000H\u0096@¢\u0006\u0004\bD\u0010$J\u000f\u0010E\u001a\u00020\u0016H\u0000¢\u0006\u0004\bE\u0010FJ%\u0010\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010:0\u001d2\u0006\u0010G\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0001\u0010HJ\u000f\u0010I\u001a\u00020\u0003H\u0014¢\u0006\u0004\bI\u0010JJ\u001f\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u001d2\u0006\u0010K\u001a\u00020\u0007H\u0014¢\u0006\u0004\bL\u0010MJ-\u0010R\u001a\b\u0012\u0004\u0012\u00028\u00000Q2\u0006\u0010O\u001a\u00020N2\u0006\u0010P\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bR\u0010SR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010UR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR \u0010[\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010]\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u00106R\u0016\u0010_\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u00106R\u0016\u0010a\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010UR\u0016\u0010c\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010UR\u0014\u0010d\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bU\u0010FR\u0014\u0010g\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\be\u0010fR\u0014\u0010i\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bh\u0010fR\u0014\u0010k\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bj\u0010FR\u0014\u0010m\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bl\u0010F¨\u0006n"}, d2 = {"Lab/u;", "T", "Lbb/a;", "Lab/w;", "Lab/o;", "", "Lbb/j;", "", "replay", "bufferCapacity", "LZa/a;", "onBufferOverflow", "<init>", "(IILZa/a;)V", "value", "", "O", "(Ljava/lang/Object;)Z", "P", "Lza/G;", "C", "()V", "", "newHead", "z", "(J)V", "item", "F", "(Ljava/lang/Object;)V", "", "curBuffer", "curSize", "newSize", "N", "([Ljava/lang/Object;II)[Ljava/lang/Object;", "E", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "Lab/u$a;", "emitter", "w", "(Lab/u$a;)V", "newReplayIndex", "newMinCollectorIndex", "newBufferEndIndex", "newQueueEndIndex", "S", "(JJJJ)V", "x", "slot", "R", "(Lab/w;)Ljava/lang/Object;", "Q", "(Lab/w;)J", "index", "J", "(J)Ljava/lang/Object;", "v", "(Lab/w;LCa/e;)Ljava/lang/Object;", "LCa/e;", "resumesIn", "G", "([LCa/e;)[LCa/e;", "Lab/e;", "collector", "", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "a", "emit", "U", "()J", "oldIndex", "(J)[LCa/e;", "A", "()Lab/w;", "size", "B", "(I)[Lab/w;", "LCa/i;", "context", "capacity", "Lab/d;", "b", "(LCa/i;ILZa/a;)Lab/d;", "d", "I", "e", "f", "LZa/a;", "g", "[Ljava/lang/Object;", "buffer", "h", "replayIndex", "i", "minCollectorIndex", "j", "bufferSize", "k", "queueSize", "head", "L", "()I", "replaySize", "M", "totalSize", "H", "bufferEndIndex", "K", "queueEndIndex", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public class u<T> extends kotlin.a<w> implements o<T>, d, j<T> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int replay;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int bufferCapacity;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Za.a onBufferOverflow;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Object[] buffer;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private long replayIndex;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private long minCollectorIndex;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int bufferSize;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private int queueSize;

    /* JADX INFO: compiled from: SharedFlow.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B3\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lab/u$a;", "LXa/c0;", "Lab/u;", "flow", "", "index", "", "value", "LCa/e;", "Lza/G;", "cont", "<init>", "(Lab/u;JLjava/lang/Object;LCa/e;)V", "g", "()V", "a", "Lab/u;", "b", "J", "c", "Ljava/lang/Object;", "d", "LCa/e;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    private static final class a implements InterfaceC0529c0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final u<?> flow;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public long index;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Object value;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final e<G> cont;

        /* JADX WARN: Multi-variable type inference failed */
        public a(u<?> uVar, long j, Object obj, e<? super G> eVar) {
            this.flow = uVar;
            this.index = j;
            this.value = obj;
            this.cont = eVar;
        }

        @Override // Xa.InterfaceC0529c0
        public void g() {
            this.flow.w(this);
        }
    }

    /* JADX INFO: compiled from: SharedFlow.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Za.a.values().length];
            try {
                iArr[Za.a.SUSPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Za.a.DROP_LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Za.a.DROP_OLDEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: SharedFlow.kt */
    @f(c = "kotlinx.coroutines.flow.SharedFlowImpl", f = "SharedFlow.kt", l = {387, 394, 397}, m = "collect$suspendImpl")
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class c<T> extends d {
        Object j;
        Object k;
        Object l;
        Object m;
        /* synthetic */ Object n;
        final /* synthetic */ u<T> o;
        int p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(u<T> uVar, e<? super c> eVar) {
            super(eVar);
            this.o = uVar;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.n = obj;
            this.p |= Integer.MIN_VALUE;
            return u.y(this.o, null, this);
        }
    }

    public u(int i, int i2, Za.a aVar) {
        this.replay = i;
        this.bufferCapacity = i2;
        this.onBufferOverflow = aVar;
    }

    private final void C() {
        Object[] objArr = this.buffer;
        C1346t.c(objArr);
        v.g(objArr, I(), null);
        this.bufferSize--;
        long jI = I() + 1;
        if (this.replayIndex < jI) {
            this.replayIndex = jI;
        }
        if (this.minCollectorIndex < jI) {
            z(jI);
        }
    }

    static /* synthetic */ <T> Object D(u<T> uVar, T t, e<? super G> eVar) throws Throwable {
        if (uVar.a(t)) {
            return G.a;
        }
        Object objE = uVar.E(t, eVar);
        return objE == Da.b.f() ? objE : G.a;
    }

    private final Object E(T t, e<? super G> eVar) throws Throwable {
        u<T> uVar;
        Throwable th;
        e<G>[] eVarArrG;
        a aVar;
        C0550n c0550n = new C0550n(Da.b.c(eVar), 1);
        c0550n.E();
        e<G>[] eVarArrG2 = kotlin.b.a;
        synchronized (this) {
            try {
                if (O(t)) {
                    try {
                        r.Companion companion = r.INSTANCE;
                        c0550n.resumeWith(r.b(G.a));
                        eVarArrG = G(eVarArrG2);
                        aVar = null;
                        uVar = this;
                    } catch (Throwable th2) {
                        th = th2;
                        uVar = this;
                        throw th;
                    }
                } else {
                    uVar = this;
                    try {
                        aVar = new a(uVar, I() + ((long) M()), t, c0550n);
                        uVar.F(aVar);
                        uVar.queueSize++;
                        if (uVar.bufferCapacity == 0) {
                            eVarArrG2 = uVar.G(eVarArrG2);
                        }
                        eVarArrG = eVarArrG2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                }
                if (aVar != null) {
                    C0554p.a(c0550n, aVar);
                }
                for (e<G> eVar2 : eVarArrG) {
                    if (eVar2 != null) {
                        r.Companion companion2 = r.INSTANCE;
                        eVar2.resumeWith(r.b(G.a));
                    }
                }
                Object objY = c0550n.y();
                if (objY == Da.b.f()) {
                    h.c(eVar);
                }
                return objY == Da.b.f() ? objY : G.a;
            } catch (Throwable th4) {
                th = th4;
                uVar = this;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(Object item) {
        int iM = M();
        Object[] objArrN = this.buffer;
        if (objArrN == null) {
            objArrN = N(null, 0, 2);
        } else if (iM >= objArrN.length) {
            objArrN = N(objArrN, iM, objArrN.length * 2);
        }
        v.g(objArrN, I() + ((long) iM), item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [Ca.e<za.G>[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final e<G>[] G(e<G>[] resumesIn) {
        kotlin.c[] cVarArr;
        w wVar;
        e<? super G> eVar;
        int length = resumesIn.length;
        if (((kotlin.a) this).nCollectors != 0 && (cVarArr = ((kotlin.a) this).slots) != null) {
            int length2 = cVarArr.length;
            int i = 0;
            while (i < length2) {
                kotlin.c cVar = cVarArr[i];
                if (cVar == null || (eVar = (wVar = (w) cVar).cont) == null || Q(wVar) < 0) {
                    resumesIn = resumesIn;
                } else {
                    if (length >= resumesIn.length) {
                        resumesIn = resumesIn;
                        resumesIn = resumesIn;
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) resumesIn, Math.max(2, resumesIn.length * 2));
                        C1346t.e(objArrCopyOf, "copyOf(...)");
                        resumesIn = objArrCopyOf;
                    }
                    resumesIn = resumesIn;
                    resumesIn = resumesIn;
                    ((e[]) resumesIn)[length] = eVar;
                    wVar.cont = null;
                    length++;
                }
                i++;
                resumesIn = resumesIn;
            }
            resumesIn = resumesIn;
        }
        return (e[]) resumesIn;
    }

    private final long H() {
        return I() + ((long) this.bufferSize);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long I() {
        return Math.min(this.minCollectorIndex, this.replayIndex);
    }

    private final Object J(long index) {
        Object[] objArr = this.buffer;
        C1346t.c(objArr);
        Object objF = v.f(objArr, index);
        return objF instanceof a ? ((a) objF).value : objF;
    }

    private final long K() {
        return I() + ((long) this.bufferSize) + ((long) this.queueSize);
    }

    private final int L() {
        return (int) ((I() + ((long) this.bufferSize)) - this.replayIndex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int M() {
        return this.bufferSize + this.queueSize;
    }

    private final Object[] N(Object[] curBuffer, int curSize, int newSize) {
        if (newSize <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr = new Object[newSize];
        this.buffer = objArr;
        if (curBuffer != null) {
            long jI = I();
            for (int i = 0; i < curSize; i++) {
                long j = ((long) i) + jI;
                v.g(objArr, j, v.f(curBuffer, j));
            }
        }
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean O(T value) {
        if (getNCollectors() == 0) {
            return P(value);
        }
        if (this.bufferSize >= this.bufferCapacity && this.minCollectorIndex <= this.replayIndex) {
            int i = b.a[this.onBufferOverflow.ordinal()];
            if (i == 1) {
                return false;
            }
            if (i == 2) {
                return true;
            }
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        F(value);
        int i2 = this.bufferSize + 1;
        this.bufferSize = i2;
        if (i2 > this.bufferCapacity) {
            C();
        }
        if (L() > this.replay) {
            S(this.replayIndex + 1, this.minCollectorIndex, H(), K());
        }
        return true;
    }

    private final boolean P(T value) {
        if (this.replay == 0) {
            return true;
        }
        F(value);
        int i = this.bufferSize + 1;
        this.bufferSize = i;
        if (i > this.replay) {
            C();
        }
        this.minCollectorIndex = I() + ((long) this.bufferSize);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long Q(w slot) {
        long j = slot.index;
        if (j >= H() && (this.bufferCapacity > 0 || j > I() || this.queueSize == 0)) {
            return -1L;
        }
        return j;
    }

    private final Object R(w slot) {
        Object obj;
        e<G>[] eVarArrT = kotlin.b.a;
        synchronized (this) {
            try {
                long jQ = Q(slot);
                if (jQ < 0) {
                    obj = v.a;
                } else {
                    long j = slot.index;
                    Object objJ = J(jQ);
                    slot.index = jQ + 1;
                    eVarArrT = T(j);
                    obj = objJ;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (e<G> eVar : eVarArrT) {
            if (eVar != null) {
                r.Companion companion = r.INSTANCE;
                eVar.resumeWith(r.b(G.a));
            }
        }
        return obj;
    }

    private final void S(long newReplayIndex, long newMinCollectorIndex, long newBufferEndIndex, long newQueueEndIndex) {
        long jMin = Math.min(newMinCollectorIndex, newReplayIndex);
        for (long jI = I(); jI < jMin; jI++) {
            Object[] objArr = this.buffer;
            C1346t.c(objArr);
            v.g(objArr, jI, null);
        }
        this.replayIndex = newReplayIndex;
        this.minCollectorIndex = newMinCollectorIndex;
        this.bufferSize = (int) (newBufferEndIndex - jMin);
        this.queueSize = (int) (newQueueEndIndex - newBufferEndIndex);
    }

    private final Object v(w wVar, e<? super G> eVar) {
        C0550n c0550n = new C0550n(Da.b.c(eVar), 1);
        c0550n.E();
        synchronized (this) {
            try {
                if (Q(wVar) < 0) {
                    wVar.cont = c0550n;
                } else {
                    r.Companion companion = r.INSTANCE;
                    c0550n.resumeWith(r.b(G.a));
                }
                G g = G.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objY = c0550n.y();
        if (objY == Da.b.f()) {
            h.c(eVar);
        }
        return objY == Da.b.f() ? objY : G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(a emitter) {
        synchronized (this) {
            if (emitter.index < I()) {
                return;
            }
            Object[] objArr = this.buffer;
            C1346t.c(objArr);
            if (v.f(objArr, emitter.index) != emitter) {
                return;
            }
            v.g(objArr, emitter.index, v.a);
            x();
            G g = G.a;
        }
    }

    private final void x() {
        if (this.bufferCapacity != 0 || this.queueSize > 1) {
            Object[] objArr = this.buffer;
            C1346t.c(objArr);
            while (this.queueSize > 0 && v.f(objArr, (I() + ((long) M())) - 1) == v.a) {
                this.queueSize--;
                v.g(objArr, I() + ((long) M()), null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0092, code lost:
    
        if (((p002ab.B) r9).b(r0) == r1) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ <T> Object y(u<T> uVar, e<? super T> eVar, e<?> eVar2) throws Throwable {
        c cVar;
        u<T> uVar2;
        Throwable th;
        w wVar;
        e<? super T> eVar3;
        InterfaceC0568w0 interfaceC0568w0;
        e eVar4;
        if (eVar2 instanceof c) {
            cVar = (c) eVar2;
            int i = cVar.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.p = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(uVar, eVar2);
            }
        } else {
            cVar = new c(uVar, eVar2);
        }
        Object obj = cVar.n;
        Object objF = Da.b.f();
        int i2 = cVar.p;
        if (i2 != 0) {
            if (i2 == 1) {
                wVar = (w) cVar.l;
                e<? super T> eVar5 = (e) cVar.k;
                u<T> uVar3 = (u) cVar.j;
                try {
                    s.b(obj);
                    eVar3 = eVar5;
                    uVar = uVar3;
                    try {
                        interfaceC0568w0 = (InterfaceC0568w0) cVar.getContext().get(InterfaceC0568w0.INSTANCE);
                        eVar4 = eVar3;
                    } catch (Throwable th2) {
                        uVar2 = uVar;
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    uVar2 = uVar3;
                }
            } else {
                if (i2 != 2 && i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                InterfaceC0568w0 interfaceC0568w1 = (InterfaceC0568w0) cVar.m;
                wVar = (w) cVar.l;
                e eVar6 = (e) cVar.k;
                uVar2 = (u) cVar.j;
                try {
                    s.b(obj);
                    eVar4 = eVar6;
                    interfaceC0568w0 = interfaceC0568w1;
                    uVar = uVar2;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            uVar2.i(wVar);
            throw th;
        }
        s.b(obj);
        w wVarF = uVar.f();
        try {
            if (eVar instanceof B) {
                cVar.j = uVar;
                cVar.k = eVar;
                cVar.l = wVarF;
                cVar.p = 1;
            }
            eVar3 = eVar;
            wVar = wVarF;
            interfaceC0568w0 = (InterfaceC0568w0) cVar.getContext().get(InterfaceC0568w0.INSTANCE);
            eVar4 = eVar3;
        } catch (Throwable th5) {
            uVar2 = uVar;
            th = th5;
            wVar = wVarF;
        }
        while (true) {
            Object objR = uVar.R(wVar);
            if (objR == v.a) {
                cVar.j = uVar;
                cVar.k = eVar4;
                cVar.l = wVar;
                cVar.m = interfaceC0568w0;
                cVar.p = 2;
                if (uVar.v(wVar, cVar) == objF) {
                    break;
                }
            } else {
                if (interfaceC0568w0 != null) {
                    C0572y0.h(interfaceC0568w0);
                }
                cVar.j = uVar;
                cVar.k = eVar4;
                cVar.l = wVar;
                cVar.m = interfaceC0568w0;
                cVar.p = 3;
                if (eVar4.emit(objR, cVar) == objF) {
                    break;
                }
            }
        }
        return objF;
    }

    private final void z(long newHead) {
        kotlin.c[] cVarArr;
        if (((kotlin.a) this).nCollectors != 0 && (cVarArr = ((kotlin.a) this).slots) != null) {
            for (kotlin.c cVar : cVarArr) {
                if (cVar != null) {
                    w wVar = (w) cVar;
                    long j = wVar.index;
                    if (j >= 0 && j < newHead) {
                        wVar.index = newHead;
                    }
                }
            }
        }
        this.minCollectorIndex = newHead;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.a
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public w g() {
        return new w();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.a
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public w[] h(int size) {
        return new w[size];
    }

    public final e<G>[] T(long oldIndex) {
        long j;
        long j2;
        long j3;
        kotlin.c[] cVarArr;
        if (oldIndex > this.minCollectorIndex) {
            return kotlin.b.a;
        }
        long jI = I();
        long j4 = ((long) this.bufferSize) + jI;
        if (this.bufferCapacity == 0 && this.queueSize > 0) {
            j4++;
        }
        if (((kotlin.a) this).nCollectors != 0 && (cVarArr = ((kotlin.a) this).slots) != null) {
            for (kotlin.c cVar : cVarArr) {
                if (cVar != null) {
                    long j5 = ((w) cVar).index;
                    if (j5 >= 0 && j5 < j4) {
                        j4 = j5;
                    }
                }
            }
        }
        if (j4 <= this.minCollectorIndex) {
            return kotlin.b.a;
        }
        long jH = H();
        int iMin = getNCollectors() > 0 ? Math.min(this.queueSize, this.bufferCapacity - ((int) (jH - j4))) : this.queueSize;
        e<G>[] eVarArr = kotlin.b.a;
        long j6 = ((long) this.queueSize) + jH;
        if (iMin > 0) {
            eVarArr = new e[iMin];
            Object[] objArr = this.buffer;
            C1346t.c(objArr);
            j3 = 1;
            long j7 = jH;
            int i = 0;
            while (true) {
                if (jH >= j6) {
                    j = jI;
                    j2 = j4;
                    jH = j7;
                    break;
                }
                Object objF = v.f(objArr, jH);
                j = jI;
                B b2 = v.a;
                if (objF != b2) {
                    C1346t.d(objF, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    a aVar = (a) objF;
                    int i2 = i + 1;
                    j2 = j4;
                    eVarArr[i] = aVar.cont;
                    v.g(objArr, jH, b2);
                    v.g(objArr, j7, aVar.value);
                    long j8 = j7 + 1;
                    if (i2 >= iMin) {
                        jH = j8;
                        break;
                    }
                    i = i2;
                    j7 = j8;
                } else {
                    j2 = j4;
                }
                jH++;
                jI = j;
                j4 = j2;
            }
        } else {
            j = jI;
            j2 = j4;
            j3 = 1;
        }
        e<G>[] eVarArr2 = eVarArr;
        int i3 = (int) (jH - j);
        long j10 = getNCollectors() == 0 ? jH : j2;
        long jMax = Math.max(this.replayIndex, jH - ((long) Math.min(this.replay, i3)));
        if (this.bufferCapacity == 0 && jMax < j6) {
            Object[] objArr2 = this.buffer;
            C1346t.c(objArr2);
            if (C1346t.a(v.f(objArr2, jMax), v.a)) {
                jH += j3;
                jMax += j3;
            }
        }
        S(jMax, j10, jH, j6);
        x();
        return !(eVarArr2.length == 0) ? G(eVarArr2) : eVarArr2;
    }

    public final long U() {
        long j = this.replayIndex;
        if (j < this.minCollectorIndex) {
            this.minCollectorIndex = j;
        }
        return j;
    }

    @Override // p002ab.o
    public boolean a(T value) {
        int i;
        boolean z;
        e<G>[] eVarArrG = kotlin.b.a;
        synchronized (this) {
            if (O(value)) {
                eVarArrG = G(eVarArrG);
                z = true;
            } else {
                z = false;
            }
        }
        for (e<G> eVar : eVarArrG) {
            if (eVar != null) {
                r.Companion companion = r.INSTANCE;
                eVar.resumeWith(r.b(G.a));
            }
        }
        return z;
    }

    @Override // kotlin.j
    public d<T> b(i context, int capacity, Za.a onBufferOverflow) {
        return v.e(this, context, capacity, onBufferOverflow);
    }

    @Override // p002ab.t, p002ab.d
    public Object collect(e<? super T> eVar, e<?> eVar2) {
        return y(this, eVar, eVar2);
    }

    @Override // p002ab.o, p002ab.e
    public Object emit(T t, e<? super G> eVar) {
        return D(this, t, eVar);
    }
}
