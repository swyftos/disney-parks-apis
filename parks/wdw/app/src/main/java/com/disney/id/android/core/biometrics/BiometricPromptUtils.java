package com.disney.id.android.core.biometrics;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.extensions.ContextExtensionsKt;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.ui.BiometricActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s.f;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/id/android/core/biometrics/BiometricPromptUtils;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, C4Constants.LogDomain.DEFAULT, "loginId", BiometricActivity.EXTRA_LANGUAGE, "Ls/f$d;", "createPromptInfo", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ls/f$d;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class BiometricPromptUtils {
    public static final int $stable = 0;

    @NotNull
    public static final BiometricPromptUtils INSTANCE = new BiometricPromptUtils();

    private BiometricPromptUtils() {
    }

    @NotNull
    public final f.d createPromptInfo(@NotNull Context context, @Nullable String loginId, @NotNull String language) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(language, BiometricActivity.EXTRA_LANGUAGE);
        f.d dVarA = new f.d.a().e(ContextExtensionsKt.fromResource(context, uk.a.identity_fingerprint_dialog_sign_in, language)).c(loginId).b(false).d(ContextExtensionsKt.fromResource(context, uk.a.identity_fingerprint_dialog_cancel, language)).a();
        Intrinsics.checkNotNullExpressionValue(dVarA, "build(...)");
        return dVarA;
    }
}
