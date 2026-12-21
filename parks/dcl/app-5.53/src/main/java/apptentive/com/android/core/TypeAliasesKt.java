package apptentive.com.android.core;

import java.util.Arrays;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: typeAliases.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\b\u001a\u00060\u0000j\u0002`\u0001H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\u000e\u001a\u00020\r2\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a!\u0010\u0012\u001a\u00020\u0011*\u00060\u0000j\u0002`\u00012\b\b\u0002\u0010\u0010\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0012\u0010\u0013*\u0018\b\u0007\u0010\u0016\"\b\u0012\u0004\u0012\u00020\u00150\u00142\b\u0012\u0004\u0012\u00020\u00150\u0014*\f\b\u0007\u0010\u0017\"\u00020\u00002\u00020\u0000¨\u0006\u0018"}, d2 = {"", "Lapptentive/com/android/core/TimeInterval;", "time", "", "toMilliseconds", "(D)J", "toSeconds", "(J)D", "getTimeSeconds", "()D", "", "getUtcOffset", "()I", "", "isInThePast", "(D)Z", "digits", "", "format", "(DI)Ljava/lang/String;", "Lkotlin/Function0;", "", "Callback", "TimeInterval", "apptentive-core_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class TypeAliasesKt {
    public static final long toMilliseconds(double d) {
        return (long) (d * ((double) 1000));
    }

    public static final double toSeconds(long j) {
        return j * 0.001d;
    }

    public static final double getTimeSeconds() {
        return toSeconds(System.currentTimeMillis());
    }

    public static final int getUtcOffset() {
        return TimeZone.getDefault().getOffset(System.currentTimeMillis()) / 1000;
    }

    public static final boolean isInThePast(double d) {
        return getTimeSeconds() > d;
    }

    public static final String format(double d, int i) {
        String str = String.format("%." + i + 'f', Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(this, *args)");
        return str;
    }

    public static /* synthetic */ String format$default(double d, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 3;
        }
        return format(d, i);
    }
}
