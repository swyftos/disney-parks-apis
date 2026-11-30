package g3;

import androidx.compose.ui.graphics.Shadow;
import k3.FontWeight;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n3.LocaleList;
import r3.TextGeometricTransform;

/* JADX INFO: renamed from: g3.j2, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b3\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B¿\u0001\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"BÁ\u0001\b\u0016\u0012\b\b\u0002\u0010#\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010$J\u001b\u0010&\u001a\u00020\u00002\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b&\u0010'JÅ\u0001\u0010(\u001a\u00020\u00002\b\b\u0002\u0010#\u001a\u00020\u00172\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b(\u0010)J\u001a\u0010,\u001a\u00020+2\b\u0010%\u001a\u0004\u0018\u00010*H\u0096\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020+2\u0006\u0010%\u001a\u00020\u0000H\u0000¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020+2\u0006\u0010%\u001a\u00020\u0000H\u0000¢\u0006\u0004\b0\u0010/J\u000f\u00102\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u000eH\u0016¢\u0006\u0004\b4\u00105R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u00105R\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bP\u0010:\u001a\u0004\bQ\u0010<R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bK\u0010R\u001a\u0004\bE\u0010SR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bO\u0010T\u001a\u0004\bU\u0010VR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b;\u0010W\u001a\u0004\bX\u0010YR\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\bC\u0010:\u001a\u0004\bA\u0010<R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\bG\u0010Z\u001a\u0004\b[\u0010\\R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\b?\u0010]\u001a\u0004\b^\u0010_R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\bQ\u0010`\u001a\u0004\ba\u0010bR\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\bX\u0010c\u001a\u0004\bP\u0010dR\u0011\u0010#\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\bM\u0010<R\u0013\u0010g\u001a\u0004\u0018\u00010e8F¢\u0006\u0006\u001a\u0004\bI\u0010fR\u0011\u0010j\u001a\u00020h8F¢\u0006\u0006\u001a\u0004\b=\u0010i¨\u0006k"}, d2 = {"Lg3/j2;", "Lg3/e$a;", "Lr3/p;", "textForegroundStyle", "Lu3/v;", "fontSize", "Lk3/d0;", "fontWeight", "Lk3/y;", "fontStyle", "Lk3/z;", "fontSynthesis", "Lk3/l;", "fontFamily", "", "fontFeatureSettings", "letterSpacing", "Lr3/a;", "baselineShift", "Lr3/q;", "textGeometricTransform", "Ln3/e;", "localeList", "Landroidx/compose/ui/graphics/i0;", "background", "Lr3/k;", "textDecoration", "Landroidx/compose/ui/graphics/v1;", "shadow", "Lg3/h0;", "platformStyle", "Lg2/g;", "drawStyle", "<init>", "(Lr3/p;JLk3/d0;Lk3/y;Lk3/z;Lk3/l;Ljava/lang/String;JLr3/a;Lr3/q;Ln3/e;JLr3/k;Landroidx/compose/ui/graphics/v1;Lg3/h0;Lg2/g;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "color", "(JJLk3/d0;Lk3/y;Lk3/z;Lk3/l;Ljava/lang/String;JLr3/a;Lr3/q;Ln3/e;JLr3/k;Landroidx/compose/ui/graphics/v1;Lg3/h0;Lg2/g;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "x", "(Lg3/j2;)Lg3/j2;", "a", "(JJLk3/d0;Lk3/y;Lk3/z;Lk3/l;Ljava/lang/String;JLr3/a;Lr3/q;Ln3/e;JLr3/k;Landroidx/compose/ui/graphics/v1;Lg3/h0;Lg2/g;)Lg3/j2;", "", "", "equals", "(Ljava/lang/Object;)Z", "v", "(Lg3/j2;)Z", "w", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Lr3/p;", "t", "()Lr3/p;", "b", "J", "k", "()J", "c", "Lk3/d0;", "n", "()Lk3/d0;", "d", "Lk3/y;", "l", "()Lk3/y;", "e", "Lk3/z;", "m", "()Lk3/z;", "f", "Lk3/l;", "i", "()Lk3/l;", "g", "Ljava/lang/String;", "j", "h", "o", "Lr3/a;", "()Lr3/a;", "Lr3/q;", "u", "()Lr3/q;", "Ln3/e;", "p", "()Ln3/e;", "Lr3/k;", "s", "()Lr3/k;", "Landroidx/compose/ui/graphics/v1;", "r", "()Landroidx/compose/ui/graphics/v1;", "Lg3/h0;", "q", "()Lg3/h0;", "Lg2/g;", "()Lg2/g;", "Landroidx/compose/ui/graphics/a0;", "()Landroidx/compose/ui/graphics/a0;", "brush", "", "()F", "alpha", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SpanStyle implements e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final r3.p textForegroundStyle;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final long fontSize;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final FontWeight fontWeight;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final k3.y fontStyle;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final k3.z fontSynthesis;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final k3.l fontFamily;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final String fontFeatureSettings;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final long letterSpacing;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final r3.a baselineShift;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextGeometricTransform textGeometricTransform;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final LocaleList localeList;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final long background;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final r3.k textDecoration;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private final Shadow shadow;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    private final h0 platformStyle;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    private final g2.g drawStyle;

    public /* synthetic */ SpanStyle(long j6, long j7, FontWeight fontWeight, k3.y yVar, k3.z zVar, k3.l lVar, String str, long j8, r3.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j9, r3.k kVar, Shadow shadow, h0 h0Var, g2.g gVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, j7, fontWeight, yVar, zVar, lVar, str, j8, aVar, textGeometricTransform, localeList, j9, kVar, shadow, h0Var, gVar);
    }

    public static /* synthetic */ SpanStyle b(SpanStyle spanStyle, long j6, long j7, FontWeight fontWeight, k3.y yVar, k3.z zVar, k3.l lVar, String str, long j8, r3.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j9, r3.k kVar, Shadow shadow, h0 h0Var, g2.g gVar, int i6, Object obj) {
        long jG = (i6 & 1) != 0 ? spanStyle.g() : j6;
        return spanStyle.a(jG, (i6 & 2) != 0 ? spanStyle.fontSize : j7, (i6 & 4) != 0 ? spanStyle.fontWeight : fontWeight, (i6 & 8) != 0 ? spanStyle.fontStyle : yVar, (i6 & 16) != 0 ? spanStyle.fontSynthesis : zVar, (i6 & 32) != 0 ? spanStyle.fontFamily : lVar, (i6 & 64) != 0 ? spanStyle.fontFeatureSettings : str, (i6 & 128) != 0 ? spanStyle.letterSpacing : j8, (i6 & 256) != 0 ? spanStyle.baselineShift : aVar, (i6 & 512) != 0 ? spanStyle.textGeometricTransform : textGeometricTransform, (i6 & 1024) != 0 ? spanStyle.localeList : localeList, (i6 & 2048) != 0 ? spanStyle.background : j9, (i6 & 4096) != 0 ? spanStyle.textDecoration : kVar, (i6 & 8192) != 0 ? spanStyle.shadow : shadow, (i6 & 16384) != 0 ? spanStyle.platformStyle : h0Var, (i6 & 32768) != 0 ? spanStyle.drawStyle : gVar);
    }

    public final SpanStyle a(long color, long fontSize, FontWeight fontWeight, k3.y fontStyle, k3.z fontSynthesis, k3.l fontFamily, String fontFeatureSettings, long letterSpacing, r3.a baselineShift, TextGeometricTransform textGeometricTransform, LocaleList localeList, long background, r3.k textDecoration, Shadow shadow, h0 platformStyle, g2.g drawStyle) {
        return new SpanStyle(androidx.compose.ui.graphics.i0.r(color, g()) ? this.textForegroundStyle : r3.p.INSTANCE.b(color), fontSize, fontWeight, fontStyle, fontSynthesis, fontFamily, fontFeatureSettings, letterSpacing, baselineShift, textGeometricTransform, localeList, background, textDecoration, shadow, platformStyle, drawStyle, (DefaultConstructorMarker) null);
    }

    public final float c() {
        return this.textForegroundStyle.a();
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getBackground() {
        return this.background;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final r3.a getBaselineShift() {
        return this.baselineShift;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpanStyle)) {
            return false;
        }
        SpanStyle spanStyle = (SpanStyle) other;
        return v(spanStyle) && w(spanStyle);
    }

    public final androidx.compose.ui.graphics.a0 f() {
        return this.textForegroundStyle.i();
    }

    public final long g() {
        return this.textForegroundStyle.g();
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final g2.g getDrawStyle() {
        return this.drawStyle;
    }

    public int hashCode() {
        int iX = androidx.compose.ui.graphics.i0.x(g()) * 31;
        androidx.compose.ui.graphics.a0 a0VarF = f();
        int iHashCode = (((((iX + (a0VarF != null ? a0VarF.hashCode() : 0)) * 31) + Float.hashCode(c())) * 31) + u3.v.i(this.fontSize)) * 31;
        FontWeight fontWeight = this.fontWeight;
        int weight = (iHashCode + (fontWeight != null ? fontWeight.getWeight() : 0)) * 31;
        k3.y yVar = this.fontStyle;
        int iG = (weight + (yVar != null ? k3.y.g(yVar.getValue()) : 0)) * 31;
        k3.z zVar = this.fontSynthesis;
        int i6 = (iG + (zVar != null ? k3.z.i(zVar.getValue()) : 0)) * 31;
        k3.l lVar = this.fontFamily;
        int iHashCode2 = (i6 + (lVar != null ? lVar.hashCode() : 0)) * 31;
        String str = this.fontFeatureSettings;
        int iHashCode3 = (((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + u3.v.i(this.letterSpacing)) * 31;
        r3.a aVar = this.baselineShift;
        int iF = (iHashCode3 + (aVar != null ? r3.a.f(aVar.getMultiplier()) : 0)) * 31;
        TextGeometricTransform textGeometricTransform = this.textGeometricTransform;
        int iHashCode4 = (iF + (textGeometricTransform != null ? textGeometricTransform.hashCode() : 0)) * 31;
        LocaleList localeList = this.localeList;
        int iHashCode5 = (((iHashCode4 + (localeList != null ? localeList.hashCode() : 0)) * 31) + androidx.compose.ui.graphics.i0.x(this.background)) * 31;
        r3.k kVar = this.textDecoration;
        int iHashCode6 = (iHashCode5 + (kVar != null ? kVar.hashCode() : 0)) * 31;
        Shadow shadow = this.shadow;
        int iHashCode7 = (iHashCode6 + (shadow != null ? shadow.hashCode() : 0)) * 31;
        h0 h0Var = this.platformStyle;
        int iHashCode8 = (iHashCode7 + (h0Var != null ? h0Var.hashCode() : 0)) * 31;
        g2.g gVar = this.drawStyle;
        return iHashCode8 + (gVar != null ? gVar.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final k3.l getFontFamily() {
        return this.fontFamily;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getFontFeatureSettings() {
        return this.fontFeatureSettings;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final long getFontSize() {
        return this.fontSize;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final k3.y getFontStyle() {
        return this.fontStyle;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final k3.z getFontSynthesis() {
        return this.fontSynthesis;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final FontWeight getFontWeight() {
        return this.fontWeight;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final long getLetterSpacing() {
        return this.letterSpacing;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final LocaleList getLocaleList() {
        return this.localeList;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final h0 getPlatformStyle() {
        return this.platformStyle;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final Shadow getShadow() {
        return this.shadow;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final r3.k getTextDecoration() {
        return this.textDecoration;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final r3.p getTextForegroundStyle() {
        return this.textForegroundStyle;
    }

    public String toString() {
        return "SpanStyle(color=" + ((Object) androidx.compose.ui.graphics.i0.y(g())) + ", brush=" + f() + ", alpha=" + c() + ", fontSize=" + ((Object) u3.v.k(this.fontSize)) + ", fontWeight=" + this.fontWeight + ", fontStyle=" + this.fontStyle + ", fontSynthesis=" + this.fontSynthesis + ", fontFamily=" + this.fontFamily + ", fontFeatureSettings=" + this.fontFeatureSettings + ", letterSpacing=" + ((Object) u3.v.k(this.letterSpacing)) + ", baselineShift=" + this.baselineShift + ", textGeometricTransform=" + this.textGeometricTransform + ", localeList=" + this.localeList + ", background=" + ((Object) androidx.compose.ui.graphics.i0.y(this.background)) + ", textDecoration=" + this.textDecoration + ", shadow=" + this.shadow + ", platformStyle=" + this.platformStyle + ", drawStyle=" + this.drawStyle + ')';
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final TextGeometricTransform getTextGeometricTransform() {
        return this.textGeometricTransform;
    }

    public final boolean v(SpanStyle other) {
        if (this == other) {
            return true;
        }
        return u3.v.e(this.fontSize, other.fontSize) && Intrinsics.areEqual(this.fontWeight, other.fontWeight) && Intrinsics.areEqual(this.fontStyle, other.fontStyle) && Intrinsics.areEqual(this.fontSynthesis, other.fontSynthesis) && Intrinsics.areEqual(this.fontFamily, other.fontFamily) && Intrinsics.areEqual(this.fontFeatureSettings, other.fontFeatureSettings) && u3.v.e(this.letterSpacing, other.letterSpacing) && Intrinsics.areEqual(this.baselineShift, other.baselineShift) && Intrinsics.areEqual(this.textGeometricTransform, other.textGeometricTransform) && Intrinsics.areEqual(this.localeList, other.localeList) && androidx.compose.ui.graphics.i0.r(this.background, other.background) && Intrinsics.areEqual(this.platformStyle, other.platformStyle);
    }

    public final boolean w(SpanStyle other) {
        return Intrinsics.areEqual(this.textForegroundStyle, other.textForegroundStyle) && Intrinsics.areEqual(this.textDecoration, other.textDecoration) && Intrinsics.areEqual(this.shadow, other.shadow) && Intrinsics.areEqual(this.drawStyle, other.drawStyle);
    }

    public final SpanStyle x(SpanStyle other) {
        return other == null ? this : l2.b(this, other.textForegroundStyle.g(), other.textForegroundStyle.i(), other.textForegroundStyle.a(), other.fontSize, other.fontWeight, other.fontStyle, other.fontSynthesis, other.fontFamily, other.fontFeatureSettings, other.letterSpacing, other.baselineShift, other.textGeometricTransform, other.localeList, other.background, other.textDecoration, other.shadow, other.platformStyle, other.drawStyle);
    }

    public /* synthetic */ SpanStyle(r3.p pVar, long j6, FontWeight fontWeight, k3.y yVar, k3.z zVar, k3.l lVar, String str, long j7, r3.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j8, r3.k kVar, Shadow shadow, h0 h0Var, g2.g gVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(pVar, j6, fontWeight, yVar, zVar, lVar, str, j7, aVar, textGeometricTransform, localeList, j8, kVar, shadow, h0Var, gVar);
    }

    private SpanStyle(r3.p pVar, long j6, FontWeight fontWeight, k3.y yVar, k3.z zVar, k3.l lVar, String str, long j7, r3.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j8, r3.k kVar, Shadow shadow, h0 h0Var, g2.g gVar) {
        this.textForegroundStyle = pVar;
        this.fontSize = j6;
        this.fontWeight = fontWeight;
        this.fontStyle = yVar;
        this.fontSynthesis = zVar;
        this.fontFamily = lVar;
        this.fontFeatureSettings = str;
        this.letterSpacing = j7;
        this.baselineShift = aVar;
        this.textGeometricTransform = textGeometricTransform;
        this.localeList = localeList;
        this.background = j8;
        this.textDecoration = kVar;
        this.shadow = shadow;
        this.platformStyle = h0Var;
        this.drawStyle = gVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SpanStyle(long j6, long j7, FontWeight fontWeight, k3.y yVar, k3.z zVar, k3.l lVar, String str, long j8, r3.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j9, r3.k kVar, Shadow shadow, h0 h0Var, g2.g gVar, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        long jI = (i6 & 1) != 0 ? androidx.compose.ui.graphics.i0.INSTANCE.i() : j6;
        long jA = (i6 & 2) != 0 ? u3.v.INSTANCE.a() : j7;
        FontWeight fontWeight2 = (i6 & 4) != 0 ? null : fontWeight;
        k3.y yVar2 = (i6 & 8) != 0 ? null : yVar;
        k3.z zVar2 = (i6 & 16) != 0 ? null : zVar;
        k3.l lVar2 = (i6 & 32) != 0 ? null : lVar;
        String str2 = (i6 & 64) != 0 ? null : str;
        long jA2 = (i6 & 128) != 0 ? u3.v.INSTANCE.a() : j8;
        r3.a aVar2 = (i6 & 256) != 0 ? null : aVar;
        TextGeometricTransform textGeometricTransform2 = (i6 & 512) != 0 ? null : textGeometricTransform;
        LocaleList localeList2 = (i6 & 1024) != 0 ? null : localeList;
        long jI2 = (i6 & 2048) != 0 ? androidx.compose.ui.graphics.i0.INSTANCE.i() : j9;
        r3.k kVar2 = (i6 & 4096) != 0 ? null : kVar;
        long j10 = jI;
        Shadow shadow2 = (i6 & 8192) != 0 ? null : shadow;
        h0 h0Var2 = (i6 & 16384) != 0 ? null : h0Var;
        long j11 = jA;
        FontWeight fontWeight3 = fontWeight2;
        r3.k kVar3 = kVar2;
        k3.y yVar3 = yVar2;
        k3.z zVar3 = zVar2;
        k3.l lVar3 = lVar2;
        String str3 = str2;
        long j12 = jA2;
        r3.a aVar3 = aVar2;
        TextGeometricTransform textGeometricTransform3 = textGeometricTransform2;
        LocaleList localeList3 = localeList2;
        long j13 = jI2;
        this(j10, j11, fontWeight3, yVar3, zVar3, lVar3, str3, j12, aVar3, textGeometricTransform3, localeList3, j13, kVar3, shadow2, h0Var2, (i6 & 32768) != 0 ? null : gVar, (DefaultConstructorMarker) null);
    }

    private SpanStyle(long j6, long j7, FontWeight fontWeight, k3.y yVar, k3.z zVar, k3.l lVar, String str, long j8, r3.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j9, r3.k kVar, Shadow shadow, h0 h0Var, g2.g gVar) {
        this(r3.p.INSTANCE.b(j6), j7, fontWeight, yVar, zVar, lVar, str, j8, aVar, textGeometricTransform, localeList, j9, kVar, shadow, h0Var, gVar, (DefaultConstructorMarker) null);
    }
}
