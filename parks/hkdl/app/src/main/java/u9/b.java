package u9;

import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b {
    private final c[] a;
    private final String b;
    private final byte[] c;
    private final int d;

    public b(String str, c[] cVarArr) {
        this.b = str;
        this.c = null;
        this.a = cVarArr;
        this.d = 0;
    }

    private void a(int i) {
        if (i == this.d) {
            return;
        }
        throw new IllegalStateException("Wrong data accessor type detected. " + c(this.d) + " expected, but got " + c(i));
    }

    private String c(int i) {
        if (i != 0) {
            return i != 1 ? "Unknown" : "ArrayBuffer";
        }
        return "String";
    }

    public String b() {
        a(0);
        return this.b;
    }

    public b(byte[] bArr, c[] cVarArr) {
        Objects.requireNonNull(bArr);
        this.c = bArr;
        this.b = null;
        this.a = cVarArr;
        this.d = 1;
    }
}
