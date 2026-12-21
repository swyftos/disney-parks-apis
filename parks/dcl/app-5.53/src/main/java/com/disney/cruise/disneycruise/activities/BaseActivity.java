package com.disney.cruise.disneycruise.activities;

import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.di.DclAppComponentProvider;
import com.disney.cruise.disneycruise.fcm.JobFcmInterface;
import com.disney.cruise.disneycruise.navigation.DclNavigationListener;
import com.disney.id.android.Guest;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.app.navigation.DclFoundationBaseActivity;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.disneycruise.onboard.ui.globaleagle.GlobalEagleViewModel;
import com.go.disney.disneycruise.util.SingleEventObserver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BaseActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u0019H\u0014J\b\u0010\u001d\u001a\u00020\u0019H\u0014J\"\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/disney/cruise/disneycruise/activities/BaseActivity;", "Lcom/go/disney/disneycruise/app/navigation/DclFoundationBaseActivity;", "Lcom/disney/cruise/disneycruise/fcm/JobFcmInterface;", "Lcom/disney/wdpro/commons/navigation/NavigationExecutor;", "<init>", "()V", "navigationListener", "Lcom/disney/wdpro/aligator/Navigator$NavigationListener;", "getNavigationListener", "()Lcom/disney/wdpro/aligator/Navigator$NavigationListener;", "setNavigationListener", "(Lcom/disney/wdpro/aligator/Navigator$NavigationListener;)V", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "getGuestData", "()Lcom/go/disney/disneycruise/cache/GuestData;", "setGuestData", "(Lcom/go/disney/disneycruise/cache/GuestData;)V", "fcmTokenData", "Lcom/go/disney/disneycruise/fcm/FcmTokenData;", "globalEagleViewModel", "Lcom/go/disney/disneycruise/onboard/ui/globaleagle/GlobalEagleViewModel;", "voyageShipData", "Lcom/go/disney/disneycruise/cache/VoyageShipData;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onStart", "onPause", "onActivityResult", "requestCode", "", "resultCode", Guest.DATA, "Landroid/content/Intent;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class BaseActivity extends DclFoundationBaseActivity implements JobFcmInterface, NavigationExecutor {
    private FcmTokenData fcmTokenData;
    private GlobalEagleViewModel globalEagleViewModel;
    protected GuestData guestData;
    protected Navigator.NavigationListener navigationListener;
    private VoyageShipData voyageShipData;

    protected final Navigator.NavigationListener getNavigationListener() {
        Navigator.NavigationListener navigationListener = this.navigationListener;
        if (navigationListener != null) {
            return navigationListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationListener");
        return null;
    }

    protected final void setNavigationListener(Navigator.NavigationListener navigationListener) {
        Intrinsics.checkNotNullParameter(navigationListener, "<set-?>");
        this.navigationListener = navigationListener;
    }

    protected final GuestData getGuestData() {
        GuestData guestData = this.guestData;
        if (guestData != null) {
            return guestData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("guestData");
        return null;
    }

    protected final void setGuestData(GuestData guestData) {
        Intrinsics.checkNotNullParameter(guestData, "<set-?>");
        this.guestData = guestData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        DclOnBoardCommonsComponentProvider application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider");
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = application.getDclOnBoardCommonsComponent();
        ComponentCallbacks2 application2 = getApplication();
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.disney.cruise.disneycruise.di.DclAppComponentProvider");
        setNavigationListener(((DclAppComponentProvider) application2).getDclAppComponent().getNavigationListener());
        setNavigator(new Navigator((FragmentActivity) this, savedInstanceState, R.id.container, getNavigationListener()));
        setBannerHelper(dclOnBoardCommonsComponent.provideBannerHelper());
        this.fcmTokenData = dclOnBoardCommonsComponent.provideFcmTokenData();
        setGuestData(dclOnBoardCommonsComponent.provideGuestData());
        VoyageShipData voyageShipDataProvideVoyageShipData = dclOnBoardCommonsComponent.provideVoyageShipData();
        this.voyageShipData = voyageShipDataProvideVoyageShipData;
        if (voyageShipDataProvideVoyageShipData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voyageShipData");
            voyageShipDataProvideVoyageShipData = null;
        }
        voyageShipDataProvideVoyageShipData.getDebarkationDateChangedLiveData().observe(this, new SingleEventObserver<Boolean>() { // from class: com.disney.cruise.disneycruise.activities.BaseActivity.onCreate.1
            public void onUnhandledEvent(Boolean content) {
                if (content == null || !content.booleanValue()) {
                    return;
                }
                GlobalEagleViewModel globalEagleViewModel = BaseActivity.this.globalEagleViewModel;
                if (globalEagleViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("globalEagleViewModel");
                    globalEagleViewModel = null;
                }
                globalEagleViewModel.executeRegistrationProcess(true);
            }
        });
        this.globalEagleViewModel = ViewModelProviders.of(this, dclOnBoardCommonsComponent.provideGlobalEagleViewModelFactory()).get(GlobalEagleViewModel.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onStart() {
        super/*com.go.disney.disneycruise.app.navigation.DclBaseActivity*/.onStart();
        FcmTokenData fcmTokenData = this.fcmTokenData;
        GlobalEagleViewModel globalEagleViewModel = null;
        if (fcmTokenData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fcmTokenData");
            fcmTokenData = null;
        }
        if (TextUtils.isEmpty(fcmTokenData.getToken())) {
            FcmTokenData fcmTokenData2 = this.fcmTokenData;
            if (fcmTokenData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fcmTokenData");
                fcmTokenData2 = null;
            }
            if (!fcmTokenData2.isFailSwitchActive()) {
                fetchFcmToken(this);
            }
        }
        GlobalEagleViewModel globalEagleViewModel2 = this.globalEagleViewModel;
        if (globalEagleViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("globalEagleViewModel");
        } else {
            globalEagleViewModel = globalEagleViewModel2;
        }
        globalEagleViewModel.executeRegistrationProcess();
    }

    protected void onPause() {
        getBannerHelper().hideNetworkErrorBanner();
        super/*com.go.disney.disneycruise.app.navigation.DclBaseActivity*/.onPause();
    }

    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1) {
            getNavigator().executePendingNavigation("100");
            return;
        }
        if (resultCode != 120) {
            getNavigator().removePendingNavigation("100");
            return;
        }
        Navigator navigator = getNavigator();
        DclNavigationListener.Companion companion = DclNavigationListener.INSTANCE;
        navigator.navigateTo(companion.getPendingEntry());
        companion.setPendingEntry(null);
    }
}
