package com.disney.id.android.bridge;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.telemetry.TelemetryEventKey;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b`\u0018\u00002\u00020\u0001J\u000e\u0010\u000e\u001a\u00020\u000fH¦@¢\u0006\u0002\u0010\u0010J\b\u0010\u0011\u001a\u00020\u000fH&J\b\u0010\u0012\u001a\u00020\u000fH&J\u001e\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H¦@¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\u001aJ\u000e\u0010\u001b\u001a\u00020\u000fH¦@¢\u0006\u0002\u0010\u0010J\u0012\u0010\u001c\u001a\u00020\u00152\b\b\u0002\u0010\u001d\u001a\u00020\u0015H&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/disney/id/android/bridge/JavascriptBridgeListener;", C4Constants.LogDomain.DEFAULT, "apiEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "getApiEventKey", "()Lcom/disney/id/android/telemetry/TelemetryEventKey;", "identityOptions", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "getIdentityOptions", "()Lcom/disney/id/android/core/configuration/IdentityOptions;", "ppuDataJSON", C4Constants.LogDomain.DEFAULT, "getPpuDataJSON", "()Ljava/lang/String;", "pageReady", C4Constants.LogDomain.DEFAULT, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showLoader", "hideLoader", "setCloseBehavior", "showClose", C4Constants.LogDomain.DEFAULT, "preventBack", "(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openUrl", "url", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "complete", "isBiometricsInitialized", "ssoExchangeEnabled", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface JavascriptBridgeListener {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DefaultImpls {
    }

    static /* synthetic */ boolean isBiometricsInitialized$default(JavascriptBridgeListener javascriptBridgeListener, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isBiometricsInitialized");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        return javascriptBridgeListener.isBiometricsInitialized(z);
    }

    @Nullable
    Object complete(@NotNull Continuation<? super Unit> continuation);

    @Nullable
    TelemetryEventKey getApiEventKey();

    @Nullable
    IdentityOptions getIdentityOptions();

    @Nullable
    String getPpuDataJSON();

    void hideLoader();

    boolean isBiometricsInitialized(boolean ssoExchangeEnabled);

    @Nullable
    Object openUrl(@NotNull String str, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object pageReady(@NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object setCloseBehavior(boolean z, boolean z2, @NotNull Continuation<? super Unit> continuation);

    void showLoader();
}
