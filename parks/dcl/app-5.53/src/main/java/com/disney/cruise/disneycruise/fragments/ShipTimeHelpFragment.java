package com.disney.cruise.disneycruise.fragments;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.analytics.DashboardAnalytics;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.AccessibilityUtils;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShipTimeHelpFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J&\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/cruise/disneycruise/fragments/ShipTimeHelpFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "dashboardAnalytics", "Lcom/disney/cruise/disneycruise/analytics/DashboardAnalytics;", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "headerTitle", "Landroid/widget/TextView;", "helpDescription", "close_ship_time_help", "Landroidx/appcompat/widget/AppCompatButton;", "onViewCreated", "", "view", "getTheme", "", "setupBottomSheetDialog", "bottomSheetDialog", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ShipTimeHelpFragment extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG;
    private AppCompatButton close_ship_time_help;
    private DashboardAnalytics dashboardAnalytics;
    private TextView headerTitle;
    private TextView helpDescription;

    public Dialog onCreateDialog(Bundle savedInstanceState) {
        BottomSheetDialog bottomSheetDialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(bottomSheetDialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        final BottomSheetDialog bottomSheetDialog = bottomSheetDialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.disney.cruise.disneycruise.fragments.ShipTimeHelpFragment$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.setupBottomSheetDialog(bottomSheetDialog);
            }
        });
        return bottomSheetDialog;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.fragment_ship_time_help, container, false);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Window window;
        WindowManager.LayoutParams attributes;
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        DclOnBoardCommonsComponentProvider application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider");
        RemoteConfig remoteConfigProvideRemoteConfig = application.getDclOnBoardCommonsComponent().provideRemoteConfig();
        this.headerTitle = (TextView) view.findViewById(R$id.headerTitle);
        this.helpDescription = (TextView) view.findViewById(R$id.ship_time_help_description);
        this.close_ship_time_help = view.findViewById(R$id.close_ship_time_help);
        view.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.cruise.disneycruise.fragments.ShipTimeHelpFragment.onViewCreated.1
            @Override // android.view.View.AccessibilityDelegate
            public boolean dispatchPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.getEventType() == 32) {
                    AccessibilityUtils accessibilityUtils = AccessibilityUtils.INSTANCE;
                    TextView textView = ShipTimeHelpFragment.this.headerTitle;
                    Intrinsics.checkNotNull(textView);
                    AccessibilityUtils.setAccessibilityFocus$default(accessibilityUtils, textView, 0L, false, 4, (Object) null);
                    event.getText().add(" ");
                    return true;
                }
                return super.dispatchPopulateAccessibilityEvent(host, event);
            }
        });
        TextView textView = this.headerTitle;
        if (textView != null) {
            textView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.cruise.disneycruise.fragments.ShipTimeHelpFragment.onViewCreated.2
                @Override // android.view.View.AccessibilityDelegate
                public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setHeading(true);
                }
            });
        }
        TextView textView2 = this.helpDescription;
        if (textView2 != null) {
            if (remoteConfigProvideRemoteConfig.isShipTimeV2Enabled()) {
                string = getString(R$string.ship_time_help_description);
            } else {
                string = getString(R$string.ship_time_help_description) + " " + getString(R$string.ship_time_help_description_update_device);
            }
            textView2.setText(string);
        }
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            attributes.windowAnimations = R.style.DefaultHalfStackAnimation;
        }
        DclOnBoardCommonsComponentProvider applicationContext = requireActivity().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider");
        DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelperProvideDclOnBoardAnalyticsHelper = applicationContext.getDclOnBoardCommonsComponent().provideDclOnBoardAnalyticsHelper();
        Intrinsics.checkNotNullExpressionValue(dclOnBoardAnalyticsHelperProvideDclOnBoardAnalyticsHelper, "provideDclOnBoardAnalyticsHelper(...)");
        this.dashboardAnalytics = new DashboardAnalytics(dclOnBoardAnalyticsHelperProvideDclOnBoardAnalyticsHelper);
        AppCompatButton appCompatButton = this.close_ship_time_help;
        if (appCompatButton != null) {
            appCompatButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.ShipTimeHelpFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ShipTimeHelpFragment.onViewCreated$lambda$2(this.f$0, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(ShipTimeHelpFragment shipTimeHelpFragment, View view) {
        DashboardAnalytics dashboardAnalytics = shipTimeHelpFragment.dashboardAnalytics;
        if (dashboardAnalytics == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dashboardAnalytics");
            dashboardAnalytics = null;
        }
        dashboardAnalytics.trackDashboardTapShipTimeHalfStackCloseAction();
        Dialog dialog = shipTimeHelpFragment.getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public int getTheme() {
        return R.style.Polaris_BottomSheetDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupBottomSheetDialog(final BottomSheetDialog bottomSheetDialog) {
        bottomSheetDialog.getBehavior().setState(3);
        bottomSheetDialog.getBehavior().setHideable(true);
        bottomSheetDialog.getBehavior().addBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: com.disney.cruise.disneycruise.fragments.ShipTimeHelpFragment.setupBottomSheetDialog.1
            public void onSlide(View bottomSheet, float slideOffset) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            public void onStateChanged(View bottomSheet, int newState) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (newState == 4) {
                    bottomSheetDialog.getBehavior().setState(5);
                    return;
                }
                if (newState != 5) {
                    return;
                }
                bottomSheetDialog.getBehavior().setState(5);
                Dialog dialog = this.getDialog();
                if (dialog != null) {
                    dialog.dismiss();
                }
            }
        });
    }

    /* JADX INFO: compiled from: ShipTimeHelpFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/cruise/disneycruise/fragments/ShipTimeHelpFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/cruise/disneycruise/fragments/ShipTimeHelpFragment;", "TAG", "", "getTAG", "()Ljava/lang/String;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ShipTimeHelpFragment newInstance() {
            return new ShipTimeHelpFragment();
        }

        public final String getTAG() {
            return ShipTimeHelpFragment.TAG;
        }
    }

    static {
        String simpleName = ShipTimeHelpFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        TAG = simpleName;
    }
}
