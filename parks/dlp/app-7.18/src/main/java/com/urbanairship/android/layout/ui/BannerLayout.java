package com.urbanairship.android.layout.ui;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.WindowCompat;
import androidx.lifecycle.ViewModelProvider;
import com.urbanairship.Predicate;
import com.urbanairship.UALog;
import com.urbanairship.android.layout.BannerPresentation;
import com.urbanairship.android.layout.BasePresentation;
import com.urbanairship.android.layout.ModelFactoryException;
import com.urbanairship.android.layout.R;
import com.urbanairship.android.layout.ThomasListenerInterface;
import com.urbanairship.android.layout.display.DisplayArgs;
import com.urbanairship.android.layout.environment.DefaultViewEnvironment;
import com.urbanairship.android.layout.environment.ExternalReporter;
import com.urbanairship.android.layout.environment.LayoutEvent;
import com.urbanairship.android.layout.environment.ModelEnvironment;
import com.urbanairship.android.layout.environment.Reporter;
import com.urbanairship.android.layout.environment.ThomasActionRunner;
import com.urbanairship.android.layout.event.ReportingEvent;
import com.urbanairship.android.layout.info.LayoutInfo;
import com.urbanairship.android.layout.property.BannerPlacement;
import com.urbanairship.android.layout.property.Position;
import com.urbanairship.android.layout.property.VerticalPosition;
import com.urbanairship.android.layout.reporting.DisplayTimer;
import com.urbanairship.android.layout.reporting.LayoutData;
import com.urbanairship.android.layout.util.Factory;
import com.urbanairship.android.layout.util.ImageCache;
import com.urbanairship.app.ActivityListener;
import com.urbanairship.app.ActivityMonitor;
import com.urbanairship.app.SimpleActivityListener;
import com.urbanairship.util.ManifestUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 ?2\u00020\u0001:\u0001?B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001a\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020*2\b\b\u0002\u0010+\u001a\u00020*J\u0006\u0010,\u001a\u00020(J\u0010\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u000fH\u0002J\u0012\u00100\u001a\u0004\u0018\u0001012\u0006\u0010/\u001a\u00020\u000fH\u0002J\u0016\u00102\u001a\u0002032\f\u00104\u001a\b\u0012\u0004\u0012\u00020605H\u0002J\u0010\u00107\u001a\u00020(2\u0006\u0010/\u001a\u00020\u000fH\u0003J\u0010\u00108\u001a\u00020(2\u0006\u0010/\u001a\u00020\u000fH\u0003J\u0010\u00109\u001a\u00020(2\u0006\u0010/\u001a\u00020\u000fH\u0003J\b\u0010:\u001a\u00020(H\u0003J\u0012\u0010;\u001a\u00020(2\b\b\u0002\u0010<\u001a\u00020=H\u0002J\u0016\u0010>\u001a\u0002032\f\u00104\u001a\b\u0012\u0004\u0012\u00020605H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010$\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/urbanairship/android/layout/ui/BannerLayout;", "", "context", "Landroid/content/Context;", "args", "Lcom/urbanairship/android/layout/display/DisplayArgs;", "(Landroid/content/Context;Lcom/urbanairship/android/layout/display/DisplayArgs;)V", "actionRunner", "Lcom/urbanairship/android/layout/environment/ThomasActionRunner;", "activityListener", "Lcom/urbanairship/app/ActivityListener;", "activityMonitor", "Lcom/urbanairship/app/ActivityMonitor;", "activityPredicate", "Lcom/urbanairship/Predicate;", "Landroid/app/Activity;", "bannerScope", "Lkotlinx/coroutines/CoroutineScope;", "currentView", "Ljava/lang/ref/WeakReference;", "Lcom/urbanairship/android/layout/ui/ThomasBannerView;", "displayTimer", "Lcom/urbanairship/android/layout/reporting/DisplayTimer;", "externalListener", "Lcom/urbanairship/android/layout/ThomasListenerInterface;", "imageCache", "Lcom/urbanairship/android/layout/util/ImageCache;", "lastActivity", "payload", "Lcom/urbanairship/android/layout/info/LayoutInfo;", "reporter", "Lcom/urbanairship/android/layout/environment/Reporter;", "viewJob", "Lkotlinx/coroutines/CompletableJob;", "viewModelKey", "", "webViewClientFactory", "Lcom/urbanairship/android/layout/util/Factory;", "Lcom/urbanairship/webkit/AirshipWebViewClient;", "dismiss", "", "animate", "", "isInternal", "display", "getContainerId", "", "activity", "getContainerView", "Landroid/view/ViewGroup;", "observeLayoutEvents", "Lkotlinx/coroutines/Job;", "events", "Lkotlinx/coroutines/flow/Flow;", "Lcom/urbanairship/android/layout/environment/LayoutEvent;", "onActivityPaused", "onActivityResumed", "onActivityStopped", "onDisplayFinished", "reportDismissFromOutside", "state", "Lcom/urbanairship/android/layout/reporting/LayoutData;", "reportStateChange", "Companion", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BannerLayout {

    @NotNull
    public static final String BANNER_CONTAINER_ID = "com.urbanairship.iam.banner.BANNER_CONTAINER_ID";
    private static final Map cachedContainerIds = new HashMap();
    private final ThomasActionRunner actionRunner;
    private final ActivityListener activityListener;
    private final ActivityMonitor activityMonitor;
    private final Predicate activityPredicate;
    private final CoroutineScope bannerScope;
    private final Context context;
    private WeakReference currentView;
    private final DisplayTimer displayTimer;
    private final ThomasListenerInterface externalListener;
    private final ImageCache imageCache;
    private WeakReference lastActivity;
    private final LayoutInfo payload;
    private final Reporter reporter;
    private final CompletableJob viewJob;
    private final String viewModelKey;
    private final Factory webViewClientFactory;

    public BannerLayout(@NotNull Context context, @NotNull DisplayArgs args) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(args, "args");
        this.context = context;
        CoroutineContext coroutineContextSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.viewJob = coroutineContextSupervisorJob$default;
        this.bannerScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate().plus(coroutineContextSupervisorJob$default));
        ActivityMonitor inAppActivityMonitor = args.getInAppActivityMonitor();
        this.activityMonitor = inAppActivityMonitor;
        this.webViewClientFactory = args.getWebViewClientFactory();
        this.imageCache = args.getImageCache();
        this.payload = args.getPayload();
        ThomasListenerInterface listener = args.getListener();
        this.externalListener = listener;
        this.viewModelKey = String.valueOf(args.hashCode());
        this.reporter = new ExternalReporter(listener);
        this.actionRunner = args.getActionRunner();
        Predicate predicate = new Predicate() { // from class: com.urbanairship.android.layout.ui.BannerLayout$$ExternalSyntheticLambda0
            public final boolean apply(Object obj) {
                return BannerLayout.activityPredicate$lambda$0(this.f$0, (Activity) obj);
            }
        };
        this.activityPredicate = predicate;
        this.displayTimer = new DisplayTimer(inAppActivityMonitor, predicate, 0L);
        SimpleActivityListener simpleActivityListener = new SimpleActivityListener() { // from class: com.urbanairship.android.layout.ui.BannerLayout$activityListener$1
            @Override // com.urbanairship.app.SimpleActivityListener, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (this.this$0.activityPredicate.apply(activity)) {
                    this.this$0.onActivityStopped(activity);
                }
            }

            @Override // com.urbanairship.app.SimpleActivityListener, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (this.this$0.activityPredicate.apply(activity)) {
                    this.this$0.onActivityResumed(activity);
                }
            }

            @Override // com.urbanairship.app.SimpleActivityListener, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (this.this$0.activityPredicate.apply(activity)) {
                    this.this$0.onActivityPaused(activity);
                }
            }
        };
        this.activityListener = simpleActivityListener;
        inAppActivityMonitor.addActivityListener(simpleActivityListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean activityPredicate$lambda$0(BannerLayout this$0, Activity activity) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            if (this$0.getContainerView(activity) != null) {
                return true;
            }
            UALog.e("BannerAdapter - Unable to display in-app message. No view group found.", new Object[0]);
            return false;
        } catch (Exception e) {
            UALog.e("Failed to find container view.", new Object[]{e});
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [android.view.View, com.urbanairship.android.layout.ui.ThomasBannerView, java.lang.Object] */
    public final void display() {
        Activity activity = (Activity) CollectionsKt.firstOrNull(this.activityMonitor.getResumedActivities(this.activityPredicate));
        if (activity == null) {
            return;
        }
        BasePresentation presentation = this.payload.getPresentation();
        BannerPresentation bannerPresentation = presentation instanceof BannerPresentation ? (BannerPresentation) presentation : null;
        if (bannerPresentation == null) {
            return;
        }
        BannerPlacement resolvedPlacement = bannerPresentation.getResolvedPlacement(this.context);
        Intrinsics.checkNotNullExpressionValue(resolvedPlacement, "getResolvedPlacement(...)");
        if (resolvedPlacement.getIgnoreSafeArea()) {
            WindowCompat.setDecorFitsSystemWindows(activity.getWindow(), false);
        }
        DefaultViewEnvironment defaultViewEnvironment = new DefaultViewEnvironment(activity, this.activityMonitor, this.webViewClientFactory, this.imageCache, resolvedPlacement.getIgnoreSafeArea());
        ViewGroup containerView = getContainerView(activity);
        if (containerView == 0) {
            return;
        }
        LayoutViewModel layoutViewModel = (LayoutViewModel) new ViewModelProvider(BannerViewModelStoreOwner.INSTANCE).get(this.viewModelKey, LayoutViewModel.class);
        try {
            ModelEnvironment orCreateEnvironment$default = LayoutViewModel.getOrCreateEnvironment$default(layoutViewModel, this.reporter, this.displayTimer, this.actionRunner, null, 8, null);
            final ?? thomasBannerView = new ThomasBannerView(this.context, LayoutViewModel.getOrCreateModel$default(layoutViewModel, this.payload.getView(), orCreateEnvironment$default, null, 4, null), bannerPresentation, defaultViewEnvironment);
            thomasBannerView.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
            WeakReference weakReference = this.lastActivity;
            if ((weakReference != null ? (Activity) weakReference.get() : null) != activity) {
                VerticalPosition verticalPosition = VerticalPosition.BOTTOM;
                Position position = resolvedPlacement.getPosition();
                if (verticalPosition == (position != null ? position.getVertical() : null)) {
                    thomasBannerView.setAnimations(R.animator.ua_layout_slide_in_bottom, R.animator.ua_layout_slide_out_bottom);
                } else {
                    thomasBannerView.setAnimations(R.animator.ua_layout_slide_in_top, R.animator.ua_layout_slide_out_top);
                }
            }
            observeLayoutEvents(orCreateEnvironment$default.getLayoutEvents());
            reportStateChange(orCreateEnvironment$default.getLayoutEvents());
            thomasBannerView.setListener(new ThomasBannerView.Listener() { // from class: com.urbanairship.android.layout.ui.BannerLayout.display.1
                @Override // com.urbanairship.android.layout.ui.ThomasBannerView.Listener
                public void onTimedOut() {
                    BannerLayout.this.onDisplayFinished();
                }

                @Override // com.urbanairship.android.layout.ui.ThomasBannerView.Listener
                public void onDismissed() {
                    BannerLayout.reportDismissFromOutside$default(BannerLayout.this, null, 1, null);
                    BannerLayout.this.onDisplayFinished();
                }

                @Override // com.urbanairship.android.layout.ui.ThomasBannerView.Listener
                public void onDragStateChanged(int state) {
                    if (state != 0) {
                        if (state != 1) {
                            return;
                        }
                        thomasBannerView.getDisplayTimer().stop();
                    } else if (thomasBannerView.getIsResumed()) {
                        thomasBannerView.getDisplayTimer().start();
                    }
                }
            });
            if (thomasBannerView.getParent() == null) {
                containerView.addView(thomasBannerView);
            }
            this.lastActivity = new WeakReference(activity);
            this.currentView = new WeakReference(thomasBannerView);
        } catch (ModelFactoryException e) {
            UALog.e("Failed to load model!", new Object[]{e});
        }
    }

    public static /* synthetic */ void dismiss$default(BannerLayout bannerLayout, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        bannerLayout.dismiss(z, z2);
    }

    public final void dismiss(boolean animate, boolean isInternal) {
        ThomasBannerView thomasBannerView;
        WeakReference weakReference = this.currentView;
        if (weakReference == null || (thomasBannerView = (ThomasBannerView) weakReference.get()) == null) {
            return;
        }
        thomasBannerView.dismiss(animate, isInternal);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onDisplayFinished() {
        this.activityMonitor.removeActivityListener(this.activityListener);
        JobKt.cancelChildren$default(this.viewJob, (CancellationException) null, 1, (Object) null);
        BannerViewModelStore.INSTANCE.clear();
    }

    private final ViewGroup getContainerView(Activity activity) {
        int containerId = getContainerId(activity);
        View viewFindViewById = containerId != 0 ? activity.findViewById(containerId) : null;
        if (viewFindViewById == null) {
            viewFindViewById = activity.findViewById(android.R.id.content);
        }
        if (viewFindViewById instanceof ViewGroup) {
            return (ViewGroup) viewFindViewById;
        }
        return null;
    }

    private final int getContainerId(Activity activity) {
        Map map = cachedContainerIds;
        synchronized (map) {
            Integer num = (Integer) map.get(activity.getClass());
            if (num != null) {
                return num.intValue();
            }
            ActivityInfo activityInfo = ManifestUtils.getActivityInfo(activity.getClass());
            int i = (activityInfo != null ? activityInfo.metaData : null) != null ? activityInfo.metaData.getInt("com.urbanairship.iam.banner.BANNER_CONTAINER_ID", 0) : 0;
            map.put(activity.getClass(), Integer.valueOf(i));
            return i;
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.android.layout.ui.BannerLayout$observeLayoutEvents$1, reason: invalid class name and case insensitive filesystem */
    static final class C04871 extends SuspendLambda implements Function2 {
        final /* synthetic */ Flow $events;
        int label;
        final /* synthetic */ BannerLayout this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04871(Flow flow, BannerLayout bannerLayout, Continuation continuation) {
            super(2, continuation);
            this.$events = flow;
            this.this$0 = bannerLayout;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C04871(this.$events, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04871) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final Flow flow = this.$events;
                Flow<Object> flow2 = new Flow<Object>() { // from class: com.urbanairship.android.layout.ui.BannerLayout$observeLayoutEvents$1$invokeSuspend$$inlined$filterIsInstance$1

                    /* JADX INFO: renamed from: com.urbanairship.android.layout.ui.BannerLayout$observeLayoutEvents$1$invokeSuspend$$inlined$filterIsInstance$1$2, reason: invalid class name */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2", "kotlinx/coroutines/flow/FlowKt__TransformKt$filterIsInstance$$inlined$filter$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
                    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,218:1\n18#2:219\n32#2:220\n19#2:221\n*E\n"})
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                        /* JADX INFO: renamed from: com.urbanairship.android.layout.ui.BannerLayout$observeLayoutEvents$1$invokeSuspend$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                        @DebugMetadata(c = "com.urbanairship.android.layout.ui.BannerLayout$observeLayoutEvents$1$invokeSuspend$$inlined$filterIsInstance$1$2", f = "BannerLayout.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            @Nullable
                            public final Object invokeSuspend(@NotNull Object obj) {
                                this.result = obj;
                                this.label |= IntCompanionObject.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector) {
                            this.$this_unsafeFlow = flowCollector;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        @Nullable
                        public final Object emit(Object obj, @NotNull Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i = anonymousClass1.label;
                                if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                                    anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                            Object obj2 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i2 = anonymousClass1.label;
                            if (i2 == 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                if (obj instanceof LayoutEvent.Finish) {
                                    anonymousClass1.label = 1;
                                    if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            } else {
                                if (i2 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    @Nullable
                    public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                        Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                };
                final BannerLayout bannerLayout = this.this$0;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.urbanairship.android.layout.ui.BannerLayout.observeLayoutEvents.1.1
                    public final Object emit(LayoutEvent.Finish finish, Continuation continuation) {
                        BannerLayout.dismiss$default(bannerLayout, false, false, 3, null);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flow2.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private final Job observeLayoutEvents(Flow events) {
        return BuildersKt.launch$default(this.bannerScope, (CoroutineContext) null, (CoroutineStart) null, new C04871(events, this, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.urbanairship.android.layout.ui.BannerLayout$reportStateChange$1, reason: invalid class name and case insensitive filesystem */
    static final class C04881 extends SuspendLambda implements Function2 {
        final /* synthetic */ Flow $events;
        int label;
        final /* synthetic */ BannerLayout this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04881(Flow flow, BannerLayout bannerLayout, Continuation continuation) {
            super(2, continuation);
            this.$events = flow;
            this.this$0 = bannerLayout;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C04881(this.$events, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04881) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final Flow flow = this.$events;
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(new Flow<Object>() { // from class: com.urbanairship.android.layout.ui.BannerLayout$reportStateChange$1$invokeSuspend$$inlined$filterIsInstance$1

                    /* JADX INFO: renamed from: com.urbanairship.android.layout.ui.BannerLayout$reportStateChange$1$invokeSuspend$$inlined$filterIsInstance$1$2, reason: invalid class name */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2", "kotlinx/coroutines/flow/FlowKt__TransformKt$filterIsInstance$$inlined$filter$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
                    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,218:1\n18#2:219\n32#2:220\n19#2:221\n*E\n"})
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                        /* JADX INFO: renamed from: com.urbanairship.android.layout.ui.BannerLayout$reportStateChange$1$invokeSuspend$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                        @DebugMetadata(c = "com.urbanairship.android.layout.ui.BannerLayout$reportStateChange$1$invokeSuspend$$inlined$filterIsInstance$1$2", f = "BannerLayout.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            @Nullable
                            public final Object invokeSuspend(@NotNull Object obj) {
                                this.result = obj;
                                this.label |= IntCompanionObject.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector) {
                            this.$this_unsafeFlow = flowCollector;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        @Nullable
                        public final Object emit(Object obj, @NotNull Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i = anonymousClass1.label;
                                if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                                    anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                            Object obj2 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i2 = anonymousClass1.label;
                            if (i2 == 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                if (obj instanceof LayoutEvent.StateUpdate) {
                                    anonymousClass1.label = 1;
                                    if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            } else {
                                if (i2 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    @Nullable
                    public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                        Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                });
                final BannerLayout bannerLayout = this.this$0;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.urbanairship.android.layout.ui.BannerLayout.reportStateChange.1.1
                    public final Object emit(LayoutEvent.StateUpdate stateUpdate, Continuation continuation) {
                        bannerLayout.externalListener.onStateChanged(stateUpdate.getState());
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flowDistinctUntilChanged.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private final Job reportStateChange(Flow events) {
        return BuildersKt.launch$default(this.bannerScope, (CoroutineContext) null, (CoroutineStart) null, new C04881(events, this, null), 3, (Object) null);
    }

    static /* synthetic */ void reportDismissFromOutside$default(BannerLayout bannerLayout, LayoutData layoutData, int i, Object obj) {
        if ((i & 1) != 0) {
            layoutData = LayoutData.empty();
            Intrinsics.checkNotNullExpressionValue(layoutData, "empty(...)");
        }
        bannerLayout.reportDismissFromOutside(layoutData);
    }

    private final void reportDismissFromOutside(LayoutData state) {
        Reporter reporter = this.reporter;
        ReportingEvent.DismissData.UserDismissed userDismissed = ReportingEvent.DismissData.UserDismissed.INSTANCE;
        Duration.Companion companion = Duration.Companion;
        reporter.report(new ReportingEvent.Dismiss(userDismissed, DurationKt.toDuration(this.displayTimer.getTime(), DurationUnit.MILLISECONDS), state, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View, com.urbanairship.android.layout.ui.ThomasBannerView] */
    /* JADX WARN: Type inference failed for: r0v5 */
    public final void onActivityResumed(Activity activity) {
        ?? r0;
        ThomasBannerView thomasBannerView;
        WeakReference weakReference = this.currentView;
        Activity activity2 = null;
        if (weakReference != null) {
            thomasBannerView = (ThomasBannerView) weakReference.get();
        } else {
            r0 = 0;
        }
        if (r0 == 0 || !r0.isAttachedToWindow()) {
            r0 = thomasBannerView;
            r0 = thomasBannerView;
            display();
            return;
        }
        WeakReference weakReference2 = this.lastActivity;
        if (weakReference2 != null) {
            r0 = thomasBannerView;
            activity2 = (Activity) weakReference2.get();
        }
        if (activity == activity2) {
            r0.onResume();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onActivityStopped(Activity activity) {
        WeakReference weakReference = this.lastActivity;
        if (activity != (weakReference != null ? (Activity) weakReference.get() : null)) {
            return;
        }
        WeakReference weakReference2 = this.currentView;
        ThomasBannerView thomasBannerView = weakReference2 != null ? (ThomasBannerView) weakReference2.get() : null;
        if (thomasBannerView != null) {
            this.currentView = null;
            this.lastActivity = null;
            thomasBannerView.dismiss(false, true);
            display();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onActivityPaused(Activity activity) {
        WeakReference weakReference;
        ThomasBannerView thomasBannerView;
        WeakReference weakReference2 = this.lastActivity;
        if (activity != (weakReference2 != null ? (Activity) weakReference2.get() : null) || (weakReference = this.currentView) == null || (thomasBannerView = (ThomasBannerView) weakReference.get()) == null) {
            return;
        }
        thomasBannerView.onPause();
    }
}
