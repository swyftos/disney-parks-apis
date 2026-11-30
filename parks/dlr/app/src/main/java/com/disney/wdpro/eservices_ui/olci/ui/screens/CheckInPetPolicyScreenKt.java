package com.disney.wdpro.eservices_ui.olci.ui.screens;

import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PetPolicyContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PetPolicyDetailView;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInButtonKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInStepperKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTermsKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTopBarKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.utils.LocalViewModelFactoryKt;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.PetPolicyUIState;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ThemeKt;
import com.disney.wdpro.eservices_ui.olci.ui.theme.TypeKt;
import com.disney.wdpro.eservices_ui.olci.viewmodels.OlciSimplPetPolicyViewModel;
import i1.gf;
import i1.jb;
import i1.jg;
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
import okhttp3.internal.http2.Http2;
import okhttp3.internal.ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a|\u0010\u0013\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00030\n2\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\nj\u0002`\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0017\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a)\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001aE\u0010 \u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u000b2\u0016\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\nj\u0002`\u00102\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u001f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b \u0010!\u001a\u0019\u0010&\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020\"H\u0003¢\u0006\u0004\b$\u0010%\u001a5\u0010)\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u00152\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b)\u0010*\u001a\u000f\u0010+\u001a\u00020\u0003H\u0007¢\u0006\u0004\b+\u0010,\"\u0014\u0010-\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.\"\u0014\u0010/\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100*\"\u00101\"\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\n2\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\n¨\u00065²\u0006\f\u00103\u001a\u0002028\nX\u008a\u0084\u0002²\u0006\u000e\u00104\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/viewmodels/OlciSimplPetPolicyViewModel;", "viewModel", "Lkotlin/Function0;", "", "onBack", "onTermsAndConditionClick", "PetsRoute", "(Lcom/disney/wdpro/eservices_ui/olci/viewmodels/OlciSimplPetPolicyViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicyDetailView;", "petPolicyContent", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "petCounter", "onUpdatePetNumber", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/OnNumberChanged;", "onSave", "numberOfDogs", "PetPolicyScreen", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicyDetailView;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILn1/m;II)V", "", "description", "OverviewPetPolicy", "(Ljava/lang/String;Ln1/m;I)V", "title", "Landroidx/compose/ui/e;", "modifier", "DescribableSection", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/e;Ln1/m;II)V", "onNumberChanged", "maxDogs", "NumberOfDogsSection", "(ILkotlin/jvm/functions/Function1;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicyDetailView;ILn1/m;II)V", "Lx3/h;", "height", "VerticalSpacer-kHDZbjc", "(FLn1/m;II)V", "VerticalSpacer", "text", "link", "TermsAndConditionsSection", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "PreviewPetPolicyScreen", "(Ln1/m;I)V", "padding", "F", "paddingModifier", "Landroidx/compose/ui/e;", "OnNumberChanged", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PetPolicyUIState;", "uiState", "currentDogs", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInPetPolicyScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInPetPolicyScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/CheckInPetPolicyScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 13 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n*L\n1#1,271:1\n75#2:272\n68#3:273\n57#3,10:274\n1282#4,6:284\n1282#4,6:290\n1282#4,6:338\n1282#4,6:377\n1282#4,6:383\n1282#4,6:439\n1282#4,6:521\n87#5:296\n84#5,9:297\n94#5:337\n87#5:394\n84#5,9:395\n94#5:434\n87#5:482\n83#5,10:483\n94#5:531\n80#6,6:306\n87#6,3:321\n90#6,2:330\n94#6:336\n80#6,6:350\n87#6,3:365\n90#6,2:374\n94#6:391\n80#6,6:404\n87#6,3:419\n90#6,2:428\n94#6:433\n80#6,6:455\n87#6,3:470\n90#6,2:479\n80#6,6:493\n87#6,3:508\n90#6,2:517\n94#6:530\n94#6:534\n391#7,9:312\n400#7:332\n401#7,2:334\n391#7,9:356\n400#7:376\n401#7,2:389\n391#7,9:410\n400#7,3:430\n391#7,9:461\n400#7:481\n391#7,9:499\n400#7:519\n401#7,2:528\n401#7,2:532\n4360#8,6:324\n4360#8,6:368\n4360#8,6:422\n4360#8,6:473\n4360#8,6:511\n113#9:333\n113#9:393\n113#9:436\n113#9:437\n113#9:438\n113#9:520\n113#9:527\n113#9:539\n99#10,6:344\n106#10:392\n85#11:435\n70#12:445\n67#12,9:446\n77#12:535\n78#13:536\n111#13,2:537\n*S KotlinDebug\n*F\n+ 1 CheckInPetPolicyScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/CheckInPetPolicyScreenKt\n*L\n52#1:272\n52#1:273\n52#1:274,10\n69#1:284,6\n60#1:290,6\n190#1:338,6\n203#1:377,6\n207#1:383,6\n101#1:439,6\n127#1:521,6\n166#1:296\n166#1:297,9\n166#1:337\n229#1:394\n229#1:395,9\n229#1:434\n116#1:482\n116#1:483,10\n116#1:531\n166#1:306,6\n166#1:321,3\n166#1:330,2\n166#1:336\n192#1:350,6\n192#1:365,3\n192#1:374,2\n192#1:391\n229#1:404,6\n229#1:419,3\n229#1:428,2\n229#1:433\n111#1:455,6\n111#1:470,3\n111#1:479,2\n116#1:493,6\n116#1:508,3\n116#1:517,2\n116#1:530\n111#1:534\n166#1:312,9\n166#1:332\n166#1:334,2\n192#1:356,9\n192#1:376\n192#1:389,2\n229#1:410,9\n229#1:430,3\n111#1:461,9\n111#1:481\n116#1:499,9\n116#1:519\n116#1:528,2\n111#1:532,2\n166#1:324,6\n192#1:368,6\n229#1:422,6\n111#1:473,6\n116#1:511,6\n173#1:333\n218#1:393\n97#1:436\n104#1:437\n105#1:438\n121#1:520\n133#1:527\n45#1:539\n192#1:344,6\n192#1:392\n56#1:435\n111#1:445\n111#1:446,9\n111#1:535\n190#1:536\n190#1:537,2\n*E\n"})
public final class CheckInPetPolicyScreenKt {
    private static final float padding;

    @NotNull
    private static final androidx.compose.ui.e paddingModifier;

