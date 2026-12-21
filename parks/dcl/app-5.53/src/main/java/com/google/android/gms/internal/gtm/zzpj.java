package com.google.android.gms.internal.gtm;

import java.io.PrintStream;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzpj extends zzpg {
    private final zzph zzavo = new zzph();

    zzpj() {
    }

    @Override // com.google.android.gms.internal.gtm.zzpg
    public final void zza(Throwable th, PrintStream printStream) {
        th.printStackTrace(printStream);
        List<Throwable> listZza = this.zzavo.zza(th, false);
        if (listZza == null) {
            return;
        }
        synchronized (listZza) {
            try {
                for (Throwable th2 : listZza) {
                    printStream.print("Suppressed: ");
                    th2.printStackTrace(printStream);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
