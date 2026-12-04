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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AssetManager f11882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f11883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i.c f11884c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final File f11886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f11887f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f11888g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f11889h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private d[] f11891j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private byte[] f11892k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f11890i = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f11885d = d();

    public c(AssetManager assetManager, Executor executor, i.c cVar, String str, String str2, String str3, File file) {
        this.f11882a = assetManager;
        this.f11883b = executor;
        this.f11884c = cVar;
        this.f11887f = str;
        this.f11888g = str2;
        this.f11889h = str3;
        this.f11886e = file;
    }

    private c b(d[] dVarArr, byte[] bArr) {
        try {
            InputStream inputStreamG = g(this.f11882a, this.f11889h);
            if (inputStreamG == null) {
                if (inputStreamG != null) {
                    inputStreamG.close();
                }
                return null;
            }
            try {
                this.f11891j = n.q(inputStreamG, n.o(inputStreamG, n.f11920b), bArr, dVarArr);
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
        } catch (FileNotFoundException e5) {
            this.f11884c.a(9, e5);
        } catch (IOException e6) {
            this.f11884c.a(7, e6);
        } catch (IllegalStateException e7) {
            this.f11891j = null;
            this.f11884c.a(8, e7);
        }
    }

    private void c() {
        if (!this.f11890i) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    private static byte[] d() {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 > 34) {
            return null;
        }
        switch (i5) {
            case 30:
                return p.f11932b;
            case 31:
            case 32:
            case 33:
            case 34:
                return p.f11931a;
            default:
                return null;
        }
    }

    private InputStream f(AssetManager assetManager) {
        try {
            return g(assetManager, this.f11888g);
        } catch (FileNotFoundException e5) {
            this.f11884c.a(6, e5);
            return null;
        } catch (IOException e6) {
            this.f11884c.a(7, e6);
            return null;
        }
    }

    private InputStream g(AssetManager assetManager, String str) throws IOException {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e5) {
            String message = e5.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f11884c.b(5, null);
            }
            return null;
        }
    }

    private d[] i(InputStream inputStream) {
        try {
            try {
                try {
                    try {
                        d[] dVarArrW = n.w(inputStream, n.o(inputStream, n.f11919a), this.f11887f);
                        try {
                            return dVarArrW;
                        } catch (IOException e5) {
                            return dVarArrW;
                        }
                    } catch (IOException e6) {
                        this.f11884c.a(7, e6);
                        return null;
                    }
                } catch (IllegalStateException e7) {
                    this.f11884c.a(8, e7);
                    inputStream.close();
                    return null;
                }
            } catch (IOException e8) {
                this.f11884c.a(7, e8);
                inputStream.close();
                return null;
            }
        } finally {
            try {
                inputStream.close();
            } catch (IOException e9) {
                this.f11884c.a(7, e9);
            }
        }
    }

    private static boolean j() {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 > 34) {
            return false;
        }
        switch (i5) {
            case 31:
            case 32:
            case 33:
            case 34:
                return true;
            default:
                return false;
        }
    }

    private void k(final int i5, final Object obj) {
        this.f11883b.execute(new Runnable() { // from class: androidx.profileinstaller.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f11879a.f11884c.a(i5, obj);
            }
        });
    }

    public boolean e() {
        if (this.f11885d == null) {
            k(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!this.f11886e.exists()) {
            try {
                this.f11886e.createNewFile();
            } catch (IOException unused) {
                k(4, null);
                return false;
            }
        } else if (!this.f11886e.canWrite()) {
            k(4, null);
            return false;
        }
        this.f11890i = true;
        return true;
    }

    public c h() {
        c cVarB;
        c();
        if (this.f11885d != null) {
            InputStream inputStreamF = f(this.f11882a);
            if (inputStreamF != null) {
                this.f11891j = i(inputStreamF);
            }
            d[] dVarArr = this.f11891j;
            if (dVarArr != null && j() && (cVarB = b(dVarArr, this.f11885d)) != null) {
                return cVarB;
            }
        }
        return this;
    }

    public c l() {
        d[] dVarArr = this.f11891j;
        byte[] bArr = this.f11885d;
        if (dVarArr != null && bArr != null) {
            c();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    n.E(byteArrayOutputStream, bArr);
                    if (!n.B(byteArrayOutputStream, bArr, dVarArr)) {
                        this.f11884c.a(5, null);
                        this.f11891j = null;
                        byteArrayOutputStream.close();
                        return this;
                    }
                    this.f11892k = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    this.f11891j = null;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e5) {
                this.f11884c.a(7, e5);
            } catch (IllegalStateException e6) {
                this.f11884c.a(8, e6);
            }
        }
        return this;
    }

    public boolean m() {
        byte[] bArr = this.f11892k;
        if (bArr == null) {
            return false;
        }
        c();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.f11886e);
                    try {
                        e.l(byteArrayInputStream, fileOutputStream);
                        k(1, null);
                        fileOutputStream.close();
                        byteArrayInputStream.close();
                        this.f11892k = null;
                        this.f11891j = null;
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
                this.f11892k = null;
                this.f11891j = null;
                throw th5;
            }
        } catch (FileNotFoundException e5) {
            k(6, e5);
            this.f11892k = null;
            this.f11891j = null;
            return false;
        } catch (IOException e6) {
            k(7, e6);
            this.f11892k = null;
            this.f11891j = null;
            return false;
        }
    }
}
