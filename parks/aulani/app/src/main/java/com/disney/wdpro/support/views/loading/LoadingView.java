package com.disney.wdpro.support.views.loading;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.TextViewCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.util.ViewUtil;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: LoadingView.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 .2\u00020\u0001:\u0002./B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ.\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013J$\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013J0\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0007J;\u0010\u001e\u001a\u00020\u00142\u0012\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020!0 \"\u00020!2\b\b\u0002\u0010\"\u001a\u00020#2\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\u0002\u0010%J\u0006\u0010&\u001a\u00020\u0014J\u0006\u0010'\u001a\u00020\u0014J\u000e\u0010(\u001a\u00020\u00142\u0006\u0010)\u001a\u00020*J\b\u0010+\u001a\u00020\u0014H\u0002J\u0010\u0010,\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\fH\u0002J\u000e\u0010-\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018R(\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/disney/wdpro/support/views/loading/LoadingView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", AppMeasurementSdk.ConditionalUserProperty.VALUE, "Lcom/disney/wdpro/support/views/loading/LoadingView$ContentState;", "contentState", "getContentState", "()Lcom/disney/wdpro/support/views/loading/LoadingView$ContentState;", "setContentState", "(Lcom/disney/wdpro/support/views/loading/LoadingView$ContentState;)V", "dataLoader", "Lkotlin/Function0;", "", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "viewConfiguration", "Lcom/disney/wdpro/support/views/loading/LoadingViewConfiguration;", "configure", "liveConfigurations", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", ErrorBannerFragment.WITH_RETRY, "", "fadeInContentView", "contentViews", "", "Landroid/view/View;", "animationDuration", "", "contentViewDisplayed", "([Landroid/view/View;JLkotlin/jvm/functions/Function0;)V", "hideTitle", "loadData", "setTitle", "title", "", "startCountdownForTimeout", "updateDisplay", "updateViewConfiguration", "Companion", "ContentState", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class LoadingView extends ConstraintLayout {
    public static final String DEFAULT_LOADING_ICON = "lottie_loader";
    public static final int DEFAULT_TIMEOUT = 5;
    public static final float ERROR_ICON_OPACITY = 0.6f;
    public Map<Integer, View> _$_findViewCache;
    private ContentState contentState;
    private Function0<Unit> dataLoader;
    private LifecycleOwner lifecycleOwner;
    private LoadingViewConfiguration viewConfiguration;

    /* JADX INFO: compiled from: LoadingView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/support/views/loading/LoadingView$ContentState;", "", "(Ljava/lang/String;I)V", "LOADING", "LOADED", "ERROR", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum ContentState {
        LOADING,
        LOADED,
        ERROR
    }

    /* JADX INFO: compiled from: LoadingView.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ContentState.values().length];
            try {
                iArr[ContentState.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ContentState.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        ConstraintLayout.inflate(context, R.layout.loading_view, (ViewGroup) this);
        ((TextView) _$_findCachedViewById(R.id.error_icon)).setAlpha(0.6f);
        TextViewCompat.setLineHeight((TextView) _$_findCachedViewById(R.id.message), getResources().getDimensionPixelSize(R.dimen.loading_fragment_text_height));
        TextViewCompat.setLineHeight((TextView) _$_findCachedViewById(R.id.try_again_button), getResources().getDimensionPixelSize(R.dimen.loading_fragment_text_height));
        ((TextView) _$_findCachedViewById(R.id.try_again_button)).setVisibility(8);
    }

    public final ContentState getContentState() {
        return this.contentState;
    }

    public final void setContentState(ContentState contentState) {
        if (contentState != null) {
            updateDisplay(contentState);
        }
        this.contentState = contentState;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoadingView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ void configure$default(LoadingView loadingView, LifecycleOwner lifecycleOwner, LoadingViewConfiguration loadingViewConfiguration, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        loadingView.configure(lifecycleOwner, loadingViewConfiguration, z, (Function0<Unit>) function0);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use the configure() method with no withRetry parameter")
    public final void configure(LifecycleOwner lifecycleOwner, LoadingViewConfiguration viewConfiguration, boolean withRetry, Function0<Unit> dataLoader) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewConfiguration, "viewConfiguration");
        Intrinsics.checkNotNullParameter(dataLoader, "dataLoader");
        this.viewConfiguration = LoadingViewConfiguration.copy$default(viewConfiguration, 0, null, null, null, null, null, null, null, null, withRetry, 511, null);
        configure(lifecycleOwner, viewConfiguration, dataLoader);
    }

    public final void configure(LifecycleOwner lifecycleOwner, LoadingViewConfiguration viewConfiguration, Function0<Unit> dataLoader) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewConfiguration, "viewConfiguration");
        Intrinsics.checkNotNullParameter(dataLoader, "dataLoader");
        this.lifecycleOwner = lifecycleOwner;
        this.viewConfiguration = viewConfiguration;
        this.dataLoader = dataLoader;
        ((TextView) _$_findCachedViewById(R.id.try_again_button)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.views.loading.LoadingView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoadingView.configure$lambda$1(this.f$0, view);
            }
        });
        int iComputeEffectiveColor = ViewUtil.computeEffectiveColor(getContext(), viewConfiguration.getContentColor(), R.color.loading_screen_default_content_color);
        _$_findCachedViewById(R.id.container).setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ViewUtil.computeEffectiveColor(getContext(), viewConfiguration.getGradientColor1(), R.color.loading_screen_default_top_gradient_color), ViewUtil.computeEffectiveColor(getContext(), viewConfiguration.getGradientColor2(), R.color.loading_screen_default_bottom_gradient_color)}));
        LottieAnimationView lottieAnimationView_$_findCachedViewById = _$_findCachedViewById(R.id.spinner);
        StringBuilder sb = new StringBuilder();
        String loadingIcon = viewConfiguration.getLoadingIcon();
        if (loadingIcon == null) {
            loadingIcon = DEFAULT_LOADING_ICON;
        }
        lottieAnimationView_$_findCachedViewById.setAnimation(sb.append(loadingIcon).append(".json").toString());
        ((TextView) _$_findCachedViewById(R.id.message)).setTextColor(iComputeEffectiveColor);
        ((TextView) _$_findCachedViewById(R.id.error_icon)).setText(ViewUtil.peptasiaIconFromHex(getContext(), viewConfiguration.getErrorIcon(), R.string.icon_alert));
        ((TextView) _$_findCachedViewById(R.id.error_icon)).setTextColor(iComputeEffectiveColor);
        String retryText = viewConfiguration.getRetryText();
        if (retryText == null) {
            retryText = getContext().getString(R.string.loading_screen_default_retry_message);
            Intrinsics.checkNotNullExpressionValue(retryText, "context.getString(R.stri…en_default_retry_message)");
        }
        SpannableString spannableString = new SpannableString(retryText);
        spannableString.setSpan(new UnderlineSpan(), 0, retryText.length(), 0);
        ((TextView) _$_findCachedViewById(R.id.try_again_button)).setText(spannableString);
        ((TextView) _$_findCachedViewById(R.id.try_again_button)).setTextColor(iComputeEffectiveColor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configure$lambda$1(LoadingView loadingView, View view) {
        Intrinsics.checkNotNullParameter(loadingView, "this$0");
        loadingView.loadData();
    }

    public static /* synthetic */ void configure$default(LoadingView loadingView, LifecycleOwner lifecycleOwner, LiveConfigurations liveConfigurations, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        loadingView.configure(lifecycleOwner, liveConfigurations, z, (Function0<Unit>) function0);
    }

    public final void configure(LifecycleOwner lifecycleOwner, LiveConfigurations liveConfigurations, boolean withRetry, Function0<Unit> dataLoader) {
        int timeout;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(dataLoader, "dataLoader");
        ExperienceInfo.LoadingScreenModel.LoadingScreenConfig loadingScreenConfig = liveConfigurations.getLoadingScreenConfig();
        ExperienceInfo.LoadingScreenModel.LoadingScreenStrings loadingScreenStrings = liveConfigurations.getLoadingScreenStrings();
        if (loadingScreenConfig == null || (timeout = loadingScreenConfig.getTimeout()) == null) {
            timeout = 5;
        }
        configure(lifecycleOwner, new LoadingViewConfiguration(timeout.intValue(), loadingScreenConfig != null ? loadingScreenConfig.getErrorIcon() : null, loadingScreenConfig != null ? loadingScreenConfig.getContentColor() : null, loadingScreenConfig != null ? loadingScreenConfig.getGradientColor1() : null, loadingScreenConfig != null ? loadingScreenConfig.getGradientColor2() : null, loadingScreenStrings != null ? loadingScreenStrings.getLoadingText() : null, DEFAULT_LOADING_ICON, loadingScreenStrings != null ? loadingScreenStrings.getErrorText() : null, loadingScreenStrings != null ? loadingScreenStrings.getRetryText() : null, false, 512, null), withRetry, dataLoader);
    }

    public final void hideTitle() {
        ((SnowballHeader) _$_findCachedViewById(R.id.header)).setVisibility(8);
    }

    public final void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        SnowballHeader snowballHeader = (SnowballHeader) _$_findCachedViewById(R.id.header);
        ((SnowballHeader) _$_findCachedViewById(R.id.header)).setHeaderTitle(title);
        snowballHeader.setVisibility(0);
    }

    public final void loadData() {
        setContentState(ContentState.LOADING);
        setVisibility(0);
        Function0<Unit> function0 = this.dataLoader;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataLoader");
            function0 = null;
        }
        function0.invoke();
        startCountdownForTimeout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void fadeInContentView$default(LoadingView loadingView, View[] viewArr, long j, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 500;
        }
        if ((i & 4) != 0) {
            function0 = null;
        }
        loadingView.fadeInContentView(viewArr, j, function0);
    }

    public final void fadeInContentView(View[] contentViews, long animationDuration, final Function0<Unit> contentViewDisplayed) {
        Intrinsics.checkNotNullParameter(contentViews, "contentViews");
        if (this.contentState == ContentState.LOADING) {
            setContentState(ContentState.LOADED);
            ArrayList arrayList = new ArrayList();
            for (View view : contentViews) {
                view.setAlpha(0.0f);
                view.setVisibility(0);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, view.getAlpha(), 1.0f);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(view, View.ALPHA, view.alpha, 1.0f)");
                arrayList.add(objectAnimatorOfFloat);
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<LoadingView, Float>) View.ALPHA, getAlpha(), 0.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(this, View.ALPHA, this.alpha, 0.0f)");
            arrayList.add(objectAnimatorOfFloat2);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            animatorSet.setDuration(animationDuration);
            animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.views.loading.LoadingView$fadeInContentView$animatorSet$1$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> function0 = contentViewDisplayed;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    this.setVisibility(8);
                }
            });
            animatorSet.start();
        }
    }

    public final void updateViewConfiguration(LoadingViewConfiguration viewConfiguration) {
        Intrinsics.checkNotNullParameter(viewConfiguration, "viewConfiguration");
        this.viewConfiguration = viewConfiguration;
    }

    private final void updateDisplay(ContentState contentState) {
        int i = WhenMappings.$EnumSwitchMapping$0[contentState.ordinal()];
        LoadingViewConfiguration loadingViewConfiguration = null;
        if (i == 1) {
            _$_findCachedViewById(R.id.spinner).setVisibility(0);
            ((TextView) _$_findCachedViewById(R.id.error_icon)).setVisibility(8);
            TextView textView = (TextView) _$_findCachedViewById(R.id.message);
            LoadingViewConfiguration loadingViewConfiguration2 = this.viewConfiguration;
            if (loadingViewConfiguration2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewConfiguration");
            } else {
                loadingViewConfiguration = loadingViewConfiguration2;
            }
            String loadingText = loadingViewConfiguration.getLoadingText();
            if (loadingText == null) {
                loadingText = getContext().getString(R.string.loading_screen_default_loading_message);
            }
            textView.setText(loadingText);
            ((TextView) _$_findCachedViewById(R.id.try_again_button)).setVisibility(8);
            return;
        }
        if (i != 2) {
            return;
        }
        _$_findCachedViewById(R.id.spinner).setVisibility(8);
        ((TextView) _$_findCachedViewById(R.id.error_icon)).setVisibility(0);
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.message);
        LoadingViewConfiguration loadingViewConfiguration3 = this.viewConfiguration;
        if (loadingViewConfiguration3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewConfiguration");
            loadingViewConfiguration3 = null;
        }
        String errorText = loadingViewConfiguration3.getErrorText();
        if (errorText == null) {
            errorText = getContext().getString(R.string.loading_screen_default_error_message);
        }
        textView2.setText(errorText);
        TextView textView3 = (TextView) _$_findCachedViewById(R.id.try_again_button);
        LoadingViewConfiguration loadingViewConfiguration4 = this.viewConfiguration;
        if (loadingViewConfiguration4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewConfiguration");
        } else {
            loadingViewConfiguration = loadingViewConfiguration4;
        }
        textView3.setVisibility(loadingViewConfiguration.getWithRetry() ? 0 : 8);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.views.loading.LoadingView$startCountdownForTimeout$1, reason: invalid class name */
    /* JADX INFO: compiled from: LoadingView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.support.views.loading.LoadingView$startCountdownForTimeout$1", f = "LoadingView.kt", i = {}, l = {233}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LoadingView.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LoadingViewConfiguration loadingViewConfiguration = LoadingView.this.viewConfiguration;
                if (loadingViewConfiguration == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewConfiguration");
                    loadingViewConfiguration = null;
                }
                this.label = 1;
                if (DelayKt.delay(((long) loadingViewConfiguration.getTimeout()) * 1000, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (LoadingView.this.getContentState() == ContentState.LOADING) {
                LoadingView.this.setContentState(ContentState.ERROR);
            }
            return Unit.INSTANCE;
        }
    }

    private final void startCountdownForTimeout() {
        LifecycleOwner lifecycleOwner = this.lifecycleOwner;
        if (lifecycleOwner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
            lifecycleOwner = null;
        }
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }
}
