package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.active_features;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import gu.l;
import gu.n;
import io.flutter.FlutterInjector;
import io.flutter.embedding.android.FlutterView;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.dart.DartExecutor;
import io.flutter.embedding.engine.loader.FlutterLoader;
import io.flutter.embedding.engine.systemchannels.LifecycleChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 !2\u00020\u0001:\u0002\"#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u0003R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/active_features/b;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "initializeEngine", "Lio/flutter/embedding/engine/FlutterEngine;", "engine", "", b.ARG_FEATURE, b.ARG_VARIANT, "S", "(Lio/flutter/embedding/engine/FlutterEngine;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "onDestroyView", "Lio/flutter/embedding/android/FlutterView;", "flutterView", "Lio/flutter/embedding/android/FlutterView;", "flutterEngine", "Lio/flutter/embedding/engine/FlutterEngine;", "Companion", "a", "b", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class b extends Fragment implements TraceFieldInterface {

    @NotNull
    private static final String ARG_FEATURE = "feature";

    @NotNull
    private static final String ARG_VARIANT = "variant";

    @NotNull
    private static final String CHANNEL = "com.disney.flutter.magicBand";

    @NotNull
    private static final String ENTRY_POINT = "magicBand";

    @NotNull
    private static final String METHOD_DISMISS = "dismiss";

    @NotNull
    private static final String METHOD_OPEN_ACTIVE_FEATURES = "openActiveFeatures";

    @NotNull
    private static final String METHOD_START_ASSIGN_ADMISSION = "startAssignAdmission";

    @NotNull
    private static final String METHOD_START_BAND_PAIRING = "startBandPairing";
    public Trace _nr_trace;

    @Nullable
    private FlutterEngine flutterEngine;

    @Nullable
    private FlutterView flutterView;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/active_features/b$a;", "", "", "onDismiss", "()V", "u", "i", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void i();

        void onDismiss();

        void u();
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.active_features.b$b, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/active_features/b$b;", "", "<init>", "()V", "", b.ARG_FEATURE, b.ARG_VARIANT, "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/active_features/b;", "a", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/active_features/b;", "ENTRY_POINT", "Ljava/lang/String;", "CHANNEL", "METHOD_OPEN_ACTIVE_FEATURES", "METHOD_DISMISS", "METHOD_START_BAND_PAIRING", "METHOD_START_ASSIGN_ADMISSION", "ARG_FEATURE", "ARG_VARIANT", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final b a(@NotNull String feature, @NotNull String variant) {
            Intrinsics.checkNotNullParameter(feature, b.ARG_FEATURE);
            Intrinsics.checkNotNullParameter(variant, b.ARG_VARIANT);
            b bVar = new b();
            Bundle bundle = new Bundle();
            bundle.putString(b.ARG_FEATURE, feature);
            bundle.putString(b.ARG_VARIANT, variant);
            bVar.setArguments(bundle);
            return bVar;
        }

        private Companion() {
        }
    }

    private final void S(FlutterEngine engine, String feature, String variant) {
        MethodChannel methodChannel = new MethodChannel(engine.getDartExecutor().getBinaryMessenger(), CHANNEL);
        methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: cw.b
            public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.active_features.b.T(this.a, methodCall, result);
            }
        });
        methodChannel.invokeMethod(METHOD_OPEN_ACTIVE_FEATURES, MapsKt.mapOf(new Pair[]{TuplesKt.to(ARG_FEATURE, feature), TuplesKt.to(ARG_VARIANT, variant)}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(b bVar, MethodCall methodCall, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(methodCall, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        result.success((Object) null);
        r activity = bVar.getActivity();
        a aVar = activity instanceof a ? (a) activity : null;
        String str = methodCall.method;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode == -1016013551) {
                if (str.equals(METHOD_START_BAND_PAIRING) && aVar != null) {
                    aVar.u();
                    return;
                }
                return;
            }
            if (iHashCode == -928860392) {
                if (str.equals(METHOD_START_ASSIGN_ADMISSION) && aVar != null) {
                    aVar.i();
                    return;
                }
                return;
            }
            if (iHashCode == 1671672458 && str.equals(METHOD_DISMISS) && aVar != null) {
                aVar.onDismiss();
            }
        }
    }

    private final void initializeEngine() {
        Context applicationContext = requireContext().getApplicationContext();
        FlutterLoader flutterLoader = FlutterInjector.instance().flutterLoader();
        Intrinsics.checkNotNullExpressionValue(flutterLoader, "flutterLoader(...)");
        String string = requireArguments().getString(ARG_FEATURE);
        if (string == null) {
            string = "";
        }
        String string2 = requireArguments().getString(ARG_VARIANT);
        String str = string2 != null ? string2 : "";
        FlutterEngine flutterEngine = new FlutterEngine(applicationContext);
        flutterEngine.getLifecycleChannel().appIsResumed();
        flutterEngine.getDartExecutor().executeDartEntrypoint(new DartExecutor.DartEntrypoint(flutterLoader.findAppBundlePath(), ENTRY_POINT));
        this.flutterEngine = flutterEngine;
        FlutterView flutterView = this.flutterView;
        if (flutterView != null) {
            flutterView.attachToFlutterEngine(flutterEngine);
        }
        S(flutterEngine, string, str);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "HawkeyeMBPActiveFeaturesFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "HawkeyeMBPActiveFeaturesFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(n.hawkeye_fragment_mbp_active_features, container, false);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public void onDestroyView() {
        super.onDestroyView();
        FlutterView flutterView = this.flutterView;
        if (flutterView != null) {
            flutterView.detachFromFlutterEngine();
        }
        FlutterEngine flutterEngine = this.flutterEngine;
        if (flutterEngine != null) {
            flutterEngine.destroy();
        }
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
        this.flutterView = view.findViewById(l.hawkeye_mbp_active_features_flutter_view);
        initializeEngine();
    }
}
