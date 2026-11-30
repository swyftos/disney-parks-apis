package com.disney.wdpro.ma.jetpack.compose.composable.button;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.t;
import androidx.compose.ui.graphics.y1;
import c1.f0;
import c1.j0;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import f0.p;
import g3.d0;
import g3.g0;
import g3.u;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.b3;
import n1.i0;
import n1.i4;
import n1.j4;
import n1.v4;
import n1.w;
import n1.w3;
import n1.z4;
import n3.e0;
import n3.z;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aw\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001d\u0010\u001a\u001a\u00020\u0005*\u00020\u00192\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a'\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u001f\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\"\u0010#\u001a\u000f\u0010$\u001a\u00020\u0005H\u0007¢\u0006\u0004\b$\u0010%¨\u0006'²\u0006\f\u0010\u001d\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010&\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonType;", "buttonType", "Lkotlin/Function0;", _UrlKt.FRAGMENT_ENCODE_SET, "onClick", _UrlKt.FRAGMENT_ENCODE_SET, "isEnabled", "Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonConfiguration;", "buttonConfiguration", _UrlKt.FRAGMENT_ENCODE_SET, "contentDescription", "Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonTextContentConfiguration;", "textConfiguration", "Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonIconConfiguration;", "iconConfiguration", _UrlKt.FRAGMENT_ENCODE_SET, "debounceDelay", "Lc1/g0;", "elevation", "MAHyperionButtonComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonType;Lkotlin/jvm/functions/Function0;ZLcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonConfiguration;Ljava/lang/String;Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonTextContentConfiguration;Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonIconConfiguration;JLc1/g0;Ln1/m;II)V", "ButtonText", "(Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonTextContentConfiguration;Ln1/m;I)V", "Landroidx/compose/foundation/layout/f3;", "ButtonIcon", "(Landroidx/compose/foundation/layout/f3;Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonIconConfiguration;Ln1/m;I)V", "style", "isPressed", "Landroidx/compose/ui/graphics/i0;", "getStrokeColor", "(Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonType;ZZLn1/m;I)J", "Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonColors;", "getButtonColors", "(Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonType;ZLn1/m;I)Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonColors;", "previewButton", "(Ln1/m;I)V", "lastClickTime", "ma-jetpack-compose_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAHyperionButtonComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAHyperionButtonComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,397:1\n1282#2,6:398\n1282#2,6:404\n1282#2,6:410\n1282#2,6:416\n1282#2,6:422\n1282#2,6:467\n1282#2,6:473\n1282#2,6:479\n1282#2,6:490\n1282#2,6:496\n1282#2,6:502\n123#3:428\n113#3:429\n113#3:430\n113#3:485\n113#3:486\n113#3:487\n113#3:488\n113#3:489\n87#4:431\n85#4,8:432\n94#4:511\n80#5,6:440\n87#5,3:455\n90#5,2:464\n94#5:510\n391#6,9:446\n400#6:466\n401#6,2:508\n4360#7,6:458\n85#8:512\n85#8:513\n117#8,2:514\n*S KotlinDebug\n*F\n+ 1 MAHyperionButtonComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonComposableKt\n*L\n68#1:398,6\n70#1:404,6\n71#1:410,6\n80#1:416,6\n132#1:422,6\n332#1:467,6\n338#1:473,6\n344#1:479,6\n357#1:490,6\n363#1:496,6\n369#1:502,6\n148#1:428\n327#1:429\n328#1:430\n348#1:485\n349#1:486\n350#1:487\n351#1:488\n352#1:489\n326#1:431\n326#1:432,8\n326#1:511\n326#1:440,6\n326#1:455,3\n326#1:464,2\n326#1:510\n326#1:446,9\n326#1:466\n326#1:508,2\n326#1:458,6\n69#1:512\n70#1:513\n70#1:514,2\n*E\n"})
public final class MAHyperionButtonComposableKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void ButtonIcon(final f3 f3Var, final MAHyperionButtonIconConfiguration mAHyperionButtonIconConfiguration, n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        n1.m mVarA = mVar.A(-591080143);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(f3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(mAHyperionButtonIconConfiguration) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(-591080143, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.button.ButtonIcon (MAHyperionButtonComposable.kt:142)");
            }
            if (mAHyperionButtonIconConfiguration == null) {
                mVarA.s(497484189);
            } else {
                mVarA.s(497484190);
                androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                MAAssetComposableKt.MAAssetComposable(i3.r(f3Var.b(aVar, b2.e.a.i()), x3.h.h(mAHyperionButtonIconConfiguration.getIconSize())), mAHyperionButtonIconConfiguration.getAssetType(), null, null, mVarA, 0, 12);
                l3.a(i3.r(aVar, mAHyperionButtonIconConfiguration.m233getIconSpacingD9Ej5fM()), mVarA, 0);
            }
            mVarA.q();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.m
                public final Object invoke(Object obj, Object obj2) {
                    return MAHyperionButtonComposableKt.ButtonIcon$lambda$1(f3Var, mAHyperionButtonIconConfiguration, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit ButtonIcon$lambda$1(f3 f3Var, MAHyperionButtonIconConfiguration mAHyperionButtonIconConfiguration, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        ButtonIcon(f3Var, mAHyperionButtonIconConfiguration, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void ButtonText(final MAHyperionButtonTextContentConfiguration mAHyperionButtonTextContentConfiguration, n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        n1.m mVarA = mVar.A(-860521548);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(mAHyperionButtonTextContentConfiguration) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-860521548, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.button.ButtonText (MAHyperionButtonComposable.kt:129)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.e
                    public final Object invoke(Object obj) {
                        return MAHyperionButtonComposableKt.ButtonText$lambda$0$0((g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            mVar2 = mVarA;
            oa.l(mAHyperionButtonTextContentConfiguration.getText(), u.c(aVar, (Function1) objN), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(MAHyperionTypography.INSTANCE, mAHyperionButtonTextContentConfiguration.getFontWeight(), mAHyperionButtonTextContentConfiguration.getFontSize(), 0L, mAHyperionButtonTextContentConfiguration.getFontFamily(), null, 20, null), mVar2, 0, 0, 65532);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.f
                public final Object invoke(Object obj, Object obj2) {
                    return MAHyperionButtonComposableKt.ButtonText$lambda$1(mAHyperionButtonTextContentConfiguration, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ButtonText$lambda$0$0(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ButtonText$lambda$1(MAHyperionButtonTextContentConfiguration mAHyperionButtonTextContentConfiguration, int i, n1.m mVar, int i2) {
        ButtonText(mAHyperionButtonTextContentConfiguration, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MAHyperionButtonComposable(@Nullable androidx.compose.ui.e eVar, @NotNull final MAHyperionButtonType mAHyperionButtonType, @NotNull final Function0<Unit> function0, final boolean z, @Nullable MAHyperionButtonConfiguration mAHyperionButtonConfiguration, @Nullable String str, @NotNull final MAHyperionButtonTextContentConfiguration mAHyperionButtonTextContentConfiguration, @Nullable MAHyperionButtonIconConfiguration mAHyperionButtonIconConfiguration, long j, @Nullable c1.g0 g0Var, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        MAHyperionButtonConfiguration mAHyperionButtonConfiguration2;
        MAHyperionButtonIconConfiguration mAHyperionButtonIconConfiguration2;
        n1.m mVar2;
        final String str2;
        final long j2;
        final MAHyperionButtonConfiguration mAHyperionButtonConfiguration3;
        final MAHyperionButtonIconConfiguration mAHyperionButtonIconConfiguration3;
        final c1.g0 g0Var2;
        MAHyperionButtonConfiguration mAHyperionButtonConfiguration4;
        n1.m mVar3;
        androidx.compose.ui.e eVar2;
        c1.g0 g0VarB;
        int i4;
        final String str3;
        final MAHyperionButtonIconConfiguration mAHyperionButtonIconConfiguration4;
        final long j3;
        androidx.compose.ui.e eVar3;
        final MAHyperionButtonIconConfiguration mAHyperionButtonIconConfiguration5;
        c1.g0 g0Var3;
        Intrinsics.checkNotNullParameter(mAHyperionButtonType, "buttonType");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Intrinsics.checkNotNullParameter(mAHyperionButtonTextContentConfiguration, "textConfiguration");
        n1.m mVarA = mVar.A(174226452);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(mAHyperionButtonType) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.t(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                mAHyperionButtonConfiguration2 = mAHyperionButtonConfiguration;
                int i6 = mVarA.changed(mAHyperionButtonConfiguration2) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
                i3 |= i6;
            } else {
                mAHyperionButtonConfiguration2 = mAHyperionButtonConfiguration;
            }
            i3 |= i6;
        } else {
            mAHyperionButtonConfiguration2 = mAHyperionButtonConfiguration;
        }
        int i7 = i2 & 32;
        if (i7 != 0) {
            i3 |= 196608;
        } else if ((i & 196608) == 0) {
            i3 |= mVarA.changed(str) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= mVarA.changed(mAHyperionButtonTextContentConfiguration) ? 1048576 : 524288;
        }
        int i8 = i2 & 128;
        if (i8 != 0) {
            i3 |= 12582912;
            mAHyperionButtonIconConfiguration2 = mAHyperionButtonIconConfiguration;
        } else {
            mAHyperionButtonIconConfiguration2 = mAHyperionButtonIconConfiguration;
            if ((i & 12582912) == 0) {
                i3 |= mVarA.P(mAHyperionButtonIconConfiguration2) ? 8388608 : 4194304;
            }
        }
        int i9 = i2 & 256;
        if (i9 != 0) {
            i3 |= 100663296;
        } else if ((i & 100663296) == 0) {
            i3 |= mVarA.x(j) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= ((i2 & 512) == 0 && mVarA.changed(g0Var)) ? 536870912 : 268435456;
        }
        if (mVarA.e((i3 & 306783379) != 306783378, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) == 0 || mVarA.p()) {
                androidx.compose.ui.e eVar4 = i5 != 0 ? androidx.compose.ui.e.a : eVar;
                if ((i2 & 16) != 0) {
                    mAHyperionButtonConfiguration4 = new MAHyperionButtonConfiguration(null, null, 0.0f, 7, null);
                    i3 &= -57345;
                } else {
                    mAHyperionButtonConfiguration4 = mAHyperionButtonConfiguration2;
                }
                int i10 = i3;
                String str4 = i7 != 0 ? null : str;
                MAHyperionButtonIconConfiguration mAHyperionButtonIconConfiguration6 = i8 != 0 ? null : mAHyperionButtonIconConfiguration2;
                long j4 = i9 != 0 ? 1000L : j;
                if ((i2 & 512) != 0) {
                    mVar3 = mVarA;
                    g0VarB = f0.a.b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVar3, f0.l << 15, 31);
                    i4 = i10 & (-1879048193);
                    str3 = str4;
                    mAHyperionButtonIconConfiguration4 = mAHyperionButtonIconConfiguration6;
                    j3 = j4;
                    eVar2 = eVar4;
                } else {
                    mVar3 = mVarA;
                    eVar2 = eVar4;
                    g0VarB = g0Var;
                    i4 = i10;
                    str3 = str4;
                    mAHyperionButtonIconConfiguration4 = mAHyperionButtonIconConfiguration6;
                    j3 = j4;
                }
            } else {
                mVarA.n();
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                }
                if ((i2 & 512) != 0) {
                    i3 &= -1879048193;
                }
                eVar2 = eVar;
                str3 = str;
                g0VarB = g0Var;
                mAHyperionButtonConfiguration4 = mAHyperionButtonConfiguration2;
                mVar3 = mVarA;
                mAHyperionButtonIconConfiguration4 = mAHyperionButtonIconConfiguration2;
                i4 = i3;
                j3 = j;
            }
            mVar3.H();
            if (w.P()) {
                w.Y(174226452, i4, -1, "com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonComposable (MAHyperionButtonComposable.kt:66)");
            }
            Object objN = mVar3.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = f0.l.a();
                mVar3.G(objN);
            }
            f0.m mVar4 = (f0.m) objN;
            v4 v4VarA = p.a(mVar4, mVar3, 6);
            Object objN2 = mVar3.N();
            if (objN2 == aVar.a()) {
                objN2 = j4.i(0L, (i4) null, 2, (Object) null);
                mVar3.G(objN2);
            }
            final b2 b2Var = (b2) objN2;
            boolean z2 = ((234881024 & i4) == 67108864) | ((i4 & 896) == 256);
            Object objN3 = mVar3.N();
            if (z2 || objN3 == aVar.a()) {
                objN3 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.n
                    public final Object invoke() {
                        return MAHyperionButtonComposableKt.MAHyperionButtonComposable$lambda$5$0(j3, function0, b2Var);
                    }
                };
                mVar3.G(objN3);
            }
            Function0 function1 = (Function0) objN3;
            if (str3 != null) {
                mVar3.s(2060739483);
                boolean z3 = (458752 & i4) == 131072;
                Object objN4 = mVar3.N();
                if (z3 || objN4 == aVar.a()) {
                    objN4 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.o
                        public final Object invoke(Object obj) {
                            return MAHyperionButtonComposableKt.MAHyperionButtonComposable$lambda$6$0(str3, (g0) obj);
                        }
                    };
                    mVar3.G(objN4);
                }
                androidx.compose.ui.e eVarF = u.f(eVar2, false, (Function1) objN4, 1, (Object) null);
                mVar3.q();
                eVar3 = eVarF;
            } else {
                mVar3.s(-72067108);
                mVar3.q();
                eVar3 = eVar2;
            }
            if (mAHyperionButtonType instanceof MAHyperionButtonType.OUTLINED) {
                mVar3.s(2060982523);
                int i11 = i4 >> 3;
                g0Var3 = g0VarB;
                int i12 = (i11 & 896) | 805309440 | (57344 & (i4 >> 15));
                mAHyperionButtonIconConfiguration5 = mAHyperionButtonIconConfiguration4;
                n1.m mVar5 = mVar3;
                j0.g(function1, eVar3, z, mVar4, g0Var3, mAHyperionButtonConfiguration4.getShape(), new t(mAHyperionButtonConfiguration4.m229getStrokeWidthD9Ej5fM(), new y1(getStrokeColor(mAHyperionButtonType, MAHyperionButtonComposable$lambda$1(v4VarA), z, mVar3, i11 & 910), (DefaultConstructorMarker) null), (DefaultConstructorMarker) null), getButtonColors(mAHyperionButtonType, MAHyperionButtonComposable$lambda$1(v4VarA), mVar3, i11 & 14), mAHyperionButtonConfiguration4.getContentPadding(), v.e(1994446433, true, new Function3() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.b
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MAHyperionButtonComposableKt.MAHyperionButtonComposable$lambda$7(mAHyperionButtonIconConfiguration4, mAHyperionButtonTextContentConfiguration, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVar3, 54), mVar5, i12, 0);
                mVar2 = mVar5;
                mVar2.q();
                eVar = eVar2;
            } else {
                mAHyperionButtonIconConfiguration5 = mAHyperionButtonIconConfiguration4;
                mVar3.s(2061753059);
                int i13 = i4 >> 3;
                eVar = eVar2;
                int i14 = (i13 & 896) | 805309440 | (57344 & (i4 >> 15));
                g0Var3 = g0VarB;
                n1.m mVar6 = mVar3;
                j0.c(function1, eVar3, z, mVar4, g0Var3, mAHyperionButtonConfiguration4.getShape(), new t(mAHyperionButtonConfiguration4.m229getStrokeWidthD9Ej5fM(), new y1(getStrokeColor(mAHyperionButtonType, MAHyperionButtonComposable$lambda$1(v4VarA), z, mVar3, i13 & 910), (DefaultConstructorMarker) null), (DefaultConstructorMarker) null), getButtonColors(mAHyperionButtonType, MAHyperionButtonComposable$lambda$1(v4VarA), mVar3, i13 & 14), mAHyperionButtonConfiguration4.getContentPadding(), v.e(1872617640, true, new Function3() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MAHyperionButtonComposableKt.MAHyperionButtonComposable$lambda$8(mAHyperionButtonIconConfiguration5, mAHyperionButtonTextContentConfiguration, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVar3, 54), mVar6, i14, 0);
                mVar2 = mVar6;
                mVar2.q();
            }
            if (w.P()) {
                w.X();
            }
            g0Var2 = g0Var3;
            mAHyperionButtonConfiguration3 = mAHyperionButtonConfiguration4;
            str2 = str3;
            j2 = j3;
            mAHyperionButtonIconConfiguration3 = mAHyperionButtonIconConfiguration5;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            str2 = str;
            j2 = j;
            mAHyperionButtonConfiguration3 = mAHyperionButtonConfiguration2;
            mAHyperionButtonIconConfiguration3 = mAHyperionButtonIconConfiguration2;
            g0Var2 = g0Var;
        }
        final androidx.compose.ui.e eVar5 = eVar;
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.d
                public final Object invoke(Object obj, Object obj2) {
                    return MAHyperionButtonComposableKt.MAHyperionButtonComposable$lambda$9(eVar5, mAHyperionButtonType, function0, z, mAHyperionButtonConfiguration3, str2, mAHyperionButtonTextContentConfiguration, mAHyperionButtonIconConfiguration3, j2, g0Var2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean MAHyperionButtonComposable$lambda$1(v4<Boolean> v4Var) {
        return ((Boolean) v4Var.getValue()).booleanValue();
    }

    private static final long MAHyperionButtonComposable$lambda$3(b2<Long> b2Var) {
        return ((Number) b2Var.getValue()).longValue();
    }

    private static final void MAHyperionButtonComposable$lambda$4(b2<Long> b2Var, long j) {
        b2Var.setValue(Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAHyperionButtonComposable$lambda$5$0(long j, Function0 function0, b2 b2Var) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - MAHyperionButtonComposable$lambda$3(b2Var) >= j) {
            MAHyperionButtonComposable$lambda$4(b2Var, jCurrentTimeMillis);
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAHyperionButtonComposable$lambda$6$0(String str, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MAHyperionButtonComposable$lambda$7(MAHyperionButtonIconConfiguration mAHyperionButtonIconConfiguration, MAHyperionButtonTextContentConfiguration mAHyperionButtonTextContentConfiguration, f3 f3Var, n1.m mVar, int i) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(f3Var, "$this$OutlinedButton");
        if ((i & 6) == 0) {
            i |= mVar.changed(f3Var) ? 4 : 2;
        }
        if (mVar.e((i & 19) != 18, i & 1)) {
            if (w.P()) {
                w.Y(1994446433, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonComposable.<anonymous> (MAHyperionButtonComposable.kt:101)");
            }
            ButtonIcon(f3Var, mAHyperionButtonIconConfiguration, mVar, i & 14);
            ButtonText(mAHyperionButtonTextContentConfiguration, mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MAHyperionButtonComposable$lambda$8(MAHyperionButtonIconConfiguration mAHyperionButtonIconConfiguration, MAHyperionButtonTextContentConfiguration mAHyperionButtonTextContentConfiguration, f3 f3Var, n1.m mVar, int i) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(f3Var, "$this$Button");
        if ((i & 6) == 0) {
            i |= mVar.changed(f3Var) ? 4 : 2;
        }
        if (mVar.e((i & 19) != 18, i & 1)) {
            if (w.P()) {
                w.Y(1872617640, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonComposable.<anonymous> (MAHyperionButtonComposable.kt:121)");
            }
            ButtonIcon(f3Var, mAHyperionButtonIconConfiguration, mVar, i & 14);
            ButtonText(mAHyperionButtonTextContentConfiguration, mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAHyperionButtonComposable$lambda$9(androidx.compose.ui.e eVar, MAHyperionButtonType mAHyperionButtonType, Function0 function0, boolean z, MAHyperionButtonConfiguration mAHyperionButtonConfiguration, String str, MAHyperionButtonTextContentConfiguration mAHyperionButtonTextContentConfiguration, MAHyperionButtonIconConfiguration mAHyperionButtonIconConfiguration, long j, c1.g0 g0Var, int i, int i2, n1.m mVar, int i3) {
        MAHyperionButtonComposable(eVar, mAHyperionButtonType, function0, z, mAHyperionButtonConfiguration, str, mAHyperionButtonTextContentConfiguration, mAHyperionButtonIconConfiguration, j, g0Var, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final MAHyperionButtonColors getButtonColors(MAHyperionButtonType mAHyperionButtonType, boolean z, n1.m mVar, int i) {
        if (w.P()) {
            w.Y(778446229, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.button.getButtonColors (MAHyperionButtonComposable.kt:271)");
        }
        MAHyperionColorSelectionStates backgroundColorStates = mAHyperionButtonType.getBackgroundColorStates();
        MAHyperionColorSelectionStates contentColorStates = mAHyperionButtonType.getContentColorStates();
        MAHyperionButtonColors mAHyperionButtonColors = new MAHyperionButtonColors(z ? backgroundColorStates.m241getPressed0d7_KjU() : backgroundColorStates.m240getEnabled0d7_KjU(), z ? contentColorStates.m241getPressed0d7_KjU() : contentColorStates.m240getEnabled0d7_KjU(), backgroundColorStates.m239getDisabled0d7_KjU(), contentColorStates.m239getDisabled0d7_KjU(), null);
        if (w.P()) {
            w.X();
        }
        return mAHyperionButtonColors;
    }

    private static final long getStrokeColor(MAHyperionButtonType mAHyperionButtonType, boolean z, boolean z2, n1.m mVar, int i) {
        long jM240getEnabled0d7_KjU;
        if (w.P()) {
            w.Y(140528135, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.button.getStrokeColor (MAHyperionButtonComposable.kt:155)");
        }
        MAHyperionColorSelectionStates strokeColorStates = mAHyperionButtonType.getStrokeColorStates();
        if (z) {
            jM240getEnabled0d7_KjU = strokeColorStates.m241getPressed0d7_KjU();
        } else {
            jM240getEnabled0d7_KjU = z2 ? strokeColorStates.m240getEnabled0d7_KjU() : strokeColorStates.m239getDisabled0d7_KjU();
        }
        if (w.P()) {
            w.X();
        }
        return jM240getEnabled0d7_KjU;
    }

    public static final void previewButton(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-317425239);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(-317425239, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.button.previewButton (MAHyperionButtonComposable.kt:324)");
            }
            androidx.compose.ui.e eVarN = p2.n(androidx.compose.ui.e.a, x3.h.h(8));
            x2.d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.r(x3.h.h(16)), b2.e.a.k(), mVarA, 6);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarN);
            z2.g.a aVar = z2.g.k0;
            Function0 function0A = aVar.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            MAHyperionButtonType.PRIMARY primary = MAHyperionButtonType.PRIMARY.INSTANCE;
            Object objN = mVarA.N();
            n1.m.a aVar2 = n1.m.a;
            if (objN == aVar2.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.a
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN);
            }
            MAHyperionButtonComposable(null, primary, (Function0) objN, true, null, null, new MAHyperionButtonTextContentConfiguration("Primary Button Enabled", null, 0, null, 14, null), null, 0L, null, mVarA, 3504, 945);
            Object objN2 = mVarA.N();
            if (objN2 == aVar2.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.g
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN2);
            }
            MAHyperionButtonComposable(null, primary, (Function0) objN2, false, null, null, new MAHyperionButtonTextContentConfiguration("Primary Button Disabled", null, 0, null, 14, null), null, 0L, null, mVarA, 3504, 945);
            MAHyperionButtonType.SECONDARY secondary = MAHyperionButtonType.SECONDARY.INSTANCE;
            Object objN3 = mVarA.N();
            if (objN3 == aVar2.a()) {
                objN3 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.h
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN3);
            }
            float f = 0;
            MAHyperionButtonComposable(null, secondary, (Function0) objN3, true, null, null, new MAHyperionButtonTextContentConfiguration("Secondary Button Enabled", null, 0, null, 14, null), null, 0L, f0.a.b(x3.h.h(f), x3.h.h(f), x3.h.h(f), x3.h.h(f), x3.h.h(f), mVarA, (f0.l << 15) | 28086, 0), mVarA, 3504, 433);
            Object objN4 = mVarA.N();
            if (objN4 == aVar2.a()) {
                objN4 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.i
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN4);
            }
            MAHyperionButtonComposable(null, secondary, (Function0) objN4, false, null, null, new MAHyperionButtonTextContentConfiguration("Secondary Button Disabled", null, 0, null, 14, null), null, 0L, null, mVarA, 3504, 945);
            MAHyperionButtonType.TERTIARY tertiary = MAHyperionButtonType.TERTIARY.INSTANCE;
            Object objN5 = mVarA.N();
            if (objN5 == aVar2.a()) {
                objN5 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.j
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN5);
            }
            MAHyperionButtonComposable(null, tertiary, (Function0) objN5, true, null, null, new MAHyperionButtonTextContentConfiguration("Tertiary Button Enabled", null, 0, null, 14, null), null, 0L, null, mVarA, 3504, 945);
            Object objN6 = mVarA.N();
            if (objN6 == aVar2.a()) {
                objN6 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.k
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN6);
            }
            MAHyperionButtonComposable(null, tertiary, (Function0) objN6, false, null, null, new MAHyperionButtonTextContentConfiguration("Tertiary Button Disabled", null, 0, null, 14, null), null, 0L, null, mVarA, 3504, 945);
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.button.l
                public final Object invoke(Object obj, Object obj2) {
                    return MAHyperionButtonComposableKt.previewButton$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit previewButton$lambda$1(int i, n1.m mVar, int i2) {
        previewButton(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
