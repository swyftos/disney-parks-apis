package F6;

import W4.AbstractC2002j;
import androidx.p013lifecycle.AbstractC2335h;
import androidx.p013lifecycle.InterfaceC2339l;
import androidx.p013lifecycle.v;
import java.io.Closeable;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface a extends Closeable, InterfaceC2339l, p292w4.b {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    @v(AbstractC2335h.a.ON_DESTROY)
    void close();

    AbstractC2002j<List<G6.a>> e0(J6.a aVar);
}
