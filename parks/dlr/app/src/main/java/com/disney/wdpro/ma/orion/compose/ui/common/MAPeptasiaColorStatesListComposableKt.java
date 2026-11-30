package com.disney.wdpro.ma.orion.compose.ui.common;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.TypedValue;
import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.z;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.disney.wdpro.ma.jetpack.compose.R;
import com.disney.wdpro.ma.orion.compose.ui.common.MAPeptasiaColorStatesListComposableKt;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.support.font.a;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.util.Streams;
import f0.l;
import f0.m;
import f0.p;
import g3.g0;
import g3.j;
import g3.u;
import j2.f;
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
import n1.v4;
import n1.w;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a]\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a²\u0006\f\u0010\u0013\u001a\u00020\f8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", "peptasiaText", "Lcom/disney/wdpro/ma/orion/compose/ui/common/MAColorSelectionStates;", "colorStates", "", "textSizeInDps", "Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "cropStrategy", "Lf0/m;", "interactionSource", "", "enabled", "contentDescription", "", "MAPeptasiaColorStatesListComposable", "(Landroidx/compose/ui/e;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/compose/ui/common/MAColorSelectionStates;FLcom/disney/wdpro/ma/support/images/MAImageCropStrategy;Lf0/m;ZLjava/lang/String;Ln1/m;II)V", "isEnabled", "isPressed", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "getIconColor", "(Lcom/disney/wdpro/ma/orion/compose/ui/common/MAColorSelectionStates;ZZLn1/m;I)Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "", "DEFAULT_PEPTASIA_COLOR", "I", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPeptasiaColorStatesListComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPeptasiaColorStatesListComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/common/MAPeptasiaColorStatesListComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 10 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 12 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,128:1\n1282#2,6:129\n1282#2,6:135\n1282#2,6:179\n1282#2,6:185\n70#3:141\n67#3,9:142\n77#3:194\n80#4,6:151\n87#4,3:166\n90#4,2:175\n94#4:193\n391#5,9:157\n400#5:177\n401#5,2:191\n4360#6,6:169\n75#7:178\n85#8:195\n233#9:196\n69#10:197\n65#10:200\n70#11:198\n60#11:201\n22#12:199\n22#12:202\n*S KotlinDebug\n*F\n+ 1 MAPeptasiaColorStatesListComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/common/MAPeptasiaColorStatesListComposableKt\n*L\n51#1:129,6\n55#1:135,6\n81#1:179,6\n82#1:185,6\n69#1:141\n69#1:142,9\n69#1:194\n69#1:151,6\n69#1:166,3\n69#1:175,2\n69#1:193\n69#1:157,9\n69#1:177\n69#1:191,2\n69#1:169,6\n70#1:178\n62#1:195\n91#1:196\n92#1:197\n93#1:200\n92#1:198\n93#1:201\n92#1:199\n93#1:202\n*E\n"})
public final class MAPeptasiaColorStatesListComposableKt {
    private static final int DEFAULT_PEPTASIA_COLOR = 539741;

