package com.braze.images;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.braze.lrucache.j;
import com.braze.support.BrazeLogger;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.lrucache.f f23983a;

    public a(File file) throws IOException {
        Pattern pattern = com.braze.lrucache.f.f24015o;
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else if (!file2.renameTo(file3)) {
                throw new IOException();
            }
        }
        com.braze.lrucache.f fVar = new com.braze.lrucache.f(file);
        if (fVar.f24019b.exists()) {
            try {
                fVar.c();
                fVar.b();
            } catch (IOException e10) {
                BrazeLogger.w(com.braze.lrucache.f.f24016p, "DiskLruCache " + file + " is corrupt: " + e10.getMessage() + ", removing");
                synchronized (fVar) {
                    try {
                        if (fVar.f24026i != null) {
                            Iterator it = new ArrayList(fVar.f24027j.values()).iterator();
                            while (it.hasNext()) {
                                com.braze.lrucache.d dVar = ((com.braze.lrucache.g) it.next()).f24035d;
                                if (dVar != null) {
                                    dVar.f24013d.a(dVar, false);
                                }
                            }
                            while (fVar.f24025h > fVar.f24023f) {
                                fVar.d((String) ((Map.Entry) fVar.f24027j.entrySet().iterator().next()).getKey());
                            }
                            fVar.f24026i.close();
                            fVar.f24026i = null;
                        }
                        j.a(fVar.f24018a);
                        file.mkdirs();
                        fVar = new com.braze.lrucache.f(file);
                        fVar.d();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } else {
            file.mkdirs();
            fVar = new com.braze.lrucache.f(file);
            fVar.d();
        }
        C4448t.e(fVar, "open(...)");
        this.f23983a = fVar;
    }

    public static final String c(String str, String str2) {
        return "Failed to load image from disk cache: " + str + "/" + str2;
    }

    public static final String d(String str, String str2) {
        return "Error while producing output stream or compressing bitmap for key " + str + " diskKey " + str2;
    }

    public final boolean a(final String key) {
        C4448t.f(key, "key");
        final String strValueOf = String.valueOf(key.hashCode());
        try {
            com.braze.lrucache.e eVarB = this.f23983a.b(strValueOf);
            boolean z10 = eVarB != null;
            Ia.b.a(eVarB, null);
            return z10;
        } catch (Throwable th) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, th, false, new Ka.a() { // from class: J2.r
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.images.a.a(key, strValueOf);
                }
            }, 4, (Object) null);
            return false;
        }
    }

    public final Bitmap b(final String key) {
        C4448t.f(key, "key");
        final String strValueOf = String.valueOf(key.hashCode());
        try {
            com.braze.lrucache.e eVarB = this.f23983a.b(strValueOf);
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(eVarB.f24014a[0]);
                Ia.b.a(eVarB, null);
                return bitmapDecodeStream;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Ia.b.a(eVarB, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.E, th3, false, new Ka.a() { // from class: J2.t
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.images.a.b(key, strValueOf);
                }
            }, 4, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: J2.u
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.images.a.c(key, strValueOf);
                }
            }, 7, (Object) null);
            return null;
        }
    }

    public static final String a(String str, String str2) {
        return "Error while retrieving disk for key " + str + " diskKey " + str2;
    }

    public final void a() {
        try {
            com.braze.lrucache.f fVar = this.f23983a;
            synchronized (fVar) {
                try {
                    if (fVar.f24026i == null) {
                        return;
                    }
                    Iterator it = new ArrayList(fVar.f24027j.values()).iterator();
                    while (it.hasNext()) {
                        com.braze.lrucache.d dVar = ((com.braze.lrucache.g) it.next()).f24035d;
                        if (dVar != null) {
                            dVar.f24013d.a(dVar, false);
                        }
                    }
                    while (fVar.f24025h > fVar.f24023f) {
                        fVar.d((String) ((Map.Entry) fVar.f24027j.entrySet().iterator().next()).getKey());
                    }
                    fVar.f24026i.close();
                    fVar.f24026i = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, th2, false, new Ka.a() { // from class: J2.q
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.images.a.b();
                }
            }, 4, (Object) null);
        }
    }

    public static final String b(String str, String str2) {
        return "Failed to get bitmap from disk cache for key " + str + " diskKey " + str2;
    }

    public static final String b() {
        return "Failed to shutdown disk cache";
    }

    public final void a(final String key, Bitmap bitmap) {
        C4448t.f(key, "key");
        C4448t.f(bitmap, "bitmap");
        final String strValueOf = String.valueOf(key.hashCode());
        try {
            com.braze.lrucache.d dVarA = this.f23983a.a(strValueOf);
            OutputStream outputStreamA = dVarA.a();
            try {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStreamA);
                outputStreamA.flush();
                G g10 = G.f62060a;
                Ia.b.a(outputStreamA, null);
                if (dVarA.f24012c) {
                    dVarA.f24013d.a(dVarA, false);
                    dVarA.f24013d.d(dVarA.f24010a.f24032a);
                } else {
                    dVarA.f24013d.a(dVarA, true);
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Ia.b.a(outputStreamA, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, th3, false, new Ka.a() { // from class: J2.s
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.images.a.d(key, strValueOf);
                }
            }, 4, (Object) null);
        }
    }
}
