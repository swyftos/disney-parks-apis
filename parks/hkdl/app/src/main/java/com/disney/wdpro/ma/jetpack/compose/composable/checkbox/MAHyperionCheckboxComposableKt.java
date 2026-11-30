package com.disney.wdpro.ma.jetpack.compose.composable.checkbox;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.x1;
import b1.y5;
import com.disney.wdpro.ma.jetpack.compose.composable.MAPeptasiaComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.checkbox.MAHyperionCheckboxComposableKt;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.google.ar.core.ImageMetadata;
import d3.j;
import e0.m;
import f3.a;
import f3.b;
import g3.z2;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import k3.l;
import k3.y;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r3.k;
import u2.d0;
import u3.w;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aA\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\b\u0010\t\u001a1\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\fH\u0007¢\u0006\u0004\b\b\u0010\u000e\u001a9\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u000f2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0014\u0010\u0013\u001a\u001f\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u000f\u0010\u001c\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "checked", "Lkotlin/Function1;", "", "onCheckedChange", "enabled", "MAHyperionCheckboxComposable", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/Composer;II)V", "Lcom/disney/wdpro/ma/jetpack/compose/composable/checkbox/MACheckboxState;", "state", "Lkotlin/Function0;", "onClick", "(Landroidx/compose/ui/Modifier;Lcom/disney/wdpro/ma/jetpack/compose/composable/checkbox/MACheckboxState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Lf3/a;", "MAHyperionTriStateCheckboxComposable", "(Landroidx/compose/ui/Modifier;Lf3/a;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)V", "EnabledCheckbox", "(Landroidx/compose/ui/Modifier;Lf3/a;Landroidx/compose/runtime/Composer;I)V", "DisabledCheckbox", "HyperionCheckbox", "(Landroidx/compose/ui/Modifier;Lcom/disney/wdpro/ma/jetpack/compose/composable/checkbox/MACheckboxState;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/graphics/i0;", "fillColor", "PeptasiaBackground-ek8zF_U", "(JLandroidx/compose/runtime/Composer;I)V", "PeptasiaBackground", "PreviewMAHyperionCheckboxComposable", "(Landroidx/compose/runtime/Composer;I)V", "ma-jetpack-compose_release"}, k = ImageMetadata.COLOR_CORRECTION_GAINS, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAHyperionCheckboxComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAHyperionCheckboxComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/checkbox/MAHyperionCheckboxComposableKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,225:1\n1#2:226\n1282#3,6:227\n1282#3,6:314\n1282#3,6:322\n1282#3,6:334\n1282#3,6:342\n70#4:233\n68#4,8:234\n77#4:272\n80#5,6:242\n87#5,3:257\n90#5,2:266\n94#5:271\n80#5,6:286\n87#5,3:301\n90#5,2:310\n94#5:350\n391#6,9:248\n400#6,3:268\n391#6,9:292\n400#6:312\n401#6,2:348\n4360#7,6:260\n4360#7,6:304\n113#8:273\n113#8:274\n113#8:313\n113#8:320\n113#8:321\n113#8:328\n113#8:329\n113#8:330\n113#8:331\n113#8:332\n113#8:333\n113#8:340\n113#8:341\n87#9:275\n83#9,10:276\n94#9:351\n*S KotlinDebug\n*F\n+ 1 MAHyperionCheckboxComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/checkbox/MAHyperionCheckboxComposableKt\n*L\n72#1:227,6\n185#1:314,6\n192#1:322,6\n213#1:334,6\n221#1:342,6\n150#1:233\n150#1:234,8\n150#1:272\n150#1:242,6\n150#1:257,3\n150#1:266,2\n150#1:271\n178#1:286,6\n178#1:301,3\n178#1:310,2\n178#1:350\n150#1:248,9\n150#1:268,3\n178#1:292,9\n178#1:312\n178#1:348,2\n150#1:260,6\n178#1:304,6\n168#1:273\n170#1:274\n183#1:313\n187#1:320\n190#1:321\n194#1:328\n197#1:329\n201#1:330\n204#1:331\n208#1:332\n211#1:333\n216#1:340\n219#1:341\n178#1:275\n178#1:276,10\n178#1:351\n*E\n"})
public final class MAHyperionCheckboxComposableKt {

