package com.go.disney.disneycruise.sdui.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.collection.SparseArrayCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.BlankSpaceDelegate;
import com.go.disney.disneycruise.common.adapter.CardCarouselDA;
import com.go.disney.disneycruise.common.adapter.CardTitleSubtitleViewDA;
import com.go.disney.disneycruise.common.adapter.CategorySeeAllDA;
import com.go.disney.disneycruise.common.adapter.CommonCtaDA;
import com.go.disney.disneycruise.common.adapter.CommonGridDA;
import com.go.disney.disneycruise.common.adapter.CommonHorizontalSeparatorDA;
import com.go.disney.disneycruise.common.adapter.CommonHorizontalSeparatorFixedSpacingDA;
import com.go.disney.disneycruise.common.adapter.CommonImageViewDA;
import com.go.disney.disneycruise.common.adapter.CommonLottieViewDA;
import com.go.disney.disneycruise.common.adapter.FeaturedContentCardDA;
import com.go.disney.disneycruise.common.adapter.FeaturedListItemCtaDA;
import com.go.disney.disneycruise.common.adapter.HeaderHomeSectionDA;
import com.go.disney.disneycruise.common.adapter.ListItemCtaDA;
import com.go.disney.disneycruise.common.adapter.MusterDrillTitleStatusDescriptionDA;
import com.go.disney.disneycruise.common.adapter.MusterMoreInfoDA;
import com.go.disney.disneycruise.common.adapter.MusterStationDescriptionCardDA;
import com.go.disney.disneycruise.common.adapter.NavigationButtonDA;
import com.go.disney.disneycruise.common.adapter.NavigationButtonRM;
import com.go.disney.disneycruise.common.adapter.SeparatorDA;
import com.go.disney.disneycruise.common.adapter.TitleBulletListDA;
import com.go.disney.disneycruise.common.adapter.TitleDA;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateCarouselEventListener;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.common.model.sdui.Template414;
import com.go.disney.disneycruise.common.model.sdui.templates.Template210;
import com.go.disney.disneycruise.common.model.sdui.templates.Template415;
import com.go.disney.disneycruise.common.model.sdui.templates.Template434;
import com.go.disney.disneycruise.common.model.sdui.templates.Template45;
import com.go.disney.disneycruise.common.view.NavigationButtonView;
import com.go.disney.disneycruise.common.view.ProgressStatusView;
import com.go.disney.disneycruise.home.bookables.adapter.BookableSectionDelegate;
import com.go.disney.disneycruise.home.bookables.adapter.BookableTileDelegate;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapperUtilsKt;
import com.go.disney.disneycruise.widget.adapter.ViewType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Template44PageFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 G2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001GB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u001a\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020'2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u0010\u00101\u001a\u00020/2\u0006\u00100\u001a\u00020'H\u0002J\u0012\u00102\u001a\u00020/2\b\u00103\u001a\u0004\u0018\u000104H\u0004J\b\u00105\u001a\u00020/H\u0004J\b\u00106\u001a\u00020/H\u0002J\b\u00107\u001a\u00020/H\u0002J\b\u00108\u001a\u00020/H\u0004J\u0012\u00109\u001a\u00020/2\b\u0010:\u001a\u0004\u0018\u00010;H\u0004J\b\u0010<\u001a\u00020/H\u0004J\u0012\u0010=\u001a\u00020/2\b\u0010>\u001a\u0004\u0018\u00010?H\u0002J\b\u0010@\u001a\u00020/H\u0016J\u0012\u0010A\u001a\u00020/2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0014H&J\u001c\u0010B\u001a\u00020/2\b\u0010C\u001a\u0004\u0018\u00010D2\b\u0010E\u001a\u0004\u0018\u00010FH&R\u001a\u0010\u0006\u001a\u00020\u0007X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\rX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0014X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lcom/go/disney/disneycruise/sdui/view/Template44PageFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateCarouselEventListener;", "<init>", "()V", "contentAdapter", "Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenAdapter;", "getContentAdapter", "()Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenAdapter;", "setContentAdapter", "(Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenAdapter;)V", "isStackPresentation", "", "()Z", "setStackPresentation", "(Z)V", "isTracked", "setTracked", "dismissAnalytics", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "getDismissAnalytics", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "setDismissAnalytics", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;)V", "stateAnalytics", "getStateAnalytics", "setStateAnalytics", "navigationButton", "Lcom/go/disney/disneycruise/common/view/NavigationButtonView;", "sectionsContent", "Landroidx/recyclerview/widget/RecyclerView;", "status", "Lcom/go/disney/disneycruise/common/view/ProgressStatusView;", "btnClose", "Landroid/widget/TextView;", "primaryHeader", "Landroid/widget/ImageView;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "setupViews", "handleScreenState", "screenState", "Lcom/go/disney/disneycruise/sdui/view/Template44PageScreenState;", "setupContentAdapter", "setUpAccessibilityAfterScreenState", "setupCloseButton", "setupRecyclerView", "setUpHeader", OnBoardMetricsAnalyticsConstants.HEADER, "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template210;", "setUPPlaceHolder", "setupNavigationButton", "button", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template434;", "onNetworkConnectivityLost", "trackState", "onNavigationButtonClick", "actionEvent", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "navItems", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template45;", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class Template44PageFragment extends DclFragment implements DelegateClickEventListener, DelegateCarouselEventListener {
    public static final String CATEGORY_SELECTION_URI = "dcl://explore/home/category-selection";
    private TextView btnClose;
    protected GenericServiceDrivenAdapter contentAdapter;
    private Template415 dismissAnalytics;
    private boolean isStackPresentation;
    private boolean isTracked;
    private NavigationButtonView navigationButton;
    private ImageView primaryHeader;
    private RecyclerView sectionsContent;
    private Template415 stateAnalytics;
    private ProgressStatusView status;
    public static final int $stable = 8;

    public abstract void onNavigationButtonClick(ActionEvent actionEvent, Template45 navItems);

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onNetworkConnectivityLost() {
    }

    public abstract void trackState(Template415 stateAnalytics);

    protected final GenericServiceDrivenAdapter getContentAdapter() {
        GenericServiceDrivenAdapter genericServiceDrivenAdapter = this.contentAdapter;
        if (genericServiceDrivenAdapter != null) {
            return genericServiceDrivenAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
        return null;
    }

    protected final void setContentAdapter(GenericServiceDrivenAdapter genericServiceDrivenAdapter) {
        Intrinsics.checkNotNullParameter(genericServiceDrivenAdapter, "<set-?>");
        this.contentAdapter = genericServiceDrivenAdapter;
    }

    /* JADX INFO: renamed from: isStackPresentation, reason: from getter */
    protected final boolean getIsStackPresentation() {
        return this.isStackPresentation;
    }

    protected final void setStackPresentation(boolean z) {
        this.isStackPresentation = z;
    }

    /* JADX INFO: renamed from: isTracked, reason: from getter */
    protected final boolean getIsTracked() {
        return this.isTracked;
    }

    protected final void setTracked(boolean z) {
        this.isTracked = z;
    }

    protected final Template415 getDismissAnalytics() {
        return this.dismissAnalytics;
    }

    protected final void setDismissAnalytics(Template415 template415) {
        this.dismissAnalytics = template415;
    }

    protected final Template415 getStateAnalytics() {
        return this.stateAnalytics;
    }

    protected final void setStateAnalytics(Template415 template415) {
        this.stateAnalytics = template415;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.fragment_template44_page, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setupViews(view);
        setupCloseButton();
        setupRecyclerView();
    }

    private final void setupViews(View view) {
        this.navigationButton = (NavigationButtonView) view.findViewById(R$id.navigationButton);
        this.sectionsContent = view.findViewById(R$id.sectionsContent);
        this.status = (ProgressStatusView) view.findViewById(R$id.status);
        this.btnClose = (TextView) view.findViewById(R$id.btnClose);
        this.primaryHeader = (ImageView) view.findViewById(R$id.primaryHeader);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void handleScreenState(Template44PageScreenState screenState) {
        if (screenState != null) {
            if (screenState instanceof Template44PageScreenState.Loading) {
                getContentAdapter().setData(((Template44PageScreenState.Loading) screenState).getSections());
                NavigationButtonView navigationButtonView = this.navigationButton;
                if (navigationButtonView != null) {
                    navigationButtonView.enabled(false);
                }
                RecyclerView recyclerView = this.sectionsContent;
                if (recyclerView != null) {
                    recyclerView.setVisibility(8);
                }
                setUPPlaceHolder();
                hideCurrentErrorBanner();
                ProgressStatusView progressStatusView = this.status;
                if (progressStatusView != null) {
                    progressStatusView.startLoading();
                    return;
                }
                return;
            }
            if (screenState instanceof Template44PageScreenState.Success) {
                RecyclerView recyclerView2 = this.sectionsContent;
                if (recyclerView2 != null) {
                    recyclerView2.setVisibility(0);
                }
                Template44PageScreenState.Success success = (Template44PageScreenState.Success) screenState;
                getContentAdapter().setData(success.getSections());
                setUpHeader(success.getHeader());
                setupNavigationButton(success.getNavigationButton());
                hideContentLoadingDialog();
                setUpAccessibilityAfterScreenState();
                this.dismissAnalytics = success.getDismissAnalytics();
                this.stateAnalytics = success.getStateAnalytics();
                if (!this.isTracked) {
                    trackState(success.getStateAnalytics());
                    this.isTracked = true;
                }
                ProgressStatusView progressStatusView2 = this.status;
                if (progressStatusView2 != null) {
                    progressStatusView2.finishLoading();
                }
                hideCurrentErrorBanner();
                NavigationButtonView navigationButtonView2 = this.navigationButton;
                if (navigationButtonView2 != null) {
                    navigationButtonView2.enabled(true);
                    return;
                }
                return;
            }
            if (!(screenState instanceof Template44PageScreenState.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            RecyclerView recyclerView3 = this.sectionsContent;
            if (recyclerView3 != null) {
                recyclerView3.setVisibility(8);
            }
            getContentAdapter().setData(((Template44PageScreenState.Error) screenState).getSections());
            setUPPlaceHolder();
            ProgressStatusView progressStatusView3 = this.status;
            if (progressStatusView3 != null) {
                progressStatusView3.showError();
            }
            NavigationButtonView navigationButtonView3 = this.navigationButton;
            if (navigationButtonView3 != null) {
                navigationButtonView3.enabled(false);
            }
            showGeneralServiceErrorBanner(true);
        }
    }

    protected final void setupContentAdapter() {
        setContentAdapter(new GenericServiceDrivenAdapter());
        SparseArrayCompat<DelegateAdapter<?, ?>> sparseArrayCompat = new SparseArrayCompat<>(0, 1, (DefaultConstructorMarker) null);
        sparseArrayCompat.put(ViewType.EMPTY_SPACE.ordinal(), new BlankSpaceDelegate());
        sparseArrayCompat.put(ViewType.SHIP_ANIMATION_HEADER.ordinal(), new HeaderHomeSectionDA(getContentAdapter()));
        sparseArrayCompat.put(ViewType.BOOKABLE_SECTION_DASHBOARD.ordinal(), new BookableSectionDelegate(getContentAdapter()));
        sparseArrayCompat.put(120, new CommonCtaDA());
        sparseArrayCompat.put(106, new CommonLottieViewDA(getContentAdapter()));
        sparseArrayCompat.put(117, new CardTitleSubtitleViewDA());
        sparseArrayCompat.put(125, new CommonImageViewDA());
        sparseArrayCompat.put(ViewType.BOOKABLE_TILE_ITEM.ordinal(), new BookableTileDelegate());
        sparseArrayCompat.put(156, new CommonHorizontalSeparatorDA());
        sparseArrayCompat.put(157, new CommonHorizontalSeparatorFixedSpacingDA());
        sparseArrayCompat.put(101, new FeaturedListItemCtaDA(null, 1, null));
        sparseArrayCompat.put(100, new ListItemCtaDA(getContentAdapter(), null, 2, null));
        sparseArrayCompat.put(135, new MusterStationDescriptionCardDA(this));
        sparseArrayCompat.put(136, new MusterDrillTitleStatusDescriptionDA());
        sparseArrayCompat.put(118, new BlankSpaceDelegate());
        sparseArrayCompat.put(141, new MusterMoreInfoDA());
        sparseArrayCompat.put(149, new TitleBulletListDA());
        sparseArrayCompat.put(155, new CommonGridDA(sparseArrayCompat));
        sparseArrayCompat.put(165, new TitleDA());
        sparseArrayCompat.put(164, new CategorySeeAllDA(this));
        sparseArrayCompat.put(163, new FeaturedContentCardDA(this));
        sparseArrayCompat.put(162, new CardCarouselDA(this));
        sparseArrayCompat.put(168, new NavigationButtonDA(this));
        sparseArrayCompat.put(170, new SeparatorDA());
        getContentAdapter().registerDelegates(sparseArrayCompat);
    }

    private final void setUpAccessibilityAfterScreenState() {
        RecyclerView recyclerView = this.sectionsContent;
        if (recyclerView != null) {
            recyclerView.postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.sdui.view.Template44PageFragment$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    Template44PageFragment.setUpAccessibilityAfterScreenState$lambda$1(this.f$0);
                }
            }, 250L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpAccessibilityAfterScreenState$lambda$1(Template44PageFragment template44PageFragment) {
        RecyclerView recyclerView;
        if (template44PageFragment.isStackPresentation || (recyclerView = template44PageFragment.sectionsContent) == null) {
            return;
        }
        if ((recyclerView != null ? recyclerView.getChildAt(0) : null) != null) {
            RecyclerView recyclerView2 = template44PageFragment.sectionsContent;
            template44PageFragment.focusOnViewForAccessibility(recyclerView2 != null ? recyclerView2.getChildAt(0) : null, 0L);
        }
    }

    private final void setupCloseButton() {
        if (this.isStackPresentation) {
            TextView textView = this.btnClose;
            if (textView != null) {
                textView.setVisibility(0);
                focusOnViewForAccessibility(textView, 250L);
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.sdui.view.Template44PageFragment$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.onBackPressed();
                    }
                });
                return;
            }
            return;
        }
        TextView textView2 = this.btnClose;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
    }

    protected final void setupRecyclerView() {
        RecyclerView recyclerView = this.sectionsContent;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
            recyclerView.setAdapter(getContentAdapter());
        }
    }

    protected final void setUpHeader(Template210 header) {
        Media media;
        if (header == null || (media = header.getMedia()) == null) {
            return;
        }
        ImageView imageView = this.primaryHeader;
        if (imageView != null) {
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        RequestBuilder requestBuilderPlaceholder = Glide.with(this).load(media.getMediaPath()).placeholder(R$drawable.placeholder_1_1);
        ImageView imageView2 = this.primaryHeader;
        Intrinsics.checkNotNull(imageView2);
        requestBuilderPlaceholder.into(imageView2);
        ImageView imageView3 = this.primaryHeader;
        if (imageView3 != null) {
            imageView3.setContentDescription(media.getAccessibilityDescription());
        }
    }

    protected final void setUPPlaceHolder() {
        RequestBuilder requestBuilderPlaceholder = Glide.with(this).load(Integer.valueOf(R$drawable.placeholder_1_1)).placeholder(R$drawable.placeholder_1_1);
        ImageView imageView = this.primaryHeader;
        Intrinsics.checkNotNull(imageView);
        requestBuilderPlaceholder.into(imageView);
    }

    private final void setupNavigationButton(final Template434 button) {
        Template414 action;
        NavigationButtonView navigationButtonView = this.navigationButton;
        if (navigationButtonView != null) {
            navigationButtonView.render(new NavigationButtonRM(button != null ? button.getTitle() : null, GenericSectionsMapperUtilsKt.buildActionEvent(button != null ? button.getAction() : null), button != null ? button.getNavItems() : null));
        }
        if (button == null || (action = button.getAction()) == null) {
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ActionEvent actionEventBuildActionEvent = GenericSectionsMapperUtilsKt.buildActionEvent(action);
        objectRef.element = actionEventBuildActionEvent;
        if (Intrinsics.areEqual(actionEventBuildActionEvent != null ? actionEventBuildActionEvent.getDeepLink() : null, "")) {
            objectRef.element = new ActionEvent(ActionEvent.ActionType.DEEPLINK, CATEGORY_SELECTION_URI, ((ActionEvent) objectRef.element).getAnalyticsType(), ((ActionEvent) objectRef.element).getAnalyticsAction(), ((ActionEvent) objectRef.element).getAnalyticsParams(), ((ActionEvent) objectRef.element).getParams());
        }
        ConstraintLayout constraintLayout = this.navigationButton;
        if (constraintLayout != null) {
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.sdui.view.Template44PageFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Template44PageFragment.setupNavigationButton$lambda$8$lambda$7$lambda$6(this.f$0, objectRef, button, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupNavigationButton$lambda$8$lambda$7$lambda$6(Template44PageFragment template44PageFragment, Ref.ObjectRef objectRef, Template434 template434, View view) {
        template44PageFragment.onNavigationButtonClick((ActionEvent) objectRef.element, template434.getNavItems());
    }
}
