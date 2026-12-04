package M4;

import X4.InterfaceC0762f;
import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.common.internal.C0817k;
import com.google.android.gms.common.internal.C0823q;
import com.google.android.gms.common.internal.C0825t;
import com.google.android.gms.common.internal.InterfaceC0824s;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class J9 {
    private final InterfaceC0824s a;
    private final AtomicLong b = new AtomicLong(-1);

    J9(Context context, String str) {
        this.a = com.google.android.gms.common.internal.r.b(context, C0825t.c().b("mlkit:vision").a());
    }

    public static J9 a(Context context) {
        return new J9(context, "mlkit:vision");
    }

    final /* synthetic */ void b(long j, Exception exc) {
        this.b.set(j);
    }

    public final synchronized void c(int i, int i2, long j, long j2) {
        AtomicLong atomicLong = this.b;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (atomicLong.get() != -1 && jElapsedRealtime - this.b.get() <= TimeUnit.MINUTES.toMillis(30L)) {
            return;
        }
        this.a.d(new C0823q(0, Arrays.asList(new C0817k(i, i2, 0, j, j2, null, null, 0, -1)))).d(new InterfaceC0762f() { // from class: M4.I9
            @Override // X4.InterfaceC0762f
            public final void b(Exception exc) {
                this.a.b(jElapsedRealtime, exc);
            }
        });
    }
}
