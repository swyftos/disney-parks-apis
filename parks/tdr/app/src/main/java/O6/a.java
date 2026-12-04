package O6;

import android.os.SystemClock;
import com.google.android.gms.common.internal.C0815i;
import com.google.android.gms.common.internal.C0819m;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class a {
    private static final C0815i c = new C0815i("StreamingFormatChecker", "");
    private final LinkedList a = new LinkedList();
    private long b = -1;

    public void a(N6.a aVar) {
        if (aVar.e() != -1) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.a.add(Long.valueOf(jElapsedRealtime));
        if (this.a.size() > 5) {
            this.a.removeFirst();
        }
        if (this.a.size() != 5 || jElapsedRealtime - ((Long) C0819m.l((Long) this.a.peekFirst())).longValue() >= 5000) {
            return;
        }
        long j = this.b;
        if (j == -1 || jElapsedRealtime - j >= TimeUnit.SECONDS.toMillis(5L)) {
            this.b = jElapsedRealtime;
            c.f("StreamingFormatChecker", "ML Kit has detected that you seem to pass camera frames to the detector as a Bitmap object. This is inefficient. Please use YUV_420_888 format for camera2 API or NV21 format for (legacy) camera API and directly pass down the byte array to ML Kit.");
        }
    }
}
