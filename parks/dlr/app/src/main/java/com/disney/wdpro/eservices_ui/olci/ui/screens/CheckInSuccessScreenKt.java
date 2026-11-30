package com.disney.wdpro.eservices_ui.olci.ui.screens;

import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInButtonKt;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ThemeKt;
import com.disney.wdpro.eservices_ui.olci.ui.theme.TypeKt;
import com.disney.wdpro.eservices_ui.olci.utils.StringUtils;
import i1.jg;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u001aK\u0010\n\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a/\u0010\f\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000f\u0010\u0010\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"", "title", "guestName", "buttonTitle", "Landroidx/compose/ui/e;", "modifier", "description", "Lkotlin/Function0;", "", "onClick", "CheckInSuccessScreen", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/e;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "CheckInSuccessButton", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;Ln1/m;II)V", "CheckInSuccessScreenPreview", "(Ln1/m;I)V", "CheckInAlreadyCheckInPreview", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInSuccessScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInSuccessScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/CheckInSuccessScreenKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,130:1\n113#2:131\n113#2:202\n113#2:203\n113#2:204\n113#2:213\n113#2:251\n87#3:132\n84#3,9:133\n87#3,6:169\n94#3:208\n94#3:212\n87#3:214\n84#3,9:215\n94#3:255\n80#4,6:142\n87#4,3:157\n90#4,2:166\n80#4,6:175\n87#4,3:190\n90#4,2:199\n94#4:207\n94#4:211\n80#4,6:224\n87#4,3:239\n90#4,2:248\n94#4:254\n391#5,9:148\n400#5:168\n391#5,9:181\n400#5:201\n401#5,2:205\n401#5,2:209\n391#5,9:230\n400#5:250\n401#5,2:252\n4360#6,6:160\n4360#6,6:193\n4360#6,6:242\n*S KotlinDebug\n*F\n+ 1 CheckInSuccessScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/CheckInSuccessScreenKt\n*L\n42#1:131\n54#1:202\n56#1:203\n67#1:204\n92#1:213\n99#1:251\n38#1:132\n38#1:133,9\n44#1:169,6\n44#1:208\n38#1:212\n89#1:214\n89#1:215,9\n89#1:255\n38#1:142,6\n38#1:157,3\n38#1:166,2\n44#1:175,6\n44#1:190,3\n44#1:199,2\n44#1:207\n38#1:211\n89#1:224,6\n89#1:239,3\n89#1:248,2\n89#1:254\n38#1:148,9\n38#1:168\n44#1:181,9\n44#1:201\n44#1:205,2\n38#1:209,2\n89#1:230,9\n89#1:250\n89#1:252,2\n38#1:160,6\n44#1:193,6\n89#1:242,6\n*E\n"})
public final class CheckInSuccessScreenKt {
    private static final void CheckInAlreadyCheckInPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(624881461);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(624881461, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInAlreadyCheckInPreview (CheckInSuccessScreen.kt:119)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInSuccessScreenKt.INSTANCE.m343getLambda$378002882$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.a8
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInSuccessScreenKt.CheckInAlreadyCheckInPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInAlreadyCheckInPreview$lambda$0(int i, n1.m mVar, int i2) {
        CheckInAlreadyCheckInPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:55:0x013c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0141  */
    /* JADX WARN: Code duplicated, block: B:60:0x014b  */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    private static final void CheckInSuccessButton(final String str, final Function0<Unit> function0, androidx.compose.ui.e eVar, n1.m mVar, final int i, final int i2) {
        String str2;
        int i3;
        Function0<Unit> function1;
        androidx.compose.ui.e eVar2;
        boolean z;
        final androidx.compose.ui.e eVar3;
        n1.w3 w3VarC;
        androidx.compose.ui.e eVar4;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        n1.m mVarA2 = mVar.A(1507077173);
        if ((i & 6) == 0) {
            str2 = str;
            i3 = (mVarA2.changed(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i3 = i;
        }
        if ((i & 48) == 0) {
            function1 = function0;
            i3 |= mVarA2.P(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                eVar2 = eVar;
                i3 |= mVarA2.changed(eVar2) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i4 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(1507077173, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInSuccessButton (CheckInSuccessScreen.kt:87)");
                }
                androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.p2.r(androidx.compose.foundation.layout.i3.h(eVar4, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(16), 7, (Object) null);
                x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarR);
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
                mVarA = n1.z4.a(mVarA2);
                n1.z4.b(mVarA, d0VarA, aVar.e());
                n1.z4.b(mVarA, i0VarF, aVar.g());
                function2B = aVar.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                n1.z4.b(mVarA, eVarE, aVar.f());
                androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                CheckInButtonKt.CheckInButton(function1, str2, androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(androidx.compose.ui.e.a, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), x3.h.h(56)), null, mVarA2, ((i3 >> 3) & 14) | 384 | ((i3 << 3) & 112), 8);
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar4;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.c8
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInSuccessScreenKt.CheckInSuccessButton$lambda$1(str, function0, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        eVar2 = eVar;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i3 & 1)) {
            if (i4 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (n1.w.P()) {
                n1.w.Y(1507077173, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInSuccessButton (CheckInSuccessScreen.kt:87)");
            }
            androidx.compose.ui.e eVarR2 = androidx.compose.foundation.layout.p2.r(androidx.compose.foundation.layout.i3.h(eVar4, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(16), 7, (Object) null);
            x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarR2);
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
            mVarA = n1.z4.a(mVarA2);
            n1.z4.b(mVarA, d0VarA2, aVar2.e());
            n1.z4.b(mVarA, i0VarF2, aVar2.g());
            function2B = aVar2.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE2, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
            CheckInButtonKt.CheckInButton(function1, str2, androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(androidx.compose.ui.e.a, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), x3.h.h(56)), null, mVarA2, ((i3 >> 3) & 14) | 384 | ((i3 << 3) & 112), 8);
            mVarA2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar4;
        } else {
            mVarA2.n();
            eVar3 = eVar2;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.c8
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInSuccessScreenKt.CheckInSuccessButton$lambda$1(str, function0, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInSuccessButton$lambda$1(String str, Function0 function0, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        CheckInSuccessButton(str, function0, eVar, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0329  */
    /* JADX WARN: Code duplicated, block: B:105:0x0337  */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0077  */
    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0080  */
    /* JADX WARN: Code duplicated, block: B:43:0x0088  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0093  */
    /* JADX WARN: Code duplicated, block: B:50:0x0099  */
    /* JADX WARN: Code duplicated, block: B:51:0x009c  */
    /* JADX WARN: Code duplicated, block: B:55:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:71:0x011b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0127  */
    /* JADX WARN: Code duplicated, block: B:75:0x012b  */
    /* JADX WARN: Code duplicated, block: B:78:0x014a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0158  */
    /* JADX WARN: Code duplicated, block: B:83:0x01af  */
    /* JADX WARN: Code duplicated, block: B:86:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:87:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:90:0x01de  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:95:0x029f  */
    /* JADX WARN: Code duplicated, block: B:96:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:99:0x0322  */
    public static final void CheckInSuccessScreen(@NotNull final String str, @NotNull final String str2, @NotNull final String str3, @Nullable androidx.compose.ui.e eVar, @Nullable String str4, @NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        int i4;
        String str5;
        int i5;
        boolean z;
        n1.m mVar2;
        final androidx.compose.ui.e eVar2;
        final String str6;
        n1.w3 w3VarC;
        androidx.compose.ui.e eVar3;
        String str7;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        androidx.compose.ui.e.a aVar;
        int iHashCode2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        u3.j.a aVar2;
        int i6;
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "guestName");
        Intrinsics.checkNotNullParameter(str3, "buttonTitle");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        n1.m mVarA3 = mVar.A(-1449410928);
        if ((i & 6) == 0) {
            i3 = (mVarA3.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA3.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA3.changed(str3) ? 256 : 128;
        }
        int i7 = i2 & 8;
        if (i7 == 0) {
            if ((i & 3072) == 0) {
                i3 |= mVarA3.changed(eVar) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    str5 = str4;
                    if (mVarA3.changed(str5)) {
                        i5 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                if ((196608 & i) == 0) {
                    if (mVarA3.P(function0)) {
                        i6 = 131072;
                    } else {
                        i6 = 65536;
                    }
                    i3 |= i6;
                }
                if ((74899 & i3) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA3.e(z, i3 & 1)) {
                    if (i7 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i4 != 0) {
                        str7 = null;
                    } else {
                        str7 = str5;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1449410928, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInSuccessScreen (CheckInSuccessScreen.kt:36)");
                    }
                    float f = 16;
                    androidx.compose.ui.e eVarP = androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.f(eVar3, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), e3.a.a(R.color.vista_on_primary, mVarA3, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), x3.h.h(f), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null);
                    androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
                    androidx.compose.foundation.layout.j.m mVarK = jVar.k();
                    b2.e.a aVar3 = b2.e.a;
                    x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(mVarK, aVar3.k(), mVarA3, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF = mVarA3.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA3, eVarP);
                    z2.g.a aVar4 = z2.g.k0;
                    function0A = aVar4.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = n1.z4.a(mVarA3);
                    n1.z4.b(mVarA, d0VarA, aVar4.e());
                    n1.z4.b(mVarA, i0VarF, aVar4.g());
                    function2B = aVar4.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    n1.z4.b(mVarA, eVarE, aVar4.f());
                    androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                    b2.e.b bVarG = aVar3.g();
                    androidx.compose.foundation.layout.j.f fVarE = jVar.e();
                    aVar = androidx.compose.ui.e.a;
                    androidx.compose.ui.e eVarH = androidx.compose.foundation.layout.i3.h(androidx.compose.foundation.layout.f0.c(g0Var, aVar, 1.0f, false, 2, (Object) null), ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null);
                    x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(fVarE, bVarG, mVarA3, 54);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF2 = mVarA3.f();
                    androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA3, eVarH);
                    function0A2 = aVar4.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = n1.z4.a(mVarA3);
                    n1.z4.b(mVarA2, d0VarA2, aVar4.e());
                    n1.z4.b(mVarA2, i0VarF2, aVar4.g());
                    function2B2 = aVar4.b();
                    if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    n1.z4.b(mVarA2, eVarE2, aVar4.f());
                    androidx.compose.ui.e eVar4 = eVar3;
                    int i8 = i3;
                    androidx.compose.foundation.d1.c(e3.d.c(R.drawable.image_check_in_success, mVarA3, 0), (String) null, androidx.compose.foundation.layout.i3.r(aVar, x3.h.h(200)), (b2.e) null, (x2.h) null, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.ui.graphics.j0) null, mVarA3, 432, 120);
                    androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(f)), mVarA3, 6);
                    String staticString = StringUtils.INSTANCE.formatStaticString(str, str2);
                    long jA = e3.a.a(R.color.vista_on_surface, mVarA3, 0);
                    j3.g3 g3VarU = TypeKt.getVistaTypography().u();
                    aVar2 = u3.j.b;
                    jg.j(staticString, (androidx.compose.ui.e) null, jA, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(aVar2.a()), 0L, 0, false, 0, 0, (Function1) null, g3VarU, mVarA3, 0, 0, 130042);
                    if (str7 == null) {
                        mVarA3.s(-1279325796);
                        mVarA3.q();
                        mVar2 = mVarA3;
                        str5 = str7;
                    } else {
                        mVarA3.s(-1279325795);
                        androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(12)), mVarA3, 6);
                        mVar2 = mVarA3;
                        String str8 = str7;
                        jg.j(str8, (androidx.compose.ui.e) null, e3.a.a(R.color.vista_on_surface_variant, mVarA3, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(aVar2.a()), 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().c(), mVar2, 0, 0, 130042);
                        str5 = str8;
                        Unit unit = Unit.INSTANCE;
                        mVar2.q();
                    }
                    mVar2.i();
                    CheckInSuccessButton(str3, function0, null, mVar2, ((i8 >> 6) & 14) | ((i8 >> 12) & 112), 4);
                    mVar2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar2 = eVar4;
                } else {
                    mVar2 = mVarA3;
                    mVar2.n();
                    eVar2 = eVar;
                }
                str6 = str5;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.z7
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInSuccessScreenKt.CheckInSuccessScreen$lambda$1(str, str2, str3, eVar2, str6, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            str5 = str4;
            if ((196608 & i) == 0) {
                if (mVarA3.P(function0)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                i3 |= i6;
            }
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA3.e(z, i3 & 1)) {
                if (i7 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar;
                }
                if (i4 != 0) {
                    str7 = null;
                } else {
                    str7 = str5;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1449410928, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInSuccessScreen (CheckInSuccessScreen.kt:36)");
                }
                float f2 = 16;
                androidx.compose.ui.e eVarP2 = androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.f(eVar3, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), e3.a.a(R.color.vista_on_primary, mVarA3, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), x3.h.h(f2), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null);
                androidx.compose.foundation.layout.j jVar2 = androidx.compose.foundation.layout.j.a;
                androidx.compose.foundation.layout.j.m mVarK2 = jVar2.k();
                b2.e.a aVar5 = b2.e.a;
                x2.d0 d0VarA3 = androidx.compose.foundation.layout.c0.a(mVarK2, aVar5.k(), mVarA3, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF3 = mVarA3.f();
                androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA3, eVarP2);
                z2.g.a aVar6 = z2.g.k0;
                function0A = aVar6.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = n1.z4.a(mVarA3);
                n1.z4.b(mVarA, d0VarA3, aVar6.e());
                n1.z4.b(mVarA, i0VarF3, aVar6.g());
                function2B = aVar6.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                n1.z4.b(mVarA, eVarE3, aVar6.f());
                androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
                b2.e.b bVarG2 = aVar5.g();
                androidx.compose.foundation.layout.j.f fVarE2 = jVar2.e();
                aVar = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarH2 = androidx.compose.foundation.layout.i3.h(androidx.compose.foundation.layout.f0.c(g0Var2, aVar, 1.0f, false, 2, (Object) null), ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null);
                x2.d0 d0VarA4 = androidx.compose.foundation.layout.c0.a(fVarE2, bVarG2, mVarA3, 54);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF4 = mVarA3.f();
                androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA3, eVarH2);
                function0A2 = aVar6.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = n1.z4.a(mVarA3);
                n1.z4.b(mVarA2, d0VarA4, aVar6.e());
                n1.z4.b(mVarA2, i0VarF4, aVar6.g());
                function2B2 = aVar6.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                n1.z4.b(mVarA2, eVarE4, aVar6.f());
                androidx.compose.ui.e eVar5 = eVar3;
                int i9 = i3;
                androidx.compose.foundation.d1.c(e3.d.c(R.drawable.image_check_in_success, mVarA3, 0), (String) null, androidx.compose.foundation.layout.i3.r(aVar, x3.h.h(200)), (b2.e) null, (x2.h) null, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.ui.graphics.j0) null, mVarA3, 432, 120);
                androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(f2)), mVarA3, 6);
                String staticString2 = StringUtils.INSTANCE.formatStaticString(str, str2);
                long jA2 = e3.a.a(R.color.vista_on_surface, mVarA3, 0);
                j3.g3 g3VarU2 = TypeKt.getVistaTypography().u();
                aVar2 = u3.j.b;
                jg.j(staticString2, (androidx.compose.ui.e) null, jA2, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(aVar2.a()), 0L, 0, false, 0, 0, (Function1) null, g3VarU2, mVarA3, 0, 0, 130042);
                if (str7 == null) {
                    mVarA3.s(-1279325796);
                    mVarA3.q();
                    mVar2 = mVarA3;
                    str5 = str7;
                } else {
                    mVarA3.s(-1279325795);
                    androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(12)), mVarA3, 6);
                    mVar2 = mVarA3;
                    String str9 = str7;
                    jg.j(str9, (androidx.compose.ui.e) null, e3.a.a(R.color.vista_on_surface_variant, mVarA3, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(aVar2.a()), 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().c(), mVar2, 0, 0, 130042);
                    str5 = str9;
                    Unit unit2 = Unit.INSTANCE;
                    mVar2.q();
                }
                mVar2.i();
                CheckInSuccessButton(str3, function0, null, mVar2, ((i9 >> 6) & 14) | ((i9 >> 12) & 112), 4);
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar2 = eVar5;
            } else {
                mVar2 = mVarA3;
                mVar2.n();
                eVar2 = eVar;
            }
            str6 = str5;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.z7
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInSuccessScreenKt.CheckInSuccessScreen$lambda$1(str, str2, str3, eVar2, str6, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                str5 = str4;
                if (mVarA3.changed(str5)) {
                    i5 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if ((196608 & i) == 0) {
                if (mVarA3.P(function0)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                i3 |= i6;
            }
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA3.e(z, i3 & 1)) {
                if (i7 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar;
                }
                if (i4 != 0) {
                    str7 = null;
                } else {
                    str7 = str5;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1449410928, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInSuccessScreen (CheckInSuccessScreen.kt:36)");
                }
                float f3 = 16;
                androidx.compose.ui.e eVarP3 = androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.f(eVar3, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), e3.a.a(R.color.vista_on_primary, mVarA3, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), x3.h.h(f3), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null);
                androidx.compose.foundation.layout.j jVar3 = androidx.compose.foundation.layout.j.a;
                androidx.compose.foundation.layout.j.m mVarK3 = jVar3.k();
                b2.e.a aVar7 = b2.e.a;
                x2.d0 d0VarA5 = androidx.compose.foundation.layout.c0.a(mVarK3, aVar7.k(), mVarA3, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF5 = mVarA3.f();
                androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA3, eVarP3);
                z2.g.a aVar8 = z2.g.k0;
                function0A = aVar8.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = n1.z4.a(mVarA3);
                n1.z4.b(mVarA, d0VarA5, aVar8.e());
                n1.z4.b(mVarA, i0VarF5, aVar8.g());
                function2B = aVar8.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                n1.z4.b(mVarA, eVarE5, aVar8.f());
                androidx.compose.foundation.layout.g0 g0Var3 = androidx.compose.foundation.layout.g0.a;
                b2.e.b bVarG3 = aVar7.g();
                androidx.compose.foundation.layout.j.f fVarE3 = jVar3.e();
                aVar = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarH3 = androidx.compose.foundation.layout.i3.h(androidx.compose.foundation.layout.f0.c(g0Var3, aVar, 1.0f, false, 2, (Object) null), ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null);
                x2.d0 d0VarA6 = androidx.compose.foundation.layout.c0.a(fVarE3, bVarG3, mVarA3, 54);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF6 = mVarA3.f();
                androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA3, eVarH3);
                function0A2 = aVar8.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = n1.z4.a(mVarA3);
                n1.z4.b(mVarA2, d0VarA6, aVar8.e());
                n1.z4.b(mVarA2, i0VarF6, aVar8.g());
                function2B2 = aVar8.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                n1.z4.b(mVarA2, eVarE6, aVar8.f());
                androidx.compose.ui.e eVar6 = eVar3;
                int i10 = i3;
                androidx.compose.foundation.d1.c(e3.d.c(R.drawable.image_check_in_success, mVarA3, 0), (String) null, androidx.compose.foundation.layout.i3.r(aVar, x3.h.h(200)), (b2.e) null, (x2.h) null, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.ui.graphics.j0) null, mVarA3, 432, 120);
                androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(f3)), mVarA3, 6);
                String staticString3 = StringUtils.INSTANCE.formatStaticString(str, str2);
                long jA3 = e3.a.a(R.color.vista_on_surface, mVarA3, 0);
                j3.g3 g3VarU3 = TypeKt.getVistaTypography().u();
                aVar2 = u3.j.b;
                jg.j(staticString3, (androidx.compose.ui.e) null, jA3, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(aVar2.a()), 0L, 0, false, 0, 0, (Function1) null, g3VarU3, mVarA3, 0, 0, 130042);
                if (str7 == null) {
                    mVarA3.s(-1279325796);
                    mVarA3.q();
                    mVar2 = mVarA3;
                    str5 = str7;
                } else {
                    mVarA3.s(-1279325795);
                    androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(12)), mVarA3, 6);
                    mVar2 = mVarA3;
                    String str10 = str7;
                    jg.j(str10, (androidx.compose.ui.e) null, e3.a.a(R.color.vista_on_surface_variant, mVarA3, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(aVar2.a()), 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().c(), mVar2, 0, 0, 130042);
                    str5 = str10;
                    Unit unit3 = Unit.INSTANCE;
                    mVar2.q();
                }
                mVar2.i();
                CheckInSuccessButton(str3, function0, null, mVar2, ((i10 >> 6) & 14) | ((i10 >> 12) & 112), 4);
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar2 = eVar6;
            } else {
                mVar2 = mVarA3;
                mVar2.n();
                eVar2 = eVar;
            }
            str6 = str5;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.z7
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInSuccessScreenKt.CheckInSuccessScreen$lambda$1(str, str2, str3, eVar2, str6, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        str5 = str4;
        if ((196608 & i) == 0) {
            if (mVarA3.P(function0)) {
                i6 = 131072;
            } else {
                i6 = 65536;
            }
            i3 |= i6;
        }
        if ((74899 & i3) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA3.e(z, i3 & 1)) {
            if (i7 != 0) {
                eVar3 = androidx.compose.ui.e.a;
            } else {
                eVar3 = eVar;
            }
            if (i4 != 0) {
                str7 = null;
            } else {
                str7 = str5;
            }
            if (n1.w.P()) {
                n1.w.Y(-1449410928, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInSuccessScreen (CheckInSuccessScreen.kt:36)");
            }
            float f4 = 16;
            androidx.compose.ui.e eVarP4 = androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.f(eVar3, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), e3.a.a(R.color.vista_on_primary, mVarA3, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), x3.h.h(f4), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null);
            androidx.compose.foundation.layout.j jVar4 = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK4 = jVar4.k();
            b2.e.a aVar9 = b2.e.a;
            x2.d0 d0VarA7 = androidx.compose.foundation.layout.c0.a(mVarK4, aVar9.k(), mVarA3, 0);
            iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
            n1.i0 i0VarF7 = mVarA3.f();
            androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA3, eVarP4);
            z2.g.a aVar10 = z2.g.k0;
            function0A = aVar10.a();
            if (mVarA3.B() == null) {
                n1.h.d();
            }
            mVarA3.k();
            if (mVarA3.z()) {
                mVarA3.T(function0A);
            } else {
                mVarA3.g();
            }
            mVarA = n1.z4.a(mVarA3);
            n1.z4.b(mVarA, d0VarA7, aVar10.e());
            n1.z4.b(mVarA, i0VarF7, aVar10.g());
            function2B = aVar10.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE7, aVar10.f());
            androidx.compose.foundation.layout.g0 g0Var4 = androidx.compose.foundation.layout.g0.a;
            b2.e.b bVarG4 = aVar9.g();
            androidx.compose.foundation.layout.j.f fVarE4 = jVar4.e();
            aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarH4 = androidx.compose.foundation.layout.i3.h(androidx.compose.foundation.layout.f0.c(g0Var4, aVar, 1.0f, false, 2, (Object) null), ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null);
            x2.d0 d0VarA8 = androidx.compose.foundation.layout.c0.a(fVarE4, bVarG4, mVarA3, 54);
            iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
            n1.i0 i0VarF8 = mVarA3.f();
            androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA3, eVarH4);
            function0A2 = aVar10.a();
            if (mVarA3.B() == null) {
                n1.h.d();
            }
            mVarA3.k();
            if (mVarA3.z()) {
                mVarA3.T(function0A2);
            } else {
                mVarA3.g();
            }
            mVarA2 = n1.z4.a(mVarA3);
            n1.z4.b(mVarA2, d0VarA8, aVar10.e());
            n1.z4.b(mVarA2, i0VarF8, aVar10.g());
            function2B2 = aVar10.b();
            if (mVarA2.z()) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            } else {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            n1.z4.b(mVarA2, eVarE8, aVar10.f());
            androidx.compose.ui.e eVar7 = eVar3;
            int i11 = i3;
            androidx.compose.foundation.d1.c(e3.d.c(R.drawable.image_check_in_success, mVarA3, 0), (String) null, androidx.compose.foundation.layout.i3.r(aVar, x3.h.h(200)), (b2.e) null, (x2.h) null, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.ui.graphics.j0) null, mVarA3, 432, 120);
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(f4)), mVarA3, 6);
            String staticString4 = StringUtils.INSTANCE.formatStaticString(str, str2);
            long jA4 = e3.a.a(R.color.vista_on_surface, mVarA3, 0);
            j3.g3 g3VarU4 = TypeKt.getVistaTypography().u();
            aVar2 = u3.j.b;
            jg.j(staticString4, (androidx.compose.ui.e) null, jA4, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(aVar2.a()), 0L, 0, false, 0, 0, (Function1) null, g3VarU4, mVarA3, 0, 0, 130042);
            if (str7 == null) {
                mVarA3.s(-1279325796);
                mVarA3.q();
                mVar2 = mVarA3;
                str5 = str7;
            } else {
                mVarA3.s(-1279325795);
                androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(12)), mVarA3, 6);
                mVar2 = mVarA3;
                String str11 = str7;
                jg.j(str11, (androidx.compose.ui.e) null, e3.a.a(R.color.vista_on_surface_variant, mVarA3, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(aVar2.a()), 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().c(), mVar2, 0, 0, 130042);
                str5 = str11;
                Unit unit4 = Unit.INSTANCE;
                mVar2.q();
            }
            mVar2.i();
            CheckInSuccessButton(str3, function0, null, mVar2, ((i11 >> 6) & 14) | ((i11 >> 12) & 112), 4);
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar2 = eVar7;
        } else {
            mVar2 = mVarA3;
            mVar2.n();
            eVar2 = eVar;
        }
        str6 = str5;
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.z7
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInSuccessScreenKt.CheckInSuccessScreen$lambda$1(str, str2, str3, eVar2, str6, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInSuccessScreen$lambda$1(String str, String str2, String str3, androidx.compose.ui.e eVar, String str4, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        CheckInSuccessScreen(str, str2, str3, eVar, str4, function0, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void CheckInSuccessScreenPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(735319889);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(735319889, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInSuccessScreenPreview (CheckInSuccessScreen.kt:105)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInSuccessScreenKt.INSTANCE.m344getLambda$543957208$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.b8
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInSuccessScreenKt.CheckInSuccessScreenPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInSuccessScreenPreview$lambda$0(int i, n1.m mVar, int i2) {
        CheckInSuccessScreenPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
