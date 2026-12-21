package com.disney.cruise.disneycruise.fragments;

import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.ViewModelProviders;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent;
import com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponentProvider;
import com.disney.cruise.disneycruise.viewmodels.ThanksForSailingWithUsViewModel;
import com.disney.id.android.Guest;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.settings.GtmConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ThanksForSailingWithUsFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 %2\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u001a\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0019\u001a\u00020\u0017H\u0016J\b\u0010\u001a\u001a\u00020\u0017H\u0002J\"\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010!\u001a\u00020\u0017H\u0002J\b\u0010\"\u001a\u00020#H\u0014J\b\u0010$\u001a\u00020#H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/disney/cruise/disneycruise/fragments/ThanksForSailingWithUsFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "<init>", "()V", "thanksForSailingWithUsViewModel", "Lcom/disney/cruise/disneycruise/viewmodels/ThanksForSailingWithUsViewModel;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "thanks_for_sailing_with_us_image", "Landroidx/appcompat/widget/AppCompatImageView;", "thanks_for_sailing_with_us_title", "Landroidx/appcompat/widget/AppCompatTextView;", "thanks_for_sailing_with_us_body", "thanks_for_sailing_with_us_rate_our_app_cta", "Landroidx/appcompat/widget/AppCompatButton;", "thanks_for_sailing_with_us_skip_cta", "onViewCreated", "", "view", "onResume", "sendUserToPlayStore", "onActivityResult", "requestCode", "", "resultCode", Guest.DATA, "Landroid/content/Intent;", "setThanksForSailingAccessibility", "enableShipNetworkMessageFeature", "", "enableRefreshManagerFeature", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ThanksForSailingWithUsFragment extends DclFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String GOOGLE_PLAY_MARKET = "market://details?id=com.disney.cruise.sept_goo";
    private ThanksForSailingWithUsViewModel thanksForSailingWithUsViewModel;
    private AppCompatTextView thanks_for_sailing_with_us_body;
    private AppCompatImageView thanks_for_sailing_with_us_image;
    private AppCompatButton thanks_for_sailing_with_us_rate_our_app_cta;
    private AppCompatButton thanks_for_sailing_with_us_skip_cta;
    private AppCompatTextView thanks_for_sailing_with_us_title;

    protected boolean enableRefreshManagerFeature() {
        return false;
    }

    protected boolean enableShipNetworkMessageFeature() {
        return false;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.fragment_thanks_for_sailing_with_us, container, false);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.thanks_for_sailing_with_us_image = view.findViewById(R$id.thanks_for_sailing_with_us_image);
        this.thanks_for_sailing_with_us_title = view.findViewById(R$id.thanks_for_sailing_with_us_title);
        this.thanks_for_sailing_with_us_body = view.findViewById(R$id.thanks_for_sailing_with_us_body);
        this.thanks_for_sailing_with_us_rate_our_app_cta = view.findViewById(R$id.thanks_for_sailing_with_us_rate_our_app_cta);
        this.thanks_for_sailing_with_us_skip_cta = view.findViewById(R$id.thanks_for_sailing_with_us_skip_cta);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponentProvider");
        DclOnBoardAuthenticationComponent dclOnBoardAuthenticationComponent = ((DclOnBoardAuthenticationComponentProvider) application).getDclOnBoardAuthenticationComponent();
        dclOnBoardAuthenticationComponent.inject(this);
        this.thanksForSailingWithUsViewModel = (ThanksForSailingWithUsViewModel) ViewModelProviders.of(this, dclOnBoardAuthenticationComponent.provideViewModelFactory()).get(ThanksForSailingWithUsViewModel.class);
        ((TextView) view.findViewById(R$id.thanks_for_sailing_with_us_rate_our_app_cta)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.ThanksForSailingWithUsFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ThanksForSailingWithUsFragment.onViewCreated$lambda$0(this.f$0, view2);
            }
        });
        ((TextView) view.findViewById(R$id.thanks_for_sailing_with_us_skip_cta)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.ThanksForSailingWithUsFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ThanksForSailingWithUsFragment.onViewCreated$lambda$1(this.f$0, view2);
            }
        });
        setThanksForSailingAccessibility();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(ThanksForSailingWithUsFragment thanksForSailingWithUsFragment, View view) {
        thanksForSailingWithUsFragment.sendUserToPlayStore();
        ThanksForSailingWithUsViewModel thanksForSailingWithUsViewModel = thanksForSailingWithUsFragment.thanksForSailingWithUsViewModel;
        if (thanksForSailingWithUsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thanksForSailingWithUsViewModel");
            thanksForSailingWithUsViewModel = null;
        }
        thanksForSailingWithUsViewModel.trackRateTheAppCtaAction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(ThanksForSailingWithUsFragment thanksForSailingWithUsFragment, View view) {
        thanksForSailingWithUsFragment.requireActivity().finish();
        ThanksForSailingWithUsViewModel thanksForSailingWithUsViewModel = thanksForSailingWithUsFragment.thanksForSailingWithUsViewModel;
        if (thanksForSailingWithUsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thanksForSailingWithUsViewModel");
            thanksForSailingWithUsViewModel = null;
        }
        thanksForSailingWithUsViewModel.trackNotNowCtaAction();
    }

    public void onResume() {
        super.onResume();
        ThanksForSailingWithUsViewModel thanksForSailingWithUsViewModel = this.thanksForSailingWithUsViewModel;
        if (thanksForSailingWithUsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thanksForSailingWithUsViewModel");
            thanksForSailingWithUsViewModel = null;
        }
        thanksForSailingWithUsViewModel.trackThanksForSailingWithUsState();
    }

    private final void sendUserToPlayStore() {
        try {
            startSecondLevelActivity(new Intent("android.intent.action.VIEW", Uri.parse(GOOGLE_PLAY_MARKET)));
        } catch (Exception unused) {
            startSecondLevelActivity(new Intent("android.intent.action.VIEW", Uri.parse(GtmConfig.getInstance().getAppPlayStoreUrl())));
        }
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        requireActivity().finish();
    }

    private final void setThanksForSailingAccessibility() {
        AppCompatImageView appCompatImageView = this.thanks_for_sailing_with_us_image;
        if (appCompatImageView != null) {
            appCompatImageView.setContentDescription(getString(R.string.thanks_for_sailing_with_us_lottie_description));
        }
        AppCompatTextView appCompatTextView = this.thanks_for_sailing_with_us_title;
        if (appCompatTextView != null) {
            appCompatTextView.setContentDescription(getString(R.string.thanks_for_sailing_with_us_title));
        }
        AppCompatTextView appCompatTextView2 = this.thanks_for_sailing_with_us_body;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setContentDescription(getString(R.string.thanks_for_sailing_with_us_body));
        }
        AppCompatButton appCompatButton = this.thanks_for_sailing_with_us_rate_our_app_cta;
        if (appCompatButton != null) {
            appCompatButton.setContentDescription(getString(R.string.thanks_for_sailing_with_us_rate_our_app));
        }
        AppCompatButton appCompatButton2 = this.thanks_for_sailing_with_us_skip_cta;
        if (appCompatButton2 != null) {
            appCompatButton2.setContentDescription(getString(R.string.thanks_for_sailing_with_us_not_now));
        }
    }

    /* JADX INFO: compiled from: ThanksForSailingWithUsFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/cruise/disneycruise/fragments/ThanksForSailingWithUsFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/cruise/disneycruise/fragments/ThanksForSailingWithUsFragment;", "GOOGLE_PLAY_MARKET", "", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ThanksForSailingWithUsFragment newInstance() {
            return new ThanksForSailingWithUsFragment();
        }
    }
}
