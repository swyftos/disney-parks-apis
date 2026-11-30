package com.disney.wdpro.dinecheckin.devtools.checkinwul;

import android.content.Context;
import com.disney.wdpro.dinecheckin.DineCheckInConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInWulDebugConfiguration;", "", "<init>", "()V", "mergeLocationIntoConfiguration", "", "context", "Landroid/content/Context;", "builder", "Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration$Builder;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckInWulDebugConfiguration {
    public static final int $stable = 0;

    @NotNull
    public static final CheckInWulDebugConfiguration INSTANCE = new CheckInWulDebugConfiguration();

    private CheckInWulDebugConfiguration() {
    }

    public final void mergeLocationIntoConfiguration(@NotNull Context context, @NotNull DineCheckInConfiguration.Builder builder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        CheckInAndWulSettingsStore checkInAndWulSettingsStore = new CheckInAndWulSettingsStore(applicationContext);
        builder.setLocationCoordinates(checkInAndWulSettingsStore.readAnchor()).setLocationOffsetMeters(checkInAndWulSettingsStore.readOffsetMeters()).setLocationOffsetBearingDegrees(checkInAndWulSettingsStore.readBearingDegrees());
    }
}
