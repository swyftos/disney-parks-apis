package com.disney.wdpro.eservices_ui.key.utils;

import android.content.Context;
import android.os.Vibrator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0003\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010\f\u001a\u00020\tR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/utils/VibrationUtils;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "vibrator", "Landroid/os/Vibrator;", "vibrate", "", "vibrationPattern", "", "cancelVibration", "Companion", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VibrationUtils {
    private static final int DO_NOT_REPEAT_VIBRATION = -1;

    @NotNull
    private final Vibrator vibrator;

    @Inject
    public VibrationUtils(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("vibrator");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        this.vibrator = (Vibrator) systemService;
    }

    public final void cancelVibration() {
        this.vibrator.cancel();
    }

    public final void vibrate(@Nullable long[] vibrationPattern) {
        this.vibrator.vibrate(vibrationPattern, -1);
    }
}
