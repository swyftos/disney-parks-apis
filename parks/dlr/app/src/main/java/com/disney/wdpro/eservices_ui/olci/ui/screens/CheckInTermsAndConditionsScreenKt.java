package com.disney.wdpro.eservices_ui.olci.ui.screens;

import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.CheckInTermsAndConditions;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PetPolicyContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PetPolicyDetailView;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTopBarKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.utils.LocalViewModelFactoryKt;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.PetPolicyUIState;
import com.disney.wdpro.eservices_ui.olci.ui.theme.TypeKt;
import com.disney.wdpro.eservices_ui.olci.viewmodels.OlciSimplPetPolicyViewModel;
import com.disney.wdpro.eservices_ui.olci.viewmodels.OlciTermsAndConditionsScreenState;
import com.disney.wdpro.eservices_ui.olci.viewmodels.OlciTermsAndConditionsViewModel;
import i1.jb;
import i1.jg;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\b\u0010\t\u001a3\u0010\r\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u000f\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0014²\u0006\f\u0010\u0012\u001a\u00020\u00118\nX\u008a\u0084\u0002²\u0006\f\u0010\u0012\u001a\u00020\u00138\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/viewmodels/OlciTermsAndConditionsViewModel;", "viewModel", "Lkotlin/Function0;", "", "onBack", "CheckInMainScreenTermsAndConditions", "(Lcom/disney/wdpro/eservices_ui/olci/viewmodels/OlciTermsAndConditionsViewModel;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "Lcom/disney/wdpro/eservices_ui/olci/viewmodels/OlciSimplPetPolicyViewModel;", "TermsAndConditionsRoute", "(Lcom/disney/wdpro/eservices_ui/olci/viewmodels/OlciSimplPetPolicyViewModel;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "", "title", "htmlText", "TermsAndConditionsScreen", "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Ln1/m;II)V", "PreviewTermsAndConditionsScreen", "(Ln1/m;I)V", "Lcom/disney/wdpro/eservices_ui/olci/viewmodels/OlciTermsAndConditionsScreenState;", "uiState", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PetPolicyUIState;", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInTermsAndConditionsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInTermsAndConditionsScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/CheckInTermsAndConditionsScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 11 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,107:1\n75#2:108\n75#2:120\n68#3:109\n57#3,10:110\n68#3:121\n57#3,10:122\n1282#4,6:132\n85#5:138\n85#5:139\n70#6:140\n67#6,9:141\n77#6:223\n80#7,6:150\n87#7,3:165\n90#7,2:174\n80#7,6:188\n87#7,3:203\n90#7,2:212\n94#7:218\n94#7:222\n391#8,9:156\n400#8:176\n391#8,9:194\n400#8:214\n401#8,2:216\n401#8,2:220\n4360#9,6:168\n4360#9,6:206\n113#10:177\n113#10:215\n87#11:178\n84#11,9:179\n94#11:219\n*S KotlinDebug\n*F\n+ 1 CheckInTermsAndConditionsScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/CheckInTermsAndConditionsScreenKt\n*L\n36#1:108\n49#1:120\n36#1:109\n36#1:110,10\n49#1:121\n49#1:122,10\n103#1:132,6\n39#1:138\n52#1:139\n76#1:140\n76#1:141,9\n76#1:223\n76#1:150,6\n76#1:165,3\n76#1:174,2\n81#1:188,6\n81#1:203,3\n81#1:212,2\n81#1:218\n76#1:222\n76#1:156,9\n76#1:176\n81#1:194,9\n81#1:214\n81#1:216,2\n76#1:220,2\n76#1:168,6\n81#1:206,6\n83#1:177\n87#1:215\n81#1:178\n81#1:179,9\n81#1:219\n*E\n"})
public final class CheckInTermsAndConditionsScreenKt {
    public static final void CheckInMainScreenTermsAndConditions(@Nullable final OlciTermsAndConditionsViewModel olciTermsAndConditionsViewModel, @NotNull Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        final Function0<Unit> function1;
        Intrinsics.checkNotNullParameter(function0, "onBack");
        n1.m mVarA = mVar.A(-1025453919);
        if ((i & 6) == 0) {
            i3 = (((i2 & 1) == 0 && mVarA.P(olciTermsAndConditionsViewModel)) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(function0) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0 && !mVarA.p()) {
                mVarA.n();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
            } else if ((i2 & 1) != 0) {
                androidx.lifecycle.u1.c cVar = (androidx.lifecycle.u1.c) mVarA.l(LocalViewModelFactoryKt.getLocalOlciViewModelFactory());
                androidx.lifecycle.s sVarC = a6.b.a.c(mVarA, 6);
                if (sVarC == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                androidx.lifecycle.r1 r1VarC = a6.d.c(Reflection.getOrCreateKotlinClass(OlciTermsAndConditionsViewModel.class), sVarC, (String) null, cVar, sVarC instanceof androidx.lifecycle.s ? sVarC.getDefaultViewModelCreationExtras() : z5.a.b.c, mVarA, 0, 0);
                mVarA = mVarA;
                olciTermsAndConditionsViewModel = (OlciTermsAndConditionsViewModel) r1VarC;
                i3 &= -15;
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-1025453919, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInMainScreenTermsAndConditions (CheckInTermsAndConditionsScreen.kt:37)");
            }
            n1.v4 v4VarA = n1.j4.a(olciTermsAndConditionsViewModel.getOlciTermsAndConditionsScreenState(), (CoroutineContext) null, mVarA, 0, 1);
            CheckInTermsAndConditions termsAndConditionsData = CheckInMainScreenTermsAndConditions$lambda$0(v4VarA).getTermsAndConditionsData();
            String screenTitle = termsAndConditionsData != null ? termsAndConditionsData.getScreenTitle() : null;
            if (screenTitle == null) {
                screenTitle = "";
            }
            CheckInTermsAndConditions termsAndConditionsData2 = CheckInMainScreenTermsAndConditions$lambda$0(v4VarA).getTermsAndConditionsData();
            function1 = function0;
            TermsAndConditionsScreen(function1, screenTitle, termsAndConditionsData2 != null ? termsAndConditionsData2.getTermsAndConditionsText() : null, mVarA, (i3 >> 3) & 14, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            function1 = function0;
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.g8
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTermsAndConditionsScreenKt.CheckInMainScreenTermsAndConditions$lambda$1(olciTermsAndConditionsViewModel, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final OlciTermsAndConditionsScreenState CheckInMainScreenTermsAndConditions$lambda$0(n1.v4<OlciTermsAndConditionsScreenState> v4Var) {
        return (OlciTermsAndConditionsScreenState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInMainScreenTermsAndConditions$lambda$1(OlciTermsAndConditionsViewModel olciTermsAndConditionsViewModel, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        CheckInMainScreenTermsAndConditions(olciTermsAndConditionsViewModel, function0, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void PreviewTermsAndConditionsScreen(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(78819472);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(78819472, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.PreviewTermsAndConditionsScreen (CheckInTermsAndConditionsScreen.kt:100)");
            }
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.e8
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN);
            }
            TermsAndConditionsScreen((Function0) objN, "Terms and Conditions", "<h1>Hello there</h1>", mVarA, 438, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.f8
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTermsAndConditionsScreenKt.PreviewTermsAndConditionsScreen$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewTermsAndConditionsScreen$lambda$1(int i, n1.m mVar, int i2) {
        PreviewTermsAndConditionsScreen(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TermsAndConditionsRoute(@Nullable final OlciSimplPetPolicyViewModel olciSimplPetPolicyViewModel, @NotNull Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        final Function0<Unit> function1;
        PetPolicyDetailView petPolicyContentDetail;
        Intrinsics.checkNotNullParameter(function0, "onBack");
        n1.m mVarA = mVar.A(-563949264);
        if ((i & 6) == 0) {
            i3 = (((i2 & 1) == 0 && mVarA.P(olciSimplPetPolicyViewModel)) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(function0) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0 && !mVarA.p()) {
                mVarA.n();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
            } else if ((i2 & 1) != 0) {
                androidx.lifecycle.u1.c cVar = (androidx.lifecycle.u1.c) mVarA.l(LocalViewModelFactoryKt.getLocalOlciViewModelFactory());
                androidx.lifecycle.s sVarC = a6.b.a.c(mVarA, 6);
                if (sVarC == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                androidx.lifecycle.r1 r1VarC = a6.d.c(Reflection.getOrCreateKotlinClass(OlciSimplPetPolicyViewModel.class), sVarC, (String) null, cVar, sVarC instanceof androidx.lifecycle.s ? sVarC.getDefaultViewModelCreationExtras() : z5.a.b.c, mVarA, 0, 0);
                mVarA = mVarA;
                olciSimplPetPolicyViewModel = (OlciSimplPetPolicyViewModel) r1VarC;
                i3 &= -15;
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-563949264, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.TermsAndConditionsRoute (CheckInTermsAndConditionsScreen.kt:50)");
            }
            n1.v4 v4VarA = n1.j4.a(olciSimplPetPolicyViewModel.getUiState(), (CoroutineContext) null, mVarA, 0, 1);
            PetPolicyContent petPolicyContent = TermsAndConditionsRoute$lambda$0(v4VarA).getPetPolicyContent();
            String petAgreementTitle = (petPolicyContent == null || (petPolicyContentDetail = petPolicyContent.getPetPolicyContentDetail()) == null) ? null : petPolicyContentDetail.getPetAgreementTitle();
            if (petAgreementTitle == null) {
                petAgreementTitle = "";
            }
            PetPolicyContent petPolicyContent2 = TermsAndConditionsRoute$lambda$0(v4VarA).getPetPolicyContent();
            String petPolicyTermsAndConditions = petPolicyContent2 != null ? petPolicyContent2.getPetPolicyTermsAndConditions() : null;
            String str = petPolicyTermsAndConditions != null ? petPolicyTermsAndConditions : "";
            function1 = function0;
            TermsAndConditionsScreen(function1, petAgreementTitle, str, mVarA, (i3 >> 3) & 14, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            function1 = function0;
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.d8
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTermsAndConditionsScreenKt.TermsAndConditionsRoute$lambda$1(olciSimplPetPolicyViewModel, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final PetPolicyUIState TermsAndConditionsRoute$lambda$0(n1.v4<PetPolicyUIState> v4Var) {
        return (PetPolicyUIState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TermsAndConditionsRoute$lambda$1(OlciSimplPetPolicyViewModel olciSimplPetPolicyViewModel, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        TermsAndConditionsRoute(olciSimplPetPolicyViewModel, function0, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:27:0x004a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:46:0x007c  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    public static final void TermsAndConditionsScreen(@NotNull final Function0<Unit> function0, @Nullable String str, @Nullable String str2, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        String str3;
        int i4;
        String str4;
        int i5;
        boolean z;
        n1.m mVar2;
        final String str5;
        final String str6;
        n1.w3 w3VarC;
        final String str7;
        final String str8;
        Intrinsics.checkNotNullParameter(function0, "onBack");
        n1.m mVarA = mVar.A(-1371968648);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                str3 = str;
                i3 |= mVarA.changed(str3) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    str4 = str2;
                    if (mVarA.changed(str4)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i3 & 147) != 146) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i3 & 1)) {
                    if (i6 != 0) {
                        str7 = "";
                    } else {
                        str7 = str3;
                    }
                    if (i4 != 0) {
                        str8 = null;
                    } else {
                        str8 = str4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1371968648, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.TermsAndConditionsScreen (CheckInTermsAndConditionsScreen.kt:62)");
                    }
                    final androidx.compose.foundation.w2 w2VarD = androidx.compose.foundation.l2.d(0, mVarA, 0, 1);
                    v1.b bVarE = v1.v.e(1432983356, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.h8
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInTermsAndConditionsScreenKt.TermsAndConditionsScreen$lambda$0(str7, function0, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54);
                    long jK = androidx.compose.ui.graphics.i0.b.k();
                    v1.b bVarE2 = v1.v.e(-497780409, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.i8
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CheckInTermsAndConditionsScreenKt.TermsAndConditionsScreen$lambda$1(w2VarD, str8, (androidx.compose.foundation.layout.s2) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54);
                    String str9 = str7;
                    mVar2 = mVarA;
                    String str10 = str8;
                    jb.f((androidx.compose.ui.e) null, bVarE, (Function2) null, (Function2) null, (Function2) null, 0, jK, 0L, (androidx.compose.foundation.layout.u3) null, bVarE2, mVar2, 806879280, 445);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    str6 = str10;
                    str5 = str9;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    str5 = str3;
                    str6 = str4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.j8
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInTermsAndConditionsScreenKt.TermsAndConditionsScreen$lambda$2(function0, str5, str6, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            str4 = str2;
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i6 != 0) {
                    str7 = "";
                } else {
                    str7 = str3;
                }
                if (i4 != 0) {
                    str8 = null;
                } else {
                    str8 = str4;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1371968648, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.TermsAndConditionsScreen (CheckInTermsAndConditionsScreen.kt:62)");
                }
                final androidx.compose.foundation.w2 w2VarD2 = androidx.compose.foundation.l2.d(0, mVarA, 0, 1);
                v1.b bVarE3 = v1.v.e(1432983356, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.h8
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInTermsAndConditionsScreenKt.TermsAndConditionsScreen$lambda$0(str7, function0, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54);
                long jK2 = androidx.compose.ui.graphics.i0.b.k();
                v1.b bVarE4 = v1.v.e(-497780409, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.i8
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CheckInTermsAndConditionsScreenKt.TermsAndConditionsScreen$lambda$1(w2VarD2, str8, (androidx.compose.foundation.layout.s2) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54);
                String str11 = str7;
                mVar2 = mVarA;
                String str12 = str8;
                jb.f((androidx.compose.ui.e) null, bVarE3, (Function2) null, (Function2) null, (Function2) null, 0, jK2, 0L, (androidx.compose.foundation.layout.u3) null, bVarE4, mVar2, 806879280, 445);
                if (n1.w.P()) {
                    n1.w.X();
                }
                str6 = str12;
                str5 = str11;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                str5 = str3;
                str6 = str4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.j8
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInTermsAndConditionsScreenKt.TermsAndConditionsScreen$lambda$2(function0, str5, str6, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        str3 = str;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                str4 = str2;
                if (mVarA.changed(str4)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i6 != 0) {
                    str7 = "";
                } else {
                    str7 = str3;
                }
                if (i4 != 0) {
                    str8 = null;
                } else {
                    str8 = str4;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1371968648, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.TermsAndConditionsScreen (CheckInTermsAndConditionsScreen.kt:62)");
                }
                final androidx.compose.foundation.w2 w2VarD3 = androidx.compose.foundation.l2.d(0, mVarA, 0, 1);
                v1.b bVarE5 = v1.v.e(1432983356, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.h8
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInTermsAndConditionsScreenKt.TermsAndConditionsScreen$lambda$0(str7, function0, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54);
                long jK3 = androidx.compose.ui.graphics.i0.b.k();
                v1.b bVarE6 = v1.v.e(-497780409, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.i8
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CheckInTermsAndConditionsScreenKt.TermsAndConditionsScreen$lambda$1(w2VarD3, str8, (androidx.compose.foundation.layout.s2) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54);
                String str13 = str7;
                mVar2 = mVarA;
                String str14 = str8;
                jb.f((androidx.compose.ui.e) null, bVarE5, (Function2) null, (Function2) null, (Function2) null, 0, jK3, 0L, (androidx.compose.foundation.layout.u3) null, bVarE6, mVar2, 806879280, 445);
                if (n1.w.P()) {
                    n1.w.X();
                }
                str6 = str14;
                str5 = str13;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                str5 = str3;
                str6 = str4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.j8
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInTermsAndConditionsScreenKt.TermsAndConditionsScreen$lambda$2(function0, str5, str6, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        str4 = str2;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            if (i6 != 0) {
                str7 = "";
            } else {
                str7 = str3;
            }
            if (i4 != 0) {
                str8 = null;
            } else {
                str8 = str4;
            }
            if (n1.w.P()) {
                n1.w.Y(-1371968648, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.TermsAndConditionsScreen (CheckInTermsAndConditionsScreen.kt:62)");
            }
            final androidx.compose.foundation.w2 w2VarD4 = androidx.compose.foundation.l2.d(0, mVarA, 0, 1);
            v1.b bVarE7 = v1.v.e(1432983356, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.h8
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTermsAndConditionsScreenKt.TermsAndConditionsScreen$lambda$0(str7, function0, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54);
            long jK4 = androidx.compose.ui.graphics.i0.b.k();
            v1.b bVarE8 = v1.v.e(-497780409, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.i8
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInTermsAndConditionsScreenKt.TermsAndConditionsScreen$lambda$1(w2VarD4, str8, (androidx.compose.foundation.layout.s2) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54);
            String str15 = str7;
            mVar2 = mVarA;
            String str16 = str8;
            jb.f((androidx.compose.ui.e) null, bVarE7, (Function2) null, (Function2) null, (Function2) null, 0, jK4, 0L, (androidx.compose.foundation.layout.u3) null, bVarE8, mVar2, 806879280, 445);
            if (n1.w.P()) {
                n1.w.X();
            }
            str6 = str16;
            str5 = str15;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            str5 = str3;
            str6 = str4;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.j8
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTermsAndConditionsScreenKt.TermsAndConditionsScreen$lambda$2(function0, str5, str6, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TermsAndConditionsScreen$lambda$0(String str, Function0 function0, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1432983356, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.TermsAndConditionsScreen.<anonymous> (CheckInTermsAndConditionsScreen.kt:68)");
            }
            CheckInTopBarKt.CheckInDetailTopBar(str, function0, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TermsAndConditionsScreen$lambda$1(androidx.compose.foundation.w2 w2Var, String str, androidx.compose.foundation.layout.s2 s2Var, n1.m mVar, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(s2Var, "paddingValues");
        if ((i & 6) == 0) {
            i2 = i | (mVar.changed(s2Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVar.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-497780409, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.TermsAndConditionsScreen.<anonymous> (CheckInTermsAndConditionsScreen.kt:75)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarF = androidx.compose.foundation.layout.i3.f(androidx.compose.foundation.layout.p2.l(aVar, s2Var), ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null);
            b2.e.a aVar2 = b2.e.a;
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar2.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarF);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = n1.z4.a(mVar);
            n1.z4.b(mVarA, d0VarI, aVar3.e());
            n1.z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE, aVar3.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            float f = 16;
            androidx.compose.ui.e eVarI = androidx.compose.foundation.l2.i(androidx.compose.foundation.layout.i3.h(androidx.compose.foundation.layout.p2.p(aVar, x3.h.h(f), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null), ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), w2Var, false, (d0.w0) null, false, 14, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), aVar2.k(), mVar, 0);
            int iHashCode2 = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF2 = mVar.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar, eVarI);
            Function0 function0A2 = aVar3.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A2);
            } else {
                mVar.g();
            }
            n1.m mVarA2 = n1.z4.a(mVar);
            n1.z4.b(mVarA2, d0VarA, aVar3.e());
            n1.z4.b(mVarA2, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            n1.z4.b(mVarA2, eVarE2, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(f)), mVar, 6);
            jg.k(j3.o.d(j3.e.e, str == null ? "" : str, (j3.c3) null, (j3.q) null, 6, (Object) null), (androidx.compose.ui.e) null, e3.a.a(R.color.vista_on_surface_variant, mVar, 0), (p0.i3) null, TypeKt.getVistaTypography().e().l(), (n3.z) null, (n3.e0) null, TypeKt.getVistaTypography().e().j(), 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, (j3.g3) null, mVar, 0, 0, 524138);
            mVar.i();
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TermsAndConditionsScreen$lambda$2(Function0 function0, String str, String str2, int i, int i2, n1.m mVar, int i3) {
        TermsAndConditionsScreen(function0, str, str2, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
