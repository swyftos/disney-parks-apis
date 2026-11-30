package com.disney.wdpro.tangram_ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.support.util.DensityUtils;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.TrackingData;
import com.disney.wdpro.tangram.manager.TangramTrackManager;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram_ui.second_floor.SecondFloorCompositeCell;
import com.google.gson.JsonElement;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0015\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 g2\u00020\u00012\u00020\u0002:\u0002ghB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010<\u001a\u000202H\u0014J\b\u0010=\u001a\u000202H\u0002J0\u0010>\u001a\u0002022\u0006\u0010?\u001a\u00020\u001c2\u0006\u0010@\u001a\u00020\b2\u0006\u0010A\u001a\u00020\b2\u0006\u0010B\u001a\u00020\b2\u0006\u0010C\u001a\u00020\bH\u0014J\u0012\u0010D\u001a\u0002022\b\b\u0002\u0010E\u001a\u00020\u001cH\u0002J(\u0010F\u001a\u00020\u001c2\u0006\u0010G\u001a\u00020\u000e2\u0006\u0010H\u001a\u00020\u000e2\u0006\u0010I\u001a\u00020\b2\u0006\u0010J\u001a\u00020\bH\u0016J(\u0010K\u001a\u0002022\u0006\u0010G\u001a\u00020\u000e2\u0006\u0010H\u001a\u00020\u000e2\u0006\u0010I\u001a\u00020\b2\u0006\u0010J\u001a\u00020\bH\u0016J0\u0010L\u001a\u0002022\u0006\u0010H\u001a\u00020\u000e2\u0006\u0010M\u001a\u00020\b2\u0006\u0010N\u001a\u00020\b2\u0006\u0010O\u001a\u00020P2\u0006\u0010J\u001a\u00020\bH\u0016J@\u0010Q\u001a\u0002022\u0006\u0010H\u001a\u00020\u000e2\u0006\u0010R\u001a\u00020\b2\u0006\u0010S\u001a\u00020\b2\u0006\u0010T\u001a\u00020\b2\u0006\u0010U\u001a\u00020\b2\u0006\u0010J\u001a\u00020\b2\u0006\u0010O\u001a\u00020PH\u0016J\u0018\u0010V\u001a\u0002022\u0006\u0010H\u001a\u00020\u000e2\u0006\u0010J\u001a\u00020\bH\u0016J8\u0010Q\u001a\u0002022\u0006\u0010H\u001a\u00020\u000e2\u0006\u0010R\u001a\u00020\b2\u0006\u0010S\u001a\u00020\b2\u0006\u0010T\u001a\u00020\b2\u0006\u0010U\u001a\u00020\b2\u0006\u0010J\u001a\u00020\bH\u0016J\b\u0010W\u001a\u000202H\u0002J\"\u0010X\u001a\u0002022\u0006\u0010H\u001a\u00020\u001a2\u0010\b\u0002\u0010Y\u001a\n\u0012\u0004\u0012\u000202\u0018\u000101H\u0002J\b\u0010Z\u001a\u000202H\u0002J\u0018\u0010[\u001a\u00020/2\u0006\u0010\\\u001a\u00020\u001a2\u0006\u0010]\u001a\u00020\u001aH\u0002J\u0018\u0010^\u001a\u0002022\u0006\u0010\\\u001a\u00020\u001a2\u0006\u0010]\u001a\u00020\u001aH\u0002J\u0006\u0010_\u001a\u000202J\b\u0010`\u001a\u00020\u001cH\u0002J\u0006\u0010a\u001a\u000202J\u0016\u0010b\u001a\u0002022\u0006\u0010:\u001a\u00020;2\u0006\u0010c\u001a\u00020dJ\u0006\u0010e\u001a\u000202J\u0006\u0010f\u001a\u000202R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u00100\u001a\n\u0012\u0004\u0012\u000202\u0018\u000101X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00107\u001a\n\u0012\u0004\u0012\u000202\u0018\u000101X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00104\"\u0004\b9\u00106R\u0010\u0010:\u001a\u0004\u0018\u00010;X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006i"}, d2 = {"Lcom/disney/wdpro/tangram_ui/SecondFloorRefreshLayout;", "Landroid/widget/FrameLayout;", "Landroidx/core/view/NestedScrollingParent3;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "parentHelper", "Landroidx/core/view/NestedScrollingParentHelper;", "headerView", "Landroid/view/View;", "contentView", "secondFloorContainer", "ivBgMagic", "Landroid/widget/ImageView;", "ivMagicPull", "loadingContainer", "lottieView", "Lcom/airbnb/lottie/LottieAnimationView;", "tvStatus", "Landroid/widget/TextView;", "currentOffset", "", "isRefreshing", "", "isSecondFloorOpen", "currentAnimator", "Landroid/animation/ValueAnimator;", "isBeingDragged", "isLightTheme", "isAutoDragged", "autoCloseTime", "pageName", "", "moduleName", "screenType", "tangramTrackManager", "Lcom/disney/wdpro/tangram/manager/TangramTrackManager;", "pendingSecondFloorPreview", "isSecondFloorPreviewing", "autoCloseRunnable", "Ljava/lang/Runnable;", "lastPullState", "Lcom/disney/wdpro/tangram_ui/SecondFloorRefreshLayout$PullState;", "onRefreshListener", "Lkotlin/Function0;", "", "getOnRefreshListener", "()Lkotlin/jvm/functions/Function0;", "setOnRefreshListener", "(Lkotlin/jvm/functions/Function0;)V", "onSecondFloorListener", "getOnSecondFloorListener", "setOnSecondFloorListener", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "onFinishInflate", "loadResources", "onLayout", "changed", "left", UIProperty.top, "right", UIProperty.bottom, "updateHeaderState", "fromLayout", "onStartNestedScroll", "child", "target", "axes", "type", "onNestedScrollAccepted", "onNestedPreScroll", "dx", "dy", "consumed", "", "onNestedScroll", "dxConsumed", "dyConsumed", "dxUnconsumed", "dyUnconsumed", "onStopNestedScroll", "onRelease", "animateOffsetTo", "onEnd", "vibrateOnce", "getCurrentState", "releaseToRefreshHeight", "secondFloorTriggerHeight", "showTextViewStatus", "finishRefresh", "isSecondFloorReady", "openSecondFloorPreview", "setBaseData", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "changeLoadViewVisible", "resetToStart", "Companion", "PullState", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SecondFloorRefreshLayout extends FrameLayout implements NestedScrollingParent3 {
    public static final String NOT_FIRST_LOAD_HOME_PAGE = "not_first_load_home_page";
    private final Runnable autoCloseRunnable;
    private int autoCloseTime;
    private BaseData baseData;
    private View contentView;
    private ValueAnimator currentAnimator;
    private float currentOffset;
    private View headerView;
    private boolean isAutoDragged;
    private boolean isBeingDragged;
    private boolean isLightTheme;
    private boolean isRefreshing;
    private boolean isSecondFloorOpen;
    private boolean isSecondFloorPreviewing;
    private ImageView ivBgMagic;
    private ImageView ivMagicPull;
    private PullState lastPullState;
    private View loadingContainer;
    private LottieAnimationView lottieView;
    private String moduleName;
    private Function0 onRefreshListener;
    private Function0 onSecondFloorListener;
    private String pageName;
    private final NestedScrollingParentHelper parentHelper;
    private boolean pendingSecondFloorPreview;
    private String screenType;
    private View secondFloorContainer;
    private TangramTrackManager tangramTrackManager;
    private TextView tvStatus;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/tangram_ui/SecondFloorRefreshLayout$PullState;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "RELEASE_TO_REFRESH", "SECOND_FLOOR", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private enum PullState {
        IDLE,
        RELEASE_TO_REFRESH,
        SECOND_FLOOR;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SecondFloorRefreshLayout(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SecondFloorRefreshLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecondFloorRefreshLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.parentHelper = new NestedScrollingParentHelper(this);
        this.autoCloseTime = 3;
        this.autoCloseRunnable = new Runnable() { // from class: com.disney.wdpro.tangram_ui.SecondFloorRefreshLayout$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                SecondFloorRefreshLayout.autoCloseRunnable$lambda$0(this.f$0);
            }
        };
        this.lastPullState = PullState.IDLE;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.layout_refresh_header, (ViewGroup) this, false);
        this.headerView = viewInflate;
        View view = null;
        if (viewInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
            viewInflate = null;
        }
        addView(viewInflate);
        View view2 = this.headerView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
            view2 = null;
        }
        this.secondFloorContainer = view2.findViewById(R.id.second_floor_container);
        View view3 = this.headerView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
            view3 = null;
        }
        this.ivBgMagic = (ImageView) view3.findViewById(R.id.load_magic_bg_image_view);
        View view4 = this.headerView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
            view4 = null;
        }
        this.ivMagicPull = (ImageView) view4.findViewById(R.id.load_magic_pull_image_view);
        View view5 = this.headerView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
            view5 = null;
        }
        this.loadingContainer = view5.findViewById(R.id.loading_container);
        View view6 = this.headerView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
            view6 = null;
        }
        this.lottieView = (LottieAnimationView) view6.findViewById(R.id.load_lottie_view);
        View view7 = this.headerView;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        } else {
            view = view7;
        }
        this.tvStatus = (TextView) view.findViewById(R.id.load_status_text_view);
    }

    public /* synthetic */ SecondFloorRefreshLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void animateOffsetTo(float target, final Function0 onEnd) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.currentOffset, target);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.tangram_ui.SecondFloorRefreshLayout$$ExternalSyntheticLambda6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SecondFloorRefreshLayout.animateOffsetTo$lambda$4(this.f$0, valueAnimator);
            }
        });
        if (onEnd != null) {
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.tangram_ui.SecondFloorRefreshLayout.animateOffsetTo.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    onEnd.mo3339invoke();
                }
            });
        }
        valueAnimatorOfFloat.start();
    }

    static /* synthetic */ void animateOffsetTo$default(SecondFloorRefreshLayout secondFloorRefreshLayout, float f, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        secondFloorRefreshLayout.animateOffsetTo(f, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateOffsetTo$lambda$4(SecondFloorRefreshLayout secondFloorRefreshLayout, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        secondFloorRefreshLayout.currentOffset = ((Float) animatedValue).floatValue();
        updateHeaderState$default(secondFloorRefreshLayout, false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void autoCloseRunnable$lambda$0(SecondFloorRefreshLayout secondFloorRefreshLayout) {
        secondFloorRefreshLayout.isAutoDragged = false;
        secondFloorRefreshLayout.resetToStart();
    }

    private final PullState getCurrentState(float releaseToRefreshHeight, float secondFloorTriggerHeight) {
        float f = this.currentOffset;
        if (f < releaseToRefreshHeight) {
            return PullState.IDLE;
        }
        return f < secondFloorTriggerHeight ? PullState.RELEASE_TO_REFRESH : PullState.SECOND_FLOOR;
    }

    private final boolean isSecondFloorReady() {
        return this.tangramTrackManager != null;
    }

    private final void loadResources() {
        String image;
        TextView textView = null;
        try {
            ImageView imageView = this.ivMagicPull;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivMagicPull");
                imageView = null;
            }
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = (int) (getHeight() * 0.21f);
            ImageView imageView2 = this.ivMagicPull;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivMagicPull");
                imageView2 = null;
            }
            imageView2.setLayoutParams(layoutParams);
            BaseData baseData = this.baseData;
            if (baseData != null && (image = baseData.getImage()) != null) {
                if (StringsKt.endsWith$default(image, ".gif", false, 2, (Object) null)) {
                    RequestBuilder requestBuilderDiskCacheStrategy = Glide.with(this).asGif().load(image).diskCacheStrategy(DiskCacheStrategy.RESOURCE);
                    ImageView imageView3 = this.ivMagicPull;
                    if (imageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ivMagicPull");
                        imageView3 = null;
                    }
                    Intrinsics.checkNotNull(requestBuilderDiskCacheStrategy.into(imageView3));
                } else {
                    RequestBuilder requestBuilderDiskCacheStrategy2 = Glide.with(this).load(image).diskCacheStrategy(DiskCacheStrategy.RESOURCE);
                    ImageView imageView4 = this.ivMagicPull;
                    if (imageView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ivMagicPull");
                        imageView4 = null;
                    }
                    Intrinsics.checkNotNull(requestBuilderDiskCacheStrategy2.into(imageView4));
                }
            }
            RequestManager requestManagerWith = Glide.with(this);
            BaseData baseData2 = this.baseData;
            RequestBuilder requestBuilderDiskCacheStrategy3 = requestManagerWith.load(baseData2 != null ? baseData2.getBackground() : null).diskCacheStrategy(DiskCacheStrategy.RESOURCE);
            ImageView imageView5 = this.ivBgMagic;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivBgMagic");
                imageView5 = null;
            }
            requestBuilderDiskCacheStrategy3.into(imageView5);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (this.isLightTheme) {
            LottieAnimationView lottieAnimationView = this.lottieView;
            if (lottieAnimationView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieView");
                lottieAnimationView = null;
            }
            lottieAnimationView.setAnimation(com.disney.wdpro.support.R.raw.lottie_refresh);
            TextView textView2 = this.tvStatus;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
            } else {
                textView = textView2;
            }
            textView.setTextColor(getResources().getColor(com.disney.wdpro.support.R.color.shdr_mulan_gray_eighty));
            return;
        }
        LottieAnimationView lottieAnimationView2 = this.lottieView;
        if (lottieAnimationView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieView");
            lottieAnimationView2 = null;
        }
        lottieAnimationView2.setAnimation(R.raw.lottie_refresh_home_page);
        TextView textView3 = this.tvStatus;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
        } else {
            textView = textView3;
        }
        textView.setTextColor(getResources().getColor(com.disney.wdpro.support.R.color.shdr_mulan_gray_two));
    }

    private final void onRelease() {
        TangramTrackManager tangramTrackManager;
        TangramTrackManager tangramTrackManager2;
        float height = getHeight();
        float f = 0.15f * height;
        float f2 = 0.21f * height;
        float f3 = this.currentOffset;
        LottieAnimationView lottieAnimationView = null;
        View view = null;
        if (f3 >= f2) {
            TangramTrackManager tangramTrackManager3 = this.tangramTrackManager;
            if (tangramTrackManager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tangramTrackManager");
                tangramTrackManager3 = null;
            }
            tangramTrackManager3.trackWithSecondFlowModuleClick(this.screenType, this.pageName, this.moduleName, this.isAutoDragged);
            View view2 = this.loadingContainer;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingContainer");
            } else {
                view = view2;
            }
            view.setVisibility(4);
            animateOffsetTo(height, new Function0() { // from class: com.disney.wdpro.tangram_ui.SecondFloorRefreshLayout$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: invoke */
                public final Object mo3339invoke() {
                    return SecondFloorRefreshLayout.onRelease$lambda$2(this.f$0);
                }
            });
        } else if (f3 >= f) {
            TangramTrackManager tangramTrackManager4 = this.tangramTrackManager;
            if (tangramTrackManager4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tangramTrackManager");
                tangramTrackManager2 = null;
            } else {
                tangramTrackManager2 = tangramTrackManager4;
            }
            tangramTrackManager2.trackWithSecondFlowRefreshStatus(this.screenType, this.pageName, this.moduleName, !this.isBeingDragged, true);
            this.isRefreshing = true;
            TextView textView = this.tvStatus;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
                textView = null;
            }
            textView.setText(getContext().getString(com.disney.wdpro.support.R.string.ptr_refreshing));
            LottieAnimationView lottieAnimationView2 = this.lottieView;
            if (lottieAnimationView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieView");
                lottieAnimationView2 = null;
            }
            lottieAnimationView2.setRepeatCount(-1);
            LottieAnimationView lottieAnimationView3 = this.lottieView;
            if (lottieAnimationView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieView");
            } else {
                lottieAnimationView = lottieAnimationView3;
            }
            lottieAnimationView.playAnimation();
            animateOffsetTo(f, new Function0() { // from class: com.disney.wdpro.tangram_ui.SecondFloorRefreshLayout$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: invoke */
                public final Object mo3339invoke() {
                    return SecondFloorRefreshLayout.onRelease$lambda$3(this.f$0);
                }
            });
        } else {
            TangramTrackManager tangramTrackManager5 = this.tangramTrackManager;
            if (tangramTrackManager5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tangramTrackManager");
                tangramTrackManager = null;
            } else {
                tangramTrackManager = tangramTrackManager5;
            }
            tangramTrackManager.trackWithSecondFlowRefreshStatus(this.screenType, this.pageName, this.moduleName, !this.isBeingDragged, false);
            this.isRefreshing = false;
            LottieAnimationView lottieAnimationView4 = this.lottieView;
            if (lottieAnimationView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieView");
                lottieAnimationView4 = null;
            }
            lottieAnimationView4.cancelAnimation();
            animateOffsetTo$default(this, 0.0f, null, 2, null);
        }
        this.isAutoDragged = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onRelease$lambda$2(SecondFloorRefreshLayout secondFloorRefreshLayout) {
        secondFloorRefreshLayout.isSecondFloorOpen = true;
        Function0 function0 = secondFloorRefreshLayout.onSecondFloorListener;
        if (function0 != null) {
            function0.mo3339invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onRelease$lambda$3(SecondFloorRefreshLayout secondFloorRefreshLayout) {
        Function0 function0 = secondFloorRefreshLayout.onRefreshListener;
        if (function0 != null) {
            function0.mo3339invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openSecondFloorPreview$lambda$6(final SecondFloorRefreshLayout secondFloorRefreshLayout) {
        float height = secondFloorRefreshLayout.getHeight();
        if (height > 0.0f) {
            secondFloorRefreshLayout.isSecondFloorPreviewing = true;
            secondFloorRefreshLayout.animateOffsetTo(height * 0.21f, new Function0() { // from class: com.disney.wdpro.tangram_ui.SecondFloorRefreshLayout$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: invoke */
                public final Object mo3339invoke() {
                    return SecondFloorRefreshLayout.openSecondFloorPreview$lambda$6$lambda$5(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openSecondFloorPreview$lambda$6$lambda$5(SecondFloorRefreshLayout secondFloorRefreshLayout) {
        secondFloorRefreshLayout.isSecondFloorPreviewing = false;
        if (!secondFloorRefreshLayout.isBeingDragged) {
            secondFloorRefreshLayout.isAutoDragged = true;
            TangramTrackManager tangramTrackManager = secondFloorRefreshLayout.tangramTrackManager;
            if (tangramTrackManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tangramTrackManager");
                tangramTrackManager = null;
            }
            tangramTrackManager.trackWithSecondFlowRefreshStatus(secondFloorRefreshLayout.screenType, secondFloorRefreshLayout.pageName, secondFloorRefreshLayout.moduleName, !secondFloorRefreshLayout.isBeingDragged, true);
            secondFloorRefreshLayout.postDelayed(secondFloorRefreshLayout.autoCloseRunnable, ((long) secondFloorRefreshLayout.autoCloseTime) * 1000);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit resetToStart$lambda$9(SecondFloorRefreshLayout secondFloorRefreshLayout) {
        secondFloorRefreshLayout.isSecondFloorOpen = false;
        return Unit.INSTANCE;
    }

    private final void showTextViewStatus(float releaseToRefreshHeight, float secondFloorTriggerHeight) {
        float f = this.currentOffset;
        TextView textView = null;
        if (f < releaseToRefreshHeight) {
            TextView textView2 = this.tvStatus;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
            } else {
                textView = textView2;
            }
            textView.setText(getContext().getString(com.disney.wdpro.support.R.string.ptr_pull_down_to_refresh));
            return;
        }
        if (f >= secondFloorTriggerHeight) {
            TextView textView3 = this.tvStatus;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
                textView3 = null;
            }
            BaseData baseData = this.baseData;
            textView3.setText(baseData != null ? baseData.getText() : null);
            return;
        }
        TextView textView4 = this.tvStatus;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
            textView4 = null;
        }
        String string = getContext().getString(com.disney.wdpro.support.R.string.ptr_release_to_refresh);
        BaseData baseData2 = this.baseData;
        textView4.setText(string + " " + (baseData2 != null ? baseData2.getTitle() : null));
    }

    private final void updateHeaderState(boolean fromLayout) {
        float height = getHeight();
        if (height == 0.0f) {
            return;
        }
        View view = this.headerView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
            view = null;
        }
        view.setTranslationY((-height) + this.currentOffset);
        View view3 = this.contentView;
        if (view3 != null) {
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentView");
                view3 = null;
            }
            view3.setTranslationY(this.currentOffset);
        }
        View view4 = this.loadingContainer;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingContainer");
            view4 = null;
        }
        float height2 = height - view4.getHeight();
        DensityUtils densityUtils = DensityUtils.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        float fDipToPx = height2 - densityUtils.dipToPx(context, 12.0f);
        View view5 = this.loadingContainer;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingContainer");
        } else {
            view2 = view5;
        }
        view2.setY(fDipToPx);
        if (fromLayout) {
            return;
        }
        float f = 0.15f * height;
        float f2 = height * 0.21f;
        if (this.isRefreshing || this.isSecondFloorOpen) {
            return;
        }
        PullState currentState = getCurrentState(f, f2);
        if (currentState != this.lastPullState) {
            if (currentState == PullState.RELEASE_TO_REFRESH || currentState == PullState.SECOND_FLOOR) {
                vibrateOnce();
            }
            this.lastPullState = currentState;
        }
        showTextViewStatus(f, f2);
    }

    static /* synthetic */ void updateHeaderState$default(SecondFloorRefreshLayout secondFloorRefreshLayout, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        secondFloorRefreshLayout.updateHeaderState(z);
    }

    private final void vibrateOnce() {
        Vibrator defaultVibrator;
        if (Build.VERSION.SDK_INT >= 31) {
            Object systemService = getContext().getSystemService("vibrator_manager");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.VibratorManager");
            defaultVibrator = SecondFloorRefreshLayout$$ExternalSyntheticApiModelOutline0.m(systemService).getDefaultVibrator();
        } else {
            Object systemService2 = getContext().getSystemService("vibrator");
            Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.os.Vibrator");
            defaultVibrator = (Vibrator) systemService2;
        }
        Intrinsics.checkNotNull(defaultVibrator);
        defaultVibrator.vibrate(VibrationEffect.createOneShot(300L, -1));
    }

    public final void changeLoadViewVisible() {
        View view = this.loadingContainer;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingContainer");
            view = null;
        }
        view.setVisibility(0);
    }

    public final void finishRefresh() {
        this.isRefreshing = false;
        LottieAnimationView lottieAnimationView = this.lottieView;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieView");
            lottieAnimationView = null;
        }
        lottieAnimationView.cancelAnimation();
        LottieAnimationView lottieAnimationView2 = this.lottieView;
        if (lottieAnimationView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieView");
            lottieAnimationView2 = null;
        }
        lottieAnimationView2.setProgress(0.0f);
        if (this.isSecondFloorPreviewing || this.isAutoDragged || this.isSecondFloorOpen) {
            return;
        }
        this.isSecondFloorOpen = false;
        animateOffsetTo$default(this, 0.0f, null, 2, null);
    }

    public final Function0 getOnRefreshListener() {
        return this.onRefreshListener;
    }

    public final Function0 getOnSecondFloorListener() {
        return this.onSecondFloorListener;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() > 1) {
            View childAt = getChildAt(1);
            this.contentView = childAt;
            View view = null;
            if (childAt == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentView");
                childAt = null;
            }
            if (childAt instanceof RecyclerView) {
                View view2 = this.contentView;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentView");
                } else {
                    view = view2;
                }
                ((RecyclerView) view).addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.disney.wdpro.tangram_ui.SecondFloorRefreshLayout.onFinishInflate.1
                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                        super.onScrollStateChanged(recyclerView, newState);
                        if (newState == 1 && SecondFloorRefreshLayout.this.isRefreshing) {
                            SecondFloorRefreshLayout.this.isRefreshing = false;
                            LottieAnimationView lottieAnimationView = SecondFloorRefreshLayout.this.lottieView;
                            if (lottieAnimationView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("lottieView");
                                lottieAnimationView = null;
                            }
                            lottieAnimationView.cancelAnimation();
                            LottieAnimationView lottieAnimationView2 = SecondFloorRefreshLayout.this.lottieView;
                            if (lottieAnimationView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("lottieView");
                                lottieAnimationView2 = null;
                            }
                            lottieAnimationView2.setProgress(0.0f);
                            SecondFloorRefreshLayout.updateHeaderState$default(SecondFloorRefreshLayout.this, false, 1, null);
                        }
                    }
                });
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        updateHeaderState(true);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedPreScroll(View target, int dx, int dy, int[] consumed, int type) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (dy > 0) {
            float f = this.currentOffset;
            if (f > 0.0f) {
                float f2 = dy;
                if (f >= f2) {
                    this.currentOffset = f - f2;
                    consumed[1] = dy;
                } else {
                    consumed[1] = (int) f;
                    this.currentOffset = 0.0f;
                }
                updateHeaderState$default(this, false, 1, null);
            }
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScroll(View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int type) {
        Intrinsics.checkNotNullParameter(target, "target");
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public void onNestedScroll(View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int type, int[] consumed) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (type != 0 || dyUnconsumed >= 0 || this.isSecondFloorOpen) {
            return;
        }
        float f = (-dyUnconsumed) * 0.5f;
        float height = getHeight() * 0.8f;
        float f2 = this.currentOffset;
        if (f2 + f <= height) {
            this.currentOffset = f2 + f;
        } else {
            this.currentOffset = height;
        }
        consumed[1] = dyUnconsumed;
        updateHeaderState$default(this, false, 1, null);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScrollAccepted(View child, View target, int axes, int type) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        this.parentHelper.onNestedScrollAccepted(child, target, axes, type);
        ValueAnimator valueAnimator = this.currentAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        removeCallbacks(this.autoCloseRunnable);
        if (type == 0) {
            this.isBeingDragged = true;
        }
        if (this.isRefreshing) {
            this.isRefreshing = false;
            LottieAnimationView lottieAnimationView = this.lottieView;
            if (lottieAnimationView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieView");
                lottieAnimationView = null;
            }
            lottieAnimationView.cancelAnimation();
            LottieAnimationView lottieAnimationView2 = this.lottieView;
            if (lottieAnimationView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieView");
                lottieAnimationView2 = null;
            }
            lottieAnimationView2.setProgress(0.0f);
            updateHeaderState$default(this, false, 1, null);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public boolean onStartNestedScroll(View child, View target, int axes, int type) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        return (axes & 2) != 0;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onStopNestedScroll(View target, int type) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.parentHelper.onStopNestedScroll(target, type);
        if (type == 0) {
            onRelease();
        }
    }

    public final void openSecondFloorPreview() {
        if (isSecondFloorReady()) {
            post(new Runnable() { // from class: com.disney.wdpro.tangram_ui.SecondFloorRefreshLayout$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    SecondFloorRefreshLayout.openSecondFloorPreview$lambda$6(this.f$0);
                }
            });
        } else {
            this.pendingSecondFloorPreview = true;
        }
    }

    public final void resetToStart() {
        animateOffsetTo(0.0f, new Function0() { // from class: com.disney.wdpro.tangram_ui.SecondFloorRefreshLayout$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return SecondFloorRefreshLayout.resetToStart$lambda$9(this.f$0);
            }
        });
    }

    public final void setBaseData(BaseData baseData, AnalyticsHelper analyticsHelper) {
        String modeSelection;
        Integer getTimeInterval;
        TrackingData.TrackingContext properties;
        Map<String, String> view;
        TrackingData.TrackingContext properties2;
        Map<String, String> view2;
        TrackingData.TrackingContext properties3;
        Map<String, String> view3;
        Intrinsics.checkNotNullParameter(baseData, "baseData");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.tangramTrackManager = new TangramTrackManager(analyticsHelper);
        this.baseData = baseData;
        TrackingData trackingData = baseData.getTrackingData();
        this.pageName = (trackingData == null || (properties3 = trackingData.getProperties()) == null || (view3 = properties3.getView()) == null) ? null : view3.get("page_name");
        TrackingData trackingData2 = baseData.getTrackingData();
        this.moduleName = (trackingData2 == null || (properties2 = trackingData2.getProperties()) == null || (view2 = properties2.getView()) == null) ? null : view2.get(FinderAnalyticsConstants.FINDER_DETAIL_MODULE_NAME);
        TrackingData trackingData3 = baseData.getTrackingData();
        this.screenType = (trackingData3 == null || (properties = trackingData3.getProperties()) == null || (view = properties.getView()) == null) ? null : view.get("screen_type");
        JsonElement customDataJsonElement = baseData.getCustomDataJsonElement();
        SecondFloorCompositeCell.CustomSecondFlowData customSecondFlowData = (SecondFloorCompositeCell.CustomSecondFlowData) (customDataJsonElement != null ? TangramUtils.gson.fromJson(customDataJsonElement.toString(), SecondFloorCompositeCell.CustomSecondFlowData.class) : null);
        if (customSecondFlowData != null && (getTimeInterval = customSecondFlowData.getGetTimeInterval()) != null) {
            this.autoCloseTime = getTimeInterval.intValue();
        }
        if (customSecondFlowData != null && (modeSelection = customSecondFlowData.getModeSelection()) != null) {
            this.isLightTheme = StringsKt.equals(modeSelection, "Light", true);
        }
        loadResources();
        if (this.pendingSecondFloorPreview) {
            this.pendingSecondFloorPreview = false;
            openSecondFloorPreview();
        }
    }

    public final void setOnRefreshListener(Function0 function0) {
        this.onRefreshListener = function0;
    }

    public final void setOnSecondFloorListener(Function0 function0) {
        this.onSecondFloorListener = function0;
    }
}
