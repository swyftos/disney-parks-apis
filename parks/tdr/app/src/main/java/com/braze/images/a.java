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
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.lrucache.f f14505a;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public a(File file) throws NoWhenBranchMatchedException, IOException {
        Pattern pattern = com.braze.lrucache.f.f14537o;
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
        if (fVar.f14541b.exists()) {
            try {
                fVar.c();
                fVar.b();
            } catch (IOException e5) {
                BrazeLogger.w(com.braze.lrucache.f.f14538p, "DiskLruCache " + file + " is corrupt: " + e5.getMessage() + ", removing");
                synchronized (fVar) {
                    try {
                        if (fVar.f14548i != null) {
                            Iterator it = new ArrayList(fVar.f14549j.values()).iterator();
                            while (it.hasNext()) {
                                com.braze.lrucache.d dVar = ((com.braze.lrucache.g) it.next()).f14557d;
                                if (dVar != null) {
                                    dVar.f14535d.a(dVar, false);
                                }
                            }
                            while (fVar.f14547h > fVar.f14545f) {
                                fVar.d((String) ((Map.Entry) fVar.f14549j.entrySet().iterator().next()).getKey());
                            }
                            fVar.f14548i.close();
                            fVar.f14548i = null;
                        }
                        j.a(fVar.f14540a);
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
        t.e(fVar, "open(...)");
        this.f14505a = fVar;
    }

    public static final String c(String str, String str2) {
        return "Failed to load image from disk cache: " + str + "/" + str2;
    }

    public static final String d(String str, String str2) {
        return "Error while producing output stream or compressing bitmap for key " + str + " diskKey " + str2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean a(final String str) throws NoWhenBranchMatchedException {
        t.f(str, "key");
        final String strValueOf = String.valueOf(str.hashCode());
        try {
            com.braze.lrucache.e eVarB = this.f14505a.b(strValueOf);
            boolean z4 = eVarB != null;
            Ia.b.a(eVarB, (Throwable) null);
            return z4;
        } catch (Throwable th) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, th, false, new Ka.a() { // from class: K2.r
                public final Object invoke() {
                    return com.braze.images.a.a(str, strValueOf);
                }
            }, 4, (Object) null);
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Bitmap b(final String str) throws NoWhenBranchMatchedException {
        t.f(str, "key");
        final String strValueOf = String.valueOf(str.hashCode());
        try {
            com.braze.lrucache.e eVarB = this.f14505a.b(strValueOf);
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(eVarB.f14536a[0]);
                Ia.b.a(eVarB, (Throwable) null);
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
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.E, th3, false, new Ka.a() { // from class: K2.t
                public final Object invoke() {
                    return com.braze.images.a.b(str, strValueOf);
                }
            }, 4, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: K2.u
                public final Object invoke() {
                    return com.braze.images.a.c(str, strValueOf);
                }
            }, 7, (Object) null);
            return null;
        }
    }

    public static final String a(String str, String str2) {
        return "Error while retrieving disk for key " + str + " diskKey " + str2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a() throws NoWhenBranchMatchedException {
        try {
            com.braze.lrucache.f fVar = this.f14505a;
            synchronized (fVar) {
                try {
                    if (fVar.f14548i == null) {
                        return;
                    }
                    Iterator it = new ArrayList(fVar.f14549j.values()).iterator();
                    while (it.hasNext()) {
                        com.braze.lrucache.d dVar = ((com.braze.lrucache.g) it.next()).f14557d;
                        if (dVar != null) {
                            dVar.f14535d.a(dVar, false);
                        }
                    }
                    while (fVar.f14547h > fVar.f14545f) {
                        fVar.d((String) ((Map.Entry) fVar.f14549j.entrySet().iterator().next()).getKey());
                    }
                    fVar.f14548i.close();
                    fVar.f14548i = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, th2, false, new Ka.a() { // from class: K2.q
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final String str, Bitmap bitmap) throws NoWhenBranchMatchedException {
        t.f(str, "key");
        t.f(bitmap, "bitmap");
        final String strValueOf = String.valueOf(str.hashCode());
        try {
            com.braze.lrucache.d dVarA = this.f14505a.a(strValueOf);
            OutputStream outputStreamA = dVarA.a();
            try {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStreamA);
                outputStreamA.flush();
                G g5 = G.a;
                Ia.b.a(outputStreamA, (Throwable) null);
                if (dVarA.f14534c) {
                    dVarA.f14535d.a(dVarA, false);
                    dVarA.f14535d.d(dVarA.f14532a.f14554a);
                } else {
                    dVarA.f14535d.a(dVarA, true);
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
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, th3, false, new Ka.a() { // from class: K2.s
                public final Object invoke() {
                    return com.braze.images.a.d(str, strValueOf);
                }
            }, 4, (Object) null);
        }
    }
}
