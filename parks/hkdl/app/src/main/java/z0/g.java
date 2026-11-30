package z0;

import g3.TextLayoutInput;
import g3.TextLayoutResult;
import g3.TextStyle;
import g3.a0;
import g3.a3;
import g3.b0;
import g3.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import p009o0.l3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0013H\u0002¢\u0006\u0004\b!\u0010\"J\u001d\u0010#\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b#\u0010 J\u001d\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b%\u0010&JE\u0010'\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020)2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b/\u00100J\u0015\u00101\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b1\u00100J\u000f\u00102\u001a\u00020\u0002H\u0016¢\u0006\u0004\b2\u00103R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010;R\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010;R\u0016\u0010@\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010?R.\u0010G\u001a\u0004\u0018\u00010A2\b\u0010B\u001a\u0004\u0018\u00010A8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010C\u001a\u0004\b4\u0010D\"\u0004\bE\u0010FR$\u0010L\u001a\u0004\u0018\u00010)8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b1\u0010H\u001a\u0004\b<\u0010I\"\u0004\bJ\u0010KR\"\u0010P\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b/\u0010=\u001a\u0004\b6\u0010M\"\u0004\bN\u0010OR\"\u0010T\u001a\u00020Q8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010?\u001a\u0004\b8\u0010R\"\u0004\bS\u0010\u0015R\u0018\u0010W\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010VR\u0018\u0010Y\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010XR\u0018\u0010[\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010ZR\u0016\u0010\\\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010?R\u0016\u0010]\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010;R\u0016\u0010^\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010;R(\u0010d\u001a\u00020_8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b`\u0010?\u0012\u0004\bc\u0010\"\u001a\u0004\ba\u0010R\"\u0004\bb\u0010\u0015R\u0014\u0010f\u001a\u00020\u00138@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b:\u0010e¨\u0006g"}, d2 = {"Lz0/g;", "", "", "text", "Lg3/z2;", "style", "Lk3/l$b;", "fontFamilyResolver", "Lr3/v;", "overflow", "", "softWrap", "", "maxLines", "minLines", "<init>", "(Ljava/lang/String;Lg3/z2;Lk3/l$b;IZIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lz0/b;", "op", "", "m", "(J)V", "Lu3/b;", "constraints", "Lu3/t;", "layoutDirection", "r", "(JLu3/t;Lg3/z2;)J", "Lg3/z;", "o", "(Lu3/t;)Lg3/z;", "l", "(JLu3/t;)Z", "i", "()V", "h", "width", "f", "(ILu3/t;)I", "q", "(Ljava/lang/String;Lg3/z2;Lk3/l$b;IZII)V", "Lg3/w;", "g", "(JLu3/t;)Lg3/w;", "Lg3/u2;", "p", "(Lg3/z2;)Lg3/u2;", "k", "(Lu3/t;)I", "j", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "Lg3/z2;", "c", "Lk3/l$b;", "d", "I", "e", "Z", "Lz0/a;", "J", "lastDensity", "Lu3/d;", "value", "Lu3/d;", "()Lu3/d;", "n", "(Lu3/d;)V", "density", "Lg3/w;", "()Lg3/w;", "setParagraph$foundation_release", "(Lg3/w;)V", "paragraph", "()Z", "setDidOverflow$foundation_release", "(Z)V", "didOverflow", "Lu3/r;", "()J", "setLayoutSize-ozmzZPI$foundation_release", "layoutSize", "Lz0/d;", "Lz0/d;", "mMinLinesConstrainer", "Lg3/z;", "paragraphIntrinsics", "Lu3/t;", "intrinsicsLayoutDirection", "prevConstraints", "cachedIntrinsicHeightInputWidth", "cachedIntrinsicHeight", "", "s", "getHistoryFlag$foundation_release", "setHistoryFlag$foundation_release", "getHistoryFlag$foundation_release$annotations", "historyFlag", "()Lkotlin/Unit;", "observeFontChanges", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParagraphLayoutCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParagraphLayoutCache.kt\nandroidx/compose/foundation/text/modifiers/ParagraphLayoutCache\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 Constraints.kt\nandroidx/compose/ui/unit/Constraints\n*L\n1#1,429:1\n30#2:430\n30#2:433\n30#2:439\n30#2:445\n80#3:431\n80#3:434\n85#3:436\n90#3:438\n80#3:440\n85#3:442\n90#3:444\n80#3:446\n1#4:432\n54#5:435\n59#5:437\n54#5:441\n59#5:443\n202#6:447\n*S KotlinDebug\n*F\n+ 1 ParagraphLayoutCache.kt\nandroidx/compose/foundation/text/modifiers/ParagraphLayoutCache\n*L\n99#1:430\n173#1:433\n190#1:439\n355#1:445\n99#1:431\n173#1:434\n178#1:436\n179#1:438\n190#1:440\n195#1:442\n195#1:444\n355#1:446\n178#1:435\n179#1:437\n195#1:441\n195#1:443\n373#1:447\n*E\n"})
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String text;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private TextStyle style;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private k3.l.b fontFamilyResolver;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int overflow;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean softWrap;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int maxLines;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int minLines;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private long lastDensity;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private u3.d density;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private g3.w paragraph;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean didOverflow;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private long layoutSize;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private d mMinLinesConstrainer;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private z paragraphIntrinsics;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private u3.t intrinsicsLayoutDirection;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private long prevConstraints;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int cachedIntrinsicHeightInputWidth;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private int cachedIntrinsicHeight;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private long historyFlag;

    public /* synthetic */ g(String str, TextStyle textStyle, k3.l.b bVar, int i6, boolean z6, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, textStyle, bVar, i6, z6, i7, i8);
    }

    private final void i() {
        this.paragraph = null;
        this.paragraphIntrinsics = null;
        this.intrinsicsLayoutDirection = null;
        this.cachedIntrinsicHeightInputWidth = -1;
        this.cachedIntrinsicHeight = -1;
        this.prevConstraints = u3.b.INSTANCE.c(0, 0);
        long j6 = 0;
        this.layoutSize = u3.r.c((j6 & 4294967295L) | (j6 << 32));
        this.didOverflow = false;
    }

    private final boolean l(long constraints, u3.t layoutDirection) {
        z zVar;
        g3.w wVar = this.paragraph;
        if (wVar == null || (zVar = this.paragraphIntrinsics) == null || zVar.c() || layoutDirection != this.intrinsicsLayoutDirection) {
            return true;
        }
        if (u3.b.f(constraints, this.prevConstraints)) {
            return false;
        }
        return u3.b.l(constraints) != u3.b.l(this.prevConstraints) || u3.b.n(constraints) != u3.b.n(this.prevConstraints) || ((float) u3.b.k(constraints)) < wVar.getHeight() || wVar.v();
    }

    private final void m(long op) {
        this.historyFlag = op | (this.historyFlag << 2);
    }

    private final z o(u3.t layoutDirection) {
        z zVarA = this.paragraphIntrinsics;
        if (zVarA == null || layoutDirection != this.intrinsicsLayoutDirection || zVarA.c()) {
            this.intrinsicsLayoutDirection = layoutDirection;
            String str = this.text;
            TextStyle textStyleD = a3.d(this.style, layoutDirection);
            List listEmptyList = CollectionsKt.emptyList();
            u3.d dVar = this.density;
            Intrinsics.checkNotNull(dVar);
            zVarA = a0.a(str, textStyleD, listEmptyList, dVar, this.fontFamilyResolver, CollectionsKt.emptyList());
        }
        this.paragraphIntrinsics = zVarA;
        return zVarA;
    }

    private final long r(long constraints, u3.t layoutDirection, TextStyle style) {
        d.Companion companion = d.INSTANCE;
        d dVar = this.mMinLinesConstrainer;
        u3.d dVar2 = this.density;
        Intrinsics.checkNotNull(dVar2);
        d dVarA = companion.a(dVar, layoutDirection, style, dVar2, this.fontFamilyResolver);
        this.mMinLinesConstrainer = dVarA;
        return dVarA.c(constraints, this.minLines);
    }

    static /* synthetic */ long s(g gVar, long j6, u3.t tVar, TextStyle textStyle, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            textStyle = gVar.style;
        }
        return gVar.r(j6, tVar, textStyle);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final u3.d getDensity() {
        return this.density;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getDidOverflow() {
        return this.didOverflow;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getLayoutSize() {
        return this.layoutSize;
    }

    public final Unit d() {
        z zVar = this.paragraphIntrinsics;
        if (zVar != null) {
            zVar.c();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final g3.w getParagraph() {
        return this.paragraph;
    }

    public final int f(int width, u3.t layoutDirection) {
        g gVar;
        u3.t tVar;
        int i6 = this.cachedIntrinsicHeightInputWidth;
        int i7 = this.cachedIntrinsicHeight;
        if (width == i6 && i6 != -1) {
            return i7;
        }
        long jA = u3.c.a(0, width, 0, Integer.MAX_VALUE);
        if (this.minLines > 1) {
            gVar = this;
            tVar = layoutDirection;
            jA = s(gVar, jA, tVar, null, 4, null);
        } else {
            gVar = this;
            tVar = layoutDirection;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(l3.a(gVar.g(jA, tVar).getHeight()), u3.b.m(jA));
        gVar.cachedIntrinsicHeightInputWidth = width;
        gVar.cachedIntrinsicHeight = iCoerceAtLeast;
        return iCoerceAtLeast;
    }

    public final g3.w g(long constraints, u3.t layoutDirection) {
        z zVarO = o(layoutDirection);
        return b0.c(zVarO, c.a(constraints, this.softWrap, this.overflow, zVarO.b()), c.b(this.softWrap, this.overflow, this.maxLines), this.overflow);
    }

    public final boolean h(long constraints, u3.t layoutDirection) {
        g gVar;
        u3.t tVar;
        m(b.INSTANCE.a());
        boolean z6 = true;
        if (this.minLines > 1) {
            gVar = this;
            tVar = layoutDirection;
            constraints = s(gVar, constraints, tVar, null, 4, null);
        } else {
            gVar = this;
            tVar = layoutDirection;
        }
        boolean z7 = false;
        if (gVar.l(constraints, tVar)) {
            g3.w wVarG = gVar.g(constraints, tVar);
            gVar.prevConstraints = constraints;
            long jD = u3.c.d(constraints, u3.r.c((((long) l3.a(wVarG.getHeight())) & 4294967295L) | (((long) l3.a(wVarG.getWidth())) << 32)));
            gVar.layoutSize = jD;
            if (!r3.v.g(gVar.overflow, r3.v.INSTANCE.e()) && (((int) (jD >> 32)) < wVarG.getWidth() || ((int) (jD & 4294967295L)) < wVarG.getHeight())) {
                z7 = true;
            }
            gVar.didOverflow = z7;
            gVar.paragraph = wVarG;
            return true;
        }
        if (!u3.b.f(constraints, gVar.prevConstraints)) {
            g3.w wVar = gVar.paragraph;
            Intrinsics.checkNotNull(wVar);
            long jD2 = u3.c.d(constraints, u3.r.c((((long) l3.a(wVar.getHeight())) & 4294967295L) | (((long) l3.a(Math.min(wVar.b(), wVar.getWidth()))) << 32)));
            gVar.layoutSize = jD2;
            if (r3.v.g(gVar.overflow, r3.v.INSTANCE.e()) || (((int) (jD2 >> 32)) >= wVar.getWidth() && ((int) (4294967295L & jD2)) >= wVar.getHeight())) {
                z6 = false;
            }
            gVar.didOverflow = z6;
            gVar.prevConstraints = constraints;
        }
        return false;
    }

    public final int j(u3.t layoutDirection) {
        return l3.a(o(layoutDirection).b());
    }

    public final int k(u3.t layoutDirection) {
        return l3.a(o(layoutDirection).a());
    }

    public final void n(u3.d dVar) {
        u3.d dVar2 = this.density;
        long jD = dVar != null ? a.d(dVar) : a.INSTANCE.a();
        if (dVar2 == null) {
            this.density = dVar;
            this.lastDensity = jD;
        } else if (dVar == null || !a.e(this.lastDensity, jD)) {
            this.density = dVar;
            this.lastDensity = jD;
            m(b.INSTANCE.b());
            i();
        }
    }

    public final TextLayoutResult p(TextStyle style) {
        u3.d dVar;
        u3.t tVar = this.intrinsicsLayoutDirection;
        if (tVar == null || (dVar = this.density) == null) {
            return null;
        }
        g3.e eVar = new g3.e(this.text, null, 2, null);
        if (this.paragraph == null || this.paragraphIntrinsics == null) {
            return null;
        }
        long jB = u3.b.b(this.prevConstraints & (-8589934589L));
        return new TextLayoutResult(new TextLayoutInput(eVar, style, CollectionsKt.emptyList(), this.maxLines, this.softWrap, this.overflow, dVar, tVar, this.fontFamilyResolver, jB, (DefaultConstructorMarker) null), new g3.o(new g3.r(eVar, style, CollectionsKt.emptyList(), dVar, this.fontFamilyResolver), jB, this.maxLines, this.overflow, null), this.layoutSize, null);
    }

    public final void q(String text, TextStyle style, k3.l.b fontFamilyResolver, int overflow, boolean softWrap, int maxLines, int minLines) {
        this.text = text;
        this.style = style;
        this.fontFamilyResolver = fontFamilyResolver;
        this.overflow = overflow;
        this.softWrap = softWrap;
        this.maxLines = maxLines;
        this.minLines = minLines;
        m(b.INSTANCE.c());
        i();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ParagraphLayoutCache(paragraph=");
        sb.append(this.paragraph != null ? "<paragraph>" : "null");
        sb.append(", lastDensity=");
        sb.append((Object) a.h(this.lastDensity));
        sb.append(", history=");
        sb.append(this.historyFlag);
        sb.append(", constraints=$)");
        return sb.toString();
    }

    private g(String str, TextStyle textStyle, k3.l.b bVar, int i6, boolean z6, int i7, int i8) {
        this.text = str;
        this.style = textStyle;
        this.fontFamilyResolver = bVar;
        this.overflow = i6;
        this.softWrap = z6;
        this.maxLines = i7;
        this.minLines = i8;
        this.lastDensity = a.INSTANCE.a();
        long j6 = 0;
        this.layoutSize = u3.r.c((j6 & 4294967295L) | (j6 << 32));
        this.prevConstraints = u3.b.INSTANCE.c(0, 0);
        this.cachedIntrinsicHeightInputWidth = -1;
        this.cachedIntrinsicHeight = -1;
    }
}
