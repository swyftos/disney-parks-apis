package com.disney.wdpro.photopasslib.vpw;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 R2\u00020\u00012\u00020\u0002:\u0001RB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u0004J\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001f\u0010 J+\u0010%\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b%\u0010&J!\u0010'\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b'\u0010(J'\u0010+\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\bH\u0016¢\u0006\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082D¢\u0006\u0006\n\u0004\b.\u0010/R-\u00106\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u000201008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0014\u00107\u001a\u00020-8\u0002X\u0082D¢\u0006\u0006\n\u0004\b7\u0010/R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010?\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010B\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\"\u0010E\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010L\u001a\u00020K8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010Q¨\u0006S"}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoDetailFragment;", "Landroidx/fragment/app/l;", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoDetailAdapter$PhotoDetailAdapterActions;", "<init>", "()V", "", "position", "", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallMedia;", "items", "", "setupRecyclerView", "(ILjava/util/List;)V", "dismissScreen", "Landroid/view/View;", "view", "setDetailStyleHeader", "(Landroid/view/View;)V", "Lcom/airbnb/lottie/LottieAnimationView;", "mickeyHand", "showLottieAnimation", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "itemCheckedCount", "attractionPreviewWallMedia", "updateSelection", "(IILcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallMedia;)V", "", "TRACK_STATE_PHOTO_PASS_INDIVIDUAL_PHOTO", "Ljava/lang/String;", "Lkotlin/Triple;", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;", "photoDetailData$delegate", "Lkotlin/Lazy;", "getPhotoDetailData", "()Lkotlin/Triple;", "photoDetailData", "MICKEY_HAND_KEY", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoDetailAdapter;", "photoDetailAdapter", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoDetailAdapter;", "Landroidx/recyclerview/widget/RecyclerView;", "photoDetailRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPhotoSelectorActions;", "photoSelectorDetailActions", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPhotoSelectorActions;", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorViewModel;", "photoSelectorViewModel", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorViewModel;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "setAnalyticsHelper", "(Lcom/disney/wdpro/analytics/k;)V", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nAttractionPreviewWallPhotoDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AttractionPreviewWallPhotoDetailFragment.kt\ncom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoDetailFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,199:1\n1#2:200\n*E\n"})
public final class AttractionPreviewWallPhotoDetailFragment extends androidx.fragment.app.l implements AttractionPreviewWallPhotoDetailAdapter.PhotoDetailAdapterActions, TraceFieldInterface {
    public Trace _nr_trace;

    @Inject
    public com.disney.wdpro.analytics.k analyticsHelper;
    private AttractionPreviewWallPhotoDetailAdapter photoDetailAdapter;
    private RecyclerView photoDetailRecyclerView;
    private AttractionPhotoSelectorActions photoSelectorDetailActions;
    private AttractionPreviewWallPhotoSelectorViewModel photoSelectorViewModel;

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private final String TRACK_STATE_PHOTO_PASS_INDIVIDUAL_PHOTO = "content/photopass/index/individualphoto";

    /* JADX INFO: renamed from: photoDetailData$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy photoDetailData = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.vpw.n
        public final Object invoke() {
            return AttractionPreviewWallPhotoDetailFragment.photoDetailData_delegate$lambda$0(this.a);
        }
    });

    @NotNull
    private final String MICKEY_HAND_KEY = "MICKEY_HAND_ANIMATION";

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoDetailFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoDetailFragment;", "params", "Landroid/os/Bundle;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAttractionPreviewWallPhotoDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AttractionPreviewWallPhotoDetailFragment.kt\ncom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoDetailFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,199:1\n1#2:200\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AttractionPreviewWallPhotoDetailFragment newInstance(@NotNull Bundle params) {
            Intrinsics.checkNotNullParameter(params, "params");
            AttractionPreviewWallPhotoDetailFragment attractionPreviewWallPhotoDetailFragment = new AttractionPreviewWallPhotoDetailFragment();
            attractionPreviewWallPhotoDetailFragment.setArguments(params);
            return attractionPreviewWallPhotoDetailFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismissScreen() {
        dismissAllowingStateLoss();
    }

    private final Triple<Integer, Integer, AttractionPreviewWall> getPhotoDetailData() {
        return (Triple) this.photoDetailData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(LottieAnimationView lottieAnimationView, AttractionPreviewWallPhotoDetailFragment attractionPreviewWallPhotoDetailFragment, int i, List list) {
        lottieAnimationView.setVisibility(8);
        attractionPreviewWallPhotoDetailFragment.setupRecyclerView(i, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Triple photoDetailData_delegate$lambda$0(AttractionPreviewWallPhotoDetailFragment attractionPreviewWallPhotoDetailFragment) {
        Bundle arguments = attractionPreviewWallPhotoDetailFragment.getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(PhotoPassExtensionsUtils.KEY_ATTRACTION_PREVIEW_WALL_DATA) : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type kotlin.Triple<kotlin.Int, kotlin.Int, com.disney.wdpro.photopasslib.vpw.AttractionPreviewWall>");
        return (Triple) serializable;
    }

    private final void setDetailStyleHeader(View view) {
        View viewFindViewById = view.findViewById(R.id.icon_header_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        getAnalyticsHelper().l(new com.disney.wdpro.analytics.m.a(AnalyticsTrackActions.TRACK_PHOTO_PASS_EXIT_ACTION).c("link.category", AnalyticsTrackActions.PHOTO_PASS_INDIVIDUAL_PHOTO).d());
        imageView.setImageDrawable(l4.h.f(imageView.getResources(), R.drawable.close_dismiss_white_x, (Resources.Theme) null));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.vpw.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.dismissScreen();
            }
        });
        View viewFindViewById2 = view.findViewById(R.id.attraction_preview_wall_photo_selector_header_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        textView.setTextColor(l4.h.d(textView.getResources(), R.color.pp_black_opacity_85_percent, (Resources.Theme) null));
        textView.setImportantForAccessibility(2);
        Toolbar toolbarFindViewById = view.findViewById(R.id.attraction_preview_wall__photo_selector_toolbar);
        Intrinsics.checkNotNullExpressionValue(toolbarFindViewById, "findViewById(...)");
        toolbarFindViewById.setBackgroundColor(l4.h.d(getResources(), R.color.pp_black_opacity_85_percent, (Resources.Theme) null));
    }

    private final void setupRecyclerView(int position, List<AttractionPreviewWallMedia> items) {
        androidx.recyclerview.widget.v vVar = new androidx.recyclerview.widget.v();
        RecyclerView recyclerView = this.photoDetailRecyclerView;
        AttractionPreviewWallPhotoDetailAdapter attractionPreviewWallPhotoDetailAdapter = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoDetailRecyclerView");
            recyclerView = null;
        }
        vVar.attachToRecyclerView(recyclerView);
        RecyclerView recyclerView2 = this.photoDetailRecyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoDetailRecyclerView");
            recyclerView2 = null;
        }
        AttractionPreviewWallPhotoDetailAdapter attractionPreviewWallPhotoDetailAdapter2 = this.photoDetailAdapter;
        if (attractionPreviewWallPhotoDetailAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoDetailAdapter");
        } else {
            attractionPreviewWallPhotoDetailAdapter = attractionPreviewWallPhotoDetailAdapter2;
        }
        recyclerView2.setAdapter(attractionPreviewWallPhotoDetailAdapter);
        recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext(), 0, false));
        recyclerView2.scrollToPosition(position);
        recyclerView2.setItemViewCacheSize(items.size());
    }

    private final void showLottieAnimation(LottieAnimationView mickeyHand) {
        mickeyHand.setVisibility(0);
        mickeyHand.u();
    }

    @NotNull
    public final com.disney.wdpro.analytics.k getAnalyticsHelper() {
        com.disney.wdpro.analytics.k kVar = this.analyticsHelper;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
        return null;
    }

    @NotNull
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.photoSelectorDetailActions = (AttractionPhotoSelectorActions) context;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("AttractionPreviewWallPhotoDetailFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "AttractionPreviewWallPhotoDetailFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "AttractionPreviewWallPhotoDetailFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        androidx.fragment.app.r activity = getActivity();
        Object applicationContext = activity != null ? activity.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) applicationContext).getPhotoPassComponent().inject(this);
        androidx.fragment.app.r activity2 = getActivity();
        if (activity2 != null) {
            this.photoSelectorViewModel = (AttractionPreviewWallPhotoSelectorViewModel) v1.f(activity2, getViewModelFactory()).a(AttractionPreviewWallPhotoSelectorViewModel.class);
        }
        TraceMachine.exitMethod();
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        AlertDialog alertDialogShow = new AlertDialog.Builder(getActivity(), R.style.PreviewWallDetailViewDialog).show();
        Window window = alertDialogShow.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 17;
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
        }
        Intrinsics.checkNotNull(alertDialogShow);
        return alertDialogShow;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "AttractionPreviewWallPhotoDetailFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "AttractionPreviewWallPhotoDetailFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.attraction_preview_wall_photo_detail_fragment, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        TraceMachine.exitMethod();
        return viewInflate;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        com.disney.wdpro.analytics.m.a aVar = new com.disney.wdpro.analytics.m.a(AnalyticsTrackActions.PHOTOPASS_GALLERY);
        aVar.c(AnalyticsTrackActions.PHOTO_PASS_SCREEN_VARIANT, ((AttractionPreviewWall) getPhotoDetailData().getThird()).getAttraction());
        aVar.c("entity.type", AnalyticsTrackActions.PHOTO_PASS_INDEX_LINK_CATEGORY);
        getAnalyticsHelper().d(this.TRACK_STATE_PHOTO_PASS_INDIVIDUAL_PHOTO, AttractionPreviewWallPhotoDetailFragment.class.getSimpleName(), aVar.d().b());
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.recycler_attraction_photo_detail);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.photoDetailRecyclerView = recyclerViewFindViewById;
        View viewFindViewById = view.findViewById(R.id.lottie_animation_view_mickey_hand);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        final LottieAnimationView lottieAnimationView = (LottieAnimationView) viewFindViewById;
        setDetailStyleHeader(view);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.photoDetailAdapter = new AttractionPreviewWallPhotoDetailAdapter(context, this);
        final int iIntValue = ((Number) getPhotoDetailData().getFirst()).intValue();
        int iIntValue2 = ((Number) getPhotoDetailData().getSecond()).intValue();
        final List<AttractionPreviewWallMedia> attractionPreviewWallMedia = ((AttractionPreviewWall) getPhotoDetailData().getThird()).getAttractionPreviewWallMedia();
        AttractionPreviewWallPhotoDetailAdapter attractionPreviewWallPhotoDetailAdapter = this.photoDetailAdapter;
        if (attractionPreviewWallPhotoDetailAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoDetailAdapter");
            attractionPreviewWallPhotoDetailAdapter = null;
        }
        attractionPreviewWallPhotoDetailAdapter.setPhotoAdapterData(iIntValue2, attractionPreviewWallMedia);
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(getContext());
        if (defaultSharedPreferences.getBoolean(this.MICKEY_HAND_KEY, false)) {
            setupRecyclerView(iIntValue, attractionPreviewWallMedia);
            return;
        }
        showLottieAnimation(lottieAnimationView);
        defaultSharedPreferences.edit().putBoolean(this.MICKEY_HAND_KEY, true).apply();
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.wdpro.photopasslib.vpw.m
            @Override // java.lang.Runnable
            public final void run() {
                AttractionPreviewWallPhotoDetailFragment.onViewCreated$lambda$1(lottieAnimationView, this, iIntValue, attractionPreviewWallMedia);
            }
        }, 5000L);
    }

    public final void setAnalyticsHelper(@NotNull com.disney.wdpro.analytics.k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.analyticsHelper = kVar;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    @Override // com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallPhotoDetailAdapter.PhotoDetailAdapterActions
    public void updateSelection(int position, int itemCheckedCount, @NotNull AttractionPreviewWallMedia attractionPreviewWallMedia) {
        Intrinsics.checkNotNullParameter(attractionPreviewWallMedia, "attractionPreviewWallMedia");
        AttractionPreviewWallPhotoSelectorViewModel attractionPreviewWallPhotoSelectorViewModel = this.photoSelectorViewModel;
        if (attractionPreviewWallPhotoSelectorViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoSelectorViewModel");
            attractionPreviewWallPhotoSelectorViewModel = null;
        }
        attractionPreviewWallPhotoSelectorViewModel.getGuestPhotoSelectionsLiveData().setValue(new Triple(Integer.valueOf(position), Integer.valueOf(itemCheckedCount), attractionPreviewWallMedia));
    }
}