    static {
        float fH = x3.h.h(24);
        padding = fH;
        paddingModifier = androidx.compose.foundation.layout.p2.p(androidx.compose.ui.e.a, fH, ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:35:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:43:0x009d  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:52:0x00da  */
    /* JADX WARN: Code duplicated, block: B:55:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:57:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:60:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    private static final void DescribableSection(final String str, final String str2, androidx.compose.ui.e eVar, n1.m mVar, final int i, final int i2) {
        int i3;
        String str3;
        androidx.compose.ui.e eVar2;
        boolean z;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        n1.w3 w3VarC;
        androidx.compose.ui.e eVar4;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        n1.m mVarA2 = mVar.A(214453523);
        if ((i & 6) == 0) {
            i3 = (mVarA2.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            str3 = str2;
            i3 |= mVarA2.changed(str3) ? 32 : 16;
        } else {
            str3 = str2;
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
                    n1.w.Y(214453523, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.DescribableSection (CheckInPetPolicyScreen.kt:164)");
                }
                x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVar4);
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
                androidx.compose.ui.e eVar5 = eVar4;
                mVar2 = mVarA2;
                jg.j(str, androidx.compose.foundation.layout.p2.r(androidx.compose.ui.e.a, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(8), 7, (Object) null), e3.a.a(R.color.vista_on_surface, mVarA2, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, j3.g3.c(TypeKt.getVistaTypography().q(), 0L, 0L, n3.e0.b.g(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), mVar2, (i3 & 14) | 48, 0, 131064);
                jg.j(str3, (androidx.compose.ui.e) null, e3.a.a(R.color.vista_on_surface_variant, mVar2, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().e(), mVar2, (i3 >> 3) & 14, 0, 131066);
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar5;
            } else {
                mVar2 = mVarA2;
                mVar2.n();
                eVar3 = eVar2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.k2
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInPetPolicyScreenKt.DescribableSection$lambda$1(str, str2, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
                n1.w.Y(214453523, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.DescribableSection (CheckInPetPolicyScreen.kt:164)");
            }
            x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVar4);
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
            androidx.compose.ui.e eVar6 = eVar4;
            mVar2 = mVarA2;
            jg.j(str, androidx.compose.foundation.layout.p2.r(androidx.compose.ui.e.a, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(8), 7, (Object) null), e3.a.a(R.color.vista_on_surface, mVarA2, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, j3.g3.c(TypeKt.getVistaTypography().q(), 0L, 0L, n3.e0.b.g(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), mVar2, (i3 & 14) | 48, 0, 131064);
            jg.j(str3, (androidx.compose.ui.e) null, e3.a.a(R.color.vista_on_surface_variant, mVar2, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().e(), mVar2, (i3 >> 3) & 14, 0, 131066);
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar6;
        } else {
            mVar2 = mVarA2;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.k2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInPetPolicyScreenKt.DescribableSection$lambda$1(str, str2, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DescribableSection$lambda$1(String str, String str2, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        DescribableSection(str, str2, eVar, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:108:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:110:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:113:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:53:0x008b  */
    /* JADX WARN: Code duplicated, block: B:56:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:66:0x010b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0119  */
    /* JADX WARN: Code duplicated, block: B:71:0x0132  */
    /* JADX WARN: Code duplicated, block: B:72:0x0137  */
    /* JADX WARN: Code duplicated, block: B:75:0x013c  */
    /* JADX WARN: Code duplicated, block: B:77:0x013f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0144  */
    /* JADX WARN: Code duplicated, block: B:81:0x0148  */
    /* JADX WARN: Code duplicated, block: B:84:0x016c  */
    /* JADX WARN: Code duplicated, block: B:85:0x016e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0175  */
    /* JADX WARN: Code duplicated, block: B:90:0x017b  */
    /* JADX WARN: Code duplicated, block: B:93:0x018a  */
    /* JADX WARN: Code duplicated, block: B:94:0x018c  */
    /* JADX WARN: Code duplicated, block: B:97:0x0193  */
    /* JADX WARN: Code duplicated, block: B:99:0x0199  */
    private static final void NumberOfDogsSection(int i, final Function1<? super Integer, Unit> function1, PetPolicyDetailView petPolicyDetailView, int i2, n1.m mVar, final int i3, final int i4) {
        final int i5;
        int i6;
        PetPolicyDetailView petPolicyDetailView2;
        int i7;
        int i8;
        int i9;
        boolean z;
        final PetPolicyDetailView petPolicyDetailView3;
        final int i10;
        n1.w3 w3VarC;
        PetPolicyDetailView petPolicyDetailView4;
        int i11;
        Object objN;
        n1.m.a aVar;
        final n1.z1 z1Var;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        String numberOfDogsLabel;
        String numberOfDogsInfoText;
        int i12;
        boolean z2;
        Object objN2;
        boolean z3;
        Object objN3;
        int i13;
        String maxPetCount;
        n1.m mVarA2 = mVar.A(1873630597);
        if ((i3 & 6) == 0) {
            i5 = i;
            i6 = (mVarA2.w(i5) ? 4 : 2) | i3;
        } else {
            i5 = i;
            i6 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 |= mVarA2.P(function1) ? 32 : 16;
        }
        int i14 = i4 & 4;
        if (i14 == 0) {
            if ((i3 & 384) == 0) {
                petPolicyDetailView2 = petPolicyDetailView;
                i6 |= mVarA2.changed(petPolicyDetailView2) ? 256 : 128;
            }
            i7 = i4 & 8;
            if (i7 != 0) {
                if ((i3 & 3072) == 0) {
                    i8 = i2;
                    if (mVarA2.w(i8)) {
                        i9 = 2048;
                    } else {
                        i9 = 1024;
                    }
                    i6 |= i9;
                }
                if ((i6 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i6 & 1)) {
                    if (i14 != 0) {
                        petPolicyDetailView4 = null;
                    } else {
                        petPolicyDetailView4 = petPolicyDetailView2;
                    }
                    i11 = i7 == 0 ? i8 : 2;
                    if (n1.w.P()) {
                        n1.w.Y(1873630597, i6, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.NumberOfDogsSection (CheckInPetPolicyScreen.kt:188)");
                    }
                    objN = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = n1.e4.a(i5);
                        mVarA2.G(objN);
                    }
                    z1Var = (n1.z1) objN;
                    androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                    androidx.compose.ui.e eVarN = androidx.compose.foundation.layout.p2.n(aVar2, padding);
                    x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.h(), b2.e.a.i(), mVarA2, 54);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF = mVarA2.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarN);
                    z2.g.a aVar3 = z2.g.k0;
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
                    mVarA = n1.z4.a(mVarA2);
                    n1.z4.b(mVarA, d0VarB, aVar3.e());
                    n1.z4.b(mVarA, i0VarF, aVar3.g());
                    function2B = aVar3.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    n1.z4.b(mVarA, eVarE, aVar3.f());
                    androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
                    if (petPolicyDetailView4 != null) {
                        numberOfDogsLabel = petPolicyDetailView4.getNumberOfDogsLabel();
                    } else {
                        numberOfDogsLabel = null;
                    }
                    if (numberOfDogsLabel == null) {
                        numberOfDogsLabel = "";
                    }
                    if (petPolicyDetailView4 != null) {
                        numberOfDogsInfoText = petPolicyDetailView4.getNumberOfDogsInfoText();
                    } else {
                        numberOfDogsInfoText = null;
                    }
                    DescribableSection(numberOfDogsLabel, numberOfDogsInfoText != null ? numberOfDogsInfoText : "", null, mVarA2, 0, 4);
                    androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.f3.d(g3Var, aVar2, 1.0f, false, 2, (Object) null), mVarA2, 0);
                    int iC = z1Var.c();
                    i12 = i6 & 112;
                    if (i12 == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objN2 = mVarA2.N();
                    if (z2 || objN2 == aVar.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.g2
                            public final Object invoke() {
                                return CheckInPetPolicyScreenKt.NumberOfDogsSection$lambda$3$0$0(function1, z1Var);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    Function0 function0 = (Function0) objN2;
                    if (i12 == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objN3 = mVarA2.N();
                    if (z3 || objN3 == aVar.a()) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.h2
                            public final Object invoke() {
                                return CheckInPetPolicyScreenKt.NumberOfDogsSection$lambda$3$1$0(function1, z1Var);
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    Function0 function2 = (Function0) objN3;
                    if (petPolicyDetailView4 != null || (maxPetCount = petPolicyDetailView4.getMaxPetCount()) == null) {
                        i13 = i11;
                    } else {
                        i13 = Integer.parseInt(maxPetCount);
                    }
                    CheckInStepperKt.Stepper(iC, function0, function2, 0, i13, mVarA2, 3072, 0);
                    mVarA2 = mVarA2;
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    i10 = i11;
                    petPolicyDetailView3 = petPolicyDetailView4;
                } else {
                    mVarA2.n();
                    petPolicyDetailView3 = petPolicyDetailView2;
                    i10 = i8;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.i2
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInPetPolicyScreenKt.NumberOfDogsSection$lambda$4(i5, function1, petPolicyDetailView3, i10, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i6 |= 3072;
            i8 = i2;
            if ((i6 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i6 & 1)) {
                if (i14 != 0) {
                    petPolicyDetailView4 = null;
                } else {
                    petPolicyDetailView4 = petPolicyDetailView2;
                }
                if (i7 == 0) {
                }
                if (n1.w.P()) {
                    n1.w.Y(1873630597, i6, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.NumberOfDogsSection (CheckInPetPolicyScreen.kt:188)");
                }
                objN = mVarA2.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = n1.e4.a(i5);
                    mVarA2.G(objN);
                }
                z1Var = (n1.z1) objN;
                androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarN2 = androidx.compose.foundation.layout.p2.n(aVar4, padding);
                x2.d0 d0VarB2 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.h(), b2.e.a.i(), mVarA2, 54);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF2 = mVarA2.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarN2);
                z2.g.a aVar5 = z2.g.k0;
                function0A = aVar5.a();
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
                n1.z4.b(mVarA, d0VarB2, aVar5.e());
                n1.z4.b(mVarA, i0VarF2, aVar5.g());
                function2B = aVar5.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                n1.z4.b(mVarA, eVarE2, aVar5.f());
                androidx.compose.foundation.layout.g3 g3Var2 = androidx.compose.foundation.layout.g3.a;
                if (petPolicyDetailView4 != null) {
                    numberOfDogsLabel = petPolicyDetailView4.getNumberOfDogsLabel();
                } else {
                    numberOfDogsLabel = null;
                }
                if (numberOfDogsLabel == null) {
                    numberOfDogsLabel = "";
                }
                if (petPolicyDetailView4 != null) {
                    numberOfDogsInfoText = petPolicyDetailView4.getNumberOfDogsInfoText();
                } else {
                    numberOfDogsInfoText = null;
                }
                DescribableSection(numberOfDogsLabel, numberOfDogsInfoText != null ? numberOfDogsInfoText : "", null, mVarA2, 0, 4);
                androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.f3.d(g3Var2, aVar4, 1.0f, false, 2, (Object) null), mVarA2, 0);
                int iC2 = z1Var.c();
                i12 = i6 & 112;
                if (i12 == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN2 = mVarA2.N();
                if (z2) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.g2
                        public final Object invoke() {
                            return CheckInPetPolicyScreenKt.NumberOfDogsSection$lambda$3$0$0(function1, z1Var);
                        }
                    };
                    mVarA2.G(objN2);
                } else {
                    objN2 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.g2
                        public final Object invoke() {
                            return CheckInPetPolicyScreenKt.NumberOfDogsSection$lambda$3$0$0(function1, z1Var);
                        }
                    };
                    mVarA2.G(objN2);
                }
                Function0 function3 = (Function0) objN2;
                if (i12 == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objN3 = mVarA2.N();
                if (z3) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.h2
                        public final Object invoke() {
                            return CheckInPetPolicyScreenKt.NumberOfDogsSection$lambda$3$1$0(function1, z1Var);
                        }
                    };
                    mVarA2.G(objN3);
                } else {
                    objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.h2
                        public final Object invoke() {
                            return CheckInPetPolicyScreenKt.NumberOfDogsSection$lambda$3$1$0(function1, z1Var);
                        }
                    };
                    mVarA2.G(objN3);
                }
                Function0 function4 = (Function0) objN3;
                if (petPolicyDetailView4 != null) {
                    i13 = i11;
                } else {
                    i13 = i11;
                }
                CheckInStepperKt.Stepper(iC2, function3, function4, 0, i13, mVarA2, 3072, 0);
                mVarA2 = mVarA2;
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                i10 = i11;
                petPolicyDetailView3 = petPolicyDetailView4;
            } else {
                mVarA2.n();
                petPolicyDetailView3 = petPolicyDetailView2;
                i10 = i8;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.i2
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInPetPolicyScreenKt.NumberOfDogsSection$lambda$4(i5, function1, petPolicyDetailView3, i10, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i6 |= 384;
        petPolicyDetailView2 = petPolicyDetailView;
        i7 = i4 & 8;
        if (i7 != 0) {
            if ((i3 & 3072) == 0) {
                i8 = i2;
                if (mVarA2.w(i8)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i6 |= i9;
            }
            if ((i6 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i6 & 1)) {
                if (i14 != 0) {
                    petPolicyDetailView4 = null;
                } else {
                    petPolicyDetailView4 = petPolicyDetailView2;
                }
                if (i7 == 0) {
                }
                if (n1.w.P()) {
                    n1.w.Y(1873630597, i6, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.NumberOfDogsSection (CheckInPetPolicyScreen.kt:188)");
                }
                objN = mVarA2.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = n1.e4.a(i5);
                    mVarA2.G(objN);
                }
                z1Var = (n1.z1) objN;
                androidx.compose.ui.e.a aVar6 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarN3 = androidx.compose.foundation.layout.p2.n(aVar6, padding);
                x2.d0 d0VarB3 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.h(), b2.e.a.i(), mVarA2, 54);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF3 = mVarA2.f();
                androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, eVarN3);
                z2.g.a aVar7 = z2.g.k0;
                function0A = aVar7.a();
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
                n1.z4.b(mVarA, d0VarB3, aVar7.e());
                n1.z4.b(mVarA, i0VarF3, aVar7.g());
                function2B = aVar7.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                n1.z4.b(mVarA, eVarE3, aVar7.f());
                androidx.compose.foundation.layout.g3 g3Var3 = androidx.compose.foundation.layout.g3.a;
                if (petPolicyDetailView4 != null) {
                    numberOfDogsLabel = petPolicyDetailView4.getNumberOfDogsLabel();
                } else {
                    numberOfDogsLabel = null;
                }
                if (numberOfDogsLabel == null) {
                    numberOfDogsLabel = "";
                }
                if (petPolicyDetailView4 != null) {
                    numberOfDogsInfoText = petPolicyDetailView4.getNumberOfDogsInfoText();
                } else {
                    numberOfDogsInfoText = null;
                }
                DescribableSection(numberOfDogsLabel, numberOfDogsInfoText != null ? numberOfDogsInfoText : "", null, mVarA2, 0, 4);
                androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.f3.d(g3Var3, aVar6, 1.0f, false, 2, (Object) null), mVarA2, 0);
                int iC3 = z1Var.c();
                i12 = i6 & 112;
                if (i12 == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN2 = mVarA2.N();
                if (z2) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.g2
                        public final Object invoke() {
                            return CheckInPetPolicyScreenKt.NumberOfDogsSection$lambda$3$0$0(function1, z1Var);
                        }
                    };
                    mVarA2.G(objN2);
                } else {
                    objN2 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.g2
                        public final Object invoke() {
                            return CheckInPetPolicyScreenKt.NumberOfDogsSection$lambda$3$0$0(function1, z1Var);
                        }
                    };
                    mVarA2.G(objN2);
                }
                Function0 function5 = (Function0) objN2;
                if (i12 == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objN3 = mVarA2.N();
                if (z3) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.h2
                        public final Object invoke() {
                            return CheckInPetPolicyScreenKt.NumberOfDogsSection$lambda$3$1$0(function1, z1Var);
                        }
                    };
                    mVarA2.G(objN3);
                } else {
                    objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.h2
                        public final Object invoke() {
                            return CheckInPetPolicyScreenKt.NumberOfDogsSection$lambda$3$1$0(function1, z1Var);
                        }
                    };
                    mVarA2.G(objN3);
                }
                Function0 function6 = (Function0) objN3;
                if (petPolicyDetailView4 != null) {
                    i13 = i11;
                } else {
                    i13 = i11;
                }
                CheckInStepperKt.Stepper(iC3, function5, function6, 0, i13, mVarA2, 3072, 0);
                mVarA2 = mVarA2;
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                i10 = i11;
                petPolicyDetailView3 = petPolicyDetailView4;
            } else {
                mVarA2.n();
                petPolicyDetailView3 = petPolicyDetailView2;
                i10 = i8;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.i2
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInPetPolicyScreenKt.NumberOfDogsSection$lambda$4(i5, function1, petPolicyDetailView3, i10, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i6 |= 3072;
        i8 = i2;
        if ((i6 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i6 & 1)) {
            if (i14 != 0) {
                petPolicyDetailView4 = null;
            } else {
                petPolicyDetailView4 = petPolicyDetailView2;
            }
            if (i7 == 0) {
            }
            if (n1.w.P()) {
                n1.w.Y(1873630597, i6, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.NumberOfDogsSection (CheckInPetPolicyScreen.kt:188)");
            }
            objN = mVarA2.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = n1.e4.a(i5);
                mVarA2.G(objN);
            }
            z1Var = (n1.z1) objN;
            androidx.compose.ui.e.a aVar8 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarN4 = androidx.compose.foundation.layout.p2.n(aVar8, padding);
            x2.d0 d0VarB4 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.h(), b2.e.a.i(), mVarA2, 54);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF4 = mVarA2.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVarN4);
            z2.g.a aVar9 = z2.g.k0;
            function0A = aVar9.a();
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
            n1.z4.b(mVarA, d0VarB4, aVar9.e());
            n1.z4.b(mVarA, i0VarF4, aVar9.g());
            function2B = aVar9.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE4, aVar9.f());
            androidx.compose.foundation.layout.g3 g3Var4 = androidx.compose.foundation.layout.g3.a;
            if (petPolicyDetailView4 != null) {
                numberOfDogsLabel = petPolicyDetailView4.getNumberOfDogsLabel();
            } else {
                numberOfDogsLabel = null;
            }
            if (numberOfDogsLabel == null) {
                numberOfDogsLabel = "";
            }
            if (petPolicyDetailView4 != null) {
                numberOfDogsInfoText = petPolicyDetailView4.getNumberOfDogsInfoText();
            } else {
                numberOfDogsInfoText = null;
            }
            DescribableSection(numberOfDogsLabel, numberOfDogsInfoText != null ? numberOfDogsInfoText : "", null, mVarA2, 0, 4);
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.f3.d(g3Var4, aVar8, 1.0f, false, 2, (Object) null), mVarA2, 0);
            int iC4 = z1Var.c();
            i12 = i6 & 112;
            if (i12 == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            objN2 = mVarA2.N();
            if (z2) {
                objN2 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.g2
                    public final Object invoke() {
                        return CheckInPetPolicyScreenKt.NumberOfDogsSection$lambda$3$0$0(function1, z1Var);
                    }
                };
                mVarA2.G(objN2);
            } else {
                objN2 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.g2
                    public final Object invoke() {
                        return CheckInPetPolicyScreenKt.NumberOfDogsSection$lambda$3$0$0(function1, z1Var);
                    }
                };
                mVarA2.G(objN2);
            }
            Function0 function7 = (Function0) objN2;
            if (i12 == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            objN3 = mVarA2.N();
            if (z3) {
                objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.h2
                    public final Object invoke() {
                        return CheckInPetPolicyScreenKt.NumberOfDogsSection$lambda$3$1$0(function1, z1Var);
                    }
                };
                mVarA2.G(objN3);
            } else {
                objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.h2
                    public final Object invoke() {
                        return CheckInPetPolicyScreenKt.NumberOfDogsSection$lambda$3$1$0(function1, z1Var);
                    }
                };
                mVarA2.G(objN3);
            }
            Function0 function8 = (Function0) objN3;
            if (petPolicyDetailView4 != null) {
                i13 = i11;
            } else {
                i13 = i11;
            }
            CheckInStepperKt.Stepper(iC4, function7, function8, 0, i13, mVarA2, 3072, 0);
            mVarA2 = mVarA2;
            mVarA2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            i10 = i11;
            petPolicyDetailView3 = petPolicyDetailView4;
        } else {
            mVarA2.n();
            petPolicyDetailView3 = petPolicyDetailView2;
            i10 = i8;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.i2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInPetPolicyScreenKt.NumberOfDogsSection$lambda$4(i5, function1, petPolicyDetailView3, i10, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NumberOfDogsSection$lambda$3$0$0(Function1 function1, n1.z1 z1Var) {
        z1Var.f(z1Var.c() - 1);
        function1.invoke(Integer.valueOf(z1Var.c()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NumberOfDogsSection$lambda$3$1$0(Function1 function1, n1.z1 z1Var) {
        z1Var.f(z1Var.c() + 1);
        function1.invoke(Integer.valueOf(z1Var.c()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NumberOfDogsSection$lambda$4(int i, Function1 function1, PetPolicyDetailView petPolicyDetailView, int i2, int i3, int i4, n1.m mVar, int i5) {
        NumberOfDogsSection(i, function1, petPolicyDetailView, i2, mVar, n1.b3.a(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    private static final void OverviewPetPolicy(final String str, n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        n1.m mVarA = mVar.A(1842895490);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1842895490, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.OverviewPetPolicy (CheckInPetPolicyScreen.kt:154)");
            }
            String str2 = str == null ? "" : str;
            mVar2 = mVarA;
            jg.j(str2, androidx.compose.foundation.layout.p2.r(paddingModifier, ResortKeyFragment.ALPHA_INVISIBLE, padding, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), e3.a.a(R.color.vista_on_surface_variant, mVarA, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().c(), mVar2, 48, 0, 131064);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        n1.w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.f2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInPetPolicyScreenKt.OverviewPetPolicy$lambda$0(str, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverviewPetPolicy$lambda$0(String str, int i, n1.m mVar, int i2) {
        OverviewPetPolicy(str, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0066  */
    /* JADX WARN: Code duplicated, block: B:32:0x006c  */
    /* JADX WARN: Code duplicated, block: B:33:0x006f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0076  */
    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:40:0x007f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0088  */
    /* JADX WARN: Code duplicated, block: B:46:0x008c  */
    /* JADX WARN: Code duplicated, block: B:48:0x008f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0097  */
    /* JADX WARN: Code duplicated, block: B:51:0x009a  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:70:0x0119  */
    /* JADX WARN: Code duplicated, block: B:72:0x011f  */
    /* JADX WARN: Code duplicated, block: B:75:0x012c  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    public static final void PetPolicyScreen(@NotNull final Function0<Unit> function0, @NotNull final Function0<Unit> function1, @Nullable PetPolicyDetailView petPolicyDetailView, @NotNull final Function1<? super Integer, Unit> function2, @NotNull final Function1<? super Integer, Unit> function3, int i, @Nullable n1.m mVar, final int i2, final int i3) {
        int i4;
        PetPolicyDetailView petPolicyDetailView2;
        int i5;
        int i6;
        int i7;
        boolean z;
        n1.m mVar2;
        final PetPolicyDetailView petPolicyDetailView3;
        final int i8;
        n1.w3 w3VarC;
        final PetPolicyDetailView petPolicyDetailView4;
        final int i9;
        int i10;
        int i11;
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function1, "onTermsAndConditionClick");
        Intrinsics.checkNotNullParameter(function2, "onUpdatePetNumber");
        Intrinsics.checkNotNullParameter(function3, "onSave");
        n1.m mVarA = mVar.A(-226309578);
        if ((i2 & 6) == 0) {
            i4 = (mVarA.P(function0) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= mVarA.P(function1) ? 32 : 16;
        }
        int i12 = i3 & 4;
        if (i12 == 0) {
            if ((i2 & 384) == 0) {
                petPolicyDetailView2 = petPolicyDetailView;
                i4 |= mVarA.changed(petPolicyDetailView2) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                if (mVarA.P(function2)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i4 |= i11;
            }
            if ((i2 & 24576) == 0) {
                if (mVarA.P(function3)) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i10 = 8192;
                }
                i4 |= i10;
            }
            i5 = i3 & 32;
            if (i5 != 0) {
                if ((196608 & i2) == 0) {
                    i6 = i;
                    if (mVarA.w(i6)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i4 |= i7;
                }
                if ((74899 & i4) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i4 & 1)) {
                    if (i12 != 0) {
                        petPolicyDetailView4 = null;
                    } else {
                        petPolicyDetailView4 = petPolicyDetailView2;
                    }
                    if (i5 != 0) {
                        i9 = 0;
                    } else {
                        i9 = i6;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-226309578, i4, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.PetPolicyScreen (CheckInPetPolicyScreen.kt:81)");
                    }
                    long jK = androidx.compose.ui.graphics.i0.b.k();
                    androidx.compose.foundation.layout.u3 u3VarF = androidx.compose.foundation.layout.c4.f(androidx.compose.foundation.layout.u3.a, mVarA, 6);
                    v1.b bVarE = v1.v.e(946473722, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.r2
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInPetPolicyScreenKt.PetPolicyScreen$lambda$0(petPolicyDetailView4, function0, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54);
                    v1.b bVarE2 = v1.v.e(-1205009413, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.s2
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInPetPolicyScreenKt.PetPolicyScreen$lambda$1(petPolicyDetailView4, function3, i9, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54);
                    v1.b bVarE3 = v1.v.e(-750714171, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.t2
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CheckInPetPolicyScreenKt.PetPolicyScreen$lambda$2(petPolicyDetailView4, i9, function2, function1, (androidx.compose.foundation.layout.s2) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54);
                    PetPolicyDetailView petPolicyDetailView5 = petPolicyDetailView4;
                    mVar2 = mVarA;
                    int i13 = i9;
                    jb.f((androidx.compose.ui.e) null, bVarE, bVarE2, (Function2) null, (Function2) null, 0, jK, 0L, u3VarF, bVarE3, mVar2, 806879664, 185);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    i8 = i13;
                    petPolicyDetailView3 = petPolicyDetailView5;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    petPolicyDetailView3 = petPolicyDetailView2;
                    i8 = i6;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.d2
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInPetPolicyScreenKt.PetPolicyScreen$lambda$3(function0, function1, petPolicyDetailView3, function2, function3, i8, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 196608;
            i6 = i;
            if ((74899 & i4) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i4 & 1)) {
                if (i12 != 0) {
                    petPolicyDetailView4 = null;
                } else {
                    petPolicyDetailView4 = petPolicyDetailView2;
                }
                if (i5 != 0) {
                    i9 = 0;
                } else {
                    i9 = i6;
                }
                if (n1.w.P()) {
                    n1.w.Y(-226309578, i4, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.PetPolicyScreen (CheckInPetPolicyScreen.kt:81)");
                }
                long jK2 = androidx.compose.ui.graphics.i0.b.k();
                androidx.compose.foundation.layout.u3 u3VarF2 = androidx.compose.foundation.layout.c4.f(androidx.compose.foundation.layout.u3.a, mVarA, 6);
                v1.b bVarE4 = v1.v.e(946473722, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.r2
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInPetPolicyScreenKt.PetPolicyScreen$lambda$0(petPolicyDetailView4, function0, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54);
                v1.b bVarE5 = v1.v.e(-1205009413, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.s2
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInPetPolicyScreenKt.PetPolicyScreen$lambda$1(petPolicyDetailView4, function3, i9, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54);
                v1.b bVarE6 = v1.v.e(-750714171, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.t2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CheckInPetPolicyScreenKt.PetPolicyScreen$lambda$2(petPolicyDetailView4, i9, function2, function1, (androidx.compose.foundation.layout.s2) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54);
                PetPolicyDetailView petPolicyDetailView6 = petPolicyDetailView4;
                mVar2 = mVarA;
                int i14 = i9;
                jb.f((androidx.compose.ui.e) null, bVarE4, bVarE5, (Function2) null, (Function2) null, 0, jK2, 0L, u3VarF2, bVarE6, mVar2, 806879664, 185);
                if (n1.w.P()) {
                    n1.w.X();
                }
                i8 = i14;
                petPolicyDetailView3 = petPolicyDetailView6;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                petPolicyDetailView3 = petPolicyDetailView2;
                i8 = i6;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.d2
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInPetPolicyScreenKt.PetPolicyScreen$lambda$3(function0, function1, petPolicyDetailView3, function2, function3, i8, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 384;
        petPolicyDetailView2 = petPolicyDetailView;
        if ((i2 & 3072) == 0) {
            if (mVarA.P(function2)) {
                i11 = 2048;
            } else {
                i11 = 1024;
            }
            i4 |= i11;
        }
        if ((i2 & 24576) == 0) {
            if (mVarA.P(function3)) {
                i10 = Http2.INITIAL_MAX_FRAME_SIZE;
            } else {
                i10 = 8192;
            }
            i4 |= i10;
        }
        i5 = i3 & 32;
        if (i5 != 0) {
            if ((196608 & i2) == 0) {
                i6 = i;
                if (mVarA.w(i6)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i4 |= i7;
            }
            if ((74899 & i4) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i4 & 1)) {
                if (i12 != 0) {
                    petPolicyDetailView4 = null;
                } else {
                    petPolicyDetailView4 = petPolicyDetailView2;
                }
                if (i5 != 0) {
                    i9 = 0;
                } else {
                    i9 = i6;
                }
                if (n1.w.P()) {
                    n1.w.Y(-226309578, i4, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.PetPolicyScreen (CheckInPetPolicyScreen.kt:81)");
                }
                long jK3 = androidx.compose.ui.graphics.i0.b.k();
                androidx.compose.foundation.layout.u3 u3VarF3 = androidx.compose.foundation.layout.c4.f(androidx.compose.foundation.layout.u3.a, mVarA, 6);
                v1.b bVarE7 = v1.v.e(946473722, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.r2
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInPetPolicyScreenKt.PetPolicyScreen$lambda$0(petPolicyDetailView4, function0, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54);
                v1.b bVarE8 = v1.v.e(-1205009413, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.s2
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInPetPolicyScreenKt.PetPolicyScreen$lambda$1(petPolicyDetailView4, function3, i9, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54);
                v1.b bVarE9 = v1.v.e(-750714171, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.t2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CheckInPetPolicyScreenKt.PetPolicyScreen$lambda$2(petPolicyDetailView4, i9, function2, function1, (androidx.compose.foundation.layout.s2) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54);
                PetPolicyDetailView petPolicyDetailView7 = petPolicyDetailView4;
                mVar2 = mVarA;
                int i15 = i9;
                jb.f((androidx.compose.ui.e) null, bVarE7, bVarE8, (Function2) null, (Function2) null, 0, jK3, 0L, u3VarF3, bVarE9, mVar2, 806879664, 185);
                if (n1.w.P()) {
                    n1.w.X();
                }
                i8 = i15;
                petPolicyDetailView3 = petPolicyDetailView7;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                petPolicyDetailView3 = petPolicyDetailView2;
                i8 = i6;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.d2
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInPetPolicyScreenKt.PetPolicyScreen$lambda$3(function0, function1, petPolicyDetailView3, function2, function3, i8, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 196608;
        i6 = i;
        if ((74899 & i4) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i4 & 1)) {
            if (i12 != 0) {
                petPolicyDetailView4 = null;
            } else {
                petPolicyDetailView4 = petPolicyDetailView2;
            }
            if (i5 != 0) {
                i9 = 0;
            } else {
                i9 = i6;
            }
            if (n1.w.P()) {
                n1.w.Y(-226309578, i4, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.PetPolicyScreen (CheckInPetPolicyScreen.kt:81)");
            }
            long jK4 = androidx.compose.ui.graphics.i0.b.k();
            androidx.compose.foundation.layout.u3 u3VarF4 = androidx.compose.foundation.layout.c4.f(androidx.compose.foundation.layout.u3.a, mVarA, 6);
            v1.b bVarE10 = v1.v.e(946473722, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.r2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInPetPolicyScreenKt.PetPolicyScreen$lambda$0(petPolicyDetailView4, function0, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54);
            v1.b bVarE11 = v1.v.e(-1205009413, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.s2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInPetPolicyScreenKt.PetPolicyScreen$lambda$1(petPolicyDetailView4, function3, i9, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54);
            v1.b bVarE12 = v1.v.e(-750714171, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.t2
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInPetPolicyScreenKt.PetPolicyScreen$lambda$2(petPolicyDetailView4, i9, function2, function1, (androidx.compose.foundation.layout.s2) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54);
            PetPolicyDetailView petPolicyDetailView8 = petPolicyDetailView4;
            mVar2 = mVarA;
            int i16 = i9;
            jb.f((androidx.compose.ui.e) null, bVarE10, bVarE11, (Function2) null, (Function2) null, 0, jK4, 0L, u3VarF4, bVarE12, mVar2, 806879664, 185);
            if (n1.w.P()) {
                n1.w.X();
            }
            i8 = i16;
            petPolicyDetailView3 = petPolicyDetailView8;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            petPolicyDetailView3 = petPolicyDetailView2;
            i8 = i6;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.d2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInPetPolicyScreenKt.PetPolicyScreen$lambda$3(function0, function1, petPolicyDetailView3, function2, function3, i8, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PetPolicyScreen$lambda$0(PetPolicyDetailView petPolicyDetailView, Function0 function0, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(946473722, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.PetPolicyScreen.<anonymous> (CheckInPetPolicyScreen.kt:84)");
            }
            String title = petPolicyDetailView != null ? petPolicyDetailView.getTitle() : null;
            if (title == null) {
                title = "";
            }
            CheckInTopBarKt.CheckInDetailTopBar(title, function0, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PetPolicyScreen$lambda$1(final PetPolicyDetailView petPolicyDetailView, final Function1 function1, final int i, n1.m mVar, int i2) {
        if (mVar.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1205009413, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.PetPolicyScreen.<anonymous> (CheckInPetPolicyScreen.kt:92)");
            }
            gf.c(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(androidx.compose.ui.e.a, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), x3.h.h(88)), (androidx.compose.ui.graphics.x1) null, androidx.compose.ui.graphics.i0.b.k(), 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.foundation.t) null, v1.v.e(855362902, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.p2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInPetPolicyScreenKt.PetPolicyScreen$lambda$1$0(petPolicyDetailView, function1, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 12583302, 122);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PetPolicyScreen$lambda$1$0(PetPolicyDetailView petPolicyDetailView, final Function1 function1, final int i, n1.m mVar, int i2) {
        if (mVar.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(855362902, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.PetPolicyScreen.<anonymous>.<anonymous> (CheckInPetPolicyScreen.kt:98)");
            }
            String primaryButtonText = petPolicyDetailView != null ? petPolicyDetailView.getPrimaryButtonText() : null;
            if (primaryButtonText == null) {
                primaryButtonText = "";
            }
            String str = primaryButtonText;
            androidx.compose.ui.e eVarN = androidx.compose.foundation.layout.p2.n(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(androidx.compose.ui.e.a, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), x3.h.h(56)), x3.h.h(16));
            boolean zChanged = mVar.changed(function1) | mVar.w(i);
            Object objN = mVar.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.j2
                    public final Object invoke() {
                        return CheckInPetPolicyScreenKt.PetPolicyScreen$lambda$1$0$0$0(function1, i);
                    }
                };
                mVar.G(objN);
            }
            CheckInButtonKt.CheckInButton((Function0) objN, str, eVarN, null, mVar, 384, 8);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PetPolicyScreen$lambda$1$0$0$0(Function1 function1, int i) {
        function1.invoke(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PetPolicyScreen$lambda$2(PetPolicyDetailView petPolicyDetailView, int i, final Function1 function1, Function0 function0, androidx.compose.foundation.layout.s2 s2Var, n1.m mVar, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(s2Var, "paddingValues");
        if ((i2 & 6) == 0) {
            i3 = i2 | (mVar.changed(s2Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (mVar.e((i3 & 19) != 18, i3 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-750714171, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.PetPolicyScreen.<anonymous> (CheckInPetPolicyScreen.kt:109)");
            }
            if (petPolicyDetailView == null) {
                mVar.s(-631057517);
                mVar.q();
            } else {
                mVar.s(-631057516);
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
                x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), aVar2.k(), mVar, 0);
                int iHashCode2 = Long.hashCode(n1.h.b(mVar, 0));
                n1.i0 i0VarF2 = mVar.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar, aVar);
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
                String informationalText = petPolicyDetailView.getInformationalText();
                if (informationalText == null) {
                    informationalText = "";
                }
                OverviewPetPolicy(informationalText, mVar, 0);
                m327VerticalSpacerkHDZbjc(ResortKeyFragment.ALPHA_INVISIBLE, mVar, 0, 1);
                float f = 1;
                i1.f6.c((androidx.compose.ui.e) null, x3.h.h(f), e3.a.a(R.color.vista_info_surface, mVar, 0), mVar, 48, 1);
                String maxPetCount = petPolicyDetailView.getMaxPetCount();
                int i4 = maxPetCount != null ? Integer.parseInt(maxPetCount) : 2;
                boolean zChanged = mVar.changed(function1);
                Object objN = mVar.N();
                if (zChanged || objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.q2
                        public final Object invoke(Object obj) {
                            return CheckInPetPolicyScreenKt.PetPolicyScreen$lambda$2$0$0$0$0$0(function1, ((Integer) obj).intValue());
                        }
                    };
                    mVar.G(objN);
                }
                NumberOfDogsSection(i, (Function1) objN, petPolicyDetailView, i4, mVar, 0, 0);
                i1.f6.c((androidx.compose.ui.e) null, x3.h.h(f), e3.a.a(R.color.vista_info_surface, mVar, 0), mVar, 48, 1);
                m327VerticalSpacerkHDZbjc(ResortKeyFragment.ALPHA_INVISIBLE, mVar, 0, 1);
                androidx.compose.ui.e eVar = paddingModifier;
                String petFeeTitle = petPolicyDetailView.getPetFeeTitle();
                if (petFeeTitle == null) {
                    petFeeTitle = "";
                }
                String petFeeDescription = petPolicyDetailView.getPetFeeDescription();
                if (petFeeDescription == null) {
                    petFeeDescription = "";
                }
                DescribableSection(petFeeTitle, petFeeDescription, eVar, mVar, 384, 0);
                m327VerticalSpacerkHDZbjc(ResortKeyFragment.ALPHA_INVISIBLE, mVar, 0, 1);
                String petAgreementTitle = petPolicyDetailView.getPetAgreementTitle();
                if (petAgreementTitle == null) {
                    petAgreementTitle = "";
                }
                String petAgreementDescription = petPolicyDetailView.getPetAgreementDescription();
                if (petAgreementDescription == null) {
                    petAgreementDescription = "";
                }
                String petAgreementLinkText = petPolicyDetailView.getPetAgreementLinkText();
                TermsAndConditionsSection(petAgreementTitle, petAgreementDescription, petAgreementLinkText == null ? "" : petAgreementLinkText, function0, mVar, 0);
                mVar.i();
                mVar.i();
                mVar.q();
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
    public static final Unit PetPolicyScreen$lambda$2$0$0$0$0$0(Function1 function1, int i) {
        function1.invoke(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PetPolicyScreen$lambda$3(Function0 function0, Function0 function1, PetPolicyDetailView petPolicyDetailView, Function1 function2, Function1 function3, int i, int i2, int i3, n1.m mVar, int i4) {
        PetPolicyScreen(function0, function1, petPolicyDetailView, function2, function3, i, mVar, n1.b3.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    public static final void PetsRoute(@Nullable OlciSimplPetPolicyViewModel olciSimplPetPolicyViewModel, @NotNull final Function0<Unit> function0, @NotNull final Function0<Unit> function1, @Nullable n1.m mVar, final int i, final int i2) {
        final OlciSimplPetPolicyViewModel olciSimplPetPolicyViewModel2;
        int i3;
        final OlciSimplPetPolicyViewModel olciSimplPetPolicyViewModel3;
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function1, "onTermsAndConditionClick");
        n1.m mVarA = mVar.A(26005773);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                olciSimplPetPolicyViewModel2 = olciSimplPetPolicyViewModel;
                int i4 = mVarA.P(olciSimplPetPolicyViewModel2) ? 4 : 2;
                i3 = i4 | i;
            } else {
                olciSimplPetPolicyViewModel2 = olciSimplPetPolicyViewModel;
            }
            i3 = i4 | i;
        } else {
            olciSimplPetPolicyViewModel2 = olciSimplPetPolicyViewModel;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function1) ? 256 : 128;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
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
                olciSimplPetPolicyViewModel2 = (OlciSimplPetPolicyViewModel) r1VarC;
                i3 &= -15;
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(26005773, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.PetsRoute (CheckInPetPolicyScreen.kt:54)");
            }
            n1.v4 v4VarA = w5.a.a(olciSimplPetPolicyViewModel2.getUiState(), (androidx.lifecycle.e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVarA, 0, 7);
            int numberOfPets = PetsRoute$lambda$0(v4VarA).getNumberOfPets();
            PetPolicyContent petPolicyContent = PetsRoute$lambda$0(v4VarA).getPetPolicyContent();
            PetPolicyDetailView petPolicyContentDetail = petPolicyContent != null ? petPolicyContent.getPetPolicyContentDetail() : null;
            boolean zP = mVarA.P(olciSimplPetPolicyViewModel2);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.l2
                    public final Object invoke(Object obj) {
                        return CheckInPetPolicyScreenKt.PetsRoute$lambda$1$0(olciSimplPetPolicyViewModel2, ((Integer) obj).intValue());
                    }
                };
                mVarA.G(objN);
            }
            Function1 function2 = (Function1) objN;
            boolean zP2 = mVarA.P(olciSimplPetPolicyViewModel2) | ((i3 & 112) == 32);
            Object objN2 = mVarA.N();
            if (zP2 || objN2 == n1.m.a.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.m2
                    public final Object invoke(Object obj) {
                        return CheckInPetPolicyScreenKt.PetsRoute$lambda$2$0(olciSimplPetPolicyViewModel2, function0, ((Integer) obj).intValue());
                    }
                };
                mVarA.G(objN2);
            }
            OlciSimplPetPolicyViewModel olciSimplPetPolicyViewModel4 = olciSimplPetPolicyViewModel2;
            PetPolicyScreen(function0, function1, petPolicyContentDetail, function2, (Function1) objN2, numberOfPets, mVarA, (i3 >> 3) & WebSocketProtocol.PAYLOAD_SHORT, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
            olciSimplPetPolicyViewModel3 = olciSimplPetPolicyViewModel4;
        } else {
            mVarA.n();
            olciSimplPetPolicyViewModel3 = olciSimplPetPolicyViewModel2;
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.n2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInPetPolicyScreenKt.PetsRoute$lambda$3(olciSimplPetPolicyViewModel3, function0, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final PetPolicyUIState PetsRoute$lambda$0(n1.v4<PetPolicyUIState> v4Var) {
        return (PetPolicyUIState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PetsRoute$lambda$1$0(OlciSimplPetPolicyViewModel olciSimplPetPolicyViewModel, int i) {
        olciSimplPetPolicyViewModel.onUpdatePetCounter(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PetsRoute$lambda$2$0(OlciSimplPetPolicyViewModel olciSimplPetPolicyViewModel, Function0 function0, int i) {
        olciSimplPetPolicyViewModel.savePetInformation(i, function0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PetsRoute$lambda$3(OlciSimplPetPolicyViewModel olciSimplPetPolicyViewModel, Function0 function0, Function0 function1, int i, int i2, n1.m mVar, int i3) {
        PetsRoute(olciSimplPetPolicyViewModel, function0, function1, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void PreviewPetPolicyScreen(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(603141624);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(603141624, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.PreviewPetPolicyScreen (CheckInPetPolicyScreen.kt:241)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInPetPolicyScreenKt.INSTANCE.m336getLambda$2033625727$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.o2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInPetPolicyScreenKt.PreviewPetPolicyScreen$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewPetPolicyScreen$lambda$0(int i, n1.m mVar, int i2) {
        PreviewPetPolicyScreen(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void TermsAndConditionsSection(String str, String str2, String str3, Function0<Unit> function0, n1.m mVar, final int i) {
        int i2;
        final Function0<Unit> function1;
        final String str4;
        final String str5;
        final String str6;
        n1.m mVarA = mVar.A(1996650281);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.changed(str3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function0) ? 2048 : 1024;
        }
        if (mVarA.e((i2 & 1171) != 1170, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1996650281, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.TermsAndConditionsSection (CheckInPetPolicyScreen.kt:227)");
            }
            androidx.compose.ui.e eVar = paddingModifier;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVar);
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
            n1.m mVarA2 = n1.z4.a(mVarA);
            n1.z4.b(mVarA2, d0VarA, aVar.e());
            n1.z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA2, eVarE, aVar.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            CheckInTermsKt.CheckInTerms(str, str2, str3, function0, mVarA, i2 & 8190, 0);
            str6 = str;
            str5 = str2;
            str4 = str3;
            function1 = function0;
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            function1 = function0;
            str4 = str3;
            str5 = str2;
            str6 = str;
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.e2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInPetPolicyScreenKt.TermsAndConditionsSection$lambda$1(str6, str5, str4, function1, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TermsAndConditionsSection$lambda$1(String str, String str2, String str3, Function0 function0, int i, n1.m mVar, int i2) {
        TermsAndConditionsSection(str, str2, str3, function0, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: VerticalSpacer-kHDZbjc, reason: not valid java name */
    private static final void m327VerticalSpacerkHDZbjc(final float f, n1.m mVar, final int i, final int i2) {
        int i3;
        n1.m mVarA = mVar.A(518146519);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.u(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if (mVarA.e((i3 & 3) != 2, i3 & 1)) {
            if (i4 != 0) {
                f = x3.h.h(24);
            }
            if (n1.w.P()) {
                n1.w.Y(518146519, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.VerticalSpacer (CheckInPetPolicyScreen.kt:217)");
            }
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(androidx.compose.ui.e.a, f), mVarA, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.c2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInPetPolicyScreenKt.VerticalSpacer_kHDZbjc$lambda$0(f, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerticalSpacer_kHDZbjc$lambda$0(float f, int i, int i2, n1.m mVar, int i3) {
        m327VerticalSpacerkHDZbjc(f, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
