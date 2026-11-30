package com.go.disney.disneycruise.athome.fragment;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.work.WorkManager;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.app.FragmentUtils;
import com.go.disney.disneycruise.app.navigation.DclFoundationActivityType;
import com.go.disney.disneycruise.app.navigation.DclFoundationBaseActivity;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.activity.AtHomeFoundationBaseActivity;
import com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.data.ViewModelProviderFactory;
import com.go.disney.disneycruise.athome.hybrid.plugin.AuthTokenStore;
import com.go.disney.disneycruise.athome.manager.APIRepo;
import com.go.disney.disneycruise.athome.manager.AlertDialogListener;
import com.go.disney.disneycruise.athome.model.UserData;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.ReservationDataClass;
import com.go.disney.disneycruise.athome.profile.settings.Settings;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.ContentLoadingDialogBuilder;
import com.go.disney.disneycruise.athome.utils.DCLPresentationDelegate;
import com.go.disney.disneycruise.athome.utils.UserReservations;
import com.go.disney.disneycruise.athome.utils.Utils;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.athome.vendomatic.ConfigValueConstants;
import com.go.disney.disneycruise.athome.viewmodel.EdocsViewModel;
import com.go.disney.disneycruise.athome.viewmodel.OlciViewModel;
import com.go.disney.disneycruise.athome.viewmodel.OlciViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel;
import com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModelFactory;
import com.go.disney.disneycruise.data.model.ReportPrefs;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.widget.ContentLoadingDialog;
import com.go.disney.disneycruise.widget.ErrorBanner;
import com.go.disney.flutter.engines.AtHomeExploreEngine;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AtHomeBaseFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b'\u0018\u00002\u00020\u00012\u00020\u0002:\u0003fghB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\b\u00100\u001a\u00020-H\u0002J\b\u00101\u001a\u00020-H\u0004J\b\u00102\u001a\u00020-H\u0002J\b\u00103\u001a\u00020-H\u0016J\b\u00104\u001a\u00020-H\u0016J\u0010\u00105\u001a\u00020-2\u0006\u00106\u001a\u000207H\u0016J\b\u00108\u001a\u00020-H\u0016J\u001a\u00109\u001a\u00020-2\u0006\u0010:\u001a\u00020;2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\u0010\u0010<\u001a\u00020-2\u0006\u0010=\u001a\u00020\u0006H\u0016J$\u0010>\u001a\u00020-2\b\u0010:\u001a\u0004\u0018\u00010;2\b\u0010?\u001a\u0004\u0018\u00010@2\b\u0010A\u001a\u0004\u0018\u00010@J$\u0010B\u001a\u00020-2\b\u0010:\u001a\u0004\u0018\u00010;2\b\u0010A\u001a\u0004\u0018\u00010@2\b\u0010?\u001a\u0004\u0018\u00010@J.\u0010B\u001a\u00020-2\b\u0010:\u001a\u0004\u0018\u00010;2\b\u0010A\u001a\u0004\u0018\u00010@2\b\u0010?\u001a\u0004\u0018\u00010@2\b\u0010C\u001a\u0004\u0018\u00010@J\u0006\u0010D\u001a\u00020-J\b\u0010E\u001a\u00020-H&J\b\u0010F\u001a\u00020-H\u0016J\b\u0010G\u001a\u00020-H\u0016J\b\u0010H\u001a\u00020-H\u0016J\u0016\u0010I\u001a\u00020-2\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020KJ\b\u0010M\u001a\u00020-H\u0016J\u001a\u0010N\u001a\u00020-2\b\u0010O\u001a\u0004\u0018\u00010@2\u0006\u0010P\u001a\u00020\u0006H\u0004J\b\u0010Q\u001a\u00020-H\u0002J\b\u0010R\u001a\u00020-H\u0002J\"\u0010S\u001a\u0004\u0018\u00010T2\u0006\u0010U\u001a\u00020K2\u0006\u0010V\u001a\u00020\u00062\u0006\u0010W\u001a\u00020KH\u0016J\b\u0010X\u001a\u00020\u0010H\u0004J\u0012\u0010Y\u001a\u00020-2\b\u0010Z\u001a\u0004\u0018\u00010[H\u0004J\b\u0010\\\u001a\u00020-H\u0014J\b\u0010]\u001a\u00020\u0006H\u0014J\b\u0010^\u001a\u00020-H\u0014J\u001c\u0010_\u001a\u00020-2\b\u0010?\u001a\u0004\u0018\u00010@2\b\u0010`\u001a\u0004\u0018\u00010@H\u0014J\u001c\u0010a\u001a\u00020-2\b\u0010?\u001a\u0004\u0018\u00010@2\b\u0010`\u001a\u0004\u0018\u00010@H\u0014J\b\u0010b\u001a\u00020\u0006H\u0014J\b\u0010c\u001a\u00020\u0006H\u0014J\b\u0010d\u001a\u00020\u0006H\u0014J\b\u0010e\u001a\u00020-H\u0016R\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u00020\u00068\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010$\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006i"}, d2 = {"Lcom/go/disney/disneycruise/athome/fragment/AtHomeBaseFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "Lcom/go/disney/disneycruise/widget/ErrorBanner$OnInteractionListener;", "<init>", "()V", "value", "", "isServiceErrorBannerShowing", "()Z", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "dialog", "Lcom/go/disney/disneycruise/widget/ContentLoadingDialog;", "reservationViewModel", "Lcom/go/disney/disneycruise/athome/viewmodel/ReservationListViewModel;", "edocsViewModel", "Lcom/go/disney/disneycruise/athome/viewmodel/EdocsViewModel;", "olciViewModel", "Lcom/go/disney/disneycruise/athome/viewmodel/OlciViewModel;", "olciWebTriggered", "reservationListAPIListener", "Lcom/go/disney/disneycruise/athome/fragment/AtHomeBaseFragment$ReservationListAPIListener;", "athomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "fcmTokenData", "Lcom/go/disney/disneycruise/fcm/FcmTokenData;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "reservationListViewModelFactory", "Lcom/go/disney/disneycruise/athome/viewmodel/ReservationListViewModelFactory;", "olciViewModelFactory", "Lcom/go/disney/disneycruise/athome/viewmodel/OlciViewModelFactory;", "workManager", "Landroidx/work/WorkManager;", "flutterManager", "Lcom/go/disney/flutter/engines/AtHomeExploreEngine;", "atHomeGuestData", "Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;", "dclPresentationDelegate", "Lcom/go/disney/disneycruise/athome/utils/DCLPresentationDelegate;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "registerForReservationListUpdates", "makeReservationsApiCall", "observeReservationListResponse", "onResume", "onStart", "onAttach", "context", "Landroid/content/Context;", "onPause", "onViewCreated", "view", "Landroid/view/View;", "onHiddenChanged", "hidden", "showErrorBanner", "title", "", "message", "showErrorBannerWithRetry", "serviceName", "hideErrorBanner", "trackState", "onErrorBannerRetry", "onErrorBannerDismiss", "onDetach", "showContentLoadingDialog", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "", "spinnerColor", "hideContentLoadingDialog", "makePassportTokenCall", "confirmationNumber", "isOlciDisabled", "registerEdocsPassportCallbacks", "registerCheckinPassportCallbacks", "onCreateAnimation", "Landroid/view/animation/Animation;", "transit", "enter", "nextAnim", "getReservationViewModel", "showSignOutDialog", "positiveButtonListener", "Landroid/content/DialogInterface$OnClickListener;", "refreshUIData", "autoUpdate", "restoreViewsState", "onErrorWithRetry", "msg", "onError", "enableShipNetworkMessageFeature", "enableRefreshManagerFeature", "isInAtHomeFlow", "updateProfileUi", "ReservationListAPIListener", "WebFlowEventListener", "ProgressDialogListener", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AtHomeBaseFragment extends DclFragment implements ErrorBanner.OnInteractionListener {
    public static final int $stable = 8;

    @Inject
    @JvmField
    public AtHomeAnalytics atHomeAnalytics;

    @Inject
    @JvmField
    public AtHomeGuestData atHomeGuestData;

    @Inject
    @JvmField
    public AtHomeConfigPreference athomeConfigPreference;

    @Inject
    @JvmField
    public AuthenticationManager authenticationManager;

    @Inject
    @JvmField
    public DCLPresentationDelegate dclPresentationDelegate;
    private ContentLoadingDialog dialog;
    private EdocsViewModel edocsViewModel;

    @Inject
    @JvmField
    public FcmTokenData fcmTokenData;

    @Inject
    @JvmField
    public AtHomeExploreEngine flutterManager;
    private boolean isServiceErrorBannerShowing;
    private OlciViewModel olciViewModel;

    @Inject
    @JvmField
    public OlciViewModelFactory olciViewModelFactory;

    @JvmField
    protected boolean olciWebTriggered;

    @Inject
    @JvmField
    public ParkAppConfiguration parkAppConfiguration;

    @Inject
    @JvmField
    public ProfileManager profileManager;
    private ReservationListAPIListener reservationListAPIListener;

    @Inject
    @JvmField
    public ReservationListViewModelFactory reservationListViewModelFactory;
    private ReservationListViewModel reservationViewModel;

    @Inject
    @JvmField
    public WorkManager workManager;

    /* JADX INFO: compiled from: AtHomeBaseFragment.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&R\u0012\u0010\f\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/athome/fragment/AtHomeBaseFragment$ReservationListAPIListener;", "", "reservationResponseSuccess", "", "reservationDataClass", "Lcom/go/disney/disneycruise/athome/model/reservation/ReservationDataClass;", "reservationResponseError", AnalyticsConstants.WEB_FLOW_ERROR_CODE, "", "progressDialog", "show", "", "isInitialReservationListCall", "()Z", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface ReservationListAPIListener {
        boolean isInitialReservationListCall();

        void progressDialog(boolean show);

        void reservationResponseError(String errorCode);

        void reservationResponseSuccess(ReservationDataClass reservationDataClass);
    }

    protected boolean autoUpdate() {
        return false;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    protected boolean enableRefreshManagerFeature() {
        return false;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    protected boolean enableShipNetworkMessageFeature() {
        return false;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    protected boolean isInAtHomeFlow() {
        return true;
    }

    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    protected void onError(String title, String msg) {
    }

    protected void onErrorWithRetry(String title, String msg) {
    }

    protected void refreshUIData() {
    }

    protected void restoreViewsState() {
    }

    public abstract void trackState();

    public void updateProfileUi() {
    }

    /* JADX INFO: renamed from: isServiceErrorBannerShowing, reason: from getter */
    public final boolean getIsServiceErrorBannerShowing() {
        return this.isServiceErrorBannerShowing;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.AtHomeComponentProvider");
        ((AtHomeComponentProvider) application).getAtHomeComponent().inject(this);
        registerForReservationListUpdates();
        if (this instanceof ReservationListFragment) {
            this.reservationListAPIListener = (ReservationListAPIListener) this;
        }
        hideErrorBanner();
    }

    private final void registerForReservationListUpdates() {
        this.reservationViewModel = getReservationViewModel();
        if (autoUpdate()) {
            observeReservationListResponse();
        }
    }

    /* JADX INFO: compiled from: AtHomeBaseFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0080\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/go/disney/disneycruise/athome/fragment/AtHomeBaseFragment$WebFlowEventListener;", "Landroidx/lifecycle/Observer;", "", "<init>", "(Lcom/go/disney/disneycruise/athome/fragment/AtHomeBaseFragment;)V", "onChanged", "", "value", "(Ljava/lang/Boolean;)V", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class WebFlowEventListener implements Observer<Boolean> {
        public WebFlowEventListener() {
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(Boolean value) {
            if (!UserReservations.getInstance().hasUpdatedData()) {
                if ((AtHomeBaseFragment.this instanceof ReservationListFragment) || UserReservations.getInstance().hasReservationCallFailed()) {
                    return;
                }
                AtHomeBaseFragment.this.restoreViewsState();
                AtHomeBaseFragment.this.makeReservationsApiCall();
                return;
            }
            AtHomeBaseFragment.this.refreshUIData();
        }
    }

    protected final void makeReservationsApiCall() {
        hideErrorBanner();
        ReservationListViewModel reservationViewModel = getReservationViewModel();
        AuthenticationManager authenticationManager = this.authenticationManager;
        Intrinsics.checkNotNull(authenticationManager);
        String userSwid = authenticationManager.getUserSwid();
        Intrinsics.checkNotNull(userSwid);
        reservationViewModel.makeReservationsListAPIRequest(userSwid);
    }

    private final void observeReservationListResponse() {
        ReservationListViewModel reservationListViewModel = this.reservationViewModel;
        ReservationListViewModel reservationListViewModel2 = null;
        if (reservationListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reservationViewModel");
            reservationListViewModel = null;
        }
        reservationListViewModel.getReservationsData().observe(this, new AtHomeBaseFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AtHomeBaseFragment.observeReservationListResponse$lambda$0(this.f$0, (ReservationDataClass) obj);
            }
        }));
        ReservationListViewModel reservationListViewModel3 = this.reservationViewModel;
        if (reservationListViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reservationViewModel");
            reservationListViewModel3 = null;
        }
        reservationListViewModel3.getProgressDialog().observe(this, new ProgressDialogListener());
        ReservationListViewModel reservationListViewModel4 = this.reservationViewModel;
        if (reservationListViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reservationViewModel");
        } else {
            reservationListViewModel2 = reservationListViewModel4;
        }
        reservationListViewModel2.getErrorMsg().observe(this, new AtHomeBaseFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AtHomeBaseFragment.observeReservationListResponse$lambda$1(this.f$0, (String) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:12:0x0061  */
    public static final Unit observeReservationListResponse$lambda$0(AtHomeBaseFragment atHomeBaseFragment, ReservationDataClass reservationDataClass) {
        ReservationListAPIListener reservationListAPIListener = atHomeBaseFragment.reservationListAPIListener;
        if (reservationListAPIListener != null) {
            Intrinsics.checkNotNull(reservationListAPIListener);
            if (reservationListAPIListener.isInitialReservationListCall()) {
                if (reservationDataClass != null && reservationDataClass.getItems().size() > 0) {
                    AtHomeConfigPreference atHomeConfigPreference = atHomeBaseFragment.athomeConfigPreference;
                    Intrinsics.checkNotNull(atHomeConfigPreference);
                    atHomeConfigPreference.setNextCruiseStartDate(reservationDataClass.getItems().get(0).getStartDate());
                    AtHomeConfigPreference atHomeConfigPreference2 = atHomeBaseFragment.athomeConfigPreference;
                    Intrinsics.checkNotNull(atHomeConfigPreference2);
                    atHomeConfigPreference2.setNextCruiseEndDate(reservationDataClass.getItems().get(0).getEndDate());
                } else {
                    AtHomeConfigPreference atHomeConfigPreference3 = atHomeBaseFragment.athomeConfigPreference;
                    Intrinsics.checkNotNull(atHomeConfigPreference3);
                    atHomeConfigPreference3.setNextCruiseStartDate(null);
                    AtHomeConfigPreference atHomeConfigPreference4 = atHomeBaseFragment.athomeConfigPreference;
                    Intrinsics.checkNotNull(atHomeConfigPreference4);
                    atHomeConfigPreference4.setNextCruiseEndDate(null);
                }
                ReservationListAPIListener reservationListAPIListener2 = atHomeBaseFragment.reservationListAPIListener;
                Intrinsics.checkNotNull(reservationListAPIListener2);
                reservationListAPIListener2.reservationResponseSuccess(reservationDataClass);
            } else {
                atHomeBaseFragment.refreshUIData();
            }
        } else {
            atHomeBaseFragment.refreshUIData();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeReservationListResponse$lambda$1(AtHomeBaseFragment atHomeBaseFragment, String str) {
        if (str != null) {
            DCLPresentationDelegate dCLPresentationDelegate = atHomeBaseFragment.dclPresentationDelegate;
            Intrinsics.checkNotNull(dCLPresentationDelegate);
            if (!dCLPresentationDelegate.getIsPendingMessage()) {
                atHomeBaseFragment.onErrorWithRetry(atHomeBaseFragment.getString(R.string.error_title_reservation_list), atHomeBaseFragment.getString(R.string.error_body_reservation_list));
            } else {
                DCLPresentationDelegate dCLPresentationDelegate2 = atHomeBaseFragment.dclPresentationDelegate;
                Intrinsics.checkNotNull(dCLPresentationDelegate2);
                dCLPresentationDelegate2.setPendingError(true);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: AtHomeBaseFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0080\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/go/disney/disneycruise/athome/fragment/AtHomeBaseFragment$ProgressDialogListener;", "Landroidx/lifecycle/Observer;", "", "<init>", "(Lcom/go/disney/disneycruise/athome/fragment/AtHomeBaseFragment;)V", "onChanged", "", "value", "(Ljava/lang/Boolean;)V", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class ProgressDialogListener implements Observer<Boolean> {
        public ProgressDialogListener() {
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(Boolean value) {
            if (value != null) {
                if (AtHomeBaseFragment.this.reservationListAPIListener != null) {
                    ReservationListAPIListener reservationListAPIListener = AtHomeBaseFragment.this.reservationListAPIListener;
                    Intrinsics.checkNotNull(reservationListAPIListener);
                    reservationListAPIListener.progressDialog(value.booleanValue());
                } else if (value.booleanValue()) {
                    AtHomeBaseFragment.this.showContentLoadingDialog(R$color.snowball_loader_background, R.color.lux_lite_blue);
                } else {
                    AtHomeBaseFragment.this.hideContentLoadingDialog();
                }
            }
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.reservationListAPIListener == null && UserReservations.getInstance().hasReservationCallFailed()) {
            DCLPresentationDelegate dCLPresentationDelegate = this.dclPresentationDelegate;
            Intrinsics.checkNotNull(dCLPresentationDelegate);
            if (!dCLPresentationDelegate.getIsPendingMessage()) {
                onErrorWithRetry(getString(R.string.error_title_reservation_list), getString(R.string.error_body_reservation_list));
            } else {
                DCLPresentationDelegate dCLPresentationDelegate2 = this.dclPresentationDelegate;
                Intrinsics.checkNotNull(dCLPresentationDelegate2);
                dCLPresentationDelegate2.setPendingError(true);
            }
        }
        if (getActivity() instanceof DclFoundationAtHomeActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity");
            ((DclFoundationAtHomeActivity) activity).performHighTrustCheck();
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        trackState();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof DclFoundationBaseActivity) {
            this.foundationListener = (DclFoundationActivityType) context;
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (this.reservationListAPIListener == null && UserReservations.getInstance().hasReservationCallFailed()) {
            hideErrorBanner();
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (autoUpdate()) {
            UserReservations.getInstance().observableData().observe(getViewLifecycleOwner(), new WebFlowEventListener());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (!(getActivity() instanceof DclFoundationAtHomeActivity) || hidden) {
            return;
        }
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity");
        ((DclFoundationAtHomeActivity) activity).performHighTrustCheck();
    }

    public final void showErrorBanner(View view, String title, String message) {
        if (this.isServiceErrorBannerShowing || !isAdded() || message == null || view == null) {
            return;
        }
        BannerHelper bannerHelper = this.bannerHelper;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        Boolean bool = Boolean.FALSE;
        bannerHelper.showServiceErrorBanner(fragmentActivityRequireActivity, message, title, bool, bool, this, Boolean.TRUE, (Map<String, ? extends Object>) null, (Exception) null, this, new ReportPrefs(true, null));
        this.isServiceErrorBannerShowing = true;
    }

    public final void showErrorBannerWithRetry(View view, String message, String title) {
        if (this.isServiceErrorBannerShowing || !isAdded() || message == null || title == null) {
            return;
        }
        BannerHelper bannerHelper = this.bannerHelper;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        Boolean bool = Boolean.TRUE;
        bannerHelper.showServiceErrorBanner(fragmentActivityRequireActivity, message, title, bool, bool, this, bool, null, null, this, new ReportPrefs(true, null), true, Boolean.valueOf(getReservationViewModel().isGJEEnabled()));
        this.isServiceErrorBannerShowing = true;
    }

    public final void showErrorBannerWithRetry(View view, String message, String title, String serviceName) {
        if (this.isServiceErrorBannerShowing || !isAdded() || message == null || title == null) {
            return;
        }
        BannerHelper bannerHelper = this.bannerHelper;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        Boolean bool = Boolean.TRUE;
        bannerHelper.showServiceErrorBanner(fragmentActivityRequireActivity, message, title, bool, bool, this, bool, (Map<String, ? extends Object>) null, (Exception) null, this, new ReportPrefs(false, serviceName));
        this.isServiceErrorBannerShowing = true;
    }

    public final void hideErrorBanner() {
        if (getActivity() instanceof AtHomeFoundationBaseActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.activity.AtHomeFoundationBaseActivity");
            ((AtHomeFoundationBaseActivity) activity).hideErrorBanner();
        }
        if (this.isServiceErrorBannerShowing) {
            this.bannerHelper.hideCurrentErrorBanner();
            this.isServiceErrorBannerShowing = false;
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerRetry() {
        this.isServiceErrorBannerShowing = false;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerDismiss() {
        this.isServiceErrorBannerShowing = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        UserReservations.getInstance().removeObserver(this);
    }

    public final void showContentLoadingDialog(int backgroundColor, int spinnerColor) {
        if (this.dialog == null) {
            this.dialog = new ContentLoadingDialogBuilder(getActivity()).setBackgroundColor(backgroundColor).setSpinnerColor(spinnerColor).setCancelable(false).create();
        }
        ContentLoadingDialog contentLoadingDialog = this.dialog;
        Intrinsics.checkNotNull(contentLoadingDialog);
        if (contentLoadingDialog.isShowing()) {
            return;
        }
        ContentLoadingDialog contentLoadingDialog2 = this.dialog;
        Intrinsics.checkNotNull(contentLoadingDialog2);
        contentLoadingDialog2.show();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void hideContentLoadingDialog() {
        ContentLoadingDialog contentLoadingDialog = this.dialog;
        if (contentLoadingDialog != null) {
            Intrinsics.checkNotNull(contentLoadingDialog);
            if (contentLoadingDialog.isShowing()) {
                ContentLoadingDialog contentLoadingDialog2 = this.dialog;
                Intrinsics.checkNotNull(contentLoadingDialog2);
                contentLoadingDialog2.instantDismiss();
            }
        }
    }

    protected final void makePassportTokenCall(String confirmationNumber, boolean isOlciDisabled) {
        if (true == isOlciDisabled) {
            if (this.edocsViewModel == null) {
                ComponentCallbacks2 application = requireActivity().getApplication();
                Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.AtHomeComponentProvider");
                APIRepo aPIRepo = ((AtHomeComponentProvider) application).getAtHomeComponent().getAPIRepo();
                ComponentCallbacks2 application2 = requireActivity().getApplication();
                Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.AtHomeComponentProvider");
                this.edocsViewModel = (EdocsViewModel) ViewModelProviders.of(this, new ViewModelProviderFactory(new EdocsViewModel(aPIRepo, ((AtHomeComponentProvider) application2).getAtHomeComponent().provideUrlsProvider()))).get(EdocsViewModel.class);
                registerEdocsPassportCallbacks();
            }
            this.bannerHelper.hideCurrentErrorBanner();
            EdocsViewModel edocsViewModel = this.edocsViewModel;
            Intrinsics.checkNotNull(edocsViewModel);
            AuthenticationManager authenticationManager = this.authenticationManager;
            Intrinsics.checkNotNull(authenticationManager);
            edocsViewModel.makePassportTokenCall(authenticationManager.getUserSwid(), confirmationNumber);
            return;
        }
        if (this.olciViewModel == null) {
            this.olciViewModel = (OlciViewModel) ViewModelProviders.of(this, this.olciViewModelFactory).get(OlciViewModel.class);
            registerCheckinPassportCallbacks();
        }
        this.bannerHelper.hideCurrentErrorBanner();
        AuthenticationManager authenticationManager2 = this.authenticationManager;
        Intrinsics.checkNotNull(authenticationManager2);
        AtHomeAnalytics atHomeAnalytics = this.atHomeAnalytics;
        Intrinsics.checkNotNull(atHomeAnalytics);
        AuthTokenStore authTokenStore = new AuthTokenStore(authenticationManager2, atHomeAnalytics);
        AtHomeGuestData atHomeGuestData = this.atHomeGuestData;
        Intrinsics.checkNotNull(atHomeGuestData);
        UserData userData = atHomeGuestData.getUserData();
        String email = (userData != null ? userData.getEmail() : null) != null ? userData.getEmail() : "";
        OlciViewModel olciViewModel = this.olciViewModel;
        Intrinsics.checkNotNull(olciViewModel);
        AuthenticationManager authenticationManager3 = this.authenticationManager;
        Intrinsics.checkNotNull(authenticationManager3);
        String userSwid = authenticationManager3.getUserSwid();
        Intrinsics.checkNotNull(userSwid);
        olciViewModel.makePassportTokenCall(userSwid, authTokenStore, email);
    }

    private final void registerEdocsPassportCallbacks() {
        EdocsViewModel edocsViewModel = this.edocsViewModel;
        Intrinsics.checkNotNull(edocsViewModel);
        edocsViewModel.getProgressDialog().observe(this, new ProgressDialogListener());
        EdocsViewModel edocsViewModel2 = this.edocsViewModel;
        Intrinsics.checkNotNull(edocsViewModel2);
        edocsViewModel2.getPassportToken().observe(this, new AtHomeBaseFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AtHomeBaseFragment.registerEdocsPassportCallbacks$lambda$3(this.f$0, (String) obj);
            }
        }));
        EdocsViewModel edocsViewModel3 = this.edocsViewModel;
        Intrinsics.checkNotNull(edocsViewModel3);
        edocsViewModel3.getErrorMsg().observe(this, new AtHomeBaseFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AtHomeBaseFragment.registerEdocsPassportCallbacks$lambda$4(this.f$0, (String) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerEdocsPassportCallbacks$lambda$3(final AtHomeBaseFragment atHomeBaseFragment, final String str) {
        Utils.getAlertDialog(atHomeBaseFragment.requireContext(), R.string.open_in_browser, new int[]{R$string.dialog_ok_button, R$string.dialog_cancel_button}, new AlertDialogListener() { // from class: com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment$$ExternalSyntheticLambda0
            @Override // com.go.disney.disneycruise.athome.manager.AlertDialogListener
            public final void onPositiveButtonClick() {
                AtHomeBaseFragment.registerEdocsPassportCallbacks$lambda$3$lambda$2(this.f$0, str);
            }
        }).show();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerEdocsPassportCallbacks$lambda$3$lambda$2(AtHomeBaseFragment atHomeBaseFragment, String str) {
        ComponentCallbacks2 application = atHomeBaseFragment.requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.AtHomeComponentProvider");
        Settings settingsProvideAtHomeSettings = ((AtHomeComponentProvider) application).getAtHomeComponent().provideAtHomeSettings();
        EdocsViewModel edocsViewModel = atHomeBaseFragment.edocsViewModel;
        Intrinsics.checkNotNull(edocsViewModel);
        String oLCIDomainName = edocsViewModel.getOLCIDomainName(settingsProvideAtHomeSettings);
        String string = atHomeBaseFragment.getString(R.string.edocs_url, oLCIDomainName, str);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (settingsProvideAtHomeSettings.getEnvironmentName() != null && StringsKt.equals(settingsProvideAtHomeSettings.getEnvironmentName(), atHomeBaseFragment.getResources().getString(R.string.environment_production_title), true)) {
            string = atHomeBaseFragment.getString(R.string.edocs_prod_url, oLCIDomainName, str);
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(string));
        if (intent.resolveActivity(atHomeBaseFragment.requireActivity().getPackageManager()) != null) {
            atHomeBaseFragment.olciWebTriggered = true;
            atHomeBaseFragment.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerEdocsPassportCallbacks$lambda$4(AtHomeBaseFragment atHomeBaseFragment, String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (TextUtils.isDigitsOnly(s)) {
            int i = Integer.parseInt(s);
            try {
                if (atHomeBaseFragment.getResources().getResourceName(i) != null) {
                    atHomeBaseFragment.onError(null, atHomeBaseFragment.getString(i));
                }
            } catch (Resources.NotFoundException e) {
                AtHomeAnalytics atHomeAnalytics = atHomeBaseFragment.atHomeAnalytics;
                Intrinsics.checkNotNull(atHomeAnalytics);
                atHomeAnalytics.recordHandledException(e);
                atHomeBaseFragment.onError(atHomeBaseFragment.getString(R.string.error_code, s), atHomeBaseFragment.getString(R.string.error_title));
            }
        } else {
            atHomeBaseFragment.onError(s, atHomeBaseFragment.getString(R.string.error_title));
        }
        return Unit.INSTANCE;
    }

    private final void registerCheckinPassportCallbacks() {
        OlciViewModel olciViewModel = this.olciViewModel;
        Intrinsics.checkNotNull(olciViewModel);
        olciViewModel.getProgressDialog().observe(this, new ProgressDialogListener());
        OlciViewModel olciViewModel2 = this.olciViewModel;
        Intrinsics.checkNotNull(olciViewModel2);
        olciViewModel2.getPassportToken().observe(this, new AtHomeBaseFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AtHomeBaseFragment.registerCheckinPassportCallbacks$lambda$6(this.f$0, (String) obj);
            }
        }));
        OlciViewModel olciViewModel3 = this.olciViewModel;
        Intrinsics.checkNotNull(olciViewModel3);
        olciViewModel3.getErrorMsg().observe(this, new AtHomeBaseFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AtHomeBaseFragment.registerCheckinPassportCallbacks$lambda$7(this.f$0, (String) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerCheckinPassportCallbacks$lambda$6(final AtHomeBaseFragment atHomeBaseFragment, final String str) {
        Utils.getAlertDialog(atHomeBaseFragment.requireContext(), R.string.open_in_browser, new int[]{R$string.dialog_ok_button, R$string.dialog_cancel_button}, new AlertDialogListener() { // from class: com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment$$ExternalSyntheticLambda5
            @Override // com.go.disney.disneycruise.athome.manager.AlertDialogListener
            public final void onPositiveButtonClick() {
                AtHomeBaseFragment.registerCheckinPassportCallbacks$lambda$6$lambda$5(this.f$0, str);
            }
        }).show();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerCheckinPassportCallbacks$lambda$6$lambda$5(AtHomeBaseFragment atHomeBaseFragment, String str) {
        String str2;
        AtHomeConfigPreference atHomeConfigPreference = atHomeBaseFragment.athomeConfigPreference;
        Intrinsics.checkNotNull(atHomeConfigPreference);
        String baseOlciUrl = atHomeConfigPreference.getBaseOlciUrl();
        AtHomeConfigPreference atHomeConfigPreference2 = atHomeBaseFragment.athomeConfigPreference;
        Intrinsics.checkNotNull(atHomeConfigPreference2);
        String ociUrl = atHomeConfigPreference2.getOciUrl();
        OlciViewModel olciViewModel = atHomeBaseFragment.olciViewModel;
        Intrinsics.checkNotNull(olciViewModel);
        Item selectedReservation = olciViewModel.getSelectedReservation();
        if (selectedReservation != null) {
            AtHomeConfigPreference atHomeConfigPreference3 = atHomeBaseFragment.athomeConfigPreference;
            Intrinsics.checkNotNull(atHomeConfigPreference3);
            if (atHomeConfigPreference3.isFeatureOciEnabled()) {
                str2 = ociUrl + atHomeBaseFragment.getString(R.string.olci_path_and_query, selectedReservation.getConfirmationNumber(), str);
            } else {
                str2 = baseOlciUrl + atHomeBaseFragment.getString(R.string.olci_path_and_query, selectedReservation.getConfirmationNumber(), str);
            }
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str2).buildUpon().appendQueryParameter(ConfigValueConstants.AT_HOME_OLCI_KEY_ID, ConfigValueConstants.AT_HOME_OLCI_VALUE).build());
            if (intent.resolveActivity(atHomeBaseFragment.requireActivity().getPackageManager()) != null) {
                atHomeBaseFragment.olciWebTriggered = true;
                atHomeBaseFragment.startActivity(intent);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerCheckinPassportCallbacks$lambda$7(AtHomeBaseFragment atHomeBaseFragment, String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (TextUtils.isDigitsOnly(s)) {
            int i = Integer.parseInt(s);
            try {
                if (atHomeBaseFragment.getResources().getResourceName(i) != null) {
                    atHomeBaseFragment.onError(null, atHomeBaseFragment.getString(i));
                }
            } catch (Resources.NotFoundException e) {
                AtHomeAnalytics atHomeAnalytics = atHomeBaseFragment.atHomeAnalytics;
                Intrinsics.checkNotNull(atHomeAnalytics);
                atHomeAnalytics.recordHandledException(e);
                atHomeBaseFragment.onError(atHomeBaseFragment.getString(R.string.error_code, s), atHomeBaseFragment.getString(R.string.error_title));
            }
        } else {
            atHomeBaseFragment.onError(s, atHomeBaseFragment.getString(R.string.error_title));
        }
        return Unit.INSTANCE;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public Animation onCreateAnimation(int transit, boolean enter, int nextAnim) {
        if (FragmentUtils.INSTANCE.getDisableFragmentAnimations()) {
            Animation animation = new Animation() { // from class: com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment$onCreateAnimation$a$1
            };
            animation.setDuration(0L);
            return animation;
        }
        return super.onCreateAnimation(transit, enter, nextAnim);
    }

    protected final ReservationListViewModel getReservationViewModel() {
        if (this.reservationViewModel == null) {
            this.reservationViewModel = (ReservationListViewModel) ViewModelProviders.of(requireActivity(), this.reservationListViewModelFactory).get(ReservationListViewModel.class);
        }
        ReservationListViewModel reservationListViewModel = this.reservationViewModel;
        if (reservationListViewModel != null) {
            return reservationListViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("reservationViewModel");
        return null;
    }

    protected final void showSignOutDialog(DialogInterface.OnClickListener positiveButtonListener) {
        AlertDialog alertDialogCreate = new AlertDialog.Builder(requireContext()).setMessage(R.string.more_signout_dialog_text).setNegativeButton(R$string.dcl_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment$$ExternalSyntheticLambda8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                AtHomeBaseFragment.showSignOutDialog$lambda$8(dialogInterface, i);
            }
        }).setPositiveButton(R.string.sign_out, positiveButtonListener).setCancelable(false).create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        alertDialogCreate.show();
        alertDialogCreate.getButton(-2).setAllCaps(false);
        alertDialogCreate.getButton(-1).setAllCaps(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSignOutDialog$lambda$8(DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        dialogInterface.cancel();
    }
}
