package com.disney.wdpro.eservices_ui.olci.ui.components;

import com.disney.wdpro.eservices_ui.commons.R;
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
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aW\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u000f\u0010\r\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011²\u0006\u000e\u0010\u0010\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", "value", "Lkotlin/Function1;", "", "onValueChange", "label", "", "options", "errorText", "DropdownPicker", "(Landroidx/compose/ui/e;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ln1/m;II)V", "DropdownPickerPreview", "(Ln1/m;I)V", "", "expanded", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInDropdownView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInDropdownView.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInDropdownViewKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,119:1\n1282#2,6:120\n1282#2,6:126\n1282#2,6:136\n1282#2,6:142\n1282#2,6:149\n85#3:132\n117#3,2:133\n1#4:135\n1869#5:148\n1870#5:155\n*S KotlinDebug\n*F\n+ 1 CheckInDropdownView.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInDropdownViewKt\n*L\n39#1:120,6\n43#1:126,6\n49#1:136,6\n64#1:142,6\n75#1:149,6\n39#1:132\n39#1:133,2\n67#1:148\n67#1:155\n*E\n"})
public final class CheckInDropdownViewKt {
    /* JADX WARN: Code duplicated, block: B:54:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:76:0x0128  */
    /* JADX WARN: Code duplicated, block: B:78:0x012e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0139  */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    public static final void DropdownPicker(@Nullable androidx.compose.ui.e eVar, @NotNull final String str, @NotNull final Function1<? super String, Unit> function1, @NotNull final String str2, @NotNull final List<String> list, @Nullable String str3, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        String str4;
        boolean z;
        final androidx.compose.ui.e eVar3;
        final String str5;
        n1.w3 w3VarC;
        int i4;
        androidx.compose.ui.e eVar4;
        final String str6;
        Object objN;
        n1.m.a aVar;
        final n1.b2 b2Var;
        Object objN2;
        Intrinsics.checkNotNullParameter(str, "value");
        Intrinsics.checkNotNullParameter(function1, "onValueChange");
        Intrinsics.checkNotNullParameter(str2, "label");
        Intrinsics.checkNotNullParameter(list, "options");
        n1.m mVarA = mVar.A(-273728071);
        int i5 = i2 & 1;
        if (i5 != 0) {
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
            i3 |= mVarA.P(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.changed(str2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA.P(list) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        }
        int i6 = i2 & 32;
        if (i6 == 0) {
            if ((196608 & i) == 0) {
                str4 = str3;
                i3 |= mVarA.changed(str4) ? 131072 : 65536;
            }
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i5 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                    i4 = i6;
                } else {
                    i4 = i6;
                    eVar4 = eVar2;
                }
                if (i4 != 0) {
                    str6 = null;
                } else {
                    str6 = str4;
                }
                if (n1.w.P()) {
                    n1.w.Y(-273728071, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.DropdownPicker (CheckInDropdownView.kt:36)");
                }
                objN = mVarA.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = n1.j4.i(Boolean.FALSE, (n1.i4) null, 2, (Object) null);
                    mVarA.G(objN);
                }
                b2Var = (n1.b2) objN;
                boolean zDropdownPicker$lambda$1 = DropdownPicker$lambda$1(b2Var);
                objN2 = mVarA.N();
                if (objN2 == aVar.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.l1
                        public final Object invoke(Object obj) {
                            return CheckInDropdownViewKt.DropdownPicker$lambda$3$0(b2Var, ((Boolean) obj).booleanValue());
                        }
                    };
                    mVarA.G(objN2);
                }
                androidx.compose.material3.e.h(zDropdownPicker$lambda$1, (Function1) objN2, eVar4, v1.v.e(-835953713, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.n1
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CheckInDropdownViewKt.DropdownPicker$lambda$4(str, str6, str2, b2Var, list, function1, (androidx.compose.material3.c) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i3 << 6) & 896) | 3120, 0);
                if (n1.w.P()) {
                    n1.w.X();
                }
                str5 = str6;
                eVar3 = eVar4;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                str5 = str4;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.o1
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInDropdownViewKt.DropdownPicker$lambda$5(eVar3, str, function1, str2, list, str5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 196608;
        str4 = str3;
        if ((74899 & i3) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            if (i5 != 0) {
                eVar4 = androidx.compose.ui.e.a;
                i4 = i6;
            } else {
                i4 = i6;
                eVar4 = eVar2;
            }
            if (i4 != 0) {
                str6 = null;
            } else {
                str6 = str4;
            }
            if (n1.w.P()) {
                n1.w.Y(-273728071, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.DropdownPicker (CheckInDropdownView.kt:36)");
            }
            objN = mVarA.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = n1.j4.i(Boolean.FALSE, (n1.i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            b2Var = (n1.b2) objN;
            boolean zDropdownPicker$lambda$2 = DropdownPicker$lambda$1(b2Var);
            objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.l1
                    public final Object invoke(Object obj) {
                        return CheckInDropdownViewKt.DropdownPicker$lambda$3$0(b2Var, ((Boolean) obj).booleanValue());
                    }
                };
                mVarA.G(objN2);
            }
            androidx.compose.material3.e.h(zDropdownPicker$lambda$2, (Function1) objN2, eVar4, v1.v.e(-835953713, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.n1
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInDropdownViewKt.DropdownPicker$lambda$4(str, str6, str2, b2Var, list, function1, (androidx.compose.material3.c) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, ((i3 << 6) & 896) | 3120, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
            str5 = str6;
            eVar3 = eVar4;
        } else {
            mVarA.n();
            eVar3 = eVar2;
            str5 = str4;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.o1
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInDropdownViewKt.DropdownPicker$lambda$5(eVar3, str, function1, str2, list, str5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean DropdownPicker$lambda$1(n1.b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void DropdownPicker$lambda$2(n1.b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropdownPicker$lambda$3$0(n1.b2 b2Var, boolean z) {
        DropdownPicker$lambda$2(b2Var, !DropdownPicker$lambda$1(b2Var));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropdownPicker$lambda$4(String str, final String str2, String str3, final n1.b2 b2Var, final List list, final Function1 function1, androidx.compose.material3.c cVar, n1.m mVar, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(cVar, "$this$ExposedDropdownMenuBox");
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? mVar.changed(cVar) : mVar.P(cVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVar.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-835953713, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.DropdownPicker.<anonymous> (CheckInDropdownView.kt:45)");
            }
            String str4 = str.length() > 0 ? str : null;
            if (str4 == null) {
                str4 = "";
            }
            String str5 = str4;
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarL = androidx.compose.material3.c.l(cVar, aVar, androidx.compose.material3.b.b.b(), false, 2, (Object) null);
            boolean zB = fb.m.b(str2);
            Object objN = mVar.N();
            n1.m.a aVar2 = n1.m.a;
            if (objN == aVar2.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.q1
                    public final Object invoke(Object obj) {
                        return CheckInDropdownViewKt.DropdownPicker$lambda$4$1$0((String) obj);
                    }
                };
                mVar.G(objN);
            }
            int i3 = i2;
            CheckInTextFieldKt.CheckInTextField(str5, (Function1) objN, eVarL, str3, zB, null, v1.v.e(-566051550, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.r1
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInDropdownViewKt.DropdownPicker$lambda$4$2(str2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), true, v1.v.e(-1354859228, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.s1
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInDropdownViewKt.DropdownPicker$lambda$4$3(b2Var, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), null, false, null, null, mVar, 114819120, 0, 7712);
            boolean zDropdownPicker$lambda$1 = DropdownPicker$lambda$1(b2Var);
            Object objN2 = mVar.N();
            if (objN2 == aVar2.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.t1
                    public final Object invoke() {
                        return CheckInDropdownViewKt.DropdownPicker$lambda$4$4$0(b2Var);
                    }
                };
                mVar.G(objN2);
            }
            cVar.d(zDropdownPicker$lambda$1, (Function0) objN2, androidx.compose.foundation.h.d(aVar, androidx.compose.ui.graphics.i0.b.k(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), (androidx.compose.foundation.w2) null, false, (androidx.compose.ui.graphics.x1) null, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.foundation.t) null, v1.v.e(-264423795, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.u1
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInDropdownViewKt.DropdownPicker$lambda$4$5(list, function1, b2Var, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar, 54), mVar, 432, (androidx.compose.material3.c.a << 3) | 6 | ((i3 << 3) & 112), 1016);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropdownPicker$lambda$4$1$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropdownPicker$lambda$4$2(String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-566051550, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.DropdownPicker.<anonymous>.<anonymous> (CheckInDropdownView.kt:54)");
            }
            if (fb.m.b(str)) {
                mVar.s(1485308700);
                CheckInTextFieldKt.SupportingError(str, mVar, 0, 0);
            } else {
                mVar.s(-1202032544);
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
    public static final Unit DropdownPicker$lambda$4$3(n1.b2 b2Var, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1354859228, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.DropdownPicker.<anonymous>.<anonymous> (CheckInDropdownView.kt:57)");
            }
            CheckInDropDownMenuKt.CustomDropDownTrailingIcon(DropdownPicker$lambda$1(b2Var), mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropdownPicker$lambda$4$4$0(n1.b2 b2Var) {
        DropdownPicker$lambda$2(b2Var, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropdownPicker$lambda$4$5(List list, final Function1 function1, final n1.b2 b2Var, androidx.compose.foundation.layout.f0 f0Var, n1.m mVar, int i) {
        n1.m mVar2 = mVar;
        Intrinsics.checkNotNullParameter(f0Var, "$this$ExposedDropdownMenu");
        if (mVar2.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-264423795, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.DropdownPicker.<anonymous>.<anonymous> (CheckInDropdownView.kt:66)");
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final String str = (String) it.next();
                v1.b bVarE = v1.v.e(-1793852147, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.v1
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInDropdownViewKt.DropdownPicker$lambda$4$5$0$0(str, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVar2, 54);
                boolean zChanged = mVar2.changed(function1) | mVar2.changed(str);
                Object objN = mVar2.N();
                if (zChanged || objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.m1
                        public final Object invoke() {
                            return CheckInDropdownViewKt.DropdownPicker$lambda$4$5$0$1$0(function1, str, b2Var);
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
    public static final Unit DropdownPicker$lambda$4$5$0$0(String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1793852147, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.DropdownPicker.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CheckInDropdownView.kt:69)");
            }
            jg.j(str, (androidx.compose.ui.e) null, e3.a.a(R.color.vista_outline_text_field_label, mVar, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().c(), mVar, 0, 0, 131066);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropdownPicker$lambda$4$5$0$1$0(Function1 function1, String str, n1.b2 b2Var) {
        function1.invoke(str);
        DropdownPicker$lambda$2(b2Var, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropdownPicker$lambda$5(androidx.compose.ui.e eVar, String str, Function1 function1, String str2, List list, String str3, int i, int i2, n1.m mVar, int i3) {
        DropdownPicker(eVar, str, function1, str2, list, str3, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void DropdownPickerPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-420600082);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-420600082, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.DropdownPickerPreview (CheckInDropdownView.kt:87)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInDropdownViewKt.INSTANCE.getLambda$1988194885$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.p1
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInDropdownViewKt.DropdownPickerPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropdownPickerPreview$lambda$0(int i, n1.m mVar, int i2) {
        DropdownPickerPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
