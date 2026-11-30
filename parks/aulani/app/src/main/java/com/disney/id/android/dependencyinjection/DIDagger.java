package com.disney.id.android.dependencyinjection;

import android.content.Context;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.configuration.IdentityConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DIDagger.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0010J\r\u0010\u0011\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0012J\u0015\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/id/android/dependencyinjection/DIDagger;", "", "<init>", "()V", "component", "Lcom/disney/id/android/dependencyinjection/DIComponent;", "testing", "", "resetComponent", "", "appContext", "Landroid/content/Context;", "identityConfig", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "defaultScope", "Lkotlinx/coroutines/CoroutineScope;", "resetComponent$IdentitySDK_release", "getComponent", "getComponent$IdentitySDK_release", "setComponent", "setComponent$IdentitySDK_release", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class DIDagger {
    private static DIComponent component;
    private static boolean testing;
    public static final DIDagger INSTANCE = new DIDagger();
    public static final int $stable = 8;

    private DIDagger() {
    }

    public final void resetComponent$IdentitySDK_release(Context appContext, IdentityConfig identityConfig, CoroutineScope defaultScope) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
        Intrinsics.checkNotNullParameter(defaultScope, "defaultScope");
        if (testing) {
            return;
        }
        component = DaggerDIComponent.builder().appContext(appContext).identityConfig(identityConfig).defaultScope(defaultScope).dIModule(new DIModule()).build();
    }

    public final DIComponent getComponent$IdentitySDK_release() {
        DIComponent dIComponent = component;
        if (dIComponent != null) {
            return dIComponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("component");
        return null;
    }

    public final void setComponent$IdentitySDK_release(DIComponent component2) {
        Intrinsics.checkNotNullParameter(component2, "component");
        testing = true;
        component = component2;
    }
}
