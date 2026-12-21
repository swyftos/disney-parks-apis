package p190o6;

import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;
import p165m6.k;
import p229r6.c;

/* JADX INFO: compiled from: Streams.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class l {
    public static k a(p229r6.a aVar) throws JsonParseException {
        boolean z10;
        try {
            try {
                aVar.N0();
                z10 = false;
                try {
                    return TypeAdapters.f32205V.b(aVar);
                } catch (EOFException e10) {
                    e = e10;
                    if (z10) {
                        return p165m6.l.f47880a;
                    }
                    throw new JsonSyntaxException(e);
                }
            } catch (EOFException e11) {
                e = e11;
                z10 = true;
            }
        } catch (MalformedJsonException e12) {
            throw new JsonSyntaxException(e12);
        } catch (IOException e13) {
            throw new JsonIOException(e13);
        } catch (NumberFormatException e14) {
            throw new JsonSyntaxException(e14);
        }
    }

    public static void b(k kVar, c cVar) throws IOException {
        TypeAdapters.f32205V.d(cVar, kVar);
    }

    public static Writer c(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new a(appendable);
    }

    /* JADX INFO: compiled from: Streams.java */
    private static final class a extends Writer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Appendable f49514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C0460a f49515b = new C0460a();

        /* JADX INFO: renamed from: o6.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Streams.java */
        static class C0460a implements CharSequence {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            char[] f49516a;

            C0460a() {
            }

            @Override // java.lang.CharSequence
            public char charAt(int i10) {
                return this.f49516a[i10];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f49516a.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i10, int i11) {
                return new String(this.f49516a, i10, i11 - i10);
            }
        }

        a(Appendable appendable) {
            this.f49514a = appendable;
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i10, int i11) throws IOException {
            C0460a c0460a = this.f49515b;
            c0460a.f49516a = cArr;
            this.f49514a.append(c0460a, i10, i11 + i10);
        }

        @Override // java.io.Writer
        public void write(int i10) throws IOException {
            this.f49514a.append((char) i10);
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }
    }
}
