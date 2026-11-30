package xu;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.v1;
import c1.oa;
import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import g3.u;
import j3.g3;
import j3.o0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.h;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.a0;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import u3.q;
import u3.s;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a7\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "assetType", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "text", "Lxu/f;", "textStyleConfiguration", "", "d", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lxu/f;Ln1/m;II)V", "hawkeye-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeLoaderComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeLoaderComposable.kt\ncom/disney/wdpro/hawkeye/ui/common/compose/composables/HawkeyeLoaderComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n1282#2,6:92\n1282#2,6:139\n87#3:98\n84#3,9:99\n94#3:149\n80#4,6:108\n87#4,3:123\n90#4,2:132\n94#4:148\n391#5,9:114\n400#5:134\n401#5,2:146\n4360#6,6:126\n113#7:135\n113#7:136\n113#7:137\n113#7:145\n1#8:138\n*S KotlinDebug\n*F\n+ 1 HawkeyeLoaderComposable.kt\ncom/disney/wdpro/hawkeye/ui/common/compose/composables/HawkeyeLoaderComposableKt\n*L\n38#1:92,6\n50#1:139,6\n38#1:98\n38#1:99,9\n38#1:149\n38#1:108,6\n38#1:123,3\n38#1:132,2\n38#1:148\n38#1:114,9\n38#1:134\n38#1:146,2\n38#1:126,6\n41#1:135\n42#1:136\n43#1:137\n53#1:145\n*E\n"})
public final class d {
    /* JADX WARN: Code duplicated, block: B:103:0x0293  */
    /* JADX WARN: Code duplicated, block: B:105:0x029d  */
    /* JADX WARN: Code duplicated, block: B:108:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x007e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:72:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:75:0x0117  */
    /* JADX WARN: Code duplicated, block: B:78:0x0123  */
    /* JADX WARN: Code duplicated, block: B:79:0x0127  */
    /* JADX WARN: Code duplicated, block: B:84:0x0154  */
    /* JADX WARN: Code duplicated, block: B:92:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:95:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:99:0x01dd  */
    public static final void d(@Nullable androidx.compose.ui.e eVar, @NotNull final MAAssetType mAAssetType, @Nullable TextWithAccessibility textWithAccessibility, @Nullable MALoaderTextStyleConfiguration mALoaderTextStyleConfiguration, @Nullable m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        TextWithAccessibility textWithAccessibility2;
        MALoaderTextStyleConfiguration mALoaderTextStyleConfiguration2;
        boolean z;
        final androidx.compose.ui.e eVar3;
        final TextWithAccessibility textWithAccessibility3;
        final MALoaderTextStyleConfiguration mALoaderTextStyleConfiguration3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        MALoaderTextStyleConfiguration mALoaderTextStyleConfigurationA;
        final TextWithAccessibility textWithAccessibility4;
        androidx.compose.ui.e eVar5;
        Object objN;
        m.a aVar;
        b2.e.a aVar2;
        int iHashCode;
        Function0 function0A;
        m mVarA;
        Function2 function2B;
        g0 g0Var;
        androidx.compose.ui.e.a aVar3;
        String text;
        boolean zP;
        Object objN2;
        Intrinsics.checkNotNullParameter(mAAssetType, "assetType");
        m mVarA2 = mVar.A(1138008727);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA2.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA2.P(mAAssetType) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                textWithAccessibility2 = textWithAccessibility;
                i3 |= mVarA2.P(textWithAccessibility2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    mALoaderTextStyleConfiguration2 = mALoaderTextStyleConfiguration;
                    int i6 = mVarA2.changed(mALoaderTextStyleConfiguration2) ? 2048 : 1024;
                    i3 |= i6;
                } else {
                    mALoaderTextStyleConfiguration2 = mALoaderTextStyleConfiguration;
                }
                i3 |= i6;
            } else {
                mALoaderTextStyleConfiguration2 = mALoaderTextStyleConfiguration;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                mVarA2.Q();
                if ((i & 1) != 0 || mVarA2.p()) {
                    if (i4 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i5 != 0) {
                        textWithAccessibility2 = null;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        mALoaderTextStyleConfigurationA = e.INSTANCE.a();
                    } else {
                        mALoaderTextStyleConfigurationA = mALoaderTextStyleConfiguration2;
                    }
                    textWithAccessibility4 = textWithAccessibility2;
                    eVar5 = eVar4;
                } else {
                    mVarA2.n();
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                    mALoaderTextStyleConfigurationA = mALoaderTextStyleConfiguration2;
                    textWithAccessibility4 = textWithAccessibility2;
                    eVar5 = eVar2;
                }
                mVarA2.H();
                if (w.P()) {
                    w.Y(1138008727, i3, -1, "com.disney.wdpro.hawkeye.ui.common.compose.composables.HawkeyeLoaderComposable (HawkeyeLoaderComposable.kt:36)");
                }
                objN = mVarA2.N();
                aVar = m.a;
                if (objN == aVar.a()) {
                    objN = new Function1() { // from class: xu.a
                        public final Object invoke(Object obj) {
                            return d.e((g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                androidx.compose.ui.e eVarE = u.e(eVar5, true, (Function1) objN);
                j.m mVarK = j.a.k();
                aVar2 = b2.e.a;
                d0 d0VarA = c0.a(mVarK, aVar2.k(), mVarA2, 0);
                iHashCode = Long.hashCode(h.b(mVarA2, 0));
                i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarE);
                g.a aVar4 = g.k0;
                function0A = aVar4.a();
                if (mVarA2.B() == null) {
                    h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarA, aVar4.e());
                z4.b(mVarA, i0VarF, aVar4.g());
                function2B = aVar4.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE2, aVar4.f());
                g0Var = g0.a;
                aVar3 = androidx.compose.ui.e.a;
                float f = 56;
                MAAssetComposableKt.MAAssetComposable(g0Var.b(i3.i(i3.w(p2.r(aVar3, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(20), 7, (Object) null), x3.h.h(f)), x3.h.h(f)), aVar2.g()), mAAssetType, (String) null, (x2.h) null, mVarA2, i3 & 112, 12);
                if (textWithAccessibility4 != null || (text = textWithAccessibility4.getText()) == null || text.length() <= 0) {
                    text = null;
                }
                if (text == null) {
                    mVarA2.s(1058038839);
                    mVarA2.q();
                } else {
                    mVarA2.s(1058038840);
                    zP = mVarA2.P(textWithAccessibility4);
                    objN2 = mVarA2.N();
                    if (zP || objN2 == aVar.a()) {
                        objN2 = new Function1() { // from class: xu.b
                            public final Object invoke(Object obj) {
                                return d.f(textWithAccessibility4, (g3.g0) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    oa.l(text, g0Var.b(p2.r(u.f(aVar3, false, (Function1) objN2, 1, (Object) null), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(24), 7, (Object) null), aVar2.g()), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3.c(MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, mALoaderTextStyleConfigurationA.getFontWeight(), mALoaderTextStyleConfigurationA.getFontSize(), mALoaderTextStyleConfigurationA.getColor(), (n3.m) null, (Integer) null, 24, (Object) null), 0L, 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, u3.j.b.a(), 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16744447, (Object) null), mVarA2, 0, 0, 65532);
                    mVarA2.q();
                }
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                textWithAccessibility3 = textWithAccessibility4;
                eVar3 = eVar5;
                mALoaderTextStyleConfiguration3 = mALoaderTextStyleConfigurationA;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
                textWithAccessibility3 = textWithAccessibility2;
                mALoaderTextStyleConfiguration3 = mALoaderTextStyleConfiguration2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: xu.c
                    public final Object invoke(Object obj, Object obj2) {
                        return d.g(eVar3, mAAssetType, textWithAccessibility3, mALoaderTextStyleConfiguration3, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        textWithAccessibility2 = textWithAccessibility;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                mALoaderTextStyleConfiguration2 = mALoaderTextStyleConfiguration;
                if (mVarA2.changed(mALoaderTextStyleConfiguration2)) {
                }
                i3 |= i6;
            } else {
                mALoaderTextStyleConfiguration2 = mALoaderTextStyleConfiguration;
            }
            i3 |= i6;
        } else {
            mALoaderTextStyleConfiguration2 = mALoaderTextStyleConfiguration;
        }
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i3 & 1)) {
            mVarA2.Q();
            if ((i & 1) != 0) {
                if (i4 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i5 != 0) {
                    textWithAccessibility2 = null;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    mALoaderTextStyleConfigurationA = e.INSTANCE.a();
                } else {
                    mALoaderTextStyleConfigurationA = mALoaderTextStyleConfiguration2;
                }
                textWithAccessibility4 = textWithAccessibility2;
                eVar5 = eVar4;
            } else {
                if (i4 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i5 != 0) {
                    textWithAccessibility2 = null;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    mALoaderTextStyleConfigurationA = e.INSTANCE.a();
                } else {
                    mALoaderTextStyleConfigurationA = mALoaderTextStyleConfiguration2;
                }
                textWithAccessibility4 = textWithAccessibility2;
                eVar5 = eVar4;
            }
            mVarA2.H();
            if (w.P()) {
                w.Y(1138008727, i3, -1, "com.disney.wdpro.hawkeye.ui.common.compose.composables.HawkeyeLoaderComposable (HawkeyeLoaderComposable.kt:36)");
            }
            objN = mVarA2.N();
            aVar = m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: xu.a
                    public final Object invoke(Object obj) {
                        return d.e((g3.g0) obj);
                    }
                };
                mVarA2.G(objN);
            }
            androidx.compose.ui.e eVarE3 = u.e(eVar5, true, (Function1) objN);
            j.m mVarK2 = j.a.k();
            aVar2 = b2.e.a;
            d0 d0VarA2 = c0.a(mVarK2, aVar2.k(), mVarA2, 0);
            iHashCode = Long.hashCode(h.b(mVarA2, 0));
            i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVarE3);
            g.a aVar5 = g.k0;
            function0A = aVar5.a();
            if (mVarA2.B() == null) {
                h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarA2, aVar5.e());
            z4.b(mVarA, i0VarF2, aVar5.g());
            function2B = aVar5.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE4, aVar5.f());
            g0Var = g0.a;
            aVar3 = androidx.compose.ui.e.a;
            float f2 = 56;
            MAAssetComposableKt.MAAssetComposable(g0Var.b(i3.i(i3.w(p2.r(aVar3, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(20), 7, (Object) null), x3.h.h(f2)), x3.h.h(f2)), aVar2.g()), mAAssetType, (String) null, (x2.h) null, mVarA2, i3 & 112, 12);
            if (textWithAccessibility4 != null) {
                text = null;
            } else {
                text = null;
            }
            if (text == null) {
                mVarA2.s(1058038839);
                mVarA2.q();
            } else {
                mVarA2.s(1058038840);
                zP = mVarA2.P(textWithAccessibility4);
                objN2 = mVarA2.N();
                if (zP) {
                    objN2 = new Function1() { // from class: xu.b
                        public final Object invoke(Object obj) {
                            return d.f(textWithAccessibility4, (g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: xu.b
                        public final Object invoke(Object obj) {
                            return d.f(textWithAccessibility4, (g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                }
                oa.l(text, g0Var.b(p2.r(u.f(aVar3, false, (Function1) objN2, 1, (Object) null), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(24), 7, (Object) null), aVar2.g()), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3.c(MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, mALoaderTextStyleConfigurationA.getFontWeight(), mALoaderTextStyleConfigurationA.getFontSize(), mALoaderTextStyleConfigurationA.getColor(), (n3.m) null, (Integer) null, 24, (Object) null), 0L, 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, u3.j.b.a(), 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16744447, (Object) null), mVarA2, 0, 0, 65532);
                mVarA2.q();
            }
            mVarA2.i();
            if (w.P()) {
                w.X();
            }
            textWithAccessibility3 = textWithAccessibility4;
            eVar3 = eVar5;
            mALoaderTextStyleConfiguration3 = mALoaderTextStyleConfigurationA;
        } else {
            mVarA2.n();
            eVar3 = eVar2;
            textWithAccessibility3 = textWithAccessibility2;
            mALoaderTextStyleConfiguration3 = mALoaderTextStyleConfiguration2;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: xu.c
                public final Object invoke(Object obj, Object obj2) {
                    return d.g(eVar3, mAAssetType, textWithAccessibility3, mALoaderTextStyleConfiguration3, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(TextWithAccessibility textWithAccessibility, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, textWithAccessibility.getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(androidx.compose.ui.e eVar, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, MALoaderTextStyleConfiguration mALoaderTextStyleConfiguration, int i, int i2, m mVar, int i3) {
        d(eVar, mAAssetType, textWithAccessibility, mALoaderTextStyleConfiguration, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
