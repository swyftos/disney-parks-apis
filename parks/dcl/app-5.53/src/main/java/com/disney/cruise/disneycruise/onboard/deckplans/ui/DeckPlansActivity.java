package com.disney.cruise.disneycruise.onboard.deckplans.ui;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.activity.OnBackPressedCallback;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.AppStateManager;
import com.disney.cruise.disneycruise.activities.DclFoundationParentActivity;
import com.disney.id.android.Guest;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.support.anim.SlideInOutFromRightAnimation;
import com.disney.wdpro.support.anim.SlidingUpAnimation;
import com.go.disney.disneycruise.app.DclActivity;
import com.go.disney.disneycruise.app.state.AppVoyageState;
import com.go.disney.disneycruise.deeplink.config.DeepLinkData;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.widget.HeaderView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DeckPlansActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0016J\u0012\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0012\u0010\u0014\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0016J\b\u0010\u0018\u001a\u00020\rH\u0002J\u0006\u0010\u0019\u001a\u00020\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/cruise/disneycruise/onboard/deckplans/ui/DeckPlansActivity;", "Lcom/go/disney/disneycruise/app/DclActivity;", "<init>", "()V", "deckId", "", "fragment_instance", "Lcom/disney/cruise/disneycruise/onboard/deckplans/ui/DeckPlansFragment;", "networkConnectionHelper", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "onDismissButtonPressed", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "goToDeckPlansFragment", "isOnRefresh", "", "onRefresh", Guest.DATA, "Lcom/go/disney/disneycruise/deeplink/config/DeepLinkData;", "onDeepLinkShouldRefresh", "upNavigateClearStack", "getDefaultDeckPlanIndex", "", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDeckPlansActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeckPlansActivity.kt\ncom/disney/cruise/disneycruise/onboard/deckplans/ui/DeckPlansActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,142:1\n257#2,2:143\n*S KotlinDebug\n*F\n+ 1 DeckPlansActivity.kt\ncom/disney/cruise/disneycruise/onboard/deckplans/ui/DeckPlansActivity\n*L\n84#1:143,2\n*E\n"})
public final class DeckPlansActivity extends DclActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String deckId = "0";
    private DeckPlansFragment fragment_instance;
    private NetworkConnectionHelper networkConnectionHelper;
    private RemoteConfig remoteConfig;

    public boolean onDeepLinkShouldRefresh() {
        return true;
    }

    /* JADX INFO: compiled from: DeckPlansActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/cruise/disneycruise/onboard/deckplans/ui/DeckPlansActivity$Companion;", "", "<init>", "()V", "KEY_DECK", "", "KEY_CMP", "KEY_PRESENTATION", "getNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", "key_deck", "presentation", "cmp", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Type inference failed for: r1v6, types: [com.disney.wdpro.aligator.IntentNavigationEntry, java.lang.Object] */
        public final IntentNavigationEntry getNavigationEntry(Context context, String key_deck, String presentation, String cmp) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) DeckPlansActivity.class);
            intent.putExtra("key_deck", key_deck);
            intent.putExtra("cmp", cmp);
            intent.putExtra("presentation", presentation);
            intent.putExtra("level2Flag", Intrinsics.areEqual("stack", presentation));
            NavigationEntry.CustomAnimations slidingUpAnimation = new SlidingUpAnimation();
            if (Intrinsics.areEqual(presentation, "stepToRight")) {
                slidingUpAnimation = new SlideInOutFromRightAnimation();
            }
            ?? Build2 = new IntentNavigationEntry.Builder(intent).clearTop().withAnimations(slidingUpAnimation).build2();
            Intrinsics.checkNotNullExpressionValue((Object) Build2, "build(...)");
            return Build2;
        }
    }

    public void onDismissButtonPressed() {
        getOnBackPressedDispatcher().onBackPressed();
    }

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setLightStatusBarMode();
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.disney.cruise.disneycruise.onboard.deckplans.ui.DeckPlansActivity.onCreate.1
            {
                super(true);
            }

            public void handleOnBackPressed() {
                if (DeckPlansActivity.this.getSupportFragmentManager().getBackStackEntryCount() == 0) {
                    Bundle extras = DeckPlansActivity.this.getIntent().getExtras();
                    if (Intrinsics.areEqual("stack", extras != null ? extras.getString("presentation") : null)) {
                        DeckPlansActivity.this.upNavigateClearStack();
                        return;
                    }
                }
                setEnabled(false);
                DeckPlansActivity.this.getOnBackPressedDispatcher().onBackPressed();
                setEnabled(true);
            }
        });
        goToDeckPlansFragment(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void goToDeckPlansFragment(boolean isOnRefresh) {
        String strValueOf;
        Bundle extras;
        HeaderView headerView = getHeaderView();
        Intrinsics.checkNotNullExpressionValue(headerView, "getHeaderView(...)");
        headerView.setVisibility(8);
        if (getSupportFragmentManager().getBackStackEntryCount() > 0) {
            getSupportFragmentManager().popBackStackImmediate(getSupportFragmentManager().getBackStackEntryAt(0).getName(), 1);
        }
        DclCommonsComponentProvider application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.di.DclCommonsComponentProvider");
        this.networkConnectionHelper = application.getDclCommonsComponent().provideNetworkConnectionHelper();
        DclOnBoardCommonsComponentProvider application2 = getApplication();
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider");
        this.remoteConfig = application2.getDclOnBoardCommonsComponent().provideRemoteConfig();
        DeckPlansFragment deckPlansFragment = null;
        if (AppStateManager.getInstance().calculateState() != AppVoyageState.IN_VOYAGE) {
            NetworkConnectionHelper networkConnectionHelper = this.networkConnectionHelper;
            if (networkConnectionHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("networkConnectionHelper");
                networkConnectionHelper = null;
            }
            if (!networkConnectionHelper.isConnectedToShipNetwork()) {
                finish();
            }
        }
        if (isOnRefresh) {
            strValueOf = this.deckId;
        } else {
            Intent intent = getIntent();
            if (intent == null || (extras = intent.getExtras()) == null || (strValueOf = extras.getString("key_deck")) == null) {
                strValueOf = String.valueOf(getDefaultDeckPlanIndex());
            }
        }
        DeckPlansFragment deckPlansFragment2 = this.fragment_instance;
        if (deckPlansFragment2 != null) {
            if (deckPlansFragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragment_instance");
            }
            if (isOnRefresh) {
                DeckPlansFragment deckPlansFragment3 = this.fragment_instance;
                if (deckPlansFragment3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fragment_instance");
                } else {
                    deckPlansFragment = deckPlansFragment3;
                }
                deckPlansFragment.updateCurrentItem(Integer.valueOf(Integer.parseInt(strValueOf) - 1));
                return;
            }
        }
        Bundle extras2 = getIntent().getExtras();
        String string = extras2 != null ? extras2.getString("cmp") : null;
        Bundle extras3 = getIntent().getExtras();
        DeckPlansFragment deckPlansFragmentNewInstance = DeckPlansFragment.newInstance(strValueOf, true, string, Intrinsics.areEqual("stack", extras3 != null ? extras3.getString("presentation") : null));
        this.fragment_instance = deckPlansFragmentNewInstance;
        if (deckPlansFragmentNewInstance == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragment_instance");
        } else {
            deckPlansFragment = deckPlansFragmentNewInstance;
        }
        addFragment(deckPlansFragment);
    }

    public void onRefresh(DeepLinkData data) {
        Uri uri;
        super/*com.go.disney.disneycruise.app.navigation.DclBaseActivity*/.onRefresh(data);
        this.deckId = String.valueOf((data == null || (uri = data.getUri()) == null) ? null : uri.getQueryParameter("deck"));
        goToDeckPlansFragment(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void upNavigateClearStack() {
        if (AppStateManager.getInstance().calculateState() == AppVoyageState.IN_VOYAGE) {
            startActivity(new Intent((Context) this, (Class<?>) DclFoundationParentActivity.class));
        }
        finish();
    }

    public final int getDefaultDeckPlanIndex() {
        RemoteConfig remoteConfig = this.remoteConfig;
        if (remoteConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("remoteConfig");
            remoteConfig = null;
        }
        return remoteConfig.getDefaultDeckPlanNumber();
    }
}
