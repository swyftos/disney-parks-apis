package n3;

import androidx.compose.ui.graphics.v1;
import c1.qa;
import com.disney.wdpro.fnb.commons.e;
import j2.g;
import j3.g3;
import j3.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import u3.a;
import u3.h;
import u3.k;
import u3.q;
import u3.s;
import u3.u;
import x3.w;

/* JADX INFO: renamed from: xp.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0017\u0010\u0001\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0004\"\u0017\u0010\u0007\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0002\u001a\u0004\b\b\u0010\u0004\"\u0017\u0010\t\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0004\"\u0017\u0010\u000b\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0002\u001a\u0004\b\f\u0010\u0004\"\u0017\u0010\r\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\r\u0010\u0002\u001a\u0004\b\u000e\u0010\u0004\"\u0017\u0010\u000f\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0002\u001a\u0004\b\u0010\u0010\u0004\"\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Ln3/m;", "TWDCFontFamily", "Ln3/m;", "b", "()Ln3/m;", "TWDCRomanFontFamily", "f", "TWDCBlackRealFontFamily", "getTWDCBlackRealFontFamily", "TWDCHeavyFontFamily", "c", "TWDCLightFontFamily", "d", "TWDCMediumFontFamily", "e", "PeptasiaFontFamily", "a", "Lc1/qa;", "TWDCRomanTypography", "Lc1/qa;", "g", "()Lc1/qa;", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class m {

    @NotNull
    private static final n3.m PeptasiaFontFamily;

    @NotNull
    private static final n3.m TWDCBlackRealFontFamily;

    @NotNull
    private static final n3.m TWDCFontFamily;

    @NotNull
    private static final n3.m TWDCHeavyFontFamily;

    @NotNull
    private static final n3.m TWDCLightFontFamily;

    @NotNull
    private static final n3.m TWDCMediumFontFamily;

    @NotNull
    private static final n3.m TWDCRomanFontFamily;

    @NotNull
    private static final qa TWDCRomanTypography;

    static {
        l lVarB = t.b(e.inspiretwdc_medium, (e0) null, 0, 0, 14, (Object) null);
        int i = e.inspiretwdc_black;
        e0.a aVar = e0.b;
        TWDCFontFamily = n.c(new l[]{lVarB, t.b(i, aVar.a(), 0, 0, 12, (Object) null), t.b(e.inspiretwdc_light, aVar.d(), 0, 0, 12, (Object) null)});
        int i2 = e.inspiretwdc_roman;
        z.a aVar2 = z.b;
        n3.m mVarC = n.c(new l[]{t.b(i2, (e0) null, aVar2.b(), 0, 10, (Object) null), t.b(e.inspiretwdc_italic, (e0) null, aVar2.a(), 0, 10, (Object) null)});
        TWDCRomanFontFamily = mVarC;
        TWDCBlackRealFontFamily = n.c(new l[]{t.b(e.inspiretwdc_black, (e0) null, aVar2.b(), 0, 10, (Object) null), t.b(e.inspiretwdc_black_italic, (e0) null, aVar2.a(), 0, 10, (Object) null)});
        TWDCHeavyFontFamily = n.c(new l[]{t.b(e.inspiretwdc_heavy, (e0) null, aVar2.b(), 0, 10, (Object) null), t.b(e.inspiretwdc_heavy_italic, (e0) null, aVar2.a(), 0, 10, (Object) null)});
        TWDCLightFontFamily = n.c(new l[]{t.b(e.inspiretwdc_light, (e0) null, aVar2.b(), 0, 10, (Object) null), t.b(e.inspiretwdc_light_italic, (e0) null, aVar2.a(), 0, 10, (Object) null)});
        TWDCMediumFontFamily = n.c(new l[]{t.b(e.inspiretwdc_medium, (e0) null, aVar2.b(), 0, 10, (Object) null), t.b(e.inspiretwdc_medium_italic, (e0) null, aVar2.a(), 0, 10, (Object) null)});
        PeptasiaFontFamily = n.c(new l[]{t.b(e.peptasia, (e0) null, 0, 0, 14, (Object) null)});
        TWDCRomanTypography = new qa((n3.m) null, (g3) null, (g3) null, (g3) null, (g3) null, (g3) null, (g3) null, (g3) null, (g3) null, new g3(0L, w.i(16), aVar.f(), (z) null, (a0) null, mVarC, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777177, (DefaultConstructorMarker) null), (g3) null, (g3) null, (g3) null, (g3) null, 15871, (DefaultConstructorMarker) null);
    }

    @NotNull
    public static final n3.m a() {
        return PeptasiaFontFamily;
    }

    @NotNull
    public static final n3.m b() {
        return TWDCFontFamily;
    }

    @NotNull
    public static final n3.m c() {
        return TWDCHeavyFontFamily;
    }

    @NotNull
    public static final n3.m d() {
        return TWDCLightFontFamily;
    }

    @NotNull
    public static final n3.m e() {
        return TWDCMediumFontFamily;
    }

    @NotNull
    public static final n3.m f() {
        return TWDCRomanFontFamily;
    }

    @NotNull
    public static final qa g() {
        return TWDCRomanTypography;
    }
}
