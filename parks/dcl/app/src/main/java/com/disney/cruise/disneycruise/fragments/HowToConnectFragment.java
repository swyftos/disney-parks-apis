package com.disney.cruise.disneycruise.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponentProvider;
import com.disney.cruise.disneycruise.viewmodels.HowToConnectViewModel;
import com.go.disney.disneycruise.app.DclFragment;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HowToConnectFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 #2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0018\u0010\u0017R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/disney/cruise/disneycruise/fragments/HowToConnectFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "<init>", "()V", "", "onClickGoToWifi", "launchWifiPanel", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "setHowToConnectImageAccessibility", "onResume", "", "enableShipNetworkMessageFeature", "()Z", "enableRefreshManagerFeature", "Lcom/disney/cruise/disneycruise/viewmodels/HowToConnectViewModel;", "howToConnectViewModel", "Lcom/disney/cruise/disneycruise/viewmodels/HowToConnectViewModel;", "getHowToConnectViewModel", "()Lcom/disney/cruise/disneycruise/viewmodels/HowToConnectViewModel;", "setHowToConnectViewModel", "(Lcom/disney/cruise/disneycruise/viewmodels/HowToConnectViewModel;)V", "Landroid/widget/ImageView;", "how_to_connect_image", "Landroid/widget/ImageView;", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HowToConnectFragment extends DclFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public HowToConnectViewModel howToConnectViewModel;
    private ImageView how_to_connect_image;

    @Override // com.go.disney.disneycruise.app.DclFragment
    protected boolean enableRefreshManagerFeature() {
        return false;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    protected boolean enableShipNetworkMessageFeature() {
        return false;
    }

    public final HowToConnectViewModel getHowToConnectViewModel() {
        HowToConnectViewModel howToConnectViewModel = this.howToConnectViewModel;
        if (howToConnectViewModel != null) {
            return howToConnectViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("howToConnectViewModel");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.fragment_how_to_connect, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.how_to_connect_image = (ImageView) view.findViewById(R$id.how_to_connect_image);
        FragmentActivity activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponentProvider");
        ((DclOnBoardAuthenticationComponentProvider) application).getDclOnBoardAuthenticationComponent().inject(this);
        ((TextView) view.findViewById(R$id.go_to_wifi_button)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.HowToConnectFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HowToConnectFragment.onViewCreated$lambda$0(this.f$0, view2);
            }
        });
        setHowToConnectImageAccessibility();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(HowToConnectFragment howToConnectFragment, View view) {
        howToConnectFragment.onClickGoToWifi();
        howToConnectFragment.getHowToConnectViewModel().trackGoToWifiCtaAction();
    }

    public final void setHowToConnectImageAccessibility() {
        ImageView imageView = this.how_to_connect_image;
        if (imageView != null) {
            imageView.setContentDescription(getString(R$string.how_to_connect_page_image_description));
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getHowToConnectViewModel().trackHowToConnectState();
    }

    private final void onClickGoToWifi() {
        launchWifiPanel();
    }

    private final void launchWifiPanel() {
        startActivity(new Intent("android.settings.panel.action.WIFI"));
    }

    /* JADX INFO: compiled from: HowToConnectFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/cruise/disneycruise/fragments/HowToConnectFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/cruise/disneycruise/fragments/HowToConnectFragment;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final HowToConnectFragment newInstance() {
            return new HowToConnectFragment();
        }
    }
}
