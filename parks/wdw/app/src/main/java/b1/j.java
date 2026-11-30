package b1;

import b1.j;
import j3.TextLayoutResult;
import j3.e3;
import j3.f3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p009p0.d3;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u000e\n\u0002\b\u0005\b!\u0018\u0000 f*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002:\u0001%B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001e\u0010\u0019\u001a\u00020\u0017*\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0082\u0010¢\u0006\u0004\b\u0019\u0010\u001aJ\u001e\u0010\u001b\u001a\u00020\u0017*\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0082\u0010¢\u0006\u0004\b\u001b\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\u0017*\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u001d\u0010\u001d\u001a\u00020\u0017*\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001aJ\u001b\u0010\u001f\u001a\u00020\u0017*\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001f\u0010\u001aJ\u000f\u0010 \u001a\u00020\u0017H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u0017H\u0002¢\u0006\u0004\b#\u0010!J\u0017\u0010%\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u0017H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020'2\u0006\u0010$\u001a\u00020\u0017H\u0004¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020'2\u0006\u0010*\u001a\u00020\u00172\u0006\u0010+\u001a\u00020\u0017H\u0004¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00028\u0000¢\u0006\u0004\b.\u0010\u0010J\r\u0010/\u001a\u00028\u0000¢\u0006\u0004\b/\u0010\u0010J\r\u00100\u001a\u00028\u0000¢\u0006\u0004\b0\u0010\u0010J\r\u00101\u001a\u00028\u0000¢\u0006\u0004\b1\u0010\u0010J&\u00105\u001a\u00028\u00002\u0017\u00104\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020'02¢\u0006\u0002\b3¢\u0006\u0004\b5\u00106J&\u00107\u001a\u00028\u00002\u0017\u00104\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020'02¢\u0006\u0002\b3¢\u0006\u0004\b7\u00106J\r\u00108\u001a\u00020\u0017¢\u0006\u0004\b8\u0010!J\r\u00109\u001a\u00020\u0017¢\u0006\u0004\b9\u0010!J\r\u0010:\u001a\u00020\u0017¢\u0006\u0004\b:\u0010!J\r\u0010;\u001a\u00028\u0000¢\u0006\u0004\b;\u0010\u0010J\r\u0010<\u001a\u00028\u0000¢\u0006\u0004\b<\u0010\u0010J\r\u0010=\u001a\u00028\u0000¢\u0006\u0004\b=\u0010\u0010J\r\u0010>\u001a\u00028\u0000¢\u0006\u0004\b>\u0010\u0010J\u000f\u0010?\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\bA\u0010@J\r\u0010B\u001a\u00028\u0000¢\u0006\u0004\bB\u0010\u0010J\r\u0010C\u001a\u00028\u0000¢\u0006\u0004\bC\u0010\u0010J\r\u0010D\u001a\u00028\u0000¢\u0006\u0004\bD\u0010\u0010J\r\u0010E\u001a\u00028\u0000¢\u0006\u0004\bE\u0010\u0010J\u000f\u0010F\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\bF\u0010@J\r\u0010G\u001a\u00028\u0000¢\u0006\u0004\bG\u0010\u0010J\u000f\u0010H\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\bH\u0010@J\r\u0010I\u001a\u00028\u0000¢\u0006\u0004\bI\u0010\u0010J\r\u0010J\u001a\u00028\u0000¢\u0006\u0004\bJ\u0010\u0010J\r\u0010K\u001a\u00028\u0000¢\u0006\u0004\bK\u0010\u0010J\r\u0010\u0001\u001a\u00028\u0000¢\u0006\u0004\b\u0001\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010L\u001a\u0004\bM\u0010NR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b5\u00101\u001a\u0004\bO\u0010PR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b7\u0010Q\u001a\u0004\bR\u0010SR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b/\u0010T\u001a\u0004\bU\u0010VR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\"\u0010^\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u00101\u001a\u0004\b[\u0010P\"\u0004\b\\\u0010]R\"\u0010a\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010L\u001a\u0004\bW\u0010N\"\u0004\b_\u0010`R\u0014\u0010e\u001a\u00020b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bc\u0010d¨\u0006g"}, d2 = {"Lb1/j;", "T", "", "Lj3/e;", "originalText", "Lj3/e3;", "originalSelection", "Lj3/b3;", "layoutResult", "Lo3/i0;", "offsetMapping", "Lb1/n2;", "state", "<init>", "(Lj3/e;JLj3/b3;Lo3/i0;Lb1/n2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "G", "()Lb1/j;", "D", "F", "I", "", "y", "()Z", "", "currentOffset", "n", "(Lj3/b3;I)I", "s", "j", "g", "linesAmount", "z", "W", "()I", "Y", "X", "offset", "a", "(I)I", "", "U", "(I)V", "start", "end", "V", "(II)V", "S", "d", "B", "J", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "or", "b", "(Lkotlin/jvm/functions/Function1;)Lb1/j;", "c", "r", "q", "l", "M", "L", "C", "K", "m", "()Ljava/lang/Integer;", "u", "H", "E", "R", "A", "i", "Q", "f", "N", "O", "P", "Lj3/e;", "getOriginalText", "()Lj3/e;", "getOriginalSelection-d9O1mEE", "()J", "Lj3/b3;", "getLayoutResult", "()Lj3/b3;", "Lo3/i0;", "p", "()Lo3/i0;", "e", "Lb1/n2;", "w", "()Lb1/n2;", "v", "setSelection-5zc-tL8", "(J)V", "selection", "setAnnotatedString", "(Lj3/e;)V", "annotatedString", "", "x", "()Ljava/lang/String;", "text", "h", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextPreparedSelection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/selection/BaseTextPreparedSelection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,413:1\n73#1,9:414\n73#1,9:423\n73#1,9:432\n73#1,9:441\n73#1,9:450\n73#1,9:459\n73#1,9:468\n73#1,9:477\n73#1,9:486\n73#1,9:495\n73#1,9:504\n73#1,9:513\n73#1,7:522\n81#1:530\n73#1,9:531\n73#1,9:540\n73#1,9:549\n75#1,7:558\n75#1,7:565\n73#1,9:572\n73#1,9:581\n73#1,9:590\n73#1,9:599\n75#1,7:608\n1#2:529\n30#3:615\n53#4,3:616\n*S KotlinDebug\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/selection/BaseTextPreparedSelection\n*L\n92#1:414,9\n94#1:423,9\n96#1:432,9\n104#1:441,9\n113#1:450,9\n126#1:459,9\n158#1:468,9\n163#1:477,9\n168#1:486,9\n170#1:495,9\n172#1:504,9\n180#1:513,9\n190#1:522,7\n190#1:530\n194#1:531,9\n196#1:540,9\n204#1:549,9\n213#1:558,7\n216#1:565,7\n220#1:572,9\n224#1:581,9\n226#1:590,9\n234#1:599,9\n244#1:608,7\n322#1:615\n322#1:616,3\n*E\n"})
public abstract class j<T extends j<T>> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f7919i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j3.e originalText;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long originalSelection;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final TextLayoutResult layoutResult;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final o3.i0 offsetMapping;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final n2 state;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private long selection;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private j3.e annotatedString;

    public /* synthetic */ j(j3.e eVar, long j6, TextLayoutResult textLayoutResult, o3.i0 i0Var, n2 n2Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, j6, textLayoutResult, i0Var, n2Var);
    }

    private final T D() {
        int iL;
        getState().b();
        if (x().length() > 0 && (iL = l()) != -1) {
            U(iL);
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    private final T F() {
        Integer numM;
        getState().b();
        if (x().length() > 0 && (numM = m()) != null) {
            U(numM.intValue());
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    private final T G() {
        int iQ;
        getState().b();
        if (x().length() > 0 && (iQ = q()) != -1) {
            U(iQ);
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    private final T I() {
        Integer numU;
        getState().b();
        if (x().length() > 0 && (numU = u()) != null) {
            U(numU.intValue());
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    private final int W() {
        return this.offsetMapping.originalToTransformed(e3.i(this.selection));
    }

    private final int X() {
        return this.offsetMapping.originalToTransformed(e3.k(this.selection));
    }

    private final int Y() {
        return this.offsetMapping.originalToTransformed(e3.l(this.selection));
    }

    private final int a(int offset) {
        return RangesKt.coerceAtMost(offset, x().length() - 1);
    }

    private final int g(TextLayoutResult textLayoutResult, int i6) {
        return this.offsetMapping.transformedToOriginal(textLayoutResult.o(textLayoutResult.q(i6), true));
    }

    static /* synthetic */ int h(j jVar, TextLayoutResult textLayoutResult, int i6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLineEndByOffsetForLayout");
        }
        if ((i7 & 1) != 0) {
            i6 = jVar.X();
        }
        return jVar.g(textLayoutResult, i6);
    }

    private final int j(TextLayoutResult textLayoutResult, int i6) {
        return this.offsetMapping.transformedToOriginal(textLayoutResult.u(textLayoutResult.q(i6)));
    }

    static /* synthetic */ int k(j jVar, TextLayoutResult textLayoutResult, int i6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLineStartByOffsetForLayout");
        }
        if ((i7 & 1) != 0) {
            i6 = jVar.Y();
        }
        return jVar.j(textLayoutResult, i6);
    }

    private final int n(TextLayoutResult textLayoutResult, int i6) {
        while (i6 < this.originalText.length()) {
            long jC = textLayoutResult.C(a(i6));
            if (e3.i(jC) > i6) {
                return this.offsetMapping.transformedToOriginal(e3.i(jC));
            }
            i6++;
        }
        return this.originalText.length();
    }

    static /* synthetic */ int o(j jVar, TextLayoutResult textLayoutResult, int i6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getNextWordOffsetForLayout");
        }
        if ((i7 & 1) != 0) {
            i6 = jVar.W();
        }
        return jVar.n(textLayoutResult, i6);
    }

    private final int s(TextLayoutResult textLayoutResult, int i6) {
        while (i6 > 0) {
            long jC = textLayoutResult.C(a(i6));
            if (e3.n(jC) < i6) {
                return this.offsetMapping.transformedToOriginal(e3.n(jC));
            }
            i6--;
        }
        return 0;
    }

    static /* synthetic */ int t(j jVar, TextLayoutResult textLayoutResult, int i6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPrevWordOffset");
        }
        if ((i7 & 1) != 0) {
            i6 = jVar.W();
        }
        return jVar.s(textLayoutResult, i6);
    }

    private final boolean y() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        return (textLayoutResult != null ? textLayoutResult.y(W()) : null) != u3.i.Rtl;
    }

    private final int z(TextLayoutResult textLayoutResult, int i6) {
        int iW = W();
        if (this.state.getCachedX() == null) {
            this.state.c(Float.valueOf(textLayoutResult.e(iW).getLeft()));
        }
        int iQ = textLayoutResult.q(iW) + i6;
        if (iQ < 0) {
            return 0;
        }
        if (iQ >= textLayoutResult.n()) {
            return x().length();
        }
        float fM = textLayoutResult.m(iQ) - 1;
        Float cachedX = this.state.getCachedX();
        Intrinsics.checkNotNull(cachedX);
        float fFloatValue = cachedX.floatValue();
        if ((y() && fFloatValue >= textLayoutResult.t(iQ)) || (!y() && fFloatValue <= textLayoutResult.s(iQ))) {
            return textLayoutResult.o(iQ, true);
        }
        return this.offsetMapping.transformedToOriginal(textLayoutResult.x(h2.e.e((((long) Float.floatToRawIntBits(cachedX.floatValue())) << 32) | (((long) Float.floatToRawIntBits(fM)) & 4294967295L))));
    }

    @NotNull
    public final T A() {
        TextLayoutResult textLayoutResult;
        if (x().length() > 0 && (textLayoutResult = this.layoutResult) != null) {
            U(z(textLayoutResult, 1));
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    public final T B() {
        getState().b();
        if (x().length() > 0) {
            if (y()) {
                G();
            } else {
                D();
            }
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    public final T C() {
        getState().b();
        if (x().length() > 0) {
            if (y()) {
                I();
            } else {
                F();
            }
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    public final T E() {
        getState().b();
        if (x().length() > 0) {
            int iA = d3.a(x(), e3.k(this.selection));
            if (iA == e3.k(this.selection) && iA != x().length()) {
                iA = d3.a(x(), iA + 1);
            }
            U(iA);
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    public final T H() {
        getState().b();
        if (x().length() > 0) {
            int iB = d3.b(x(), e3.l(this.selection));
            if (iB == e3.l(this.selection) && iB != 0) {
                iB = d3.b(x(), iB - 1);
            }
            U(iB);
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    public final T J() {
        getState().b();
        if (x().length() > 0) {
            if (y()) {
                D();
            } else {
                G();
            }
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    public final T K() {
        getState().b();
        if (x().length() > 0) {
            if (y()) {
                F();
            } else {
                I();
            }
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    public final T L() {
        getState().b();
        if (x().length() > 0) {
            U(x().length());
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    public final T M() {
        getState().b();
        if (x().length() > 0) {
            U(0);
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    public final T N() {
        Integer numF;
        getState().b();
        if (x().length() > 0 && (numF = f()) != null) {
            U(numF.intValue());
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    public final T O() {
        getState().b();
        if (x().length() > 0) {
            if (y()) {
                Q();
            } else {
                N();
            }
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    public final T P() {
        getState().b();
        if (x().length() > 0) {
            if (y()) {
                N();
            } else {
                Q();
            }
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    public final T Q() {
        Integer numI;
        getState().b();
        if (x().length() > 0 && (numI = i()) != null) {
            U(numI.intValue());
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    public final T R() {
        TextLayoutResult textLayoutResult;
        if (x().length() > 0 && (textLayoutResult = this.layoutResult) != null) {
            U(z(textLayoutResult, -1));
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    public final T S() {
        getState().b();
        if (x().length() > 0) {
            V(0, x().length());
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    public final T T() {
        if (x().length() > 0) {
            this.selection = f3.b(e3.n(this.originalSelection), e3.i(this.selection));
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    protected final void U(int offset) {
        V(offset, offset);
    }

    protected final void V(int start, int end) {
        this.selection = f3.b(start, end);
    }

    @NotNull
    public final T b(@NotNull Function1<? super T, Unit> or) {
        getState().b();
        if (x().length() > 0) {
            if (e3.h(this.selection)) {
                Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
                or.invoke(this);
            } else if (y()) {
                U(e3.l(this.selection));
            } else {
                U(e3.k(this.selection));
            }
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    public final T c(@NotNull Function1<? super T, Unit> or) {
        getState().b();
        if (x().length() > 0) {
            if (e3.h(this.selection)) {
                Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
                or.invoke(this);
            } else if (y()) {
                U(e3.k(this.selection));
            } else {
                U(e3.l(this.selection));
            }
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    public final T d() {
        getState().b();
        if (x().length() > 0) {
            U(e3.i(this.selection));
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final j3.e getAnnotatedString() {
        return this.annotatedString;
    }

    @Nullable
    public final Integer f() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult != null) {
            return Integer.valueOf(h(this, textLayoutResult, 0, 1, null));
        }
        return null;
    }

    @Nullable
    public final Integer i() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult != null) {
            return Integer.valueOf(k(this, textLayoutResult, 0, 1, null));
        }
        return null;
    }

    public final int l() {
        return p009p0.e3.c(this.annotatedString.getText(), e3.i(this.selection));
    }

    @Nullable
    public final Integer m() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult != null) {
            return Integer.valueOf(o(this, textLayoutResult, 0, 1, null));
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: p, reason: from getter */
    public final o3.i0 getOffsetMapping() {
        return this.offsetMapping;
    }

    public final int q() {
        return p009p0.e3.d(this.annotatedString.getText(), e3.i(this.selection));
    }

    public final int r() {
        return p009p0.e3.b(this.annotatedString.getText(), e3.i(this.selection), -1);
    }

    @Nullable
    public final Integer u() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult != null) {
            return Integer.valueOf(t(this, textLayoutResult, 0, 1, null));
        }
        return null;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final long getSelection() {
        return this.selection;
    }

    @NotNull
    /* JADX INFO: renamed from: w, reason: from getter */
    public final n2 getState() {
        return this.state;
    }

    @NotNull
    public final String x() {
        return this.annotatedString.getText();
    }

    private j(j3.e eVar, long j6, TextLayoutResult textLayoutResult, o3.i0 i0Var, n2 n2Var) {
        this.originalText = eVar;
        this.originalSelection = j6;
        this.layoutResult = textLayoutResult;
        this.offsetMapping = i0Var;
        this.state = n2Var;
        this.selection = j6;
        this.annotatedString = eVar;
    }
}
