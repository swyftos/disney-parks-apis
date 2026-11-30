package n3;

import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.v1;
import j2.g;
import j3.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import q3.e;
import u3.a;
import u3.h;
import u3.k;
import u3.q;
import u3.s;
import u3.u;
import x3.w;

/* JADX INFO: renamed from: xp.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\bH\"\u0014\u0010\u0001\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0002\"\u0014\u0010\u0004\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0002\"\u0014\u0010\u0005\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0002\"\u0014\u0010\u0006\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0002\"\u0014\u0010\u0007\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0002\"\u0014\u0010\b\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0002\"\u0014\u0010\t\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0002\"\u0014\u0010\n\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0002\"\u0017\u0010\u000b\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0002\u001a\u0004\b\f\u0010\r\"\u0017\u0010\u000e\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0002\u001a\u0004\b\u000f\u0010\r\"\u0017\u0010\u0010\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0002\u001a\u0004\b\u0011\u0010\r\"\u0017\u0010\u0012\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0002\u001a\u0004\b\u0013\u0010\r\"\u0017\u0010\u0014\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0002\u001a\u0004\b\u0015\u0010\r\"\u0017\u0010\u0016\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0002\u001a\u0004\b\u0017\u0010\r\"\u0017\u0010\u0018\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0002\u001a\u0004\b\u0019\u0010\r\"\u0017\u0010\u001a\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0002\u001a\u0004\b\u001b\u0010\r\"\u0017\u0010\u001c\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0002\u001a\u0004\b\u001d\u0010\r\"\u0017\u0010\u001e\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0002\u001a\u0004\b\u001f\u0010\r\"\u0017\u0010 \u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b \u0010\u0002\u001a\u0004\b!\u0010\r\"\u0017\u0010\"\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\"\u0010\u0002\u001a\u0004\b#\u0010\r\"\u0017\u0010$\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b$\u0010\u0002\u001a\u0004\b%\u0010\r\"\u0017\u0010&\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b&\u0010\u0002\u001a\u0004\b'\u0010\r\"\u0017\u0010(\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b(\u0010\u0002\u001a\u0004\b)\u0010\r\"\u0017\u0010*\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b*\u0010\u0002\u001a\u0004\b+\u0010\r\"\u0017\u0010,\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b,\u0010\u0002\u001a\u0004\b-\u0010\r\"\u0017\u0010.\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b.\u0010\u0002\u001a\u0004\b/\u0010\r\"\u0017\u00100\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b0\u0010\u0002\u001a\u0004\b1\u0010\r\"\u0017\u00102\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b2\u0010\u0002\u001a\u0004\b3\u0010\r\"\u0017\u00104\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b4\u0010\u0002\u001a\u0004\b5\u0010\r\"\u0017\u00106\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b6\u0010\u0002\u001a\u0004\b7\u0010\r\"\u0017\u00108\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b8\u0010\u0002\u001a\u0004\b9\u0010\r\"\u0017\u0010:\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b:\u0010\u0002\u001a\u0004\b;\u0010\r\"\u0017\u0010<\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b<\u0010\u0002\u001a\u0004\b=\u0010\r\"\u0017\u0010>\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b>\u0010\u0002\u001a\u0004\b?\u0010\r\"\u0017\u0010@\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b@\u0010\u0002\u001a\u0004\bA\u0010\r\"\u0017\u0010B\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bB\u0010\u0002\u001a\u0004\bC\u0010\r\"\u0017\u0010D\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bD\u0010\u0002\u001a\u0004\bE\u0010\r\"\u0017\u0010F\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bF\u0010\u0002\u001a\u0004\bG\u0010\r¨\u0006H"}, d2 = {"Lj3/g3;", "TWDCBaseMedium", "Lj3/g3;", "TWDCBaseExtraBold", "TWDCBaseBold", "TWDCBaseNormal", "TWDCBasePlum900ExtraBold", "TWDCBasePlum700Bold", "TWDCBaseHeavy", "TWDCBaseHeavyBlue700", "TWDCBaseLight", "TWDC16Plum900Medium", "getTWDC16Plum900Medium", "()Lj3/g3;", "TWDCBlue700", "j", "TWDC16Plum900ExtraBold", "h", "TWDC20Plum900ExtraBold", "i", "TWDC28Plum900ExtraBold", "getTWDC28Plum900ExtraBold", "TWDC16Plum900Bold", "getTWDC16Plum900Bold", "TWDC16Blue650Bold", "getTWDC16Blue650Bold", "TWDC14Plum900ExtraBold", "e", "TWDC14Plum700Bold", "c", "TWDC14Plum700Normal", "d", "TWDC12WhiteNormal", "getTWDC12WhiteNormal", "TWDC14Plum900Normal", "getTWDC14Plum900Normal", "TWDC14WhiteBold", "f", "TWDC16Blue650Normal", "g", "TWDC12White", "b", "TWDCHeavy12Blue700", "k", "TWDCHeavy16Blue700", "m", "TWDCHeavy12Grey800", "l", "TWDCHeavy20SlateCustomCardLightText", "getTWDCHeavy20SlateCustomCardLightText", "TWDCRoman18Slate800", "r", "TWDCLight16Grey600", "p", "TWDCLight14Grey700", "o", "TWDCLight12Grey800", "n", "TWDCLight16Slate800", "q", "TWDCHeavy12SlateLineMuted", "getTWDCHeavy12SlateLineMuted", "TWDCLight12SlateLineMuted", "getTWDCLight12SlateLineMuted", "TWDCLight20", "getTWDCLight20", "TWDCLight16", "getTWDCLight16", "TWDCLight16TextMutedSlate", "getTWDCLight16TextMutedSlate", "Peptasia", "a", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class g3 {

    @NotNull
    private static final j3.g3 Peptasia;

    @NotNull
    private static final j3.g3 TWDC12White;

    @NotNull
    private static final j3.g3 TWDC12WhiteNormal;

    @NotNull
    private static final j3.g3 TWDC14Plum700Bold;

    @NotNull
    private static final j3.g3 TWDC14Plum700Normal;

    @NotNull
    private static final j3.g3 TWDC14Plum900ExtraBold;

    @NotNull
    private static final j3.g3 TWDC14Plum900Normal;

    @NotNull
    private static final j3.g3 TWDC14WhiteBold;

    @NotNull
    private static final j3.g3 TWDC16Blue650Bold;

    @NotNull
    private static final j3.g3 TWDC16Blue650Normal;

    @NotNull
    private static final j3.g3 TWDC16Plum900Bold;

    @NotNull
    private static final j3.g3 TWDC16Plum900ExtraBold;

    @NotNull
    private static final j3.g3 TWDC16Plum900Medium;

    @NotNull
    private static final j3.g3 TWDC20Plum900ExtraBold;

    @NotNull
    private static final j3.g3 TWDC28Plum900ExtraBold;

    @NotNull
    private static final j3.g3 TWDCBaseBold;

    @NotNull
    private static final j3.g3 TWDCBaseExtraBold;

    @NotNull
    private static final j3.g3 TWDCBaseHeavy;

    @NotNull
    private static final j3.g3 TWDCBaseHeavyBlue700;

    @NotNull
    private static final j3.g3 TWDCBaseLight;

    @NotNull
    private static final j3.g3 TWDCBaseMedium;

    @NotNull
    private static final j3.g3 TWDCBaseNormal;

    @NotNull
    private static final j3.g3 TWDCBasePlum700Bold;

    @NotNull
    private static final j3.g3 TWDCBasePlum900ExtraBold;

    @NotNull
    private static final j3.g3 TWDCBlue700;

    @NotNull
    private static final j3.g3 TWDCHeavy12Blue700;

    @NotNull
    private static final j3.g3 TWDCHeavy12Grey800;

    @NotNull
    private static final j3.g3 TWDCHeavy12SlateLineMuted;

    @NotNull
    private static final j3.g3 TWDCHeavy16Blue700;

    @NotNull
    private static final j3.g3 TWDCHeavy20SlateCustomCardLightText;

    @NotNull
    private static final j3.g3 TWDCLight12Grey800;

    @NotNull
    private static final j3.g3 TWDCLight12SlateLineMuted;

    @NotNull
    private static final j3.g3 TWDCLight14Grey700;

    @NotNull
    private static final j3.g3 TWDCLight16;

    @NotNull
    private static final j3.g3 TWDCLight16Grey600;

    @NotNull
    private static final j3.g3 TWDCLight16Slate800;

    @NotNull
    private static final j3.g3 TWDCLight16TextMutedSlate;

    @NotNull
    private static final j3.g3 TWDCLight20;

    @NotNull
    private static final j3.g3 TWDCRoman18Slate800;

    static {
        m mVarB = m.b();
        e0.a aVar = e0.b;
        j3.g3 g3Var = new j3.g3(0L, 0L, aVar.e(), (z) null, (a0) null, mVarB, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777179, (DefaultConstructorMarker) null);
        TWDCBaseMedium = g3Var;
        j3.g3 g3Var2 = new j3.g3(0L, 0L, aVar.c(), (z) null, (a0) null, m.b(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777179, (DefaultConstructorMarker) null);
        TWDCBaseExtraBold = g3Var2;
        j3.g3 g3Var3 = new j3.g3(0L, 0L, aVar.b(), (z) null, (a0) null, m.b(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777179, (DefaultConstructorMarker) null);
        TWDCBaseBold = g3Var3;
        j3.g3 g3Var4 = new j3.g3(0L, 0L, aVar.f(), (z) null, (a0) null, m.b(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777179, (DefaultConstructorMarker) null);
        TWDCBaseNormal = g3Var4;
        j3.g3 g3VarC = j3.g3.c(g3Var2, a.z(), 0L, (e0) null, (z) null, (a0) null, (m) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777214, (Object) null);
        TWDCBasePlum900ExtraBold = g3VarC;
        j3.g3 g3VarC2 = j3.g3.c(g3Var3, a.y(), 0L, (e0) null, (z) null, (a0) null, (m) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777214, (Object) null);
        TWDCBasePlum700Bold = g3VarC2;
        j3.g3 g3Var5 = new j3.g3(0L, 0L, (e0) null, (z) null, (a0) null, m.c(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777183, (DefaultConstructorMarker) null);
        TWDCBaseHeavy = g3Var5;
        TWDCBaseHeavyBlue700 = j3.g3.c(g3Var5, a.d(), 0L, (e0) null, (z) null, (a0) null, (m) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777214, (Object) null);
        TWDCBaseLight = new j3.g3(0L, 0L, (e0) null, (z) null, (a0) null, m.d(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777183, (DefaultConstructorMarker) null);
        TWDC16Plum900Medium = j3.g3.c(g3Var, a.z(), w.i(16), (e0) null, (z) null, (a0) null, (m) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777212, (Object) null);
        TWDCBlue700 = new j3.g3(a.d(), 0L, (e0) null, (z) null, (a0) null, m.b(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777182, (DefaultConstructorMarker) null);
        TWDC16Plum900ExtraBold = j3.g3.c(g3VarC, 0L, w.i(16), (e0) null, (z) null, (a0) null, (m) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777213, (Object) null);
        TWDC20Plum900ExtraBold = j3.g3.c(g3VarC, 0L, w.i(20), (e0) null, (z) null, (a0) null, (m) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777213, (Object) null);
        TWDC28Plum900ExtraBold = j3.g3.c(g3VarC, 0L, w.i(28), (e0) null, (z) null, (a0) null, (m) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777213, (Object) null);
        TWDC16Plum900Bold = j3.g3.c(g3Var3, a.z(), w.i(16), (e0) null, (z) null, (a0) null, (m) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777212, (Object) null);
        TWDC16Blue650Bold = j3.g3.c(g3Var3, a.c(), w.i(14), (e0) null, (z) null, (a0) null, (m) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777212, (Object) null);
        TWDC14Plum900ExtraBold = j3.g3.c(g3VarC, 0L, w.i(14), (e0) null, (z) null, (a0) null, (m) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777213, (Object) null);
        TWDC14Plum700Bold = j3.g3.c(g3VarC2, 0L, w.i(14), (e0) null, (z) null, (a0) null, (m) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777213, (Object) null);
        TWDC14Plum700Normal = j3.g3.c(g3Var4, a.y(), w.i(14), (e0) null, (z) null, (a0) null, (m) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777212, (Object) null);
        long jI = w.i(12);
        i0.a aVar2 = i0.b;
        TWDC12WhiteNormal = j3.g3.c(g3Var4, aVar2.k(), jI, (e0) null, (z) null, (a0) null, (m) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777212, (Object) null);
        TWDC14Plum900Normal = j3.g3.c(g3Var4, a.z(), w.i(14), (e0) null, (z) null, (a0) null, (m) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777212, (Object) null);
        TWDC14WhiteBold = j3.g3.c(g3Var3, aVar2.k(), w.i(14), (e0) null, (z) null, (a0) null, (m) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777212, (Object) null);
        TWDC16Blue650Normal = j3.g3.c(g3Var4, a.c(), w.i(16), (e0) null, (z) null, (a0) null, (m) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777212, (Object) null);
        TWDC12White = new j3.g3(aVar2.k(), w.i(12), aVar.b(), (z) null, (a0) null, m.f(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777176, (DefaultConstructorMarker) null);
        TWDCHeavy12Blue700 = new j3.g3(a.d(), w.i(12), (e0) null, (z) null, (a0) null, m.c(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777180, (DefaultConstructorMarker) null);
        TWDCHeavy16Blue700 = new j3.g3(a.d(), w.i(16), (e0) null, (z) null, (a0) null, m.c(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777180, (DefaultConstructorMarker) null);
        j3.g3 g3Var6 = new j3.g3(a.r(), w.i(12), (e0) null, (z) null, (a0) null, m.c(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777180, (DefaultConstructorMarker) null);
        TWDCHeavy12Grey800 = g3Var6;
        TWDCHeavy20SlateCustomCardLightText = new j3.g3(a.E(), w.i(20), (e0) null, (z) null, (a0) null, m.c(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777180, (DefaultConstructorMarker) null);
        TWDCRoman18Slate800 = new j3.g3(a.B(), w.i(18), (e0) null, (z) null, (a0) null, m.f(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777180, (DefaultConstructorMarker) null);
        TWDCLight16Grey600 = new j3.g3(a.p(), w.i(16), (e0) null, (z) null, (a0) null, m.d(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777180, (DefaultConstructorMarker) null);
        TWDCLight14Grey700 = new j3.g3(a.q(), w.i(14), (e0) null, (z) null, (a0) null, m.d(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777180, (DefaultConstructorMarker) null);
        j3.g3 g3Var7 = new j3.g3(a.r(), w.i(12), (e0) null, (z) null, (a0) null, m.d(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777180, (DefaultConstructorMarker) null);
        TWDCLight12Grey800 = g3Var7;
        TWDCLight16Slate800 = new j3.g3(a.B(), w.i(16), (e0) null, (z) null, (a0) null, m.d(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777180, (DefaultConstructorMarker) null);
        TWDCHeavy12SlateLineMuted = j3.g3.c(g3Var6, a.F(), 0L, aVar.f(), (z) null, (a0) null, (m) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777210, (Object) null);
        TWDCLight12SlateLineMuted = j3.g3.c(g3Var7, a.F(), 0L, aVar.f(), (z) null, (a0) null, (m) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777210, (Object) null);
        TWDCLight20 = new j3.g3(0L, w.i(20), aVar.f(), (z) null, (a0) null, m.d(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777177, (DefaultConstructorMarker) null);
        j3.g3 g3Var8 = new j3.g3(0L, w.i(16), aVar.f(), (z) null, (a0) null, m.d(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777177, (DefaultConstructorMarker) null);
        TWDCLight16 = g3Var8;
        TWDCLight16TextMutedSlate = j3.g3.c(g3Var8, a.G(), 0L, (e0) null, (z) null, (a0) null, (m) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777214, (Object) null);
        Peptasia = new j3.g3(a.C(), 0L, (e0) null, (z) null, (a0) null, m.a(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777182, (DefaultConstructorMarker) null);
    }

    @NotNull
    public static final j3.g3 a() {
        return Peptasia;
    }

    @NotNull
    public static final j3.g3 b() {
        return TWDC12White;
    }

    @NotNull
    public static final j3.g3 c() {
        return TWDC14Plum700Bold;
    }

    @NotNull
    public static final j3.g3 d() {
        return TWDC14Plum700Normal;
    }

    @NotNull
    public static final j3.g3 e() {
        return TWDC14Plum900ExtraBold;
    }

    @NotNull
    public static final j3.g3 f() {
        return TWDC14WhiteBold;
    }

    @NotNull
    public static final j3.g3 g() {
        return TWDC16Blue650Normal;
    }

    @NotNull
    public static final j3.g3 h() {
        return TWDC16Plum900ExtraBold;
    }

    @NotNull
    public static final j3.g3 i() {
        return TWDC20Plum900ExtraBold;
    }

    @NotNull
    public static final j3.g3 j() {
        return TWDCBlue700;
    }

    @NotNull
    public static final j3.g3 k() {
        return TWDCHeavy12Blue700;
    }

    @NotNull
    public static final j3.g3 l() {
        return TWDCHeavy12Grey800;
    }

    @NotNull
    public static final j3.g3 m() {
        return TWDCHeavy16Blue700;
    }

    @NotNull
    public static final j3.g3 n() {
        return TWDCLight12Grey800;
    }

    @NotNull
    public static final j3.g3 o() {
        return TWDCLight14Grey700;
    }

    @NotNull
    public static final j3.g3 p() {
        return TWDCLight16Grey600;
    }

    @NotNull
    public static final j3.g3 q() {
        return TWDCLight16Slate800;
    }

    @NotNull
    public static final j3.g3 r() {
        return TWDCRoman18Slate800;
    }
}
