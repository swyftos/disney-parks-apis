package g0;

import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.i0;
import androidx.core.app.NotificationCompat;
import j3.SpanStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import n3.FontWeight;
import n3.a0;
import n3.m;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q3.LocaleList;
import u3.TextGeometricTransform;
import u3.k;
import x3.v;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bA\b\u0002\u0018\u00002\u00020\u0001B§\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010?\u001a\u0004\b@\u0010A\"\u0004\b/\u0010BR\"\u0010\u0010\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010\"\u001a\u0004\bC\u0010$\"\u0004\bD\u0010&R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\b'\u0010HR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010\u0017\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010\"\u001a\u0004\bU\u0010$\"\u0004\b!\u0010&R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010V\u001a\u0004\bW\u0010X\"\u0004\bO\u0010YR$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\bI\u0010^¨\u0006_"}, d2 = {"Lg0/f;", "", "Landroidx/compose/ui/graphics/i0;", "color", "Lx3/v;", "fontSize", "Ln3/e0;", "fontWeight", "Ln3/z;", "fontStyle", "Ln3/a0;", "fontSynthesis", "Ln3/m;", "fontFamily", "", "fontFeatureSettings", "letterSpacing", "Lu3/a;", "baselineShift", "Lu3/q;", "textGeometricTransform", "Lq3/e;", "localeList", "background", "Lu3/k;", "textDecoration", "Landroidx/compose/ui/graphics/v1;", "shadow", "<init>", "(JJLn3/e0;Ln3/z;Ln3/a0;Ln3/m;Ljava/lang/String;JLu3/a;Lu3/q;Lq3/e;JLu3/k;Landroidx/compose/ui/graphics/v1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lj3/p2;", "m", "()Lj3/p2;", "a", "J", "getColor-0d7_KjU", "()J", "c", "(J)V", "b", "getFontSize-XSAIIZE", "e", "Ln3/e0;", "getFontWeight", "()Ln3/e0;", "h", "(Ln3/e0;)V", "d", "Ln3/z;", "getFontStyle-4Lr2A7w", "()Ln3/z;", "f", "(Ln3/z;)V", "Ln3/a0;", "getFontSynthesis-ZQGJjVo", "()Ln3/a0;", "g", "(Ln3/a0;)V", "Ln3/m;", "getFontFamily", "()Ln3/m;", "setFontFamily", "(Ln3/m;)V", "Ljava/lang/String;", "getFontFeatureSettings", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "getLetterSpacing-XSAIIZE", "i", "Lu3/a;", "getBaselineShift-5SSeXJ0", "()Lu3/a;", "(Lu3/a;)V", "j", "Lu3/q;", "getTextGeometricTransform", "()Lu3/q;", "l", "(Lu3/q;)V", "k", "Lq3/e;", "getLocaleList", "()Lq3/e;", "setLocaleList", "(Lq3/e;)V", "getBackground-0d7_KjU", "Lu3/k;", "getTextDecoration", "()Lu3/k;", "(Lu3/k;)V", "n", "Landroidx/compose/ui/graphics/v1;", "getShadow", "()Landroidx/compose/ui/graphics/v1;", "(Landroidx/compose/ui/graphics/v1;)V", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private long color;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long fontSize;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private FontWeight fontWeight;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private z fontStyle;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private a0 fontSynthesis;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private m fontFamily;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private String fontFeatureSettings;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private long letterSpacing;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private u3.a baselineShift;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private TextGeometricTransform textGeometricTransform;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private LocaleList localeList;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private long background;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private k textDecoration;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Shadow shadow;

    public /* synthetic */ f(long j6, long j7, FontWeight fontWeight, z zVar, a0 a0Var, m mVar, String str, long j8, u3.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j9, k kVar, Shadow shadow, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, j7, fontWeight, zVar, a0Var, mVar, str, j8, aVar, textGeometricTransform, localeList, j9, kVar, shadow);
    }

    public final void a(long j6) {
        this.background = j6;
    }

    public final void b(@Nullable u3.a aVar) {
        this.baselineShift = aVar;
    }

    public final void c(long j6) {
        this.color = j6;
    }

    public final void d(@Nullable String str) {
        this.fontFeatureSettings = str;
    }

    public final void e(long j6) {
        this.fontSize = j6;
    }

    public final void f(@Nullable z zVar) {
        this.fontStyle = zVar;
    }

    public final void g(@Nullable a0 a0Var) {
        this.fontSynthesis = a0Var;
    }

    public final void h(@Nullable FontWeight fontWeight) {
        this.fontWeight = fontWeight;
    }

    public final void i(long j6) {
        this.letterSpacing = j6;
    }

    public final void j(@Nullable Shadow shadow) {
        this.shadow = shadow;
    }

    public final void k(@Nullable k kVar) {
        this.textDecoration = kVar;
    }

    public final void l(@Nullable TextGeometricTransform textGeometricTransform) {
        this.textGeometricTransform = textGeometricTransform;
    }

    @NotNull
    public final SpanStyle m() {
        return new SpanStyle(this.color, this.fontSize, this.fontWeight, this.fontStyle, this.fontSynthesis, this.fontFamily, this.fontFeatureSettings, this.letterSpacing, this.baselineShift, this.textGeometricTransform, this.localeList, this.background, this.textDecoration, this.shadow, null, null, 49152, null);
    }

    private f(long j6, long j7, FontWeight fontWeight, z zVar, a0 a0Var, m mVar, String str, long j8, u3.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j9, k kVar, Shadow shadow) {
        this.color = j6;
        this.fontSize = j7;
        this.fontWeight = fontWeight;
        this.fontStyle = zVar;
        this.fontSynthesis = a0Var;
        this.fontFamily = mVar;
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
    public /* synthetic */ f(long j6, long j7, FontWeight fontWeight, z zVar, a0 a0Var, m mVar, String str, long j8, u3.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j9, k kVar, Shadow shadow, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        long j10 = (i6 & 1) != 0 ? i0.INSTANCE.j() : j6;
        long jA = (i6 & 2) != 0 ? v.INSTANCE.a() : j7;
        FontWeight fontWeight2 = (i6 & 4) != 0 ? null : fontWeight;
        z zVar2 = (i6 & 8) != 0 ? null : zVar;
        a0 a0Var2 = (i6 & 16) != 0 ? null : a0Var;
        m mVar2 = (i6 & 32) != 0 ? null : mVar;
        String str2 = (i6 & 64) != 0 ? null : str;
        long jA2 = (i6 & 128) != 0 ? v.INSTANCE.a() : j8;
        u3.a aVar2 = (i6 & 256) != 0 ? null : aVar;
        TextGeometricTransform textGeometricTransform2 = (i6 & 512) != 0 ? null : textGeometricTransform;
        LocaleList localeList2 = (i6 & 1024) != 0 ? null : localeList;
        long j11 = (i6 & 2048) != 0 ? i0.INSTANCE.j() : j9;
        z zVar3 = zVar2;
        a0 a0Var3 = a0Var2;
        m mVar3 = mVar2;
        String str3 = str2;
        long j12 = jA2;
        u3.a aVar3 = aVar2;
        TextGeometricTransform textGeometricTransform3 = textGeometricTransform2;
        LocaleList localeList3 = localeList2;
        long j13 = j11;
        this(j10, jA, fontWeight2, zVar3, a0Var3, mVar3, str3, j12, aVar3, textGeometricTransform3, localeList3, j13, (i6 & NotificationCompat.FLAG_BUBBLE) != 0 ? null : kVar, (i6 & 8192) != 0 ? null : shadow, null);
    }
}
