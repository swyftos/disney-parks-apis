package com.disney.id.android.core.recaptcha;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.BridgeResult;
import com.disney.id.android.model.Recaptcha;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.android.recaptcha.RecaptchaAction;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014J8\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH¦@¢\u0006\u0002\u0010\fJ4\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH¦@¢\u0006\u0002\u0010\u0013¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/core/recaptcha/RecaptchaProvider;", C4Constants.LogDomain.DEFAULT, "initialize", C4Constants.LogDomain.DEFAULT, "recaptcha", "Lcom/disney/id/android/model/Recaptcha;", BridgeResult.TIMEOUT, C4Constants.LogDomain.DEFAULT, "hasSessionProvider", C4Constants.LogDomain.DEFAULT, "parentEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "(Lcom/disney/id/android/model/Recaptcha;JZLcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "execute", "Lcom/disney/id/android/core/recaptcha/RecaptchaResult;", UXProxyConstants.InvisibleChallenge.SITE_KEY_KEY, C4Constants.LogDomain.DEFAULT, "action", "Lcom/google/android/recaptcha/RecaptchaAction;", "(Ljava/lang/String;Lcom/google/android/recaptcha/RecaptchaAction;JLcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface RecaptchaProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/id/android/core/recaptcha/RecaptchaProvider$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "DEFAULT_TIMEOUT", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final long DEFAULT_TIMEOUT = 10000;

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object execute$default(RecaptchaProvider recaptchaProvider, String str, RecaptchaAction recaptchaAction, long j, TelemetryEventKey telemetryEventKey, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: execute");
        }
        if ((i & 4) != 0) {
            j = 10000;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            telemetryEventKey = null;
        }
        return recaptchaProvider.execute(str, recaptchaAction, j2, telemetryEventKey, continuation);
    }

    static /* synthetic */ Object initialize$default(RecaptchaProvider recaptchaProvider, Recaptcha recaptcha, long j, boolean z, TelemetryEventKey telemetryEventKey, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initialize");
        }
        if ((i & 2) != 0) {
            j = 10000;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            telemetryEventKey = null;
        }
        return recaptchaProvider.initialize(recaptcha, j2, z2, telemetryEventKey, continuation);
    }

    @Nullable
    Object execute(@NotNull String str, @NotNull RecaptchaAction recaptchaAction, long j, @Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super RecaptchaResult> continuation);

    @Nullable
    Object initialize(@Nullable Recaptcha recaptcha, long j, boolean z, @Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super Unit> continuation);
}
