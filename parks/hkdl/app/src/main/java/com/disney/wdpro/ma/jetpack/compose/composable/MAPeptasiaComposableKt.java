package com.disney.wdpro.ma.jetpack.compose.composable;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.TypedValue;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.w;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.google.ar.core.ImageMetadata;
import d3.f0;
import d3.j;
import d3.u;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import u2.d0;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aG\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010\u000f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"DEFAULT_PEPTASIA_COLOR", "", "MAPeptasiaComposable", "", "modifier", "Landroidx/compose/ui/Modifier;", "peptasiaText", "", "colorType", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "textSizeInDps", "", "cropStrategy", "Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "contentDescription", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;FLcom/disney/wdpro/ma/support/images/MAImageCropStrategy;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "ma-jetpack-compose_release"}, k = ImageMetadata.COLOR_CORRECTION_GAINS, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPeptasiaComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPeptasiaComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/MAPeptasiaComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 8 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 11 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 12 Offset.kt\nandroidx/compose/ui/geometry/Offset\n*L\n1#1,81:1\n1282#2,6:82\n1282#2,6:126\n70#3:88\n67#3,9:89\n77#3:135\n80#4,6:98\n87#4,3:113\n90#4,2:122\n94#4:134\n391#5,9:104\n400#5:124\n401#5,2:132\n4360#6,6:116\n75#7:125\n57#8:136\n60#9:137\n70#9:141\n60#9:144\n22#10:138\n22#10:142\n22#10:145\n233#11:139\n69#12:140\n65#12:143\n*S KotlinDebug\n*F\n+ 1 MAPeptasiaComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/MAPeptasiaComposableKt\n*L\n50#1:82,6\n59#1:126,6\n57#1:88\n57#1:89,9\n57#1:135\n57#1:98,6\n57#1:113,3\n57#1:122,2\n57#1:134\n57#1:104,9\n57#1:124\n57#1:132,2\n57#1:116,6\n58#1:125\n61#1:136\n61#1:137\n75#1:141\n76#1:144\n61#1:138\n75#1:142\n76#1:145\n74#1:139\n75#1:140\n76#1:143\n*E\n"})
public final class MAPeptasiaComposableKt {
    private static final int DEFAULT_PEPTASIA_COLOR = 539741;

