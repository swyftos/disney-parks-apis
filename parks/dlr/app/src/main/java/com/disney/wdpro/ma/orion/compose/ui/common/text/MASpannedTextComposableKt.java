package com.disney.wdpro.ma.orion.compose.ui.common.text;

import androidx.compose.ui.e;
import androidx.compose.ui.graphics.v1;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.orion.compose.ui.common.text.MASpannedTextComposableKt;
import com.looksery.sdk.touch.Gestures;
import j2.g;
import j3.g3;
import j3.h0;
import j3.l0;
import j3.m0;
import j3.p2;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import n3.a0;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.a;
import u3.h;
import u3.j;
import u3.k;
import u3.q;
import u3.s;
import u3.u;
import x3.x;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a/\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/common/text/MASpannedTextModel;", "input", "Landroidx/compose/ui/e;", "modifier", "", "lineHeight", "", "MASpannedTextComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/common/text/MASpannedTextModel;Landroidx/compose/ui/e;Ljava/lang/Float;Ln1/m;II)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMASpannedTextComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MASpannedTextComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/common/text/MASpannedTextComposableKt\n+ 2 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,58:1\n1574#2:59\n1416#2,6:60\n1394#2,6:67\n1869#3:66\n1870#3:73\n*S KotlinDebug\n*F\n+ 1 MASpannedTextComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/common/text/MASpannedTextComposableKt\n*L\n29#1:59\n31#1:60,6\n38#1:67,6\n37#1:66\n37#1:73\n*E\n"})
public final class MASpannedTextComposableKt {
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:27:0x004a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:46:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x008b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:66:0x0162  */
    /* JADX WARN: Code duplicated, block: B:69:0x0169  */
    /* JADX WARN: Code duplicated, block: B:72:0x0176  */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    public static final void MASpannedTextComposable(@NotNull final MASpannedTextModel mASpannedTextModel, @Nullable e eVar, @Nullable Float f, @Nullable m mVar, final int i, final int i2) {
        e eVar2;
        int i3;
        Float f2;
        int i4;
        boolean z;
        m mVar2;
        final Float f3;
        final e eVar3;
        w3 w3VarC;
        Float f4;
        j3.e.b bVar;
        int iW;
        int iV;
        Intrinsics.checkNotNullParameter(mASpannedTextModel, "input");
        m mVarA = mVar.A(-1226020890);
        int i5 = (i & 6) == 0 ? (mVarA.P(mASpannedTextModel) ? 4 : 2) | i : i;
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                eVar2 = eVar;
                i5 |= mVarA.changed(eVar2) ? 32 : 16;
            }
            i3 = i2 & 4;
            if (i3 != 0) {
                if ((i & 384) == 0) {
                    f2 = f;
                    if (mVarA.changed(f2)) {
                        i4 = 256;
                    } else {
                        i4 = Gestures.TYPE_LONG_PRESS;
                    }
                    i5 |= i4;
                }
                if ((i5 & 147) != 146) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i5 & 1)) {
                    if (i6 != 0) {
                        eVar2 = e.a;
                    }
                    if (i3 != 0) {
                        f4 = null;
                    } else {
                        f4 = f2;
                    }
                    if (w.P()) {
                        w.Y(-1226020890, i5, -1, "com.disney.wdpro.ma.orion.compose.ui.common.text.MASpannedTextComposable (MASpannedTextComposable.kt:25)");
                    }
                    bVar = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
                    if (f4 != null) {
                        iV = bVar.v(new h0(0, 0, x3.w.a(f4.floatValue(), x.b.b()), (s) null, (l0) null, (h) null, 0, 0, (u) null, 507, (DefaultConstructorMarker) null));
                        try {
                            Unit unit = Unit.INSTANCE;
                            bVar.s(iV);
                        } catch (Throwable th) {
                            bVar.s(iV);
                            throw th;
                        }
                    }
                    for (MATextStyleConfig mATextStyleConfig : mASpannedTextModel.getTextConfigs()) {
                        iW = bVar.w(new p2(mATextStyleConfig.getFontStyle().h(), mATextStyleConfig.getFontStyle().l(), mATextStyleConfig.getFontStyle().o(), (z) null, (a0) null, mATextStyleConfig.getFontStyle().j(), (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (m0) null, (g) null, 65496, (DefaultConstructorMarker) null));
                        try {
                            bVar.n(mATextStyleConfig.getTextWithAccessibility().getText());
                            Unit unit2 = Unit.INSTANCE;
                            bVar.s(iW);
                        } catch (Throwable th2) {
                            bVar.s(iW);
                            throw th2;
                        }
                    }
                    mVar2 = mVarA;
                    oa.m(bVar.x(), eVar2, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, (g3) null, mVar2, i5 & 112, 0, 262140);
                    if (w.P()) {
                        w.X();
                    }
                    f3 = f4;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    f3 = f2;
                }
                eVar3 = eVar2;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: pz.a
                        public final Object invoke(Object obj, Object obj2) {
                            return MASpannedTextComposableKt.MASpannedTextComposable$lambda$1(mASpannedTextModel, eVar3, f3, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 384;
            f2 = f;
            if ((i5 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i5 & 1)) {
                if (i6 != 0) {
                    eVar2 = e.a;
                }
                if (i3 != 0) {
                    f4 = null;
                } else {
                    f4 = f2;
                }
                if (w.P()) {
                    w.Y(-1226020890, i5, -1, "com.disney.wdpro.ma.orion.compose.ui.common.text.MASpannedTextComposable (MASpannedTextComposable.kt:25)");
                }
                bVar = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
                if (f4 != null) {
                    iV = bVar.v(new h0(0, 0, x3.w.a(f4.floatValue(), x.b.b()), (s) null, (l0) null, (h) null, 0, 0, (u) null, 507, (DefaultConstructorMarker) null));
                    Unit unit3 = Unit.INSTANCE;
                    bVar.s(iV);
                }
                while (r0.hasNext()) {
                    iW = bVar.w(new p2(mATextStyleConfig.getFontStyle().h(), mATextStyleConfig.getFontStyle().l(), mATextStyleConfig.getFontStyle().o(), (z) null, (a0) null, mATextStyleConfig.getFontStyle().j(), (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (m0) null, (g) null, 65496, (DefaultConstructorMarker) null));
                    bVar.n(mATextStyleConfig.getTextWithAccessibility().getText());
                    Unit unit4 = Unit.INSTANCE;
                    bVar.s(iW);
                }
                mVar2 = mVarA;
                oa.m(bVar.x(), eVar2, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, (g3) null, mVar2, i5 & 112, 0, 262140);
                if (w.P()) {
                    w.X();
                }
                f3 = f4;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                f3 = f2;
            }
            eVar3 = eVar2;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: pz.a
                    public final Object invoke(Object obj, Object obj2) {
                        return MASpannedTextComposableKt.MASpannedTextComposable$lambda$1(mASpannedTextModel, eVar3, f3, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 48;
        eVar2 = eVar;
        i3 = i2 & 4;
        if (i3 != 0) {
            if ((i & 384) == 0) {
                f2 = f;
                if (mVarA.changed(f2)) {
                    i4 = 256;
                } else {
                    i4 = Gestures.TYPE_LONG_PRESS;
                }
                i5 |= i4;
            }
            if ((i5 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i5 & 1)) {
                if (i6 != 0) {
                    eVar2 = e.a;
                }
                if (i3 != 0) {
                    f4 = null;
                } else {
                    f4 = f2;
                }
                if (w.P()) {
                    w.Y(-1226020890, i5, -1, "com.disney.wdpro.ma.orion.compose.ui.common.text.MASpannedTextComposable (MASpannedTextComposable.kt:25)");
                }
                bVar = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
                if (f4 != null) {
                    iV = bVar.v(new h0(0, 0, x3.w.a(f4.floatValue(), x.b.b()), (s) null, (l0) null, (h) null, 0, 0, (u) null, 507, (DefaultConstructorMarker) null));
                    Unit unit5 = Unit.INSTANCE;
                    bVar.s(iV);
                }
                while (r0.hasNext()) {
                    iW = bVar.w(new p2(mATextStyleConfig.getFontStyle().h(), mATextStyleConfig.getFontStyle().l(), mATextStyleConfig.getFontStyle().o(), (z) null, (a0) null, mATextStyleConfig.getFontStyle().j(), (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (m0) null, (g) null, 65496, (DefaultConstructorMarker) null));
                    bVar.n(mATextStyleConfig.getTextWithAccessibility().getText());
                    Unit unit6 = Unit.INSTANCE;
                    bVar.s(iW);
                }
                mVar2 = mVarA;
                oa.m(bVar.x(), eVar2, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, (g3) null, mVar2, i5 & 112, 0, 262140);
                if (w.P()) {
                    w.X();
                }
                f3 = f4;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                f3 = f2;
            }
            eVar3 = eVar2;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: pz.a
                    public final Object invoke(Object obj, Object obj2) {
                        return MASpannedTextComposableKt.MASpannedTextComposable$lambda$1(mASpannedTextModel, eVar3, f3, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 384;
        f2 = f;
        if ((i5 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i5 & 1)) {
            if (i6 != 0) {
                eVar2 = e.a;
            }
            if (i3 != 0) {
                f4 = null;
            } else {
                f4 = f2;
            }
            if (w.P()) {
                w.Y(-1226020890, i5, -1, "com.disney.wdpro.ma.orion.compose.ui.common.text.MASpannedTextComposable (MASpannedTextComposable.kt:25)");
            }
            bVar = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
            if (f4 != null) {
                iV = bVar.v(new h0(0, 0, x3.w.a(f4.floatValue(), x.b.b()), (s) null, (l0) null, (h) null, 0, 0, (u) null, 507, (DefaultConstructorMarker) null));
                Unit unit7 = Unit.INSTANCE;
                bVar.s(iV);
            }
            while (r0.hasNext()) {
                iW = bVar.w(new p2(mATextStyleConfig.getFontStyle().h(), mATextStyleConfig.getFontStyle().l(), mATextStyleConfig.getFontStyle().o(), (z) null, (a0) null, mATextStyleConfig.getFontStyle().j(), (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (m0) null, (g) null, 65496, (DefaultConstructorMarker) null));
                bVar.n(mATextStyleConfig.getTextWithAccessibility().getText());
                Unit unit8 = Unit.INSTANCE;
                bVar.s(iW);
            }
            mVar2 = mVarA;
            oa.m(bVar.x(), eVar2, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, (g3) null, mVar2, i5 & 112, 0, 262140);
            if (w.P()) {
                w.X();
            }
            f3 = f4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            f3 = f2;
        }
        eVar3 = eVar2;
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: pz.a
                public final Object invoke(Object obj, Object obj2) {
                    return MASpannedTextComposableKt.MASpannedTextComposable$lambda$1(mASpannedTextModel, eVar3, f3, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MASpannedTextComposable$lambda$1(MASpannedTextModel mASpannedTextModel, e eVar, Float f, int i, int i2, m mVar, int i3) {
        MASpannedTextComposable(mASpannedTextModel, eVar, f, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
