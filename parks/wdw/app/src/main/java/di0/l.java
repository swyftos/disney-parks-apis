package di0;

import com.newrelic.com.google.gson.o;
import com.newrelic.com.google.gson.t;
import ei0.n;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes4.dex */
public final class l {
    public static com.newrelic.com.google.gson.k a(ii0.a aVar) throws o {
        boolean z;
        try {
            try {
                aVar.z0();
                z = false;
                try {
                    return n.U.b(aVar);
                } catch (EOFException e) {
                    e = e;
                    if (z) {
                        return com.newrelic.com.google.gson.m.a;
                    }
                    throw new t(e);
                }
            } catch (EOFException e2) {
                e = e2;
                z = true;
            }
        } catch (ii0.d e3) {
            throw new t(e3);
        } catch (IOException e4) {
            throw new com.newrelic.com.google.gson.l(e4);
        } catch (NumberFormatException e5) {
            throw new t(e5);
        }
    }

    public static void b(com.newrelic.com.google.gson.k kVar, ii0.c cVar) throws IOException {
        n.U.d(cVar, kVar);
    }

    public static Writer c(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new a(appendable);
    }

    private static final class a extends Writer {
        private final Appendable a;
        private final C0017a b = new C0017a();

        /* JADX INFO: renamed from: di0.l$a$a, reason: collision with other inner class name */
        static class C0017a implements CharSequence {
            char[] a;

            C0017a() {
            }

            @Override // java.lang.CharSequence
            public char charAt(int i) {
                return this.a[i];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.a.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i, int i2) {
                return new String(this.a, i, i2 - i);
            }
        }

        a(Appendable appendable) {
            this.a = appendable;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) throws IOException {
            C0017a c0017a = this.b;
            c0017a.a = cArr;
            this.a.append(c0017a, i, i2 + i);
        }

        @Override // java.io.Writer
        public void write(int i) throws IOException {
            this.a.append((char) i);
        }
    }
}
