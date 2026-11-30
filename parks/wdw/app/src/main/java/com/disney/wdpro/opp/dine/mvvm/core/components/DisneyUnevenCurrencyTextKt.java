package com.disney.wdpro.opp.dine.mvvm.core.components;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.j;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import c1.oa;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.core.components.DisneyUnevenCurrencyTextKt;
import com.disney.wdpro.opp.dine.mvvm.core.theme.ThemeKt;
import g3.g0;
import g3.u;
import j3.g3;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import n1.b3;
import n1.h;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a?\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\n\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "text", "splitSymbol", "Lj3/g3;", "textStyleBig", "textStyleSmall", "priceContentDescription", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "DisneyUnevenCurrencyText", "(Ljava/lang/String;Ljava/lang/String;Lj3/g3;Lj3/g3;Ljava/lang/String;Ln1/m;II)V", "DisneyUnevenCurrencyTextPreview", "(Ln1/m;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisneyUnevenCurrencyText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyUnevenCurrencyText.kt\ncom/disney/wdpro/opp/dine/mvvm/core/components/DisneyUnevenCurrencyTextKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,50:1\n1282#2,6:51\n1282#2,6:57\n99#3:63\n96#3,9:64\n106#3:103\n80#4,6:73\n87#4,3:88\n90#4,2:97\n94#4:102\n391#5,9:79\n400#5,3:99\n4360#6,6:91\n*S KotlinDebug\n*F\n+ 1 DisneyUnevenCurrencyText.kt\ncom/disney/wdpro/opp/dine/mvvm/core/components/DisneyUnevenCurrencyTextKt\n*L\n32#1:51,6\n33#1:57,6\n31#1:63\n31#1:64,9\n31#1:103\n31#1:73,6\n31#1:88,3\n31#1:97,2\n31#1:102\n31#1:79,9\n31#1:99,3\n31#1:91,6\n*E\n"})
public final class DisneyUnevenCurrencyTextKt {
    /* JADX WARN: Code duplicated, block: B:100:0x016a  */
    /* JADX WARN: Code duplicated, block: B:101:0x016e  */
    /* JADX WARN: Code duplicated, block: B:104:0x018d  */
    /* JADX WARN: Code duplicated, block: B:106:0x019b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0204  */
    /* JADX WARN: Code duplicated, block: B:111:0x020d  */
    /* JADX WARN: Code duplicated, block: B:114:0x021c  */
    /* JADX WARN: Code duplicated, block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:27:0x004a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065  */
    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0081  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x0099  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:89:0x0116  */
    /* JADX WARN: Code duplicated, block: B:92:0x011d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0123  */
    /* JADX WARN: Code duplicated, block: B:97:0x015e  */
    public static final void DisneyUnevenCurrencyText(@NotNull final String str, @Nullable String str2, @Nullable g3 g3Var, @Nullable g3 g3Var2, @Nullable String str3, @Nullable m mVar, final int i, final int i2) {
        int i3;
        String str4;
        int i4;
        g3 g3Var3;
        int i5;
        int i6;
        g3 g3Var4;
        int i7;
        int i8;
        String str5;
        int i9;
        int i10;
        boolean z;
        m mVar2;
        final String str6;
        final g3 g3Var5;
        final g3 g3Var6;
        final String str7;
        w3 w3VarC;
        String str8;
        g3 disneyUnevenCurrencyTextStyleBig;
        g3 disneyUnevenCurrencyTextStyleSmall;
        final String str9;
        String str10;
        String str11;
        Object objN;
        m.a aVar;
        boolean z2;
        Object objN2;
        int iHashCode;
        Function0 function0A;
        m mVarA;
        Function2 function2B;
        Intrinsics.checkNotNullParameter(str, "text");
        m mVarA2 = mVar.A(268932456);
        if ((i & 6) == 0) {
            i3 = (mVarA2.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i11 = i2 & 2;
        if (i11 == 0) {
            if ((i & 48) == 0) {
                str4 = str2;
                i3 |= mVarA2.changed(str4) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    g3Var3 = g3Var;
                    if (mVarA2.changed(g3Var3)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        g3Var4 = g3Var2;
                        if (mVarA2.changed(g3Var4)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 16;
                    if (i8 != 0) {
                        if ((i & 24576) == 0) {
                            str5 = str3;
                            if (mVarA2.changed(str5)) {
                                i9 = 16384;
                            } else {
                                i9 = 8192;
                            }
                            i3 |= i9;
                        }
                        i10 = i3;
                        if ((i10 & 9363) != 9362) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (mVarA2.e(z, i10 & 1)) {
                            if (i11 != 0) {
                                str8 = ".";
                            } else {
                                str8 = str4;
                            }
                            if (i4 != 0) {
                                disneyUnevenCurrencyTextStyleBig = ThemeKt.getDisneyUnevenCurrencyTextStyleBig();
                            } else {
                                disneyUnevenCurrencyTextStyleBig = g3Var3;
                            }
                            if (i6 != 0) {
                                disneyUnevenCurrencyTextStyleSmall = ThemeKt.getDisneyUnevenCurrencyTextStyleSmall();
                            } else {
                                disneyUnevenCurrencyTextStyleSmall = g3Var4;
                            }
                            if (i8 != 0) {
                                str9 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                            } else {
                                str9 = str5;
                            }
                            if (w.P()) {
                                w.Y(268932456, i10, -1, "com.disney.wdpro.opp.dine.mvvm.core.components.DisneyUnevenCurrencyText (DisneyUnevenCurrencyText.kt:26)");
                            }
                            List listSplit$default = StringsKt.split$default(str, new String[]{str8}, false, 0, 6, (Object) null);
                            str10 = (String) CollectionsKt.getOrNull(listSplit$default, 0);
                            if (str10 == null) {
                                str10 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                            }
                            str11 = (String) CollectionsKt.getOrNull(listSplit$default, 1);
                            if (str11 == null) {
                                str11 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                            }
                            e.a aVar2 = e.a;
                            objN = mVarA2.N();
                            aVar = m.a;
                            if (objN == aVar.a()) {
                                objN = new Function1() { // from class: o30.a
                                    public final Object invoke(Object obj) {
                                        return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$0$0((g0) obj);
                                    }
                                };
                                mVarA2.G(objN);
                            }
                            e eVarE = u.e(aVar2, true, (Function1) objN);
                            z2 = (57344 & i10) == 16384;
                            objN2 = mVarA2.N();
                            if (z2 || objN2 == aVar.a()) {
                                objN2 = new Function1() { // from class: o30.b
                                    public final Object invoke(Object obj) {
                                        return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                                    }
                                };
                                mVarA2.G(objN2);
                            }
                            e eVarC = u.c(eVarE, (Function1) objN2);
                            d0 d0VarB = c3.b(j.a.j(), b2.e.a.l(), mVarA2, 0);
                            iHashCode = Long.hashCode(h.b(mVarA2, 0));
                            i0 i0VarF = mVarA2.f();
                            e eVarE2 = c.e(mVarA2, eVarC);
                            g.a aVar3 = g.k0;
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
                            z4.b(mVarA, d0VarB, aVar3.e());
                            z4.b(mVarA, i0VarF, aVar3.g());
                            function2B = aVar3.b();
                            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            }
                            z4.b(mVarA, eVarE2, aVar3.f());
                            androidx.compose.foundation.layout.g3 g3Var7 = androidx.compose.foundation.layout.g3.a;
                            String str12 = str9;
                            String str13 = str8;
                            mVar2 = mVarA2;
                            oa.l(str10, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, disneyUnevenCurrencyTextStyleBig, mVar2, 0, (i10 << 12) & 3670016, 65534);
                            g3 g3Var8 = disneyUnevenCurrencyTextStyleBig;
                            g3 g3Var9 = disneyUnevenCurrencyTextStyleSmall;
                            oa.l(str13 + str11, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var9, mVar2, 0, (i10 << 9) & 3670016, 65534);
                            mVar2.i();
                            if (w.P()) {
                                w.X();
                            }
                            g3Var5 = g3Var8;
                            str6 = str13;
                            g3Var6 = g3Var9;
                            str7 = str12;
                        } else {
                            mVar2 = mVarA2;
                            mVar2.n();
                            str6 = str4;
                            g3Var5 = g3Var3;
                            g3Var6 = g3Var4;
                            str7 = str5;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: o30.c
                                public final Object invoke(Object obj, Object obj2) {
                                    return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$3(str, str6, g3Var5, g3Var6, str7, i, i2, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 24576;
                    str5 = str3;
                    i10 = i3;
                    if ((i10 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA2.e(z, i10 & 1)) {
                        if (i11 != 0) {
                            str8 = ".";
                        } else {
                            str8 = str4;
                        }
                        if (i4 != 0) {
                            disneyUnevenCurrencyTextStyleBig = ThemeKt.getDisneyUnevenCurrencyTextStyleBig();
                        } else {
                            disneyUnevenCurrencyTextStyleBig = g3Var3;
                        }
                        if (i6 != 0) {
                            disneyUnevenCurrencyTextStyleSmall = ThemeKt.getDisneyUnevenCurrencyTextStyleSmall();
                        } else {
                            disneyUnevenCurrencyTextStyleSmall = g3Var4;
                        }
                        if (i8 != 0) {
                            str9 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                        } else {
                            str9 = str5;
                        }
                        if (w.P()) {
                            w.Y(268932456, i10, -1, "com.disney.wdpro.opp.dine.mvvm.core.components.DisneyUnevenCurrencyText (DisneyUnevenCurrencyText.kt:26)");
                        }
                        List listSplit$default2 = StringsKt.split$default(str, new String[]{str8}, false, 0, 6, (Object) null);
                        str10 = (String) CollectionsKt.getOrNull(listSplit$default2, 0);
                        if (str10 == null) {
                            str10 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                        }
                        str11 = (String) CollectionsKt.getOrNull(listSplit$default2, 1);
                        if (str11 == null) {
                            str11 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                        }
                        e.a aVar4 = e.a;
                        objN = mVarA2.N();
                        aVar = m.a;
                        if (objN == aVar.a()) {
                            objN = new Function1() { // from class: o30.a
                                public final Object invoke(Object obj) {
                                    return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$0$0((g0) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        e eVarE3 = u.e(aVar4, true, (Function1) objN);
                        if ((57344 & i10) == 16384) {
                        }
                        objN2 = mVarA2.N();
                        if (z2) {
                            objN2 = new Function1() { // from class: o30.b
                                public final Object invoke(Object obj) {
                                    return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: o30.b
                                public final Object invoke(Object obj) {
                                    return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        e eVarC2 = u.c(eVarE3, (Function1) objN2);
                        d0 d0VarB2 = c3.b(j.a.j(), b2.e.a.l(), mVarA2, 0);
                        iHashCode = Long.hashCode(h.b(mVarA2, 0));
                        i0 i0VarF2 = mVarA2.f();
                        e eVarE4 = c.e(mVarA2, eVarC2);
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
                        z4.b(mVarA, d0VarB2, aVar5.e());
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
                        androidx.compose.foundation.layout.g3 g3Var10 = androidx.compose.foundation.layout.g3.a;
                        String str14 = str9;
                        String str15 = str8;
                        mVar2 = mVarA2;
                        oa.l(str10, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, disneyUnevenCurrencyTextStyleBig, mVar2, 0, (i10 << 12) & 3670016, 65534);
                        g3 g3Var11 = disneyUnevenCurrencyTextStyleBig;
                        g3 g3Var12 = disneyUnevenCurrencyTextStyleSmall;
                        oa.l(str15 + str11, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var12, mVar2, 0, (i10 << 9) & 3670016, 65534);
                        mVar2.i();
                        if (w.P()) {
                            w.X();
                        }
                        g3Var5 = g3Var11;
                        str6 = str15;
                        g3Var6 = g3Var12;
                        str7 = str14;
                    } else {
                        mVar2 = mVarA2;
                        mVar2.n();
                        str6 = str4;
                        g3Var5 = g3Var3;
                        g3Var6 = g3Var4;
                        str7 = str5;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: o30.c
                            public final Object invoke(Object obj, Object obj2) {
                                return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$3(str, str6, g3Var5, g3Var6, str7, i, i2, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                g3Var4 = g3Var2;
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        str5 = str3;
                        if (mVarA2.changed(str5)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    i10 = i3;
                    if ((i10 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA2.e(z, i10 & 1)) {
                        if (i11 != 0) {
                            str8 = ".";
                        } else {
                            str8 = str4;
                        }
                        if (i4 != 0) {
                            disneyUnevenCurrencyTextStyleBig = ThemeKt.getDisneyUnevenCurrencyTextStyleBig();
                        } else {
                            disneyUnevenCurrencyTextStyleBig = g3Var3;
                        }
                        if (i6 != 0) {
                            disneyUnevenCurrencyTextStyleSmall = ThemeKt.getDisneyUnevenCurrencyTextStyleSmall();
                        } else {
                            disneyUnevenCurrencyTextStyleSmall = g3Var4;
                        }
                        if (i8 != 0) {
                            str9 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                        } else {
                            str9 = str5;
                        }
                        if (w.P()) {
                            w.Y(268932456, i10, -1, "com.disney.wdpro.opp.dine.mvvm.core.components.DisneyUnevenCurrencyText (DisneyUnevenCurrencyText.kt:26)");
                        }
                        List listSplit$default3 = StringsKt.split$default(str, new String[]{str8}, false, 0, 6, (Object) null);
                        str10 = (String) CollectionsKt.getOrNull(listSplit$default3, 0);
                        if (str10 == null) {
                            str10 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                        }
                        str11 = (String) CollectionsKt.getOrNull(listSplit$default3, 1);
                        if (str11 == null) {
                            str11 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                        }
                        e.a aVar6 = e.a;
                        objN = mVarA2.N();
                        aVar = m.a;
                        if (objN == aVar.a()) {
                            objN = new Function1() { // from class: o30.a
                                public final Object invoke(Object obj) {
                                    return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$0$0((g0) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        e eVarE5 = u.e(aVar6, true, (Function1) objN);
                        if ((57344 & i10) == 16384) {
                        }
                        objN2 = mVarA2.N();
                        if (z2) {
                            objN2 = new Function1() { // from class: o30.b
                                public final Object invoke(Object obj) {
                                    return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: o30.b
                                public final Object invoke(Object obj) {
                                    return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        e eVarC3 = u.c(eVarE5, (Function1) objN2);
                        d0 d0VarB3 = c3.b(j.a.j(), b2.e.a.l(), mVarA2, 0);
                        iHashCode = Long.hashCode(h.b(mVarA2, 0));
                        i0 i0VarF3 = mVarA2.f();
                        e eVarE6 = c.e(mVarA2, eVarC3);
                        g.a aVar7 = g.k0;
                        function0A = aVar7.a();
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
                        z4.b(mVarA, d0VarB3, aVar7.e());
                        z4.b(mVarA, i0VarF3, aVar7.g());
                        function2B = aVar7.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE6, aVar7.f());
                        androidx.compose.foundation.layout.g3 g3Var13 = androidx.compose.foundation.layout.g3.a;
                        String str16 = str9;
                        String str17 = str8;
                        mVar2 = mVarA2;
                        oa.l(str10, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, disneyUnevenCurrencyTextStyleBig, mVar2, 0, (i10 << 12) & 3670016, 65534);
                        g3 g3Var14 = disneyUnevenCurrencyTextStyleBig;
                        g3 g3Var15 = disneyUnevenCurrencyTextStyleSmall;
                        oa.l(str17 + str11, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var15, mVar2, 0, (i10 << 9) & 3670016, 65534);
                        mVar2.i();
                        if (w.P()) {
                            w.X();
                        }
                        g3Var5 = g3Var14;
                        str6 = str17;
                        g3Var6 = g3Var15;
                        str7 = str16;
                    } else {
                        mVar2 = mVarA2;
                        mVar2.n();
                        str6 = str4;
                        g3Var5 = g3Var3;
                        g3Var6 = g3Var4;
                        str7 = str5;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: o30.c
                            public final Object invoke(Object obj, Object obj2) {
                                return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$3(str, str6, g3Var5, g3Var6, str7, i, i2, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                str5 = str3;
                i10 = i3;
                if ((i10 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i10 & 1)) {
                    if (i11 != 0) {
                        str8 = ".";
                    } else {
                        str8 = str4;
                    }
                    if (i4 != 0) {
                        disneyUnevenCurrencyTextStyleBig = ThemeKt.getDisneyUnevenCurrencyTextStyleBig();
                    } else {
                        disneyUnevenCurrencyTextStyleBig = g3Var3;
                    }
                    if (i6 != 0) {
                        disneyUnevenCurrencyTextStyleSmall = ThemeKt.getDisneyUnevenCurrencyTextStyleSmall();
                    } else {
                        disneyUnevenCurrencyTextStyleSmall = g3Var4;
                    }
                    if (i8 != 0) {
                        str9 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                    } else {
                        str9 = str5;
                    }
                    if (w.P()) {
                        w.Y(268932456, i10, -1, "com.disney.wdpro.opp.dine.mvvm.core.components.DisneyUnevenCurrencyText (DisneyUnevenCurrencyText.kt:26)");
                    }
                    List listSplit$default4 = StringsKt.split$default(str, new String[]{str8}, false, 0, 6, (Object) null);
                    str10 = (String) CollectionsKt.getOrNull(listSplit$default4, 0);
                    if (str10 == null) {
                        str10 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                    }
                    str11 = (String) CollectionsKt.getOrNull(listSplit$default4, 1);
                    if (str11 == null) {
                        str11 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                    }
                    e.a aVar8 = e.a;
                    objN = mVarA2.N();
                    aVar = m.a;
                    if (objN == aVar.a()) {
                        objN = new Function1() { // from class: o30.a
                            public final Object invoke(Object obj) {
                                return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$0$0((g0) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    e eVarE7 = u.e(aVar8, true, (Function1) objN);
                    if ((57344 & i10) == 16384) {
                    }
                    objN2 = mVarA2.N();
                    if (z2) {
                        objN2 = new Function1() { // from class: o30.b
                            public final Object invoke(Object obj) {
                                return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: o30.b
                            public final Object invoke(Object obj) {
                                return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    e eVarC4 = u.c(eVarE7, (Function1) objN2);
                    d0 d0VarB4 = c3.b(j.a.j(), b2.e.a.l(), mVarA2, 0);
                    iHashCode = Long.hashCode(h.b(mVarA2, 0));
                    i0 i0VarF4 = mVarA2.f();
                    e eVarE8 = c.e(mVarA2, eVarC4);
                    g.a aVar9 = g.k0;
                    function0A = aVar9.a();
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
                    z4.b(mVarA, d0VarB4, aVar9.e());
                    z4.b(mVarA, i0VarF4, aVar9.g());
                    function2B = aVar9.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE8, aVar9.f());
                    androidx.compose.foundation.layout.g3 g3Var16 = androidx.compose.foundation.layout.g3.a;
                    String str18 = str9;
                    String str19 = str8;
                    mVar2 = mVarA2;
                    oa.l(str10, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, disneyUnevenCurrencyTextStyleBig, mVar2, 0, (i10 << 12) & 3670016, 65534);
                    g3 g3Var17 = disneyUnevenCurrencyTextStyleBig;
                    g3 g3Var18 = disneyUnevenCurrencyTextStyleSmall;
                    oa.l(str19 + str11, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var18, mVar2, 0, (i10 << 9) & 3670016, 65534);
                    mVar2.i();
                    if (w.P()) {
                        w.X();
                    }
                    g3Var5 = g3Var17;
                    str6 = str19;
                    g3Var6 = g3Var18;
                    str7 = str18;
                } else {
                    mVar2 = mVarA2;
                    mVar2.n();
                    str6 = str4;
                    g3Var5 = g3Var3;
                    g3Var6 = g3Var4;
                    str7 = str5;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: o30.c
                        public final Object invoke(Object obj, Object obj2) {
                            return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$3(str, str6, g3Var5, g3Var6, str7, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            g3Var3 = g3Var;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    g3Var4 = g3Var2;
                    if (mVarA2.changed(g3Var4)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        str5 = str3;
                        if (mVarA2.changed(str5)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    i10 = i3;
                    if ((i10 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA2.e(z, i10 & 1)) {
                        if (i11 != 0) {
                            str8 = ".";
                        } else {
                            str8 = str4;
                        }
                        if (i4 != 0) {
                            disneyUnevenCurrencyTextStyleBig = ThemeKt.getDisneyUnevenCurrencyTextStyleBig();
                        } else {
                            disneyUnevenCurrencyTextStyleBig = g3Var3;
                        }
                        if (i6 != 0) {
                            disneyUnevenCurrencyTextStyleSmall = ThemeKt.getDisneyUnevenCurrencyTextStyleSmall();
                        } else {
                            disneyUnevenCurrencyTextStyleSmall = g3Var4;
                        }
                        if (i8 != 0) {
                            str9 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                        } else {
                            str9 = str5;
                        }
                        if (w.P()) {
                            w.Y(268932456, i10, -1, "com.disney.wdpro.opp.dine.mvvm.core.components.DisneyUnevenCurrencyText (DisneyUnevenCurrencyText.kt:26)");
                        }
                        List listSplit$default5 = StringsKt.split$default(str, new String[]{str8}, false, 0, 6, (Object) null);
                        str10 = (String) CollectionsKt.getOrNull(listSplit$default5, 0);
                        if (str10 == null) {
                            str10 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                        }
                        str11 = (String) CollectionsKt.getOrNull(listSplit$default5, 1);
                        if (str11 == null) {
                            str11 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                        }
                        e.a aVar10 = e.a;
                        objN = mVarA2.N();
                        aVar = m.a;
                        if (objN == aVar.a()) {
                            objN = new Function1() { // from class: o30.a
                                public final Object invoke(Object obj) {
                                    return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$0$0((g0) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        e eVarE9 = u.e(aVar10, true, (Function1) objN);
                        if ((57344 & i10) == 16384) {
                        }
                        objN2 = mVarA2.N();
                        if (z2) {
                            objN2 = new Function1() { // from class: o30.b
                                public final Object invoke(Object obj) {
                                    return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: o30.b
                                public final Object invoke(Object obj) {
                                    return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        e eVarC5 = u.c(eVarE9, (Function1) objN2);
                        d0 d0VarB5 = c3.b(j.a.j(), b2.e.a.l(), mVarA2, 0);
                        iHashCode = Long.hashCode(h.b(mVarA2, 0));
                        i0 i0VarF5 = mVarA2.f();
                        e eVarE10 = c.e(mVarA2, eVarC5);
                        g.a aVar11 = g.k0;
                        function0A = aVar11.a();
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
                        z4.b(mVarA, d0VarB5, aVar11.e());
                        z4.b(mVarA, i0VarF5, aVar11.g());
                        function2B = aVar11.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE10, aVar11.f());
                        androidx.compose.foundation.layout.g3 g3Var19 = androidx.compose.foundation.layout.g3.a;
                        String str110 = str9;
                        String str111 = str8;
                        mVar2 = mVarA2;
                        oa.l(str10, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, disneyUnevenCurrencyTextStyleBig, mVar2, 0, (i10 << 12) & 3670016, 65534);
                        g3 g3Var110 = disneyUnevenCurrencyTextStyleBig;
                        g3 g3Var111 = disneyUnevenCurrencyTextStyleSmall;
                        oa.l(str111 + str11, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var111, mVar2, 0, (i10 << 9) & 3670016, 65534);
                        mVar2.i();
                        if (w.P()) {
                            w.X();
                        }
                        g3Var5 = g3Var110;
                        str6 = str111;
                        g3Var6 = g3Var111;
                        str7 = str110;
                    } else {
                        mVar2 = mVarA2;
                        mVar2.n();
                        str6 = str4;
                        g3Var5 = g3Var3;
                        g3Var6 = g3Var4;
                        str7 = str5;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: o30.c
                            public final Object invoke(Object obj, Object obj2) {
                                return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$3(str, str6, g3Var5, g3Var6, str7, i, i2, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                str5 = str3;
                i10 = i3;
                if ((i10 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i10 & 1)) {
                    if (i11 != 0) {
                        str8 = ".";
                    } else {
                        str8 = str4;
                    }
                    if (i4 != 0) {
                        disneyUnevenCurrencyTextStyleBig = ThemeKt.getDisneyUnevenCurrencyTextStyleBig();
                    } else {
                        disneyUnevenCurrencyTextStyleBig = g3Var3;
                    }
                    if (i6 != 0) {
                        disneyUnevenCurrencyTextStyleSmall = ThemeKt.getDisneyUnevenCurrencyTextStyleSmall();
                    } else {
                        disneyUnevenCurrencyTextStyleSmall = g3Var4;
                    }
                    if (i8 != 0) {
                        str9 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                    } else {
                        str9 = str5;
                    }
                    if (w.P()) {
                        w.Y(268932456, i10, -1, "com.disney.wdpro.opp.dine.mvvm.core.components.DisneyUnevenCurrencyText (DisneyUnevenCurrencyText.kt:26)");
                    }
                    List listSplit$default6 = StringsKt.split$default(str, new String[]{str8}, false, 0, 6, (Object) null);
                    str10 = (String) CollectionsKt.getOrNull(listSplit$default6, 0);
                    if (str10 == null) {
                        str10 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                    }
                    str11 = (String) CollectionsKt.getOrNull(listSplit$default6, 1);
                    if (str11 == null) {
                        str11 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                    }
                    e.a aVar12 = e.a;
                    objN = mVarA2.N();
                    aVar = m.a;
                    if (objN == aVar.a()) {
                        objN = new Function1() { // from class: o30.a
                            public final Object invoke(Object obj) {
                                return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$0$0((g0) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    e eVarE11 = u.e(aVar12, true, (Function1) objN);
                    if ((57344 & i10) == 16384) {
                    }
                    objN2 = mVarA2.N();
                    if (z2) {
                        objN2 = new Function1() { // from class: o30.b
                            public final Object invoke(Object obj) {
                                return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: o30.b
                            public final Object invoke(Object obj) {
                                return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    e eVarC6 = u.c(eVarE11, (Function1) objN2);
                    d0 d0VarB6 = c3.b(j.a.j(), b2.e.a.l(), mVarA2, 0);
                    iHashCode = Long.hashCode(h.b(mVarA2, 0));
                    i0 i0VarF6 = mVarA2.f();
                    e eVarE12 = c.e(mVarA2, eVarC6);
                    g.a aVar13 = g.k0;
                    function0A = aVar13.a();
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
                    z4.b(mVarA, d0VarB6, aVar13.e());
                    z4.b(mVarA, i0VarF6, aVar13.g());
                    function2B = aVar13.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE12, aVar13.f());
                    androidx.compose.foundation.layout.g3 g3Var112 = androidx.compose.foundation.layout.g3.a;
                    String str112 = str9;
                    String str113 = str8;
                    mVar2 = mVarA2;
                    oa.l(str10, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, disneyUnevenCurrencyTextStyleBig, mVar2, 0, (i10 << 12) & 3670016, 65534);
                    g3 g3Var113 = disneyUnevenCurrencyTextStyleBig;
                    g3 g3Var114 = disneyUnevenCurrencyTextStyleSmall;
                    oa.l(str113 + str11, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var114, mVar2, 0, (i10 << 9) & 3670016, 65534);
                    mVar2.i();
                    if (w.P()) {
                        w.X();
                    }
                    g3Var5 = g3Var113;
                    str6 = str113;
                    g3Var6 = g3Var114;
                    str7 = str112;
                } else {
                    mVar2 = mVarA2;
                    mVar2.n();
                    str6 = str4;
                    g3Var5 = g3Var3;
                    g3Var6 = g3Var4;
                    str7 = str5;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: o30.c
                        public final Object invoke(Object obj, Object obj2) {
                            return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$3(str, str6, g3Var5, g3Var6, str7, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            g3Var4 = g3Var2;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    str5 = str3;
                    if (mVarA2.changed(str5)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                i10 = i3;
                if ((i10 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i10 & 1)) {
                    if (i11 != 0) {
                        str8 = ".";
                    } else {
                        str8 = str4;
                    }
                    if (i4 != 0) {
                        disneyUnevenCurrencyTextStyleBig = ThemeKt.getDisneyUnevenCurrencyTextStyleBig();
                    } else {
                        disneyUnevenCurrencyTextStyleBig = g3Var3;
                    }
                    if (i6 != 0) {
                        disneyUnevenCurrencyTextStyleSmall = ThemeKt.getDisneyUnevenCurrencyTextStyleSmall();
                    } else {
                        disneyUnevenCurrencyTextStyleSmall = g3Var4;
                    }
                    if (i8 != 0) {
                        str9 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                    } else {
                        str9 = str5;
                    }
                    if (w.P()) {
                        w.Y(268932456, i10, -1, "com.disney.wdpro.opp.dine.mvvm.core.components.DisneyUnevenCurrencyText (DisneyUnevenCurrencyText.kt:26)");
                    }
                    List listSplit$default7 = StringsKt.split$default(str, new String[]{str8}, false, 0, 6, (Object) null);
                    str10 = (String) CollectionsKt.getOrNull(listSplit$default7, 0);
                    if (str10 == null) {
                        str10 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                    }
                    str11 = (String) CollectionsKt.getOrNull(listSplit$default7, 1);
                    if (str11 == null) {
                        str11 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                    }
                    e.a aVar14 = e.a;
                    objN = mVarA2.N();
                    aVar = m.a;
                    if (objN == aVar.a()) {
                        objN = new Function1() { // from class: o30.a
                            public final Object invoke(Object obj) {
                                return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$0$0((g0) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    e eVarE13 = u.e(aVar14, true, (Function1) objN);
                    if ((57344 & i10) == 16384) {
                    }
                    objN2 = mVarA2.N();
                    if (z2) {
                        objN2 = new Function1() { // from class: o30.b
                            public final Object invoke(Object obj) {
                                return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: o30.b
                            public final Object invoke(Object obj) {
                                return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    e eVarC7 = u.c(eVarE13, (Function1) objN2);
                    d0 d0VarB7 = c3.b(j.a.j(), b2.e.a.l(), mVarA2, 0);
                    iHashCode = Long.hashCode(h.b(mVarA2, 0));
                    i0 i0VarF7 = mVarA2.f();
                    e eVarE14 = c.e(mVarA2, eVarC7);
                    g.a aVar15 = g.k0;
                    function0A = aVar15.a();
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
                    z4.b(mVarA, d0VarB7, aVar15.e());
                    z4.b(mVarA, i0VarF7, aVar15.g());
                    function2B = aVar15.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE14, aVar15.f());
                    androidx.compose.foundation.layout.g3 g3Var115 = androidx.compose.foundation.layout.g3.a;
                    String str114 = str9;
                    String str115 = str8;
                    mVar2 = mVarA2;
                    oa.l(str10, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, disneyUnevenCurrencyTextStyleBig, mVar2, 0, (i10 << 12) & 3670016, 65534);
                    g3 g3Var116 = disneyUnevenCurrencyTextStyleBig;
                    g3 g3Var117 = disneyUnevenCurrencyTextStyleSmall;
                    oa.l(str115 + str11, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var117, mVar2, 0, (i10 << 9) & 3670016, 65534);
                    mVar2.i();
                    if (w.P()) {
                        w.X();
                    }
                    g3Var5 = g3Var116;
                    str6 = str115;
                    g3Var6 = g3Var117;
                    str7 = str114;
                } else {
                    mVar2 = mVarA2;
                    mVar2.n();
                    str6 = str4;
                    g3Var5 = g3Var3;
                    g3Var6 = g3Var4;
                    str7 = str5;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: o30.c
                        public final Object invoke(Object obj, Object obj2) {
                            return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$3(str, str6, g3Var5, g3Var6, str7, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            str5 = str3;
            i10 = i3;
            if ((i10 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i10 & 1)) {
                if (i11 != 0) {
                    str8 = ".";
                } else {
                    str8 = str4;
                }
                if (i4 != 0) {
                    disneyUnevenCurrencyTextStyleBig = ThemeKt.getDisneyUnevenCurrencyTextStyleBig();
                } else {
                    disneyUnevenCurrencyTextStyleBig = g3Var3;
                }
                if (i6 != 0) {
                    disneyUnevenCurrencyTextStyleSmall = ThemeKt.getDisneyUnevenCurrencyTextStyleSmall();
                } else {
                    disneyUnevenCurrencyTextStyleSmall = g3Var4;
                }
                if (i8 != 0) {
                    str9 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                } else {
                    str9 = str5;
                }
                if (w.P()) {
                    w.Y(268932456, i10, -1, "com.disney.wdpro.opp.dine.mvvm.core.components.DisneyUnevenCurrencyText (DisneyUnevenCurrencyText.kt:26)");
                }
                List listSplit$default8 = StringsKt.split$default(str, new String[]{str8}, false, 0, 6, (Object) null);
                str10 = (String) CollectionsKt.getOrNull(listSplit$default8, 0);
                if (str10 == null) {
                    str10 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                }
                str11 = (String) CollectionsKt.getOrNull(listSplit$default8, 1);
                if (str11 == null) {
                    str11 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                }
                e.a aVar16 = e.a;
                objN = mVarA2.N();
                aVar = m.a;
                if (objN == aVar.a()) {
                    objN = new Function1() { // from class: o30.a
                        public final Object invoke(Object obj) {
                            return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$0$0((g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                e eVarE15 = u.e(aVar16, true, (Function1) objN);
                if ((57344 & i10) == 16384) {
                }
                objN2 = mVarA2.N();
                if (z2) {
                    objN2 = new Function1() { // from class: o30.b
                        public final Object invoke(Object obj) {
                            return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: o30.b
                        public final Object invoke(Object obj) {
                            return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                }
                e eVarC8 = u.c(eVarE15, (Function1) objN2);
                d0 d0VarB8 = c3.b(j.a.j(), b2.e.a.l(), mVarA2, 0);
                iHashCode = Long.hashCode(h.b(mVarA2, 0));
                i0 i0VarF8 = mVarA2.f();
                e eVarE16 = c.e(mVarA2, eVarC8);
                g.a aVar17 = g.k0;
                function0A = aVar17.a();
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
                z4.b(mVarA, d0VarB8, aVar17.e());
                z4.b(mVarA, i0VarF8, aVar17.g());
                function2B = aVar17.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE16, aVar17.f());
                androidx.compose.foundation.layout.g3 g3Var118 = androidx.compose.foundation.layout.g3.a;
                String str116 = str9;
                String str117 = str8;
                mVar2 = mVarA2;
                oa.l(str10, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, disneyUnevenCurrencyTextStyleBig, mVar2, 0, (i10 << 12) & 3670016, 65534);
                g3 g3Var119 = disneyUnevenCurrencyTextStyleBig;
                g3 g3Var1110 = disneyUnevenCurrencyTextStyleSmall;
                oa.l(str117 + str11, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var1110, mVar2, 0, (i10 << 9) & 3670016, 65534);
                mVar2.i();
                if (w.P()) {
                    w.X();
                }
                g3Var5 = g3Var119;
                str6 = str117;
                g3Var6 = g3Var1110;
                str7 = str116;
            } else {
                mVar2 = mVarA2;
                mVar2.n();
                str6 = str4;
                g3Var5 = g3Var3;
                g3Var6 = g3Var4;
                str7 = str5;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: o30.c
                    public final Object invoke(Object obj, Object obj2) {
                        return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$3(str, str6, g3Var5, g3Var6, str7, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        str4 = str2;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                g3Var3 = g3Var;
                if (mVarA2.changed(g3Var3)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    g3Var4 = g3Var2;
                    if (mVarA2.changed(g3Var4)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        str5 = str3;
                        if (mVarA2.changed(str5)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    i10 = i3;
                    if ((i10 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA2.e(z, i10 & 1)) {
                        if (i11 != 0) {
                            str8 = ".";
                        } else {
                            str8 = str4;
                        }
                        if (i4 != 0) {
                            disneyUnevenCurrencyTextStyleBig = ThemeKt.getDisneyUnevenCurrencyTextStyleBig();
                        } else {
                            disneyUnevenCurrencyTextStyleBig = g3Var3;
                        }
                        if (i6 != 0) {
                            disneyUnevenCurrencyTextStyleSmall = ThemeKt.getDisneyUnevenCurrencyTextStyleSmall();
                        } else {
                            disneyUnevenCurrencyTextStyleSmall = g3Var4;
                        }
                        if (i8 != 0) {
                            str9 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                        } else {
                            str9 = str5;
                        }
                        if (w.P()) {
                            w.Y(268932456, i10, -1, "com.disney.wdpro.opp.dine.mvvm.core.components.DisneyUnevenCurrencyText (DisneyUnevenCurrencyText.kt:26)");
                        }
                        List listSplit$default9 = StringsKt.split$default(str, new String[]{str8}, false, 0, 6, (Object) null);
                        str10 = (String) CollectionsKt.getOrNull(listSplit$default9, 0);
                        if (str10 == null) {
                            str10 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                        }
                        str11 = (String) CollectionsKt.getOrNull(listSplit$default9, 1);
                        if (str11 == null) {
                            str11 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                        }
                        e.a aVar18 = e.a;
                        objN = mVarA2.N();
                        aVar = m.a;
                        if (objN == aVar.a()) {
                            objN = new Function1() { // from class: o30.a
                                public final Object invoke(Object obj) {
                                    return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$0$0((g0) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        e eVarE17 = u.e(aVar18, true, (Function1) objN);
                        if ((57344 & i10) == 16384) {
                        }
                        objN2 = mVarA2.N();
                        if (z2) {
                            objN2 = new Function1() { // from class: o30.b
                                public final Object invoke(Object obj) {
                                    return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: o30.b
                                public final Object invoke(Object obj) {
                                    return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        e eVarC9 = u.c(eVarE17, (Function1) objN2);
                        d0 d0VarB9 = c3.b(j.a.j(), b2.e.a.l(), mVarA2, 0);
                        iHashCode = Long.hashCode(h.b(mVarA2, 0));
                        i0 i0VarF9 = mVarA2.f();
                        e eVarE18 = c.e(mVarA2, eVarC9);
                        g.a aVar19 = g.k0;
                        function0A = aVar19.a();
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
                        z4.b(mVarA, d0VarB9, aVar19.e());
                        z4.b(mVarA, i0VarF9, aVar19.g());
                        function2B = aVar19.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE18, aVar19.f());
                        androidx.compose.foundation.layout.g3 g3Var1111 = androidx.compose.foundation.layout.g3.a;
                        String str118 = str9;
                        String str119 = str8;
                        mVar2 = mVarA2;
                        oa.l(str10, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, disneyUnevenCurrencyTextStyleBig, mVar2, 0, (i10 << 12) & 3670016, 65534);
                        g3 g3Var1112 = disneyUnevenCurrencyTextStyleBig;
                        g3 g3Var1113 = disneyUnevenCurrencyTextStyleSmall;
                        oa.l(str119 + str11, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var1113, mVar2, 0, (i10 << 9) & 3670016, 65534);
                        mVar2.i();
                        if (w.P()) {
                            w.X();
                        }
                        g3Var5 = g3Var1112;
                        str6 = str119;
                        g3Var6 = g3Var1113;
                        str7 = str118;
                    } else {
                        mVar2 = mVarA2;
                        mVar2.n();
                        str6 = str4;
                        g3Var5 = g3Var3;
                        g3Var6 = g3Var4;
                        str7 = str5;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: o30.c
                            public final Object invoke(Object obj, Object obj2) {
                                return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$3(str, str6, g3Var5, g3Var6, str7, i, i2, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                str5 = str3;
                i10 = i3;
                if ((i10 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i10 & 1)) {
                    if (i11 != 0) {
                        str8 = ".";
                    } else {
                        str8 = str4;
                    }
                    if (i4 != 0) {
                        disneyUnevenCurrencyTextStyleBig = ThemeKt.getDisneyUnevenCurrencyTextStyleBig();
                    } else {
                        disneyUnevenCurrencyTextStyleBig = g3Var3;
                    }
                    if (i6 != 0) {
                        disneyUnevenCurrencyTextStyleSmall = ThemeKt.getDisneyUnevenCurrencyTextStyleSmall();
                    } else {
                        disneyUnevenCurrencyTextStyleSmall = g3Var4;
                    }
                    if (i8 != 0) {
                        str9 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                    } else {
                        str9 = str5;
                    }
                    if (w.P()) {
                        w.Y(268932456, i10, -1, "com.disney.wdpro.opp.dine.mvvm.core.components.DisneyUnevenCurrencyText (DisneyUnevenCurrencyText.kt:26)");
                    }
                    List listSplit$default10 = StringsKt.split$default(str, new String[]{str8}, false, 0, 6, (Object) null);
                    str10 = (String) CollectionsKt.getOrNull(listSplit$default10, 0);
                    if (str10 == null) {
                        str10 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                    }
                    str11 = (String) CollectionsKt.getOrNull(listSplit$default10, 1);
                    if (str11 == null) {
                        str11 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                    }
                    e.a aVar110 = e.a;
                    objN = mVarA2.N();
                    aVar = m.a;
                    if (objN == aVar.a()) {
                        objN = new Function1() { // from class: o30.a
                            public final Object invoke(Object obj) {
                                return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$0$0((g0) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    e eVarE19 = u.e(aVar110, true, (Function1) objN);
                    if ((57344 & i10) == 16384) {
                    }
                    objN2 = mVarA2.N();
                    if (z2) {
                        objN2 = new Function1() { // from class: o30.b
                            public final Object invoke(Object obj) {
                                return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: o30.b
                            public final Object invoke(Object obj) {
                                return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    e eVarC10 = u.c(eVarE19, (Function1) objN2);
                    d0 d0VarB10 = c3.b(j.a.j(), b2.e.a.l(), mVarA2, 0);
                    iHashCode = Long.hashCode(h.b(mVarA2, 0));
                    i0 i0VarF10 = mVarA2.f();
                    e eVarE110 = c.e(mVarA2, eVarC10);
                    g.a aVar111 = g.k0;
                    function0A = aVar111.a();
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
                    z4.b(mVarA, d0VarB10, aVar111.e());
                    z4.b(mVarA, i0VarF10, aVar111.g());
                    function2B = aVar111.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE110, aVar111.f());
                    androidx.compose.foundation.layout.g3 g3Var1114 = androidx.compose.foundation.layout.g3.a;
                    String str1110 = str9;
                    String str1111 = str8;
                    mVar2 = mVarA2;
                    oa.l(str10, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, disneyUnevenCurrencyTextStyleBig, mVar2, 0, (i10 << 12) & 3670016, 65534);
                    g3 g3Var1115 = disneyUnevenCurrencyTextStyleBig;
                    g3 g3Var1116 = disneyUnevenCurrencyTextStyleSmall;
                    oa.l(str1111 + str11, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var1116, mVar2, 0, (i10 << 9) & 3670016, 65534);
                    mVar2.i();
                    if (w.P()) {
                        w.X();
                    }
                    g3Var5 = g3Var1115;
                    str6 = str1111;
                    g3Var6 = g3Var1116;
                    str7 = str1110;
                } else {
                    mVar2 = mVarA2;
                    mVar2.n();
                    str6 = str4;
                    g3Var5 = g3Var3;
                    g3Var6 = g3Var4;
                    str7 = str5;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: o30.c
                        public final Object invoke(Object obj, Object obj2) {
                            return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$3(str, str6, g3Var5, g3Var6, str7, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            g3Var4 = g3Var2;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    str5 = str3;
                    if (mVarA2.changed(str5)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                i10 = i3;
                if ((i10 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i10 & 1)) {
                    if (i11 != 0) {
                        str8 = ".";
                    } else {
                        str8 = str4;
                    }
                    if (i4 != 0) {
                        disneyUnevenCurrencyTextStyleBig = ThemeKt.getDisneyUnevenCurrencyTextStyleBig();
                    } else {
                        disneyUnevenCurrencyTextStyleBig = g3Var3;
                    }
                    if (i6 != 0) {
                        disneyUnevenCurrencyTextStyleSmall = ThemeKt.getDisneyUnevenCurrencyTextStyleSmall();
                    } else {
                        disneyUnevenCurrencyTextStyleSmall = g3Var4;
                    }
                    if (i8 != 0) {
                        str9 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                    } else {
                        str9 = str5;
                    }
                    if (w.P()) {
                        w.Y(268932456, i10, -1, "com.disney.wdpro.opp.dine.mvvm.core.components.DisneyUnevenCurrencyText (DisneyUnevenCurrencyText.kt:26)");
                    }
                    List listSplit$default11 = StringsKt.split$default(str, new String[]{str8}, false, 0, 6, (Object) null);
                    str10 = (String) CollectionsKt.getOrNull(listSplit$default11, 0);
                    if (str10 == null) {
                        str10 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                    }
                    str11 = (String) CollectionsKt.getOrNull(listSplit$default11, 1);
                    if (str11 == null) {
                        str11 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                    }
                    e.a aVar112 = e.a;
                    objN = mVarA2.N();
                    aVar = m.a;
                    if (objN == aVar.a()) {
                        objN = new Function1() { // from class: o30.a
                            public final Object invoke(Object obj) {
                                return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$0$0((g0) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    e eVarE111 = u.e(aVar112, true, (Function1) objN);
                    if ((57344 & i10) == 16384) {
                    }
                    objN2 = mVarA2.N();
                    if (z2) {
                        objN2 = new Function1() { // from class: o30.b
                            public final Object invoke(Object obj) {
                                return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: o30.b
                            public final Object invoke(Object obj) {
                                return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    e eVarC11 = u.c(eVarE111, (Function1) objN2);
                    d0 d0VarB11 = c3.b(j.a.j(), b2.e.a.l(), mVarA2, 0);
                    iHashCode = Long.hashCode(h.b(mVarA2, 0));
                    i0 i0VarF11 = mVarA2.f();
                    e eVarE112 = c.e(mVarA2, eVarC11);
                    g.a aVar113 = g.k0;
                    function0A = aVar113.a();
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
                    z4.b(mVarA, d0VarB11, aVar113.e());
                    z4.b(mVarA, i0VarF11, aVar113.g());
                    function2B = aVar113.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE112, aVar113.f());
                    androidx.compose.foundation.layout.g3 g3Var1117 = androidx.compose.foundation.layout.g3.a;
                    String str1112 = str9;
                    String str1113 = str8;
                    mVar2 = mVarA2;
                    oa.l(str10, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, disneyUnevenCurrencyTextStyleBig, mVar2, 0, (i10 << 12) & 3670016, 65534);
                    g3 g3Var1118 = disneyUnevenCurrencyTextStyleBig;
                    g3 g3Var1119 = disneyUnevenCurrencyTextStyleSmall;
                    oa.l(str1113 + str11, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var1119, mVar2, 0, (i10 << 9) & 3670016, 65534);
                    mVar2.i();
                    if (w.P()) {
                        w.X();
                    }
                    g3Var5 = g3Var1118;
                    str6 = str1113;
                    g3Var6 = g3Var1119;
                    str7 = str1112;
                } else {
                    mVar2 = mVarA2;
                    mVar2.n();
                    str6 = str4;
                    g3Var5 = g3Var3;
                    g3Var6 = g3Var4;
                    str7 = str5;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: o30.c
                        public final Object invoke(Object obj, Object obj2) {
                            return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$3(str, str6, g3Var5, g3Var6, str7, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            str5 = str3;
            i10 = i3;
            if ((i10 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i10 & 1)) {
                if (i11 != 0) {
                    str8 = ".";
                } else {
                    str8 = str4;
                }
                if (i4 != 0) {
                    disneyUnevenCurrencyTextStyleBig = ThemeKt.getDisneyUnevenCurrencyTextStyleBig();
                } else {
                    disneyUnevenCurrencyTextStyleBig = g3Var3;
                }
                if (i6 != 0) {
                    disneyUnevenCurrencyTextStyleSmall = ThemeKt.getDisneyUnevenCurrencyTextStyleSmall();
                } else {
                    disneyUnevenCurrencyTextStyleSmall = g3Var4;
                }
                if (i8 != 0) {
                    str9 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                } else {
                    str9 = str5;
                }
                if (w.P()) {
                    w.Y(268932456, i10, -1, "com.disney.wdpro.opp.dine.mvvm.core.components.DisneyUnevenCurrencyText (DisneyUnevenCurrencyText.kt:26)");
                }
                List listSplit$default12 = StringsKt.split$default(str, new String[]{str8}, false, 0, 6, (Object) null);
                str10 = (String) CollectionsKt.getOrNull(listSplit$default12, 0);
                if (str10 == null) {
                    str10 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                }
                str11 = (String) CollectionsKt.getOrNull(listSplit$default12, 1);
                if (str11 == null) {
                    str11 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                }
                e.a aVar114 = e.a;
                objN = mVarA2.N();
                aVar = m.a;
                if (objN == aVar.a()) {
                    objN = new Function1() { // from class: o30.a
                        public final Object invoke(Object obj) {
                            return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$0$0((g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                e eVarE113 = u.e(aVar114, true, (Function1) objN);
                if ((57344 & i10) == 16384) {
                }
                objN2 = mVarA2.N();
                if (z2) {
                    objN2 = new Function1() { // from class: o30.b
                        public final Object invoke(Object obj) {
                            return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: o30.b
                        public final Object invoke(Object obj) {
                            return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                }
                e eVarC12 = u.c(eVarE113, (Function1) objN2);
                d0 d0VarB12 = c3.b(j.a.j(), b2.e.a.l(), mVarA2, 0);
                iHashCode = Long.hashCode(h.b(mVarA2, 0));
                i0 i0VarF12 = mVarA2.f();
                e eVarE114 = c.e(mVarA2, eVarC12);
                g.a aVar115 = g.k0;
                function0A = aVar115.a();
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
                z4.b(mVarA, d0VarB12, aVar115.e());
                z4.b(mVarA, i0VarF12, aVar115.g());
                function2B = aVar115.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE114, aVar115.f());
                androidx.compose.foundation.layout.g3 g3Var11110 = androidx.compose.foundation.layout.g3.a;
                String str1114 = str9;
                String str1115 = str8;
                mVar2 = mVarA2;
                oa.l(str10, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, disneyUnevenCurrencyTextStyleBig, mVar2, 0, (i10 << 12) & 3670016, 65534);
                g3 g3Var11111 = disneyUnevenCurrencyTextStyleBig;
                g3 g3Var11112 = disneyUnevenCurrencyTextStyleSmall;
                oa.l(str1115 + str11, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var11112, mVar2, 0, (i10 << 9) & 3670016, 65534);
                mVar2.i();
                if (w.P()) {
                    w.X();
                }
                g3Var5 = g3Var11111;
                str6 = str1115;
                g3Var6 = g3Var11112;
                str7 = str1114;
            } else {
                mVar2 = mVarA2;
                mVar2.n();
                str6 = str4;
                g3Var5 = g3Var3;
                g3Var6 = g3Var4;
                str7 = str5;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: o30.c
                    public final Object invoke(Object obj, Object obj2) {
                        return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$3(str, str6, g3Var5, g3Var6, str7, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        g3Var3 = g3Var;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                g3Var4 = g3Var2;
                if (mVarA2.changed(g3Var4)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    str5 = str3;
                    if (mVarA2.changed(str5)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                i10 = i3;
                if ((i10 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i10 & 1)) {
                    if (i11 != 0) {
                        str8 = ".";
                    } else {
                        str8 = str4;
                    }
                    if (i4 != 0) {
                        disneyUnevenCurrencyTextStyleBig = ThemeKt.getDisneyUnevenCurrencyTextStyleBig();
                    } else {
                        disneyUnevenCurrencyTextStyleBig = g3Var3;
                    }
                    if (i6 != 0) {
                        disneyUnevenCurrencyTextStyleSmall = ThemeKt.getDisneyUnevenCurrencyTextStyleSmall();
                    } else {
                        disneyUnevenCurrencyTextStyleSmall = g3Var4;
                    }
                    if (i8 != 0) {
                        str9 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                    } else {
                        str9 = str5;
                    }
                    if (w.P()) {
                        w.Y(268932456, i10, -1, "com.disney.wdpro.opp.dine.mvvm.core.components.DisneyUnevenCurrencyText (DisneyUnevenCurrencyText.kt:26)");
                    }
                    List listSplit$default13 = StringsKt.split$default(str, new String[]{str8}, false, 0, 6, (Object) null);
                    str10 = (String) CollectionsKt.getOrNull(listSplit$default13, 0);
                    if (str10 == null) {
                        str10 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                    }
                    str11 = (String) CollectionsKt.getOrNull(listSplit$default13, 1);
                    if (str11 == null) {
                        str11 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                    }
                    e.a aVar116 = e.a;
                    objN = mVarA2.N();
                    aVar = m.a;
                    if (objN == aVar.a()) {
                        objN = new Function1() { // from class: o30.a
                            public final Object invoke(Object obj) {
                                return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$0$0((g0) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    e eVarE115 = u.e(aVar116, true, (Function1) objN);
                    if ((57344 & i10) == 16384) {
                    }
                    objN2 = mVarA2.N();
                    if (z2) {
                        objN2 = new Function1() { // from class: o30.b
                            public final Object invoke(Object obj) {
                                return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: o30.b
                            public final Object invoke(Object obj) {
                                return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    e eVarC13 = u.c(eVarE115, (Function1) objN2);
                    d0 d0VarB13 = c3.b(j.a.j(), b2.e.a.l(), mVarA2, 0);
                    iHashCode = Long.hashCode(h.b(mVarA2, 0));
                    i0 i0VarF13 = mVarA2.f();
                    e eVarE116 = c.e(mVarA2, eVarC13);
                    g.a aVar117 = g.k0;
                    function0A = aVar117.a();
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
                    z4.b(mVarA, d0VarB13, aVar117.e());
                    z4.b(mVarA, i0VarF13, aVar117.g());
                    function2B = aVar117.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE116, aVar117.f());
                    androidx.compose.foundation.layout.g3 g3Var11113 = androidx.compose.foundation.layout.g3.a;
                    String str1116 = str9;
                    String str1117 = str8;
                    mVar2 = mVarA2;
                    oa.l(str10, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, disneyUnevenCurrencyTextStyleBig, mVar2, 0, (i10 << 12) & 3670016, 65534);
                    g3 g3Var11114 = disneyUnevenCurrencyTextStyleBig;
                    g3 g3Var11115 = disneyUnevenCurrencyTextStyleSmall;
                    oa.l(str1117 + str11, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var11115, mVar2, 0, (i10 << 9) & 3670016, 65534);
                    mVar2.i();
                    if (w.P()) {
                        w.X();
                    }
                    g3Var5 = g3Var11114;
                    str6 = str1117;
                    g3Var6 = g3Var11115;
                    str7 = str1116;
                } else {
                    mVar2 = mVarA2;
                    mVar2.n();
                    str6 = str4;
                    g3Var5 = g3Var3;
                    g3Var6 = g3Var4;
                    str7 = str5;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: o30.c
                        public final Object invoke(Object obj, Object obj2) {
                            return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$3(str, str6, g3Var5, g3Var6, str7, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            str5 = str3;
            i10 = i3;
            if ((i10 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i10 & 1)) {
                if (i11 != 0) {
                    str8 = ".";
                } else {
                    str8 = str4;
                }
                if (i4 != 0) {
                    disneyUnevenCurrencyTextStyleBig = ThemeKt.getDisneyUnevenCurrencyTextStyleBig();
                } else {
                    disneyUnevenCurrencyTextStyleBig = g3Var3;
                }
                if (i6 != 0) {
                    disneyUnevenCurrencyTextStyleSmall = ThemeKt.getDisneyUnevenCurrencyTextStyleSmall();
                } else {
                    disneyUnevenCurrencyTextStyleSmall = g3Var4;
                }
                if (i8 != 0) {
                    str9 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                } else {
                    str9 = str5;
                }
                if (w.P()) {
                    w.Y(268932456, i10, -1, "com.disney.wdpro.opp.dine.mvvm.core.components.DisneyUnevenCurrencyText (DisneyUnevenCurrencyText.kt:26)");
                }
                List listSplit$default14 = StringsKt.split$default(str, new String[]{str8}, false, 0, 6, (Object) null);
                str10 = (String) CollectionsKt.getOrNull(listSplit$default14, 0);
                if (str10 == null) {
                    str10 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                }
                str11 = (String) CollectionsKt.getOrNull(listSplit$default14, 1);
                if (str11 == null) {
                    str11 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                }
                e.a aVar118 = e.a;
                objN = mVarA2.N();
                aVar = m.a;
                if (objN == aVar.a()) {
                    objN = new Function1() { // from class: o30.a
                        public final Object invoke(Object obj) {
                            return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$0$0((g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                e eVarE117 = u.e(aVar118, true, (Function1) objN);
                if ((57344 & i10) == 16384) {
                }
                objN2 = mVarA2.N();
                if (z2) {
                    objN2 = new Function1() { // from class: o30.b
                        public final Object invoke(Object obj) {
                            return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: o30.b
                        public final Object invoke(Object obj) {
                            return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                }
                e eVarC14 = u.c(eVarE117, (Function1) objN2);
                d0 d0VarB14 = c3.b(j.a.j(), b2.e.a.l(), mVarA2, 0);
                iHashCode = Long.hashCode(h.b(mVarA2, 0));
                i0 i0VarF14 = mVarA2.f();
                e eVarE118 = c.e(mVarA2, eVarC14);
                g.a aVar119 = g.k0;
                function0A = aVar119.a();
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
                z4.b(mVarA, d0VarB14, aVar119.e());
                z4.b(mVarA, i0VarF14, aVar119.g());
                function2B = aVar119.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE118, aVar119.f());
                androidx.compose.foundation.layout.g3 g3Var11116 = androidx.compose.foundation.layout.g3.a;
                String str1118 = str9;
                String str1119 = str8;
                mVar2 = mVarA2;
                oa.l(str10, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, disneyUnevenCurrencyTextStyleBig, mVar2, 0, (i10 << 12) & 3670016, 65534);
                g3 g3Var11117 = disneyUnevenCurrencyTextStyleBig;
                g3 g3Var11118 = disneyUnevenCurrencyTextStyleSmall;
                oa.l(str1119 + str11, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var11118, mVar2, 0, (i10 << 9) & 3670016, 65534);
                mVar2.i();
                if (w.P()) {
                    w.X();
                }
                g3Var5 = g3Var11117;
                str6 = str1119;
                g3Var6 = g3Var11118;
                str7 = str1118;
            } else {
                mVar2 = mVarA2;
                mVar2.n();
                str6 = str4;
                g3Var5 = g3Var3;
                g3Var6 = g3Var4;
                str7 = str5;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: o30.c
                    public final Object invoke(Object obj, Object obj2) {
                        return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$3(str, str6, g3Var5, g3Var6, str7, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        g3Var4 = g3Var2;
        i8 = i2 & 16;
        if (i8 != 0) {
            if ((i & 24576) == 0) {
                str5 = str3;
                if (mVarA2.changed(str5)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            i10 = i3;
            if ((i10 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i10 & 1)) {
                if (i11 != 0) {
                    str8 = ".";
                } else {
                    str8 = str4;
                }
                if (i4 != 0) {
                    disneyUnevenCurrencyTextStyleBig = ThemeKt.getDisneyUnevenCurrencyTextStyleBig();
                } else {
                    disneyUnevenCurrencyTextStyleBig = g3Var3;
                }
                if (i6 != 0) {
                    disneyUnevenCurrencyTextStyleSmall = ThemeKt.getDisneyUnevenCurrencyTextStyleSmall();
                } else {
                    disneyUnevenCurrencyTextStyleSmall = g3Var4;
                }
                if (i8 != 0) {
                    str9 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                } else {
                    str9 = str5;
                }
                if (w.P()) {
                    w.Y(268932456, i10, -1, "com.disney.wdpro.opp.dine.mvvm.core.components.DisneyUnevenCurrencyText (DisneyUnevenCurrencyText.kt:26)");
                }
                List listSplit$default15 = StringsKt.split$default(str, new String[]{str8}, false, 0, 6, (Object) null);
                str10 = (String) CollectionsKt.getOrNull(listSplit$default15, 0);
                if (str10 == null) {
                    str10 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                }
                str11 = (String) CollectionsKt.getOrNull(listSplit$default15, 1);
                if (str11 == null) {
                    str11 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                }
                e.a aVar1110 = e.a;
                objN = mVarA2.N();
                aVar = m.a;
                if (objN == aVar.a()) {
                    objN = new Function1() { // from class: o30.a
                        public final Object invoke(Object obj) {
                            return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$0$0((g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                e eVarE119 = u.e(aVar1110, true, (Function1) objN);
                if ((57344 & i10) == 16384) {
                }
                objN2 = mVarA2.N();
                if (z2) {
                    objN2 = new Function1() { // from class: o30.b
                        public final Object invoke(Object obj) {
                            return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: o30.b
                        public final Object invoke(Object obj) {
                            return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                }
                e eVarC15 = u.c(eVarE119, (Function1) objN2);
                d0 d0VarB15 = c3.b(j.a.j(), b2.e.a.l(), mVarA2, 0);
                iHashCode = Long.hashCode(h.b(mVarA2, 0));
                i0 i0VarF15 = mVarA2.f();
                e eVarE1110 = c.e(mVarA2, eVarC15);
                g.a aVar1111 = g.k0;
                function0A = aVar1111.a();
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
                z4.b(mVarA, d0VarB15, aVar1111.e());
                z4.b(mVarA, i0VarF15, aVar1111.g());
                function2B = aVar1111.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE1110, aVar1111.f());
                androidx.compose.foundation.layout.g3 g3Var11119 = androidx.compose.foundation.layout.g3.a;
                String str11110 = str9;
                String str11111 = str8;
                mVar2 = mVarA2;
                oa.l(str10, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, disneyUnevenCurrencyTextStyleBig, mVar2, 0, (i10 << 12) & 3670016, 65534);
                g3 g3Var111110 = disneyUnevenCurrencyTextStyleBig;
                g3 g3Var111111 = disneyUnevenCurrencyTextStyleSmall;
                oa.l(str11111 + str11, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var111111, mVar2, 0, (i10 << 9) & 3670016, 65534);
                mVar2.i();
                if (w.P()) {
                    w.X();
                }
                g3Var5 = g3Var111110;
                str6 = str11111;
                g3Var6 = g3Var111111;
                str7 = str11110;
            } else {
                mVar2 = mVarA2;
                mVar2.n();
                str6 = str4;
                g3Var5 = g3Var3;
                g3Var6 = g3Var4;
                str7 = str5;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: o30.c
                    public final Object invoke(Object obj, Object obj2) {
                        return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$3(str, str6, g3Var5, g3Var6, str7, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        str5 = str3;
        i10 = i3;
        if ((i10 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i10 & 1)) {
            if (i11 != 0) {
                str8 = ".";
            } else {
                str8 = str4;
            }
            if (i4 != 0) {
                disneyUnevenCurrencyTextStyleBig = ThemeKt.getDisneyUnevenCurrencyTextStyleBig();
            } else {
                disneyUnevenCurrencyTextStyleBig = g3Var3;
            }
            if (i6 != 0) {
                disneyUnevenCurrencyTextStyleSmall = ThemeKt.getDisneyUnevenCurrencyTextStyleSmall();
            } else {
                disneyUnevenCurrencyTextStyleSmall = g3Var4;
            }
            if (i8 != 0) {
                str9 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            } else {
                str9 = str5;
            }
            if (w.P()) {
                w.Y(268932456, i10, -1, "com.disney.wdpro.opp.dine.mvvm.core.components.DisneyUnevenCurrencyText (DisneyUnevenCurrencyText.kt:26)");
            }
            List listSplit$default16 = StringsKt.split$default(str, new String[]{str8}, false, 0, 6, (Object) null);
            str10 = (String) CollectionsKt.getOrNull(listSplit$default16, 0);
            if (str10 == null) {
                str10 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            }
            str11 = (String) CollectionsKt.getOrNull(listSplit$default16, 1);
            if (str11 == null) {
                str11 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            }
            e.a aVar1112 = e.a;
            objN = mVarA2.N();
            aVar = m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: o30.a
                    public final Object invoke(Object obj) {
                        return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$0$0((g0) obj);
                    }
                };
                mVarA2.G(objN);
            }
            e eVarE1111 = u.e(aVar1112, true, (Function1) objN);
            if ((57344 & i10) == 16384) {
            }
            objN2 = mVarA2.N();
            if (z2) {
                objN2 = new Function1() { // from class: o30.b
                    public final Object invoke(Object obj) {
                        return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                    }
                };
                mVarA2.G(objN2);
            } else {
                objN2 = new Function1() { // from class: o30.b
                    public final Object invoke(Object obj) {
                        return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$1$0(str9, (g0) obj);
                    }
                };
                mVarA2.G(objN2);
            }
            e eVarC16 = u.c(eVarE1111, (Function1) objN2);
            d0 d0VarB16 = c3.b(j.a.j(), b2.e.a.l(), mVarA2, 0);
            iHashCode = Long.hashCode(h.b(mVarA2, 0));
            i0 i0VarF16 = mVarA2.f();
            e eVarE1112 = c.e(mVarA2, eVarC16);
            g.a aVar1113 = g.k0;
            function0A = aVar1113.a();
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
            z4.b(mVarA, d0VarB16, aVar1113.e());
            z4.b(mVarA, i0VarF16, aVar1113.g());
            function2B = aVar1113.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE1112, aVar1113.f());
            androidx.compose.foundation.layout.g3 g3Var111112 = androidx.compose.foundation.layout.g3.a;
            String str11112 = str9;
            String str11113 = str8;
            mVar2 = mVarA2;
            oa.l(str10, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, disneyUnevenCurrencyTextStyleBig, mVar2, 0, (i10 << 12) & 3670016, 65534);
            g3 g3Var111113 = disneyUnevenCurrencyTextStyleBig;
            g3 g3Var111114 = disneyUnevenCurrencyTextStyleSmall;
            oa.l(str11113 + str11, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var111114, mVar2, 0, (i10 << 9) & 3670016, 65534);
            mVar2.i();
            if (w.P()) {
                w.X();
            }
            g3Var5 = g3Var111113;
            str6 = str11113;
            g3Var6 = g3Var111114;
            str7 = str11112;
        } else {
            mVar2 = mVarA2;
            mVar2.n();
            str6 = str4;
            g3Var5 = g3Var3;
            g3Var6 = g3Var4;
            str7 = str5;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: o30.c
                public final Object invoke(Object obj, Object obj2) {
                    return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText$lambda$3(str, str6, g3Var5, g3Var6, str7, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisneyUnevenCurrencyText$lambda$0$0(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisneyUnevenCurrencyText$lambda$1$0(String str, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisneyUnevenCurrencyText$lambda$3(String str, String str2, g3 g3Var, g3 g3Var2, String str3, int i, int i2, m mVar, int i3) {
        DisneyUnevenCurrencyText(str, str2, g3Var, g3Var2, str3, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void DisneyUnevenCurrencyTextPreview(@Nullable m mVar, final int i) {
        m mVarA = mVar.A(271560139);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(271560139, i, -1, "com.disney.wdpro.opp.dine.mvvm.core.components.DisneyUnevenCurrencyTextPreview (DisneyUnevenCurrencyText.kt:47)");
            }
            DisneyUnevenCurrencyText("$3.99", null, null, null, null, mVarA, 6, 30);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: o30.d
                public final Object invoke(Object obj, Object obj2) {
                    return DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyTextPreview$lambda$0(i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisneyUnevenCurrencyTextPreview$lambda$0(int i, m mVar, int i2) {
        DisneyUnevenCurrencyTextPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
