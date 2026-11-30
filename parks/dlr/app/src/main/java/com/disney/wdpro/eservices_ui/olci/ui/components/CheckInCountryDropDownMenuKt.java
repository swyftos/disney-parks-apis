package com.disney.wdpro.eservices_ui.olci.ui.components;

import com.disney.wdpro.eservices_ui.commons.R;
import com.disney.wdpro.eservices_ui.commons.dto.Country;
import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ThemeKt;
import com.disney.wdpro.eservices_ui.olci.ui.theme.TypeKt;
import i1.jg;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0081\u0001\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u000f\u0010\u0013\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", "value", "label", "", "Lcom/disney/wdpro/eservices_ui/commons/dto/Country;", "options", "", "expanded", "Lkotlin/Function1;", "", "onExpandChange", "Lkotlin/Function0;", "onDismiss", "onValueChange", "errorText", "CountryDropdownMenu", "(Landroidx/compose/ui/e;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ln1/m;II)V", "CountryDropdownMenuPreview", "(Ln1/m;I)V", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInCountryDropDownMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInCountryDropDownMenu.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInCountryDropDownMenuKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,102:1\n295#2,2:103\n1869#2:111\n1870#2:118\n1282#3,6:105\n1282#3,6:112\n*S KotlinDebug\n*F\n+ 1 CheckInCountryDropDownMenu.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInCountryDropDownMenuKt\n*L\n42#1:103,2\n61#1:111\n61#1:118\n43#1:105,6\n70#1:112,6\n*E\n"})
public final class CheckInCountryDropDownMenuKt {
    /* JADX WARN: Code duplicated, block: B:76:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0101  */
    /* JADX WARN: Code duplicated, block: B:82:0x0105  */
    /* JADX WARN: Code duplicated, block: B:84:0x0108  */
    /* JADX WARN: Code duplicated, block: B:85:0x010b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0112  */
    /* JADX WARN: Code duplicated, block: B:91:0x014a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0150  */
    /* JADX WARN: Code duplicated, block: B:97:0x015c  */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    public static final void CountryDropdownMenu(@Nullable androidx.compose.ui.e eVar, @NotNull final String str, @NotNull final String str2, @NotNull final List<Country> list, final boolean z, @NotNull final Function1<? super Boolean, Unit> function1, @NotNull final Function0<Unit> function0, @NotNull final Function1<? super String, Unit> function2, @Nullable String str3, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        boolean z2;
        String str4;
        boolean z3;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        final String str5;
        n1.w3 w3VarC;
        final androidx.compose.ui.e eVar4;
        final String str6;
        Intrinsics.checkNotNullParameter(str, "value");
        Intrinsics.checkNotNullParameter(str2, "label");
        Intrinsics.checkNotNullParameter(list, "options");
        Intrinsics.checkNotNullParameter(function1, "onExpandChange");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Intrinsics.checkNotNullParameter(function2, "onValueChange");
        n1.m mVarA = mVar.A(1129203545);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(list) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            z2 = z;
            i3 |= mVarA.t(z2) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        } else {
            z2 = z;
        }
        if ((196608 & i) == 0) {
            i3 |= mVarA.P(function1) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= mVarA.P(function0) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= mVarA.P(function2) ? 8388608 : 4194304;
        }
        int i5 = i2 & 256;
        if (i5 == 0) {
            if ((100663296 & i) == 0) {
                str4 = str3;
                i3 |= mVarA.changed(str4) ? 67108864 : 33554432;
            }
            if ((i3 & 38347923) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA.e(z3, i3 & 1)) {
                if (i4 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i5 != 0) {
                    str6 = null;
                } else {
                    str6 = str4;
                }
                if (n1.w.P()) {
                    n1.w.Y(1129203545, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CountryDropdownMenu (CheckInCountryDropDownMenu.kt:34)");
                }
                final boolean z4 = z2;
                androidx.compose.ui.e eVar5 = eVar4;
                str4 = str6;
                int i6 = i3 >> 12;
                mVar2 = mVarA;
                androidx.compose.material3.e.h(z, function1, (androidx.compose.ui.e) null, v1.v.e(-73853073, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.w0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CheckInCountryDropDownMenuKt.CountryDropdownMenu$lambda$0(list, eVar4, str6, str2, z4, function0, str, function2, (androidx.compose.material3.c) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVar2, (i6 & 14) | 3072 | (i6 & 112), 4);
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar5;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
            }
            str5 = str4;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.x0
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInCountryDropDownMenuKt.CountryDropdownMenu$lambda$1(eVar3, str, str2, list, z, function1, function0, function2, str5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 100663296;
        str4 = str3;
        if ((i3 & 38347923) != 38347922) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (mVarA.e(z3, i3 & 1)) {
            if (i4 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (i5 != 0) {
                str6 = null;
            } else {
                str6 = str4;
            }
            if (n1.w.P()) {
                n1.w.Y(1129203545, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CountryDropdownMenu (CheckInCountryDropDownMenu.kt:34)");
            }
            final boolean z5 = z2;
            androidx.compose.ui.e eVar6 = eVar4;
            str4 = str6;
            int i7 = i3 >> 12;
            mVar2 = mVarA;
            androidx.compose.material3.e.h(z, function1, (androidx.compose.ui.e) null, v1.v.e(-73853073, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.w0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInCountryDropDownMenuKt.CountryDropdownMenu$lambda$0(list, eVar4, str6, str2, z5, function0, str, function2, (androidx.compose.material3.c) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVar2, (i7 & 14) | 3072 | (i7 & 112), 4);
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar6;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        str5 = str4;
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.x0
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInCountryDropDownMenuKt.CountryDropdownMenu$lambda$1(eVar3, str, str2, list, z, function1, function0, function2, str5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CountryDropdownMenu$lambda$0(final List list, androidx.compose.ui.e eVar, final String str, String str2, final boolean z, Function0 function0, String str3, final Function1 function1, androidx.compose.material3.c cVar, n1.m mVar, int i) {
        int i2;
        Object next;
        Intrinsics.checkNotNullParameter(cVar, "$this$ExposedDropdownMenuBox");
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? mVar.changed(cVar) : mVar.P(cVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVar.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-73853073, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CountryDropdownMenu.<anonymous> (CheckInCountryDropDownMenu.kt:40)");
            }
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!StringsKt.equals(((Country) next).getCode(), str3, true));
            Country country = (Country) next;
            String name = country != null ? country.getName() : null;
            if (name == null) {
                name = "";
            }
            String str4 = name;
            androidx.compose.ui.e eVarL = androidx.compose.material3.c.l(cVar, eVar, androidx.compose.material3.b.b.b(), false, 2, (Object) null);
            boolean zB = fb.m.b(str);
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.y0
                    public final Object invoke(Object obj) {
                        return CheckInCountryDropDownMenuKt.CountryDropdownMenu$lambda$0$1$0((String) obj);
                    }
                };
                mVar.G(objN);
            }
            CheckInTextFieldKt.CheckInTextField(str4, (Function1) objN, eVarL, str2, zB, null, v1.v.e(99117506, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.z0
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInCountryDropDownMenuKt.CountryDropdownMenu$lambda$0$2(str, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), true, v1.v.e(962887620, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.a1
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInCountryDropDownMenuKt.CountryDropdownMenu$lambda$0$3(z, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), null, false, null, null, mVar, 114819120, 0, 7712);
            cVar.d(z, function0, androidx.compose.foundation.h.d(androidx.compose.ui.e.a, androidx.compose.ui.graphics.i0.b.k(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), (androidx.compose.foundation.w2) null, false, (androidx.compose.ui.graphics.x1) null, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.foundation.t) null, v1.v.e(-1859658707, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.b1
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInCountryDropDownMenuKt.CountryDropdownMenu$lambda$0$4(list, function1, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar, 54), mVar, 384, (androidx.compose.material3.c.a << 3) | 6 | ((i2 << 3) & 112), 1016);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CountryDropdownMenu$lambda$0$1$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CountryDropdownMenu$lambda$0$2(String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(99117506, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CountryDropdownMenu.<anonymous>.<anonymous> (CheckInCountryDropDownMenu.kt:51)");
            }
            if (fb.m.b(str)) {
                mVar.s(762644444);
                CheckInTextFieldKt.SupportingError(str, mVar, 0, 0);
            } else {
                mVar.s(-2129786016);
            }
            mVar.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CountryDropdownMenu$lambda$0$3(boolean z, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(962887620, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CountryDropdownMenu.<anonymous>.<anonymous> (CheckInCountryDropDownMenu.kt:47)");
            }
            CheckInDropDownMenuKt.CustomDropDownTrailingIcon(z, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CountryDropdownMenu$lambda$0$4(List list, final Function1 function1, androidx.compose.foundation.layout.f0 f0Var, n1.m mVar, int i) {
        n1.m mVar2 = mVar;
        Intrinsics.checkNotNullParameter(f0Var, "$this$ExposedDropdownMenu");
        if (mVar2.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1859658707, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CountryDropdownMenu.<anonymous>.<anonymous> (CheckInCountryDropDownMenu.kt:60)");
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final Country country = (Country) it.next();
                v1.b bVarE = v1.v.e(-464855108, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.u0
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInCountryDropDownMenuKt.CountryDropdownMenu$lambda$0$4$0$0(country, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVar2, 54);
                boolean zChanged = mVar2.changed(function1) | mVar2.P(country);
                Object objN = mVar2.N();
                if (zChanged || objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.v0
                        public final Object invoke() {
                            return CheckInCountryDropDownMenuKt.CountryDropdownMenu$lambda$0$4$0$1$0(function1, country);
                        }
                    };
                    mVar2.G(objN);
                }
                i1.o.e(bVarE, (Function0) objN, (androidx.compose.ui.e) null, (Function2) null, (Function2) null, false, (i1.g8) null, (androidx.compose.foundation.layout.s2) null, (f0.m) null, mVar2, 6, 508);
                mVar2 = mVar;
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CountryDropdownMenu$lambda$0$4$0$0(Country country, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-464855108, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CountryDropdownMenu.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CheckInCountryDropDownMenu.kt:63)");
            }
            jg.j(country.getName(), (androidx.compose.ui.e) null, e3.a.a(R.color.vista_outline_text_field_label, mVar, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().c(), mVar, 0, 0, 131066);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CountryDropdownMenu$lambda$0$4$0$1$0(Function1 function1, Country country) {
        function1.invoke(country.getCode());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CountryDropdownMenu$lambda$1(androidx.compose.ui.e eVar, String str, String str2, List list, boolean z, Function1 function1, Function0 function0, Function1 function2, String str3, int i, int i2, n1.m mVar, int i3) {
        CountryDropdownMenu(eVar, str, str2, list, z, function1, function0, function2, str3, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void CountryDropdownMenuPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1114871911);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1114871911, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CountryDropdownMenuPreview (CheckInCountryDropDownMenu.kt:81)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInCountryDropDownMenuKt.INSTANCE.m312getLambda$99719056$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.t0
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInCountryDropDownMenuKt.CountryDropdownMenuPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CountryDropdownMenuPreview$lambda$0(int i, n1.m mVar, int i2) {
        CountryDropdownMenuPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
