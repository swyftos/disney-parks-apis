package z0;

import g3.Placeholder;
import g3.TextLayoutInput;
import g3.TextLayoutResult;
import g3.TextStyle;
import g3.a3;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import p009o0.i3;
import p009o0.l3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001:\u0001?Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001e\u0010\u001fJe\u0010!\u001a\u00020 2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0014\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b%\u0010$J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020 2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010-\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b-\u0010.J'\u00103\u001a\u0002022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010/\u001a\u00020\u00172\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u0002052\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b6\u00107J\u001f\u00108\u001a\u0002002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b8\u00109J%\u0010:\u001a\u00020\n*\u0004\u0018\u0001022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020 H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020 H\u0002¢\u0006\u0004\b>\u0010=R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010ER\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010DR\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010DR$\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010FR\u0018\u0010I\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010HR\u0016\u0010L\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010KR.\u0010S\u001a\u0004\u0018\u00010M2\b\u0010N\u001a\u0004\u0018\u00010M8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b%\u0010O\u001a\u0004\b?\u0010P\"\u0004\bQ\u0010RR$\u0010\u0005\u001a\u00020\u00042\u0006\u0010N\u001a\u00020\u00048\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b:\u0010T\"\u0004\bU\u0010VR\u0018\u0010X\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010WR\u0018\u0010Z\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010YR\u0018\u0010\\\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010[R\u0016\u0010]\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010DR\u0016\u0010^\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010DR\u001c\u0010a\u001a\b\u0018\u00010_R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010`R(\u0010g\u001a\u00020b8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b-\u0010K\u0012\u0004\bf\u0010=\u001a\u0004\bc\u0010d\"\u0004\be\u0010,R\u0011\u0010i\u001a\u0002028F¢\u0006\u0006\u001a\u0004\bC\u0010hR\u0013\u0010j\u001a\u0004\u0018\u0001028F¢\u0006\u0006\u001a\u0004\bA\u0010h¨\u0006k"}, d2 = {"Lz0/f;", "", "Lg3/e;", "text", "Lg3/z2;", "style", "Lk3/l$b;", "fontFamilyResolver", "Lr3/v;", "overflow", "", "softWrap", "", "maxLines", "minLines", "", "Lg3/e$d;", "Lg3/e0;", "placeholders", "Lo0/i3;", "autoSize", "<init>", "(Lg3/e;Lg3/z2;Lk3/l$b;IZIILjava/util/List;Lo0/i3;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lu3/b;", "constraints", "Lu3/t;", "layoutDirection", "f", "(JLu3/t;)Z", "width", "d", "(ILu3/t;)I", "", "q", "(Lg3/e;Lg3/z2;Lk3/l$b;IZIILjava/util/List;Lo0/i3;)V", "i", "(Lu3/t;)I", "j", "", "toString", "()Ljava/lang/String;", "Lz0/b;", "op", "l", "(J)V", "r", "(JLu3/t;)J", "finalConstraints", "Lg3/o;", "multiParagraph", "Lg3/u2;", "p", "(Lu3/t;JLg3/o;)Lg3/u2;", "Lg3/r;", "n", "(Lu3/t;)Lg3/r;", "e", "(JLu3/t;)Lg3/o;", "k", "(Lg3/u2;JLu3/t;)Z", "g", "()V", "h", "a", "Lg3/e;", "b", "Lk3/l$b;", "c", "I", "Z", "Ljava/util/List;", "Lz0/d;", "Lz0/d;", "mMinLinesConstrainer", "Lz0/a;", "J", "lastDensity", "Lu3/d;", "value", "Lu3/d;", "()Lu3/d;", "m", "(Lu3/d;)V", "density", "Lg3/z2;", "o", "(Lg3/z2;)V", "Lg3/r;", "paragraphIntrinsics", "Lu3/t;", "intrinsicsLayoutDirection", "Lg3/u2;", "layoutCache", "cachedIntrinsicHeightInputWidth", "cachedIntrinsicHeight", "Lz0/f$a;", "Lz0/f$a;", "_textAutoSizeLayoutScope", "", "getHistoryFlag$foundation_release", "()J", "setHistoryFlag$foundation_release", "getHistoryFlag$foundation_release$annotations", "historyFlag", "()Lg3/u2;", "textLayoutResult", "layoutOrNull", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiParagraphLayoutCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiParagraphLayoutCache.kt\nandroidx/compose/foundation/text/modifiers/MultiParagraphLayoutCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,532:1\n1#2:533\n30#3:534\n80#4:535\n*S KotlinDebug\n*F\n+ 1 MultiParagraphLayoutCache.kt\nandroidx/compose/foundation/text/modifiers/MultiParagraphLayoutCache\n*L\n274#1:534\n274#1:535\n*E\n"})
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private g3.e text;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private k3.l.b fontFamilyResolver;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int overflow;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean softWrap;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int maxLines;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int minLines;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private List<g3.e.Range<Placeholder>> placeholders;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private d mMinLinesConstrainer;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private long lastDensity;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private u3.d density;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private TextStyle style;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private g3.r paragraphIntrinsics;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private u3.t intrinsicsLayoutDirection;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private TextLayoutResult layoutCache;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int cachedIntrinsicHeightInputWidth;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private int cachedIntrinsicHeight;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private a _textAutoSizeLayoutScope;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private long historyFlag;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lz0/f$a;", "", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class a implements u3.d {
    }

    public /* synthetic */ f(g3.e eVar, TextStyle textStyle, k3.l.b bVar, int i6, boolean z6, int i7, int i8, List list, i3 i3Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, textStyle, bVar, i6, z6, i7, i8, list, i3Var);
    }

    private final g3.o e(long constraints, u3.t layoutDirection) {
        g3.r rVarN = n(layoutDirection);
        return new g3.o(rVarN, c.a(constraints, this.softWrap, this.overflow, rVarN.b()), c.b(this.softWrap, this.overflow, this.maxLines), this.overflow, null);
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

    private final boolean k(TextLayoutResult textLayoutResult, long j6, u3.t tVar) {
        if (textLayoutResult == null || textLayoutResult.getMultiParagraph().getIntrinsics().c() || tVar != textLayoutResult.getLayoutInput().getLayoutDirection()) {
            return true;
        }
        if (u3.b.f(j6, textLayoutResult.getLayoutInput().getConstraints())) {
            return false;
        }
        return u3.b.l(j6) != u3.b.l(textLayoutResult.getLayoutInput().getConstraints()) || u3.b.n(j6) != u3.b.n(textLayoutResult.getLayoutInput().getConstraints()) || ((float) u3.b.k(j6)) < textLayoutResult.getMultiParagraph().getHeight() || textLayoutResult.getMultiParagraph().getDidExceedMaxLines();
    }

    private final void l(long op) {
        this.historyFlag = op | (this.historyFlag << 2);
    }

    private final g3.r n(u3.t layoutDirection) {
        g3.r rVar = this.paragraphIntrinsics;
        if (rVar == null || layoutDirection != this.intrinsicsLayoutDirection || rVar.c()) {
            this.intrinsicsLayoutDirection = layoutDirection;
            g3.e eVar = this.text;
            TextStyle textStyleD = a3.d(this.style, layoutDirection);
            u3.d dVar = this.density;
            Intrinsics.checkNotNull(dVar);
            k3.l.b bVar = this.fontFamilyResolver;
            List<g3.e.Range<Placeholder>> listEmptyList = this.placeholders;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            rVar = new g3.r(eVar, textStyleD, listEmptyList, dVar, bVar);
        }
        this.paragraphIntrinsics = rVar;
        return rVar;
    }

    private final void o(TextStyle textStyle) {
        boolean zH = textStyle.H(this.style);
        this.style = textStyle;
        if (zH) {
            return;
        }
        h();
    }

    private final TextLayoutResult p(u3.t layoutDirection, long finalConstraints, g3.o multiParagraph) {
        float fMin = Math.min(multiParagraph.getIntrinsics().b(), multiParagraph.getWidth());
        g3.e eVar = this.text;
        TextStyle textStyle = this.style;
        List<g3.e.Range<Placeholder>> listEmptyList = this.placeholders;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        int i6 = this.maxLines;
        boolean z6 = this.softWrap;
        int i7 = this.overflow;
        u3.d dVar = this.density;
        Intrinsics.checkNotNull(dVar);
        return new TextLayoutResult(new TextLayoutInput(eVar, textStyle, listEmptyList, i6, z6, i7, dVar, layoutDirection, this.fontFamilyResolver, finalConstraints, (DefaultConstructorMarker) null), multiParagraph, u3.c.d(finalConstraints, u3.r.c((((long) l3.a(multiParagraph.getHeight())) & 4294967295L) | (((long) l3.a(fMin)) << 32))), null);
    }

    private final long r(long constraints, u3.t layoutDirection) {
        d.Companion companion = d.INSTANCE;
        d dVar = this.mMinLinesConstrainer;
        TextStyle textStyle = this.style;
        u3.d dVar2 = this.density;
        Intrinsics.checkNotNull(dVar2);
        d dVarA = companion.a(dVar, layoutDirection, textStyle, dVar2, this.fontFamilyResolver);
        this.mMinLinesConstrainer = dVarA;
        return dVarA.c(constraints, this.minLines);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final u3.d getDensity() {
        return this.density;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final TextLayoutResult getLayoutCache() {
        return this.layoutCache;
    }

    public final TextLayoutResult c() {
        TextLayoutResult textLayoutResult = this.layoutCache;
        if (textLayoutResult != null) {
            return textLayoutResult;
        }
        throw new IllegalStateException("Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: " + this);
    }

    public final int d(int width, u3.t layoutDirection) {
        int i6 = this.cachedIntrinsicHeightInputWidth;
        int i7 = this.cachedIntrinsicHeight;
        if (width == i6 && i6 != -1) {
            return i7;
        }
        long jA = u3.c.a(0, width, 0, Integer.MAX_VALUE);
        if (this.minLines > 1) {
            jA = r(jA, layoutDirection);
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(l3.a(e(jA, layoutDirection).getHeight()), u3.b.m(jA));
        this.cachedIntrinsicHeightInputWidth = width;
        this.cachedIntrinsicHeight = iCoerceAtLeast;
        return iCoerceAtLeast;
    }

    public final boolean f(long constraints, u3.t layoutDirection) {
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
        if (u3.b.f(constraints, textLayoutResult.getLayoutInput().getConstraints())) {
            return false;
        }
        TextLayoutResult textLayoutResult2 = this.layoutCache;
        Intrinsics.checkNotNull(textLayoutResult2);
        this.layoutCache = p(layoutDirection, constraints, textLayoutResult2.getMultiParagraph());
        return true;
    }

    public final int i(u3.t layoutDirection) {
        return l3.a(n(layoutDirection).b());
    }

    public final int j(u3.t layoutDirection) {
        return l3.a(n(layoutDirection).a());
    }

    public final void m(u3.d dVar) {
        u3.d dVar2 = this.density;
        long jD = dVar != null ? z0.a.d(dVar) : z0.a.INSTANCE.a();
        if (dVar2 == null) {
            this.density = dVar;
            this.lastDensity = jD;
        } else if (dVar == null || !z0.a.e(this.lastDensity, jD)) {
            this.density = dVar;
            this.lastDensity = jD;
            l(b.INSTANCE.b());
            g();
        }
    }

    public final void q(g3.e text, TextStyle style, k3.l.b fontFamilyResolver, int overflow, boolean softWrap, int maxLines, int minLines, List<g3.e.Range<Placeholder>> placeholders, i3 autoSize) {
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

    public String toString() {
        TextLayoutInput layoutInput;
        StringBuilder sb = new StringBuilder();
        sb.append("MultiParagraphLayoutCache(textLayoutResult=");
        Object objA = "null";
        sb.append(this.layoutCache != null ? "<TextLayoutResult>" : "null");
        sb.append(", lastDensity=");
        sb.append((Object) z0.a.h(this.lastDensity));
        sb.append(", history=");
        sb.append(this.historyFlag);
        sb.append(", constraints=");
        TextLayoutResult textLayoutResult = this.layoutCache;
        if (textLayoutResult != null && (layoutInput = textLayoutResult.getLayoutInput()) != null) {
            objA = u3.b.a(layoutInput.getConstraints());
        }
        sb.append(objA);
        sb.append(')');
        return sb.toString();
    }

    private f(g3.e eVar, TextStyle textStyle, k3.l.b bVar, int i6, boolean z6, int i7, int i8, List<g3.e.Range<Placeholder>> list, i3 i3Var) {
        this.text = eVar;
        this.fontFamilyResolver = bVar;
        this.overflow = i6;
        this.softWrap = z6;
        this.maxLines = i7;
        this.minLines = i8;
        this.placeholders = list;
        this.lastDensity = z0.a.INSTANCE.a();
        this.style = textStyle;
        this.cachedIntrinsicHeightInputWidth = -1;
        this.cachedIntrinsicHeight = -1;
    }
}
