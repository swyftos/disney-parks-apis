package com.disney.wdpro.ma.orion.compose.ui.pam.jam.components;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.x2;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonIconConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonTextContentConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonType;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.models.jam.pamModel.JamGuestComposableConfig;
import com.disney.wdpro.ma.orion.compose.models.jam.pamModel.JamGuestItemComposableConfig;
import com.disney.wdpro.ma.orion.compose.ui.pam.jam.components.MAPamJamGuestItemComposeKt;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a9\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/models/jam/pamModel/JamGuestItemComposableConfig;", "data", "", "orderIdentifier", "", "group", "", "MAPamJamGuestItemCompose", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/models/jam/pamModel/JamGuestItemComposableConfig;Ljava/lang/String;Ljava/lang/Integer;Ln1/m;II)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPamJamGuestItemCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPamJamGuestItemCompose.kt\ncom/disney/wdpro/ma/orion/compose/ui/pam/jam/components/MAPamJamGuestItemComposeKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,60:1\n87#2:61\n84#2,9:62\n94#2:109\n80#3,6:71\n87#3,3:86\n90#3,2:95\n94#3:108\n391#4,9:77\n400#4:97\n401#4,2:106\n4360#5,6:89\n1573#6:98\n1604#6,4:99\n113#7:103\n113#7:104\n113#7:105\n*S KotlinDebug\n*F\n+ 1 MAPamJamGuestItemCompose.kt\ncom/disney/wdpro/ma/orion/compose/ui/pam/jam/components/MAPamJamGuestItemComposeKt\n*L\n25#1:61\n25#1:62,9\n25#1:109\n25#1:71,6\n25#1:86,3\n25#1:95,2\n25#1:108\n25#1:77,9\n25#1:97\n25#1:106,2\n25#1:89,6\n31#1:98\n31#1:99,4\n48#1:103\n49#1:104\n50#1:105\n*E\n"})
public final class MAPamJamGuestItemComposeKt {
    /* JADX WARN: Code duplicated, block: B:102:0x0195 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0087  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:51:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0094  */
    /* JADX WARN: Code duplicated, block: B:53:0x0097  */
    /* JADX WARN: Code duplicated, block: B:56:0x009b  */
    /* JADX WARN: Code duplicated, block: B:57:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:69:0x0101  */
    /* JADX WARN: Code duplicated, block: B:70:0x0105  */
    /* JADX WARN: Code duplicated, block: B:73:0x0124  */
    /* JADX WARN: Code duplicated, block: B:75:0x0132  */
    /* JADX WARN: Code duplicated, block: B:78:0x014f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0154  */
    /* JADX WARN: Code duplicated, block: B:82:0x015b  */
    /* JADX WARN: Code duplicated, block: B:83:0x016c  */
    /* JADX WARN: Code duplicated, block: B:86:0x018a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0192  */
    /* JADX WARN: Code duplicated, block: B:93:0x028f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0298  */
    /* JADX WARN: Code duplicated, block: B:98:0x02a5  */
    public static final void MAPamJamGuestItemCompose(@Nullable e eVar, @NotNull final JamGuestItemComposableConfig jamGuestItemComposableConfig, @Nullable String str, @Nullable Integer num, @Nullable m mVar, final int i, final int i2) {
        e eVar2;
        int i3;
        String str2;
        int i4;
        int i5;
        boolean z;
        final Integer num2;
        final e eVar3;
        final String str3;
        w3 w3VarC;
        e eVar4;
        String str4;
        Integer num3;
        int iHashCode;
        Function0 function0A;
        m mVarA;
        Function2 function2B;
        List<JamGuestComposableConfig> guestList;
        int size;
        List<JamGuestComposableConfig> guestList2;
        ArrayList arrayList;
        int i6;
        e eVar5;
        int i7;
        Intrinsics.checkNotNullParameter(jamGuestItemComposableConfig, "data");
        m mVarA2 = mVar.A(-4265351);
        int i8 = i2 & 1;
        if (i8 != 0) {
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
            i3 |= (i & 64) == 0 ? mVarA2.changed(jamGuestItemComposableConfig) : mVarA2.P(jamGuestItemComposableConfig) ? 32 : 16;
        }
        int i9 = i2 & 4;
        if (i9 == 0) {
            if ((i & 384) == 0) {
                str2 = str;
                i3 |= mVarA2.changed(str2) ? 256 : Gestures.TYPE_LONG_PRESS;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    if (mVarA2.changed(num)) {
                        i5 = 2048;
                    } else {
                        i5 = Defaults.RESPONSE_BODY_LIMIT;
                    }
                    i3 |= i5;
                }
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i3 & 1)) {
                    if (i8 != 0) {
                        eVar4 = e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    if (i4 != 0) {
                        num3 = 0;
                    } else {
                        num3 = num;
                    }
                    if (w.P()) {
                        w.Y(-4265351, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.pam.jam.components.MAPamJamGuestItemCompose (MAPamJamGuestItemCompose.kt:23)");
                    }
                    e eVarD = h.d(i3.h(eVar4, 0.0f, 1, (Object) null), i0.b.k(), (x1) null, 2, (Object) null);
                    d0 d0VarA = c0.a(j.a.k(), b2.e.a.k(), mVarA2, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF = mVarA2.f();
                    e eVarE = c.e(mVarA2, eVarD);
                    g.a aVar = g.k0;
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
                    z4.b(mVarA, d0VarA, aVar.e());
                    z4.b(mVarA, i0VarF, aVar.g());
                    function2B = aVar.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE, aVar.f());
                    g0 g0Var = g0.a;
                    guestList = jamGuestItemComposableConfig.getGuestList();
                    if (guestList != null) {
                        size = guestList.size();
                    } else {
                        size = 0;
                    }
                    guestList2 = jamGuestItemComposableConfig.getGuestList();
                    if (guestList2 == null) {
                        mVarA2.s(1846856093);
                        mVarA2.q();
                        eVar5 = eVar4;
                        i7 = 1;
                    } else {
                        mVarA2.s(1846856094);
                        List<JamGuestComposableConfig> list = guestList2;
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        i6 = 0;
                        for (Object obj : list) {
                            int i10 = i6 + 1;
                            if (i6 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            JamGuestComposableConfig jamGuestComposableConfig = (JamGuestComposableConfig) obj;
                            ArrayList arrayList2 = arrayList;
                            MAPamJamGuestComposeKt.MAPamJamGuestCompose(null, jamGuestComposableConfig, i10 + " of " + size + ", " + jamGuestComposableConfig.getGuestName().getAccessibilityText(), str4, Integer.valueOf(i6), num3, mVarA2, (JamGuestComposableConfig.$stable << 3) | ((i3 << 3) & 7168) | ((i3 << 6) & 458752), 1);
                            arrayList2.add(Unit.INSTANCE);
                            arrayList = arrayList2;
                            i6 = i10;
                            size = size;
                            eVar4 = eVar4;
                        }
                        eVar5 = eVar4;
                        i7 = 1;
                        mVarA2.q();
                    }
                    e eVarD2 = h.d(x2.a(i3.h(e.a, 0.0f, i7, (Object) null), "bwgs_screen_id-bwgs_select_party_button-" + num3), i0.b.k(), (x1) null, 2, (Object) null);
                    float f = (float) 16;
                    Integer num4 = num3;
                    MAHyperionButtonComposableKt.MAHyperionButtonComposable(p2.r(eVarD2, x3.h.h(f), 0.0f, x3.h.h(f), x3.h.h(f), 2, (Object) null), MAHyperionButtonType.SECONDARY.INSTANCE, jamGuestItemComposableConfig.getGuestBtn(), jamGuestItemComposableConfig.getEnabled(), (MAHyperionButtonConfiguration) null, jamGuestItemComposableConfig.getGuestBtnText().getAccessibilityText(), new MAHyperionButtonTextContentConfiguration(jamGuestItemComposableConfig.getGuestBtnText().getText(), (MAHyperionTypography.HyperionFontWeight) null, 0, (n3.m) null, 14, (DefaultConstructorMarker) null), (MAHyperionButtonIconConfiguration) null, 0L, (c1.g0) null, mVarA2, (MAHyperionButtonType.SECONDARY.$stable << 3) | (MAHyperionButtonTextContentConfiguration.$stable << 18), 912);
                    mVarA2 = mVarA2;
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    num2 = num4;
                    eVar3 = eVar5;
                    str3 = str4;
                } else {
                    mVarA2.n();
                    num2 = num;
                    eVar3 = eVar2;
                    str3 = str2;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: yz.f
                        public final Object invoke(Object obj2, Object obj3) {
                            return MAPamJamGuestItemComposeKt.MAPamJamGuestItemCompose$lambda$1(eVar3, jamGuestItemComposableConfig, str3, num2, i, i2, (m) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i8 != 0) {
                    eVar4 = e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i4 != 0) {
                    num3 = 0;
                } else {
                    num3 = num;
                }
                if (w.P()) {
                    w.Y(-4265351, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.pam.jam.components.MAPamJamGuestItemCompose (MAPamJamGuestItemCompose.kt:23)");
                }
                e eVarD3 = h.d(i3.h(eVar4, 0.0f, 1, (Object) null), i0.b.k(), (x1) null, 2, (Object) null);
                d0 d0VarA2 = c0.a(j.a.k(), b2.e.a.k(), mVarA2, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF2 = mVarA2.f();
                e eVarE2 = c.e(mVarA2, eVarD3);
                g.a aVar2 = g.k0;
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
                z4.b(mVarA, d0VarA2, aVar2.e());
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
                g0 g0Var2 = g0.a;
                guestList = jamGuestItemComposableConfig.getGuestList();
                if (guestList != null) {
                    size = guestList.size();
                } else {
                    size = 0;
                }
                guestList2 = jamGuestItemComposableConfig.getGuestList();
                if (guestList2 == null) {
                    mVarA2.s(1846856093);
                    mVarA2.q();
                    eVar5 = eVar4;
                    i7 = 1;
                } else {
                    mVarA2.s(1846856094);
                    List<JamGuestComposableConfig> list2 = guestList2;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    i6 = 0;
                    while (r16.hasNext()) {
                        int i11 = i6 + 1;
                        if (i6 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        JamGuestComposableConfig jamGuestComposableConfig2 = (JamGuestComposableConfig) obj;
                        ArrayList arrayList3 = arrayList;
                        MAPamJamGuestComposeKt.MAPamJamGuestCompose(null, jamGuestComposableConfig2, i11 + " of " + size + ", " + jamGuestComposableConfig2.getGuestName().getAccessibilityText(), str4, Integer.valueOf(i6), num3, mVarA2, (JamGuestComposableConfig.$stable << 3) | ((i3 << 3) & 7168) | ((i3 << 6) & 458752), 1);
                        arrayList3.add(Unit.INSTANCE);
                        arrayList = arrayList3;
                        i6 = i11;
                        size = size;
                        eVar4 = eVar4;
                    }
                    eVar5 = eVar4;
                    i7 = 1;
                    mVarA2.q();
                }
                e eVarD4 = h.d(x2.a(i3.h(e.a, 0.0f, i7, (Object) null), "bwgs_screen_id-bwgs_select_party_button-" + num3), i0.b.k(), (x1) null, 2, (Object) null);
                float f2 = (float) 16;
                Integer num5 = num3;
                MAHyperionButtonComposableKt.MAHyperionButtonComposable(p2.r(eVarD4, x3.h.h(f2), 0.0f, x3.h.h(f2), x3.h.h(f2), 2, (Object) null), MAHyperionButtonType.SECONDARY.INSTANCE, jamGuestItemComposableConfig.getGuestBtn(), jamGuestItemComposableConfig.getEnabled(), (MAHyperionButtonConfiguration) null, jamGuestItemComposableConfig.getGuestBtnText().getAccessibilityText(), new MAHyperionButtonTextContentConfiguration(jamGuestItemComposableConfig.getGuestBtnText().getText(), (MAHyperionTypography.HyperionFontWeight) null, 0, (n3.m) null, 14, (DefaultConstructorMarker) null), (MAHyperionButtonIconConfiguration) null, 0L, (c1.g0) null, mVarA2, (MAHyperionButtonType.SECONDARY.$stable << 3) | (MAHyperionButtonTextContentConfiguration.$stable << 18), 912);
                mVarA2 = mVarA2;
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                num2 = num5;
                eVar3 = eVar5;
                str3 = str4;
            } else {
                mVarA2.n();
                num2 = num;
                eVar3 = eVar2;
                str3 = str2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: yz.f
                    public final Object invoke(Object obj2, Object obj3) {
                        return MAPamJamGuestItemComposeKt.MAPamJamGuestItemCompose$lambda$1(eVar3, jamGuestItemComposableConfig, str3, num2, i, i2, (m) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        str2 = str;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                if (mVarA2.changed(num)) {
                    i5 = 2048;
                } else {
                    i5 = Defaults.RESPONSE_BODY_LIMIT;
                }
                i3 |= i5;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i8 != 0) {
                    eVar4 = e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i4 != 0) {
                    num3 = 0;
                } else {
                    num3 = num;
                }
                if (w.P()) {
                    w.Y(-4265351, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.pam.jam.components.MAPamJamGuestItemCompose (MAPamJamGuestItemCompose.kt:23)");
                }
                e eVarD5 = h.d(i3.h(eVar4, 0.0f, 1, (Object) null), i0.b.k(), (x1) null, 2, (Object) null);
                d0 d0VarA3 = c0.a(j.a.k(), b2.e.a.k(), mVarA2, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF3 = mVarA2.f();
                e eVarE3 = c.e(mVarA2, eVarD5);
                g.a aVar3 = g.k0;
                function0A = aVar3.a();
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
                z4.b(mVarA, d0VarA3, aVar3.e());
                z4.b(mVarA, i0VarF3, aVar3.g());
                function2B = aVar3.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE3, aVar3.f());
                g0 g0Var3 = g0.a;
                guestList = jamGuestItemComposableConfig.getGuestList();
                if (guestList != null) {
                    size = guestList.size();
                } else {
                    size = 0;
                }
                guestList2 = jamGuestItemComposableConfig.getGuestList();
                if (guestList2 == null) {
                    mVarA2.s(1846856093);
                    mVarA2.q();
                    eVar5 = eVar4;
                    i7 = 1;
                } else {
                    mVarA2.s(1846856094);
                    List<JamGuestComposableConfig> list3 = guestList2;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                    i6 = 0;
                    while (r16.hasNext()) {
                        int i12 = i6 + 1;
                        if (i6 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        JamGuestComposableConfig jamGuestComposableConfig3 = (JamGuestComposableConfig) obj;
                        ArrayList arrayList4 = arrayList;
                        MAPamJamGuestComposeKt.MAPamJamGuestCompose(null, jamGuestComposableConfig3, i12 + " of " + size + ", " + jamGuestComposableConfig3.getGuestName().getAccessibilityText(), str4, Integer.valueOf(i6), num3, mVarA2, (JamGuestComposableConfig.$stable << 3) | ((i3 << 3) & 7168) | ((i3 << 6) & 458752), 1);
                        arrayList4.add(Unit.INSTANCE);
                        arrayList = arrayList4;
                        i6 = i12;
                        size = size;
                        eVar4 = eVar4;
                    }
                    eVar5 = eVar4;
                    i7 = 1;
                    mVarA2.q();
                }
                e eVarD6 = h.d(x2.a(i3.h(e.a, 0.0f, i7, (Object) null), "bwgs_screen_id-bwgs_select_party_button-" + num3), i0.b.k(), (x1) null, 2, (Object) null);
                float f3 = (float) 16;
                Integer num6 = num3;
                MAHyperionButtonComposableKt.MAHyperionButtonComposable(p2.r(eVarD6, x3.h.h(f3), 0.0f, x3.h.h(f3), x3.h.h(f3), 2, (Object) null), MAHyperionButtonType.SECONDARY.INSTANCE, jamGuestItemComposableConfig.getGuestBtn(), jamGuestItemComposableConfig.getEnabled(), (MAHyperionButtonConfiguration) null, jamGuestItemComposableConfig.getGuestBtnText().getAccessibilityText(), new MAHyperionButtonTextContentConfiguration(jamGuestItemComposableConfig.getGuestBtnText().getText(), (MAHyperionTypography.HyperionFontWeight) null, 0, (n3.m) null, 14, (DefaultConstructorMarker) null), (MAHyperionButtonIconConfiguration) null, 0L, (c1.g0) null, mVarA2, (MAHyperionButtonType.SECONDARY.$stable << 3) | (MAHyperionButtonTextContentConfiguration.$stable << 18), 912);
                mVarA2 = mVarA2;
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                num2 = num6;
                eVar3 = eVar5;
                str3 = str4;
            } else {
                mVarA2.n();
                num2 = num;
                eVar3 = eVar2;
                str3 = str2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: yz.f
                    public final Object invoke(Object obj2, Object obj3) {
                        return MAPamJamGuestItemComposeKt.MAPamJamGuestItemCompose$lambda$1(eVar3, jamGuestItemComposableConfig, str3, num2, i, i2, (m) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i3 & 1)) {
            if (i8 != 0) {
                eVar4 = e.a;
            } else {
                eVar4 = eVar2;
            }
            if (i9 != 0) {
                str4 = null;
            } else {
                str4 = str2;
            }
            if (i4 != 0) {
                num3 = 0;
            } else {
                num3 = num;
            }
            if (w.P()) {
                w.Y(-4265351, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.pam.jam.components.MAPamJamGuestItemCompose (MAPamJamGuestItemCompose.kt:23)");
            }
            e eVarD7 = h.d(i3.h(eVar4, 0.0f, 1, (Object) null), i0.b.k(), (x1) null, 2, (Object) null);
            d0 d0VarA4 = c0.a(j.a.k(), b2.e.a.k(), mVarA2, 0);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF4 = mVarA2.f();
            e eVarE4 = c.e(mVarA2, eVarD7);
            g.a aVar4 = g.k0;
            function0A = aVar4.a();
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
            z4.b(mVarA, d0VarA4, aVar4.e());
            z4.b(mVarA, i0VarF4, aVar4.g());
            function2B = aVar4.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE4, aVar4.f());
            g0 g0Var4 = g0.a;
            guestList = jamGuestItemComposableConfig.getGuestList();
            if (guestList != null) {
                size = guestList.size();
            } else {
                size = 0;
            }
            guestList2 = jamGuestItemComposableConfig.getGuestList();
            if (guestList2 == null) {
                mVarA2.s(1846856093);
                mVarA2.q();
                eVar5 = eVar4;
                i7 = 1;
            } else {
                mVarA2.s(1846856094);
                List<JamGuestComposableConfig> list4 = guestList2;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                i6 = 0;
                while (r16.hasNext()) {
                    int i13 = i6 + 1;
                    if (i6 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    JamGuestComposableConfig jamGuestComposableConfig4 = (JamGuestComposableConfig) obj;
                    ArrayList arrayList5 = arrayList;
                    MAPamJamGuestComposeKt.MAPamJamGuestCompose(null, jamGuestComposableConfig4, i13 + " of " + size + ", " + jamGuestComposableConfig4.getGuestName().getAccessibilityText(), str4, Integer.valueOf(i6), num3, mVarA2, (JamGuestComposableConfig.$stable << 3) | ((i3 << 3) & 7168) | ((i3 << 6) & 458752), 1);
                    arrayList5.add(Unit.INSTANCE);
                    arrayList = arrayList5;
                    i6 = i13;
                    size = size;
                    eVar4 = eVar4;
                }
                eVar5 = eVar4;
                i7 = 1;
                mVarA2.q();
            }
            e eVarD8 = h.d(x2.a(i3.h(e.a, 0.0f, i7, (Object) null), "bwgs_screen_id-bwgs_select_party_button-" + num3), i0.b.k(), (x1) null, 2, (Object) null);
            float f4 = (float) 16;
            Integer num7 = num3;
            MAHyperionButtonComposableKt.MAHyperionButtonComposable(p2.r(eVarD8, x3.h.h(f4), 0.0f, x3.h.h(f4), x3.h.h(f4), 2, (Object) null), MAHyperionButtonType.SECONDARY.INSTANCE, jamGuestItemComposableConfig.getGuestBtn(), jamGuestItemComposableConfig.getEnabled(), (MAHyperionButtonConfiguration) null, jamGuestItemComposableConfig.getGuestBtnText().getAccessibilityText(), new MAHyperionButtonTextContentConfiguration(jamGuestItemComposableConfig.getGuestBtnText().getText(), (MAHyperionTypography.HyperionFontWeight) null, 0, (n3.m) null, 14, (DefaultConstructorMarker) null), (MAHyperionButtonIconConfiguration) null, 0L, (c1.g0) null, mVarA2, (MAHyperionButtonType.SECONDARY.$stable << 3) | (MAHyperionButtonTextContentConfiguration.$stable << 18), 912);
            mVarA2 = mVarA2;
            mVarA2.i();
            if (w.P()) {
                w.X();
            }
            num2 = num7;
            eVar3 = eVar5;
            str3 = str4;
        } else {
            mVarA2.n();
            num2 = num;
            eVar3 = eVar2;
            str3 = str2;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: yz.f
                public final Object invoke(Object obj2, Object obj3) {
                    return MAPamJamGuestItemComposeKt.MAPamJamGuestItemCompose$lambda$1(eVar3, jamGuestItemComposableConfig, str3, num2, i, i2, (m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPamJamGuestItemCompose$lambda$1(e eVar, JamGuestItemComposableConfig jamGuestItemComposableConfig, String str, Integer num, int i, int i2, m mVar, int i3) {
        MAPamJamGuestItemCompose(eVar, jamGuestItemComposableConfig, str, num, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
