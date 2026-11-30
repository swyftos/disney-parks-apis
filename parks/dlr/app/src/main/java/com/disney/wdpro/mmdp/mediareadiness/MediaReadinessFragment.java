package com.disney.wdpro.mmdp.mediareadiness;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import io.flutter.FlutterInjector;
import io.flutter.embedding.android.ExclusiveAppComponent;
import io.flutter.embedding.android.FlutterView;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.FlutterEngineGroup;
import io.flutter.embedding.engine.dart.DartExecutor;
import io.flutter.embedding.engine.loader.FlutterLoader;
import io.flutter.embedding.engine.plugins.activity.ActivityControlSurface;
import io.flutter.embedding.engine.systemchannels.LifecycleChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 #2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0015\u001a\u00020\u0013H\u0002J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0007H\u0002J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0007H\u0002J\u0010\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0016\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001dH\u0002J\b\u0010 \u001a\u00020\u0013H\u0016J\b\u0010!\u001a\u00020\u0013H\u0016J\b\u0010\"\u001a\u00020\u0013H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/disney/wdpro/mmdp/mediareadiness/MediaReadinessFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "flutterView", "Lio/flutter/embedding/android/FlutterView;", "flutterEngine", "Lio/flutter/embedding/engine/FlutterEngine;", "dataChannel", "Lio/flutter/plugin/common/MethodChannel;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initializeEngine", "attachToActivity", "engine", "invokeChannels", "applyContentHeight", "logicalHeight", "", "buildPayload", "", "", "", "onResume", "onPause", "onDestroyView", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nMediaReadinessFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaReadinessFragment.kt\ncom/disney/wdpro/mmdp/mediareadiness/MediaReadinessFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,256:1\n1#2:257\n*E\n"})
public final class MediaReadinessFragment extends Fragment implements TraceFieldInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private static Function1<? super FlutterEngine, Unit> engineConfigurator;
    public Trace _nr_trace;

    @Nullable
    private MethodChannel dataChannel;

    @Nullable
    private FlutterEngine flutterEngine;

    @Nullable
    private FlutterView flutterView;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JV\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0010H\u0007R2\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\b\u0010\u0003\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/mmdp/mediareadiness/MediaReadinessFragment$Companion;", "", "<init>", "()V", "engineConfigurator", "Lkotlin/Function1;", "Lio/flutter/embedding/engine/FlutterEngine;", "", "getEngineConfigurator$annotations", "getEngineConfigurator", "()Lkotlin/jvm/functions/Function1;", "setEngineConfigurator", "(Lkotlin/jvm/functions/Function1;)V", "newInstance", "Lcom/disney/wdpro/mmdp/mediareadiness/MediaReadinessFragment;", MediaReadinessConstants.ARG_GUEST_ID, "", MediaReadinessConstants.ARG_GUEST_ID_TYPE, MediaReadinessConstants.ARG_MODULE_STATE, "Lcom/disney/wdpro/mmdp/mediareadiness/MediaReadinessModuleState;", MediaReadinessConstants.ARG_TRIP_ID, MediaReadinessConstants.ARG_ENTITLEMENT_IDS, "", MediaReadinessConstants.ARG_SECONDARY_GUEST_ID, MediaReadinessConstants.ARG_SECONDARY_GUEST_ID_TYPE, "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void getEngineConfigurator$annotations() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MediaReadinessFragment newInstance$default(Companion companion, String str, String str2, MediaReadinessModuleState mediaReadinessModuleState, String str3, List list, String str4, String str5, int i, Object obj) {
            if ((i & 8) != 0) {
                str3 = null;
            }
            if ((i & 16) != 0) {
                list = null;
            }
            if ((i & 32) != 0) {
                str4 = null;
            }
            if ((i & 64) != 0) {
                str5 = null;
            }
            return companion.newInstance(str, str2, mediaReadinessModuleState, str3, list, str4, str5);
        }

        @Nullable
        public final Function1<FlutterEngine, Unit> getEngineConfigurator() {
            return MediaReadinessFragment.engineConfigurator;
        }

        @JvmStatic
        @NotNull
        public final MediaReadinessFragment newInstance(@NotNull String guestId, @NotNull String guestIdType, @NotNull MediaReadinessModuleState moduleState, @Nullable String tripId, @Nullable List<String> entitlementIds, @Nullable String secondaryGuestId, @Nullable String secondaryGuestIdType) {
            Intrinsics.checkNotNullParameter(guestId, MediaReadinessConstants.ARG_GUEST_ID);
            Intrinsics.checkNotNullParameter(guestIdType, MediaReadinessConstants.ARG_GUEST_ID_TYPE);
            Intrinsics.checkNotNullParameter(moduleState, MediaReadinessConstants.ARG_MODULE_STATE);
            if (!((entitlementIds != null) ^ (tripId != null))) {
                throw new IllegalArgumentException("Exactly one of tripId or entitlementIds must be provided");
            }
            if (entitlementIds != null && entitlementIds.isEmpty()) {
                throw new IllegalArgumentException("entitlementIds must not be empty");
            }
            if (secondaryGuestId != null && secondaryGuestIdType == null) {
                throw new IllegalArgumentException("secondaryGuestIdType is required when secondaryGuestId is provided");
            }
            MediaReadinessFragment mediaReadinessFragment = new MediaReadinessFragment();
            Bundle bundle = new Bundle();
            bundle.putString(MediaReadinessConstants.ARG_GUEST_ID, guestId);
            bundle.putString(MediaReadinessConstants.ARG_GUEST_ID_TYPE, guestIdType);
            bundle.putString(MediaReadinessConstants.ARG_MODULE_STATE, moduleState.getValue());
            if (tripId != null) {
                bundle.putString(MediaReadinessConstants.ARG_TRIP_ID, tripId);
            }
            if (entitlementIds != null) {
                bundle.putStringArrayList(MediaReadinessConstants.ARG_ENTITLEMENT_IDS, new ArrayList<>(entitlementIds));
            }
            if (secondaryGuestId != null) {
                bundle.putString(MediaReadinessConstants.ARG_SECONDARY_GUEST_ID, secondaryGuestId);
                bundle.putString(MediaReadinessConstants.ARG_SECONDARY_GUEST_ID_TYPE, secondaryGuestIdType);
            }
            mediaReadinessFragment.setArguments(bundle);
            return mediaReadinessFragment;
        }

        public final void setEngineConfigurator(@Nullable Function1<? super FlutterEngine, Unit> function1) {
            MediaReadinessFragment.engineConfigurator = function1;
        }

        private Companion() {
        }
    }

    private final void applyContentHeight(double logicalHeight) {
        FlutterView flutterView = this.flutterView;
        if (flutterView != null && logicalHeight > 0.0d) {
            int i = (int) (logicalHeight * ((double) getResources().getDisplayMetrics().density));
            ViewGroup.LayoutParams layoutParams = flutterView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = i;
            } else {
                layoutParams = new ViewGroup.LayoutParams(-1, i);
            }
            flutterView.setLayoutParams(layoutParams);
            flutterView.requestLayout();
        }
    }

    private final void attachToActivity(final FlutterEngine engine) {
        final r activity = getActivity();
        if (activity == null) {
            return;
        }
        engine.getActivityControlSurface().attachToActivity(new ExclusiveAppComponent<Activity>() { // from class: com.disney.wdpro.mmdp.mediareadiness.MediaReadinessFragment$attachToActivity$exclusiveComponent$1
            public void detachFromFlutterEngine() {
                engine.getActivityControlSurface().detachFromActivity();
            }

            /* JADX INFO: renamed from: getAppComponent, reason: merged with bridge method [inline-methods] */
            public Activity m250getAppComponent() {
                return activity;
            }
        }, getLifecycle());
    }

    private final Map<String, Object> buildPayload() {
        Bundle bundleRequireArguments = requireArguments();
        Intrinsics.checkNotNullExpressionValue(bundleRequireArguments, "requireArguments(...)");
        Map<String, Object> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(MediaReadinessConstants.ARG_GUEST_ID, bundleRequireArguments.getString(MediaReadinessConstants.ARG_GUEST_ID)), TuplesKt.to(MediaReadinessConstants.ARG_GUEST_ID_TYPE, bundleRequireArguments.getString(MediaReadinessConstants.ARG_GUEST_ID_TYPE)), TuplesKt.to(MediaReadinessConstants.ARG_MODULE_STATE, bundleRequireArguments.getString(MediaReadinessConstants.ARG_MODULE_STATE))});
        String string = bundleRequireArguments.getString(MediaReadinessConstants.ARG_TRIP_ID);
        if (string != null) {
            mapMutableMapOf.put(MediaReadinessConstants.ARG_TRIP_ID, string);
        } else {
            mapMutableMapOf.put(MediaReadinessConstants.ARG_ENTITLEMENT_IDS, bundleRequireArguments.getStringArrayList(MediaReadinessConstants.ARG_ENTITLEMENT_IDS));
        }
        String string2 = bundleRequireArguments.getString(MediaReadinessConstants.ARG_SECONDARY_GUEST_ID);
        if (string2 != null) {
            mapMutableMapOf.put("secondaryGuest", MapsKt.mapOf(new Pair[]{TuplesKt.to(MediaReadinessConstants.ARG_GUEST_ID, string2), TuplesKt.to(MediaReadinessConstants.ARG_GUEST_ID_TYPE, bundleRequireArguments.getString(MediaReadinessConstants.ARG_SECONDARY_GUEST_ID_TYPE))}));
        }
        return mapMutableMapOf;
    }

    @Nullable
    public static final Function1<FlutterEngine, Unit> getEngineConfigurator() {
        return INSTANCE.getEngineConfigurator();
    }

    private final void initializeEngine() {
        Context applicationContext = requireContext().getApplicationContext();
        FlutterLoader flutterLoader = FlutterInjector.instance().flutterLoader();
        Intrinsics.checkNotNullExpressionValue(flutterLoader, "flutterLoader(...)");
        FlutterEngine flutterEngineCreateAndRunEngine = new FlutterEngineGroup(applicationContext).createAndRunEngine(applicationContext, new DartExecutor.DartEntrypoint(flutterLoader.findAppBundlePath(), MediaReadinessConstants.ENTRY_POINT));
        flutterEngineCreateAndRunEngine.getLifecycleChannel().appIsResumed();
        this.flutterEngine = flutterEngineCreateAndRunEngine;
        Intrinsics.checkNotNull(flutterEngineCreateAndRunEngine);
        attachToActivity(flutterEngineCreateAndRunEngine);
        Function1<? super FlutterEngine, Unit> function1 = engineConfigurator;
        if (function1 != null) {
            function1.invoke(flutterEngineCreateAndRunEngine);
        }
        FlutterView flutterView = this.flutterView;
        if (flutterView != null) {
            flutterView.attachToFlutterEngine(flutterEngineCreateAndRunEngine);
        }
        invokeChannels(flutterEngineCreateAndRunEngine);
    }

    private final void invokeChannels(FlutterEngine engine) {
        MethodChannel methodChannel = new MethodChannel(engine.getDartExecutor().getBinaryMessenger(), MediaReadinessConstants.BRIDGE_CHANNEL);
        MethodChannel methodChannel2 = new MethodChannel(engine.getDartExecutor().getBinaryMessenger(), MediaReadinessConstants.DATA_CHANNEL);
        this.dataChannel = methodChannel2;
        methodChannel2.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.disney.wdpro.mmdp.mediareadiness.a
            public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                MediaReadinessFragment.invokeChannels$lambda$0(this.a, methodCall, result);
            }
        });
        methodChannel.invokeMethod(MediaReadinessConstants.BRIDGE_METHOD, (Object) null);
        methodChannel2.invokeMethod(MediaReadinessConstants.LOAD_STATE_METHOD, buildPayload());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeChannels$lambda$0(MediaReadinessFragment mediaReadinessFragment, MethodCall methodCall, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(methodCall, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        if (!Intrinsics.areEqual(methodCall.method, MediaReadinessConstants.CONTENT_HEIGHT_CHANGED_METHOD)) {
            result.notImplemented();
            return;
        }
        Object obj = methodCall.arguments;
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get("height") : null;
        Number number = obj2 instanceof Number ? (Number) obj2 : null;
        if (number != null) {
            mediaReadinessFragment.applyContentHeight(number.doubleValue());
        }
        result.success((Object) null);
    }

    @JvmStatic
    @NotNull
    public static final MediaReadinessFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull MediaReadinessModuleState mediaReadinessModuleState, @Nullable String str3, @Nullable List<String> list, @Nullable String str4, @Nullable String str5) {
        return INSTANCE.newInstance(str, str2, mediaReadinessModuleState, str3, list, str4, str5);
    }

    public static final void setEngineConfigurator(@Nullable Function1<? super FlutterEngine, Unit> function1) {
        INSTANCE.setEngineConfigurator(function1);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "MediaReadinessFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "MediaReadinessFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.mmdp_fragment_media_readiness, container, false);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public void onDestroyView() {
        ActivityControlSurface activityControlSurface;
        super.onDestroyView();
        MethodChannel methodChannel = this.dataChannel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
        }
        FlutterView flutterView = this.flutterView;
        if (flutterView != null) {
            flutterView.detachFromFlutterEngine();
        }
        FlutterEngine flutterEngine = this.flutterEngine;
        if (flutterEngine != null && (activityControlSurface = flutterEngine.getActivityControlSurface()) != null) {
            activityControlSurface.detachFromActivity();
        }
        FlutterEngine flutterEngine2 = this.flutterEngine;
        if (flutterEngine2 != null) {
            flutterEngine2.destroy();
        }
        this.dataChannel = null;
        this.flutterView = null;
        this.flutterEngine = null;
    }

    public void onPause() {
        LifecycleChannel lifecycleChannel;
        super.onPause();
        FlutterEngine flutterEngine = this.flutterEngine;
        if (flutterEngine == null || (lifecycleChannel = flutterEngine.getLifecycleChannel()) == null) {
            return;
        }
        lifecycleChannel.appIsInactive();
    }

    public void onResume() {
        super.onResume();
        FlutterEngine flutterEngine = this.flutterEngine;
        if (flutterEngine != null) {
            flutterEngine.getLifecycleChannel().appIsResumed();
            FlutterView flutterView = this.flutterView;
            if (flutterView != null) {
                flutterView.attachToFlutterEngine(flutterEngine);
            }
        }
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.flutterView = view.findViewById(R.id.media_readiness_flutter_view);
        initializeEngine();
    }
}
