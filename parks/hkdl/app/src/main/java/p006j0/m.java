package p006j0;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.v;
import com.baidu.location.LocationConst;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import p002c0.j1;
import u2.c0;
import u2.e;
import u2.f;
import u3.t;
import v2.g;
import v2.h;
import v2.i;
import w2.e0;
import w2.h0;
import w2.k;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 82\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001.B'\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\t*\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\u00020\t*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\t*\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u0011J#\u0010\"\u001a\u00020\u001f*\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010!J:\u0010(\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010#2\u0006\u0010\u0014\u001a\u00020\u000f2\u0019\u0010'\u001a\u0015\u0012\u0004\u0012\u00020%\u0012\u0006\u0012\u0004\u0018\u00018\u00000$¢\u0006\u0002\b&H\u0016¢\u0006\u0004\b(\u0010)J-\u0010+\u001a\u00020*2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b+\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00107\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00069"}, d2 = {"Lj0/m;", "Landroidx/compose/ui/Modifier$c;", "Lv2/h;", "Lu2/e;", "Lw2/e0;", "Lj0/n;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Lj0/k;", "beyondBoundsInfo", "", "reverseLayout", "Lc0/j1;", "orientation", "<init>", "(Lj0/n;Lj0/k;ZLc0/j1;)V", "Lu2/e$b;", "Q2", "(I)Z", "Lj0/k$a;", "currentInterval", "direction", "O2", "(Lj0/k$a;I)Lj0/k$a;", "P2", "(Lj0/k$a;I)Z", "R2", "Landroidx/compose/ui/layout/m;", "Lu2/c0;", "measurable", "Lu3/b;", "constraints", "Lu2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lu2/c0;J)Lu2/e0;", "measure", "T", "Lkotlin/Function1;", "Lu2/e$a;", "Lkotlin/ExtensionFunctionType;", "block", "c1", "(ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "T2", "a", "Lj0/n;", "b", "Lj0/k;", "c", "Z", "d", "Lc0/j1;", "Lv2/g;", "W", "()Lv2/g;", "providedValues", "e", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class m extends Modifier.c implements h, e, e0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f17466f = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final a f17467g = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private n state;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private k beyondBoundsInfo;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean reverseLayout;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private j1 orientation;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"j0/m$a", "Lu2/e$a;", "", "a", "Z", "()Z", "hasMoreContent", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final boolean hasMoreContent;

        a() {
        }

        @Override // u2.e.a
        /* JADX INFO: renamed from: a, reason: from getter */
        public boolean getHasMoreContent() {
            return this.hasMoreContent;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f17473a;

        static {
            int[] iArr = new int[t.values().length];
            try {
                iArr[t.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[t.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f17473a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"j0/m$d", "Lu2/e$a;", "", "a", "()Z", "hasMoreContent", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d implements e.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<k.Interval> f17475b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f17476c;

        d(Ref.ObjectRef<k.Interval> objectRef, int i6) {
            this.f17475b = objectRef;
            this.f17476c = i6;
        }

        @Override // u2.e.a
        /* JADX INFO: renamed from: a */
        public boolean getHasMoreContent() {
            return m.this.P2((k.Interval) this.f17475b.element, this.f17476c);
        }
    }

    public m(n nVar, k kVar, boolean z6, j1 j1Var) {
        this.state = nVar;
        this.beyondBoundsInfo = kVar;
        this.reverseLayout = z6;
        this.orientation = j1Var;
    }

    private final k.Interval O2(k.Interval currentInterval, int direction) {
        int start = currentInterval.getStart();
        int end = currentInterval.getEnd();
        if (Q2(direction)) {
            end++;
        } else {
            start--;
        }
        return this.beyondBoundsInfo.a(start, end);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean P2(k.Interval interval, int i6) {
        if (R2(i6)) {
            return false;
        }
        if (Q2(i6)) {
            return interval.getEnd() < this.state.getItemCount() - 1;
        }
        return interval.getStart() > 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final boolean Q2(int i6) throws NoWhenBranchMatchedException, KotlinNothingValueException {
        e.b.Companion companion = e.b.INSTANCE;
        if (e.b.h(i6, companion.c())) {
            return false;
        }
        if (e.b.h(i6, companion.b())) {
            return true;
        }
        if (e.b.h(i6, companion.a())) {
            return this.reverseLayout;
        }
        if (e.b.h(i6, companion.d())) {
            return !this.reverseLayout;
        }
        if (e.b.h(i6, companion.e())) {
            int i7 = c.f17473a[k.o(this).ordinal()];
            if (i7 == 1) {
                return this.reverseLayout;
            }
            if (i7 == 2) {
                return !this.reverseLayout;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!e.b.h(i6, companion.f())) {
            androidx.compose.foundation.lazy.layout.d.c();
            throw new KotlinNothingValueException();
        }
        int i8 = c.f17473a[k.o(this).ordinal()];
        if (i8 == 1) {
            return !this.reverseLayout;
        }
        if (i8 == 2) {
            return this.reverseLayout;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final boolean R2(int i6) throws KotlinNothingValueException {
        e.b.Companion companion = e.b.INSTANCE;
        if (e.b.h(i6, companion.a()) || e.b.h(i6, companion.d())) {
            return this.orientation == j1.Horizontal;
        }
        if (e.b.h(i6, companion.e()) || e.b.h(i6, companion.f())) {
            return this.orientation == j1.Vertical;
        }
        if (e.b.h(i6, companion.c()) || e.b.h(i6, companion.b())) {
            return false;
        }
        androidx.compose.foundation.lazy.layout.d.c();
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S2(v vVar, v.a aVar) {
        v.a.J(aVar, vVar, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    public final void T2(n state, k beyondBoundsInfo, boolean reverseLayout, j1 orientation) {
        this.state = state;
        this.beyondBoundsInfo = beyondBoundsInfo;
        this.reverseLayout = reverseLayout;
        this.orientation = orientation;
    }

    @Override // v2.h
    public g W() {
        return i.b(TuplesKt.to(f.a(), this));
    }

    @Override // u2.e
    public <T> T c1(int direction, Function1<? super e.a, ? extends T> block) {
        if (this.state.getItemCount() <= 0 || !this.state.d() || !getIsAttached()) {
            return (T) block.invoke(f17467g);
        }
        int iC = Q2(direction) ? this.state.c() : this.state.b();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = this.beyondBoundsInfo.a(iC, iC);
        int iCoerceAtMost = RangesKt.coerceAtMost(this.state.a() * 2, this.state.getItemCount());
        T t6 = null;
        int i6 = 0;
        while (t6 == null && P2((k.Interval) objectRef.element, direction) && i6 < iCoerceAtMost) {
            k.Interval intervalO2 = O2((k.Interval) objectRef.element, direction);
            this.beyondBoundsInfo.e((k.Interval) objectRef.element);
            objectRef.element = intervalO2;
            i6++;
            h0.d(this);
            t6 = (T) block.invoke(new d(objectRef, direction));
        }
        this.beyondBoundsInfo.e((k.Interval) objectRef.element);
        h0.d(this);
        return t6;
    }

    @Override // w2.e0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public u2.e0 mo3measure3p2s80s(androidx.compose.ui.layout.m mVar, c0 c0Var, long j6) {
        final v vVarN0 = c0Var.n0(j6);
        return androidx.compose.ui.layout.m.q1(mVar, vVarN0.getWidth(), vVarN0.getHeight(), null, new Function1() { // from class: j0.l
            public final Object invoke(Object obj) {
                return m.S2(vVarN0, (v.a) obj);
            }
        }, 4, null);
    }
}
