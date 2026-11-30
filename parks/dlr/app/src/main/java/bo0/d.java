package bo0;

import bo0.d;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.file.OpenOption;
import java.util.function.IntUnaryOperator;

/* JADX INFO: loaded from: classes34.dex */
public abstract class d<T, B extends d<T, B>> extends b<T, B> {
    private static final OpenOption[] j = co0.b.j;
    private int b = 8192;
    private int c = 8192;
    private int d = Integer.MAX_VALUE;
    private Charset e = Charset.defaultCharset();
    private Charset f = Charset.defaultCharset();
    private OpenOption[] g = j;
    private final IntUnaryOperator h;
    private IntUnaryOperator i;

    public d() {
        IntUnaryOperator intUnaryOperator = new IntUnaryOperator() { // from class: bo0.c
            @Override // java.util.function.IntUnaryOperator
            public final int applyAsInt(int i) {
                return d.f(this.a, i);
            }
        };
        this.h = intUnaryOperator;
        this.i = intUnaryOperator;
    }

    public static /* synthetic */ int f(d dVar, int i) {
        int i2 = dVar.d;
        return i > i2 ? dVar.j(i, i2) : i;
    }

    private int j(int i, int i2) {
        throw new IllegalArgumentException(String.format("Request %,d exceeds maximum %,d", Integer.valueOf(i), Integer.valueOf(i2)));
    }

    public int g() {
        return this.b;
    }

    public InputStream h() throws IOException {
        return b().d(i());
    }

    public OpenOption[] i() {
        return this.g;
    }
}
