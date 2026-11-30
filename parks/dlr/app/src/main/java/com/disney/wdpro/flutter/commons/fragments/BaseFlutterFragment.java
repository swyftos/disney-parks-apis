package com.disney.wdpro.flutter.commons.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.r;
import androidx.lifecycle.e0;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.support.bottombar.q;
import io.flutter.embedding.android.FlutterFragment;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.FlutterEngineCache;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 82\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\bJ\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001bR\"\u0010\u001e\u001a\u00020\u001d8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010%\u001a\u00020$8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0018\u00102\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00104\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00103R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u00069"}, d2 = {"Lcom/disney/wdpro/flutter/commons/fragments/BaseFlutterFragment;", "Lio/flutter/embedding/android/FlutterFragment;", "<init>", "()V", "", "hidden", "", "notifyDpepLifecyclePlugin", "(Z)V", "ensureEngineExistsForAttach", "trackPage", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onHiddenChanged", "", "getCachedEngineId", "()Ljava/lang/String;", "getAnalyticsPageName", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper$flutter_ref_commons_lib_release", "()Lcom/disney/wdpro/analytics/k;", "setAnalyticsHelper$flutter_ref_commons_lib_release", "(Lcom/disney/wdpro/analytics/k;)V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper$flutter_ref_commons_lib_release", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper$flutter_ref_commons_lib_release", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/flutter/commons/FlutterParkEngineManager;", "flutterEngineManager", "Lcom/disney/wdpro/flutter/commons/FlutterParkEngineManager;", "getFlutterEngineManager$flutter_ref_commons_lib_release", "()Lcom/disney/wdpro/flutter/commons/FlutterParkEngineManager;", "setFlutterEngineManager$flutter_ref_commons_lib_release", "(Lcom/disney/wdpro/flutter/commons/FlutterParkEngineManager;)V", "dartEntryPoint", "Ljava/lang/String;", "initialRoute", "Lcom/disney/wdpro/support/bottombar/q;", "insetsForwarder", "Lcom/disney/wdpro/support/bottombar/q;", "Companion", "flutter-ref-commons-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseFlutterFragment extends FlutterFragment {

    @NotNull
    private static final String TAG = "BaseFlutterFragment";

    @Inject
    public k analyticsHelper;

    @Inject
    public o crashHelper;

    @Nullable
    private String dartEntryPoint;

    @Inject
    public FlutterParkEngineManager flutterEngineManager;

    @Nullable
    private String initialRoute;

    @NotNull
    private final q insetsForwarder = new q();

    private final void ensureEngineExistsForAttach() {
        String cachedEngineId = super.getCachedEngineId();
        if (cachedEngineId == null || getFlutterEngineManager$flutter_ref_commons_lib_release().hasCachedEngine(cachedEngineId)) {
            return;
        }
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(yo.a.DART_ENTRY_POINT) : null;
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString(yo.a.INITIAL_ROUTE) : null;
        if (string == null) {
            throw new IllegalStateException("Cannot recreate Flutter engine — no DART_ENTRY_POINT in arguments. engineId=" + cachedEngineId + ", arguments=" + getArguments());
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Engine missing before attach, recreating synchronously. engineId=");
        sb.append(cachedEngineId);
        sb.append(", entrypoint=");
        sb.append(string);
        String str = string;
        Throwable th = Result.exceptionOrNull-impl(FlutterParkEngineManager.m144createEngineSyncBWLJW6A$default(getFlutterEngineManager$flutter_ref_commons_lib_release(), cachedEngineId, str, string2, null, 8, null));
        if (th == null) {
            if (FlutterEngineCache.getInstance().get(cachedEngineId) != null) {
                return;
            }
            throw new IllegalStateException(("Flutter engine was not cached after creation. engineId=" + cachedEngineId).toString());
        }
        throw new IllegalStateException("Unable to create Flutter engine before onAttach. engineId=" + cachedEngineId + ", entrypoint=" + str, th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCachedEngineId$lambda$0$0$0$0(BaseFlutterFragment baseFlutterFragment, String str, FlutterEngine flutterEngine) {
        Intrinsics.checkNotNullParameter(flutterEngine, "newEngine");
        baseFlutterFragment.getFlutterEngineManager$flutter_ref_commons_lib_release().cacheActiveEngine(flutterEngine, str);
        return Unit.INSTANCE;
    }

    private final void notifyDpepLifecyclePlugin(boolean hidden) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            FlutterEngine flutterEngine = getFlutterEngine();
            if (flutterEngine == null) {
                String simpleName = getClass().getSimpleName();
                StringBuilder sb = new StringBuilder();
                sb.append(simpleName);
                sb.append(": flutterEngine is null, cannot notify plugin");
                return;
            }
            qk.a aVar = flutterEngine.getPlugins().get(qk.a.class);
            Unit unit = null;
            qk.a aVar2 = aVar instanceof qk.a ? aVar : null;
            if (aVar2 != null) {
                aVar2.a(this, hidden);
                unit = Unit.INSTANCE;
            }
            obj = Result.constructor-impl(unit);
            Throwable th = Result.exceptionOrNull-impl(obj);
            if (th != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Failed to notify dpep_lifecycle plugin: ");
                sb2.append(th);
                getCrashHelper$flutter_ref_commons_lib_release().recordHandledException(new Exception("notifyDpepLifecyclePlugin failed | fragment=" + getClass().getSimpleName() + " | hidden=" + hidden, th));
            }
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(BaseFlutterFragment baseFlutterFragment, View view) {
        q qVar = baseFlutterFragment.insetsForwarder;
        r rVarRequireActivity = baseFlutterFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        e0 viewLifecycleOwner = baseFlutterFragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        qVar.f(view, rVarRequireActivity, viewLifecycleOwner);
    }

    private final void trackPage() {
        getAnalyticsHelper$flutter_ref_commons_lib_release().d(getAnalyticsPageName(), getClass().getSimpleName(), getAnalyticsHelper$flutter_ref_commons_lib_release().r());
    }

    @NotNull
    public final k getAnalyticsHelper$flutter_ref_commons_lib_release() {
        k kVar = this.analyticsHelper;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
        return null;
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Nullable
    public String getCachedEngineId() {
        Object cachedEngineId;
        try {
            Result.Companion companion = Result.Companion;
            final String cachedEngineId2 = super.getCachedEngineId();
            if (cachedEngineId2 != null && !getFlutterEngineManager$flutter_ref_commons_lib_release().hasCachedEngine(cachedEngineId2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Cached engine missing for id=");
                sb.append(cachedEngineId2);
                sb.append(", recreating (AEXP-8251 workaround)");
                String str = this.dartEntryPoint;
                if (str != null) {
                    getFlutterEngineManager$flutter_ref_commons_lib_release().createEngine(cachedEngineId2, str, this.initialRoute, new Function1() { // from class: com.disney.wdpro.flutter.commons.fragments.b
                        public final Object invoke(Object obj) {
                            return BaseFlutterFragment.getCachedEngineId$lambda$0$0$0$0(this.a, cachedEngineId2, (FlutterEngine) obj);
                        }
                    });
                }
            }
            cachedEngineId = Result.constructor-impl(super.getCachedEngineId());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            cachedEngineId = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(cachedEngineId);
        if (th2 != null) {
            String message = th2.getMessage();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Error in getCachedEngineId: ");
            sb2.append(message);
            o crashHelper$flutter_ref_commons_lib_release = getCrashHelper$flutter_ref_commons_lib_release();
            String simpleName = getClass().getSimpleName();
            String str2 = this.dartEntryPoint;
            if (str2 == null) {
                str2 = "unknown";
            }
            crashHelper$flutter_ref_commons_lib_release.recordHandledException(new Exception("getCachedEngineId failed | fragment=" + simpleName + " | dartEntryPoint=" + str2, th2));
        }
        if (Result.exceptionOrNull-impl(cachedEngineId) != null) {
            cachedEngineId = super.getCachedEngineId();
        }
        return (String) cachedEngineId;
    }

    @NotNull
    public final o getCrashHelper$flutter_ref_commons_lib_release() {
        o oVar = this.crashHelper;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
        return null;
    }

    @NotNull
    public final FlutterParkEngineManager getFlutterEngineManager$flutter_ref_commons_lib_release() {
        FlutterParkEngineManager flutterParkEngineManager = this.flutterEngineManager;
        if (flutterParkEngineManager != null) {
            return flutterParkEngineManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("flutterEngineManager");
        return null;
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        dagger.android.support.a.b(this);
        ensureEngineExistsForAttach();
        super.onAttach(context);
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        this.dartEntryPoint = arguments != null ? arguments.getString(yo.a.DART_ENTRY_POINT) : null;
        Bundle arguments2 = getArguments();
        this.initialRoute = arguments2 != null ? arguments2.getString(yo.a.INITIAL_ROUTE) : null;
    }

    public void onHiddenChanged(boolean hidden) {
        String simpleName = getClass().getSimpleName();
        StringBuilder sb = new StringBuilder();
        sb.append("BaseFlutterFragment.onHiddenChanged: ");
        sb.append(simpleName);
        sb.append(", hidden=");
        sb.append(hidden);
        super/*androidx.fragment.app.Fragment*/.onHiddenChanged(hidden);
        notifyDpepLifecyclePlugin(hidden);
        if (hidden) {
            return;
        }
        trackPage();
    }

    public void onResume() {
        super.onResume();
        if (isHidden()) {
            return;
        }
        trackPage();
    }

    public void onViewCreated(@NotNull final View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        view.post(new Runnable() { // from class: com.disney.wdpro.flutter.commons.fragments.a
            @Override // java.lang.Runnable
            public final void run() {
                BaseFlutterFragment.onViewCreated$lambda$0(this.a, view);
            }
        });
    }

    public final void setAnalyticsHelper$flutter_ref_commons_lib_release(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.analyticsHelper = kVar;
    }

    public final void setCrashHelper$flutter_ref_commons_lib_release(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "<set-?>");
        this.crashHelper = oVar;
    }

    public final void setFlutterEngineManager$flutter_ref_commons_lib_release(@NotNull FlutterParkEngineManager flutterParkEngineManager) {
        Intrinsics.checkNotNullParameter(flutterParkEngineManager, "<set-?>");
        this.flutterEngineManager = flutterParkEngineManager;
    }
}
