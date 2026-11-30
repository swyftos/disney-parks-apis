package com.disney.wdpro.hawkeye.ui.hub.magicbands.composable;

import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import c1.v7;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.i0;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$a$b;", "data", "Landroidx/compose/ui/e;", "modifier", "Landroidx/compose/ui/graphics/i0;", "color", "", "c", "(Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$a$b;Landroidx/compose/ui/e;JLn1/m;II)V", "hawkeye-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandsErrorComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandsErrorComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/magicbands/composable/HawkeyeMagicBandsErrorComposableKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,94:1\n87#2:95\n83#2,10:96\n94#2:142\n80#3,6:106\n87#3,3:121\n90#3,2:130\n94#3:141\n391#4,9:112\n400#4:132\n401#4,2:139\n4360#5,6:124\n113#6:133\n113#6:134\n113#6:135\n113#6:136\n113#6:137\n113#6:138\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandsErrorComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/magicbands/composable/HawkeyeMagicBandsErrorComposableKt\n*L\n52#1:95\n52#1:96,10\n52#1:142\n52#1:106,6\n52#1:121,3\n52#1:130,2\n52#1:141\n52#1:112,9\n52#1:132\n52#1:139,2\n52#1:124,6\n68#1:133\n69#1:134\n71#1:135\n86#1:136\n87#1:137\n88#1:138\n*E\n"})
public final class t {
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:27:0x004a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:43:0x0083  */
    /* JADX WARN: Code duplicated, block: B:46:0x008a  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    public static final void c(@NotNull final com.disney.wdpro.hawkeye.ui.hub.magicbands.k.a.MagicBandPlusListError magicBandPlusListError, @Nullable androidx.compose.ui.e eVar, long j, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        int i4;
        long j2;
        int i5;
        boolean z;
        final androidx.compose.ui.e eVar3;
        final long j3;
        w3 w3VarC;
        int i6;
        androidx.compose.ui.e eVar4;
        long jD;
        Intrinsics.checkNotNullParameter(magicBandPlusListError, "data");
        n1.m mVarA = mVar.A(1334416193);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(magicBandPlusListError) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 == 0) {
            if ((i & 48) == 0) {
                eVar2 = eVar;
                i3 |= mVarA.changed(eVar2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    j2 = j;
                    if (mVarA.x(j2)) {
                        i5 = 256;
                    } else {
                        i5 = Gestures.TYPE_LONG_PRESS;
                    }
                    i3 |= i5;
                }
                if ((i3 & 147) != 146) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i3 & 1)) {
                    if (i7 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                        i6 = i4;
                    } else {
                        i6 = i4;
                        eVar4 = eVar2;
                    }
                    if (i6 != 0) {
                        jD = k0.d(4294310908L);
                    } else {
                        jD = j2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(1334416193, i3, -1, "com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.HawkeyeMagicBandsError (HawkeyeMagicBandsErrorComposable.kt:46)");
                    }
                    v7.c(eVar4, (x1) null, jD, 0L, (androidx.compose.foundation.t) null, 0.0f, v1.v.e(-1128586363, true, new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.r
                        public final Object invoke(Object obj, Object obj2) {
                            return t.d(magicBandPlusListError, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i3 >> 3) & 14) | 1572864 | (i3 & 896), 58);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar3 = eVar4;
                    j3 = jD;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    j3 = j2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.s
                        public final Object invoke(Object obj, Object obj2) {
                            return t.e(magicBandPlusListError, eVar3, j3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            j2 = j;
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i7 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                    i6 = i4;
                } else {
                    i6 = i4;
                    eVar4 = eVar2;
                }
                if (i6 != 0) {
                    jD = k0.d(4294310908L);
                } else {
                    jD = j2;
                }
                if (n1.w.P()) {
                    n1.w.Y(1334416193, i3, -1, "com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.HawkeyeMagicBandsError (HawkeyeMagicBandsErrorComposable.kt:46)");
                }
                v7.c(eVar4, (x1) null, jD, 0L, (androidx.compose.foundation.t) null, 0.0f, v1.v.e(-1128586363, true, new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.r
                    public final Object invoke(Object obj, Object obj2) {
                        return t.d(magicBandPlusListError, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, ((i3 >> 3) & 14) | 1572864 | (i3 & 896), 58);
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar4;
                j3 = jD;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                j3 = j2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.s
                    public final Object invoke(Object obj, Object obj2) {
                        return t.e(magicBandPlusListError, eVar3, j3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        eVar2 = eVar;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                j2 = j;
                if (mVarA.x(j2)) {
                    i5 = 256;
                } else {
                    i5 = Gestures.TYPE_LONG_PRESS;
                }
                i3 |= i5;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i7 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                    i6 = i4;
                } else {
                    i6 = i4;
                    eVar4 = eVar2;
                }
                if (i6 != 0) {
                    jD = k0.d(4294310908L);
                } else {
                    jD = j2;
                }
                if (n1.w.P()) {
                    n1.w.Y(1334416193, i3, -1, "com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.HawkeyeMagicBandsError (HawkeyeMagicBandsErrorComposable.kt:46)");
                }
                v7.c(eVar4, (x1) null, jD, 0L, (androidx.compose.foundation.t) null, 0.0f, v1.v.e(-1128586363, true, new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.r
                    public final Object invoke(Object obj, Object obj2) {
                        return t.d(magicBandPlusListError, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, ((i3 >> 3) & 14) | 1572864 | (i3 & 896), 58);
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar4;
                j3 = jD;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                j3 = j2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.s
                    public final Object invoke(Object obj, Object obj2) {
                        return t.e(magicBandPlusListError, eVar3, j3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        j2 = j;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            if (i7 != 0) {
                eVar4 = androidx.compose.ui.e.a;
                i6 = i4;
            } else {
                i6 = i4;
                eVar4 = eVar2;
            }
            if (i6 != 0) {
                jD = k0.d(4294310908L);
            } else {
                jD = j2;
            }
            if (n1.w.P()) {
                n1.w.Y(1334416193, i3, -1, "com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.HawkeyeMagicBandsError (HawkeyeMagicBandsErrorComposable.kt:46)");
            }
            v7.c(eVar4, (x1) null, jD, 0L, (androidx.compose.foundation.t) null, 0.0f, v1.v.e(-1128586363, true, new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.r
                public final Object invoke(Object obj, Object obj2) {
                    return t.d(magicBandPlusListError, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, ((i3 >> 3) & 14) | 1572864 | (i3 & 896), 58);
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar4;
            j3 = jD;
        } else {
            mVarA.n();
            eVar3 = eVar2;
            j3 = j2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.s
                public final Object invoke(Object obj, Object obj2) {
                    return t.e(magicBandPlusListError, eVar3, j3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(com.disney.wdpro.hawkeye.ui.hub.magicbands.k.a.MagicBandPlusListError magicBandPlusListError, n1.m mVar, int i) {
        MAAssetType mAAssetTypeCopy$default;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1128586363, i, -1, "com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.HawkeyeMagicBandsError.<anonymous> (HawkeyeMagicBandsErrorComposable.kt:51)");
            }
            b2.e.a aVar = b2.e.a;
            b2.e.b bVarG = aVar.g();
            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), bVarG, mVar, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, aVar2);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarA, aVar3.e());
            z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar3.f());
            g0 g0Var = g0.a;
            MAAssetType icon = magicBandPlusListError.getIcon();
            if (icon instanceof MAAssetType.MAImageAsset) {
                icon = (MAAssetType.MAImageAsset) icon;
                MAImageAssetType.MAPeptasiaIcon imageType = icon.getImageType();
                MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon = imageType instanceof MAImageAssetType.MAPeptasiaIcon ? imageType : null;
                MAImageAssetType.MAPeptasiaIcon mAPeptasiaIconCopy$default = mAPeptasiaIcon != null ? MAImageAssetType.MAPeptasiaIcon.copy$default(mAPeptasiaIcon, (String) null, 0.0f, (MAColorType) null, 5, (Object) null) : null;
                if (mAPeptasiaIconCopy$default != null && (mAAssetTypeCopy$default = MAAssetType.MAImageAsset.copy$default(icon, mAPeptasiaIconCopy$default, (MAImageCropStrategy) null, 2, (Object) null)) != null) {
                    icon = mAAssetTypeCopy$default;
                }
            }
            MAAssetComposableKt.MAAssetComposable(i3.t(p2.r(aVar2, 0.0f, x3.h.h(63), 0.0f, x3.h.h(36), 5, (Object) null), x3.h.h(48), x3.h.h(38)), icon, (String) null, (x2.h) null, mVar, 6, 12);
            float f = 16;
            oa.l(magicBandPlusListError.getDescription().getText(), p2.r(g0Var.b(i3.h(aVar2, 0.0f, 1, (Object) null), aVar.g()), x3.h.h(f), x3.h.h(21), x3.h.h(f), 0.0f, 8, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 18, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null), mVar, 0, 0, 65020);
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(com.disney.wdpro.hawkeye.ui.hub.magicbands.k.a.MagicBandPlusListError magicBandPlusListError, androidx.compose.ui.e eVar, long j, int i, int i2, n1.m mVar, int i3) {
        c(magicBandPlusListError, eVar, j, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
