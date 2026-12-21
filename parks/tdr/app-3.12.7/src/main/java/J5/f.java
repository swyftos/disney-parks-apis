package J5;

import I5.C0879g;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;

/* JADX INFO: compiled from: QueueFileLogStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class f implements J5.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Charset f4250d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f4251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f4253c;

    /* JADX INFO: compiled from: QueueFileLogStore.java */
    class a implements e.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ byte[] f4254a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int[] f4255b;

        a(byte[] bArr, int[] iArr) {
            this.f4254a = bArr;
            this.f4255b = iArr;
        }

        @Override // J5.e.d
        public void a(InputStream inputStream, int i10) throws IOException {
            try {
                inputStream.read(this.f4254a, this.f4255b[0], i10);
                int[] iArr = this.f4255b;
                iArr[0] = iArr[0] + i10;
            } finally {
                inputStream.close();
            }
        }
    }

    /* JADX INFO: compiled from: QueueFileLogStore.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f4257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4258b;

        b(byte[] bArr, int i10) {
            this.f4257a = bArr;
            this.f4258b = i10;
        }
    }

    f(File file, int i10) {
        this.f4251a = file;
        this.f4252b = i10;
    }

    private void f(long j10, String str) {
        if (this.f4253c == null) {
            return;
        }
        if (str == null) {
            str = "null";
        }
        try {
            int i10 = this.f4252b / 4;
            if (str.length() > i10) {
                str = "..." + str.substring(str.length() - i10);
            }
            this.f4253c.k(String.format(Locale.US, "%d %s%n", Long.valueOf(j10), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(f4250d));
            while (!this.f4253c.S() && this.f4253c.H0() > this.f4252b) {
                this.f4253c.m0();
            }
        } catch (IOException e10) {
            F5.f.f().e("There was a problem writing to the Crashlytics log.", e10);
        }
    }

    private b g() {
        if (!this.f4251a.exists()) {
            return null;
        }
        h();
        e eVar = this.f4253c;
        if (eVar == null) {
            return null;
        }
        int[] iArr = {0};
        byte[] bArr = new byte[eVar.H0()];
        try {
            this.f4253c.K(new a(bArr, iArr));
        } catch (IOException e10) {
            F5.f.f().e("A problem occurred while reading the Crashlytics log file.", e10);
        }
        return new b(bArr, iArr[0]);
    }

    private void h() {
        if (this.f4253c == null) {
            try {
                this.f4253c = new e(this.f4251a);
            } catch (IOException e10) {
                F5.f.f().e("Could not open log file: " + this.f4251a, e10);
            }
        }
    }

    @Override // J5.a
    public void a() {
        C0879g.e(this.f4253c, "There was a problem closing the Crashlytics log file.");
        this.f4253c = null;
    }

    @Override // J5.a
    public String b() {
        byte[] bArrC = c();
        if (bArrC != null) {
            return new String(bArrC, f4250d);
        }
        return null;
    }

    @Override // J5.a
    public byte[] c() {
        b bVarG = g();
        if (bVarG == null) {
            return null;
        }
        int i10 = bVarG.f4258b;
        byte[] bArr = new byte[i10];
        System.arraycopy(bVarG.f4257a, 0, bArr, 0, i10);
        return bArr;
    }

    @Override // J5.a
    public void d() {
        a();
        this.f4251a.delete();
    }

    @Override // J5.a
    public void e(long j10, String str) {
        h();
        f(j10, str);
    }
}
