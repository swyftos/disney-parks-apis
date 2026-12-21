package p165m6;

import com.google.gson.JsonIOException;
import java.io.IOException;
import p229r6.b;
import p229r6.c;

/* JADX INFO: compiled from: TypeAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class v<T> {

    /* JADX INFO: compiled from: TypeAdapter.java */
    class a extends v<T> {
        a() {
        }

        @Override // p165m6.v
        public T b(p229r6.a aVar) throws IOException {
            if (aVar.N0() != b.NULL) {
                return (T) v.this.b(aVar);
            }
            aVar.G0();
            return null;
        }

        @Override // p165m6.v
        public void d(c cVar, T t10) throws IOException {
            if (t10 == null) {
                cVar.W();
            } else {
                v.this.d(cVar, t10);
            }
        }
    }

    public final v<T> a() {
        return new a();
    }

    public abstract T b(p229r6.a aVar) throws IOException;

    public final k c(T t10) {
        try {
            com.google.gson.internal.bind.c cVar = new com.google.gson.internal.bind.c();
            d(cVar, t10);
            return cVar.Z0();
        } catch (IOException e10) {
            throw new JsonIOException(e10);
        }
    }

    public abstract void d(c cVar, T t10) throws IOException;
}