    @Metadata(k = ImageMetadata.COLOR_CORRECTION_ABERRATION_MODE, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.Off.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.On.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.Indeterminate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void DisabledCheckbox(final Modifier modifier, final a aVar, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        Composer composerD = composer.D(-947707756);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.z(aVar.ordinal()) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (d.P()) {
                d.Y(-947707756, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.checkbox.DisabledCheckbox (MAHyperionCheckboxComposable.kt:136)");
            }
            int i3 = WhenMappings.$EnumSwitchMapping$0[aVar.ordinal()];
            if (i3 == 1) {
                composerD.v(-214082613);
                HyperionCheckbox(modifier, MACheckboxState.Disabled, composerD, (i2 & 14) | 48);
                composerD.t();
            } else if (i3 == 2) {
                composerD.v(-214079853);
                HyperionCheckbox(modifier, MACheckboxState.SelectedDisabled, composerD, (i2 & 14) | 48);
                composerD.t();
            } else {
                if (i3 != 3) {
                    composerD.v(-214083842);
                    composerD.t();
                    throw new NoWhenBranchMatchedException();
                }
                composerD.v(-214076501);
                HyperionCheckbox(modifier, MACheckboxState.Disabled, composerD, (i2 & 14) | 48);
                composerD.t();
            }
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ex.h
                public final Object invoke(Object obj, Object obj2) {
                    return MAHyperionCheckboxComposableKt.DisabledCheckbox$lambda$0(modifier, aVar, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit DisabledCheckbox$lambda$0(Modifier modifier, a aVar, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        DisabledCheckbox(modifier, aVar, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void EnabledCheckbox(final Modifier modifier, final a aVar, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        Composer composerD = composer.D(-93200693);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.z(aVar.ordinal()) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (d.P()) {
                d.Y(-93200693, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.checkbox.EnabledCheckbox (MAHyperionCheckboxComposable.kt:123)");
            }
            int i3 = WhenMappings.$EnumSwitchMapping$0[aVar.ordinal()];
            if (i3 == 1) {
                composerD.v(628451361);
                HyperionCheckbox(modifier, MACheckboxState.Default, composerD, (i2 & 14) | 48);
                composerD.t();
            } else if (i3 == 2) {
                composerD.v(628454082);
                HyperionCheckbox(modifier, MACheckboxState.Selected, composerD, (i2 & 14) | 48);
                composerD.t();
            } else {
                if (i3 != 3) {
                    composerD.v(628450129);
                    composerD.t();
                    throw new NoWhenBranchMatchedException();
                }
                composerD.v(628457191);
                HyperionCheckbox(modifier, MACheckboxState.Indeterminate, composerD, (i2 & 14) | 48);
                composerD.t();
            }
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ex.f
                public final Object invoke(Object obj, Object obj2) {
                    return MAHyperionCheckboxComposableKt.EnabledCheckbox$lambda$0(modifier, aVar, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit EnabledCheckbox$lambda$0(Modifier modifier, a aVar, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        EnabledCheckbox(modifier, aVar, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void HyperionCheckbox(final Modifier modifier, final MACheckboxState mACheckboxState, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(1597020843);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.z(mACheckboxState.ordinal()) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (d.P()) {
                d.Y(1597020843, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.checkbox.HyperionCheckbox (MAHyperionCheckboxComposable.kt:148)");
            }
            d0 d0VarI = p.i(e.a.e(), false);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifier);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarI, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            v vVar = v.a;
            m50PeptasiaBackgroundek8zF_U(mACheckboxState.getFillColor(), composerD, 0);
            MAPeptasiaComposableKt.MAPeptasiaComposable(g3.f(Modifier.a, 0.0f, 1, (Object) null), mACheckboxState.getPeptasiaText(), new MAColorType.MAIntColor(k0.k(mACheckboxState.getIconColor())), 0.0f, null, null, composerD, 3078, 48);
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ex.g
                public final Object invoke(Object obj, Object obj2) {
                    return MAHyperionCheckboxComposableKt.HyperionCheckbox$lambda$1(modifier, mACheckboxState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HyperionCheckbox$lambda$1(Modifier modifier, MACheckboxState mACheckboxState, int i, Composer composer, int i2) {
        HyperionCheckbox(modifier, mACheckboxState, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:40:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0082  */
    /* JADX WARN: Code duplicated, block: B:54:0x008e  */
    /* JADX WARN: Code duplicated, block: B:56:0x009a  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00db  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    public static final void MAHyperionCheckboxComposable(Modifier modifier, final boolean z, final Function1<? super Boolean, Unit> function1, boolean z2, Composer composer, final int i, final int i2) throws NoWhenBranchMatchedException {
        int i3;
        boolean z3;
        boolean z4;
        final Modifier modifier2;
        final boolean z5;
        d3 d3VarF;
        boolean z6;
        boolean zChanged;
        Object objO;
        Function0 function0;
        Composer composerD = composer.D(-135816287);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.w(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(function1) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                z3 = z2;
                i3 |= composerD.w(z3) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (composerD.g(z4, i3 & 1)) {
                if (i4 != 0) {
                    modifier = Modifier.a;
                }
                if (i5 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
                if (d.P()) {
                    d.Y(-135816287, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.checkbox.MAHyperionCheckboxComposable (MAHyperionCheckboxComposable.kt:67)");
                }
                a aVarA = b.a(z);
                if (function1 == null) {
                    composerD.v(-243499960);
                    composerD.t();
                    function0 = null;
                } else {
                    composerD.v(-243499959);
                    zChanged = composerD.changed(function1) | ((i3 & 112) == 32);
                    objO = composerD.O();
                    if (zChanged || objO == Composer.a.a()) {
                        objO = new Function0() { // from class: ex.a
                            public final Object invoke() {
                                return MAHyperionCheckboxComposableKt.MAHyperionCheckboxComposable$lambda$0$0$0(function1, z);
                            }
                        };
                        composerD.I(objO);
                    }
                    function0 = (Function0) objO;
                    composerD.t();
                }
                Modifier modifier3 = modifier;
                MAHyperionTriStateCheckboxComposable(modifier3, aVarA, function0, z6, composerD, i3 & 7182, 0);
                if (d.P()) {
                    d.X();
                }
                modifier2 = modifier3;
                z5 = z6;
            } else {
                composerD.r();
                modifier2 = modifier;
                z5 = z3;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: ex.e
                    public final Object invoke(Object obj, Object obj2) {
                        return MAHyperionCheckboxComposableKt.MAHyperionCheckboxComposable$lambda$1(modifier2, z, function1, z5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z3 = z2;
        if ((i3 & 1171) != 1170) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (composerD.g(z4, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.a;
            }
            if (i5 != 0) {
                z6 = true;
            } else {
                z6 = z3;
            }
            if (d.P()) {
                d.Y(-135816287, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.checkbox.MAHyperionCheckboxComposable (MAHyperionCheckboxComposable.kt:67)");
            }
            a aVarA2 = b.a(z);
            if (function1 == null) {
                composerD.v(-243499960);
                composerD.t();
                function0 = null;
            } else {
                composerD.v(-243499959);
                zChanged = composerD.changed(function1) | ((i3 & 112) == 32);
                objO = composerD.O();
                if (zChanged) {
                    objO = new Function0() { // from class: ex.a
                        public final Object invoke() {
                            return MAHyperionCheckboxComposableKt.MAHyperionCheckboxComposable$lambda$0$0$0(function1, z);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function0() { // from class: ex.a
                        public final Object invoke() {
                            return MAHyperionCheckboxComposableKt.MAHyperionCheckboxComposable$lambda$0$0$0(function1, z);
                        }
                    };
                    composerD.I(objO);
                }
                function0 = (Function0) objO;
                composerD.t();
            }
            Modifier modifier4 = modifier;
            MAHyperionTriStateCheckboxComposable(modifier4, aVarA2, function0, z6, composerD, i3 & 7182, 0);
            if (d.P()) {
                d.X();
            }
            modifier2 = modifier4;
            z5 = z6;
        } else {
            composerD.r();
            modifier2 = modifier;
            z5 = z3;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ex.e
                public final Object invoke(Object obj, Object obj2) {
                    return MAHyperionCheckboxComposableKt.MAHyperionCheckboxComposable$lambda$1(modifier2, z, function1, z5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAHyperionCheckboxComposable$lambda$0$0$0(Function1 function1, boolean z) {
        function1.invoke(Boolean.valueOf(!z));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MAHyperionCheckboxComposable$lambda$1(Modifier modifier, boolean z, Function1 function1, boolean z2, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        MAHyperionCheckboxComposable(modifier, z, function1, z2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAHyperionCheckboxComposable$lambda$2(Modifier modifier, MACheckboxState mACheckboxState, Function0 function0, int i, int i2, Composer composer, int i3) {
        MAHyperionCheckboxComposable(modifier, mACheckboxState, function0, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void MAHyperionTriStateCheckboxComposable(Modifier modifier, final a aVar, final Function0<Unit> function0, final boolean z, Composer composer, final int i, final int i2) throws NoWhenBranchMatchedException {
        int i3;
        Modifier modifier2;
        Intrinsics.checkNotNullParameter(aVar, "state");
        Composer composerD = composer.D(868323381);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.z(aVar.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.w(z) ? 2048 : 1024;
        }
        int i5 = i3;
        if (composerD.g((i5 & 1171) != 1170, i5 & 1)) {
            modifier2 = i4 != 0 ? Modifier.a : modifier;
            if (d.P()) {
                d.Y(868323381, i5, -1, "com.disney.wdpro.ma.jetpack.compose.composable.checkbox.MAHyperionTriStateCheckboxComposable (MAHyperionCheckboxComposable.kt:105)");
            }
            if (!z || function0 == null) {
                composerD.v(-365847898);
                DisabledCheckbox(modifier2, aVar, composerD, i5 & 126);
                composerD.t();
            } else {
                composerD.v(-365982934);
                EnabledCheckbox(z.j(modifier2, false, (String) null, (j) null, (m) null, function0, 15, (Object) null), aVar, composerD, i5 & 112);
                composerD.t();
            }
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
            modifier2 = modifier;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            final Modifier modifier3 = modifier2;
            d3VarF.a(new Function2() { // from class: ex.j
                public final Object invoke(Object obj, Object obj2) {
                    return MAHyperionCheckboxComposableKt.MAHyperionTriStateCheckboxComposable$lambda$0(modifier3, aVar, function0, z, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MAHyperionTriStateCheckboxComposable$lambda$0(Modifier modifier, a aVar, Function0 function0, boolean z, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        MAHyperionTriStateCheckboxComposable(modifier, aVar, function0, z, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: PeptasiaBackground-ek8zF_U, reason: not valid java name */
    private static final void m50PeptasiaBackgroundek8zF_U(long j, Composer composer, final int i) {
        int i2;
        final long j2;
        Composer composerD = composer.D(1967228677);
        if ((i & 6) == 0) {
            i2 = (composerD.A(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (d.P()) {
                d.Y(1967228677, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.checkbox.PeptasiaBackground (MAHyperionCheckboxComposable.kt:164)");
            }
            float f = 1;
            j2 = j;
            p.b(h.d(c2.e.a(g3.f(o2.q(Modifier.a, u3.h.h(f), u3.h.h(f), u3.h.h(f), u3.h.h(0)), 0.0f, 1, (Object) null), n0.h.d(u3.h.h(2))), j2, (x1) null, 2, (Object) null), composerD, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            j2 = j;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ex.i
                public final Object invoke(Object obj, Object obj2) {
                    return MAHyperionCheckboxComposableKt.PeptasiaBackground_ek8zF_U$lambda$0(j2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PeptasiaBackground_ek8zF_U$lambda$0(long j, int i, Composer composer, int i2) {
        m50PeptasiaBackgroundek8zF_U(j, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void PreviewMAHyperionCheckboxComposable(Composer composer, final int i) throws NoWhenBranchMatchedException {
        Composer composer2;
        Composer composerD = composer.D(115304281);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(115304281, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.checkbox.PreviewMAHyperionCheckboxComposable (MAHyperionCheckboxComposable.kt:176)");
            }
            e.b bVarG = e.a.g();
            Modifier.a aVar = Modifier.a;
            d0 d0VarA = b0.a(i.a.k(), bVarG, composerD, 48);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, aVar);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            f0 f0Var = f0.a;
            long jF = w.f(5);
            i0.a aVar3 = i0.b;
            y5.l("Small Checkbox", (Modifier) null, aVar3.j(), jF, (y) null, (k3.d0) null, (l) null, 0L, (k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 3462, 0, 131058);
            float f = 20;
            Modifier modifierR = g3.r(aVar, u3.h.h(f));
            Object objO = composerD.O();
            Composer.a aVar4 = Composer.a;
            if (objO == aVar4.a()) {
                objO = new Function1() { // from class: ex.l
                    public final Object invoke(Object obj) {
                        return MAHyperionCheckboxComposableKt.PreviewMAHyperionCheckboxComposable$lambda$0$0$0(((Boolean) obj).booleanValue());
                    }
                };
                composerD.I(objO);
            }
            MAHyperionCheckboxComposable(modifierR, true, (Function1) objO, false, composerD, 438, 8);
            float f2 = 6;
            j3.a(g3.r(aVar, u3.h.h(f2)), composerD, 6);
            y5.l("Large Checkbox", (Modifier) null, aVar3.j(), w.f(5), (y) null, (k3.d0) null, (l) null, 0L, (k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 3462, 0, 131058);
            float f3 = 30;
            Modifier modifierR2 = g3.r(aVar, u3.h.h(f3));
            Object objO2 = composerD.O();
            if (objO2 == aVar4.a()) {
                objO2 = new Function1() { // from class: ex.m
                    public final Object invoke(Object obj) {
                        return MAHyperionCheckboxComposableKt.PreviewMAHyperionCheckboxComposable$lambda$0$1$0(((Boolean) obj).booleanValue());
                    }
                };
                composerD.I(objO2);
            }
            MAHyperionCheckboxComposable(modifierR2, true, (Function1) objO2, false, composerD, 438, 8);
            j3.a(g3.r(aVar, u3.h.h(f2)), composerD, 6);
            y5.l("Small Checkbox using MACheckboxState", (Modifier) null, aVar3.j(), w.f(5), (y) null, (k3.d0) null, (l) null, 0L, (k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 3462, 0, 131058);
            Modifier modifierR3 = g3.r(aVar, u3.h.h(f));
            MACheckboxState mACheckboxState = MACheckboxState.SelectedDisabled;
            MAHyperionCheckboxComposable(modifierR3, mACheckboxState, null, composerD, 438, 0);
            j3.a(g3.r(aVar, u3.h.h(f2)), composerD, 6);
            y5.l("Large Checkbox using MACheckboxState", (Modifier) null, aVar3.j(), w.f(5), (y) null, (k3.d0) null, (l) null, 0L, (k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 3462, 0, 131058);
            MAHyperionCheckboxComposable(g3.r(aVar, u3.h.h(f3)), mACheckboxState, null, composerD, 438, 0);
            j3.a(g3.r(aVar, u3.h.h(f2)), composerD, 6);
            y5.l("Small Checkbox TriState", (Modifier) null, aVar3.j(), w.f(5), (y) null, (k3.d0) null, (l) null, 0L, (k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 3462, 0, 131058);
            Modifier modifierR4 = g3.r(aVar, u3.h.h(f));
            a aVar5 = a.Indeterminate;
            Object objO3 = composerD.O();
            if (objO3 == aVar4.a()) {
                objO3 = new Function0() { // from class: ex.b
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerD.I(objO3);
            }
            MAHyperionTriStateCheckboxComposable(modifierR4, aVar5, (Function0) objO3, true, composerD, 3510, 0);
            j3.a(g3.r(aVar, u3.h.h(f2)), composerD, 6);
            y5.l("Large Checkbox TriState", (Modifier) null, aVar3.j(), w.f(5), (y) null, (k3.d0) null, (l) null, 0L, (k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 3462, 0, 131058);
            Modifier modifierR5 = g3.r(aVar, u3.h.h(f3));
            Object objO4 = composerD.O();
            if (objO4 == aVar4.a()) {
                objO4 = new Function0() { // from class: ex.c
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerD.I(objO4);
            }
            MAHyperionTriStateCheckboxComposable(modifierR5, aVar5, (Function0) objO4, true, composerD, 3510, 0);
            composer2 = composerD;
            composer2.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ex.d
                public final Object invoke(Object obj, Object obj2) {
                    return MAHyperionCheckboxComposableKt.PreviewMAHyperionCheckboxComposable$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewMAHyperionCheckboxComposable$lambda$0$0$0(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewMAHyperionCheckboxComposable$lambda$0$1$0(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit PreviewMAHyperionCheckboxComposable$lambda$1(int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        PreviewMAHyperionCheckboxComposable(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MAHyperionCheckboxComposable(Modifier modifier, final MACheckboxState mACheckboxState, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(mACheckboxState, "state");
        Composer composerD = composer.D(921259350);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.z(mACheckboxState.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(function0) ? 256 : 128;
        }
        if (composerD.g((i3 & 147) != 146, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.a;
            }
            Modifier modifier2 = modifier;
            if (d.P()) {
                d.Y(921259350, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.checkbox.MAHyperionCheckboxComposable (MAHyperionCheckboxComposable.kt:87)");
            }
            HyperionCheckbox(function0 != null ? z.j(modifier2, false, (String) null, (j) null, (m) null, function0, 15, (Object) null) : modifier2, mACheckboxState, composerD, i3 & 112);
            if (d.P()) {
                d.X();
            }
            modifier = modifier2;
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            final Modifier modifier3 = modifier;
            d3VarF.a(new Function2() { // from class: ex.k
                public final Object invoke(Object obj, Object obj2) {
                    return MAHyperionCheckboxComposableKt.MAHyperionCheckboxComposable$lambda$2(modifier3, mACheckboxState, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
