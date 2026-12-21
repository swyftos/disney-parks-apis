package com.go.disney.disneycruise.onboard.content.feature.connectatsea.ui;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.app.BaseFragment;
import com.go.disney.disneycruise.onboard.content.R;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponentProvider;
import com.go.disney.disneycruise.onboard.content.feature.connectatsea.analytics.ConnectAtSeaAnalytics;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.widget.HeaderLayout;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ConnectAtSeaFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J&\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u001a\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u001c\u001a\u00020\u0011H\u0014J\b\u0010\u001d\u001a\u00020\u0011H\u0002J\b\u0010\u001e\u001a\u00020\u0011H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006 "}, d2 = {"Lcom/go/disney/disneycruise/onboard/content/feature/connectatsea/ui/ConnectAtSeaFragment;", "Lcom/go/disney/disneycruise/onboard/app/BaseFragment;", "<init>", "()V", "analytics", "Lcom/go/disney/disneycruise/onboard/content/feature/connectatsea/analytics/ConnectAtSeaAnalytics;", "getAnalytics", "()Lcom/go/disney/disneycruise/onboard/content/feature/connectatsea/analytics/ConnectAtSeaAnalytics;", "setAnalytics", "(Lcom/go/disney/disneycruise/onboard/content/feature/connectatsea/analytics/ConnectAtSeaAnalytics;)V", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "getRemoteConfig", "()Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "setRemoteConfig", "(Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "trackState", "trackAction", "navigateToLearnMore", "Companion", "dcl-onboard-content_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nConnectAtSeaFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectAtSeaFragment.kt\ncom/go/disney/disneycruise/onboard/content/feature/connectatsea/ui/ConnectAtSeaFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,101:1\n1#2:102\n*E\n"})
public final class ConnectAtSeaFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public ConnectAtSeaAnalytics analytics;

    @Inject
    public RemoteConfig remoteConfig;

    @JvmStatic
    public static final NavigationEntry<?> getNavigationEntry() {
        return INSTANCE.getNavigationEntry();
    }

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public final ConnectAtSeaAnalytics getAnalytics() {
        ConnectAtSeaAnalytics connectAtSeaAnalytics = this.analytics;
        if (connectAtSeaAnalytics != null) {
            return connectAtSeaAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analytics");
        return null;
    }

    public final void setAnalytics(ConnectAtSeaAnalytics connectAtSeaAnalytics) {
        Intrinsics.checkNotNullParameter(connectAtSeaAnalytics, "<set-?>");
        this.analytics = connectAtSeaAnalytics;
    }

    public final RemoteConfig getRemoteConfig() {
        RemoteConfig remoteConfig = this.remoteConfig;
        if (remoteConfig != null) {
            return remoteConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("remoteConfig");
        return null;
    }

    public final void setRemoteConfig(RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(remoteConfig, "<set-?>");
        this.remoteConfig = remoteConfig;
    }

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponentProvider");
        ((DclOnBoardContentComponentProvider) application).getDclOnBoardContentComponent().newDclOnBoardConnectAtSeaComponent().inject(this);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_connect_at_sea, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        focusOnViewForAccessibility(((HeaderLayout) view.findViewById(R.id.conectAtSeaHeader)).getHeaderView().getTitleTextView(), 550L);
        view.findViewById(R.id.connect_at_sea_learn_more).setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.content.feature.connectatsea.ui.ConnectAtSeaFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ConnectAtSeaFragment.onViewCreated$lambda$0(this.f$0, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(ConnectAtSeaFragment connectAtSeaFragment, View view) {
        connectAtSeaFragment.navigateToLearnMore();
        connectAtSeaFragment.trackAction();
    }

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment
    protected void trackState() {
        getAnalytics().trackConnectAtSeaState();
    }

    private final void trackAction() {
        getAnalytics().trackConnectAtSeaTapLearnMoreAction();
    }

    private final void navigateToLearnMore() {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(R$string.misc_openInBrowser);
        builder.setNegativeButton(R$string.dialog_cancel_button, (DialogInterface.OnClickListener) null);
        builder.setPositiveButton(R$string.dialog_ok_button, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.content.feature.connectatsea.ui.ConnectAtSeaFragment$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ConnectAtSeaFragment.navigateToLearnMore$lambda$2(this.f$0, dialogInterface, i);
            }
        });
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void navigateToLearnMore$lambda$2(ConnectAtSeaFragment connectAtSeaFragment, DialogInterface dialogInterface, int i) {
        FragmentActivity activity;
        PackageManager packageManager;
        String connectAtSeaUrl = connectAtSeaFragment.getRemoteConfig().getConnectAtSeaUrl();
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(connectAtSeaUrl));
        intent.putExtra(DclBaseActivity.EXTRA_NO_ANIMATION_FLAG, true);
        FragmentActivity activity2 = connectAtSeaFragment.getActivity();
        if (((activity2 == null || (packageManager = activity2.getPackageManager()) == null) ? null : intent.resolveActivity(packageManager)) == null || (activity = connectAtSeaFragment.getActivity()) == null) {
            return;
        }
        activity.startActivity(intent);
    }

    /* JADX INFO: compiled from: ConnectAtSeaFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/go/disney/disneycruise/onboard/content/feature/connectatsea/ui/ConnectAtSeaFragment$Companion;", "", "<init>", "()V", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "dcl-onboard-content_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final NavigationEntry<?> getNavigationEntry() {
            FragmentNavigationEntry fragmentNavigationEntryBuild = new FragmentNavigationEntry.Builder(new ConnectAtSeaFragment()).withContainerId(R$id.fragment_container).withAnimations(new NavigationEntry.CustomAnimations(com.disney.wdpro.R.anim.slide_in_from_right, com.disney.wdpro.R.anim.slide_out_to_left, com.disney.wdpro.R.anim.slide_in_from_left, com.disney.wdpro.R.anim.slide_out_to_right)).build();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryBuild, "build(...)");
            return fragmentNavigationEntryBuild;
        }
    }
}
