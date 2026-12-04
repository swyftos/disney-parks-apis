package M5;

import L5.C0223g;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;

/* JADX INFO: compiled from: QueueFileLogStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class f implements M5.a {
    private static final Charset d = Charset.forName("UTF-8");
    private final File a;
    private final int b;
    private e c;

    /* JADX INFO: compiled from: QueueFileLogStore.java */
    class a implements e.d {
        final /* synthetic */ byte[] a;
        final /* synthetic */ int[] b;

        a(byte[] bArr, int[] iArr) {
            this.a = bArr;
            this.b = iArr;
        }

        @Override // M5.e.d
        public void a(InputStream inputStream, int i) throws IOException {
            try {
                inputStream.read(this.a, this.b[0], i);
                int[] iArr = this.b;
                iArr[0] = iArr[0] + i;
            } finally {
                inputStream.close();
            }
        }
    }

    /* JADX INFO: compiled from: QueueFileLogStore.java */
    private static class b {
        public final byte[] a;
        public final int b;

        b(byte[] bArr, int i) {
            this.a = bArr;
            this.b = i;
        }
    }

    f(File file, int i) {
        this.a = file;
        this.b = i;
    }

    private void f(long j, String str) {
        if (this.c == null) {
            return;
        }
        if (str == null) {
            str = "null";
        }
        try {
            int i = this.b / 4;
            if (str.length() > i) {
                str = "..." + str.substring(str.length() - i);
            }
            this.c.k(String.format(Locale.US, "%d %s%n", Long.valueOf(j), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(d));
            while (!this.c.R() && this.c.K0() > this.b) {
                this.c.q0();
            }
        } catch (IOException e) {
            I5.f.f().e("There was a problem writing to the Crashlytics log.", e);
        }
    }

    private b g() {
        if (!this.a.exists()) {
            return null;
        }
        h();
        e eVar = this.c;
        if (eVar == null) {
            return null;
        }
        int[] iArr = {0};
        byte[] bArr = new byte[eVar.K0()];
        try {
            this.c.P(new a(bArr, iArr));
        } catch (IOException e) {
            I5.f.f().e("A problem occurred while reading the Crashlytics log file.", e);
        }
        return new b(bArr, iArr[0]);
    }

    private void h() {
        if (this.c == null) {
            try {
                this.c = new e(this.a);
            } catch (IOException e) {
                I5.f.f().e("Could not open log file: " + this.a, e);
            }
        }
    }

    @Override // M5.a
    public void a() {
        C0223g.e(this.c, "There was a problem closing the Crashlytics log file.");
        this.c = null;
    }

    @Override // M5.a
    public String b() {
        byte[] bArrC = c();
        if (bArrC != null) {
            return new String(bArrC, d);
        }
        return null;
    }

    @Override // M5.a
    public byte[] c() {
        b bVarG = g();
        if (bVarG == null) {
            return null;
        }
        int i = bVarG.b;
        byte[] bArr = new byte[i];
        System.arraycopy(bVarG.a, 0, bArr, 0, i);
        return bArr;
    }

    @Override // M5.a
    public void d() {
        a();
        this.a.delete();
    }

    @Override // M5.a
    public void e(long j, String str) {
        h();
        f(j, str);
    }
}
