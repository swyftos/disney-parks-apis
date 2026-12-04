package p047q6;

import com.google.gson.JsonIOException;
import java.io.IOException;
import p064v6.b;
import p064v6.c;

/* JADX INFO: compiled from: TypeAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class v<T> {

    /* JADX INFO: compiled from: TypeAdapter.java */
    class a extends v<T> {
        a() {
        }

        @Override // p047q6.v
        public T b(p064v6.a aVar) throws IOException {
            if (aVar.U0() != b.NULL) {
                return (T) v.this.b(aVar);
            }
            aVar.F0();
            return null;
        }

        @Override // p047q6.v
        public void d(c cVar, T t) throws IOException {
            if (t == null) {
                cVar.Y();
            } else {
                v.this.d(cVar, t);
            }
        }
    }

    public final v<T> a() {
        return new a();
    }

    public abstract T b(p064v6.a aVar) throws IOException;

    public final k c(T t) {
        try {
            com.google.gson.internal.bind.c cVar = new com.google.gson.internal.bind.c();
            d(cVar, t);
            return cVar.Z0();
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }

    public abstract void d(c cVar, T t) throws IOException;
}