    /* JADX WARN: Code duplicated, block: B:100:0x019e  */
    /* JADX WARN: Code duplicated, block: B:103:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:107:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x008b  */
    /* JADX WARN: Code duplicated, block: B:48:0x008d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0098  */
    /* JADX WARN: Code duplicated, block: B:53:0x009b  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:78:0x0115  */
    /* JADX WARN: Code duplicated, block: B:81:0x0121  */
    /* JADX WARN: Code duplicated, block: B:82:0x0125  */
    /* JADX WARN: Code duplicated, block: B:87:0x0152  */
    /* JADX WARN: Code duplicated, block: B:90:0x0179  */
    /* JADX WARN: Code duplicated, block: B:91:0x017b  */
    /* JADX WARN: Code duplicated, block: B:94:0x018c  */
    /* JADX WARN: Code duplicated, block: B:95:0x018e  */
    public static final void MAPeptasiaComposable(Modifier modifier, final String str, final MAColorType mAColorType, final float f, MAImageCropStrategy mAImageCropStrategy, String str2, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final String str3;
        boolean z;
        Modifier modifier3;
        MAImageCropStrategy mAImageCropStrategy2;
        d3 d3VarF;
        Modifier modifierF;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        final Context context;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objO;
        boolean z5;
        Object objO2;
        Intrinsics.checkNotNullParameter(str, "peptasiaText");
        Composer composerD = composer.D(-2106960312);
        int i4 = i2 & 1;
        if (i4 != 0) {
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
            i3 |= composerD.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(mAColorType) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.x(f) ? 2048 : 1024;
        }
        int i5 = i2 & 32;
        if (i5 == 0) {
            if ((196608 & i) == 0) {
                str3 = str2;
                i3 |= composerD.changed(str3) ? 131072 : ImageMetadata.CONTROL_AE_ANTIBANDING_MODE;
            }
            if ((66707 & i3) != 66706) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i4 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if ((i2 & 16) != 0) {
                    mAImageCropStrategy2 = MAImageCropStrategy.NONE;
                } else {
                    mAImageCropStrategy2 = mAImageCropStrategy;
                }
                if (i5 != 0) {
                    str3 = null;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-2106960312, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.MAPeptasiaComposable (MAPeptasiaComposable.kt:47)");
                }
                if (str3 != null) {
                    composerD.v(-1802247504);
                    if ((458752 & i3) == 131072) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objO2 = composerD.O();
                    if (z5 || objO2 == Composer.a.a()) {
                        objO2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.f
                            public final Object invoke(Object obj) {
                                return MAPeptasiaComposableKt.MAPeptasiaComposable$lambda$0$0(str3, (f0) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    modifierF = u.f(modifier3, false, (Function1) objO2, 1, (Object) null);
                    composerD.t();
                } else {
                    composerD.v(-1802108190);
                    composerD.t();
                    modifierF = modifier3;
                }
                d0 d0VarI = p.i(y1.e.a.o(), false);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierF);
                w2.g.a aVar = w2.g.y0;
                function0A = aVar.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarI, aVar.e());
                q3.b(composerA, c0VarI, aVar.g());
                function2B = aVar.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar.f());
                v vVar = v.a;
                context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                if ((i3 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zR = z2 | composerD.R(context) | composerD.R(mAColorType);
                if ((i3 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zR | z3;
                objO = composerD.O();
                if (z4 || objO == Composer.a.a()) {
                    objO = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.g
                        public final Object invoke(Object obj) {
                            return MAPeptasiaComposableKt.MAPeptasiaComposable$lambda$1$0$0(f, context, mAColorType, str, (g2.f) obj);
                        }
                    };
                    composerD.I(objO);
                }
                w.b(modifier3, (Function1) objO, composerD, i3 & 14);
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
                modifier3 = modifier2;
                mAImageCropStrategy2 = mAImageCropStrategy;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier4 = modifier3;
                final MAImageCropStrategy mAImageCropStrategy3 = mAImageCropStrategy2;
                final String str4 = str3;
                d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.h
                    public final Object invoke(Object obj, Object obj2) {
                        return MAPeptasiaComposableKt.MAPeptasiaComposable$lambda$2(modifier4, str, mAColorType, f, mAImageCropStrategy3, str4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= ImageMetadata.EDGE_MODE;
        str3 = str2;
        if ((66707 & i3) != 66706) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i4 != 0) {
                modifier3 = Modifier.a;
            } else {
                modifier3 = modifier2;
            }
            if ((i2 & 16) != 0) {
                mAImageCropStrategy2 = MAImageCropStrategy.NONE;
            } else {
                mAImageCropStrategy2 = mAImageCropStrategy;
            }
            if (i5 != 0) {
                str3 = null;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-2106960312, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.MAPeptasiaComposable (MAPeptasiaComposable.kt:47)");
            }
            if (str3 != null) {
                composerD.v(-1802247504);
                if ((458752 & i3) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objO2 = composerD.O();
                if (z5) {
                    objO2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.f
                        public final Object invoke(Object obj) {
                            return MAPeptasiaComposableKt.MAPeptasiaComposable$lambda$0$0(str3, (f0) obj);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.f
                        public final Object invoke(Object obj) {
                            return MAPeptasiaComposableKt.MAPeptasiaComposable$lambda$0$0(str3, (f0) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                modifierF = u.f(modifier3, false, (Function1) objO2, 1, (Object) null);
                composerD.t();
            } else {
                composerD.v(-1802108190);
                composerD.t();
                modifierF = modifier3;
            }
            d0 d0VarI2 = p.i(y1.e.a.o(), false);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierF);
            w2.g.a aVar2 = w2.g.y0;
            function0A = aVar2.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarI2, aVar2.e());
            q3.b(composerA, c0VarI2, aVar2.g());
            function2B = aVar2.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE2, aVar2.f());
            v vVar2 = v.a;
            context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
            if ((i3 & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zR2 = z2 | composerD.R(context) | composerD.R(mAColorType);
            if ((i3 & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = zR2 | z3;
            objO = composerD.O();
            if (z4) {
                objO = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.g
                    public final Object invoke(Object obj) {
                        return MAPeptasiaComposableKt.MAPeptasiaComposable$lambda$1$0$0(f, context, mAColorType, str, (g2.f) obj);
                    }
                };
                composerD.I(objO);
            } else {
                objO = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.g
                    public final Object invoke(Object obj) {
                        return MAPeptasiaComposableKt.MAPeptasiaComposable$lambda$1$0$0(f, context, mAColorType, str, (g2.f) obj);
                    }
                };
                composerD.I(objO);
            }
            w.b(modifier3, (Function1) objO, composerD, i3 & 14);
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
            modifier3 = modifier2;
            mAImageCropStrategy2 = mAImageCropStrategy;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            final Modifier modifier5 = modifier3;
            final MAImageCropStrategy mAImageCropStrategy4 = mAImageCropStrategy2;
            final String str5 = str3;
            d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.h
                public final Object invoke(Object obj, Object obj2) {
                    return MAPeptasiaComposableKt.MAPeptasiaComposable$lambda$2(modifier5, str, mAColorType, f, mAImageCropStrategy4, str5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPeptasiaComposable$lambda$0$0(String str, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, str);
        d3.d0.m0(f0Var, j.b.e());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPeptasiaComposable$lambda$1$0$0(float f, Context context, MAColorType mAColorType, String str, g2.f fVar) {
        float fApplyDimension;
        Result colorInt;
        Integer num;
        Intrinsics.checkNotNullParameter(fVar, "$this$Canvas");
        if (f == 0.0f) {
            fApplyDimension = Float.intBitsToFloat((int) (fVar.b() >> 32));
        } else {
            if (f < 0.0f) {
                return Unit.INSTANCE;
            }
            fApplyDimension = TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
        }
        Paint paint = new Paint();
        paint.setTypeface(com.disney.wdpro.support.font.a.f(context, j70.f.peptasia));
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(false);
        paint.setColorFilter(new PorterDuffColorFilter((mAColorType == null || (colorInt = mAColorType.toColorInt(context)) == null || (num = (Integer) ResultKt.getData(colorInt)) == null) ? DEFAULT_PEPTASIA_COLOR : num.intValue(), PorterDuff.Mode.SRC_ATOP));
        paint.setTextSize(fApplyDimension);
        androidx.compose.ui.graphics.c.d(fVar.E0().e()).drawText(str, Float.intBitsToFloat((int) (fVar.H0() >> 32)), Float.intBitsToFloat((int) (fVar.H0() & 4294967295L)) + (fApplyDimension / 2), paint);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPeptasiaComposable$lambda$2(Modifier modifier, String str, MAColorType mAColorType, float f, MAImageCropStrategy mAImageCropStrategy, String str2, int i, int i2, Composer composer, int i3) {
        MAPeptasiaComposable(modifier, str, mAColorType, f, mAImageCropStrategy, str2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
