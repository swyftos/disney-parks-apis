package K6;

import android.os.SystemClock;
import com.google.android.gms.common.internal.C2604i;
import com.google.android.gms.common.internal.C2608m;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C2604i f4903c = new C2604i("StreamingFormatChecker", "");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedList f4904a = new LinkedList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f4905b = -1;

    public void a(J6.a aVar) {
        if (aVar.e() != -1) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f4904a.add(Long.valueOf(jElapsedRealtime));
        if (this.f4904a.size() > 5) {
            this.f4904a.removeFirst();
        }
        if (this.f4904a.size() != 5 || jElapsedRealtime - ((Long) C2608m.l((Long) this.f4904a.peekFirst())).longValue() >= 5000) {
            return;
        }
        long j10 = this.f4905b;
        if (j10 == -1 || jElapsedRealtime - j10 >= TimeUnit.SECONDS.toMillis(5L)) {
            this.f4905b = jElapsedRealtime;
            f4903c.f("StreamingFormatChecker", "ML Kit has detected that you seem to pass camera frames to the detector as a Bitmap object. This is inefficient. Please use YUV_420_888 format for camera2 API or NV21 format for (legacy) camera API and directly pass down the byte array to ML Kit.");
        }
    }
}
