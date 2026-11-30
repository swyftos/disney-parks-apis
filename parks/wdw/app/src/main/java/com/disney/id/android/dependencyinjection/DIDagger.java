package com.disney.id.android.dependencyinjection;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.configuration.IdentityConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0011\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0012\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/id/android/dependencyinjection/DIDagger;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Landroid/content/Context;", "appContext", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "identityConfig", "Lkotlinx/coroutines/p0;", "defaultScope", C4Constants.LogDomain.DEFAULT, "resetComponent$IdentitySDK_release", "(Landroid/content/Context;Lcom/disney/id/android/core/configuration/IdentityConfig;Lkotlinx/coroutines/p0;)V", "resetComponent", "Lcom/disney/id/android/dependencyinjection/DIComponent;", "getComponent$IdentitySDK_release", "()Lcom/disney/id/android/dependencyinjection/DIComponent;", "getComponent", "component", "setComponent$IdentitySDK_release", "(Lcom/disney/id/android/dependencyinjection/DIComponent;)V", "setComponent", "Lcom/disney/id/android/dependencyinjection/DIComponent;", C4Constants.LogDomain.DEFAULT, "testing", "Z", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DIDagger {
    private static DIComponent component;
    private static boolean testing;

    @NotNull
    public static final DIDagger INSTANCE = new DIDagger();
    public static final int $stable = 8;

    private DIDagger() {
    }

    @NotNull
    public final DIComponent getComponent$IdentitySDK_release() {
        DIComponent dIComponent = component;
        if (dIComponent != null) {
            return dIComponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("component");
        return null;
    }

    public final void resetComponent$IdentitySDK_release(@NotNull Context appContext, @NotNull IdentityConfig identityConfig, @NotNull p0 defaultScope) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
        Intrinsics.checkNotNullParameter(defaultScope, "defaultScope");
        if (testing) {
            return;
        }
        component = DaggerDIComponent.builder().appContext(appContext).identityConfig(identityConfig).defaultScope(defaultScope).dIModule(new DIModule()).build();
    }

    public final void setComponent$IdentitySDK_release(@NotNull DIComponent component2) {
        Intrinsics.checkNotNullParameter(component2, "component");
        testing = true;
        component = component2;
    }
}
