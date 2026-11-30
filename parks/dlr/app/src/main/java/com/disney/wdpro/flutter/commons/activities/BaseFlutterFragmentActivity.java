package com.disney.wdpro.flutter.commons.activities;

import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.commons.q;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.support.activities.f;
import io.flutter.embedding.android.FlutterFragment;
import io.flutter.embedding.android.RenderMode;
import io.flutter.embedding.android.TransparencyMode;
import io.flutter.embedding.engine.FlutterEngine;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\u0003J/\u0010\u0010\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0017\u0010\u0003J=\u0010\u001d\u001a\u00020\u0007\"\n\b\u0000\u0010\u0018*\u0004\u0018\u00010\u00042\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f2\u0010\u0010\u001c\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u001bH\u0004¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010 \u001a\u00020\u001f8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010'\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u0010-\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00063"}, d2 = {"Lcom/disney/wdpro/flutter/commons/activities/BaseFlutterFragmentActivity;", "Lcom/disney/wdpro/support/activities/f;", "<init>", "()V", "Lio/flutter/embedding/android/FlutterFragment;", "getFlutterFragment", "()Lio/flutter/embedding/android/FlutterFragment;", "", "onPostResume", "", "requestCode", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "onUserLeaveHint", "onPause", "T", "route", "entrypoint", "Ljava/lang/Class;", "fragmentClass", "displayFlutterRoute", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)V", "Lcom/disney/wdpro/flutter/commons/FlutterParkEngineManager;", "flutterEngineManager", "Lcom/disney/wdpro/flutter/commons/FlutterParkEngineManager;", "getFlutterEngineManager$flutter_ref_commons_lib_release", "()Lcom/disney/wdpro/flutter/commons/FlutterParkEngineManager;", "setFlutterEngineManager$flutter_ref_commons_lib_release", "(Lcom/disney/wdpro/flutter/commons/FlutterParkEngineManager;)V", "Lio/flutter/embedding/engine/FlutterEngine;", "flutterEngine", "Lio/flutter/embedding/engine/FlutterEngine;", "getFlutterEngine", "()Lio/flutter/embedding/engine/FlutterEngine;", "setFlutterEngine", "(Lio/flutter/embedding/engine/FlutterEngine;)V", "cacheEngineId", "Ljava/lang/String;", "getCacheEngineId", "()Ljava/lang/String;", "setCacheEngineId", "(Ljava/lang/String;)V", "flutter-ref-commons-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseFlutterFragmentActivity extends f {

    @Nullable
    private String cacheEngineId;

    @Nullable
    private FlutterEngine flutterEngine;

    @Inject
    public FlutterParkEngineManager flutterEngineManager;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayFlutterRoute$lambda$0(BaseFlutterFragmentActivity baseFlutterFragmentActivity, String str, Class cls, String str2, String str3, FlutterEngine flutterEngine) {
        Intrinsics.checkNotNullParameter(flutterEngine, "engine");
        baseFlutterFragmentActivity.flutterEngine = flutterEngine;
        baseFlutterFragmentActivity.cacheEngineId = str;
        FlutterFragment flutterFragmentBuild = new FlutterFragment.CachedEngineFragmentBuilder(cls, str).renderMode(RenderMode.surface).transparencyMode(TransparencyMode.opaque).shouldAttachEngineToActivity(true).shouldDelayFirstAndroidViewDraw(true).destroyEngineWithFragment(false).shouldAutomaticallyHandleOnBackPressed(true).build();
        Intrinsics.checkNotNullExpressionValue(flutterFragmentBuild, "build(...)");
        Bundle arguments = flutterFragmentBuild.getArguments();
        if (arguments != null) {
            arguments.putString(yo.a.DART_ENTRY_POINT, str2);
        }
        Bundle arguments2 = flutterFragmentBuild.getArguments();
        if (arguments2 != null) {
            arguments2.putString(yo.a.INITIAL_ROUTE, str3);
        }
        ((d) baseFlutterFragmentActivity).navigator.v(flutterFragmentBuild).m().navigate();
        flutterEngine.getNavigationChannel().pushRoute(str3);
        return Unit.INSTANCE;
    }

    private final FlutterFragment getFlutterFragment() {
        FlutterFragment flutterFragmentN0 = getSupportFragmentManager().n0(q.fragment_container);
        if (flutterFragmentN0 instanceof FlutterFragment) {
            return flutterFragmentN0;
        }
        return null;
    }

    protected final <T extends FlutterFragment> void displayFlutterRoute(@NotNull final String route, @NotNull final String entrypoint, @NotNull final Class<? extends FlutterFragment> fragmentClass) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(entrypoint, "entrypoint");
        Intrinsics.checkNotNullParameter(fragmentClass, "fragmentClass");
        final String strB = yo.a.INSTANCE.b(route);
        getFlutterEngineManager$flutter_ref_commons_lib_release().createEngine(strB, entrypoint, route, new Function1() { // from class: com.disney.wdpro.flutter.commons.activities.a
            public final Object invoke(Object obj) {
                return BaseFlutterFragmentActivity.displayFlutterRoute$lambda$0(this.a, strB, fragmentClass, entrypoint, route, (FlutterEngine) obj);
            }
        });
    }

    @Nullable
    public final String getCacheEngineId() {
        return this.cacheEngineId;
    }

    @Nullable
    public final FlutterEngine getFlutterEngine() {
        return this.flutterEngine;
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

    protected void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super/*com.disney.wdpro.commons.d*/.onNewIntent(intent);
        FlutterFragment flutterFragment = getFlutterFragment();
        if (flutterFragment != null) {
            flutterFragment.onNewIntent(intent);
        }
    }

    protected void onPause() {
        super/*com.disney.wdpro.commons.d*/.onPause();
        getFlutterEngineManager$flutter_ref_commons_lib_release().cacheActiveEngine(this.flutterEngine, this.cacheEngineId);
    }

    protected void onPostResume() {
        super/*androidx.appcompat.app.d*/.onPostResume();
        FlutterFragment flutterFragment = getFlutterFragment();
        if (flutterFragment != null) {
            flutterFragment.onPostResume();
        }
    }

    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super/*androidx.fragment.app.r*/.onRequestPermissionsResult(requestCode, permissions, grantResults);
        FlutterFragment flutterFragment = getFlutterFragment();
        if (flutterFragment != null) {
            flutterFragment.onRequestPermissionsResult(requestCode, permissions, grantResults);
        }
    }

    protected void onUserLeaveHint() {
        super/*androidx.activity.s*/.onUserLeaveHint();
        FlutterFragment flutterFragment = getFlutterFragment();
        if (flutterFragment != null) {
            flutterFragment.onUserLeaveHint();
        }
    }

    public final void setCacheEngineId(@Nullable String str) {
        this.cacheEngineId = str;
    }

    public final void setFlutterEngine(@Nullable FlutterEngine flutterEngine) {
        this.flutterEngine = flutterEngine;
    }

    public final void setFlutterEngineManager$flutter_ref_commons_lib_release(@NotNull FlutterParkEngineManager flutterParkEngineManager) {
        Intrinsics.checkNotNullParameter(flutterParkEngineManager, "<set-?>");
        this.flutterEngineManager = flutterParkEngineManager;
    }
}
