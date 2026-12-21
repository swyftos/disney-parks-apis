package L4;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f5688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f5689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final T5.c f5690c;

    P0(Map map, Map map2, T5.c cVar) {
        this.f5688a = map;
        this.f5689b = map2;
        this.f5690c = cVar;
    }

    public final byte[] a(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new M0(byteArrayOutputStream, this.f5688a, this.f5689b, this.f5690c).j(obj);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
