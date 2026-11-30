package com.disney.wdpro.eservices_ui.olci.ui.components;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.disney.wdpro.eservices_ui.olci.databinding.ActivityCheckinBinding;
import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;
import com.disney.wdpro.eservices_ui.olci.ui.components.utils.LocalViewModelFactoryKt;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.ResortCheckInFragment;
import com.disney.wdpro.eservices_ui.olci.viewmodels.ResortCheckInViewmodel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a9\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e²\u0006\f\u0010\r\u001a\u00020\f8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/eservices_ui/olci/viewmodels/ResortCheckInViewmodel;", "viewModel", "Lcom/disney/wdpro/eservices_ui/olci/databinding/ActivityCheckinBinding;", "checkInActivityBinding", "", "pageKey", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "", "OlciFragmentContainerComponent", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/eservices_ui/olci/viewmodels/ResortCheckInViewmodel;Lcom/disney/wdpro/eservices_ui/olci/databinding/ActivityCheckinBinding;Ljava/lang/String;Ljava/lang/String;Ln1/m;II)V", "Lcom/disney/wdpro/eservices_ui/olci/viewmodels/ResortCheckInViewmodel$ResortCheckInState;", "state", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInFragmentContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInFragmentContainer.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInFragmentContainerKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,67:1\n75#2:68\n1282#3,6:69\n1282#3,6:75\n1282#3,6:81\n85#4:87\n*S KotlinDebug\n*F\n+ 1 CheckInFragmentContainer.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInFragmentContainerKt\n*L\n28#1:68\n32#1:69,6\n40#1:75,6\n44#1:81,6\n29#1:87\n*E\n"})
public final class CheckInFragmentContainerKt {
    public static final void OlciFragmentContainerComponent(@Nullable androidx.compose.ui.e eVar, @NotNull final ResortCheckInViewmodel resortCheckInViewmodel, @NotNull final ActivityCheckinBinding activityCheckinBinding, @NotNull final String str, @NotNull final String str2, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        final androidx.compose.ui.e eVar3;
        Intrinsics.checkNotNullParameter(resortCheckInViewmodel, "viewModel");
        Intrinsics.checkNotNullParameter(activityCheckinBinding, "checkInActivityBinding");
        Intrinsics.checkNotNullParameter(str, "pageKey");
        Intrinsics.checkNotNullParameter(str2, RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER);
        n1.m mVarA = mVar.A(1646204325);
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
            i3 |= mVarA.P(resortCheckInViewmodel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(activityCheckinBinding) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.changed(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA.changed(str2) ? 16384 : 8192;
        }
        if (mVarA.e((i3 & 9363) != 9362, i3 & 1)) {
            androidx.compose.ui.e eVar4 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(1646204325, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.OlciFragmentContainerComponent (CheckInFragmentContainer.kt:26)");
            }
            final ResortCheckInActivity resortCheckInActivity = (ResortCheckInActivity) mVarA.l(LocalViewModelFactoryKt.getLocalFragmentActivity());
            final n1.v4 v4VarA = n1.j4.a(resortCheckInViewmodel.getResortCheckInState(), (CoroutineContext) null, mVarA, 0, 1);
            Unit unit = Unit.INSTANCE;
            boolean zP = mVarA.P(resortCheckInViewmodel) | ((i3 & 7168) == 2048) | ((57344 & i3) == 16384);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new CheckInFragmentContainerKt$OlciFragmentContainerComponent$1$1(resortCheckInViewmodel, str, str2, null);
                mVarA.G(objN);
            }
            n1.z0.g(unit, (Function2) objN, mVarA, 6);
            boolean zP2 = mVarA.P(activityCheckinBinding);
            Object objN2 = mVarA.N();
            if (zP2 || objN2 == n1.m.a.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.d2
                    public final Object invoke(Object obj) {
                        return CheckInFragmentContainerKt.OlciFragmentContainerComponent$lambda$2$0(activityCheckinBinding, (Context) obj);
                    }
                };
                mVarA.G(objN2);
            }
            Function1 function1 = (Function1) objN2;
            boolean zChanged = mVarA.changed(v4VarA) | mVarA.P(resortCheckInActivity);
            Object objN3 = mVarA.N();
            if (zChanged || objN3 == n1.m.a.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.e2
                    public final Object invoke(Object obj) {
                        return CheckInFragmentContainerKt.OlciFragmentContainerComponent$lambda$3$0(resortCheckInActivity, v4VarA, (ConstraintLayout) obj);
                    }
                };
                mVarA.G(objN3);
            }
            int i5 = (i3 << 3) & 112;
            androidx.compose.ui.e eVar5 = eVar4;
            androidx.compose.ui.viewinterop.o.b(function1, eVar5, (Function1) objN3, mVarA, i5, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar5;
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.f2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInFragmentContainerKt.OlciFragmentContainerComponent$lambda$4(eVar3, resortCheckInViewmodel, activityCheckinBinding, str, str2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final ResortCheckInViewmodel.ResortCheckInState OlciFragmentContainerComponent$lambda$0(n1.v4<? extends ResortCheckInViewmodel.ResortCheckInState> v4Var) {
        return (ResortCheckInViewmodel.ResortCheckInState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConstraintLayout OlciFragmentContainerComponent$lambda$2$0(ActivityCheckinBinding activityCheckinBinding, Context context) {
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return activityCheckinBinding.getRoot();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit OlciFragmentContainerComponent$lambda$3$0(ResortCheckInActivity resortCheckInActivity, n1.v4 v4Var, ConstraintLayout constraintLayout) {
        FragmentNavigationEntry.b bVarV;
        FragmentNavigationEntry.b bVarM;
        Intrinsics.checkNotNullParameter(constraintLayout, "view");
        ResortCheckInViewmodel.ResortCheckInState resortCheckInStateOlciFragmentContainerComponent$lambda$0 = OlciFragmentContainerComponent$lambda$0(v4Var);
        if (Intrinsics.areEqual(resortCheckInStateOlciFragmentContainerComponent$lambda$0, ResortCheckInViewmodel.ResortCheckInState.NavigateFragment.INSTANCE)) {
            com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) resortCheckInActivity).navigator;
            if (cVar != null && (bVarV = cVar.v(ResortCheckInFragment.INSTANCE.newInstance(null))) != null && (bVarM = bVarV.m()) != null) {
                bVarM.navigate();
            }
        } else if (resortCheckInStateOlciFragmentContainerComponent$lambda$0 instanceof ResortCheckInViewmodel.ResortCheckInState.NavigateUri) {
            com.disney.wdpro.aligator.c cVar2 = ((com.disney.wdpro.commons.d) resortCheckInActivity).navigator;
            if (cVar2 != null) {
                ResortCheckInViewmodel.ResortCheckInState resortCheckInStateOlciFragmentContainerComponent$lambda$1 = OlciFragmentContainerComponent$lambda$0(v4Var);
                ResortCheckInViewmodel.ResortCheckInState.NavigateUri navigateUri = resortCheckInStateOlciFragmentContainerComponent$lambda$1 instanceof ResortCheckInViewmodel.ResortCheckInState.NavigateUri ? (ResortCheckInViewmodel.ResortCheckInState.NavigateUri) resortCheckInStateOlciFragmentContainerComponent$lambda$1 : null;
                String uri = navigateUri != null ? navigateUri.getUri() : null;
                if (uri == null) {
                    uri = "";
                }
                cVar2.o(new IntentNavigationEntry.b(com.disney.wdpro.commons.deeplink.o0.c(com.disney.wdpro.commons.deeplink.o0.a(resortCheckInActivity, uri))).m());
            }
            resortCheckInActivity.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OlciFragmentContainerComponent$lambda$4(androidx.compose.ui.e eVar, ResortCheckInViewmodel resortCheckInViewmodel, ActivityCheckinBinding activityCheckinBinding, String str, String str2, int i, int i2, n1.m mVar, int i3) {
        OlciFragmentContainerComponent(eVar, resortCheckInViewmodel, activityCheckinBinding, str, str2, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
