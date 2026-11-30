package com.disney.id.android.core.deviceregistration;

import com.couchbase.lite.internal.core.C4Constants;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/id/android/core/deviceregistration/Defaults;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "PLATFORM", C4Constants.LogDomain.DEFAULT, "BROWSER_NAME", "SDK_INSTALL_ID", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class Defaults {
    public static final int $stable = 0;

    @NotNull
    public static final String BROWSER_NAME = "chrome";

    @NotNull
    public static final Defaults INSTANCE = new Defaults();

    @NotNull
    public static final String PLATFORM = "Android";

    @NotNull
    public static final String SDK_INSTALL_ID = "sdk.install.id";

    private Defaults() {
    }
}
