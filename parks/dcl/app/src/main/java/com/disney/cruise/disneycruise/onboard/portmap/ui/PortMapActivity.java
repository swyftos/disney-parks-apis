package com.disney.cruise.disneycruise.onboard.portmap.ui;

import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.ViewModelProviders;
import androidx.p001activity.OnBackPressedCallback;
import com.disney.cruise.disneycruise.AppStateManager;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.activities.DclFoundationParentActivity;
import com.disney.cruise.disneycruise.viewmodels.OnBoardFoundationActivityViewModel;
import com.disney.cruise.disneycruise.viewmodels.OnBoardFoundationActivityViewModelFactory;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.support.anim.SlidingUpAnimation;
import com.go.disney.disneycruise.app.DclActivity;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.app.state.AppVoyageState;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.content.R;
import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.ui.DisneyPortMapFragment;
import com.go.disney.disneycruise.onboard.data.content.model.MapType;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PortMapActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0019\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u0003R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/disney/cruise/disneycruise/onboard/portmap/ui/PortMapActivity;", "Lcom/go/disney/disneycruise/app/DclActivity;", "<init>", "()V", "", "resolveDependency", "validateImageUri", "upNavigateClearStack", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDismissButtonPressed", "Lcom/disney/cruise/disneycruise/viewmodels/OnBoardFoundationActivityViewModelFactory;", "viewModelFactory", "Lcom/disney/cruise/disneycruise/viewmodels/OnBoardFoundationActivityViewModelFactory;", "getViewModelFactory", "()Lcom/disney/cruise/disneycruise/viewmodels/OnBoardFoundationActivityViewModelFactory;", "setViewModelFactory", "(Lcom/disney/cruise/disneycruise/viewmodels/OnBoardFoundationActivityViewModelFactory;)V", "Lcom/disney/cruise/disneycruise/viewmodels/OnBoardFoundationActivityViewModel;", "onBoardFoundationActivityViewModel", "Lcom/disney/cruise/disneycruise/viewmodels/OnBoardFoundationActivityViewModel;", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "networkConnectionHelper", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "", "keyId", "Ljava/lang/String;", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PortMapActivity extends DclActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String keyId = "";
    private NetworkConnectionHelper networkConnectionHelper;
    private OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel;

    @Inject
    public OnBoardFoundationActivityViewModelFactory viewModelFactory;

    /* JADX INFO: compiled from: PortMapActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/cruise/disneycruise/onboard/portmap/ui/PortMapActivity$Companion;", "", "<init>", "()V", "KEY_ID", "", "KEY_CMP", "getNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", "keyId", "presentation", AnalyticsConstants.CAMPAIGN_ID, "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Type inference failed for: r1v6, types: [com.disney.wdpro.aligator.IntentNavigationEntry, java.lang.Object] */
        public final IntentNavigationEntry getNavigationEntry(Context context, String keyId, String presentation, String cmp) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) PortMapActivity.class);
            intent.putExtra("keyID", keyId);
            intent.putExtra(AnalyticsConstants.CAMPAIGN_ID, cmp);
            intent.putExtra("presentation", presentation);
            intent.putExtra(DclBaseActivity.EXTRA_LEVEL_2_FLAG, Intrinsics.areEqual("stack", presentation));
            ?? Build2 = new IntentNavigationEntry.Builder(intent).clearTop().withAnimations(new SlidingUpAnimation()).build2();
            Intrinsics.checkNotNullExpressionValue(Build2, "build(...)");
            return Build2;
        }
    }

    public final OnBoardFoundationActivityViewModelFactory getViewModelFactory() {
        OnBoardFoundationActivityViewModelFactory onBoardFoundationActivityViewModelFactory = this.viewModelFactory;
        if (onBoardFoundationActivityViewModelFactory != null) {
            return onBoardFoundationActivityViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.disney.cruise.disneycruise.onboard.portmap.ui.PortMapActivity.onCreate.1
            {
                super(true);
            }

            @Override // androidx.p001activity.OnBackPressedCallback
            public void handleOnBackPressed() {
                if (PortMapActivity.this.getSupportFragmentManager().getBackStackEntryCount() == 0) {
                    Bundle extras = PortMapActivity.this.getIntent().getExtras();
                    Intrinsics.checkNotNull(extras);
                    if (Intrinsics.areEqual("stack", extras.getString("presentation"))) {
                        PortMapActivity.this.upNavigateClearStack();
                        return;
                    }
                }
                setEnabled(false);
                PortMapActivity.this.getDispatcher().onBackPressed();
                setEnabled(true);
            }
        });
        resolveDependency();
        validateImageUri();
        updateTitle(getString(R.string.portShoppingMap_label));
    }

    private final void resolveDependency() {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.di.DclCommonsComponentProvider");
        this.networkConnectionHelper = ((DclCommonsComponentProvider) application).getDclCommonsComponent().provideNetworkConnectionHelper();
        Application application2 = getApplication();
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        ((DclApplication) application2).getDclOnBoardAuthenticationComponent().inject(this);
        this.onBoardFoundationActivityViewModel = (OnBoardFoundationActivityViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(OnBoardFoundationActivityViewModel.class);
    }

    private final void validateImageUri() {
        String string;
        if (getSupportFragmentManager().getBackStackEntryCount() > 0) {
            getSupportFragmentManager().popBackStackImmediate(getSupportFragmentManager().getBackStackEntryAt(0).getName(), 1);
        }
        if (AppStateManager.getInstance().calculateState() != AppVoyageState.IN_VOYAGE) {
            NetworkConnectionHelper networkConnectionHelper = this.networkConnectionHelper;
            if (networkConnectionHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("networkConnectionHelper");
                networkConnectionHelper = null;
            }
            if (!networkConnectionHelper.isConnectedToShipNetwork()) {
                finish();
                return;
            }
        }
        Bundle extras = getIntent().getExtras();
        String string2 = extras != null ? extras.getString(AnalyticsConstants.CAMPAIGN_ID) : null;
        Bundle extras2 = getIntent().getExtras();
        if (extras2 != null && (string = extras2.getString("keyID")) != null) {
            DisneyPortMapFragment disneyPortMapFragmentNewInstance = DisneyPortMapFragment.newInstance(string, getString(R.string.portShoppingMap_label), MapType.PortShoppingMap, true, string2);
            Intrinsics.checkNotNullExpressionValue(disneyPortMapFragmentNewInstance, "newInstance(...)");
            addFragment(disneyPortMapFragmentNewInstance);
            return;
        }
        Uri data = getIntent().getData();
        if (data != null) {
            String queryParameter = data.getQueryParameter("port");
            this.keyId = queryParameter;
            DisneyPortMapFragment disneyPortMapFragmentNewInstance2 = DisneyPortMapFragment.newInstance(queryParameter, getString(R.string.portShoppingMap_label), MapType.PortShoppingMap, true, string2);
            Intrinsics.checkNotNullExpressionValue(disneyPortMapFragmentNewInstance2, "newInstance(...)");
            addFragment(disneyPortMapFragmentNewInstance2);
        }
    }

    @Override // com.go.disney.disneycruise.app.DclActivity
    public void onDismissButtonPressed() {
        getDispatcher().onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void upNavigateClearStack() {
        if (AppStateManager.getInstance().calculateState() == AppVoyageState.IN_VOYAGE) {
            startActivity(new Intent(this, (Class<?>) DclFoundationParentActivity.class));
        }
        finish();
    }
}
