package a1;

import j3.Placeholder;
import j3.TextLayoutInput;
import j3.TextLayoutResult;
import j3.TextStyle;
import j3.h3;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p009p0.i3;
import p009p0.l3;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001:\u0001?Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001e\u0010\u001fJe\u0010!\u001a\u00020 2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0014\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b%\u0010$J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020 2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010-\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b-\u0010.J'\u00103\u001a\u0002022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010/\u001a\u00020\u00172\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u0002052\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b6\u00107J\u001f\u00108\u001a\u0002002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b8\u00109J%\u0010:\u001a\u00020\n*\u0004\u0018\u0001022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020 H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020 H\u0002¢\u0006\u0004\b>\u0010=R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010ER\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010DR\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010DR$\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010FR\u0018\u0010I\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010HR\u0016\u0010L\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010KR.\u0010S\u001a\u0004\u0018\u00010M2\b\u0010N\u001a\u0004\u0018\u00010M8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b%\u0010O\u001a\u0004\b?\u0010P\"\u0004\bQ\u0010RR$\u0010\u0005\u001a\u00020\u00042\u0006\u0010N\u001a\u00020\u00048\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b:\u0010T\"\u0004\bU\u0010VR\u0018\u0010X\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010WR\u0018\u0010Z\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010YR\u0018\u0010\\\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010[R\u0016\u0010]\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010DR\u0016\u0010^\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010DR\u001c\u0010a\u001a\b\u0018\u00010_R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010`R(\u0010g\u001a\u00020b8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b-\u0010K\u0012\u0004\bf\u0010=\u001a\u0004\bc\u0010d\"\u0004\be\u0010,R\u0011\u0010i\u001a\u0002028F¢\u0006\u0006\u001a\u0004\bC\u0010hR\u0013\u0010j\u001a\u0004\u0018\u0001028F¢\u0006\u0006\u001a\u0004\bA\u0010h¨\u0006k"}, d2 = {"La1/f;", "", "Lj3/e;", "text", "Lj3/g3;", "style", "Ln3/m$b;", "fontFamilyResolver", "Lu3/v;", "overflow", "", "softWrap", "", "maxLines", "minLines", "", "Lj3/e$d;", "Lj3/j0;", "placeholders", "Lp0/i3;", "autoSize", "<init>", "(Lj3/e;Lj3/g3;Ln3/m$b;IZIILjava/util/List;Lp0/i3;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lx3/b;", "constraints", "Lx3/t;", "layoutDirection", "f", "(JLx3/t;)Z", "width", "d", "(ILx3/t;)I", "", "q", "(Lj3/e;Lj3/g3;Ln3/m$b;IZIILjava/util/List;Lp0/i3;)V", "i", "(Lx3/t;)I", "j", "", "toString", "()Ljava/lang/String;", "La1/b;", "op", "l", "(J)V", "r", "(JLx3/t;)J", "finalConstraints", "Lj3/t;", "multiParagraph", "Lj3/b3;", "p", "(Lx3/t;JLj3/t;)Lj3/b3;", "Lj3/w;", "n", "(Lx3/t;)Lj3/w;", "e", "(JLx3/t;)Lj3/t;", "k", "(Lj3/b3;JLx3/t;)Z", "g", "()V", "h", "a", "Lj3/e;", "b", "Ln3/m$b;", "c", "I", "Z", "Ljava/util/List;", "La1/d;", "La1/d;", "mMinLinesConstrainer", "La1/a;", "J", "lastDensity", "Lx3/d;", "value", "Lx3/d;", "()Lx3/d;", "m", "(Lx3/d;)V", "density", "Lj3/g3;", "o", "(Lj3/g3;)V", "Lj3/w;", "paragraphIntrinsics", "Lx3/t;", "intrinsicsLayoutDirection", "Lj3/b3;", "layoutCache", "cachedIntrinsicHeightInputWidth", "cachedIntrinsicHeight", "La1/f$a;", "La1/f$a;", "_textAutoSizeLayoutScope", "", "getHistoryFlag$foundation_release", "()J", "setHistoryFlag$foundation_release", "getHistoryFlag$foundation_release$annotations", "historyFlag", "()Lj3/b3;", "textLayoutResult", "layoutOrNull", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiParagraphLayoutCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiParagraphLayoutCache.kt\nandroidx/compose/foundation/text/modifiers/MultiParagraphLayoutCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,532:1\n1#2:533\n30#3:534\n80#4:535\n*S KotlinDebug\n*F\n+ 1 MultiParagraphLayoutCache.kt\nandroidx/compose/foundation/text/modifiers/MultiParagraphLayoutCache\n*L\n274#1:534\n274#1:535\n*E\n"})
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private j3.e text;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private n3.m.b fontFamilyResolver;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int overflow;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean softWrap;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int maxLines;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int minLines;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private List<j3.e.Range<Placeholder>> placeholders;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private d mMinLinesConstrainer;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private long lastDensity;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private x3.d density;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private TextStyle style;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private j3.w paragraphIntrinsics;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private x3.t intrinsicsLayoutDirection;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private TextLayoutResult layoutCache;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int cachedIntrinsicHeightInputWidth;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private int cachedIntrinsicHeight;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private a _textAutoSizeLayoutScope;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private long historyFlag;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"La1/f$a;", "", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class a implements x3.d {
    }

    public /* synthetic */ f(j3.e eVar, TextStyle textStyle, n3.m.b bVar, int i6, boolean z5, int i7, int i8, List list, i3 i3Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, textStyle, bVar, i6, z5, i7, i8, list, i3Var);
    }

    private final j3.t e(long constraints, x3.t layoutDirection) {
        j3.w wVarN = n(layoutDirection);
        return new j3.t(wVarN, c.a(constraints, this.softWrap, this.overflow, wVarN.b()), c.b(this.softWrap, this.overflow, this.maxLines), this.overflow, null);
    }

    private final void g() {
        this.paragraphIntrinsics = null;
        this.layoutCache = null;
        this.cachedIntrinsicHeight = -1;
        this.cachedIntrinsicHeightInputWidth = -1;
        this._textAutoSizeLayoutScope = null;
    }

    private final void h() {
        l(b.INSTANCE.d());
        this.paragraphIntrinsics = null;
        this.layoutCache = null;
        this.cachedIntrinsicHeight = -1;
        this.cachedIntrinsicHeightInputWidth = -1;
    }

    private final boolean k(TextLayoutResult textLayoutResult, long j6, x3.t tVar) {
        if (textLayoutResult == null || textLayoutResult.getMultiParagraph().getIntrinsics().c() || tVar != textLayoutResult.getLayoutInput().getLayoutDirection()) {
            return true;
        }
        if (x3.b.f(j6, textLayoutResult.getLayoutInput().getConstraints())) {
            return false;
        }
        return x3.b.l(j6) != x3.b.l(textLayoutResult.getLayoutInput().getConstraints()) || x3.b.n(j6) != x3.b.n(textLayoutResult.getLayoutInput().getConstraints()) || ((float) x3.b.k(j6)) < textLayoutResult.getMultiParagraph().getHeight() || textLayoutResult.getMultiParagraph().getDidExceedMaxLines();
    }

    private final void l(long op) {
        this.historyFlag = op | (this.historyFlag << 2);
    }

    private final j3.w n(x3.t layoutDirection) {
        j3.w wVar = this.paragraphIntrinsics;
        if (wVar == null || layoutDirection != this.intrinsicsLayoutDirection || wVar.c()) {
            this.intrinsicsLayoutDirection = layoutDirection;
            j3.e eVar = this.text;
            TextStyle textStyleD = h3.d(this.style, layoutDirection);
            x3.d dVar = this.density;
            Intrinsics.checkNotNull(dVar);
            n3.m.b bVar = this.fontFamilyResolver;
            List<j3.e.Range<Placeholder>> listEmptyList = this.placeholders;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            wVar = new j3.w(eVar, textStyleD, listEmptyList, dVar, bVar);
        }
        this.paragraphIntrinsics = wVar;
        return wVar;
    }

    private final void o(TextStyle textStyle) {
        boolean zH = textStyle.H(this.style);
        this.style = textStyle;
        if (zH) {
            return;
        }
        h();
    }

    private final TextLayoutResult p(x3.t layoutDirection, long finalConstraints, j3.t multiParagraph) {
        float fMin = Math.min(multiParagraph.getIntrinsics().b(), multiParagraph.getWidth());
        j3.e eVar = this.text;
        TextStyle textStyle = this.style;
        List<j3.e.Range<Placeholder>> listEmptyList = this.placeholders;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        int i6 = this.maxLines;
        boolean z5 = this.softWrap;
        int i7 = this.overflow;
        x3.d dVar = this.density;
        Intrinsics.checkNotNull(dVar);
        return new TextLayoutResult(new TextLayoutInput(eVar, textStyle, listEmptyList, i6, z5, i7, dVar, layoutDirection, this.fontFamilyResolver, finalConstraints, (DefaultConstructorMarker) null), multiParagraph, x3.c.d(finalConstraints, x3.r.c((((long) l3.a(multiParagraph.getHeight())) & 4294967295L) | (((long) l3.a(fMin)) << 32))), null);
    }

    private final long r(long constraints, x3.t layoutDirection) {
        d.Companion companion = d.INSTANCE;
        d dVar = this.mMinLinesConstrainer;
        TextStyle textStyle = this.style;
        x3.d dVar2 = this.density;
        Intrinsics.checkNotNull(dVar2);
        d dVarA = companion.a(dVar, layoutDirection, textStyle, dVar2, this.fontFamilyResolver);
        this.mMinLinesConstrainer = dVarA;
        return dVarA.c(constraints, this.minLines);
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final x3.d getDensity() {
        return this.density;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final TextLayoutResult getLayoutCache() {
        return this.layoutCache;
    }

    @NotNull
    public final TextLayoutResult c() {
        TextLayoutResult textLayoutResult = this.layoutCache;
        if (textLayoutResult != null) {
            return textLayoutResult;
        }
        throw new IllegalStateException("Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: " + this);
    }

    public final int d(int width, @NotNull x3.t layoutDirection) {
        int i6 = this.cachedIntrinsicHeightInputWidth;
        int i7 = this.cachedIntrinsicHeight;
        if (width == i6 && i6 != -1) {
            return i7;
        }
        long jA = x3.c.a(0, width, 0, Integer.MAX_VALUE);
        if (this.minLines > 1) {
            jA = r(jA, layoutDirection);
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(l3.a(e(jA, layoutDirection).getHeight()), x3.b.m(jA));
        this.cachedIntrinsicHeightInputWidth = width;
        this.cachedIntrinsicHeight = iCoerceAtLeast;
        return iCoerceAtLeast;
    }

    public final boolean f(long constraints, @NotNull x3.t layoutDirection) {
        l(b.INSTANCE.a());
        if (this.minLines > 1) {
            constraints = r(constraints, layoutDirection);
        }
        if (k(this.layoutCache, constraints, layoutDirection)) {
            this.layoutCache = p(layoutDirection, constraints, e(constraints, layoutDirection));
            return true;
        }
        TextLayoutResult textLayoutResult = this.layoutCache;
        Intrinsics.checkNotNull(textLayoutResult);
        if (x3.b.f(constraints, textLayoutResult.getLayoutInput().getConstraints())) {
            return false;
        }
        TextLayoutResult textLayoutResult2 = this.layoutCache;
        Intrinsics.checkNotNull(textLayoutResult2);
        this.layoutCache = p(layoutDirection, constraints, textLayoutResult2.getMultiParagraph());
        return true;
    }

    public final int i(@NotNull x3.t layoutDirection) {
        return l3.a(n(layoutDirection).b());
    }

    public final int j(@NotNull x3.t layoutDirection) {
        return l3.a(n(layoutDirection).a());
    }

    public final void m(@Nullable x3.d dVar) {
        x3.d dVar2 = this.density;
        long jD = dVar != null ? a1.a.d(dVar) : a1.a.INSTANCE.a();
        if (dVar2 == null) {
            this.density = dVar;
            this.lastDensity = jD;
        } else if (dVar == null || !a1.a.e(this.lastDensity, jD)) {
            this.density = dVar;
            this.lastDensity = jD;
            l(b.INSTANCE.b());
            g();
        }
    }

    public final void q(@NotNull j3.e text, @NotNull TextStyle style, @NotNull n3.m.b fontFamilyResolver, int overflow, boolean softWrap, int maxLines, int minLines, @Nullable List<j3.e.Range<Placeholder>> placeholders, @Nullable i3 autoSize) {
        this.text = text;
        o(style);
        this.fontFamilyResolver = fontFamilyResolver;
        this.overflow = overflow;
        this.softWrap = softWrap;
        this.maxLines = maxLines;
        this.minLines = minLines;
        this.placeholders = placeholders;
        l(b.INSTANCE.c());
        g();
    }

    @NotNull
    public String toString() {
        TextLayoutInput layoutInput;
        StringBuilder sb = new StringBuilder();
        sb.append("MultiParagraphLayoutCache(textLayoutResult=");
        Object objA = "null";
        sb.append(this.layoutCache != null ? "<TextLayoutResult>" : "null");
        sb.append(", lastDensity=");
        sb.append((Object) a1.a.h(this.lastDensity));
        sb.append(", history=");
        sb.append(this.historyFlag);
        sb.append(", constraints=");
        TextLayoutResult textLayoutResult = this.layoutCache;
        if (textLayoutResult != null && (layoutInput = textLayoutResult.getLayoutInput()) != null) {
            objA = x3.b.a(layoutInput.getConstraints());
        }
        sb.append(objA);
        sb.append(')');
        return sb.toString();
    }

    private f(j3.e eVar, TextStyle textStyle, n3.m.b bVar, int i6, boolean z5, int i7, int i8, List<j3.e.Range<Placeholder>> list, i3 i3Var) {
        this.text = eVar;
        this.fontFamilyResolver = bVar;
        this.overflow = i6;
        this.softWrap = z5;
        this.maxLines = i7;
        this.minLines = i8;
        this.placeholders = list;
        this.lastDensity = a1.a.INSTANCE.a();
        this.style = textStyle;
        this.cachedIntrinsicHeightInputWidth = -1;
        this.cachedIntrinsicHeight = -1;
    }
}