    /* JADX WARN: Code duplicated, block: B:100:0x012c  */
    /* JADX WARN: Code duplicated, block: B:102:0x012f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0132  */
    /* JADX WARN: Code duplicated, block: B:107:0x013c  */
    /* JADX WARN: Code duplicated, block: B:110:0x014c  */
    /* JADX WARN: Code duplicated, block: B:111:0x014e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0155  */
    /* JADX WARN: Code duplicated, block: B:116:0x015d  */
    /* JADX WARN: Code duplicated, block: B:119:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:123:0x01be  */
    /* JADX WARN: Code duplicated, block: B:126:0x01df  */
    /* JADX WARN: Code duplicated, block: B:128:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:131:0x0219 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:133:0x0220 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x0249  */
    /* JADX WARN: Code duplicated, block: B:140:0x027b  */
    /* JADX WARN: Code duplicated, block: B:141:0x027e  */
    /* JADX WARN: Code duplicated, block: B:144:0x0288  */
    /* JADX WARN: Code duplicated, block: B:146:0x028e  */
    /* JADX WARN: Code duplicated, block: B:150:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:153:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:156:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:57:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00da  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:90:0x0102  */
    /* JADX WARN: Code duplicated, block: B:93:0x010f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0112  */
    /* JADX WARN: Code duplicated, block: B:96:0x0116  */
    /* JADX WARN: Code duplicated, block: B:98:0x0122  */
    public static final void MAPeptasiaColorStatesListComposable(@Nullable e eVar, @NotNull final String str, @Nullable MAColorSelectionStates mAColorSelectionStates, final float f, @Nullable MAImageCropStrategy mAImageCropStrategy, @Nullable m mVar, boolean z, @Nullable String str2, @Nullable n1.m mVar2, final int i, final int i2) {
        int i3;
        MAColorSelectionStates colorStates;
        m mVar3;
        int i4;
        boolean z2;
        int i5;
        int i6;
        final String str3;
        int i7;
        boolean z3;
        e eVar2;
        final MAImageCropStrategy mAImageCropStrategy2;
        final m mVar4;
        final MAColorSelectionStates mAColorSelectionStates2;
        final boolean z4;
        w3 w3VarC;
        e eVar3;
        MAImageCropStrategy mAImageCropStrategy3;
        m mVar5;
        Object objN;
        boolean z5;
        Object objN2;
        final MAColorType iconColor;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        final Context context;
        final float fApplyDimension;
        Object objN3;
        n1.m.a aVar;
        m mVar6;
        boolean z6;
        boolean z7;
        Object objN4;
        int i8;
        Intrinsics.checkNotNullParameter(str, "peptasiaText");
        n1.m mVarA2 = mVar2.A(340954304);
        int i9 = i2 & 1;
        if (i9 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA2.changed(eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA2.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                colorStates = mAColorSelectionStates;
                if (mVarA2.P(colorStates)) {
                    i8 = 256;
                }
                i3 |= i8;
            } else {
                colorStates = mAColorSelectionStates;
            }
            i8 = Gestures.TYPE_LONG_PRESS;
            i3 |= i8;
        } else {
            colorStates = mAColorSelectionStates;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA2.u(f) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
        }
        int i10 = i2 & 32;
        if (i10 == 0) {
            if ((196608 & i) == 0) {
                mVar3 = mVar;
                i3 |= mVarA2.changed(mVar3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
            }
            i4 = i2 & 64;
            if (i4 != 0) {
                if ((1572864 & i) == 0) {
                    z2 = z;
                    if (mVarA2.t(z2)) {
                        i5 = 1048576;
                    } else {
                        i5 = 524288;
                    }
                    i3 |= i5;
                }
                i6 = i2 & Gestures.TYPE_LONG_PRESS;
                if (i6 != 0) {
                    i3 |= 12582912;
                    str3 = str2;
                } else {
                    str3 = str2;
                    if ((i & 12582912) == 0) {
                        if (mVarA2.changed(str3)) {
                            i7 = 8388608;
                        } else {
                            i7 = 4194304;
                        }
                        i3 |= i7;
                    }
                }
                if ((i3 & 4785299) != 4785298) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (mVarA2.e(z3, i3 & 1)) {
                    mVarA2.Q();
                    if ((i & 1) != 0 || mVarA2.p()) {
                        if (i9 != 0) {
                            eVar3 = e.a;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                            colorStates = MAColorStateListPeptasiaComposableDefaults.INSTANCE.getColorStates();
                        }
                        if ((i2 & 16) != 0) {
                            mAImageCropStrategy3 = MAImageCropStrategy.NONE;
                        } else {
                            mAImageCropStrategy3 = mAImageCropStrategy;
                        }
                        if (i10 != 0) {
                            objN = mVarA2.N();
                            if (objN == n1.m.a.a()) {
                                objN = l.a();
                                mVarA2.G(objN);
                            }
                            mVar5 = (m) objN;
                        } else {
                            mVar5 = mVar3;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if (i6 != 0) {
                            str3 = null;
                        }
                    } else {
                        mVarA2.n();
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                        }
                        eVar3 = eVar;
                        mAImageCropStrategy3 = mAImageCropStrategy;
                        mVar5 = mVar3;
                    }
                    mVarA2.H();
                    if (w.P()) {
                        w.Y(340954304, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.common.MAPeptasiaColorStatesListComposable (MAPeptasiaColorStatesListComposable.kt:53)");
                    }
                    if ((29360128 & i3) == 8388608) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objN2 = mVarA2.N();
                    if (z5 || objN2 == n1.m.a.a()) {
                        objN2 = new Function1() { // from class: mz.a
                            public final Object invoke(Object obj) {
                                return MAPeptasiaColorStatesListComposableKt.MAPeptasiaColorStatesListComposable$lambda$1$0(str3, (g0) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    e eVarC = u.c(eVar3, (Function1) objN2);
                    int i11 = i3 >> 15;
                    iconColor = getIconColor(colorStates, z2, MAPeptasiaColorStatesListComposable$lambda$2(p.a(mVar5, mVarA2, i11 & 14)), mVarA2, ((i3 >> 6) & 14) | (i11 & 112));
                    d0 d0VarI = q.i(b2.e.a.o(), false);
                    iHashCode = Long.hashCode(h.b(mVarA2, 0));
                    eVar2 = eVar3;
                    i0 i0VarF = mVarA2.f();
                    e eVarE = c.e(mVarA2, eVarC);
                    g.a aVar2 = g.k0;
                    MAImageCropStrategy mAImageCropStrategy4 = mAImageCropStrategy3;
                    function0A = aVar2.a();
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
                    z4.b(mVarA, d0VarI, aVar2.e());
                    z4.b(mVarA, i0VarF, aVar2.g());
                    function2B = aVar2.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE, aVar2.f());
                    androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                    mVarA2.s(2082335061);
                    context = (Context) mVarA2.l(AndroidCompositionLocals_androidKt.g());
                    if (f < 0.0f && f != 0.0f) {
                        fApplyDimension = TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
                        e eVarR = i3.r(e.a, x3.h.h(f));
                        objN3 = mVarA2.N();
                        aVar = n1.m.a;
                        if (objN3 == aVar.a()) {
                            objN3 = new Function0() { // from class: mz.b
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN3);
                        }
                        mVar6 = mVar5;
                        e eVarF = z.f(eVarR, mVar6, (e1) null, false, (String) null, (j) null, (Function0) objN3, 28, (Object) null);
                        boolean zP = mVarA2.P(context) | mVarA2.P(iconColor) | mVarA2.u(fApplyDimension);
                        if ((i3 & 112) == 32) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z7 = zP | z6;
                        objN4 = mVarA2.N();
                        if (z7 || objN4 == aVar.a()) {
                            objN4 = new Function1() { // from class: mz.c
                                public final Object invoke(Object obj) {
                                    return MAPeptasiaColorStatesListComposableKt.MAPeptasiaColorStatesListComposable$lambda$3$1$0(context, iconColor, fApplyDimension, str, (j2.f) obj);
                                }
                            };
                            mVarA2.G(objN4);
                        }
                        androidx.compose.foundation.w.b(eVarF, (Function1) objN4, mVarA2, 0);
                        mVarA2.q();
                    } else {
                        mVarA2.q();
                        mVar6 = mVar5;
                    }
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    mAImageCropStrategy2 = mAImageCropStrategy4;
                    mVar4 = mVar6;
                } else {
                    mVarA2.n();
                    eVar2 = eVar;
                    mAImageCropStrategy2 = mAImageCropStrategy;
                    mVar4 = mVar3;
                }
                mAColorSelectionStates2 = colorStates;
                z4 = z2;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    final e eVar4 = eVar2;
                    w3VarC.a(new Function2() { // from class: mz.d
                        public final Object invoke(Object obj, Object obj2) {
                            return MAPeptasiaColorStatesListComposableKt.MAPeptasiaColorStatesListComposable$lambda$4(eVar4, str, mAColorSelectionStates2, f, mAImageCropStrategy2, mVar4, z4, str3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 1572864;
            z2 = z;
            i6 = i2 & Gestures.TYPE_LONG_PRESS;
            if (i6 != 0) {
                i3 |= 12582912;
                str3 = str2;
            } else {
                str3 = str2;
                if ((i & 12582912) == 0) {
                    if (mVarA2.changed(str3)) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                    i3 |= i7;
                }
            }
            if ((i3 & 4785299) != 4785298) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA2.e(z3, i3 & 1)) {
                mVarA2.Q();
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        eVar3 = e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                        colorStates = MAColorStateListPeptasiaComposableDefaults.INSTANCE.getColorStates();
                    }
                    if ((i2 & 16) != 0) {
                        mAImageCropStrategy3 = MAImageCropStrategy.NONE;
                    } else {
                        mAImageCropStrategy3 = mAImageCropStrategy;
                    }
                    if (i10 != 0) {
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = l.a();
                            mVarA2.G(objN);
                        }
                        mVar5 = (m) objN;
                    } else {
                        mVar5 = mVar3;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if (i6 != 0) {
                        str3 = null;
                    }
                } else {
                    if (i9 != 0) {
                        eVar3 = e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                        colorStates = MAColorStateListPeptasiaComposableDefaults.INSTANCE.getColorStates();
                    }
                    if ((i2 & 16) != 0) {
                        mAImageCropStrategy3 = MAImageCropStrategy.NONE;
                    } else {
                        mAImageCropStrategy3 = mAImageCropStrategy;
                    }
                    if (i10 != 0) {
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = l.a();
                            mVarA2.G(objN);
                        }
                        mVar5 = (m) objN;
                    } else {
                        mVar5 = mVar3;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if (i6 != 0) {
                        str3 = null;
                    }
                }
                mVarA2.H();
                if (w.P()) {
                    w.Y(340954304, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.common.MAPeptasiaColorStatesListComposable (MAPeptasiaColorStatesListComposable.kt:53)");
                }
                if ((29360128 & i3) == 8388608) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objN2 = mVarA2.N();
                if (z5) {
                    objN2 = new Function1() { // from class: mz.a
                        public final Object invoke(Object obj) {
                            return MAPeptasiaColorStatesListComposableKt.MAPeptasiaColorStatesListComposable$lambda$1$0(str3, (g0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: mz.a
                        public final Object invoke(Object obj) {
                            return MAPeptasiaColorStatesListComposableKt.MAPeptasiaColorStatesListComposable$lambda$1$0(str3, (g0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                }
                e eVarC2 = u.c(eVar3, (Function1) objN2);
                int i12 = i3 >> 15;
                iconColor = getIconColor(colorStates, z2, MAPeptasiaColorStatesListComposable$lambda$2(p.a(mVar5, mVarA2, i12 & 14)), mVarA2, ((i3 >> 6) & 14) | (i12 & 112));
                d0 d0VarI2 = q.i(b2.e.a.o(), false);
                iHashCode = Long.hashCode(h.b(mVarA2, 0));
                eVar2 = eVar3;
                i0 i0VarF2 = mVarA2.f();
                e eVarE2 = c.e(mVarA2, eVarC2);
                g.a aVar3 = g.k0;
                MAImageCropStrategy mAImageCropStrategy5 = mAImageCropStrategy3;
                function0A = aVar3.a();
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
                z4.b(mVarA, d0VarI2, aVar3.e());
                z4.b(mVarA, i0VarF2, aVar3.g());
                function2B = aVar3.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE2, aVar3.f());
                androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.a;
                mVarA2.s(2082335061);
                context = (Context) mVarA2.l(AndroidCompositionLocals_androidKt.g());
                if (f < 0.0f) {
                    mVarA2.q();
                } else {
                    fApplyDimension = TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
                    e eVarR2 = i3.r(e.a, x3.h.h(f));
                    objN3 = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN3 == aVar.a()) {
                        objN3 = new Function0() { // from class: mz.b
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    mVar6 = mVar5;
                    e eVarF2 = z.f(eVarR2, mVar6, (e1) null, false, (String) null, (j) null, (Function0) objN3, 28, (Object) null);
                    boolean zP2 = mVarA2.P(context) | mVarA2.P(iconColor) | mVarA2.u(fApplyDimension);
                    if ((i3 & 112) == 32) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = zP2 | z6;
                    objN4 = mVarA2.N();
                    if (z7) {
                        objN4 = new Function1() { // from class: mz.c
                            public final Object invoke(Object obj) {
                                return MAPeptasiaColorStatesListComposableKt.MAPeptasiaColorStatesListComposable$lambda$3$1$0(context, iconColor, fApplyDimension, str, (j2.f) obj);
                            }
                        };
                        mVarA2.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: mz.c
                            public final Object invoke(Object obj) {
                                return MAPeptasiaColorStatesListComposableKt.MAPeptasiaColorStatesListComposable$lambda$3$1$0(context, iconColor, fApplyDimension, str, (j2.f) obj);
                            }
                        };
                        mVarA2.G(objN4);
                    }
                    androidx.compose.foundation.w.b(eVarF2, (Function1) objN4, mVarA2, 0);
                    mVarA2.q();
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    mAImageCropStrategy2 = mAImageCropStrategy5;
                    mVar4 = mVar6;
                }
                mVar6 = mVar5;
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                mAImageCropStrategy2 = mAImageCropStrategy5;
                mVar4 = mVar6;
            } else {
                mVarA2.n();
                eVar2 = eVar;
                mAImageCropStrategy2 = mAImageCropStrategy;
                mVar4 = mVar3;
            }
            mAColorSelectionStates2 = colorStates;
            z4 = z2;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final e eVar5 = eVar2;
                w3VarC.a(new Function2() { // from class: mz.d
                    public final Object invoke(Object obj, Object obj2) {
                        return MAPeptasiaColorStatesListComposableKt.MAPeptasiaColorStatesListComposable$lambda$4(eVar5, str, mAColorSelectionStates2, f, mAImageCropStrategy2, mVar4, z4, str3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 196608;
        mVar3 = mVar;
        i4 = i2 & 64;
        if (i4 != 0) {
            if ((1572864 & i) == 0) {
                z2 = z;
                if (mVarA2.t(z2)) {
                    i5 = 1048576;
                } else {
                    i5 = 524288;
                }
                i3 |= i5;
            }
            i6 = i2 & Gestures.TYPE_LONG_PRESS;
            if (i6 != 0) {
                i3 |= 12582912;
                str3 = str2;
            } else {
                str3 = str2;
                if ((i & 12582912) == 0) {
                    if (mVarA2.changed(str3)) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                    i3 |= i7;
                }
            }
            if ((i3 & 4785299) != 4785298) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA2.e(z3, i3 & 1)) {
                mVarA2.Q();
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        eVar3 = e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                        colorStates = MAColorStateListPeptasiaComposableDefaults.INSTANCE.getColorStates();
                    }
                    if ((i2 & 16) != 0) {
                        mAImageCropStrategy3 = MAImageCropStrategy.NONE;
                    } else {
                        mAImageCropStrategy3 = mAImageCropStrategy;
                    }
                    if (i10 != 0) {
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = l.a();
                            mVarA2.G(objN);
                        }
                        mVar5 = (m) objN;
                    } else {
                        mVar5 = mVar3;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if (i6 != 0) {
                        str3 = null;
                    }
                } else {
                    if (i9 != 0) {
                        eVar3 = e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                        colorStates = MAColorStateListPeptasiaComposableDefaults.INSTANCE.getColorStates();
                    }
                    if ((i2 & 16) != 0) {
                        mAImageCropStrategy3 = MAImageCropStrategy.NONE;
                    } else {
                        mAImageCropStrategy3 = mAImageCropStrategy;
                    }
                    if (i10 != 0) {
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = l.a();
                            mVarA2.G(objN);
                        }
                        mVar5 = (m) objN;
                    } else {
                        mVar5 = mVar3;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if (i6 != 0) {
                        str3 = null;
                    }
                }
                mVarA2.H();
                if (w.P()) {
                    w.Y(340954304, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.common.MAPeptasiaColorStatesListComposable (MAPeptasiaColorStatesListComposable.kt:53)");
                }
                if ((29360128 & i3) == 8388608) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objN2 = mVarA2.N();
                if (z5) {
                    objN2 = new Function1() { // from class: mz.a
                        public final Object invoke(Object obj) {
                            return MAPeptasiaColorStatesListComposableKt.MAPeptasiaColorStatesListComposable$lambda$1$0(str3, (g0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: mz.a
                        public final Object invoke(Object obj) {
                            return MAPeptasiaColorStatesListComposableKt.MAPeptasiaColorStatesListComposable$lambda$1$0(str3, (g0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                }
                e eVarC3 = u.c(eVar3, (Function1) objN2);
                int i13 = i3 >> 15;
                iconColor = getIconColor(colorStates, z2, MAPeptasiaColorStatesListComposable$lambda$2(p.a(mVar5, mVarA2, i13 & 14)), mVarA2, ((i3 >> 6) & 14) | (i13 & 112));
                d0 d0VarI3 = q.i(b2.e.a.o(), false);
                iHashCode = Long.hashCode(h.b(mVarA2, 0));
                eVar2 = eVar3;
                i0 i0VarF3 = mVarA2.f();
                e eVarE3 = c.e(mVarA2, eVarC3);
                g.a aVar4 = g.k0;
                MAImageCropStrategy mAImageCropStrategy6 = mAImageCropStrategy3;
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
                z4.b(mVarA, d0VarI3, aVar4.e());
                z4.b(mVarA, i0VarF3, aVar4.g());
                function2B = aVar4.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE3, aVar4.f());
                androidx.compose.foundation.layout.w wVar3 = androidx.compose.foundation.layout.w.a;
                mVarA2.s(2082335061);
                context = (Context) mVarA2.l(AndroidCompositionLocals_androidKt.g());
                if (f < 0.0f) {
                    mVarA2.q();
                } else {
                    fApplyDimension = TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
                    e eVarR3 = i3.r(e.a, x3.h.h(f));
                    objN3 = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN3 == aVar.a()) {
                        objN3 = new Function0() { // from class: mz.b
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    mVar6 = mVar5;
                    e eVarF3 = z.f(eVarR3, mVar6, (e1) null, false, (String) null, (j) null, (Function0) objN3, 28, (Object) null);
                    boolean zP3 = mVarA2.P(context) | mVarA2.P(iconColor) | mVarA2.u(fApplyDimension);
                    if ((i3 & 112) == 32) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = zP3 | z6;
                    objN4 = mVarA2.N();
                    if (z7) {
                        objN4 = new Function1() { // from class: mz.c
                            public final Object invoke(Object obj) {
                                return MAPeptasiaColorStatesListComposableKt.MAPeptasiaColorStatesListComposable$lambda$3$1$0(context, iconColor, fApplyDimension, str, (j2.f) obj);
                            }
                        };
                        mVarA2.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: mz.c
                            public final Object invoke(Object obj) {
                                return MAPeptasiaColorStatesListComposableKt.MAPeptasiaColorStatesListComposable$lambda$3$1$0(context, iconColor, fApplyDimension, str, (j2.f) obj);
                            }
                        };
                        mVarA2.G(objN4);
                    }
                    androidx.compose.foundation.w.b(eVarF3, (Function1) objN4, mVarA2, 0);
                    mVarA2.q();
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    mAImageCropStrategy2 = mAImageCropStrategy6;
                    mVar4 = mVar6;
                }
                mVar6 = mVar5;
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                mAImageCropStrategy2 = mAImageCropStrategy6;
                mVar4 = mVar6;
            } else {
                mVarA2.n();
                eVar2 = eVar;
                mAImageCropStrategy2 = mAImageCropStrategy;
                mVar4 = mVar3;
            }
            mAColorSelectionStates2 = colorStates;
            z4 = z2;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final e eVar6 = eVar2;
                w3VarC.a(new Function2() { // from class: mz.d
                    public final Object invoke(Object obj, Object obj2) {
                        return MAPeptasiaColorStatesListComposableKt.MAPeptasiaColorStatesListComposable$lambda$4(eVar6, str, mAColorSelectionStates2, f, mAImageCropStrategy2, mVar4, z4, str3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 1572864;
        z2 = z;
        i6 = i2 & Gestures.TYPE_LONG_PRESS;
        if (i6 != 0) {
            i3 |= 12582912;
            str3 = str2;
        } else {
            str3 = str2;
            if ((i & 12582912) == 0) {
                if (mVarA2.changed(str3)) {
                    i7 = 8388608;
                } else {
                    i7 = 4194304;
                }
                i3 |= i7;
            }
        }
        if ((i3 & 4785299) != 4785298) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (mVarA2.e(z3, i3 & 1)) {
            mVarA2.Q();
            if ((i & 1) != 0) {
                if (i9 != 0) {
                    eVar3 = e.a;
                } else {
                    eVar3 = eVar;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                    colorStates = MAColorStateListPeptasiaComposableDefaults.INSTANCE.getColorStates();
                }
                if ((i2 & 16) != 0) {
                    mAImageCropStrategy3 = MAImageCropStrategy.NONE;
                } else {
                    mAImageCropStrategy3 = mAImageCropStrategy;
                }
                if (i10 != 0) {
                    objN = mVarA2.N();
                    if (objN == n1.m.a.a()) {
                        objN = l.a();
                        mVarA2.G(objN);
                    }
                    mVar5 = (m) objN;
                } else {
                    mVar5 = mVar3;
                }
                if (i4 != 0) {
                    z2 = true;
                }
                if (i6 != 0) {
                    str3 = null;
                }
            } else {
                if (i9 != 0) {
                    eVar3 = e.a;
                } else {
                    eVar3 = eVar;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                    colorStates = MAColorStateListPeptasiaComposableDefaults.INSTANCE.getColorStates();
                }
                if ((i2 & 16) != 0) {
                    mAImageCropStrategy3 = MAImageCropStrategy.NONE;
                } else {
                    mAImageCropStrategy3 = mAImageCropStrategy;
                }
                if (i10 != 0) {
                    objN = mVarA2.N();
                    if (objN == n1.m.a.a()) {
                        objN = l.a();
                        mVarA2.G(objN);
                    }
                    mVar5 = (m) objN;
                } else {
                    mVar5 = mVar3;
                }
                if (i4 != 0) {
                    z2 = true;
                }
                if (i6 != 0) {
                    str3 = null;
                }
            }
            mVarA2.H();
            if (w.P()) {
                w.Y(340954304, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.common.MAPeptasiaColorStatesListComposable (MAPeptasiaColorStatesListComposable.kt:53)");
            }
            if ((29360128 & i3) == 8388608) {
                z5 = true;
            } else {
                z5 = false;
            }
            objN2 = mVarA2.N();
            if (z5) {
                objN2 = new Function1() { // from class: mz.a
                    public final Object invoke(Object obj) {
                        return MAPeptasiaColorStatesListComposableKt.MAPeptasiaColorStatesListComposable$lambda$1$0(str3, (g0) obj);
                    }
                };
                mVarA2.G(objN2);
            } else {
                objN2 = new Function1() { // from class: mz.a
                    public final Object invoke(Object obj) {
                        return MAPeptasiaColorStatesListComposableKt.MAPeptasiaColorStatesListComposable$lambda$1$0(str3, (g0) obj);
                    }
                };
                mVarA2.G(objN2);
            }
            e eVarC4 = u.c(eVar3, (Function1) objN2);
            int i14 = i3 >> 15;
            iconColor = getIconColor(colorStates, z2, MAPeptasiaColorStatesListComposable$lambda$2(p.a(mVar5, mVarA2, i14 & 14)), mVarA2, ((i3 >> 6) & 14) | (i14 & 112));
            d0 d0VarI4 = q.i(b2.e.a.o(), false);
            iHashCode = Long.hashCode(h.b(mVarA2, 0));
            eVar2 = eVar3;
            i0 i0VarF4 = mVarA2.f();
            e eVarE4 = c.e(mVarA2, eVarC4);
            g.a aVar5 = g.k0;
            MAImageCropStrategy mAImageCropStrategy7 = mAImageCropStrategy3;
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
            z4.b(mVarA, d0VarI4, aVar5.e());
            z4.b(mVarA, i0VarF4, aVar5.g());
            function2B = aVar5.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE4, aVar5.f());
            androidx.compose.foundation.layout.w wVar4 = androidx.compose.foundation.layout.w.a;
            mVarA2.s(2082335061);
            context = (Context) mVarA2.l(AndroidCompositionLocals_androidKt.g());
            if (f < 0.0f) {
                mVarA2.q();
            } else {
                fApplyDimension = TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
                e eVarR4 = i3.r(e.a, x3.h.h(f));
                objN3 = mVarA2.N();
                aVar = n1.m.a;
                if (objN3 == aVar.a()) {
                    objN3 = new Function0() { // from class: mz.b
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA2.G(objN3);
                }
                mVar6 = mVar5;
                e eVarF4 = z.f(eVarR4, mVar6, (e1) null, false, (String) null, (j) null, (Function0) objN3, 28, (Object) null);
                boolean zP4 = mVarA2.P(context) | mVarA2.P(iconColor) | mVarA2.u(fApplyDimension);
                if ((i3 & 112) == 32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = zP4 | z6;
                objN4 = mVarA2.N();
                if (z7) {
                    objN4 = new Function1() { // from class: mz.c
                        public final Object invoke(Object obj) {
                            return MAPeptasiaColorStatesListComposableKt.MAPeptasiaColorStatesListComposable$lambda$3$1$0(context, iconColor, fApplyDimension, str, (j2.f) obj);
                        }
                    };
                    mVarA2.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: mz.c
                        public final Object invoke(Object obj) {
                            return MAPeptasiaColorStatesListComposableKt.MAPeptasiaColorStatesListComposable$lambda$3$1$0(context, iconColor, fApplyDimension, str, (j2.f) obj);
                        }
                    };
                    mVarA2.G(objN4);
                }
                androidx.compose.foundation.w.b(eVarF4, (Function1) objN4, mVarA2, 0);
                mVarA2.q();
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                mAImageCropStrategy2 = mAImageCropStrategy7;
                mVar4 = mVar6;
            }
            mVar6 = mVar5;
            mVarA2.i();
            if (w.P()) {
                w.X();
            }
            mAImageCropStrategy2 = mAImageCropStrategy7;
            mVar4 = mVar6;
        } else {
            mVarA2.n();
            eVar2 = eVar;
            mAImageCropStrategy2 = mAImageCropStrategy;
            mVar4 = mVar3;
        }
        mAColorSelectionStates2 = colorStates;
        z4 = z2;
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            final e eVar7 = eVar2;
            w3VarC.a(new Function2() { // from class: mz.d
                public final Object invoke(Object obj, Object obj2) {
                    return MAPeptasiaColorStatesListComposableKt.MAPeptasiaColorStatesListComposable$lambda$4(eVar7, str, mAColorSelectionStates2, f, mAImageCropStrategy2, mVar4, z4, str3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPeptasiaColorStatesListComposable$lambda$1$0(String str, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        if (str != null) {
            g3.d0.f0(g0Var, str);
            g3.d0.q0(g0Var, j.b.e());
        }
        return Unit.INSTANCE;
    }

    private static final boolean MAPeptasiaColorStatesListComposable$lambda$2(v4<Boolean> v4Var) {
        return ((Boolean) v4Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPeptasiaColorStatesListComposable$lambda$3$1$0(Context context, MAColorType mAColorType, float f, String str, f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "$this$Canvas");
        Paint paint = new Paint();
        paint.setTypeface(a.h(context, R.font.peptasia));
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(false);
        Integer num = (Integer) ResultKt.getData(mAColorType.toColorInt(context));
        paint.setColorFilter(new PorterDuffColorFilter(num != null ? num.intValue() : DEFAULT_PEPTASIA_COLOR, PorterDuff.Mode.SRC_ATOP));
        paint.setTextSize(f);
        androidx.compose.ui.graphics.c.d(fVar.D0().d()).drawText(str, Float.intBitsToFloat((int) (fVar.I0() >> 32)), Float.intBitsToFloat((int) (fVar.I0() & 4294967295L)) + (f / 2), paint);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPeptasiaColorStatesListComposable$lambda$4(e eVar, String str, MAColorSelectionStates mAColorSelectionStates, float f, MAImageCropStrategy mAImageCropStrategy, m mVar, boolean z, String str2, int i, int i2, n1.m mVar2, int i3) {
        MAPeptasiaColorStatesListComposable(eVar, str, mAColorSelectionStates, f, mAImageCropStrategy, mVar, z, str2, mVar2, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final MAColorType getIconColor(MAColorSelectionStates mAColorSelectionStates, boolean z, boolean z2, n1.m mVar, int i) {
        MAColorType pressed;
        if (w.P()) {
            w.Y(-1064675922, i, -1, "com.disney.wdpro.ma.orion.compose.ui.common.getIconColor (MAPeptasiaColorStatesListComposable.kt:103)");
        }
        if (z) {
            pressed = z2 ? mAColorSelectionStates.getPressed() : mAColorSelectionStates.getEnabled();
        } else {
            pressed = mAColorSelectionStates.getDisabled();
        }
        if (w.P()) {
            w.X();
        }
        return pressed;
    }
}
