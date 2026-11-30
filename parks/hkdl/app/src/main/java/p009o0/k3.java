package p009o0;

import g3.Placeholder;
import g3.TextLayoutInput;
import g3.TextLayoutResult;
import g3.TextStyle;
import g3.a3;
import g3.e;
import g3.o;
import g3.r;
import java.util.List;
import k3.l;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import r3.v;
import u3.b;
import u3.c;
import u3.d;
import u3.t;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u0000 #2\u00020\u0001:\u0001%Be\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001f\u0010 J)\u0010#\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b/\u0010.\u001a\u0004\b1\u00100R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b5\u0010.\u001a\u0004\b6\u00100R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b%\u00108R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b)\u0010;R#\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00118\u0006¢\u0006\f\n\u0004\b3\u0010<\u001a\u0004\b9\u0010=R$\u0010D\u001a\u0004\u0018\u00010>8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b+\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010I\u001a\u0004\u0018\u00010\u00198\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b'\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010 R\u0014\u0010J\u001a\u00020>8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u0010AR\u0011\u0010K\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b-\u00100¨\u0006L"}, d2 = {"Lo0/k3;", "", "Lg3/e;", "text", "Lg3/z2;", "style", "", "maxLines", "minLines", "", "softWrap", "Lr3/v;", "overflow", "Lu3/d;", "density", "Lk3/l$b;", "fontFamilyResolver", "", "Lg3/e$d;", "Lg3/e0;", "placeholders", "<init>", "(Lg3/e;Lg3/z2;IIZILu3/d;Lk3/l$b;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lu3/b;", "constraints", "Lu3/t;", "layoutDirection", "Lg3/o;", "n", "(JLu3/t;)Lg3/o;", "", "m", "(Lu3/t;)V", "Lg3/u2;", "prevResult", "l", "(JLu3/t;Lg3/u2;)Lg3/u2;", "a", "Lg3/e;", "k", "()Lg3/e;", "b", "Lg3/z2;", "j", "()Lg3/z2;", "c", "I", "d", "()I", "e", "Z", "i", "()Z", "f", "g", "Lu3/d;", "()Lu3/d;", "h", "Lk3/l$b;", "()Lk3/l$b;", "Ljava/util/List;", "()Ljava/util/List;", "Lg3/r;", "Lg3/r;", "getParagraphIntrinsics$foundation_release", "()Lg3/r;", "setParagraphIntrinsics$foundation_release", "(Lg3/r;)V", "paragraphIntrinsics", "Lu3/t;", "getIntrinsicsLayoutDirection$foundation_release", "()Lu3/t;", "setIntrinsicsLayoutDirection$foundation_release", "intrinsicsLayoutDirection", "nonNullIntrinsics", "maxIntrinsicWidth", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextDelegate.kt\nandroidx/compose/foundation/text/TextDelegate\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,356:1\n97#2,4:357\n97#2,4:361\n97#2,4:365\n30#3:369\n30#3:371\n80#4:370\n80#4:372\n*S KotlinDebug\n*F\n+ 1 TextDelegate.kt\nandroidx/compose/foundation/text/TextDelegate\n*L\n116#1:357,4\n117#1:361,4\n118#1:365,4\n252#1:369\n265#1:371\n252#1:370\n265#1:372\n*E\n"})
public final class k3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e text;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TextStyle style;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int maxLines;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int minLines;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean softWrap;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int overflow;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final d density;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final l.b fontFamilyResolver;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final List<e.Range<Placeholder>> placeholders;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private r paragraphIntrinsics;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private t intrinsicsLayoutDirection;

    public /* synthetic */ k3(e eVar, TextStyle textStyle, int i6, int i7, boolean z6, int i8, d dVar, l.b bVar, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, textStyle, i6, i7, z6, i8, dVar, bVar, list);
    }

    private final r f() {
        r rVar = this.paragraphIntrinsics;
        if (rVar != null) {
            return rVar;
        }
        throw new IllegalStateException("layoutIntrinsics must be called first");
    }

    private final o n(long constraints, t layoutDirection) {
        m(layoutDirection);
        int iN = b.n(constraints);
        int iL = ((this.softWrap || v.g(this.overflow, v.INSTANCE.b())) && b.h(constraints)) ? b.l(constraints) : Integer.MAX_VALUE;
        int i6 = (this.softWrap || !v.g(this.overflow, v.INSTANCE.b())) ? this.maxLines : 1;
        if (iN != iL) {
            iL = RangesKt.coerceIn(c(), iN, iL);
        }
        return new o(f(), b.INSTANCE.b(0, iL, 0, b.k(constraints)), i6, this.overflow, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final d getDensity() {
        return this.density;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final l.b getFontFamilyResolver() {
        return this.fontFamilyResolver;
    }

    public final int c() {
        return l3.a(f().b());
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getMaxLines() {
        return this.maxLines;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getMinLines() {
        return this.minLines;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getOverflow() {
        return this.overflow;
    }

    public final List<e.Range<Placeholder>> h() {
        return this.placeholders;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getSoftWrap() {
        return this.softWrap;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final TextStyle getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final e getText() {
        return this.text;
    }

    public final TextLayoutResult l(long constraints, t layoutDirection, TextLayoutResult prevResult) {
        if (prevResult != null && y4.a(prevResult, this.text, this.style, this.placeholders, this.maxLines, this.softWrap, this.overflow, this.density, layoutDirection, this.fontFamilyResolver, constraints)) {
            return prevResult.a(new TextLayoutInput(prevResult.getLayoutInput().getText(), this.style, prevResult.getLayoutInput().g(), prevResult.getLayoutInput().getMaxLines(), prevResult.getLayoutInput().getSoftWrap(), prevResult.getLayoutInput().getOverflow(), prevResult.getLayoutInput().getDensity(), prevResult.getLayoutInput().getLayoutDirection(), prevResult.getLayoutInput().getFontFamilyResolver(), constraints, (DefaultConstructorMarker) null), c.d(constraints, u3.r.c((((long) l3.a(prevResult.getMultiParagraph().getHeight())) & 4294967295L) | (((long) l3.a(prevResult.getMultiParagraph().getWidth())) << 32))));
        }
        o oVarN = n(constraints, layoutDirection);
        return new TextLayoutResult(new TextLayoutInput(this.text, this.style, this.placeholders, this.maxLines, this.softWrap, this.overflow, this.density, layoutDirection, this.fontFamilyResolver, constraints, (DefaultConstructorMarker) null), oVarN, c.d(constraints, u3.r.c((((long) l3.a(oVarN.getHeight())) & 4294967295L) | (((long) l3.a(oVarN.getWidth())) << 32))), null);
    }

    public final void m(t layoutDirection) {
        r rVar = this.paragraphIntrinsics;
        if (rVar == null || layoutDirection != this.intrinsicsLayoutDirection || rVar.c()) {
            this.intrinsicsLayoutDirection = layoutDirection;
            rVar = new r(this.text, a3.d(this.style, layoutDirection), this.placeholders, this.density, this.fontFamilyResolver);
        }
        this.paragraphIntrinsics = rVar;
    }

    private k3(e eVar, TextStyle textStyle, int i6, int i7, boolean z6, int i8, d dVar, l.b bVar, List<e.Range<Placeholder>> list) {
        this.text = eVar;
        this.style = textStyle;
        this.maxLines = i6;
        this.minLines = i7;
        this.softWrap = z6;
        this.overflow = i8;
        this.density = dVar;
        this.fontFamilyResolver = bVar;
        this.placeholders = list;
        if (!(i6 > 0)) {
            f0.e.a("no maxLines");
        }
        if (!(i7 > 0)) {
            f0.e.a("no minLines");
        }
        if (i7 <= i6) {
            return;
        }
        f0.e.a("minLines greater than maxLines");
    }

    public /* synthetic */ k3(e eVar, TextStyle textStyle, int i6, int i7, boolean z6, int i8, d dVar, l.b bVar, List list, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, textStyle, (i9 & 4) != 0 ? Integer.MAX_VALUE : i6, (i9 & 8) != 0 ? 1 : i7, (i9 & 16) != 0 ? true : z6, (i9 & 32) != 0 ? v.INSTANCE.a() : i8, dVar, bVar, (i9 & 256) != 0 ? CollectionsKt.emptyList() : list, null);
    }
}
