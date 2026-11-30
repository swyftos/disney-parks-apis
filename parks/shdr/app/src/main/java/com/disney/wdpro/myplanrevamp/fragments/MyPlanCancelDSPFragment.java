package com.disney.wdpro.myplanrevamp.fragments;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.guestphotolib.dialog.PhotoDialog;
import com.disney.wdpro.guestphotolib.model.GuestImageModel;
import com.disney.wdpro.guestphotolib.model.GuestPhotoEnvironment;
import com.disney.wdpro.guestphotolib.services.GuestImageHttpClient;
import com.disney.wdpro.myplanrevamp.MyPlanRevampNavigationEntriesProvider;
import com.disney.wdpro.myplanrevamp.adapters.MyPlanCancelDSPListAdapter;
import com.disney.wdpro.myplanrevamp.databinding.FragmentMyplanCancelDspBinding;
import com.disney.wdpro.myplanrevamp.di.MyPlanRevampUIComponentProvider;
import com.disney.wdpro.myplanrevamp.model.CancelTicketInfo;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.myplanrevamp.utlis.MyPlanDspExpansionAcpUtils;
import com.disney.wdpro.myplanrevamp.utlis.ViewUtils;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanCancelDSPViewModel;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.adapter.ViewBindingBaseAdapter;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanLoadingDialog;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.util.annimations.LoadingAnimationUtil;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 U2\u00020\u0001:\u0001UBG\b\u0002\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010DH\u0016J$\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020H2\b\u0010I\u001a\u0004\u0018\u00010J2\b\u0010C\u001a\u0004\u0018\u00010DH\u0016J\u001a\u0010K\u001a\u00020B2\u0006\u0010L\u001a\u00020F2\b\u0010C\u001a\u0004\u0018\u00010DH\u0016J\b\u0010M\u001a\u00020\u0006H\u0016J\b\u0010N\u001a\u00020BH\u0002J\b\u0010O\u001a\u00020BH\u0002J\b\u0010P\u001a\u00020BH\u0002J\b\u0010Q\u001a\u00020BH\u0002J\b\u0010R\u001a\u00020BH\u0002J\b\u0010S\u001a\u00020BH\u0002J\b\u0010T\u001a\u00020BH\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001d\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010#\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001e\u0010)\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001e\u0010/\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001e\u00105\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001e\u0010;\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@¨\u0006V"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanCancelDSPFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "cancelTicketInfos", "", "Lcom/disney/wdpro/myplanrevamp/model/CancelTicketInfo;", "dspTrackProductName", "", "dspTrackFacilityId", "dspTrackProductType", "dspTrackTimeSlot", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "binding", "Lcom/disney/wdpro/myplanrevamp/databinding/FragmentMyplanCancelDspBinding;", "myPlanDSPCancelAdapter", "Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanCancelDSPListAdapter;", "navigator", "Lcom/disney/wdpro/commons/navigation/NavigationExecutor;", "dspCancelListCopy", "Lcom/disney/wdpro/myplanrevamp/utlis/MyPlanDspExpansionAcpUtils$DSPCancelListCopy;", "dialog", "Lcom/disney/wdpro/support/dialog/MulanLoadingDialog;", "myPlanCancelDSPViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanCancelDSPViewModel;", "dspCancelIds", "", "dspCancelSuccessDialog", "Lcom/disney/wdpro/support/dialog/MulanStyleDialog$Builder;", "photoDialogTitle", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "myPlanRevampNavigationEntriesProvider", "Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;", "getMyPlanRevampNavigationEntriesProvider", "()Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;", "setMyPlanRevampNavigationEntriesProvider", "(Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;)V", "guestPhotoEnvironment", "Lcom/disney/wdpro/guestphotolib/model/GuestPhotoEnvironment;", "getGuestPhotoEnvironment", "()Lcom/disney/wdpro/guestphotolib/model/GuestPhotoEnvironment;", "setGuestPhotoEnvironment", "(Lcom/disney/wdpro/guestphotolib/model/GuestPhotoEnvironment;)V", "guestImageHttpClient", "Lcom/disney/wdpro/guestphotolib/services/GuestImageHttpClient;", "getGuestImageHttpClient", "()Lcom/disney/wdpro/guestphotolib/services/GuestImageHttpClient;", "setGuestImageHttpClient", "(Lcom/disney/wdpro/guestphotolib/services/GuestImageHttpClient;)V", "myPlanTrackingHelper", "Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "getMyPlanTrackingHelper", "()Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "setMyPlanTrackingHelper", "(Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "getAnalyticsPageName", "initCancelButtonStatus", "initLoadingDialog", "showDialog", "dismissDialog", "observeLiveData", "showDspCancelSuccessDialogWindow", "setResultAndFinish", "Companion", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanCancelDSPFragment extends BaseFragment {
    public static final int CODE_CANCELED = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public ACPUtils acpUtils;
    private FragmentMyplanCancelDspBinding binding;
    private final List<CancelTicketInfo> cancelTicketInfos;
    private MulanLoadingDialog dialog;
    private List<String> dspCancelIds;
    private MyPlanDspExpansionAcpUtils.DSPCancelListCopy dspCancelListCopy;
    private MulanStyleDialog.Builder dspCancelSuccessDialog;
    private final String dspTrackFacilityId;
    private final String dspTrackProductName;
    private final String dspTrackProductType;
    private final String dspTrackTimeSlot;

    @Inject
    public GuestImageHttpClient guestImageHttpClient;

    @Inject
    public GuestPhotoEnvironment guestPhotoEnvironment;
    private MyPlanCancelDSPViewModel myPlanCancelDSPViewModel;
    private MyPlanCancelDSPListAdapter myPlanDSPCancelAdapter;

    @Inject
    public MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider;

    @Inject
    public MyPlanTrackingHelper myPlanTrackingHelper;
    private NavigationExecutor navigator;
    private String photoDialogTitle;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanCancelDSPFragment$Companion;", "", "<init>", "()V", "CODE_CANCELED", "", "newInstance", "Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanCancelDSPFragment;", "cancelTicketInfos", "", "Lcom/disney/wdpro/myplanrevamp/model/CancelTicketInfo;", "dspTrackProductName", "", "dspTrackFacilityId", "dspTrackProductType", "dspTrackTimeSlot", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ MyPlanCancelDSPFragment newInstance$default(Companion companion, List list, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 2) != 0) {
                str = "";
            }
            if ((i & 4) != 0) {
                str2 = "";
            }
            if ((i & 8) != 0) {
                str3 = "";
            }
            if ((i & 16) != 0) {
                str4 = "";
            }
            return companion.newInstance(list, str, str2, str3, str4);
        }

        public final MyPlanCancelDSPFragment newInstance(List<CancelTicketInfo> cancelTicketInfos, String dspTrackProductName, String dspTrackFacilityId, String dspTrackProductType, String dspTrackTimeSlot) {
            Intrinsics.checkNotNullParameter(cancelTicketInfos, "cancelTicketInfos");
            return new MyPlanCancelDSPFragment(cancelTicketInfos, dspTrackProductName, dspTrackFacilityId, dspTrackProductType, dspTrackTimeSlot, null);
        }
    }

    private MyPlanCancelDSPFragment(List<CancelTicketInfo> list, String str, String str2, String str3, String str4) {
        this.cancelTicketInfos = list;
        this.dspTrackProductName = str;
        this.dspTrackFacilityId = str2;
        this.dspTrackProductType = str3;
        this.dspTrackTimeSlot = str4;
        this.dspCancelIds = new ArrayList();
        this.photoDialogTitle = "";
    }

    /* synthetic */ MyPlanCancelDSPFragment(List list, String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? "" : str4);
    }

    public /* synthetic */ MyPlanCancelDSPFragment(List list, String str, String str2, String str3, String str4, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str, str2, str3, str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismissDialog() {
        MulanLoadingDialog mulanLoadingDialog = this.dialog;
        MulanLoadingDialog mulanLoadingDialog2 = null;
        if (mulanLoadingDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            mulanLoadingDialog = null;
        }
        if (mulanLoadingDialog.isShowing()) {
            MulanLoadingDialog mulanLoadingDialog3 = this.dialog;
            if (mulanLoadingDialog3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialog");
            } else {
                mulanLoadingDialog2 = mulanLoadingDialog3;
            }
            mulanLoadingDialog2.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initCancelButtonStatus() {
        FragmentMyplanCancelDspBinding fragmentMyplanCancelDspBinding = this.binding;
        if (fragmentMyplanCancelDspBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanCancelDspBinding = null;
        }
        fragmentMyplanCancelDspBinding.cancelDspBtn.setEnabled(!this.dspCancelIds.isEmpty());
    }

    private final void initLoadingDialog() {
        MulanLoadingDialog mulanLoadingDialog = new MulanLoadingDialog(getContext(), R.style.MulanLoadingDialog);
        this.dialog = mulanLoadingDialog;
        mulanLoadingDialog.setCancelable(true);
        MulanLoadingDialog mulanLoadingDialog2 = this.dialog;
        MulanLoadingDialog mulanLoadingDialog3 = null;
        if (mulanLoadingDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            mulanLoadingDialog2 = null;
        }
        mulanLoadingDialog2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanCancelDSPFragment$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.f$0.dismissDialog();
            }
        });
        LoadingAnimationUtil loadingAnimationUtil = LoadingAnimationUtil.INSTANCE;
        MulanLoadingDialog mulanLoadingDialog4 = this.dialog;
        if (mulanLoadingDialog4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
        } else {
            mulanLoadingDialog3 = mulanLoadingDialog4;
        }
        loadingAnimationUtil.showLoadingPage(mulanLoadingDialog3);
    }

    private final void observeLiveData() {
        MyPlanCancelDSPViewModel myPlanCancelDSPViewModel = this.myPlanCancelDSPViewModel;
        MyPlanCancelDSPViewModel myPlanCancelDSPViewModel2 = null;
        if (myPlanCancelDSPViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlanCancelDSPViewModel");
            myPlanCancelDSPViewModel = null;
        }
        myPlanCancelDSPViewModel.getCancelDsp().observe(getViewLifecycleOwner(), new MyPlanCancelDSPFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanCancelDSPFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanCancelDSPFragment.observeLiveData$lambda$3(this.f$0, (Boolean) obj);
            }
        }));
        MyPlanCancelDSPViewModel myPlanCancelDSPViewModel3 = this.myPlanCancelDSPViewModel;
        if (myPlanCancelDSPViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlanCancelDSPViewModel");
        } else {
            myPlanCancelDSPViewModel2 = myPlanCancelDSPViewModel3;
        }
        myPlanCancelDSPViewModel2.getGuestImageDates().observe(getViewLifecycleOwner(), new MyPlanCancelDSPFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanCancelDSPFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanCancelDSPFragment.observeLiveData$lambda$5(this.f$0, (GuestImageModel) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$3(MyPlanCancelDSPFragment myPlanCancelDSPFragment, Boolean bool) {
        myPlanCancelDSPFragment.dismissDialog();
        if (bool.booleanValue()) {
            myPlanCancelDSPFragment.showDspCancelSuccessDialogWindow();
            myPlanCancelDSPFragment.getMyPlanTrackingHelper().trackingCancelDSPEvent(MyPlanTrackingConstants.EVENT_DSP_CANCEL_SUCCESS, String.valueOf(myPlanCancelDSPFragment.dspCancelIds.size()), myPlanCancelDSPFragment.dspTrackProductName, myPlanCancelDSPFragment.dspTrackFacilityId, myPlanCancelDSPFragment.dspTrackProductType, myPlanCancelDSPFragment.dspTrackTimeSlot);
        } else {
            ViewUtils viewUtils = ViewUtils.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = myPlanCancelDSPFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            ViewUtils.showToast$default(viewUtils, fragmentActivityRequireActivity, myPlanCancelDSPFragment.getString(R.string.message_notification_change_failed), MulanBanner.BannerType.ERROR, false, 8, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$5(MyPlanCancelDSPFragment myPlanCancelDSPFragment, GuestImageModel guestImageModel) {
        if (guestImageModel != null) {
            String str = myPlanCancelDSPFragment.getGuestPhotoEnvironment().getMediaServiceUrl() + guestImageModel.getImageUrl();
            Context contextRequireContext = myPlanCancelDSPFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            Interceptor imageInterceptor = myPlanCancelDSPFragment.getGuestImageHttpClient().imageInterceptor;
            Intrinsics.checkNotNullExpressionValue(imageInterceptor, "imageInterceptor");
            PhotoDialog.Builder builder = new PhotoDialog.Builder(contextRequireContext, imageInterceptor);
            builder.setPhotoUrl(str);
            builder.setTicketNumberEnd(myPlanCancelDSPFragment.photoDialogTitle);
            builder.build().show();
        } else {
            ViewUtils viewUtils = ViewUtils.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = myPlanCancelDSPFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            ViewUtils.showToast$default(viewUtils, fragmentActivityRequireActivity, myPlanCancelDSPFragment.getString(R.string.message_notification_change_failed), MulanBanner.BannerType.ERROR, false, 8, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onCreateView$lambda$0(MyPlanCancelDSPFragment myPlanCancelDSPFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        myPlanCancelDSPFragment.requireActivity().finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onCreateView$lambda$1(MyPlanCancelDSPFragment myPlanCancelDSPFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        myPlanCancelDSPFragment.showDialog();
        MyPlanCancelDSPViewModel myPlanCancelDSPViewModel = myPlanCancelDSPFragment.myPlanCancelDSPViewModel;
        if (myPlanCancelDSPViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlanCancelDSPViewModel");
            myPlanCancelDSPViewModel = null;
        }
        myPlanCancelDSPViewModel.cancelDspEntitlements(myPlanCancelDSPFragment.dspCancelIds);
        myPlanCancelDSPFragment.getMyPlanTrackingHelper().trackingCancelDSPEvent(MyPlanTrackingConstants.EVENT_DSP_CANCEL_CLICK, String.valueOf(myPlanCancelDSPFragment.dspCancelIds.size()), myPlanCancelDSPFragment.dspTrackProductName, myPlanCancelDSPFragment.dspTrackFacilityId, myPlanCancelDSPFragment.dspTrackProductType, myPlanCancelDSPFragment.dspTrackTimeSlot);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setResultAndFinish() {
        requireActivity().setResult(1);
        requireActivity().finish();
    }

    private final void showDialog() {
        MulanLoadingDialog mulanLoadingDialog = this.dialog;
        MulanLoadingDialog mulanLoadingDialog2 = null;
        if (mulanLoadingDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            mulanLoadingDialog = null;
        }
        if (mulanLoadingDialog.isShowing()) {
            return;
        }
        MulanLoadingDialog mulanLoadingDialog3 = this.dialog;
        if (mulanLoadingDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
        } else {
            mulanLoadingDialog2 = mulanLoadingDialog3;
        }
        mulanLoadingDialog2.show();
    }

    private final void showDspCancelSuccessDialogWindow() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        MulanStyleDialog.Builder builder = new MulanStyleDialog.Builder(contextRequireContext);
        MyPlanDspExpansionAcpUtils.DSPCancelListCopy dSPCancelListCopy = this.dspCancelListCopy;
        MyPlanDspExpansionAcpUtils.DSPCancelListCopy dSPCancelListCopy2 = null;
        if (dSPCancelListCopy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dspCancelListCopy");
            dSPCancelListCopy = null;
        }
        MulanStyleDialog.Builder mulanTitle = builder.setMulanTitle(dSPCancelListCopy.getSuccessDialogTitle());
        MyPlanDspExpansionAcpUtils.DSPCancelListCopy dSPCancelListCopy3 = this.dspCancelListCopy;
        if (dSPCancelListCopy3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dspCancelListCopy");
            dSPCancelListCopy3 = null;
        }
        MulanStyleDialog.Builder mulanMessage = mulanTitle.setMulanMessage(dSPCancelListCopy3.getSuccessDialogMessage());
        MyPlanDspExpansionAcpUtils.DSPCancelListCopy dSPCancelListCopy4 = this.dspCancelListCopy;
        if (dSPCancelListCopy4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dspCancelListCopy");
            dSPCancelListCopy4 = null;
        }
        MulanStyleDialog.Builder positiveButton = mulanMessage.setPositiveButton(dSPCancelListCopy4.getSuccessDialogActiveButton());
        MyPlanDspExpansionAcpUtils.DSPCancelListCopy dSPCancelListCopy5 = this.dspCancelListCopy;
        if (dSPCancelListCopy5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dspCancelListCopy");
        } else {
            dSPCancelListCopy2 = dSPCancelListCopy5;
        }
        MulanStyleDialog.Builder mulanButtonClickListener = positiveButton.setNegativeButton(dSPCancelListCopy2.getSuccessDialogInactiveButton()).setMulanButtonClickListener(new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanCancelDSPFragment.showDspCancelSuccessDialogWindow.1
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onCancelTextClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onNegativeButtonClick() {
                MyPlanTrackingHelper myPlanTrackingHelper = MyPlanCancelDSPFragment.this.getMyPlanTrackingHelper();
                MyPlanDspExpansionAcpUtils.DSPCancelListCopy dSPCancelListCopy6 = MyPlanCancelDSPFragment.this.dspCancelListCopy;
                if (dSPCancelListCopy6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dspCancelListCopy");
                    dSPCancelListCopy6 = null;
                }
                myPlanTrackingHelper.trackingCancelDSPSuccessPopupClickEvent(dSPCancelListCopy6.getSuccessDialogMessage(), "back_to_homepage");
                try {
                    NavigationExecutor navigationExecutor = MyPlanCancelDSPFragment.this.navigator;
                    if (navigationExecutor == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("navigator");
                        navigationExecutor = null;
                    }
                    navigationExecutor.navigate(null, MyPlanCancelDSPFragment.this.getMyPlanRevampNavigationEntriesProvider().getDeepLinkNavigationEntry("wdpr-shdr://tabbar?path=wdpr-shdr://dynamicPage?pageCategory=Home Page"));
                    MyPlanCancelDSPFragment.this.requireActivity().finish();
                } catch (UnsupportedEncodingException e) {
                    ExceptionHandler.normal(e).handleException();
                }
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                MyPlanCancelDSPFragment.this.setResultAndFinish();
                MyPlanTrackingHelper myPlanTrackingHelper = MyPlanCancelDSPFragment.this.getMyPlanTrackingHelper();
                MyPlanDspExpansionAcpUtils.DSPCancelListCopy dSPCancelListCopy6 = MyPlanCancelDSPFragment.this.dspCancelListCopy;
                if (dSPCancelListCopy6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dspCancelListCopy");
                    dSPCancelListCopy6 = null;
                }
                myPlanTrackingHelper.trackingCancelDSPSuccessPopupClickEvent(dSPCancelListCopy6.getSuccessDialogMessage(), "back_to_myplan");
            }
        });
        this.dspCancelSuccessDialog = mulanButtonClickListener;
        Intrinsics.checkNotNull(mulanButtonClickListener);
        mulanButtonClickListener.show();
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final GuestImageHttpClient getGuestImageHttpClient() {
        GuestImageHttpClient guestImageHttpClient = this.guestImageHttpClient;
        if (guestImageHttpClient != null) {
            return guestImageHttpClient;
        }
        Intrinsics.throwUninitializedPropertyAccessException("guestImageHttpClient");
        return null;
    }

    public final GuestPhotoEnvironment getGuestPhotoEnvironment() {
        GuestPhotoEnvironment guestPhotoEnvironment = this.guestPhotoEnvironment;
        if (guestPhotoEnvironment != null) {
            return guestPhotoEnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("guestPhotoEnvironment");
        return null;
    }

    public final MyPlanRevampNavigationEntriesProvider getMyPlanRevampNavigationEntriesProvider() {
        MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider = this.myPlanRevampNavigationEntriesProvider;
        if (myPlanRevampNavigationEntriesProvider != null) {
            return myPlanRevampNavigationEntriesProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myPlanRevampNavigationEntriesProvider");
        return null;
    }

    public final MyPlanTrackingHelper getMyPlanTrackingHelper() {
        MyPlanTrackingHelper myPlanTrackingHelper = this.myPlanTrackingHelper;
        if (myPlanTrackingHelper != null) {
            return myPlanTrackingHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myPlanTrackingHelper");
        return null;
    }

    public final ViewModelProvider.Factory getViewModelFactory() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Object applicationContext = requireContext().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.myplanrevamp.di.MyPlanRevampUIComponentProvider");
        ((MyPlanRevampUIComponentProvider) applicationContext).getMyPlanRevampUIComponent().inject(this);
        this.myPlanCancelDSPViewModel = (MyPlanCancelDSPViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(MyPlanCancelDSPViewModel.class);
        Lifecycle lifecycle = getLifecycle();
        MyPlanCancelDSPViewModel myPlanCancelDSPViewModel = this.myPlanCancelDSPViewModel;
        if (myPlanCancelDSPViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlanCancelDSPViewModel");
            myPlanCancelDSPViewModel = null;
        }
        lifecycle.addObserver(myPlanCancelDSPViewModel);
        ComponentActivity componentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(componentActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.commons.navigation.NavigationExecutor");
        this.navigator = (NavigationExecutor) componentActivityRequireActivity;
        this.dspCancelListCopy = new MyPlanDspExpansionAcpUtils.DSPCancelListCopy(getAcpUtils());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.binding = FragmentMyplanCancelDspBinding.inflate(inflater, container, false);
        initLoadingDialog();
        FragmentMyplanCancelDspBinding fragmentMyplanCancelDspBinding = this.binding;
        FragmentMyplanCancelDspBinding fragmentMyplanCancelDspBinding2 = null;
        if (fragmentMyplanCancelDspBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanCancelDspBinding = null;
        }
        TextView titleTv = fragmentMyplanCancelDspBinding.titleBar.getTitleTv();
        MyPlanDspExpansionAcpUtils.DSPCancelListCopy dSPCancelListCopy = this.dspCancelListCopy;
        if (dSPCancelListCopy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dspCancelListCopy");
            dSPCancelListCopy = null;
        }
        titleTv.setText(dSPCancelListCopy.getPageName());
        FragmentMyplanCancelDspBinding fragmentMyplanCancelDspBinding3 = this.binding;
        if (fragmentMyplanCancelDspBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanCancelDspBinding3 = null;
        }
        fragmentMyplanCancelDspBinding3.titleBar.getBackIv().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanCancelDSPFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanCancelDSPFragment.onCreateView$lambda$0(this.f$0, view);
            }
        });
        FragmentMyplanCancelDspBinding fragmentMyplanCancelDspBinding4 = this.binding;
        if (fragmentMyplanCancelDspBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanCancelDspBinding4 = null;
        }
        MaterialTextView materialTextView = fragmentMyplanCancelDspBinding4.subTitleTv;
        MyPlanDspExpansionAcpUtils.DSPCancelListCopy dSPCancelListCopy2 = this.dspCancelListCopy;
        if (dSPCancelListCopy2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dspCancelListCopy");
            dSPCancelListCopy2 = null;
        }
        materialTextView.setText(dSPCancelListCopy2.getTitle());
        FragmentMyplanCancelDspBinding fragmentMyplanCancelDspBinding5 = this.binding;
        if (fragmentMyplanCancelDspBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanCancelDspBinding5 = null;
        }
        fragmentMyplanCancelDspBinding5.recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.myPlanDSPCancelAdapter = new MyPlanCancelDSPListAdapter(contextRequireContext, CollectionsKt.toMutableList((Collection) this.cancelTicketInfos));
        FragmentMyplanCancelDspBinding fragmentMyplanCancelDspBinding6 = this.binding;
        if (fragmentMyplanCancelDspBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanCancelDspBinding6 = null;
        }
        RecyclerView recyclerView = fragmentMyplanCancelDspBinding6.recyclerView;
        MyPlanCancelDSPListAdapter myPlanCancelDSPListAdapter = this.myPlanDSPCancelAdapter;
        if (myPlanCancelDSPListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlanDSPCancelAdapter");
            myPlanCancelDSPListAdapter = null;
        }
        recyclerView.setAdapter(myPlanCancelDSPListAdapter);
        MyPlanCancelDSPListAdapter myPlanCancelDSPListAdapter2 = this.myPlanDSPCancelAdapter;
        if (myPlanCancelDSPListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlanDSPCancelAdapter");
            myPlanCancelDSPListAdapter2 = null;
        }
        myPlanCancelDSPListAdapter2.setOnItemClickListener(new ViewBindingBaseAdapter.OnItemClickListener<CancelTicketInfo>() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanCancelDSPFragment.onCreateView.2
            @Override // com.disney.wdpro.support.adapter.ViewBindingBaseAdapter.OnItemClickListener
            public void onItemClick(CancelTicketInfo item, int position) {
                Intrinsics.checkNotNullParameter(item, "item");
                item.setSelected(!item.isSelected());
                MyPlanCancelDSPListAdapter myPlanCancelDSPListAdapter3 = MyPlanCancelDSPFragment.this.myPlanDSPCancelAdapter;
                if (myPlanCancelDSPListAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("myPlanDSPCancelAdapter");
                    myPlanCancelDSPListAdapter3 = null;
                }
                myPlanCancelDSPListAdapter3.notifyItemChanged(position);
                if (CollectionsKt.contains(MyPlanCancelDSPFragment.this.dspCancelIds, item.getEntitlementId()) && !item.isSelected()) {
                    TypeIntrinsics.asMutableCollection(MyPlanCancelDSPFragment.this.dspCancelIds).remove(item.getEntitlementId());
                } else if (!CollectionsKt.contains(MyPlanCancelDSPFragment.this.dspCancelIds, item.getEntitlementId()) && item.isSelected()) {
                    List list = MyPlanCancelDSPFragment.this.dspCancelIds;
                    String entitlementId = item.getEntitlementId();
                    Intrinsics.checkNotNull(entitlementId);
                    list.add(entitlementId);
                }
                MyPlanCancelDSPFragment.this.initCancelButtonStatus();
            }
        });
        MyPlanCancelDSPListAdapter myPlanCancelDSPListAdapter3 = this.myPlanDSPCancelAdapter;
        if (myPlanCancelDSPListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlanDSPCancelAdapter");
            myPlanCancelDSPListAdapter3 = null;
        }
        myPlanCancelDSPListAdapter3.setOnClickListener(new MyPlanCancelDSPListAdapter.OnClickLister() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanCancelDSPFragment.onCreateView.3
            @Override // com.disney.wdpro.myplanrevamp.adapters.MyPlanCancelDSPListAdapter.OnClickLister
            public void onGuestPhotoClick(String ticketVid, String displayName) {
                Intrinsics.checkNotNullParameter(ticketVid, "ticketVid");
                Intrinsics.checkNotNullParameter(displayName, "displayName");
                MyPlanCancelDSPFragment.this.photoDialogTitle = displayName;
                MyPlanCancelDSPViewModel myPlanCancelDSPViewModel = MyPlanCancelDSPFragment.this.myPlanCancelDSPViewModel;
                if (myPlanCancelDSPViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("myPlanCancelDSPViewModel");
                    myPlanCancelDSPViewModel = null;
                }
                myPlanCancelDSPViewModel.getGuestImage(ticketVid);
            }
        });
        FragmentMyplanCancelDspBinding fragmentMyplanCancelDspBinding7 = this.binding;
        if (fragmentMyplanCancelDspBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanCancelDspBinding7 = null;
        }
        MaterialButton materialButton = fragmentMyplanCancelDspBinding7.cancelDspBtn;
        MyPlanDspExpansionAcpUtils.DSPCancelListCopy dSPCancelListCopy3 = this.dspCancelListCopy;
        if (dSPCancelListCopy3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dspCancelListCopy");
            dSPCancelListCopy3 = null;
        }
        materialButton.setText(dSPCancelListCopy3.getConfirmButton());
        FragmentMyplanCancelDspBinding fragmentMyplanCancelDspBinding8 = this.binding;
        if (fragmentMyplanCancelDspBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanCancelDspBinding8 = null;
        }
        fragmentMyplanCancelDspBinding8.cancelDspBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanCancelDSPFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanCancelDSPFragment.onCreateView$lambda$1(this.f$0, view);
            }
        });
        for (CancelTicketInfo cancelTicketInfo : this.cancelTicketInfos) {
            if (cancelTicketInfo.isSelected()) {
                List<String> list = this.dspCancelIds;
                String entitlementId = cancelTicketInfo.getEntitlementId();
                Intrinsics.checkNotNull(entitlementId);
                list.add(entitlementId);
            }
        }
        initCancelButtonStatus();
        FragmentMyplanCancelDspBinding fragmentMyplanCancelDspBinding9 = this.binding;
        if (fragmentMyplanCancelDspBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentMyplanCancelDspBinding2 = fragmentMyplanCancelDspBinding9;
        }
        LinearLayout root = fragmentMyplanCancelDspBinding2.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return root;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        observeLiveData();
        getMyPlanTrackingHelper().trackingCancelDSPPageViewEvent();
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setGuestImageHttpClient(GuestImageHttpClient guestImageHttpClient) {
        Intrinsics.checkNotNullParameter(guestImageHttpClient, "<set-?>");
        this.guestImageHttpClient = guestImageHttpClient;
    }

    public final void setGuestPhotoEnvironment(GuestPhotoEnvironment guestPhotoEnvironment) {
        Intrinsics.checkNotNullParameter(guestPhotoEnvironment, "<set-?>");
        this.guestPhotoEnvironment = guestPhotoEnvironment;
    }

    public final void setMyPlanRevampNavigationEntriesProvider(MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(myPlanRevampNavigationEntriesProvider, "<set-?>");
        this.myPlanRevampNavigationEntriesProvider = myPlanRevampNavigationEntriesProvider;
    }

    public final void setMyPlanTrackingHelper(MyPlanTrackingHelper myPlanTrackingHelper) {
        Intrinsics.checkNotNullParameter(myPlanTrackingHelper, "<set-?>");
        this.myPlanTrackingHelper = myPlanTrackingHelper;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }
}
