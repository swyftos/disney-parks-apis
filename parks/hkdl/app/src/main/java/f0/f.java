package f0;

import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.i0;
import g3.SpanStyle;
import k3.FontWeight;
import k3.l;
import k3.y;
import k3.z;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import n3.LocaleList;
import r3.TextGeometricTransform;
import r3.k;
import u3.v;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bA\b\u0002\u0018\u00002\u00020\u0001B§\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010?\u001a\u0004\b@\u0010A\"\u0004\b/\u0010BR\"\u0010\u0010\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010\"\u001a\u0004\bC\u0010$\"\u0004\bD\u0010&R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\b'\u0010HR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010\u0017\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010\"\u001a\u0004\bU\u0010$\"\u0004\b!\u0010&R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010V\u001a\u0004\bW\u0010X\"\u0004\bO\u0010YR$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\bI\u0010^¨\u0006_"}, d2 = {"Lf0/f;", "", "Landroidx/compose/ui/graphics/i0;", "color", "Lu3/v;", "fontSize", "Lk3/d0;", "fontWeight", "Lk3/y;", "fontStyle", "Lk3/z;", "fontSynthesis", "Lk3/l;", "fontFamily", "", "fontFeatureSettings", "letterSpacing", "Lr3/a;", "baselineShift", "Lr3/q;", "textGeometricTransform", "Ln3/e;", "localeList", "background", "Lr3/k;", "textDecoration", "Landroidx/compose/ui/graphics/v1;", "shadow", "<init>", "(JJLk3/d0;Lk3/y;Lk3/z;Lk3/l;Ljava/lang/String;JLr3/a;Lr3/q;Ln3/e;JLr3/k;Landroidx/compose/ui/graphics/v1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lg3/j2;", "m", "()Lg3/j2;", "a", "J", "getColor-0d7_KjU", "()J", "c", "(J)V", "b", "getFontSize-XSAIIZE", "e", "Lk3/d0;", "getFontWeight", "()Lk3/d0;", "h", "(Lk3/d0;)V", "d", "Lk3/y;", "getFontStyle-4Lr2A7w", "()Lk3/y;", "f", "(Lk3/y;)V", "Lk3/z;", "getFontSynthesis-ZQGJjVo", "()Lk3/z;", "g", "(Lk3/z;)V", "Lk3/l;", "getFontFamily", "()Lk3/l;", "setFontFamily", "(Lk3/l;)V", "Ljava/lang/String;", "getFontFeatureSettings", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "getLetterSpacing-XSAIIZE", "i", "Lr3/a;", "getBaselineShift-5SSeXJ0", "()Lr3/a;", "(Lr3/a;)V", "j", "Lr3/q;", "getTextGeometricTransform", "()Lr3/q;", "l", "(Lr3/q;)V", "k", "Ln3/e;", "getLocaleList", "()Ln3/e;", "setLocaleList", "(Ln3/e;)V", "getBackground-0d7_KjU", "Lr3/k;", "getTextDecoration", "()Lr3/k;", "(Lr3/k;)V", "n", "Landroidx/compose/ui/graphics/v1;", "getShadow", "()Landroidx/compose/ui/graphics/v1;", "(Landroidx/compose/ui/graphics/v1;)V", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private long color;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long fontSize;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private FontWeight fontWeight;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private y fontStyle;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private z fontSynthesis;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private l fontFamily;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String fontFeatureSettings;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private long letterSpacing;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private r3.a baselineShift;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private TextGeometricTransform textGeometricTransform;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private LocaleList localeList;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private long background;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private k textDecoration;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private Shadow shadow;

    public /* synthetic */ f(long j6, long j7, FontWeight fontWeight, y yVar, z zVar, l lVar, String str, long j8, r3.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j9, k kVar, Shadow shadow, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, j7, fontWeight, yVar, zVar, lVar, str, j8, aVar, textGeometricTransform, localeList, j9, kVar, shadow);
    }

    public final void a(long j6) {
        this.background = j6;
    }

    public final void b(r3.a aVar) {
        this.baselineShift = aVar;
    }

    public final void c(long j6) {
        this.color = j6;
    }

    public final void d(String str) {
        this.fontFeatureSettings = str;
    }

    public final void e(long j6) {
        this.fontSize = j6;
    }

    public final void f(y yVar) {
        this.fontStyle = yVar;
    }

    public final void g(z zVar) {
        this.fontSynthesis = zVar;
    }

    public final void h(FontWeight fontWeight) {
        this.fontWeight = fontWeight;
    }

    public final void i(long j6) {
        this.letterSpacing = j6;
    }

    public final void j(Shadow shadow) {
        this.shadow = shadow;
    }

    public final void k(k kVar) {
        this.textDecoration = kVar;
    }

    public final void l(TextGeometricTransform textGeometricTransform) {
        this.textGeometricTransform = textGeometricTransform;
    }

    public final SpanStyle m() {
        return new SpanStyle(this.color, this.fontSize, this.fontWeight, this.fontStyle, this.fontSynthesis, this.fontFamily, this.fontFeatureSettings, this.letterSpacing, this.baselineShift, this.textGeometricTransform, this.localeList, this.background, this.textDecoration, this.shadow, null, null, 49152, null);
    }

    private f(long j6, long j7, FontWeight fontWeight, y yVar, z zVar, l lVar, String str, long j8, r3.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j9, k kVar, Shadow shadow) {
        this.color = j6;
        this.fontSize = j7;
        this.fontWeight = fontWeight;
        this.fontStyle = yVar;
        this.fontSynthesis = zVar;
        this.fontFamily = lVar;
        this.fontFeatureSettings = str;
        this.letterSpacing = j8;
        this.baselineShift = aVar;
        this.textGeometricTransform = textGeometricTransform;
        this.localeList = localeList;
        this.background = j9;
        this.textDecoration = kVar;
        this.shadow = shadow;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ f(long j6, long j7, FontWeight fontWeight, y yVar, z zVar, l lVar, String str, long j8, r3.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j9, k kVar, Shadow shadow, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        long jI = (i6 & 1) != 0 ? i0.INSTANCE.i() : j6;
        long jA = (i6 & 2) != 0 ? v.INSTANCE.a() : j7;
        FontWeight fontWeight2 = (i6 & 4) != 0 ? null : fontWeight;
        y yVar2 = (i6 & 8) != 0 ? null : yVar;
        z zVar2 = (i6 & 16) != 0 ? null : zVar;
        l lVar2 = (i6 & 32) != 0 ? null : lVar;
        String str2 = (i6 & 64) != 0 ? null : str;
        long jA2 = (i6 & 128) != 0 ? v.INSTANCE.a() : j8;
        r3.a aVar2 = (i6 & 256) != 0 ? null : aVar;
        TextGeometricTransform textGeometricTransform2 = (i6 & 512) != 0 ? null : textGeometricTransform;
        LocaleList localeList2 = (i6 & 1024) != 0 ? null : localeList;
        long jI2 = (i6 & 2048) != 0 ? i0.INSTANCE.i() : j9;
        y yVar3 = yVar2;
        z zVar3 = zVar2;
        l lVar3 = lVar2;
        String str3 = str2;
        long j10 = jA2;
        r3.a aVar3 = aVar2;
        TextGeometricTransform textGeometricTransform3 = textGeometricTransform2;
        LocaleList localeList3 = localeList2;
        long j11 = jI2;
        this(jI, jA, fontWeight2, yVar3, zVar3, lVar3, str3, j10, aVar3, textGeometricTransform3, localeList3, j11, (i6 & 4096) != 0 ? null : kVar, (i6 & 8192) != 0 ? null : shadow, null);
    }
}
