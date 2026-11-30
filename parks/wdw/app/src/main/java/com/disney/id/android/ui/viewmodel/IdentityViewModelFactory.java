package com.disney.id.android.ui.viewmodel;

import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.telemetry.TelemetryEventKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\u00028\u0000\"\b\b\u0000\u0010\r*\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0012R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/id/android/ui/viewmodel/IdentityViewModelFactory;", "Landroidx/lifecycle/u1$d;", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "apiEventKey", "launchEventKey", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "identityOptions", C4Constants.LogDomain.DEFAULT, "pageUrl", "ppuDataJSON", "<init>", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Ljava/lang/String;Ljava/lang/String;)V", "Landroidx/lifecycle/r1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/r1;", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "Ljava/lang/String;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class IdentityViewModelFactory extends u1.d {
    public static final int $stable = 8;

    @Nullable
    private final TelemetryEventKey apiEventKey;

    @Nullable
    private final IdentityOptions identityOptions;

    @Nullable
    private final TelemetryEventKey launchEventKey;

    @NotNull
    private final String pageUrl;

    @Nullable
    private final String ppuDataJSON;

    public IdentityViewModelFactory(@Nullable TelemetryEventKey telemetryEventKey, @Nullable TelemetryEventKey telemetryEventKey2, @Nullable IdentityOptions identityOptions, @NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "pageUrl");
        this.apiEventKey = telemetryEventKey;
        this.launchEventKey = telemetryEventKey2;
        this.identityOptions = identityOptions;
        this.pageUrl = str;
        this.ppuDataJSON = str2;
    }

    @NotNull
    public <T extends r1> T create(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new IdentityViewModel(this.apiEventKey, this.launchEventKey, this.identityOptions, this.pageUrl, this.ppuDataJSON);
    }
}
