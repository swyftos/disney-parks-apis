package com.disney.wdpro.ma.jetpack.compose.composable.checkbox;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.z;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.composable.MAPeptasiaComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.checkbox.MAHyperionCheckboxComposableKt;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import g3.j;
import i3.a;
import i3.b;
import j3.g3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import n3.e0;
import okhttp3.internal.url._UrlKt;
import okhttp3.internal.ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aA\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\b\u0010\t\u001a1\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\fH\u0007¢\u0006\u0004\b\b\u0010\u000e\u001a9\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u000f2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0014\u0010\u0013\u001a\u001f\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u000f\u0010\u001c\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/e;", "modifier", _UrlKt.FRAGMENT_ENCODE_SET, "checked", "Lkotlin/Function1;", _UrlKt.FRAGMENT_ENCODE_SET, "onCheckedChange", "enabled", "MAHyperionCheckboxComposable", "(Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function1;ZLn1/m;II)V", "Lcom/disney/wdpro/ma/jetpack/compose/composable/checkbox/MACheckboxState;", "state", "Lkotlin/Function0;", "onClick", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/jetpack/compose/composable/checkbox/MACheckboxState;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "Li3/a;", "MAHyperionTriStateCheckboxComposable", "(Landroidx/compose/ui/e;Li3/a;Lkotlin/jvm/functions/Function0;ZLn1/m;II)V", "EnabledCheckbox", "(Landroidx/compose/ui/e;Li3/a;Ln1/m;I)V", "DisabledCheckbox", "HyperionCheckbox", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/jetpack/compose/composable/checkbox/MACheckboxState;Ln1/m;I)V", "Landroidx/compose/ui/graphics/i0;", "fillColor", "PeptasiaBackground-ek8zF_U", "(JLn1/m;I)V", "PeptasiaBackground", "PreviewMAHyperionCheckboxComposable", "(Ln1/m;I)V", "ma-jetpack-compose_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAHyperionCheckboxComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAHyperionCheckboxComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/checkbox/MAHyperionCheckboxComposableKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,225:1\n1#2:226\n1282#3,6:227\n1282#3,6:314\n1282#3,6:322\n1282#3,6:334\n1282#3,6:342\n70#4:233\n68#4,8:234\n77#4:272\n80#5,6:242\n87#5,3:257\n90#5,2:266\n94#5:271\n80#5,6:286\n87#5,3:301\n90#5,2:310\n94#5:350\n391#6,9:248\n400#6,3:268\n391#6,9:292\n400#6:312\n401#6,2:348\n4360#7,6:260\n4360#7,6:304\n113#8:273\n113#8:274\n113#8:313\n113#8:320\n113#8:321\n113#8:328\n113#8:329\n113#8:330\n113#8:331\n113#8:332\n113#8:333\n113#8:340\n113#8:341\n87#9:275\n83#9,10:276\n94#9:351\n*S KotlinDebug\n*F\n+ 1 MAHyperionCheckboxComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/checkbox/MAHyperionCheckboxComposableKt\n*L\n72#1:227,6\n185#1:314,6\n192#1:322,6\n213#1:334,6\n221#1:342,6\n150#1:233\n150#1:234,8\n150#1:272\n150#1:242,6\n150#1:257,3\n150#1:266,2\n150#1:271\n178#1:286,6\n178#1:301,3\n178#1:310,2\n178#1:350\n150#1:248,9\n150#1:268,3\n178#1:292,9\n178#1:312\n178#1:348,2\n150#1:260,6\n178#1:304,6\n168#1:273\n170#1:274\n183#1:313\n187#1:320\n190#1:321\n194#1:328\n197#1:329\n201#1:330\n204#1:331\n208#1:332\n211#1:333\n216#1:340\n219#1:341\n178#1:275\n178#1:276,10\n178#1:351\n*E\n"})
public final class MAHyperionCheckboxComposableKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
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
    private static final void DisabledCheckbox(final e eVar, final a aVar, m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        m mVarA = mVar.A(-947707756);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.w(aVar.ordinal()) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(-947707756, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.checkbox.DisabledCheckbox (MAHyperionCheckboxComposable.kt:136)");
            }
            int i3 = WhenMappings.$EnumSwitchMapping$0[aVar.ordinal()];
            if (i3 == 1) {
                mVarA.s(-214082613);
                HyperionCheckbox(eVar, MACheckboxState.Disabled, mVarA, (i2 & 14) | 48);
                mVarA.q();
            } else if (i3 == 2) {
                mVarA.s(-214079853);
                HyperionCheckbox(eVar, MACheckboxState.SelectedDisabled, mVarA, (i2 & 14) | 48);
                mVarA.q();
            } else {
                if (i3 != 3) {
                    mVarA.s(-214083842);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(-214076501);
                HyperionCheckbox(eVar, MACheckboxState.Disabled, mVarA, (i2 & 14) | 48);
                mVarA.q();
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: sz.h
                public final Object invoke(Object obj, Object obj2) {
                    return MAHyperionCheckboxComposableKt.DisabledCheckbox$lambda$0(eVar, aVar, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit DisabledCheckbox$lambda$0(e eVar, a aVar, int i, m mVar, int i2) throws NoWhenBranchMatchedException {
        DisabledCheckbox(eVar, aVar, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void EnabledCheckbox(final e eVar, final a aVar, m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        m mVarA = mVar.A(-93200693);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.w(aVar.ordinal()) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(-93200693, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.checkbox.EnabledCheckbox (MAHyperionCheckboxComposable.kt:123)");
            }
            int i3 = WhenMappings.$EnumSwitchMapping$0[aVar.ordinal()];
            if (i3 == 1) {
                mVarA.s(628451361);
                HyperionCheckbox(eVar, MACheckboxState.Default, mVarA, (i2 & 14) | 48);
                mVarA.q();
            } else if (i3 == 2) {
                mVarA.s(628454082);
                HyperionCheckbox(eVar, MACheckboxState.Selected, mVarA, (i2 & 14) | 48);
                mVarA.q();
            } else {
                if (i3 != 3) {
                    mVarA.s(628450129);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(628457191);
                HyperionCheckbox(eVar, MACheckboxState.Indeterminate, mVarA, (i2 & 14) | 48);
                mVarA.q();
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: sz.f
                public final Object invoke(Object obj, Object obj2) {
                    return MAHyperionCheckboxComposableKt.EnabledCheckbox$lambda$0(eVar, aVar, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit EnabledCheckbox$lambda$0(e eVar, a aVar, int i, m mVar, int i2) throws NoWhenBranchMatchedException {
        EnabledCheckbox(eVar, aVar, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void HyperionCheckbox(final e eVar, final MACheckboxState mACheckboxState, m mVar, final int i) {
        int i2;
        m mVarA = mVar.A(1597020843);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.w(mACheckboxState.ordinal()) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(1597020843, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.checkbox.HyperionCheckbox (MAHyperionCheckboxComposable.kt:148)");
            }
            d0 d0VarI = q.i(b2.e.a.e(), false);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVar);
            g.a aVar = g.k0;
            Function0 function0A = aVar.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            m244PeptasiaBackgroundek8zF_U(mACheckboxState.getFillColor(), mVarA, 0);
            MAPeptasiaComposableKt.MAPeptasiaComposable(i3.f(e.a, 0.0f, 1, (Object) null), mACheckboxState.getPeptasiaText(), new MAColorType.MAIntColor(k0.j(mACheckboxState.getIconColor())), 0.0f, null, null, mVarA, 3078, 48);
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: sz.g
                public final Object invoke(Object obj, Object obj2) {
                    return MAHyperionCheckboxComposableKt.HyperionCheckbox$lambda$1(eVar, mACheckboxState, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HyperionCheckbox$lambda$1(e eVar, MACheckboxState mACheckboxState, int i, m mVar, int i2) {
        HyperionCheckbox(eVar, mACheckboxState, mVar, b3.a(i | 1));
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
    public static final void MAHyperionCheckboxComposable(@Nullable e eVar, final boolean z, @Nullable final Function1<? super Boolean, Unit> function1, boolean z2, @Nullable m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        int i3;
        boolean z3;
        boolean z4;
        final e eVar2;
        final boolean z5;
        w3 w3VarC;
        boolean z6;
        boolean zChanged;
        Object objN;
        Function0 function0;
        m mVarA = mVar.A(-135816287);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.t(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function1) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                z3 = z2;
                i3 |= mVarA.t(z3) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (mVarA.e(z4, i3 & 1)) {
                if (i4 != 0) {
                    eVar = e.a;
                }
                if (i5 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
                if (w.P()) {
                    w.Y(-135816287, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.checkbox.MAHyperionCheckboxComposable (MAHyperionCheckboxComposable.kt:67)");
                }
                a aVarA = b.a(z);
                if (function1 == null) {
                    mVarA.s(-243499960);
                    mVarA.q();
                    function0 = null;
                } else {
                    mVarA.s(-243499959);
                    zChanged = mVarA.changed(function1) | ((i3 & 112) == 32);
                    objN = mVarA.N();
                    if (zChanged || objN == m.a.a()) {
                        objN = new Function0() { // from class: sz.a
                            public final Object invoke() {
                                return MAHyperionCheckboxComposableKt.MAHyperionCheckboxComposable$lambda$0$0$0(function1, z);
                            }
                        };
                        mVarA.G(objN);
                    }
                    function0 = (Function0) objN;
                    mVarA.q();
                }
                e eVar3 = eVar;
                MAHyperionTriStateCheckboxComposable(eVar3, aVarA, function0, z6, mVarA, i3 & 7182, 0);
                if (w.P()) {
                    w.X();
                }
                eVar2 = eVar3;
                z5 = z6;
            } else {
                mVarA.n();
                eVar2 = eVar;
                z5 = z3;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: sz.e
                    public final Object invoke(Object obj, Object obj2) {
                        return MAHyperionCheckboxComposableKt.MAHyperionCheckboxComposable$lambda$1(eVar2, z, function1, z5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
        if (mVarA.e(z4, i3 & 1)) {
            if (i4 != 0) {
                eVar = e.a;
            }
            if (i5 != 0) {
                z6 = true;
            } else {
                z6 = z3;
            }
            if (w.P()) {
                w.Y(-135816287, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.checkbox.MAHyperionCheckboxComposable (MAHyperionCheckboxComposable.kt:67)");
            }
            a aVarA2 = b.a(z);
            if (function1 == null) {
                mVarA.s(-243499960);
                mVarA.q();
                function0 = null;
            } else {
                mVarA.s(-243499959);
                zChanged = mVarA.changed(function1) | ((i3 & 112) == 32);
                objN = mVarA.N();
                if (zChanged) {
                    objN = new Function0() { // from class: sz.a
                        public final Object invoke() {
                            return MAHyperionCheckboxComposableKt.MAHyperionCheckboxComposable$lambda$0$0$0(function1, z);
                        }
                    };
                    mVarA.G(objN);
                } else {
                    objN = new Function0() { // from class: sz.a
                        public final Object invoke() {
                            return MAHyperionCheckboxComposableKt.MAHyperionCheckboxComposable$lambda$0$0$0(function1, z);
                        }
                    };
                    mVarA.G(objN);
                }
                function0 = (Function0) objN;
                mVarA.q();
            }
            e eVar4 = eVar;
            MAHyperionTriStateCheckboxComposable(eVar4, aVarA2, function0, z6, mVarA, i3 & 7182, 0);
            if (w.P()) {
                w.X();
            }
            eVar2 = eVar4;
            z5 = z6;
        } else {
            mVarA.n();
            eVar2 = eVar;
            z5 = z3;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: sz.e
                public final Object invoke(Object obj, Object obj2) {
                    return MAHyperionCheckboxComposableKt.MAHyperionCheckboxComposable$lambda$1(eVar2, z, function1, z5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
    public static final Unit MAHyperionCheckboxComposable$lambda$1(e eVar, boolean z, Function1 function1, boolean z2, int i, int i2, m mVar, int i3) throws NoWhenBranchMatchedException {
        MAHyperionCheckboxComposable(eVar, z, function1, z2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAHyperionCheckboxComposable$lambda$2(e eVar, MACheckboxState mACheckboxState, Function0 function0, int i, int i2, m mVar, int i3) {
        MAHyperionCheckboxComposable(eVar, mACheckboxState, function0, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void MAHyperionTriStateCheckboxComposable(@Nullable e eVar, @NotNull final a aVar, @Nullable final Function0<Unit> function0, final boolean z, @Nullable m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        int i3;
        e eVar2;
        Intrinsics.checkNotNullParameter(aVar, "state");
        m mVarA = mVar.A(868323381);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.w(aVar.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.t(z) ? 2048 : 1024;
        }
        int i5 = i3;
        if (mVarA.e((i5 & 1171) != 1170, i5 & 1)) {
            eVar2 = i4 != 0 ? e.a : eVar;
            if (w.P()) {
                w.Y(868323381, i5, -1, "com.disney.wdpro.ma.jetpack.compose.composable.checkbox.MAHyperionTriStateCheckboxComposable (MAHyperionCheckboxComposable.kt:105)");
            }
            if (!z || function0 == null) {
                mVarA.s(-365847898);
                DisabledCheckbox(eVar2, aVar, mVarA, i5 & WebSocketProtocol.PAYLOAD_SHORT);
                mVarA.q();
            } else {
                mVarA.s(-365982934);
                EnabledCheckbox(z.j(eVar2, false, (String) null, (j) null, (f0.m) null, function0, 15, (Object) null), aVar, mVarA, i5 & 112);
                mVarA.q();
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
            eVar2 = eVar;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            final e eVar3 = eVar2;
            w3VarC.a(new Function2() { // from class: sz.j
                public final Object invoke(Object obj, Object obj2) {
                    return MAHyperionCheckboxComposableKt.MAHyperionTriStateCheckboxComposable$lambda$0(eVar3, aVar, function0, z, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MAHyperionTriStateCheckboxComposable$lambda$0(e eVar, a aVar, Function0 function0, boolean z, int i, int i2, m mVar, int i3) throws NoWhenBranchMatchedException {
        MAHyperionTriStateCheckboxComposable(eVar, aVar, function0, z, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: PeptasiaBackground-ek8zF_U, reason: not valid java name */
    private static final void m244PeptasiaBackgroundek8zF_U(long j, m mVar, final int i) {
        int i2;
        final long j2;
        m mVarA = mVar.A(1967228677);
        if ((i & 6) == 0) {
            i2 = (mVarA.x(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(1967228677, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.checkbox.PeptasiaBackground (MAHyperionCheckboxComposable.kt:164)");
            }
            float f = 1;
            j2 = j;
            q.b(androidx.compose.foundation.h.d(f2.e.a(i3.f(p2.q(e.a, x3.h.h(f), x3.h.h(f), x3.h.h(f), x3.h.h(0)), 0.0f, 1, (Object) null), o0.h.d(x3.h.h(2))), j2, (x1) null, 2, (Object) null), mVarA, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            j2 = j;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: sz.i
                public final Object invoke(Object obj, Object obj2) {
                    return MAHyperionCheckboxComposableKt.PeptasiaBackground_ek8zF_U$lambda$0(j2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PeptasiaBackground_ek8zF_U$lambda$0(long j, int i, m mVar, int i2) {
        m244PeptasiaBackgroundek8zF_U(j, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void PreviewMAHyperionCheckboxComposable(@Nullable m mVar, final int i) throws NoWhenBranchMatchedException {
        m mVar2;
        m mVarA = mVar.A(115304281);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(115304281, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.checkbox.PreviewMAHyperionCheckboxComposable (MAHyperionCheckboxComposable.kt:176)");
            }
            b2.e.b bVarG = b2.e.a.g();
            e.a aVar = e.a;
            d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.k(), bVarG, mVarA, 48);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, aVar);
            g.a aVar2 = g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            g0 g0Var = g0.a;
            long jI = x3.w.i(5);
            androidx.compose.ui.graphics.i0.a aVar3 = androidx.compose.ui.graphics.i0.b;
            oa.l("Small Checkbox", (e) null, aVar3.k(), jI, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA, 3462, 0, 131058);
            float f = 20;
            e eVarR = i3.r(aVar, x3.h.h(f));
            Object objN = mVarA.N();
            m.a aVar4 = m.a;
            if (objN == aVar4.a()) {
                objN = new Function1() { // from class: sz.l
                    public final Object invoke(Object obj) {
                        return MAHyperionCheckboxComposableKt.PreviewMAHyperionCheckboxComposable$lambda$0$0$0(((Boolean) obj).booleanValue());
                    }
                };
                mVarA.G(objN);
            }
            MAHyperionCheckboxComposable(eVarR, true, (Function1) objN, false, mVarA, 438, 8);
            float f2 = 6;
            l3.a(i3.r(aVar, x3.h.h(f2)), mVarA, 6);
            oa.l("Large Checkbox", (e) null, aVar3.k(), x3.w.i(5), (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA, 3462, 0, 131058);
            float f3 = 30;
            e eVarR2 = i3.r(aVar, x3.h.h(f3));
            Object objN2 = mVarA.N();
            if (objN2 == aVar4.a()) {
                objN2 = new Function1() { // from class: sz.m
                    public final Object invoke(Object obj) {
                        return MAHyperionCheckboxComposableKt.PreviewMAHyperionCheckboxComposable$lambda$0$1$0(((Boolean) obj).booleanValue());
                    }
                };
                mVarA.G(objN2);
            }
            MAHyperionCheckboxComposable(eVarR2, true, (Function1) objN2, false, mVarA, 438, 8);
            l3.a(i3.r(aVar, x3.h.h(f2)), mVarA, 6);
            oa.l("Small Checkbox using MACheckboxState", (e) null, aVar3.k(), x3.w.i(5), (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA, 3462, 0, 131058);
            e eVarR3 = i3.r(aVar, x3.h.h(f));
            MACheckboxState mACheckboxState = MACheckboxState.SelectedDisabled;
            MAHyperionCheckboxComposable(eVarR3, mACheckboxState, null, mVarA, 438, 0);
            l3.a(i3.r(aVar, x3.h.h(f2)), mVarA, 6);
            oa.l("Large Checkbox using MACheckboxState", (e) null, aVar3.k(), x3.w.i(5), (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA, 3462, 0, 131058);
            MAHyperionCheckboxComposable(i3.r(aVar, x3.h.h(f3)), mACheckboxState, null, mVarA, 438, 0);
            l3.a(i3.r(aVar, x3.h.h(f2)), mVarA, 6);
            oa.l("Small Checkbox TriState", (e) null, aVar3.k(), x3.w.i(5), (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA, 3462, 0, 131058);
            e eVarR4 = i3.r(aVar, x3.h.h(f));
            a aVar5 = a.Indeterminate;
            Object objN3 = mVarA.N();
            if (objN3 == aVar4.a()) {
                objN3 = new Function0() { // from class: sz.b
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN3);
            }
            MAHyperionTriStateCheckboxComposable(eVarR4, aVar5, (Function0) objN3, true, mVarA, 3510, 0);
            l3.a(i3.r(aVar, x3.h.h(f2)), mVarA, 6);
            oa.l("Large Checkbox TriState", (e) null, aVar3.k(), x3.w.i(5), (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA, 3462, 0, 131058);
            e eVarR5 = i3.r(aVar, x3.h.h(f3));
            Object objN4 = mVarA.N();
            if (objN4 == aVar4.a()) {
                objN4 = new Function0() { // from class: sz.c
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN4);
            }
            MAHyperionTriStateCheckboxComposable(eVarR5, aVar5, (Function0) objN4, true, mVarA, 3510, 0);
            mVar2 = mVarA;
            mVar2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: sz.d
                public final Object invoke(Object obj, Object obj2) {
                    return MAHyperionCheckboxComposableKt.PreviewMAHyperionCheckboxComposable$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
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
    public static final Unit PreviewMAHyperionCheckboxComposable$lambda$1(int i, m mVar, int i2) throws NoWhenBranchMatchedException {
        PreviewMAHyperionCheckboxComposable(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MAHyperionCheckboxComposable(@Nullable e eVar, @NotNull final MACheckboxState mACheckboxState, @Nullable final Function0<Unit> function0, @Nullable m mVar, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(mACheckboxState, "state");
        m mVarA = mVar.A(921259350);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.w(mACheckboxState.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function0) ? 256 : 128;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            if (i4 != 0) {
                eVar = e.a;
            }
            e eVar2 = eVar;
            if (w.P()) {
                w.Y(921259350, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.checkbox.MAHyperionCheckboxComposable (MAHyperionCheckboxComposable.kt:87)");
            }
            HyperionCheckbox(function0 != null ? z.j(eVar2, false, (String) null, (j) null, (f0.m) null, function0, 15, (Object) null) : eVar2, mACheckboxState, mVarA, i3 & 112);
            if (w.P()) {
                w.X();
            }
            eVar = eVar2;
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            final e eVar3 = eVar;
            w3VarC.a(new Function2() { // from class: sz.k
                public final Object invoke(Object obj, Object obj2) {
                    return MAHyperionCheckboxComposableKt.MAHyperionCheckboxComposable$lambda$2(eVar3, mACheckboxState, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
