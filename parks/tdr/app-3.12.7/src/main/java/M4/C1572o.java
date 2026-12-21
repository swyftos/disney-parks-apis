package M4;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: M4.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1572o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f8412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f8413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final T5.c f8414c;

    C1572o(Map map, Map map2, T5.c cVar) {
        this.f8412a = map;
        this.f8413b = map2;
        this.f8414c = cVar;
    }

    public final byte[] a(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new C1551l(byteArrayOutputStream, this.f8412a, this.f8413b, this.f8414c).j(obj);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
