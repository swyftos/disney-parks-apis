package com.disney.wdpro.ma.jetpack.compose.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.google.ar.core.ImageMetadata;
import java.util.Map;
import k1.d3;
import k1.k2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ud.m0;
import yd.i;
import yd.j;
import yd.k;
import yd.m;
import yd.n;
import yd.q;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a\u008b\u0001\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062H\b\u0002\u0010\u0011\u001aB\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0017\u001a\u00020\t*\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0013\u0010\u0017\u001a\u00020\t*\u00020\u0019H\u0002¢\u0006\u0004\b\u0017\u0010\u001a¨\u0006\u001f²\u0006\u000e\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\nX\u008a\u0084\u0002²\u0006\f\u0010\u001e\u001a\u00020\u001d8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "lottieAssetType", "", "isPlaying", "Lu2/h;", "contentScale", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "failCount", "", "previousException", "Lkotlin/coroutines/Continuation;", "", "onRetry", "", "cacheKey", "", "MALottieComposable", "(Landroidx/compose/ui/Modifier;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;ZLu2/h;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "shouldLoop", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;)I", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;)I", "Lud/j;", "composition", "", "animationProgress", "ma-jetpack-compose_release"}, k = ImageMetadata.COLOR_CORRECTION_GAINS, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMALottieComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MALottieComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/MALottieComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,65:1\n1282#2,6:66\n1282#2,6:72\n85#3:78\n85#3:79\n*S KotlinDebug\n*F\n+ 1 MALottieComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/MALottieComposableKt\n*L\n35#1:66,6\n53#1:72,6\n43#1:78\n44#1:79\n*E\n"})
public final class MALottieComposableKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:101:0x012b  */
    /* JADX WARN: Code duplicated, block: B:103:0x013c  */
    /* JADX WARN: Code duplicated, block: B:105:0x0140  */
    /* JADX WARN: Code duplicated, block: B:108:0x0198  */
    /* JADX WARN: Code duplicated, block: B:110:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:113:0x01da  */
    /* JADX WARN: Code duplicated, block: B:115:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:117:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:120:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:46:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:49:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:57:0x009b  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:91:0x0105  */
    /* JADX WARN: Code duplicated, block: B:94:0x0113  */
    /* JADX WARN: Code duplicated, block: B:98:0x0121  */
    public static final void MALottieComposable(Modifier modifier, final MAAssetType.MALottieAsset mALottieAsset, boolean z, u2.h hVar, Function3<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function3, String str, Composer composer, final int i, final int i2) throws NoWhenBranchMatchedException {
        Modifier modifier2;
        int i3;
        boolean z2;
        int i4;
        u2.h hVarE;
        int i5;
        Function3<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function4;
        int i6;
        String str2;
        int i7;
        boolean z3;
        Composer composer2;
        final Modifier modifier3;
        final boolean z4;
        final u2.h hVar2;
        final Function3<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function5;
        final String str3;
        d3 d3VarF;
        Modifier modifier4;
        u2.h hVar3;
        Function3<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function6;
        Object objO;
        m.f fVarA;
        final yd.h hVarC;
        boolean zChanged;
        Object objO2;
        Intrinsics.checkNotNullParameter(mALottieAsset, "lottieAssetType");
        Composer composerD = composer.D(-1336151780);
        int i8 = i2 & 1;
        if (i8 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.R(mALottieAsset) ? 32 : 16;
        }
        int i9 = i2 & 4;
        if (i9 == 0) {
            if ((i & 384) == 0) {
                z2 = z;
                i3 |= composerD.w(z2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    hVarE = hVar;
                    if (composerD.changed(hVarE)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        function4 = function3;
                        int i10 = composerD.R(function4) ? 16384 : 8192;
                        i3 |= i10;
                    } else {
                        function4 = function3;
                    }
                    i3 |= i10;
                } else {
                    function4 = function3;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((196608 & i) == 0) {
                        str2 = str;
                        if (composerD.changed(str2)) {
                            i7 = 131072;
                        } else {
                            i7 = ImageMetadata.CONTROL_AE_ANTIBANDING_MODE;
                        }
                        i3 |= i7;
                    }
                    if ((74899 & i3) != 74898) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (composerD.g(z3, i3 & 1)) {
                        composerD.S();
                        if ((i & 1) != 0 || composerD.s()) {
                            if (i8 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            boolean z5 = i9 == 0 ? z2 : true;
                            if (i4 != 0) {
                                hVarE = u2.h.a.e();
                            }
                            if ((i2 & 16) != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new MALottieComposableKt$MALottieComposable$1$1(null);
                                    composerD.I(objO);
                                }
                                i3 &= -57345;
                                function4 = (Function3) objO;
                            }
                            if (i6 != 0) {
                                str2 = null;
                            }
                            hVar3 = hVarE;
                            function6 = function4;
                            z2 = z5;
                        } else {
                            composerD.r();
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                            }
                            modifier4 = modifier2;
                            hVar3 = hVarE;
                            function6 = function4;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1336151780, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.MALottieComposable (MALottieComposable.kt:36)");
                        }
                        if (mALottieAsset instanceof MAAssetType.MALottieAsset.MANetworkLottieAsset) {
                            fVarA = m.f.a(m.f.b(((MAAssetType.MALottieAsset.MANetworkLottieAsset) mALottieAsset).getUrl()));
                        } else {
                            if (mALottieAsset instanceof MAAssetType.MALottieAsset.MALocalLottieAsset) {
                                throw new NoWhenBranchMatchedException();
                            }
                            fVarA = m.e.a(m.e.b(((MAAssetType.MALottieAsset.MALocalLottieAsset) mALottieAsset).getResourceId()));
                        }
                        m.f fVar = fVarA;
                        int i11 = i3 >> 3;
                        k kVarR = q.r(fVar, (String) null, (String) null, (String) null, str2, function6, composerD, (57344 & i11) | (458752 & (i3 << 3)), 14);
                        String str4 = str2;
                        Function3<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function7 = function6;
                        hVarC = yd.a.c(MALottieComposable$lambda$1(kVarR), z2, false, false, (j) null, 0.0f, shouldLoop(mALottieAsset), (i) null, false, false, composerD, i11 & 112, 956);
                        ud.j jVarMALottieComposable$lambda$1 = MALottieComposable$lambda$1(kVarR);
                        zChanged = composerD.changed(hVarC);
                        objO2 = composerD.O();
                        if (zChanged || objO2 == Composer.a.a()) {
                            objO2 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.d
                                public final Object invoke() {
                                    return Float.valueOf(MALottieComposableKt.MALottieComposable$lambda$2(hVarC));
                                }
                            };
                            composerD.I(objO2);
                        }
                        composer2 = composerD;
                        Modifier modifier5 = modifier4;
                        u2.h hVar4 = hVar3;
                        yd.e.a(jVarMALottieComposable$lambda$1, (Function0) objO2, modifier5, false, false, false, false, (m0) null, false, (n) null, (y1.e) null, hVar4, false, false, (Map) null, (ud.a) null, false, composer2, (i3 << 6) & 896, (i3 >> 6) & 112, 129016);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        z4 = z2;
                        modifier3 = modifier5;
                        hVar2 = hVar4;
                        str3 = str4;
                        function5 = function7;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        modifier3 = modifier2;
                        z4 = z2;
                        hVar2 = hVarE;
                        function5 = function4;
                        str3 = str2;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.e
                            public final Object invoke(Object obj, Object obj2) {
                                return MALottieComposableKt.MALottieComposable$lambda$4(modifier3, mALottieAsset, z4, hVar2, function5, str3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= ImageMetadata.EDGE_MODE;
                str2 = str;
                if ((74899 & i3) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerD.g(z3, i3 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 == 0) {
                        }
                        if (i4 != 0) {
                            hVarE = u2.h.a.e();
                        }
                        if ((i2 & 16) != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new MALottieComposableKt$MALottieComposable$1$1(null);
                                composerD.I(objO);
                            }
                            i3 &= -57345;
                            function4 = (Function3) objO;
                        }
                        if (i6 != 0) {
                            str2 = null;
                        }
                        hVar3 = hVarE;
                        function6 = function4;
                        z2 = z5;
                    } else {
                        if (i8 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 == 0) {
                        }
                        if (i4 != 0) {
                            hVarE = u2.h.a.e();
                        }
                        if ((i2 & 16) != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new MALottieComposableKt$MALottieComposable$1$1(null);
                                composerD.I(objO);
                            }
                            i3 &= -57345;
                            function4 = (Function3) objO;
                        }
                        if (i6 != 0) {
                            str2 = null;
                        }
                        hVar3 = hVarE;
                        function6 = function4;
                        z2 = z5;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1336151780, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.MALottieComposable (MALottieComposable.kt:36)");
                    }
                    if (mALottieAsset instanceof MAAssetType.MALottieAsset.MANetworkLottieAsset) {
                        fVarA = m.f.a(m.f.b(((MAAssetType.MALottieAsset.MANetworkLottieAsset) mALottieAsset).getUrl()));
                    } else {
                        if (mALottieAsset instanceof MAAssetType.MALottieAsset.MALocalLottieAsset) {
                            throw new NoWhenBranchMatchedException();
                        }
                        fVarA = m.e.a(m.e.b(((MAAssetType.MALottieAsset.MALocalLottieAsset) mALottieAsset).getResourceId()));
                    }
                    m.f fVar2 = fVarA;
                    int i12 = i3 >> 3;
                    k kVarR2 = q.r(fVar2, (String) null, (String) null, (String) null, str2, function6, composerD, (57344 & i12) | (458752 & (i3 << 3)), 14);
                    String str5 = str2;
                    Function3<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function8 = function6;
                    hVarC = yd.a.c(MALottieComposable$lambda$1(kVarR2), z2, false, false, (j) null, 0.0f, shouldLoop(mALottieAsset), (i) null, false, false, composerD, i12 & 112, 956);
                    ud.j jVarMALottieComposable$lambda$2 = MALottieComposable$lambda$1(kVarR2);
                    zChanged = composerD.changed(hVarC);
                    objO2 = composerD.O();
                    if (zChanged) {
                        objO2 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.d
                            public final Object invoke() {
                                return Float.valueOf(MALottieComposableKt.MALottieComposable$lambda$2(hVarC));
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.d
                            public final Object invoke() {
                                return Float.valueOf(MALottieComposableKt.MALottieComposable$lambda$2(hVarC));
                            }
                        };
                        composerD.I(objO2);
                    }
                    composer2 = composerD;
                    Modifier modifier6 = modifier4;
                    u2.h hVar5 = hVar3;
                    yd.e.a(jVarMALottieComposable$lambda$2, (Function0) objO2, modifier6, false, false, false, false, (m0) null, false, (n) null, (y1.e) null, hVar5, false, false, (Map) null, (ud.a) null, false, composer2, (i3 << 6) & 896, (i3 >> 6) & 112, 129016);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z4 = z2;
                    modifier3 = modifier6;
                    hVar2 = hVar5;
                    str3 = str5;
                    function5 = function8;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier3 = modifier2;
                    z4 = z2;
                    hVar2 = hVarE;
                    function5 = function4;
                    str3 = str2;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.e
                        public final Object invoke(Object obj, Object obj2) {
                            return MALottieComposableKt.MALottieComposable$lambda$4(modifier3, mALottieAsset, z4, hVar2, function5, str3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            hVarE = hVar;
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    function4 = function3;
                    if (composerD.R(function4)) {
                    }
                    i3 |= i10;
                } else {
                    function4 = function3;
                }
                i3 |= i10;
            } else {
                function4 = function3;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    str2 = str;
                    if (composerD.changed(str2)) {
                        i7 = 131072;
                    } else {
                        i7 = ImageMetadata.CONTROL_AE_ANTIBANDING_MODE;
                    }
                    i3 |= i7;
                }
                if ((74899 & i3) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerD.g(z3, i3 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 == 0) {
                        }
                        if (i4 != 0) {
                            hVarE = u2.h.a.e();
                        }
                        if ((i2 & 16) != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new MALottieComposableKt$MALottieComposable$1$1(null);
                                composerD.I(objO);
                            }
                            i3 &= -57345;
                            function4 = (Function3) objO;
                        }
                        if (i6 != 0) {
                            str2 = null;
                        }
                        hVar3 = hVarE;
                        function6 = function4;
                        z2 = z5;
                    } else {
                        if (i8 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 == 0) {
                        }
                        if (i4 != 0) {
                            hVarE = u2.h.a.e();
                        }
                        if ((i2 & 16) != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new MALottieComposableKt$MALottieComposable$1$1(null);
                                composerD.I(objO);
                            }
                            i3 &= -57345;
                            function4 = (Function3) objO;
                        }
                        if (i6 != 0) {
                            str2 = null;
                        }
                        hVar3 = hVarE;
                        function6 = function4;
                        z2 = z5;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1336151780, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.MALottieComposable (MALottieComposable.kt:36)");
                    }
                    if (mALottieAsset instanceof MAAssetType.MALottieAsset.MANetworkLottieAsset) {
                        fVarA = m.f.a(m.f.b(((MAAssetType.MALottieAsset.MANetworkLottieAsset) mALottieAsset).getUrl()));
                    } else {
                        if (mALottieAsset instanceof MAAssetType.MALottieAsset.MALocalLottieAsset) {
                            throw new NoWhenBranchMatchedException();
                        }
                        fVarA = m.e.a(m.e.b(((MAAssetType.MALottieAsset.MALocalLottieAsset) mALottieAsset).getResourceId()));
                    }
                    m.f fVar3 = fVarA;
                    int i13 = i3 >> 3;
                    k kVarR3 = q.r(fVar3, (String) null, (String) null, (String) null, str2, function6, composerD, (57344 & i13) | (458752 & (i3 << 3)), 14);
                    String str6 = str2;
                    Function3<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function9 = function6;
                    hVarC = yd.a.c(MALottieComposable$lambda$1(kVarR3), z2, false, false, (j) null, 0.0f, shouldLoop(mALottieAsset), (i) null, false, false, composerD, i13 & 112, 956);
                    ud.j jVarMALottieComposable$lambda$3 = MALottieComposable$lambda$1(kVarR3);
                    zChanged = composerD.changed(hVarC);
                    objO2 = composerD.O();
                    if (zChanged) {
                        objO2 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.d
                            public final Object invoke() {
                                return Float.valueOf(MALottieComposableKt.MALottieComposable$lambda$2(hVarC));
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.d
                            public final Object invoke() {
                                return Float.valueOf(MALottieComposableKt.MALottieComposable$lambda$2(hVarC));
                            }
                        };
                        composerD.I(objO2);
                    }
                    composer2 = composerD;
                    Modifier modifier7 = modifier4;
                    u2.h hVar6 = hVar3;
                    yd.e.a(jVarMALottieComposable$lambda$3, (Function0) objO2, modifier7, false, false, false, false, (m0) null, false, (n) null, (y1.e) null, hVar6, false, false, (Map) null, (ud.a) null, false, composer2, (i3 << 6) & 896, (i3 >> 6) & 112, 129016);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z4 = z2;
                    modifier3 = modifier7;
                    hVar2 = hVar6;
                    str3 = str6;
                    function5 = function9;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier3 = modifier2;
                    z4 = z2;
                    hVar2 = hVarE;
                    function5 = function4;
                    str3 = str2;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.e
                        public final Object invoke(Object obj, Object obj2) {
                            return MALottieComposableKt.MALottieComposable$lambda$4(modifier3, mALottieAsset, z4, hVar2, function5, str3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ImageMetadata.EDGE_MODE;
            str2 = str;
            if ((74899 & i3) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerD.g(z3, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 == 0) {
                    }
                    if (i4 != 0) {
                        hVarE = u2.h.a.e();
                    }
                    if ((i2 & 16) != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new MALottieComposableKt$MALottieComposable$1$1(null);
                            composerD.I(objO);
                        }
                        i3 &= -57345;
                        function4 = (Function3) objO;
                    }
                    if (i6 != 0) {
                        str2 = null;
                    }
                    hVar3 = hVarE;
                    function6 = function4;
                    z2 = z5;
                } else {
                    if (i8 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 == 0) {
                    }
                    if (i4 != 0) {
                        hVarE = u2.h.a.e();
                    }
                    if ((i2 & 16) != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new MALottieComposableKt$MALottieComposable$1$1(null);
                            composerD.I(objO);
                        }
                        i3 &= -57345;
                        function4 = (Function3) objO;
                    }
                    if (i6 != 0) {
                        str2 = null;
                    }
                    hVar3 = hVarE;
                    function6 = function4;
                    z2 = z5;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1336151780, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.MALottieComposable (MALottieComposable.kt:36)");
                }
                if (mALottieAsset instanceof MAAssetType.MALottieAsset.MANetworkLottieAsset) {
                    fVarA = m.f.a(m.f.b(((MAAssetType.MALottieAsset.MANetworkLottieAsset) mALottieAsset).getUrl()));
                } else {
                    if (mALottieAsset instanceof MAAssetType.MALottieAsset.MALocalLottieAsset) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fVarA = m.e.a(m.e.b(((MAAssetType.MALottieAsset.MALocalLottieAsset) mALottieAsset).getResourceId()));
                }
                m.f fVar4 = fVarA;
                int i14 = i3 >> 3;
                k kVarR4 = q.r(fVar4, (String) null, (String) null, (String) null, str2, function6, composerD, (57344 & i14) | (458752 & (i3 << 3)), 14);
                String str7 = str2;
                Function3<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function10 = function6;
                hVarC = yd.a.c(MALottieComposable$lambda$1(kVarR4), z2, false, false, (j) null, 0.0f, shouldLoop(mALottieAsset), (i) null, false, false, composerD, i14 & 112, 956);
                ud.j jVarMALottieComposable$lambda$4 = MALottieComposable$lambda$1(kVarR4);
                zChanged = composerD.changed(hVarC);
                objO2 = composerD.O();
                if (zChanged) {
                    objO2 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.d
                        public final Object invoke() {
                            return Float.valueOf(MALottieComposableKt.MALottieComposable$lambda$2(hVarC));
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.d
                        public final Object invoke() {
                            return Float.valueOf(MALottieComposableKt.MALottieComposable$lambda$2(hVarC));
                        }
                    };
                    composerD.I(objO2);
                }
                composer2 = composerD;
                Modifier modifier8 = modifier4;
                u2.h hVar7 = hVar3;
                yd.e.a(jVarMALottieComposable$lambda$4, (Function0) objO2, modifier8, false, false, false, false, (m0) null, false, (n) null, (y1.e) null, hVar7, false, false, (Map) null, (ud.a) null, false, composer2, (i3 << 6) & 896, (i3 >> 6) & 112, 129016);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z4 = z2;
                modifier3 = modifier8;
                hVar2 = hVar7;
                str3 = str7;
                function5 = function10;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                z4 = z2;
                hVar2 = hVarE;
                function5 = function4;
                str3 = str2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.e
                    public final Object invoke(Object obj, Object obj2) {
                        return MALottieComposableKt.MALottieComposable$lambda$4(modifier3, mALottieAsset, z4, hVar2, function5, str3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        z2 = z;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                hVarE = hVar;
                if (composerD.changed(hVarE)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    function4 = function3;
                    if (composerD.R(function4)) {
                    }
                    i3 |= i10;
                } else {
                    function4 = function3;
                }
                i3 |= i10;
            } else {
                function4 = function3;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    str2 = str;
                    if (composerD.changed(str2)) {
                        i7 = 131072;
                    } else {
                        i7 = ImageMetadata.CONTROL_AE_ANTIBANDING_MODE;
                    }
                    i3 |= i7;
                }
                if ((74899 & i3) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerD.g(z3, i3 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 == 0) {
                        }
                        if (i4 != 0) {
                            hVarE = u2.h.a.e();
                        }
                        if ((i2 & 16) != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new MALottieComposableKt$MALottieComposable$1$1(null);
                                composerD.I(objO);
                            }
                            i3 &= -57345;
                            function4 = (Function3) objO;
                        }
                        if (i6 != 0) {
                            str2 = null;
                        }
                        hVar3 = hVarE;
                        function6 = function4;
                        z2 = z5;
                    } else {
                        if (i8 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i9 == 0) {
                        }
                        if (i4 != 0) {
                            hVarE = u2.h.a.e();
                        }
                        if ((i2 & 16) != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new MALottieComposableKt$MALottieComposable$1$1(null);
                                composerD.I(objO);
                            }
                            i3 &= -57345;
                            function4 = (Function3) objO;
                        }
                        if (i6 != 0) {
                            str2 = null;
                        }
                        hVar3 = hVarE;
                        function6 = function4;
                        z2 = z5;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1336151780, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.MALottieComposable (MALottieComposable.kt:36)");
                    }
                    if (mALottieAsset instanceof MAAssetType.MALottieAsset.MANetworkLottieAsset) {
                        fVarA = m.f.a(m.f.b(((MAAssetType.MALottieAsset.MANetworkLottieAsset) mALottieAsset).getUrl()));
                    } else {
                        if (mALottieAsset instanceof MAAssetType.MALottieAsset.MALocalLottieAsset) {
                            throw new NoWhenBranchMatchedException();
                        }
                        fVarA = m.e.a(m.e.b(((MAAssetType.MALottieAsset.MALocalLottieAsset) mALottieAsset).getResourceId()));
                    }
                    m.f fVar5 = fVarA;
                    int i15 = i3 >> 3;
                    k kVarR5 = q.r(fVar5, (String) null, (String) null, (String) null, str2, function6, composerD, (57344 & i15) | (458752 & (i3 << 3)), 14);
                    String str8 = str2;
                    Function3<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function11 = function6;
                    hVarC = yd.a.c(MALottieComposable$lambda$1(kVarR5), z2, false, false, (j) null, 0.0f, shouldLoop(mALottieAsset), (i) null, false, false, composerD, i15 & 112, 956);
                    ud.j jVarMALottieComposable$lambda$5 = MALottieComposable$lambda$1(kVarR5);
                    zChanged = composerD.changed(hVarC);
                    objO2 = composerD.O();
                    if (zChanged) {
                        objO2 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.d
                            public final Object invoke() {
                                return Float.valueOf(MALottieComposableKt.MALottieComposable$lambda$2(hVarC));
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.d
                            public final Object invoke() {
                                return Float.valueOf(MALottieComposableKt.MALottieComposable$lambda$2(hVarC));
                            }
                        };
                        composerD.I(objO2);
                    }
                    composer2 = composerD;
                    Modifier modifier9 = modifier4;
                    u2.h hVar8 = hVar3;
                    yd.e.a(jVarMALottieComposable$lambda$5, (Function0) objO2, modifier9, false, false, false, false, (m0) null, false, (n) null, (y1.e) null, hVar8, false, false, (Map) null, (ud.a) null, false, composer2, (i3 << 6) & 896, (i3 >> 6) & 112, 129016);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z4 = z2;
                    modifier3 = modifier9;
                    hVar2 = hVar8;
                    str3 = str8;
                    function5 = function11;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier3 = modifier2;
                    z4 = z2;
                    hVar2 = hVarE;
                    function5 = function4;
                    str3 = str2;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.e
                        public final Object invoke(Object obj, Object obj2) {
                            return MALottieComposableKt.MALottieComposable$lambda$4(modifier3, mALottieAsset, z4, hVar2, function5, str3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ImageMetadata.EDGE_MODE;
            str2 = str;
            if ((74899 & i3) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerD.g(z3, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 == 0) {
                    }
                    if (i4 != 0) {
                        hVarE = u2.h.a.e();
                    }
                    if ((i2 & 16) != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new MALottieComposableKt$MALottieComposable$1$1(null);
                            composerD.I(objO);
                        }
                        i3 &= -57345;
                        function4 = (Function3) objO;
                    }
                    if (i6 != 0) {
                        str2 = null;
                    }
                    hVar3 = hVarE;
                    function6 = function4;
                    z2 = z5;
                } else {
                    if (i8 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 == 0) {
                    }
                    if (i4 != 0) {
                        hVarE = u2.h.a.e();
                    }
                    if ((i2 & 16) != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new MALottieComposableKt$MALottieComposable$1$1(null);
                            composerD.I(objO);
                        }
                        i3 &= -57345;
                        function4 = (Function3) objO;
                    }
                    if (i6 != 0) {
                        str2 = null;
                    }
                    hVar3 = hVarE;
                    function6 = function4;
                    z2 = z5;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1336151780, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.MALottieComposable (MALottieComposable.kt:36)");
                }
                if (mALottieAsset instanceof MAAssetType.MALottieAsset.MANetworkLottieAsset) {
                    fVarA = m.f.a(m.f.b(((MAAssetType.MALottieAsset.MANetworkLottieAsset) mALottieAsset).getUrl()));
                } else {
                    if (mALottieAsset instanceof MAAssetType.MALottieAsset.MALocalLottieAsset) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fVarA = m.e.a(m.e.b(((MAAssetType.MALottieAsset.MALocalLottieAsset) mALottieAsset).getResourceId()));
                }
                m.f fVar6 = fVarA;
                int i16 = i3 >> 3;
                k kVarR6 = q.r(fVar6, (String) null, (String) null, (String) null, str2, function6, composerD, (57344 & i16) | (458752 & (i3 << 3)), 14);
                String str9 = str2;
                Function3<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function12 = function6;
                hVarC = yd.a.c(MALottieComposable$lambda$1(kVarR6), z2, false, false, (j) null, 0.0f, shouldLoop(mALottieAsset), (i) null, false, false, composerD, i16 & 112, 956);
                ud.j jVarMALottieComposable$lambda$6 = MALottieComposable$lambda$1(kVarR6);
                zChanged = composerD.changed(hVarC);
                objO2 = composerD.O();
                if (zChanged) {
                    objO2 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.d
                        public final Object invoke() {
                            return Float.valueOf(MALottieComposableKt.MALottieComposable$lambda$2(hVarC));
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.d
                        public final Object invoke() {
                            return Float.valueOf(MALottieComposableKt.MALottieComposable$lambda$2(hVarC));
                        }
                    };
                    composerD.I(objO2);
                }
                composer2 = composerD;
                Modifier modifier10 = modifier4;
                u2.h hVar9 = hVar3;
                yd.e.a(jVarMALottieComposable$lambda$6, (Function0) objO2, modifier10, false, false, false, false, (m0) null, false, (n) null, (y1.e) null, hVar9, false, false, (Map) null, (ud.a) null, false, composer2, (i3 << 6) & 896, (i3 >> 6) & 112, 129016);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z4 = z2;
                modifier3 = modifier10;
                hVar2 = hVar9;
                str3 = str9;
                function5 = function12;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                z4 = z2;
                hVar2 = hVarE;
                function5 = function4;
                str3 = str2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.e
                    public final Object invoke(Object obj, Object obj2) {
                        return MALottieComposableKt.MALottieComposable$lambda$4(modifier3, mALottieAsset, z4, hVar2, function5, str3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        hVarE = hVar;
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                function4 = function3;
                if (composerD.R(function4)) {
                }
                i3 |= i10;
            } else {
                function4 = function3;
            }
            i3 |= i10;
        } else {
            function4 = function3;
        }
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                str2 = str;
                if (composerD.changed(str2)) {
                    i7 = 131072;
                } else {
                    i7 = ImageMetadata.CONTROL_AE_ANTIBANDING_MODE;
                }
                i3 |= i7;
            }
            if ((74899 & i3) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerD.g(z3, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 == 0) {
                    }
                    if (i4 != 0) {
                        hVarE = u2.h.a.e();
                    }
                    if ((i2 & 16) != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new MALottieComposableKt$MALottieComposable$1$1(null);
                            composerD.I(objO);
                        }
                        i3 &= -57345;
                        function4 = (Function3) objO;
                    }
                    if (i6 != 0) {
                        str2 = null;
                    }
                    hVar3 = hVarE;
                    function6 = function4;
                    z2 = z5;
                } else {
                    if (i8 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 == 0) {
                    }
                    if (i4 != 0) {
                        hVarE = u2.h.a.e();
                    }
                    if ((i2 & 16) != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new MALottieComposableKt$MALottieComposable$1$1(null);
                            composerD.I(objO);
                        }
                        i3 &= -57345;
                        function4 = (Function3) objO;
                    }
                    if (i6 != 0) {
                        str2 = null;
                    }
                    hVar3 = hVarE;
                    function6 = function4;
                    z2 = z5;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1336151780, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.MALottieComposable (MALottieComposable.kt:36)");
                }
                if (mALottieAsset instanceof MAAssetType.MALottieAsset.MANetworkLottieAsset) {
                    fVarA = m.f.a(m.f.b(((MAAssetType.MALottieAsset.MANetworkLottieAsset) mALottieAsset).getUrl()));
                } else {
                    if (mALottieAsset instanceof MAAssetType.MALottieAsset.MALocalLottieAsset) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fVarA = m.e.a(m.e.b(((MAAssetType.MALottieAsset.MALocalLottieAsset) mALottieAsset).getResourceId()));
                }
                m.f fVar7 = fVarA;
                int i17 = i3 >> 3;
                k kVarR7 = q.r(fVar7, (String) null, (String) null, (String) null, str2, function6, composerD, (57344 & i17) | (458752 & (i3 << 3)), 14);
                String str10 = str2;
                Function3<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function13 = function6;
                hVarC = yd.a.c(MALottieComposable$lambda$1(kVarR7), z2, false, false, (j) null, 0.0f, shouldLoop(mALottieAsset), (i) null, false, false, composerD, i17 & 112, 956);
                ud.j jVarMALottieComposable$lambda$7 = MALottieComposable$lambda$1(kVarR7);
                zChanged = composerD.changed(hVarC);
                objO2 = composerD.O();
                if (zChanged) {
                    objO2 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.d
                        public final Object invoke() {
                            return Float.valueOf(MALottieComposableKt.MALottieComposable$lambda$2(hVarC));
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.d
                        public final Object invoke() {
                            return Float.valueOf(MALottieComposableKt.MALottieComposable$lambda$2(hVarC));
                        }
                    };
                    composerD.I(objO2);
                }
                composer2 = composerD;
                Modifier modifier11 = modifier4;
                u2.h hVar10 = hVar3;
                yd.e.a(jVarMALottieComposable$lambda$7, (Function0) objO2, modifier11, false, false, false, false, (m0) null, false, (n) null, (y1.e) null, hVar10, false, false, (Map) null, (ud.a) null, false, composer2, (i3 << 6) & 896, (i3 >> 6) & 112, 129016);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z4 = z2;
                modifier3 = modifier11;
                hVar2 = hVar10;
                str3 = str10;
                function5 = function13;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                z4 = z2;
                hVar2 = hVarE;
                function5 = function4;
                str3 = str2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.e
                    public final Object invoke(Object obj, Object obj2) {
                        return MALottieComposableKt.MALottieComposable$lambda$4(modifier3, mALottieAsset, z4, hVar2, function5, str3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= ImageMetadata.EDGE_MODE;
        str2 = str;
        if ((74899 & i3) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerD.g(z3, i3 & 1)) {
            composerD.S();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i9 == 0) {
                }
                if (i4 != 0) {
                    hVarE = u2.h.a.e();
                }
                if ((i2 & 16) != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new MALottieComposableKt$MALottieComposable$1$1(null);
                        composerD.I(objO);
                    }
                    i3 &= -57345;
                    function4 = (Function3) objO;
                }
                if (i6 != 0) {
                    str2 = null;
                }
                hVar3 = hVarE;
                function6 = function4;
                z2 = z5;
            } else {
                if (i8 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i9 == 0) {
                }
                if (i4 != 0) {
                    hVarE = u2.h.a.e();
                }
                if ((i2 & 16) != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new MALottieComposableKt$MALottieComposable$1$1(null);
                        composerD.I(objO);
                    }
                    i3 &= -57345;
                    function4 = (Function3) objO;
                }
                if (i6 != 0) {
                    str2 = null;
                }
                hVar3 = hVarE;
                function6 = function4;
                z2 = z5;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1336151780, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.MALottieComposable (MALottieComposable.kt:36)");
            }
            if (mALottieAsset instanceof MAAssetType.MALottieAsset.MANetworkLottieAsset) {
                fVarA = m.f.a(m.f.b(((MAAssetType.MALottieAsset.MANetworkLottieAsset) mALottieAsset).getUrl()));
            } else {
                if (mALottieAsset instanceof MAAssetType.MALottieAsset.MALocalLottieAsset) {
                    throw new NoWhenBranchMatchedException();
                }
                fVarA = m.e.a(m.e.b(((MAAssetType.MALottieAsset.MALocalLottieAsset) mALottieAsset).getResourceId()));
            }
            m.f fVar8 = fVarA;
            int i18 = i3 >> 3;
            k kVarR8 = q.r(fVar8, (String) null, (String) null, (String) null, str2, function6, composerD, (57344 & i18) | (458752 & (i3 << 3)), 14);
            String str11 = str2;
            Function3<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function14 = function6;
            hVarC = yd.a.c(MALottieComposable$lambda$1(kVarR8), z2, false, false, (j) null, 0.0f, shouldLoop(mALottieAsset), (i) null, false, false, composerD, i18 & 112, 956);
            ud.j jVarMALottieComposable$lambda$8 = MALottieComposable$lambda$1(kVarR8);
            zChanged = composerD.changed(hVarC);
            objO2 = composerD.O();
            if (zChanged) {
                objO2 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.d
                    public final Object invoke() {
                        return Float.valueOf(MALottieComposableKt.MALottieComposable$lambda$2(hVarC));
                    }
                };
                composerD.I(objO2);
            } else {
                objO2 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.d
                    public final Object invoke() {
                        return Float.valueOf(MALottieComposableKt.MALottieComposable$lambda$2(hVarC));
                    }
                };
                composerD.I(objO2);
            }
            composer2 = composerD;
            Modifier modifier12 = modifier4;
            u2.h hVar11 = hVar3;
            yd.e.a(jVarMALottieComposable$lambda$8, (Function0) objO2, modifier12, false, false, false, false, (m0) null, false, (n) null, (y1.e) null, hVar11, false, false, (Map) null, (ud.a) null, false, composer2, (i3 << 6) & 896, (i3 >> 6) & 112, 129016);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            z4 = z2;
            modifier3 = modifier12;
            hVar2 = hVar11;
            str3 = str11;
            function5 = function14;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
            z4 = z2;
            hVar2 = hVarE;
            function5 = function4;
            str3 = str2;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.e
                public final Object invoke(Object obj, Object obj2) {
                    return MALottieComposableKt.MALottieComposable$lambda$4(modifier3, mALottieAsset, z4, hVar2, function5, str3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final ud.j MALottieComposable$lambda$1(k kVar) {
        return (ud.j) kVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float MALottieComposable$lambda$2(yd.h hVar) {
        return ((Number) hVar.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MALottieComposable$lambda$4(Modifier modifier, MAAssetType.MALottieAsset mALottieAsset, boolean z, u2.h hVar, Function3 function3, String str, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        MALottieComposable(modifier, mALottieAsset, z, hVar, function3, str, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final int shouldLoop(MAAssetType.MALottieAsset mALottieAsset) throws NoWhenBranchMatchedException {
        if (mALottieAsset instanceof MAAssetType.MALottieAsset.MANetworkLottieAsset) {
            return shouldLoop(((MAAssetType.MALottieAsset.MANetworkLottieAsset) mALottieAsset).getLoopMode());
        }
        if (mALottieAsset instanceof MAAssetType.MALottieAsset.MALocalLottieAsset) {
            return shouldLoop(((MAAssetType.MALottieAsset.MALocalLottieAsset) mALottieAsset).getLoopMode());
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final int shouldLoop(MAAssetType.MAVideoLoopMode mAVideoLoopMode) {
        return mAVideoLoopMode == MAAssetType.MAVideoLoopMode.LOOP ? Integer.MAX_VALUE : 1;
    }
}
