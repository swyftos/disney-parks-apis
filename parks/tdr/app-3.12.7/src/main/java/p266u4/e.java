package p266u4;

import android.net.Uri;
import android.util.LogPrinter;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@VisibleForTesting
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Uri f55011b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LogPrinter f55012a = new LogPrinter(4, "GA/LogCatTransport");

    static {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("uri");
        builder.authority("local");
        f55011b = builder.build();
    }
}
