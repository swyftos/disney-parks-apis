package com.disney.wdpro.ma.orion.ui.pam.fragments;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.r;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.flutter.commons.fragments.BaseFlutterTabFragment;
import com.disney.wdpro.ma.orion.domain.repositories.recommender.OrionMapData;
import com.disney.wdpro.ma.orion.domain.repositories.recommender.OrionMapHeader;
import com.disney.wdpro.ma.orion.domain.repositories.recommender.OrionMapPinModel;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.pam.MagicAccessFlutterConstants;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionBaseFlutterFragmentActivity;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import io.flutter.embedding.android.FlutterFragment;
import io.flutter.embedding.android.RenderMode;
import io.flutter.embedding.android.TransparencyMode;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000bJ\u0010\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0011H\u0016J\b\u0010\u0017\u001a\u00020\u0011H\u0016J\b\u0010\u0018\u001a\u00020\u0011H\u0002J&\u0010\u0019\u001a\u00020\u00112\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\rH\u0002J\u0010\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020#H\u0002R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/fragments/OrionTripsTabFragment;", "Lcom/disney/wdpro/flutter/commons/fragments/BaseFlutterTabFragment;", "<init>", "()V", "mapNavigator", "Lcom/disney/wdpro/ma/orion/ui/pam/fragments/OrionMapNavigator;", "getMapNavigator", "()Lcom/disney/wdpro/ma/orion/ui/pam/fragments/OrionMapNavigator;", "setMapNavigator", "(Lcom/disney/wdpro/ma/orion/ui/pam/fragments/OrionMapNavigator;)V", "pendingDeeplink", "", "hasLaunchedFlow", "", "handler", "Landroid/os/Handler;", "handleTripsDeepLink", "", "uri", "onAttach", "context", "Landroid/content/Context;", "onResume", "onDetach", "launchTripsFlowIfNeeded", "launchTripsFlow", "attempt", "", OrionBaseFlutterFragmentActivity.ROUTE_KEY, "isDeepLink", "setupCallbackHandlers", "engine", "Lio/flutter/embedding/engine/FlutterEngine;", "handleViewMyMap", "call", "Lio/flutter/plugin/common/MethodCall;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionTripsTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionTripsTabFragment.kt\ncom/disney/wdpro/ma/orion/ui/pam/fragments/OrionTripsTabFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,198:1\n1#2:199\n*E\n"})
public final class OrionTripsTabFragment extends BaseFlutterTabFragment {

    @NotNull
    private static final String ENGINE_ID = "trips-tab";
    private static final int MAX_RETRIES = 5;
    private static final long RETRY_DELAY_MS = 200;

    @NotNull
    private final Handler handler = new Handler(Looper.getMainLooper());
    private boolean hasLaunchedFlow;

    @Nullable
    private OrionMapNavigator mapNavigator;

