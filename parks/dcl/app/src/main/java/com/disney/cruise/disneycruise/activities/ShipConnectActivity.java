package com.disney.cruise.disneycruise.activities;

import android.content.ComponentCallbacks2;
import android.os.Bundle;
import com.disney.cruise.disneycruise.fragments.HowToConnectFragment;
import com.disney.cruise.disneycruise.fragments.ShipSelectionFragment;
import com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponentProvider;
import com.disney.cruise.disneycruise.viewmodels.HowToConnectViewModel;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.app.DclActivity;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShipConnectActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/cruise/disneycruise/activities/ShipConnectActivity;", "Lcom/go/disney/disneycruise/app/DclActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onDismissButtonPressed", "Lcom/disney/cruise/disneycruise/viewmodels/HowToConnectViewModel;", "howToConnectViewModel", "Lcom/disney/cruise/disneycruise/viewmodels/HowToConnectViewModel;", "getHowToConnectViewModel", "()Lcom/disney/cruise/disneycruise/viewmodels/HowToConnectViewModel;", "setHowToConnectViewModel", "(Lcom/disney/cruise/disneycruise/viewmodels/HowToConnectViewModel;)V", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "getAtHomeConfigPreference", "()Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "setAtHomeConfigPreference", "(Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;)V", "", "isChangingShipNetwork", "Z", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShipConnectActivity extends DclActivity {

    @Inject
    public AtHomeConfigPreference atHomeConfigPreference;

    @Inject
    public HowToConnectViewModel howToConnectViewModel;
    private boolean isChangingShipNetwork;

    public final HowToConnectViewModel getHowToConnectViewModel() {
        HowToConnectViewModel howToConnectViewModel = this.howToConnectViewModel;
        if (howToConnectViewModel != null) {
            return howToConnectViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("howToConnectViewModel");
        return null;
    }

    public final AtHomeConfigPreference getAtHomeConfigPreference() {
        AtHomeConfigPreference atHomeConfigPreference = this.atHomeConfigPreference;
        if (atHomeConfigPreference != null) {
            return atHomeConfigPreference;
        }
        Intrinsics.throwUninitializedPropertyAccessException("atHomeConfigPreference");
        return null;
    }

    @Override // com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponentProvider");
        ((DclOnBoardAuthenticationComponentProvider) application).getDclOnBoardAuthenticationComponent().inject(this);
        setStatusBarColor(R$color.primary);
        setLightStatusBarMode();
        if (getAtHomeConfigPreference().featureShipSpecificNetwork()) {
            boolean booleanExtra = getIntent().getBooleanExtra("linkYourStateroomOnChangeNetwork", false);
            this.isChangingShipNetwork = booleanExtra;
            if (savedInstanceState == null) {
                addFragment(ShipSelectionFragment.INSTANCE.newInstance(getIntent().getStringExtra("shipName"), this.isChangingShipNetwork));
            } else {
                addFragment(ShipSelectionFragment.INSTANCE.newInstance(booleanExtra));
            }
        } else {
            addFragment(HowToConnectFragment.INSTANCE.newInstance());
        }
        setupHeader(getString(getAtHomeConfigPreference().featureShipSpecificNetwork() ? R$string.ship_selection_screen_header : R$string.how_to_connect_screen_header));
        getHeaderView().setTextAppearance(R$style.Polaris_TextAvenir_S_4_N);
        showHeader(0);
    }

    @Override // com.go.disney.disneycruise.app.DclActivity
    public void onDismissButtonPressed() {
        super.onDismissButtonPressed();
        getHowToConnectViewModel().trackDismissAction();
    }
}
