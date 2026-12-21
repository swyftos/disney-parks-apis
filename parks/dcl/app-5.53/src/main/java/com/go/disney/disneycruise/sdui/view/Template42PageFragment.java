package com.go.disney.disneycruise.sdui.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.collection.SparseArrayCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$color;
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
import com.go.disney.disneycruise.common.adapter.ContentHeaderDA;
import com.go.disney.disneycruise.common.adapter.CountdownCardDA;
import com.go.disney.disneycruise.common.adapter.FeaturedContentCardDA;
import com.go.disney.disneycruise.common.adapter.FeaturedListItemCtaDA;
import com.go.disney.disneycruise.common.adapter.GalleryPreviewDA;
import com.go.disney.disneycruise.common.adapter.Header360DA;
import com.go.disney.disneycruise.common.adapter.Header360RM;
import com.go.disney.disneycruise.common.adapter.HeaderHomeSectionDA;
import com.go.disney.disneycruise.common.adapter.InlineMediaDA;
import com.go.disney.disneycruise.common.adapter.ListItemCtaDA;
import com.go.disney.disneycruise.common.adapter.MusterDrillTitleStatusDescriptionDA;
import com.go.disney.disneycruise.common.adapter.MusterMoreInfoDA;
import com.go.disney.disneycruise.common.adapter.MusterStationDescriptionCardDA;
import com.go.disney.disneycruise.common.adapter.NavigationButtonDA;
import com.go.disney.disneycruise.common.adapter.QuoteDA;
import com.go.disney.disneycruise.common.adapter.ReadMoreRichTextDA;
import com.go.disney.disneycruise.common.adapter.RichTextViewDA;
import com.go.disney.disneycruise.common.adapter.SeparatorDA;
import com.go.disney.disneycruise.common.adapter.SmallCardDA;
import com.go.disney.disneycruise.common.adapter.TitleBodyButtonDA;
import com.go.disney.disneycruise.common.adapter.TitleBulletListDA;
import com.go.disney.disneycruise.common.adapter.TitleDA;
import com.go.disney.disneycruise.common.adapter.VideoHeaderDA;
import com.go.disney.disneycruise.common.adapter.VideoHeaderRM;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateCarouselEventListener;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.ext.ViewUtils;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.common.model.sdui.Template414;
import com.go.disney.disneycruise.common.model.sdui.templates.Template;
import com.go.disney.disneycruise.common.model.sdui.templates.Template210;
import com.go.disney.disneycruise.common.model.sdui.templates.Template415;
import com.go.disney.disneycruise.common.model.sdui.templates.Template422;
import com.go.disney.disneycruise.common.model.sdui.templates.Template425;
import com.go.disney.disneycruise.common.view.CommonLottieView;
import com.go.disney.disneycruise.common.view.Header360;
import com.go.disney.disneycruise.common.view.ProgressStatusView;
import com.go.disney.disneycruise.common.view.VideoHeader;
import com.go.disney.disneycruise.home.bookables.adapter.BookableSectionDelegate;
import com.go.disney.disneycruise.home.bookables.adapter.BookableTileDelegate;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapperUtilsKt;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import com.go.disney.disneycruise.widget.adapter.ViewType;
import com.google.android.material.appbar.AppBarLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Template42PageFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000 K2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002JKB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J&\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u001a\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020'2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u0010\u00101\u001a\u00020/2\u0006\u00100\u001a\u00020'H\u0002J\u0012\u00102\u001a\u00020/2\b\u00103\u001a\u0004\u0018\u000104H\u0004J\u0012\u00105\u001a\u00020/2\b\u00106\u001a\u0004\u0018\u000107H\u0002J\b\u00108\u001a\u00020/H\u0002J\b\u00109\u001a\u00020/H\u0002J\b\u0010:\u001a\u00020/H\u0002J\b\u0010;\u001a\u00020/H\u0002J\b\u0010<\u001a\u00020/H\u0002J\u0012\u0010=\u001a\u00020/2\b\u0010>\u001a\u0004\u0018\u00010?H\u0002J\u0010\u0010@\u001a\u00020/2\u0006\u0010A\u001a\u00020BH\u0002J\u0010\u0010C\u001a\u00020/2\u0006\u0010A\u001a\u00020DH\u0002J\u0010\u0010E\u001a\u00020/2\u0006\u0010A\u001a\u00020FH\u0002J\b\u0010G\u001a\u00020/H\u0002J\u0012\u0010H\u001a\u00020/2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH&J\u0012\u0010I\u001a\u00020/2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000eX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006L"}, d2 = {"Lcom/go/disney/disneycruise/sdui/view/Template42PageFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateCarouselEventListener;", "<init>", "()V", "contentAdapter", "Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenAdapter;", "isStackPresentation", "", "canScrollVertically", "isTracked", "dismissAnalytics", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "getDismissAnalytics", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "setDismissAnalytics", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;)V", "stateAnalytics", "getStateAnalytics", "setStateAnalytics", "status", "Lcom/go/disney/disneycruise/common/view/ProgressStatusView;", "sectionsContent", "Landroidx/recyclerview/widget/RecyclerView;", "coordinatorLayout", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "whiteCloseButton", "Landroid/widget/TextView;", "appBarLayout", "Lcom/google/android/material/appbar/AppBarLayout;", "videoHeader", "Lcom/go/disney/disneycruise/common/view/VideoHeader;", "header360", "Lcom/go/disney/disneycruise/common/view/Header360;", "pageHeader", "Lcom/go/disney/disneycruise/common/view/CommonLottieView;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "setupViews", "handleScreenState", "screenState", "Lcom/go/disney/disneycruise/sdui/view/Template42PageScreenState;", "setupTheme", "theme", "Lcom/go/disney/disneycruise/sdui/view/Template42PageFragment$Theme;", "setupContentAdapter", "setUpAccessibilityAfterScreenState", "initCloseButton", "handleRecyclerViewEvents", "setupLoadingTemplate", "setUpHeader", OnBoardMetricsAnalyticsConstants.HEADER, "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "setupHeaderLottieHeader", "currentHeader", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template210;", "setupVideoHeader", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template422;", "setup360Header", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template425;", "setupRecyclerView", "trackState", "trackDismiss", "Theme", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nTemplate42PageFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Template42PageFragment.kt\ncom/go/disney/disneycruise/sdui/view/Template42PageFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,418:1\n1#2:419\n*E\n"})
public abstract class Template42PageFragment extends DclFragment implements DelegateClickEventListener, OnHyperlinkClickListener, DelegateCarouselEventListener {
    public static final String ARG_PRESENTATION = "PRESENTATION";
    private static final int CLOSE_ICON_GAP = 10;
    private AppBarLayout appBarLayout;
    private boolean canScrollVertically = true;
    private GenericServiceDrivenAdapter contentAdapter;
    private CoordinatorLayout coordinatorLayout;
    private Template415 dismissAnalytics;
    private Header360 header360;
    private boolean isStackPresentation;
    private boolean isTracked;
    private CommonLottieView pageHeader;
    private RecyclerView sectionsContent;
    private Template415 stateAnalytics;
    private ProgressStatusView status;
    private VideoHeader videoHeader;
    private TextView whiteCloseButton;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Template42PageFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Theme.values().length];
            try {
                iArr[Theme.GREY_BACKGROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public abstract void trackDismiss(Template415 dismissAnalytics);

    public abstract void trackState(Template415 stateAnalytics);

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
        return inflater.inflate(R$layout.fragment_template42_page, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setupViews(view);
        setupContentAdapter();
        Bundle arguments = getArguments();
        this.isStackPresentation = Intrinsics.areEqual("stack", arguments != null ? arguments.getString(ARG_PRESENTATION) : null);
        initCloseButton();
        setupRecyclerView();
        handleRecyclerViewEvents();
    }

    private final void setupViews(View view) {
        this.status = (ProgressStatusView) view.findViewById(R$id.status);
        this.sectionsContent = view.findViewById(R$id.sectionsContent);
        this.coordinatorLayout = view.findViewById(R$id.coordinatorLayout);
        this.whiteCloseButton = (TextView) view.findViewById(R$id.whiteCloseButton);
        this.appBarLayout = view.findViewById(R$id.appBarLayout);
        this.videoHeader = (VideoHeader) view.findViewById(R$id.videoHeader);
        this.header360 = (Header360) view.findViewById(R$id.header360);
        this.pageHeader = (CommonLottieView) view.findViewById(R$id.pageHeader);
    }

    protected final void handleScreenState(Template42PageScreenState screenState) {
        if (screenState != null) {
            GenericServiceDrivenAdapter genericServiceDrivenAdapter = null;
            if (screenState instanceof Template42PageScreenState.Loading) {
                setupLoadingTemplate();
                ProgressStatusView progressStatusView = this.status;
                if (progressStatusView != null) {
                    progressStatusView.startLoading();
                }
                GenericServiceDrivenAdapter genericServiceDrivenAdapter2 = this.contentAdapter;
                if (genericServiceDrivenAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
                } else {
                    genericServiceDrivenAdapter = genericServiceDrivenAdapter2;
                }
                genericServiceDrivenAdapter.setData(((Template42PageScreenState.Loading) screenState).getSections());
                return;
            }
            if (screenState instanceof Template42PageScreenState.Success) {
                this.canScrollVertically = true;
                Template42PageScreenState.Success success = (Template42PageScreenState.Success) screenState;
                setUpHeader(success.getHeader());
                RecyclerView recyclerView = this.sectionsContent;
                if (recyclerView != null) {
                    recyclerView.setBackground(null);
                }
                GenericServiceDrivenAdapter genericServiceDrivenAdapter3 = this.contentAdapter;
                if (genericServiceDrivenAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
                } else {
                    genericServiceDrivenAdapter = genericServiceDrivenAdapter3;
                }
                genericServiceDrivenAdapter.setData(success.getSections());
                setUpAccessibilityAfterScreenState();
                setupTheme(Theme.INSTANCE.getTheme(success.getTheme()));
                this.dismissAnalytics = success.getDismissAnalytics();
                this.stateAnalytics = success.getStateAnalytics();
                if (!this.isTracked) {
                    trackState(success.getStateAnalytics());
                    this.isTracked = true;
                }
                ProgressStatusView progressStatusView2 = this.status;
                if (progressStatusView2 != null) {
                    progressStatusView2.finishLoading();
                    return;
                }
                return;
            }
            if (screenState instanceof Template42PageScreenState.Error) {
                setupLoadingTemplate();
                GenericServiceDrivenAdapter genericServiceDrivenAdapter4 = this.contentAdapter;
                if (genericServiceDrivenAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
                } else {
                    genericServiceDrivenAdapter = genericServiceDrivenAdapter4;
                }
                genericServiceDrivenAdapter.setData(((Template42PageScreenState.Error) screenState).getSections());
                ProgressStatusView progressStatusView3 = this.status;
                if (progressStatusView3 != null) {
                    progressStatusView3.showError();
                }
                showGeneralServiceErrorBanner(true);
            }
        }
    }

    private final void setupTheme(Theme theme) {
        if ((theme == null ? -1 : WhenMappings.$EnumSwitchMapping$0[theme.ordinal()]) == 1) {
            CoordinatorLayout coordinatorLayout = this.coordinatorLayout;
            if (coordinatorLayout != null) {
                coordinatorLayout.setBackgroundResource(R$color.polaris_background_grey);
                return;
            }
            return;
        }
        CoordinatorLayout coordinatorLayout2 = this.coordinatorLayout;
        if (coordinatorLayout2 != null) {
            coordinatorLayout2.setBackgroundColor(-1);
        }
    }

    private final void setupContentAdapter() {
        this.contentAdapter = new GenericServiceDrivenAdapter();
        GenericServiceDrivenAdapter genericServiceDrivenAdapter = null;
        SparseArrayCompat<DelegateAdapter<?, ?>> sparseArrayCompat = new SparseArrayCompat<>(0, 1, (DefaultConstructorMarker) null);
        sparseArrayCompat.put(ViewType.EMPTY_SPACE.ordinal(), new BlankSpaceDelegate());
        int iOrdinal = ViewType.SHIP_ANIMATION_HEADER.ordinal();
        GenericServiceDrivenAdapter genericServiceDrivenAdapter2 = this.contentAdapter;
        if (genericServiceDrivenAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
            genericServiceDrivenAdapter2 = null;
        }
        sparseArrayCompat.put(iOrdinal, new HeaderHomeSectionDA(genericServiceDrivenAdapter2));
        int iOrdinal2 = ViewType.BOOKABLE_SECTION_DASHBOARD.ordinal();
        GenericServiceDrivenAdapter genericServiceDrivenAdapter3 = this.contentAdapter;
        if (genericServiceDrivenAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
            genericServiceDrivenAdapter3 = null;
        }
        sparseArrayCompat.put(iOrdinal2, new BookableSectionDelegate(genericServiceDrivenAdapter3));
        sparseArrayCompat.put(120, new CommonCtaDA());
        GenericServiceDrivenAdapter genericServiceDrivenAdapter4 = this.contentAdapter;
        if (genericServiceDrivenAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
            genericServiceDrivenAdapter4 = null;
        }
        sparseArrayCompat.put(106, new CommonLottieViewDA(genericServiceDrivenAdapter4));
        sparseArrayCompat.put(117, new CardTitleSubtitleViewDA());
        sparseArrayCompat.put(125, new CommonImageViewDA());
        sparseArrayCompat.put(ViewType.BOOKABLE_TILE_ITEM.ordinal(), new BookableTileDelegate());
        sparseArrayCompat.put(156, new CommonHorizontalSeparatorDA());
        sparseArrayCompat.put(157, new CommonHorizontalSeparatorFixedSpacingDA());
        sparseArrayCompat.put(101, new FeaturedListItemCtaDA(null, 1, null));
        GenericServiceDrivenAdapter genericServiceDrivenAdapter5 = this.contentAdapter;
        if (genericServiceDrivenAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
            genericServiceDrivenAdapter5 = null;
        }
        sparseArrayCompat.put(100, new ListItemCtaDA(genericServiceDrivenAdapter5, null, 2, null));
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
        sparseArrayCompat.put(169, new ContentHeaderDA());
        sparseArrayCompat.put(170, new SeparatorDA());
        sparseArrayCompat.put(171, new SmallCardDA(this));
        sparseArrayCompat.put(158, new RichTextViewDA(this, null, 2, null));
        sparseArrayCompat.put(172, new ReadMoreRichTextDA(this));
        sparseArrayCompat.put(173, new InlineMediaDA());
        sparseArrayCompat.put(174, new QuoteDA());
        sparseArrayCompat.put(175, new GalleryPreviewDA(this));
        sparseArrayCompat.put(176, new VideoHeaderDA(this));
        sparseArrayCompat.put(177, new CountdownCardDA(this));
        sparseArrayCompat.put(178, new TitleBodyButtonDA(this));
        sparseArrayCompat.put(179, new Header360DA(this));
        GenericServiceDrivenAdapter genericServiceDrivenAdapter6 = this.contentAdapter;
        if (genericServiceDrivenAdapter6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
        } else {
            genericServiceDrivenAdapter = genericServiceDrivenAdapter6;
        }
        genericServiceDrivenAdapter.registerDelegates(sparseArrayCompat);
    }

    private final void setUpAccessibilityAfterScreenState() {
        RecyclerView recyclerView = this.sectionsContent;
        if (recyclerView != null) {
            recyclerView.postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.sdui.view.Template42PageFragment$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    Template42PageFragment.setUpAccessibilityAfterScreenState$lambda$1(this.f$0);
                }
            }, 250L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpAccessibilityAfterScreenState$lambda$1(Template42PageFragment template42PageFragment) {
        if (template42PageFragment.isStackPresentation) {
            return;
        }
        RecyclerView recyclerView = template42PageFragment.sectionsContent;
        if ((recyclerView != null ? recyclerView.getChildAt(0) : null) != null) {
            RecyclerView recyclerView2 = template42PageFragment.sectionsContent;
            template42PageFragment.focusOnViewForAccessibility(recyclerView2 != null ? recyclerView2.getChildAt(0) : null, 0L);
        }
    }

    private final void initCloseButton() {
        AppBarLayout appBarLayout;
        String string;
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString(ARG_PRESENTATION, "")) != null) {
            str = string;
        }
        TextView textView = this.whiteCloseButton;
        if (textView != null) {
            textView.setVisibility(Intrinsics.areEqual("stack", str) ? 0 : 8);
        }
        TextView textView2 = this.whiteCloseButton;
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.sdui.view.Template42PageFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Template42PageFragment.initCloseButton$lambda$2(this.f$0, view);
                }
            });
        }
        TextView textView3 = this.whiteCloseButton;
        if (textView3 != null) {
            ViewUtils.sendPostDelayAccessibilityForFocus(textView3, 250);
        }
        TextView textView4 = this.whiteCloseButton;
        if (textView4 == null || textView4.getVisibility() != 0 || (appBarLayout = this.appBarLayout) == null) {
            return;
        }
        appBarLayout.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: com.go.disney.disneycruise.sdui.view.Template42PageFragment$$ExternalSyntheticLambda1
            public final void onOffsetChanged(AppBarLayout appBarLayout2, int i) {
                Template42PageFragment.initCloseButton$lambda$3(this.f$0, appBarLayout2, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initCloseButton$lambda$2(Template42PageFragment template42PageFragment, View view) {
        template42PageFragment.trackDismiss(template42PageFragment.dismissAnalytics);
        FragmentActivity activity = template42PageFragment.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initCloseButton$lambda$3(Template42PageFragment template42PageFragment, AppBarLayout appBarLayout, int i) {
        int[] iArr = new int[2];
        RecyclerView recyclerView = template42PageFragment.sectionsContent;
        if (recyclerView != null) {
            recyclerView.getLocationOnScreen(iArr);
        }
        int[] iArr2 = new int[2];
        TextView textView = template42PageFragment.whiteCloseButton;
        if (textView != null) {
            textView.getLocationOnScreen(iArr2);
        }
        int i2 = iArr[1];
        int i3 = iArr2[1];
        TextView textView2 = template42PageFragment.whiteCloseButton;
        Intrinsics.checkNotNull(textView2);
        if (i2 <= i3 + textView2.getHeight() + 10) {
            TextView textView3 = template42PageFragment.whiteCloseButton;
            if (textView3 != null) {
                textView3.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView4 = template42PageFragment.whiteCloseButton;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
    }

    private final void handleRecyclerViewEvents() {
        RecyclerView recyclerView = this.sectionsContent;
        if (recyclerView != null) {
            recyclerView.addOnItemTouchListener(new RecyclerView.OnItemTouchListener() { // from class: com.go.disney.disneycruise.sdui.view.Template42PageFragment.handleRecyclerViewEvents.1
                public void onRequestDisallowInterceptTouchEvent(boolean disallowIntercept) {
                }

                public void onTouchEvent(RecyclerView rv, MotionEvent e) {
                    Intrinsics.checkNotNullParameter(rv, "rv");
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                public boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
                    Intrinsics.checkNotNullParameter(rv, "rv");
                    Intrinsics.checkNotNullParameter(e, "e");
                    return !Template42PageFragment.this.canScrollVertically;
                }
            });
        }
    }

    private final void setupLoadingTemplate() {
        ConstraintLayout constraintLayout = this.videoHeader;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        TextView textView = this.whiteCloseButton;
        if (textView != null) {
            textView.setVisibility(0);
        }
        RecyclerView recyclerView = this.sectionsContent;
        if (recyclerView != null) {
            Context context = getContext();
            recyclerView.setBackground(context != null ? context.getDrawable(R$drawable.half_stack_background) : null);
        }
    }

    private final void setUpHeader(Template header) {
        if (header != null) {
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(header.getClass());
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Template210.class))) {
                ConstraintLayout constraintLayout = this.videoHeader;
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(8);
                }
                ConstraintLayout constraintLayout2 = this.header360;
                if (constraintLayout2 != null) {
                    constraintLayout2.setVisibility(8);
                }
                ConstraintLayout constraintLayout3 = this.pageHeader;
                if (constraintLayout3 != null) {
                    constraintLayout3.setVisibility(0);
                }
                setupHeaderLottieHeader((Template210) header);
                return;
            }
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Template422.class))) {
                ConstraintLayout constraintLayout4 = this.videoHeader;
                if (constraintLayout4 != null) {
                    constraintLayout4.setVisibility(0);
                }
                ConstraintLayout constraintLayout5 = this.pageHeader;
                if (constraintLayout5 != null) {
                    constraintLayout5.setVisibility(8);
                }
                ConstraintLayout constraintLayout6 = this.header360;
                if (constraintLayout6 != null) {
                    constraintLayout6.setVisibility(8);
                }
                setupVideoHeader((Template422) header);
                return;
            }
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Template425.class))) {
                ConstraintLayout constraintLayout7 = this.videoHeader;
                if (constraintLayout7 != null) {
                    constraintLayout7.setVisibility(8);
                }
                ConstraintLayout constraintLayout8 = this.pageHeader;
                if (constraintLayout8 != null) {
                    constraintLayout8.setVisibility(8);
                }
                ConstraintLayout constraintLayout9 = this.header360;
                if (constraintLayout9 != null) {
                    constraintLayout9.setVisibility(0);
                }
                setup360Header((Template425) header);
            }
        }
    }

    private final void setupHeaderLottieHeader(Template210 currentHeader) {
        CommonLottieView commonLottieView;
        Media media = currentHeader.getMedia();
        if (media != null && media.getMediaPath() != null) {
            RecyclerViewType rm = GenericSectionsMapperUtilsKt.toRM(currentHeader);
            if (rm != null && (commonLottieView = this.pageHeader) != null) {
                commonLottieView.render(rm);
            }
            TextView textView = this.whiteCloseButton;
            if (textView == null || textView.getVisibility() != 0) {
                focusOnViewForAccessibility(this.appBarLayout, 250L);
            }
        }
        ConstraintLayout constraintLayout = this.pageHeader;
        if (constraintLayout != null) {
            Media media2 = currentHeader.getMedia();
            constraintLayout.setContentDescription(media2 != null ? media2.getAccessibilityDescription() : null);
        }
    }

    private final void setupVideoHeader(Template422 currentHeader) {
        ConstraintLayout constraintLayout;
        Media media = currentHeader.getMedia();
        if (media != null && media.getMediaPath() != null) {
            RecyclerViewType rm = GenericSectionsMapperUtilsKt.toRM(currentHeader);
            VideoHeader videoHeader = this.videoHeader;
            if (videoHeader != null) {
                Intrinsics.checkNotNull(rm, "null cannot be cast to non-null type com.go.disney.disneycruise.common.adapter.VideoHeaderRM");
                videoHeader.render((VideoHeaderRM) rm);
            }
            TextView textView = this.whiteCloseButton;
            if (textView == null || textView.getVisibility() != 0) {
                focusOnViewForAccessibility(this.appBarLayout, 250L);
            }
        }
        ConstraintLayout constraintLayout2 = this.videoHeader;
        if (constraintLayout2 != null) {
            Media media2 = currentHeader.getMedia();
            constraintLayout2.setContentDescription(media2 != null ? media2.getAccessibilityDescription() : null);
        }
        final Template414 action = currentHeader.getAction();
        if (action == null || (constraintLayout = this.videoHeader) == null) {
            return;
        }
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.sdui.view.Template42PageFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Template42PageFragment.setupVideoHeader$lambda$9$lambda$8(this.f$0, action, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupVideoHeader$lambda$9$lambda$8(Template42PageFragment template42PageFragment, Template414 template414, View view) {
        template42PageFragment.onClickEvent(1114, GenericSectionsMapperUtilsKt.buildActionEvent(template414));
    }

    private final void setup360Header(Template425 currentHeader) {
        ConstraintLayout constraintLayout;
        Media media = currentHeader.getMedia();
        if (media != null && media.getMediaPath() != null) {
            RecyclerViewType rm = GenericSectionsMapperUtilsKt.toRM(currentHeader);
            Header360 header360 = this.header360;
            if (header360 != null) {
                Intrinsics.checkNotNull(rm, "null cannot be cast to non-null type com.go.disney.disneycruise.common.adapter.Header360RM");
                header360.render((Header360RM) rm);
            }
            TextView textView = this.whiteCloseButton;
            if (textView == null || textView.getVisibility() != 0) {
                focusOnViewForAccessibility(this.appBarLayout, 250L);
            }
        }
        ConstraintLayout constraintLayout2 = this.header360;
        if (constraintLayout2 != null) {
            Media media2 = currentHeader.getMedia();
            constraintLayout2.setContentDescription(media2 != null ? media2.getAccessibilityDescription() : null);
        }
        final Template414 action = currentHeader.getAction();
        if (action == null || (constraintLayout = this.header360) == null) {
            return;
        }
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.sdui.view.Template42PageFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Template42PageFragment.setup360Header$lambda$13$lambda$12(this.f$0, action, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup360Header$lambda$13$lambda$12(Template42PageFragment template42PageFragment, Template414 template414, View view) {
        template42PageFragment.onClickEvent(1117, GenericSectionsMapperUtilsKt.buildActionEvent(template414));
    }

    private final void setupRecyclerView() {
        RecyclerView recyclerView = this.sectionsContent;
        if (recyclerView != null) {
            final Context contextRequireContext = requireContext();
            recyclerView.setLayoutManager(new LinearLayoutManager(contextRequireContext) { // from class: com.go.disney.disneycruise.sdui.view.Template42PageFragment$setupRecyclerView$1$1
                public boolean canScrollVertically() {
                    return this.this$0.canScrollVertically;
                }
            });
            RecyclerView.Adapter adapter = this.contentAdapter;
            if (adapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
                adapter = null;
            }
            recyclerView.setAdapter(adapter);
        }
    }

    /* JADX INFO: compiled from: Template42PageFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/sdui/view/Template42PageFragment$Theme;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "DEFAULT", "GREY_BACKGROUND", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public enum Theme {
        DEFAULT("default"),
        GREY_BACKGROUND("greyBackground");

        private final String value;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        Theme(String str) {
            this.value = str;
        }

        public final String getValue() {
            return this.value;
        }

        /* JADX INFO: compiled from: Template42PageFragment.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/sdui/view/Template42PageFragment$Theme$Companion;", "", "<init>", "()V", "getTheme", "Lcom/go/disney/disneycruise/sdui/view/Template42PageFragment$Theme;", "value", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @SourceDebugExtension({"SMAP\nTemplate42PageFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Template42PageFragment.kt\ncom/go/disney/disneycruise/sdui/view/Template42PageFragment$Theme$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,418:1\n1310#2,2:419\n*S KotlinDebug\n*F\n+ 1 Template42PageFragment.kt\ncom/go/disney/disneycruise/sdui/view/Template42PageFragment$Theme$Companion\n*L\n408#1:419,2\n*E\n"})
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Theme getTheme(String value) {
                for (Theme theme : Theme.values()) {
                    if (Intrinsics.areEqual(theme.getValue(), value)) {
                        return theme;
                    }
                }
                return null;
            }
        }
    }
}
