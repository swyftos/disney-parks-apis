package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DeviceProfileWriter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AssetManager f21234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f21235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i.c f21236c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final File f21238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f21239f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f21240g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f21241h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private d[] f21243j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private byte[] f21244k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f21242i = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f21237d = d();

    public c(AssetManager assetManager, Executor executor, i.c cVar, String str, String str2, String str3, File file) {
        this.f21234a = assetManager;
        this.f21235b = executor;
        this.f21236c = cVar;
        this.f21239f = str;
        this.f21240g = str2;
        this.f21241h = str3;
        this.f21238e = file;
    }

    private c b(d[] dVarArr, byte[] bArr) {
        try {
            InputStream inputStreamG = g(this.f21234a, this.f21241h);
            if (inputStreamG == null) {
                if (inputStreamG != null) {
                    inputStreamG.close();
                }
                return null;
            }
            try {
                this.f21243j = n.q(inputStreamG, n.o(inputStreamG, n.f21272b), bArr, dVarArr);
                inputStreamG.close();
                return this;
            } catch (Throwable th) {
                try {
                    inputStreamG.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (FileNotFoundException e10) {
            this.f21236c.a(9, e10);
        } catch (IOException e11) {
            this.f21236c.a(7, e11);
        } catch (IllegalStateException e12) {
            this.f21243j = null;
            this.f21236c.a(8, e12);
        }
    }

    private void c() {
        if (!this.f21242i) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    private static byte[] d() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 > 34) {
            return null;
        }
        switch (i10) {
            case 30:
                return p.f21284b;
            case 31:
            case 32:
            case 33:
            case 34:
                return p.f21283a;
            default:
                return null;
        }
    }

    private InputStream f(AssetManager assetManager) {
        try {
            return g(assetManager, this.f21240g);
        } catch (FileNotFoundException e10) {
            this.f21236c.a(6, e10);
            return null;
        } catch (IOException e11) {
            this.f21236c.a(7, e11);
            return null;
        }
    }

    private InputStream g(AssetManager assetManager, String str) throws IOException {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e10) {
            String message = e10.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f21236c.b(5, null);
            }
            return null;
        }
    }

    private d[] i(InputStream inputStream) {
        try {
            try {
                try {
                    try {
                        d[] dVarArrW = n.w(inputStream, n.o(inputStream, n.f21271a), this.f21239f);
                        try {
                            return dVarArrW;
                        } catch (IOException e10) {
                            return dVarArrW;
                        }
                    } catch (IOException e11) {
                        this.f21236c.a(7, e11);
                        return null;
                    }
                } catch (IllegalStateException e12) {
                    this.f21236c.a(8, e12);
                    inputStream.close();
                    return null;
                }
            } catch (IOException e13) {
                this.f21236c.a(7, e13);
                inputStream.close();
                return null;
            }
        } finally {
            try {
                inputStream.close();
            } catch (IOException e14) {
                this.f21236c.a(7, e14);
            }
        }
    }

    private static boolean j() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 > 34) {
            return false;
        }
        switch (i10) {
            case 31:
            case 32:
            case 33:
            case 34:
                return true;
            default:
                return false;
        }
    }

    private void k(final int i10, final Object obj) {
        this.f21235b.execute(new Runnable() { // from class: androidx.profileinstaller.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f21231a.f21236c.a(i10, obj);
            }
        });
    }

    public boolean e() {
        if (this.f21237d == null) {
            k(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!this.f21238e.exists()) {
            try {
                this.f21238e.createNewFile();
            } catch (IOException unused) {
                k(4, null);
                return false;
            }
        } else if (!this.f21238e.canWrite()) {
            k(4, null);
            return false;
        }
        this.f21242i = true;
        return true;
    }

    public c h() {
        c cVarB;
        c();
        if (this.f21237d != null) {
            InputStream inputStreamF = f(this.f21234a);
            if (inputStreamF != null) {
                this.f21243j = i(inputStreamF);
            }
            d[] dVarArr = this.f21243j;
            if (dVarArr != null && j() && (cVarB = b(dVarArr, this.f21237d)) != null) {
                return cVarB;
            }
        }
        return this;
    }

    public c l() {
        d[] dVarArr = this.f21243j;
        byte[] bArr = this.f21237d;
        if (dVarArr != null && bArr != null) {
            c();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    n.E(byteArrayOutputStream, bArr);
                    if (!n.B(byteArrayOutputStream, bArr, dVarArr)) {
                        this.f21236c.a(5, null);
                        this.f21243j = null;
                        byteArrayOutputStream.close();
                        return this;
                    }
                    this.f21244k = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    this.f21243j = null;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e10) {
                this.f21236c.a(7, e10);
            } catch (IllegalStateException e11) {
                this.f21236c.a(8, e11);
            }
        }
        return this;
    }

    public boolean m() {
        byte[] bArr = this.f21244k;
        if (bArr == null) {
            return false;
        }
        c();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.f21238e);
                    try {
                        e.l(byteArrayInputStream, fileOutputStream);
                        k(1, null);
                        fileOutputStream.close();
                        byteArrayInputStream.close();
                        this.f21244k = null;
                        this.f21243j = null;
                        return true;
                    } catch (Throwable th) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                this.f21244k = null;
                this.f21243j = null;
                throw th5;
            }
        } catch (FileNotFoundException e10) {
            k(6, e10);
            this.f21244k = null;
            this.f21243j = null;
            return false;
        } catch (IOException e11) {
            k(7, e11);
            this.f21244k = null;
            this.f21243j = null;
            return false;
        }
    }
}
