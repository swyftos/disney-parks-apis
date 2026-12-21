package com.disney.cruise.disneycruise.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.R$drawable;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponentProvider;
import com.disney.cruise.disneycruise.viewmodels.LandingPageViewModel;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.common.adapter.SmallCardRM;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.common.view.SmallCardView;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LandingPageFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001d\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J&\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u001a\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0006\u0010\u0018\u001a\u00020\tJ\b\u0010\u0019\u001a\u00020\tH\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u001bH\u0014R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/cruise/disneycruise/fragments/LandingPageFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "<init>", "()V", "landingPageCTAListener", "Lcom/disney/cruise/disneycruise/fragments/LandingPageFragment$LandingPageCTAListener;", "landingPageViewModel", "Lcom/disney/cruise/disneycruise/viewmodels/LandingPageViewModel;", "onAttach", "", "context", "Landroid/content/Context;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "app_cruise_icon", "Landroid/widget/ImageView;", "onViewCreated", "view", "setDclLogoAccessibility", "onResume", "enableShipNetworkMessageFeature", "", "enableRefreshManagerFeature", "Companion", "LandingPageCTAListener", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LandingPageFragment extends DclFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private ImageView app_cruise_icon;
    private LandingPageCTAListener landingPageCTAListener;
    private LandingPageViewModel landingPageViewModel;

    /* JADX INFO: compiled from: LandingPageFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/fragments/LandingPageFragment$LandingPageCTAListener;", "", "onClickAtHome", "", "onClickOnBoard", "onClickAboutApp", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface LandingPageCTAListener {
        void onClickAboutApp();

        void onClickAtHome();

        void onClickOnBoard();
    }

    protected boolean enableRefreshManagerFeature() {
        return false;
    }

    protected boolean enableShipNetworkMessageFeature() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof LandingPageCTAListener) {
            this.landingPageCTAListener = (LandingPageCTAListener) context;
            return;
        }
        throw new RuntimeException(context + " must implement LandingPageListener");
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.fragment_landing_page, container, false);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        this.app_cruise_icon = (ImageView) view.findViewById(R$id.app_cruise_icon);
        FragmentActivity activity = getActivity();
        LandingPageViewModel landingPageViewModel = null;
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponentProvider");
        this.landingPageViewModel = (LandingPageViewModel) ViewModelProviders.of(this, ((DclOnBoardAuthenticationComponentProvider) application).getDclOnBoardAuthenticationComponent().provideViewModelFactory()).get(LandingPageViewModel.class);
        final SmallCardView smallCardViewFindViewById = view.findViewById(R$id.onboard_button);
        smallCardViewFindViewById.render(new SmallCardRM(getString(R.string.landing_page_onboard_card_subtitle), getString(R.string.landing_page_onboard_card_subtitle), getString(R.string.landing_page_onboard_card_title), getString(R.string.landing_page_onboard_card_title), (Media) null, (ActionEvent) null));
        smallCardViewFindViewById.setImage(R$drawable.ic_welcome_illust_onboard);
        smallCardViewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.LandingPageFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LandingPageFragment.onViewCreated$lambda$0(this.f$0, view2);
            }
        });
        final SmallCardView smallCardViewFindViewById2 = view.findViewById(R$id.athome_button);
        LandingPageViewModel landingPageViewModel2 = this.landingPageViewModel;
        if (landingPageViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landingPageViewModel");
        } else {
            landingPageViewModel = landingPageViewModel2;
        }
        if (landingPageViewModel.isGJEEnabled()) {
            string = getString(R.string.landing_page_athome_card_subtitle_gje);
        } else {
            string = getString(R.string.landing_page_athome_card_subtitle);
        }
        String str = string;
        Intrinsics.checkNotNull(str);
        smallCardViewFindViewById2.render(new SmallCardRM(str, str, getString(R.string.landing_page_athome_card_title), getString(R.string.landing_page_athome_card_title), (Media) null, (ActionEvent) null));
        smallCardViewFindViewById2.setImage(R$drawable.ic_welcome_illust_athome);
        smallCardViewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.LandingPageFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LandingPageFragment.onViewCreated$lambda$1(this.f$0, view2);
            }
        });
        final View viewFindViewById = view.findViewById(R$id.app_info_cta);
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.LandingPageFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LandingPageFragment.onViewCreated$lambda$2(this.f$0, view2);
            }
        });
        ImageView imageView = this.app_cruise_icon;
        if (imageView == null) {
            View viewFindViewById2 = view.findViewById(R$id.app_cruise_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            imageView = (ImageView) viewFindViewById2;
        }
        final ImageView imageView2 = imageView;
        ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: com.disney.cruise.disneycruise.fragments.LandingPageFragment$$ExternalSyntheticLambda3
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                return LandingPageFragment.onViewCreated$lambda$3(imageView2, this, smallCardViewFindViewById, smallCardViewFindViewById2, viewFindViewById, view2, windowInsetsCompat);
            }
        });
        setDclLogoAccessibility();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(LandingPageFragment landingPageFragment, View view) {
        LandingPageCTAListener landingPageCTAListener = landingPageFragment.landingPageCTAListener;
        if (landingPageCTAListener != null) {
            landingPageCTAListener.onClickOnBoard();
        }
        LandingPageViewModel landingPageViewModel = landingPageFragment.landingPageViewModel;
        if (landingPageViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landingPageViewModel");
            landingPageViewModel = null;
        }
        landingPageViewModel.trackOnBoardCardClickAction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(LandingPageFragment landingPageFragment, View view) {
        LandingPageCTAListener landingPageCTAListener = landingPageFragment.landingPageCTAListener;
        if (landingPageCTAListener != null) {
            landingPageCTAListener.onClickAtHome();
        }
        LandingPageViewModel landingPageViewModel = landingPageFragment.landingPageViewModel;
        if (landingPageViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landingPageViewModel");
            landingPageViewModel = null;
        }
        landingPageViewModel.trackAtHomeCardClickAction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(LandingPageFragment landingPageFragment, View view) {
        LandingPageCTAListener landingPageCTAListener = landingPageFragment.landingPageCTAListener;
        if (landingPageCTAListener != null) {
            landingPageCTAListener.onClickAboutApp();
        }
        LandingPageViewModel landingPageViewModel = landingPageFragment.landingPageViewModel;
        if (landingPageViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landingPageViewModel");
            landingPageViewModel = null;
        }
        landingPageViewModel.trackAppInfoClickAction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat onViewCreated$lambda$3(ImageView imageView, LandingPageFragment landingPageFragment, SmallCardView smallCardView, SmallCardView smallCardView2, View view, View view2, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view2, "<unused var>");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        LandingInsetsApplier landingInsetsApplier = LandingInsetsApplier.INSTANCE;
        LandingInsetsApplier.InsetTarget insetTarget = new LandingInsetsApplier.InsetTarget(imageView, landingPageFragment.getResources().getDimensionPixelSize(com.go.disney.disneycruise.R.dimen.margin78));
        Intrinsics.checkNotNull(smallCardView);
        LandingInsetsApplier.InsetTarget insetTarget2 = new LandingInsetsApplier.InsetTarget(smallCardView, landingPageFragment.getResources().getDimensionPixelSize(com.go.disney.disneycruise.R.dimen.margin20));
        Intrinsics.checkNotNull(smallCardView2);
        LandingInsetsApplier.InsetTarget insetTarget3 = new LandingInsetsApplier.InsetTarget(smallCardView2, landingPageFragment.getResources().getDimensionPixelSize(com.go.disney.disneycruise.R.dimen.margin25));
        Intrinsics.checkNotNull(view);
        return landingInsetsApplier.apply(windowInsetsCompat, insetTarget, CollectionsKt.listOf(new LandingInsetsApplier.InsetTarget[]{insetTarget2, insetTarget3, new LandingInsetsApplier.InsetTarget(view, landingPageFragment.getResources().getDimensionPixelSize(com.go.disney.disneycruise.R.dimen.margin14))}));
    }

    public final void setDclLogoAccessibility() {
        ImageView imageView = this.app_cruise_icon;
        if (imageView != null) {
            imageView.setContentDescription(getString(R$string.accessibility_landing_page_logo));
        }
    }

    public void onResume() {
        super.onResume();
        LandingPageViewModel landingPageViewModel = this.landingPageViewModel;
        if (landingPageViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landingPageViewModel");
            landingPageViewModel = null;
        }
        landingPageViewModel.trackLandingPageState();
    }

    /* JADX INFO: compiled from: LandingPageFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/cruise/disneycruise/fragments/LandingPageFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/cruise/disneycruise/fragments/LandingPageFragment;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final LandingPageFragment newInstance() {
            return new LandingPageFragment();
        }
    }
}