    @Nullable
    private String pendingDeeplink;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/fragments/OrionTripsTabFragment$Companion;", "", "<init>", "()V", "ENGINE_ID", "", "MAX_RETRIES", "", "RETRY_DELAY_MS", "", "preWarmEngine", "", "flutterEngineManager", "Lcom/disney/wdpro/flutter/commons/FlutterParkEngineManager;", "newInstance", "Lcom/disney/wdpro/ma/orion/ui/pam/fragments/OrionTripsTabFragment;", "navigator", "Lcom/disney/wdpro/ma/orion/ui/pam/fragments/OrionMapNavigator;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOrionTripsTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionTripsTabFragment.kt\ncom/disney/wdpro/ma/orion/ui/pam/fragments/OrionTripsTabFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,198:1\n1#2:199\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit newInstance$lambda$0(Ref.ObjectRef objectRef, FlutterEngine flutterEngine) {
            Intrinsics.checkNotNullParameter(flutterEngine, "engine");
            OrionTripsTabFragment orionTripsTabFragmentBuild = new FlutterFragment.CachedEngineFragmentBuilder(OrionTripsTabFragment.class, OrionTripsTabFragment.ENGINE_ID).renderMode(RenderMode.texture).transparencyMode(TransparencyMode.transparent).shouldAttachEngineToActivity(true).shouldDelayFirstAndroidViewDraw(false).destroyEngineWithFragment(false).shouldAutomaticallyHandleOnBackPressed(true).build();
            Intrinsics.checkNotNullExpressionValue(orionTripsTabFragmentBuild, "build(...)");
            objectRef.element = orionTripsTabFragmentBuild;
            Bundle arguments = orionTripsTabFragmentBuild.getArguments();
            if (arguments != null) {
                arguments.putString("DART_ENTRY_POINT", MagicAccessFlutterConstants.ENTRY_POINT);
            }
            Bundle arguments2 = ((OrionTripsTabFragment) objectRef.element).getArguments();
            if (arguments2 != null) {
                arguments2.putString("INITIAL_ROUTE", MagicAccessFlutterConstants.TRIPS_DEEPLINK);
            }
            return Unit.INSTANCE;
        }

        @NotNull
        public final OrionTripsTabFragment newInstance(@NotNull FlutterParkEngineManager flutterEngineManager, @NotNull OrionMapNavigator navigator) {
            Intrinsics.checkNotNullParameter(flutterEngineManager, "flutterEngineManager");
            Intrinsics.checkNotNullParameter(navigator, "navigator");
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new OrionTripsTabFragment();
            FlutterParkEngineManager.createEngine$default(flutterEngineManager, OrionTripsTabFragment.ENGINE_ID, MagicAccessFlutterConstants.ENTRY_POINT, (String) null, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.pam.fragments.d
                public final Object invoke(Object obj) {
                    return OrionTripsTabFragment.Companion.newInstance$lambda$0(objectRef, (FlutterEngine) obj);
                }
            }, 4, (Object) null);
            Object obj = objectRef.element;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.pam.fragments.OrionTripsTabFragment");
            OrionTripsTabFragment orionTripsTabFragment = (OrionTripsTabFragment) obj;
            orionTripsTabFragment.setMapNavigator(navigator);
            return orionTripsTabFragment;
        }

        public final void preWarmEngine(@NotNull FlutterParkEngineManager flutterEngineManager) {
            Intrinsics.checkNotNullParameter(flutterEngineManager, "flutterEngineManager");
            flutterEngineManager.createEngine(OrionTripsTabFragment.ENGINE_ID, MagicAccessFlutterConstants.ENTRY_POINT, (String) null, (Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity((Object) null, 1));
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.pam.fragments.OrionTripsTabFragment$launchTripsFlow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J$\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016¨\u0006\f"}, d2 = {"com/disney/wdpro/ma/orion/ui/pam/fragments/OrionTripsTabFragment$launchTripsFlow$1", "Lio/flutter/plugin/common/MethodChannel$Result;", "success", "", "result", "", "error", "code", "", "message", OrionDeepLinkConstants.TRIPS_DETAILS, "notImplemented", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass1 implements MethodChannel.Result {
        final /* synthetic */ int $attempt;
        final /* synthetic */ boolean $isDeepLink;
        final /* synthetic */ String $route;
        final /* synthetic */ OrionTripsTabFragment this$0;

        AnonymousClass1(int i, OrionTripsTabFragment orionTripsTabFragment, String str, boolean z) {
            this.$attempt = i;
            this.this$0 = orionTripsTabFragment;
            this.$route = str;
            this.$isDeepLink = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void notImplemented$lambda$0(OrionTripsTabFragment orionTripsTabFragment, int i, String str, boolean z) {
            orionTripsTabFragment.launchTripsFlow(i + 1, str, z);
        }

        public void error(String code, String message, Object details) {
            Intrinsics.checkNotNullParameter(code, "code");
        }

        public void notImplemented() {
            if (this.$attempt < 5) {
                Handler handler = this.this$0.handler;
                final OrionTripsTabFragment orionTripsTabFragment = this.this$0;
                final int i = this.$attempt;
                final String str = this.$route;
                final boolean z = this.$isDeepLink;
                handler.postDelayed(new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.pam.fragments.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        OrionTripsTabFragment.AnonymousClass1.notImplemented$lambda$0(orionTripsTabFragment, i, str, z);
                    }
                }, OrionTripsTabFragment.RETRY_DELAY_MS);
            }
        }

        public void success(Object result) {
        }
    }

    private final void handleViewMyMap(MethodCall call) {
        Object obj = call.arguments;
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map == null) {
            return;
        }
        String str = (String) call.argument("screenTitle");
        String str2 = str == null ? "" : str;
        String str3 = (String) call.argument("planDate");
        String str4 = str3 != null ? str3 : "";
        ArrayList arrayList = new ArrayList();
        Object obj2 = map.get("mapPinItems");
        List list = obj2 instanceof List ? (List) obj2 : null;
        if (list != null) {
            for (Object obj3 : list) {
                try {
                    Map map2 = obj3 instanceof Map ? (Map) obj3 : null;
                    if (map2 != null) {
                        arrayList.add(OrionMapPinModel.Companion.fromMap(map2));
                    }
                } catch (Exception e) {
                    e.toString();
                }
            }
        }
        OrionMapData orionMapData = new OrionMapData(new OrionMapHeader(new Text(str2, str2, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null), new Text(str4, str4, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null), (ImageDefinition) null, 4, (DefaultConstructorMarker) null), arrayList, (String) call.argument("parkId"));
        OrionMapNavigator orionMapNavigator = this.mapNavigator;
        r activity = getActivity();
        if (orionMapNavigator == null || activity == null) {
            return;
        }
        orionMapNavigator.launchMap(activity, orionMapData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchTripsFlow(int attempt, String route, boolean isDeepLink) {
        FlutterEngine flutterEngine = getFlutterEngine();
        if (flutterEngine == null) {
            return;
        }
        if (isDeepLink || !this.hasLaunchedFlow) {
            this.hasLaunchedFlow = true;
            new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), MagicAccessFlutterConstants.CHANNEL_MAGIC_ACCESS).invokeMethod(MagicAccessFlutterConstants.METHOD_PRE_ARRIVAL_MAGIC, route, new AnonymousClass1(attempt, this, route, isDeepLink));
        }
    }

    static /* synthetic */ void launchTripsFlow$default(OrionTripsTabFragment orionTripsTabFragment, int i, String str, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0 && (str = orionTripsTabFragment.pendingDeeplink) == null) {
            str = MagicAccessFlutterConstants.TRIPS_DEEPLINK;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        orionTripsTabFragment.launchTripsFlow(i, str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchTripsFlowIfNeeded() {
        if (this.hasLaunchedFlow) {
            return;
        }
        launchTripsFlow$default(this, 0, null, false, 7, null);
    }

    private final void setupCallbackHandlers(FlutterEngine engine) {
        new MethodChannel(engine.getDartExecutor().getBinaryMessenger(), MagicAccessFlutterConstants.CHANNEL_TRIPS_CALLBACKS).setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.disney.wdpro.ma.orion.ui.pam.fragments.c
            public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                OrionTripsTabFragment.setupCallbackHandlers$lambda$0(this.a, methodCall, result);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupCallbackHandlers$lambda$0(OrionTripsTabFragment orionTripsTabFragment, MethodCall methodCall, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(methodCall, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        String str = methodCall.method;
        String str2 = methodCall.method;
        if (Intrinsics.areEqual(str2, MagicAccessFlutterConstants.METHOD_DISMISS)) {
            result.success((Object) null);
        } else if (!Intrinsics.areEqual(str2, MagicAccessFlutterConstants.METHOD_VIEW_MY_MAP)) {
            result.notImplemented();
        } else {
            orionTripsTabFragment.handleViewMyMap(methodCall);
            result.success((Object) null);
        }
    }

    @Nullable
    public final OrionMapNavigator getMapNavigator() {
        return this.mapNavigator;
    }

    public final void handleTripsDeepLink(@NotNull String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.pendingDeeplink = uri;
        this.handler.removeCallbacksAndMessages(null);
        launchTripsFlow$default(this, 0, uri, true, 1, null);
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super/*com.disney.wdpro.flutter.commons.fragments.BaseFlutterFragment*/.onAttach(context);
        FlutterEngine flutterEngine = getFlutterEngine();
        if (flutterEngine != null) {
            setupCallbackHandlers(flutterEngine);
        }
        this.handler.post(new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.pam.fragments.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.launchTripsFlowIfNeeded();
            }
        });
    }

    public void onDetach() {
        this.handler.removeCallbacksAndMessages(null);
        super/*io.flutter.embedding.android.FlutterFragment*/.onDetach();
    }

    public void onResume() {
        super/*com.disney.wdpro.flutter.commons.fragments.BaseFlutterFragment*/.onResume();
        this.handler.post(new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.pam.fragments.b
            @Override // java.lang.Runnable
            public final void run() {
                this.a.launchTripsFlowIfNeeded();
            }
        });
    }

    public final void setMapNavigator(@Nullable OrionMapNavigator orionMapNavigator) {
        this.mapNavigator = orionMapNavigator;
    }
}
