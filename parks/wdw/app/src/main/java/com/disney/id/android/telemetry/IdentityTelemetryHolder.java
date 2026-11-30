package com.disney.id.android.telemetry;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.logging.LogCategory;
import com.disney.id.android.core.logging.Stumper;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0016R\"\u0010\u0004\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0006`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/id/android/telemetry/IdentityTelemetryHolder;", "Lcom/disney/id/android/telemetry/TelemetryHolder;", "<init>", "()V", "telemetry", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/disney/id/android/telemetry/Telemetry;", "Landroidx/lifecycle/AtomicReference;", "get", "set", C4Constants.LogDomain.DEFAULT, "telemetryObject", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class IdentityTelemetryHolder implements TelemetryHolder {

    @NotNull
    private static final String TAG = "IdentityTelemetryHolder";

    @NotNull
    private final AtomicReference<Telemetry> telemetry = new AtomicReference<>(null);
    public static final int $stable = 8;

    @Override // com.disney.id.android.telemetry.TelemetryHolder
    @Nullable
    public Telemetry get() {
        Telemetry telemetry = this.telemetry.get();
        if (telemetry != null) {
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Returning Telemetry from Memory", LogCategory.DEFAULT, null, 8, null);
            return telemetry;
        }
        Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "No Telemetry Found", LogCategory.DEFAULT, null, 8, null);
        return telemetry;
    }

    @Override // com.disney.id.android.telemetry.TelemetryHolder
    public void set(@Nullable Telemetry telemetryObject) {
        if (telemetryObject != null) {
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Storing Telemetry in Memory", LogCategory.DEFAULT, null, 8, null);
        } else {
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Removing Telemetry from Memory", LogCategory.DEFAULT, null, 8, null);
        }
        this.telemetry.set(telemetryObject);
    }
}
