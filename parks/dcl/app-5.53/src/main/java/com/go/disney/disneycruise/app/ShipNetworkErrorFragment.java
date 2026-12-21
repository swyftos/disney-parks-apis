package com.go.disney.disneycruise.app;

import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShipNetworkErrorFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0017\u0018\u0000 '2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J$\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u001a\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u001b\u001a\u00020\u0010H\u0016J\b\u0010\u001c\u001a\u00020\u0010H\u0016J\b\u0010\u001d\u001a\u00020\u0010H\u0016J\b\u0010\u001e\u001a\u00020\u0010H\u0002J\b\u0010\u001f\u001a\u00020\u0010H\u0002J\b\u0010 \u001a\u00020\u0010H\u0002J\b\u0010!\u001a\u00020\"H\u0002J\b\u0010#\u001a\u00020\"H\u0002J\b\u0010$\u001a\u00020\"H\u0002J\b\u0010%\u001a\u00020\tH\u0014J\b\u0010&\u001a\u00020\tH\u0014R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006("}, d2 = {"Lcom/go/disney/disneycruise/app/ShipNetworkErrorFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "<init>", "()V", "connectivityReceiver", "Landroid/content/BroadcastReceiver;", "switchNetworkButton", "Landroid/widget/Button;", "hasSelectedNewNetwork", "", "wasFromScreenLaunch", "shipNetworkErrorAnalytics", "Lcom/go/disney/disneycruise/app/ShipNetworkErrorAnalytics;", "getShipNetworkErrorAnalytics", "()Lcom/go/disney/disneycruise/app/ShipNetworkErrorAnalytics;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onResume", "onPause", "onDestroyView", "openWifiPanel", "initConnectivityReceiver", "closeShipNetworkErrorActivity", "analyticsTitle", "", "analyticsMessage", "analyticsConnectedShipName", "enableShipNetworkMessageFeature", "enableRefreshManagerFeature", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public class ShipNetworkErrorFragment extends DclFragment {
    private BroadcastReceiver connectivityReceiver;
    private boolean hasSelectedNewNetwork;
    private Button switchNetworkButton;
    private boolean wasFromScreenLaunch;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Override // com.go.disney.disneycruise.app.DclFragment
    protected boolean enableRefreshManagerFeature() {
        return true;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    protected boolean enableShipNetworkMessageFeature() {
        return false;
    }

    private final ShipNetworkErrorAnalytics getShipNetworkErrorAnalytics() {
        ComponentCallbacks2 application = requireActivity().getApplication();
        if (application instanceof ShipNetworkErrorAnalyticsProvider) {
            return ((ShipNetworkErrorAnalyticsProvider) application).provideShipNetworkErrorAnalytics();
        }
        return NoOpShipNetworkErrorAnalytics.INSTANCE;
    }

    /* JADX INFO: compiled from: ShipNetworkErrorFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/app/ShipNetworkErrorFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/go/disney/disneycruise/app/ShipNetworkErrorFragment;", "launchExtras", "Landroid/os/Bundle;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ShipNetworkErrorFragment newInstance(Bundle launchExtras) {
            ShipNetworkErrorFragment shipNetworkErrorFragment = new ShipNetworkErrorFragment();
            if (launchExtras == null) {
                launchExtras = new Bundle();
            }
            shipNetworkErrorFragment.setArguments(launchExtras);
            return shipNetworkErrorFragment;
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.wasFromScreenLaunch = true;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        initConnectivityReceiver();
        View viewInflate = inflater.inflate(R$layout.fragment_ship_network_error, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.switchNetworkButton = (Button) view.findViewById(R$id.ship_network_error_switch_button);
        final String strAnalyticsTitle = analyticsTitle();
        final String strAnalyticsMessage = analyticsMessage();
        final String strAnalyticsConnectedShipName = analyticsConnectedShipName();
        getShipNetworkErrorAnalytics().trackWrongShipNetworkScreen(strAnalyticsTitle, strAnalyticsMessage, strAnalyticsConnectedShipName);
        Button button = this.switchNetworkButton;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.app.ShipNetworkErrorFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ShipNetworkErrorFragment.onViewCreated$lambda$0(this.f$0, strAnalyticsTitle, strAnalyticsMessage, strAnalyticsConnectedShipName, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(ShipNetworkErrorFragment shipNetworkErrorFragment, String str, String str2, String str3, View view) {
        shipNetworkErrorFragment.getShipNetworkErrorAnalytics().trackChangeShipNetworkTap(str, str2, str3);
        shipNetworkErrorFragment.hasSelectedNewNetwork = true;
        shipNetworkErrorFragment.openWifiPanel();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onResume() {
        super.onResume();
        BroadcastReceiver broadcastReceiver = this.connectivityReceiver;
        if (broadcastReceiver != null) {
            LocalBroadcastManager.getInstance(requireContext()).registerReceiver(broadcastReceiver, new IntentFilter(DclFragment.SHIP_CONNECTIVITY_ACTION));
        }
        if (shouldDismissShipNetworkErrorScreen() && !this.wasFromScreenLaunch) {
            closeShipNetworkErrorActivity();
            return;
        }
        if (!this.wasFromScreenLaunch) {
            this.shipNetworkViewModel.fetchVoyageStatus();
        }
        this.wasFromScreenLaunch = false;
        this.shipNetworkViewModel.isFetchingVoyageStatus().observe(getViewLifecycleOwner(), new ShipNetworkErrorFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.app.ShipNetworkErrorFragment$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return ShipNetworkErrorFragment.onResume$lambda$2(this.f$0, (Boolean) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onResume$lambda$2(ShipNetworkErrorFragment shipNetworkErrorFragment, Boolean bool) {
        if (!bool.booleanValue()) {
            LocalBroadcastManager.getInstance(shipNetworkErrorFragment.requireContext()).sendBroadcast(new Intent(DclFragment.SHIP_CONNECTIVITY_ACTION));
        }
        return Unit.INSTANCE;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onPause() {
        super.onPause();
        LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(requireContext());
        BroadcastReceiver broadcastReceiver = this.connectivityReceiver;
        Intrinsics.checkNotNull(broadcastReceiver);
        localBroadcastManager.unregisterReceiver(broadcastReceiver);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onDestroyView() {
        this.switchNetworkButton = null;
        super.onDestroyView();
    }

    private final void openWifiPanel() {
        startActivity(new Intent("android.settings.panel.action.WIFI"));
    }

    private final void initConnectivityReceiver() {
        this.connectivityReceiver = new BroadcastReceiver() { // from class: com.go.disney.disneycruise.app.ShipNetworkErrorFragment.initConnectivityReceiver.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (ShipNetworkErrorFragment.this.shouldDismissShipNetworkErrorScreen()) {
                    ShipNetworkErrorFragment.this.closeShipNetworkErrorActivity();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void closeShipNetworkErrorActivity() {
        ShipNetworkErrorActivity activity = getActivity();
        ShipNetworkErrorActivity shipNetworkErrorActivity = activity instanceof ShipNetworkErrorActivity ? activity : null;
        if (shipNetworkErrorActivity != null) {
            shipNetworkErrorActivity.closeWithAnimation();
        }
    }

    private final String analyticsTitle() {
        String string;
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("com.go.disney.disneycruise.ship_network_error.alert_title")) != null) {
            return string;
        }
        String string2 = getString(R$string.ship_specific_network_error_screen_title);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    private final String analyticsMessage() {
        String string;
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("com.go.disney.disneycruise.ship_network_error.alert_message")) != null) {
            return string;
        }
        String string2 = getString(R$string.ship_specific_network_error_screen_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    private final String analyticsConnectedShipName() {
        String string;
        Bundle arguments = getArguments();
        return (arguments == null || (string = arguments.getString("com.go.disney.disneycruise.ship_network_error.connected_ship_name")) == null) ? this.shipNetworkViewModel.getCurrentShipName() : string;
    }
}
