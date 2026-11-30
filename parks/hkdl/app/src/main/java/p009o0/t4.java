package p009o0;

import e2.g;
import g3.x2;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import p002c0.j1;
import p008k1.c2;
import p008k1.h3;
import p008k1.l1;
import p008k1.m1;
import p008k1.o1;
import u1.b;
import u1.d0;
import u1.z;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b&\b\u0001\u0018\u0000 #2\u00020\u0001:\u0001\u001bB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bJ-\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019R+\u0010!\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R+\u0010%\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00048F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R+\u0010,\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\"\u00106\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R+\u0010\t\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006<"}, d2 = {"Lo0/t4;", "", "Lc0/j1;", "initialOrientation", "", "initial", "<init>", "(Lc0/j1;F)V", "()V", "orientation", "Le2/g;", "cursorRect", "", "containerSize", "textFieldSize", "", "o", "(Lc0/j1;Le2/g;II)V", "cursorStart", "cursorEnd", "f", "(FFI)V", "Lg3/x2;", "selection", "i", "(J)I", "<set-?>", "a", "Lk1/l1;", "h", "()F", "l", "(F)V", "offset", "b", "g", "k", "maximum", "c", "Lk1/m1;", "getViewportSize", "()I", "n", "(I)V", "viewportSize", "d", "Le2/g;", "previousCursorRect", "e", "J", "getPreviousSelection-d9O1mEE", "()J", "m", "(J)V", "previousSelection", "Lk1/o1;", "j", "()Lc0/j1;", "setOrientation", "(Lc0/j1;)V", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollerPosition\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 3 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,393:1\n81#2:394\n114#2,2:395\n81#2:397\n114#2,2:398\n78#3:400\n111#3,2:401\n85#4:403\n117#4,2:404\n*S KotlinDebug\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollerPosition\n*L\n274#1:394\n274#1:395,2\n280#1:397\n280#1:398,2\n284#1:400\n284#1:401,2\n299#1:403\n299#1:404,2\n*E\n"})
public final class t4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final z<t4, Object> f20462h = b.b(new Function2() { // from class: o0.r4
        public final Object invoke(Object obj, Object obj2) {
            return t4.c((d0) obj, (t4) obj2);
        }
    }, new Function1() { // from class: o0.s4
        public final Object invoke(Object obj) {
            return t4.d((List) obj);
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final l1 offset;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l1 maximum;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final m1 viewportSize;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private g previousCursorRect;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private long previousSelection;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final o1 orientation;

    /* JADX INFO: renamed from: o0.t4$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lo0/t4$a;", "", "<init>", "()V", "Lu1/z;", "Lo0/t4;", "Saver", "Lu1/z;", "a", "()Lu1/z;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final z<t4, Object> a() {
            return t4.f20462h;
        }

        private Companion() {
        }
    }

    public t4(j1 j1Var, float f6) {
        this.offset = c2.a(f6);
        this.maximum = c2.a(0.0f);
        this.viewportSize = h3.a(0);
        this.previousCursorRect = g.INSTANCE.a();
        this.previousSelection = x2.INSTANCE.a();
        this.orientation = androidx.compose.runtime.d0.h(j1Var, androidx.compose.runtime.d0.q());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List c(d0 d0Var, t4 t4Var) {
        return CollectionsKt.listOf(new Object[]{Float.valueOf(t4Var.h()), Boolean.valueOf(t4Var.j() == j1.Vertical)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t4 d(List list) {
        Object obj = list.get(1);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        j1 j1Var = ((Boolean) obj).booleanValue() ? j1.Vertical : j1.Horizontal;
        Object obj2 = list.get(0);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Float");
        return new t4(j1Var, ((Float) obj2).floatValue());
    }

    private final void k(float f6) {
        this.maximum.o(f6);
    }

    private final void n(int i6) {
        this.viewportSize.g(i6);
    }

    public final void f(float cursorStart, float cursorEnd, int containerSize) {
        float f6;
        float fH = h();
        float f7 = containerSize;
        float f8 = fH + f7;
        if (cursorEnd <= f8 && (cursorStart >= fH || cursorEnd - cursorStart <= f7)) {
            f6 = (cursorStart >= fH || cursorEnd - cursorStart > f7) ? 0.0f : cursorStart - fH;
        } else {
            f6 = cursorEnd - f8;
        }
        l(h() + f6);
    }

    public final float g() {
        return this.maximum.a();
    }

    public final float h() {
        return this.offset.a();
    }

    public final int i(long selection) {
        if (x2.n(selection) != x2.n(this.previousSelection)) {
            return x2.n(selection);
        }
        return x2.i(selection) != x2.i(this.previousSelection) ? x2.i(selection) : x2.l(selection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final j1 j() {
        return (j1) this.orientation.getValue();
    }

    public final void l(float f6) {
        this.offset.o(f6);
    }

    public final void m(long j6) {
        this.previousSelection = j6;
    }

    public final void o(j1 orientation, g cursorRect, int containerSize, int textFieldSize) {
        float f6 = textFieldSize - containerSize;
        k(f6);
        if (cursorRect.getLeft() != this.previousCursorRect.getLeft() || cursorRect.getTop() != this.previousCursorRect.getTop()) {
            boolean z6 = orientation == j1.Vertical;
            f(z6 ? cursorRect.getTop() : cursorRect.getLeft(), z6 ? cursorRect.getBottom() : cursorRect.getRight(), containerSize);
            this.previousCursorRect = cursorRect;
        }
        l(RangesKt.coerceIn(h(), 0.0f, f6));
        n(containerSize);
    }

    public /* synthetic */ t4(j1 j1Var, float f6, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(j1Var, (i6 & 2) != 0 ? 0.0f : f6);
    }

    public t4() {
        this(j1.Vertical, 0.0f, 2, null);
    }
}
