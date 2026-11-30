package k3;

import androidx.compose.ui.graphics.v1;
import g2.g;
import g3.i0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import n3.e;
import r3.a;
import r3.h;
import r3.k;
import r3.q;
import r3.s;
import r3.u;
import u3.w;

/* JADX INFO: renamed from: cv.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\bH\"\u0014\u0010\u0001\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0002\"\u0014\u0010\u0004\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0002\"\u0014\u0010\u0005\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0002\"\u0014\u0010\u0006\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0002\"\u0014\u0010\u0007\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0002\"\u0014\u0010\b\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0002\"\u0014\u0010\t\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0002\"\u0014\u0010\n\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0002\"\u0017\u0010\u000b\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0002\u001a\u0004\b\f\u0010\r\"\u0017\u0010\u000e\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0002\u001a\u0004\b\u000f\u0010\r\"\u0017\u0010\u0010\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0002\u001a\u0004\b\u0011\u0010\r\"\u0017\u0010\u0012\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0002\u001a\u0004\b\u0013\u0010\r\"\u0017\u0010\u0014\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0002\u001a\u0004\b\u0015\u0010\r\"\u0017\u0010\u0016\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0002\u001a\u0004\b\u0017\u0010\r\"\u0017\u0010\u0018\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0002\u001a\u0004\b\u0019\u0010\r\"\u0017\u0010\u001a\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0002\u001a\u0004\b\u001b\u0010\r\"\u0017\u0010\u001c\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0002\u001a\u0004\b\u001d\u0010\r\"\u0017\u0010\u001e\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0002\u001a\u0004\b\u001f\u0010\r\"\u0017\u0010 \u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b \u0010\u0002\u001a\u0004\b!\u0010\r\"\u0017\u0010\"\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\"\u0010\u0002\u001a\u0004\b#\u0010\r\"\u0017\u0010$\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b$\u0010\u0002\u001a\u0004\b%\u0010\r\"\u0017\u0010&\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b&\u0010\u0002\u001a\u0004\b'\u0010\r\"\u0017\u0010(\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b(\u0010\u0002\u001a\u0004\b)\u0010\r\"\u0017\u0010*\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b*\u0010\u0002\u001a\u0004\b+\u0010\r\"\u0017\u0010,\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b,\u0010\u0002\u001a\u0004\b-\u0010\r\"\u0017\u0010.\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b.\u0010\u0002\u001a\u0004\b/\u0010\r\"\u0017\u00100\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b0\u0010\u0002\u001a\u0004\b1\u0010\r\"\u0017\u00102\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b2\u0010\u0002\u001a\u0004\b3\u0010\r\"\u0017\u00104\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b4\u0010\u0002\u001a\u0004\b5\u0010\r\"\u0017\u00106\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b6\u0010\u0002\u001a\u0004\b7\u0010\r\"\u0017\u00108\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b8\u0010\u0002\u001a\u0004\b9\u0010\r\"\u0017\u0010:\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b:\u0010\u0002\u001a\u0004\b;\u0010\r\"\u0017\u0010<\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b<\u0010\u0002\u001a\u0004\b=\u0010\r\"\u0017\u0010>\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b>\u0010\u0002\u001a\u0004\b?\u0010\r\"\u0017\u0010@\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b@\u0010\u0002\u001a\u0004\bA\u0010\r\"\u0017\u0010B\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bB\u0010\u0002\u001a\u0004\bC\u0010\r\"\u0017\u0010D\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bD\u0010\u0002\u001a\u0004\bE\u0010\r\"\u0017\u0010F\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bF\u0010\u0002\u001a\u0004\bG\u0010\r¨\u0006H"}, d2 = {"Lg3/z2;", "TWDCBaseMedium", "Lg3/z2;", "TWDCBaseExtraBold", "TWDCBaseBold", "TWDCBaseNormal", "TWDCBasePlum900ExtraBold", "TWDCBasePlum700Bold", "TWDCBaseHeavy", "TWDCBaseHeavyBlue700", "TWDCBaseLight", "TWDC16Plum900Medium", "getTWDC16Plum900Medium", "()Lg3/z2;", "TWDCBlue700", "c", "TWDC16Plum900ExtraBold", "getTWDC16Plum900ExtraBold", "TWDC20Plum900ExtraBold", "getTWDC20Plum900ExtraBold", "TWDC28Plum900ExtraBold", "getTWDC28Plum900ExtraBold", "TWDC16Plum900Bold", "getTWDC16Plum900Bold", "TWDC16Blue650Bold", "getTWDC16Blue650Bold", "TWDC14Plum900ExtraBold", "getTWDC14Plum900ExtraBold", "TWDC14Plum700Bold", "getTWDC14Plum700Bold", "TWDC14Plum700Normal", "getTWDC14Plum700Normal", "TWDC12WhiteNormal", "getTWDC12WhiteNormal", "TWDC14Plum900Normal", "getTWDC14Plum900Normal", "TWDC14WhiteBold", "getTWDC14WhiteBold", "TWDC16Blue650Normal", "getTWDC16Blue650Normal", "TWDC12White", "b", "TWDCHeavy12Blue700", "d", "TWDCHeavy16Blue700", "e", "TWDCHeavy12Grey800", "getTWDCHeavy12Grey800", "TWDCHeavy20SlateCustomCardLightText", "getTWDCHeavy20SlateCustomCardLightText", "TWDCRoman18Slate800", "i", "TWDCLight16Grey600", "g", "TWDCLight14Grey700", "f", "TWDCLight12Grey800", "getTWDCLight12Grey800", "TWDCLight16Slate800", "h", "TWDCHeavy12SlateLineMuted", "getTWDCHeavy12SlateLineMuted", "TWDCLight12SlateLineMuted", "getTWDCLight12SlateLineMuted", "TWDCLight20", "getTWDCLight20", "TWDCLight16", "getTWDCLight16", "TWDCLight16TextMutedSlate", "getTWDCLight16TextMutedSlate", "Peptasia", "a", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class z2 {
    private static final g3.z2 Peptasia;
    private static final g3.z2 TWDC12White;
    private static final g3.z2 TWDC12WhiteNormal;
    private static final g3.z2 TWDC14Plum700Bold;
    private static final g3.z2 TWDC14Plum700Normal;
    private static final g3.z2 TWDC14Plum900ExtraBold;
    private static final g3.z2 TWDC14Plum900Normal;
    private static final g3.z2 TWDC14WhiteBold;
    private static final g3.z2 TWDC16Blue650Bold;
    private static final g3.z2 TWDC16Blue650Normal;
    private static final g3.z2 TWDC16Plum900Bold;
    private static final g3.z2 TWDC16Plum900ExtraBold;
    private static final g3.z2 TWDC16Plum900Medium;
    private static final g3.z2 TWDC20Plum900ExtraBold;
    private static final g3.z2 TWDC28Plum900ExtraBold;
    private static final g3.z2 TWDCBaseBold;
    private static final g3.z2 TWDCBaseExtraBold;
    private static final g3.z2 TWDCBaseHeavy;
    private static final g3.z2 TWDCBaseHeavyBlue700;
    private static final g3.z2 TWDCBaseLight;
    private static final g3.z2 TWDCBaseMedium;
    private static final g3.z2 TWDCBaseNormal;
    private static final g3.z2 TWDCBasePlum700Bold;
    private static final g3.z2 TWDCBasePlum900ExtraBold;
    private static final g3.z2 TWDCBlue700;
    private static final g3.z2 TWDCHeavy12Blue700;
    private static final g3.z2 TWDCHeavy12Grey800;
    private static final g3.z2 TWDCHeavy12SlateLineMuted;
    private static final g3.z2 TWDCHeavy16Blue700;
    private static final g3.z2 TWDCHeavy20SlateCustomCardLightText;
    private static final g3.z2 TWDCLight12Grey800;
    private static final g3.z2 TWDCLight12SlateLineMuted;
    private static final g3.z2 TWDCLight14Grey700;
    private static final g3.z2 TWDCLight16;
    private static final g3.z2 TWDCLight16Grey600;
    private static final g3.z2 TWDCLight16Slate800;
    private static final g3.z2 TWDCLight16TextMutedSlate;
    private static final g3.z2 TWDCLight20;
    private static final g3.z2 TWDCRoman18Slate800;

    static {
        l lVarB = l.b();
        d0.a aVar = d0.b;
        g3.z2 z2Var = new g3.z2(0L, 0L, aVar.e(), (y) null, (z) null, lVarB, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777179, (DefaultConstructorMarker) null);
        TWDCBaseMedium = z2Var;
        g3.z2 z2Var2 = new g3.z2(0L, 0L, aVar.c(), (y) null, (z) null, l.b(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777179, (DefaultConstructorMarker) null);
        TWDCBaseExtraBold = z2Var2;
        g3.z2 z2Var3 = new g3.z2(0L, 0L, aVar.b(), (y) null, (z) null, l.b(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777179, (DefaultConstructorMarker) null);
        TWDCBaseBold = z2Var3;
        g3.z2 z2Var4 = new g3.z2(0L, 0L, aVar.f(), (y) null, (z) null, l.b(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777179, (DefaultConstructorMarker) null);
        TWDCBaseNormal = z2Var4;
        g3.z2 z2VarC = g3.z2.c(z2Var2, a.r(), 0L, (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777214, (Object) null);
        TWDCBasePlum900ExtraBold = z2VarC;
        g3.z2 z2VarC2 = g3.z2.c(z2Var3, a.q(), 0L, (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777214, (Object) null);
        TWDCBasePlum700Bold = z2VarC2;
        g3.z2 z2Var5 = new g3.z2(0L, 0L, (d0) null, (y) null, (z) null, l.c(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777183, (DefaultConstructorMarker) null);
        TWDCBaseHeavy = z2Var5;
        TWDCBaseHeavyBlue700 = g3.z2.c(z2Var5, a.c(), 0L, (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777214, (Object) null);
        TWDCBaseLight = new g3.z2(0L, 0L, (d0) null, (y) null, (z) null, l.d(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777183, (DefaultConstructorMarker) null);
        TWDC16Plum900Medium = g3.z2.c(z2Var, a.r(), w.f(16), (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777212, (Object) null);
        TWDCBlue700 = new g3.z2(a.c(), 0L, (d0) null, (y) null, (z) null, l.b(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777182, (DefaultConstructorMarker) null);
        TWDC16Plum900ExtraBold = g3.z2.c(z2VarC, 0L, w.f(16), (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777213, (Object) null);
        TWDC20Plum900ExtraBold = g3.z2.c(z2VarC, 0L, w.f(20), (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777213, (Object) null);
        TWDC28Plum900ExtraBold = g3.z2.c(z2VarC, 0L, w.f(28), (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777213, (Object) null);
        TWDC16Plum900Bold = g3.z2.c(z2Var3, a.r(), w.f(16), (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777212, (Object) null);
        TWDC16Blue650Bold = g3.z2.c(z2Var3, a.b(), w.f(14), (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777212, (Object) null);
        TWDC14Plum900ExtraBold = g3.z2.c(z2VarC, 0L, w.f(14), (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777213, (Object) null);
        TWDC14Plum700Bold = g3.z2.c(z2VarC2, 0L, w.f(14), (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777213, (Object) null);
        TWDC14Plum700Normal = g3.z2.c(z2Var4, a.q(), w.f(14), (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777212, (Object) null);
        long jF = w.f(12);
        androidx.compose.ui.graphics.i0.a aVar2 = androidx.compose.ui.graphics.i0.b;
        TWDC12WhiteNormal = g3.z2.c(z2Var4, aVar2.j(), jF, (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777212, (Object) null);
        TWDC14Plum900Normal = g3.z2.c(z2Var4, a.r(), w.f(14), (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777212, (Object) null);
        TWDC14WhiteBold = g3.z2.c(z2Var3, aVar2.j(), w.f(14), (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777212, (Object) null);
        TWDC16Blue650Normal = g3.z2.c(z2Var4, a.b(), w.f(16), (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777212, (Object) null);
        TWDC12White = new g3.z2(aVar2.j(), w.f(12), aVar.b(), (y) null, (z) null, l.e(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777176, (DefaultConstructorMarker) null);
        TWDCHeavy12Blue700 = new g3.z2(a.c(), w.f(12), (d0) null, (y) null, (z) null, l.c(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777180, (DefaultConstructorMarker) null);
        TWDCHeavy16Blue700 = new g3.z2(a.c(), w.f(16), (d0) null, (y) null, (z) null, l.c(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777180, (DefaultConstructorMarker) null);
        g3.z2 z2Var6 = new g3.z2(a.l(), w.f(12), (d0) null, (y) null, (z) null, l.c(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777180, (DefaultConstructorMarker) null);
        TWDCHeavy12Grey800 = z2Var6;
        TWDCHeavy20SlateCustomCardLightText = new g3.z2(a.u(), w.f(20), (d0) null, (y) null, (z) null, l.c(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777180, (DefaultConstructorMarker) null);
        TWDCRoman18Slate800 = new g3.z2(a.s(), w.f(18), (d0) null, (y) null, (z) null, l.e(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777180, (DefaultConstructorMarker) null);
        TWDCLight16Grey600 = new g3.z2(a.j(), w.f(16), (d0) null, (y) null, (z) null, l.d(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777180, (DefaultConstructorMarker) null);
        TWDCLight14Grey700 = new g3.z2(a.k(), w.f(14), (d0) null, (y) null, (z) null, l.d(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777180, (DefaultConstructorMarker) null);
        g3.z2 z2Var7 = new g3.z2(a.l(), w.f(12), (d0) null, (y) null, (z) null, l.d(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777180, (DefaultConstructorMarker) null);
        TWDCLight12Grey800 = z2Var7;
        TWDCLight16Slate800 = new g3.z2(a.s(), w.f(16), (d0) null, (y) null, (z) null, l.d(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777180, (DefaultConstructorMarker) null);
        TWDCHeavy12SlateLineMuted = g3.z2.c(z2Var6, a.v(), 0L, aVar.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777210, (Object) null);
        TWDCLight12SlateLineMuted = g3.z2.c(z2Var7, a.v(), 0L, aVar.f(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777210, (Object) null);
        TWDCLight20 = new g3.z2(0L, w.f(20), aVar.f(), (y) null, (z) null, l.d(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777177, (DefaultConstructorMarker) null);
        g3.z2 z2Var8 = new g3.z2(0L, w.f(16), aVar.f(), (y) null, (z) null, l.d(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777177, (DefaultConstructorMarker) null);
        TWDCLight16 = z2Var8;
        TWDCLight16TextMutedSlate = g3.z2.c(z2Var8, a.w(), 0L, (d0) null, (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777214, (Object) null);
        Peptasia = new g3.z2(a.t(), 0L, (d0) null, (y) null, (z) null, l.a(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (i0) null, (h) null, 0, 0, (u) null, 16777182, (DefaultConstructorMarker) null);
    }

    public static final g3.z2 a() {
        return Peptasia;
    }

    public static final g3.z2 b() {
        return TWDC12White;
    }

    public static final g3.z2 c() {
        return TWDCBlue700;
    }

    public static final g3.z2 d() {
        return TWDCHeavy12Blue700;
    }

    public static final g3.z2 e() {
        return TWDCHeavy16Blue700;
    }

    public static final g3.z2 f() {
        return TWDCLight14Grey700;
    }

    public static final g3.z2 g() {
        return TWDCLight16Grey600;
    }

    public static final g3.z2 h() {
        return TWDCLight16Slate800;
    }

    public static final g3.z2 i() {
        return TWDCRoman18Slate800;
    }
}
