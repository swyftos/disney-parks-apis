package com.disney.wdpro.ma.jetpack.compose.composable;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.TypedValue;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import g3.g0;
import g3.j;
import g3.u;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001aI\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\f\u0010\r\"\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/e;", "modifier", _UrlKt.FRAGMENT_ENCODE_SET, "peptasiaText", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "colorType", _UrlKt.FRAGMENT_ENCODE_SET, "textSizeInDps", "Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "cropStrategy", "contentDescription", _UrlKt.FRAGMENT_ENCODE_SET, "MAPeptasiaComposable", "(Landroidx/compose/ui/e;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;FLcom/disney/wdpro/ma/support/images/MAImageCropStrategy;Ljava/lang/String;Ln1/m;II)V", _UrlKt.FRAGMENT_ENCODE_SET, "DEFAULT_PEPTASIA_COLOR", "I", "ma-jetpack-compose_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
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
    public static final void MAPeptasiaComposable(@Nullable androidx.compose.ui.e eVar, @NotNull final String str, @Nullable final MAColorType mAColorType, final float f, @Nullable MAImageCropStrategy mAImageCropStrategy, @Nullable String str2, @Nullable m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        final String str3;
        boolean z;
        androidx.compose.ui.e eVar3;
        MAImageCropStrategy mAImageCropStrategy2;
        w3 w3VarC;
        androidx.compose.ui.e eVarF;
        int iHashCode;
        Function0 function0A;
        m mVarA;
        Function2 function2B;
        final Context context;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objN;
        boolean z5;
        Object objN2;
        Intrinsics.checkNotNullParameter(str, "peptasiaText");
        m mVarA2 = mVar.A(-2106960312);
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
            i3 |= mVarA2.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA2.P(mAColorType) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA2.u(f) ? 2048 : 1024;
        }
        int i5 = i2 & 32;
        if (i5 == 0) {
            if ((196608 & i) == 0) {
                str3 = str2;
                i3 |= mVarA2.changed(str3) ? 131072 : 65536;
            }
            if ((66707 & i3) != 66706) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i4 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if ((i2 & 16) != 0) {
                    mAImageCropStrategy2 = MAImageCropStrategy.NONE;
                } else {
                    mAImageCropStrategy2 = mAImageCropStrategy;
                }
                if (i5 != 0) {
                    str3 = null;
                }
                if (w.P()) {
                    w.Y(-2106960312, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.MAPeptasiaComposable (MAPeptasiaComposable.kt:47)");
                }
                if (str3 != null) {
                    mVarA2.s(-1802247504);
                    if ((458752 & i3) == 131072) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objN2 = mVarA2.N();
                    if (z5 || objN2 == m.a.a()) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.f
                            public final Object invoke(Object obj) {
                                return MAPeptasiaComposableKt.MAPeptasiaComposable$lambda$0$0(str3, (g0) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    eVarF = u.f(eVar3, false, (Function1) objN2, 1, (Object) null);
                    mVarA2.q();
                } else {
                    mVarA2.s(-1802108190);
                    mVarA2.q();
                    eVarF = eVar3;
                }
                d0 d0VarI = q.i(b2.e.a.o(), false);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarF);
                z2.g.a aVar = z2.g.k0;
                function0A = aVar.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarI, aVar.e());
                z4.b(mVarA, i0VarF, aVar.g());
                function2B = aVar.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                context = (Context) mVarA2.l(AndroidCompositionLocals_androidKt.g());
                if ((i3 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zP = z2 | mVarA2.P(context) | mVarA2.P(mAColorType);
                if ((i3 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zP | z3;
                objN = mVarA2.N();
                if (z4 || objN == m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.g
                        public final Object invoke(Object obj) {
                            return MAPeptasiaComposableKt.MAPeptasiaComposable$lambda$1$0$0(f, context, mAColorType, str, (j2.f) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                androidx.compose.foundation.w.b(eVar3, (Function1) objN, mVarA2, i3 & 14);
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA2.n();
                eVar3 = eVar2;
                mAImageCropStrategy2 = mAImageCropStrategy;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar4 = eVar3;
                final MAImageCropStrategy mAImageCropStrategy3 = mAImageCropStrategy2;
                final String str4 = str3;
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.h
                    public final Object invoke(Object obj, Object obj2) {
                        return MAPeptasiaComposableKt.MAPeptasiaComposable$lambda$2(eVar4, str, mAColorType, f, mAImageCropStrategy3, str4, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 196608;
        str3 = str2;
        if ((66707 & i3) != 66706) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i3 & 1)) {
            if (i4 != 0) {
                eVar3 = androidx.compose.ui.e.a;
            } else {
                eVar3 = eVar2;
            }
            if ((i2 & 16) != 0) {
                mAImageCropStrategy2 = MAImageCropStrategy.NONE;
            } else {
                mAImageCropStrategy2 = mAImageCropStrategy;
            }
            if (i5 != 0) {
                str3 = null;
            }
            if (w.P()) {
                w.Y(-2106960312, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.MAPeptasiaComposable (MAPeptasiaComposable.kt:47)");
            }
            if (str3 != null) {
                mVarA2.s(-1802247504);
                if ((458752 & i3) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objN2 = mVarA2.N();
                if (z5) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.f
                        public final Object invoke(Object obj) {
                            return MAPeptasiaComposableKt.MAPeptasiaComposable$lambda$0$0(str3, (g0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.f
                        public final Object invoke(Object obj) {
                            return MAPeptasiaComposableKt.MAPeptasiaComposable$lambda$0$0(str3, (g0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                }
                eVarF = u.f(eVar3, false, (Function1) objN2, 1, (Object) null);
                mVarA2.q();
            } else {
                mVarA2.s(-1802108190);
                mVarA2.q();
                eVarF = eVar3;
            }
            d0 d0VarI2 = q.i(b2.e.a.o(), false);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarF);
            z2.g.a aVar2 = z2.g.k0;
            function0A = aVar2.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarI2, aVar2.e());
            z4.b(mVarA, i0VarF2, aVar2.g());
            function2B = aVar2.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE2, aVar2.f());
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.a;
            context = (Context) mVarA2.l(AndroidCompositionLocals_androidKt.g());
            if ((i3 & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zP2 = z2 | mVarA2.P(context) | mVarA2.P(mAColorType);
            if ((i3 & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = zP2 | z3;
            objN = mVarA2.N();
            if (z4) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.g
                    public final Object invoke(Object obj) {
                        return MAPeptasiaComposableKt.MAPeptasiaComposable$lambda$1$0$0(f, context, mAColorType, str, (j2.f) obj);
                    }
                };
                mVarA2.G(objN);
            } else {
                objN = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.g
                    public final Object invoke(Object obj) {
                        return MAPeptasiaComposableKt.MAPeptasiaComposable$lambda$1$0$0(f, context, mAColorType, str, (j2.f) obj);
                    }
                };
                mVarA2.G(objN);
            }
            androidx.compose.foundation.w.b(eVar3, (Function1) objN, mVarA2, i3 & 14);
            mVarA2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA2.n();
            eVar3 = eVar2;
            mAImageCropStrategy2 = mAImageCropStrategy;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            final androidx.compose.ui.e eVar5 = eVar3;
            final MAImageCropStrategy mAImageCropStrategy4 = mAImageCropStrategy2;
            final String str5 = str3;
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.h
                public final Object invoke(Object obj, Object obj2) {
                    return MAPeptasiaComposableKt.MAPeptasiaComposable$lambda$2(eVar5, str, mAColorType, f, mAImageCropStrategy4, str5, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPeptasiaComposable$lambda$0$0(String str, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        g3.d0.q0(g0Var, j.b.e());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPeptasiaComposable$lambda$1$0$0(float f, Context context, MAColorType mAColorType, String str, j2.f fVar) {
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
        paint.setTypeface(com.disney.wdpro.support.font.a.h(context, h80.f.peptasia));
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(false);
        paint.setColorFilter(new PorterDuffColorFilter((mAColorType == null || (colorInt = mAColorType.toColorInt(context)) == null || (num = (Integer) ResultKt.getData(colorInt)) == null) ? DEFAULT_PEPTASIA_COLOR : num.intValue(), PorterDuff.Mode.SRC_ATOP));
        paint.setTextSize(fApplyDimension);
        androidx.compose.ui.graphics.c.d(fVar.D0().d()).drawText(str, Float.intBitsToFloat((int) (fVar.I0() >> 32)), Float.intBitsToFloat((int) (fVar.I0() & 4294967295L)) + (fApplyDimension / 2), paint);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPeptasiaComposable$lambda$2(androidx.compose.ui.e eVar, String str, MAColorType mAColorType, float f, MAImageCropStrategy mAImageCropStrategy, String str2, int i, int i2, m mVar, int i3) {
        MAPeptasiaComposable(eVar, str, mAColorType, f, mAImageCropStrategy, str2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
