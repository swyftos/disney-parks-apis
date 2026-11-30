package com.disney.cruise.disneycruise.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.crypto.CryptoHelper;
import com.disney.cruise.disneycruise.onboard.authentication.di.InjectorKt;
import com.disney.cruise.disneycruise.viewmodels.TroubleshootQrViewModel;
import com.disney.cruise.disneycruise.viewmodels.TroubleshootQrViewModelFactory;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.utils.ContentLoadingDialogBuilder;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues;
import com.go.disney.disneycruise.chat.di.ChatComponent;
import com.go.disney.disneycruise.chat.di.ChatComponentProvider;
import com.go.disney.disneycruise.chat.utils.ChatConnectionStatus;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.network.NetworkPreferences;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.onboard.data.globaleagle.GlobalEagleRepository;
import com.go.disney.disneycruise.util.DeviceHelper;
import com.go.disney.disneycruise.widget.ContentLoadingDialog;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TroubleshootingQrFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J&\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u001a\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u001f\u001a\u00020\u0011H\u0016J\b\u0010 \u001a\u00020\u0011H\u0002J\b\u0010!\u001a\u00020\u0011H\u0002J\u0010\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u0010%\u001a\u00020\u00112\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u0010&\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u0005H\u0002J\u0012\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020$H\u0002J\b\u0010+\u001a\u00020\u0011H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/disney/cruise/disneycruise/fragments/TroubleshootingQrFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "<init>", "()V", "isInVoyage", "", "viewModelFactory", "Lcom/disney/cruise/disneycruise/viewmodels/TroubleshootQrViewModelFactory;", "getViewModelFactory", "()Lcom/disney/cruise/disneycruise/viewmodels/TroubleshootQrViewModelFactory;", "setViewModelFactory", "(Lcom/disney/cruise/disneycruise/viewmodels/TroubleshootQrViewModelFactory;)V", "viewModel", "Lcom/disney/cruise/disneycruise/viewmodels/TroubleshootQrViewModel;", "loadingDialog", "Lcom/go/disney/disneycruise/widget/ContentLoadingDialog;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "iv_troubleshoot_qr", "Landroid/widget/ImageView;", "iv_network_troubleshoot_qr", "onViewCreated", "view", "onNetworkConnectivityLost", "initObservers", "fetchQrData", "onQRDataReady", "troubleShootQrData", "", "onQRNetworkDataReady", "onLoadingStateReceived", "isLoading", "encodeAsBitmap", "Landroid/graphics/Bitmap;", "data", "onDestroy", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TroubleshootingQrFragment extends DclFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean isInVoyage;
    private ImageView iv_network_troubleshoot_qr;
    private ImageView iv_troubleshoot_qr;
    private ContentLoadingDialog loadingDialog;
    private TroubleshootQrViewModel viewModel;
    public TroubleshootQrViewModelFactory viewModelFactory;

    public final TroubleshootQrViewModelFactory getViewModelFactory() {
        TroubleshootQrViewModelFactory troubleshootQrViewModelFactory = this.viewModelFactory;
        if (troubleshootQrViewModelFactory != null) {
            return troubleshootQrViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void setViewModelFactory(TroubleshootQrViewModelFactory troubleshootQrViewModelFactory) {
        Intrinsics.checkNotNullParameter(troubleshootQrViewModelFactory, "<set-?>");
        this.viewModelFactory = troubleshootQrViewModelFactory;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.chat.di.ChatComponentProvider");
        ChatComponent chatComponent = ((ChatComponentProvider) application).getChatComponent();
        GuestData guestDataProvideGuestData = InjectorKt.getCommonsComponent(this).provideGuestData();
        Intrinsics.checkNotNullExpressionValue(guestDataProvideGuestData, "provideGuestData(...)");
        GlobalEagleRepository globalEagleRepositoryProvideGlobalEagleRepository = InjectorKt.getCommonsComponent(this).provideGlobalEagleRepository();
        Intrinsics.checkNotNullExpressionValue(globalEagleRepositoryProvideGlobalEagleRepository, "provideGlobalEagleRepository(...)");
        NetworkConnectionHelper networkConnectionHelperProvideNetworkConnectionHelper = InjectorKt.getCommonsComponent(this).provideNetworkConnectionHelper();
        Intrinsics.checkNotNullExpressionValue(networkConnectionHelperProvideNetworkConnectionHelper, "provideNetworkConnectionHelper(...)");
        ParkAppConfiguration parkAppConfigurationProvideApplicationConfiguration = InjectorKt.getCommonsComponent(this).provideApplicationConfiguration();
        Intrinsics.checkNotNullExpressionValue(parkAppConfigurationProvideApplicationConfiguration, "provideApplicationConfiguration(...)");
        SmackConfigValues smackConfigValuesProvideSmackConfigValues = chatComponent.provideSmackConfigValues();
        Intrinsics.checkNotNullExpressionValue(smackConfigValuesProvideSmackConfigValues, "provideSmackConfigValues(...)");
        NetworkPreferences networkPreferencesProvideNetworkPreferences = InjectorKt.getCommonsComponent(this).provideNetworkPreferences();
        Intrinsics.checkNotNullExpressionValue(networkPreferencesProvideNetworkPreferences, "provideNetworkPreferences(...)");
        ChatConnectionStatus chatConnectionStatusProvideChatConnectionStatusLiveData = chatComponent.provideChatConnectionStatusLiveData();
        Intrinsics.checkNotNullExpressionValue(chatConnectionStatusProvideChatConnectionStatusLiveData, "provideChatConnectionStatusLiveData(...)");
        FcmTokenData fcmTokenDataProvideFcmTokenData = InjectorKt.getCommonsComponent(this).provideFcmTokenData();
        Intrinsics.checkNotNullExpressionValue(fcmTokenDataProvideFcmTokenData, "provideFcmTokenData(...)");
        VoyageShipData voyageShipDataProvideVoyageShipData = InjectorKt.getCommonsComponent(this).provideVoyageShipData();
        Intrinsics.checkNotNullExpressionValue(voyageShipDataProvideVoyageShipData, "provideVoyageShipData(...)");
        VoyageStateManager voyageStateManagerProvideVoyageStateManager = InjectorKt.getCommonsComponent(this).provideVoyageStateManager();
        Intrinsics.checkNotNullExpressionValue(voyageStateManagerProvideVoyageStateManager, "provideVoyageStateManager(...)");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        AppMetricsHelper appMetricsHelperProvideAppMetricsHelper = getDclCommonsComponent().provideAppMetricsHelper();
        Intrinsics.checkNotNullExpressionValue(appMetricsHelperProvideAppMetricsHelper, "provideAppMetricsHelper(...)");
        setViewModelFactory(new TroubleshootQrViewModelFactory(guestDataProvideGuestData, globalEagleRepositoryProvideGlobalEagleRepository, networkConnectionHelperProvideNetworkConnectionHelper, parkAppConfigurationProvideApplicationConfiguration, smackConfigValuesProvideSmackConfigValues, networkPreferencesProvideNetworkPreferences, chatConnectionStatusProvideChatConnectionStatusLiveData, fcmTokenDataProvideFcmTokenData, voyageShipDataProvideVoyageShipData, voyageStateManagerProvideVoyageStateManager, new CryptoHelper(contextRequireContext, appMetricsHelperProvideAppMetricsHelper)));
        this.viewModel = (TroubleshootQrViewModel) new ViewModelProvider(this, getViewModelFactory()).get(TroubleshootQrViewModel.class);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.isInVoyage = arguments.getBoolean("troubleshootingQrFragmentIsInVoyage", false);
        }
        initObservers();
        fetchQrData();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.fragment_troubleshooting_qr, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.iv_troubleshoot_qr = (ImageView) view.findViewById(R$id.iv_troubleshoot_qr);
        this.iv_network_troubleshoot_qr = (ImageView) view.findViewById(R$id.iv_network_troubleshoot_qr);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onNetworkConnectivityLost() {
        if (this.isInVoyage) {
            super.onNetworkConnectivityLost();
        }
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.fragments.TroubleshootingQrFragment$initObservers$1, reason: invalid class name */
    /* JADX INFO: compiled from: TroubleshootingQrFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 implements Observer, FunctionAdapter {
        AnonymousClass1() {
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return new FunctionReferenceImpl(1, TroubleshootingQrFragment.this, TroubleshootingQrFragment.class, "onQRDataReady", "onQRDataReady(Ljava/lang/String;)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final void onChanged(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            TroubleshootingQrFragment.this.onQRDataReady(p0);
        }
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.fragments.TroubleshootingQrFragment$initObservers$2, reason: invalid class name */
    /* JADX INFO: compiled from: TroubleshootingQrFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 implements Observer, FunctionAdapter {
        AnonymousClass2() {
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return new FunctionReferenceImpl(1, TroubleshootingQrFragment.this, TroubleshootingQrFragment.class, "onQRNetworkDataReady", "onQRNetworkDataReady(Ljava/lang/String;)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final void onChanged(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            TroubleshootingQrFragment.this.onQRNetworkDataReady(p0);
        }
    }

    private final void initObservers() {
        TroubleshootQrViewModel troubleshootQrViewModel = this.viewModel;
        TroubleshootQrViewModel troubleshootQrViewModel2 = null;
        if (troubleshootQrViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            troubleshootQrViewModel = null;
        }
        troubleshootQrViewModel.getGetTroubleshootQrLiveData().observe(this, new AnonymousClass1());
        TroubleshootQrViewModel troubleshootQrViewModel3 = this.viewModel;
        if (troubleshootQrViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            troubleshootQrViewModel3 = null;
        }
        troubleshootQrViewModel3.getGetNetworkQrLiveData().observe(this, new AnonymousClass2());
        TroubleshootQrViewModel troubleshootQrViewModel4 = this.viewModel;
        if (troubleshootQrViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            troubleshootQrViewModel2 = troubleshootQrViewModel4;
        }
        troubleshootQrViewModel2.getGetLoadingLiveData().observe(this, new AnonymousClass3());
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.fragments.TroubleshootingQrFragment$initObservers$3, reason: invalid class name */
    /* JADX INFO: compiled from: TroubleshootingQrFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass3 implements Observer, FunctionAdapter {
        AnonymousClass3() {
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return new FunctionReferenceImpl(1, TroubleshootingQrFragment.this, TroubleshootingQrFragment.class, "onLoadingStateReceived", "onLoadingStateReceived(Z)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public /* bridge */ /* synthetic */ void onChanged(Object obj) {
            onChanged(((Boolean) obj).booleanValue());
        }

        public final void onChanged(boolean z) {
            TroubleshootingQrFragment.this.onLoadingStateReceived(z);
        }
    }

    private final void fetchQrData() {
        DeviceHelper deviceHelper = DeviceHelper.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        String networkName = deviceHelper.getNetworkName(contextRequireContext);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        String carrierName = deviceHelper.getCarrierName(contextRequireContext2);
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        boolean zIsPowerSaveMode = deviceHelper.isPowerSaveMode(contextRequireContext3);
        TroubleshootQrViewModel troubleshootQrViewModel = this.viewModel;
        if (troubleshootQrViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            troubleshootQrViewModel = null;
        }
        Context contextRequireContext4 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
        troubleshootQrViewModel.fetchQrData(networkName, carrierName, zIsPowerSaveMode, contextRequireContext4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onQRDataReady(String troubleShootQrData) {
        ImageView imageView;
        try {
            Bitmap bitmapEncodeAsBitmap = encodeAsBitmap(troubleShootQrData);
            if (bitmapEncodeAsBitmap == null || (imageView = this.iv_troubleshoot_qr) == null) {
                return;
            }
            imageView.setImageBitmap(bitmapEncodeAsBitmap);
        } catch (WriterException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onQRNetworkDataReady(String troubleShootQrData) {
        ImageView imageView;
        try {
            Bitmap bitmapEncodeAsBitmap = encodeAsBitmap(troubleShootQrData);
            if (bitmapEncodeAsBitmap == null || (imageView = this.iv_network_troubleshoot_qr) == null) {
                return;
            }
            imageView.setImageBitmap(bitmapEncodeAsBitmap);
        } catch (WriterException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLoadingStateReceived(boolean isLoading) {
        if (this.loadingDialog == null) {
            this.loadingDialog = new ContentLoadingDialogBuilder(getContext()).setMessage(R$string.loading_ellipsis).setTextColor(R$color.snowball_blue_native).setSpinnerColor(R.color.lux_lite_blue).create();
        }
        if (isLoading) {
            ContentLoadingDialog contentLoadingDialog = this.loadingDialog;
            Intrinsics.checkNotNull(contentLoadingDialog);
            if (!contentLoadingDialog.isShowing()) {
                ContentLoadingDialog contentLoadingDialog2 = this.loadingDialog;
                Intrinsics.checkNotNull(contentLoadingDialog2);
                contentLoadingDialog2.show();
                return;
            }
        }
        if (isLoading) {
            return;
        }
        ContentLoadingDialog contentLoadingDialog3 = this.loadingDialog;
        Intrinsics.checkNotNull(contentLoadingDialog3);
        if (contentLoadingDialog3.isShowing()) {
            ContentLoadingDialog contentLoadingDialog4 = this.loadingDialog;
            Intrinsics.checkNotNull(contentLoadingDialog4);
            contentLoadingDialog4.dismiss();
        }
    }

    private final Bitmap encodeAsBitmap(String data) throws WriterException {
        BitMatrix bitMatrixEncode = new MultiFormatWriter().encode(data, BarcodeFormat.QR_CODE, Constants.DASHBOARD_AVATAR_DURATION, Constants.DASHBOARD_AVATAR_DURATION);
        int width = bitMatrixEncode.getWidth();
        int height = bitMatrixEncode.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        for (int i = 0; i < width; i++) {
            for (int i2 = 0; i2 < height; i2++) {
                bitmapCreateBitmap.setPixel(i, i2, bitMatrixEncode.get(i, i2) ? -16777216 : -1);
            }
        }
        return bitmapCreateBitmap;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.loadingDialog = null;
    }

    /* JADX INFO: compiled from: TroubleshootingQrFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/cruise/disneycruise/fragments/TroubleshootingQrFragment$Companion;", "", "<init>", "()V", "ARGS_KEY_IS_IN_VOYAGE", "", "newInstance", "Lcom/disney/cruise/disneycruise/fragments/TroubleshootingQrFragment;", "isInVoyage", "", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TroubleshootingQrFragment newInstance(boolean isInVoyage) {
            TroubleshootingQrFragment troubleshootingQrFragment = new TroubleshootingQrFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("troubleshootingQrFragmentIsInVoyage", isInVoyage);
            troubleshootingQrFragment.setArguments(bundle);
            return troubleshootingQrFragment;
        }
    }
}
