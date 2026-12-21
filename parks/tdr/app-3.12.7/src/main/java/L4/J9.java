package L4;

import W4.InterfaceC1998f;
import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.common.internal.C2606k;
import com.google.android.gms.common.internal.C2612q;
import com.google.android.gms.common.internal.C2614t;
import com.google.android.gms.common.internal.InterfaceC2613s;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class J9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2613s f5623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicLong f5624b = new AtomicLong(-1);

    J9(Context context, String str) {
        this.f5623a = com.google.android.gms.common.internal.r.b(context, C2614t.c().b("mlkit:vision").a());
    }

    public static J9 a(Context context) {
        return new J9(context, "mlkit:vision");
    }

    final /* synthetic */ void b(long j10, Exception exc) {
        this.f5624b.set(j10);
    }

    public final synchronized void c(int i10, int i11, long j10, long j11) {
        AtomicLong atomicLong = this.f5624b;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (atomicLong.get() != -1 && jElapsedRealtime - this.f5624b.get() <= TimeUnit.MINUTES.toMillis(30L)) {
            return;
        }
        this.f5623a.c(new C2612q(0, Arrays.asList(new C2606k(i10, i11, 0, j10, j11, null, null, 0, -1)))).d(new InterfaceC1998f() { // from class: L4.I9
            @Override // W4.InterfaceC1998f
            public final void b(Exception exc) {
                this.f5607a.b(jElapsedRealtime, exc);
            }
        });
    }
}
