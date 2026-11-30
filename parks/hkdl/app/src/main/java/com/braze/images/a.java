package com.braze.images;

import android.graphics.Bitmap;
import com.braze.lrucache.j;
import com.braze.support.BrazeLogger;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public final class a {
    public final com.braze.lrucache.f a;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public a(File file) throws NoWhenBranchMatchedException, IOException {
        Pattern pattern = com.braze.lrucache.f.o;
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
        if (fVar.b.exists()) {
            try {
                fVar.c();
                fVar.b();
            } catch (IOException e) {
                BrazeLogger.w(com.braze.lrucache.f.p, "DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                synchronized (fVar) {
                    try {
                        if (fVar.i != null) {
                            Iterator it = new ArrayList(fVar.j.values()).iterator();
                            while (it.hasNext()) {
                                com.braze.lrucache.d dVar = ((com.braze.lrucache.g) it.next()).d;
                                if (dVar != null) {
                                    dVar.d.a(dVar, false);
                                }
                            }
                            while (fVar.h > fVar.f) {
                                fVar.d((String) ((Map.Entry) fVar.j.entrySet().iterator().next()).getKey());
                            }
                            fVar.i.close();
                            fVar.i = null;
                        }
                        j.a(fVar.a);
                        file.mkdirs();
                        fVar = new com.braze.lrucache.f(file);
                        fVar.d();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } else {
            file.mkdirs();
            fVar = new com.braze.lrucache.f(file);
            fVar.d();
        }
        Intrinsics.checkNotNullExpressionValue(fVar, "open(...)");
        this.a = fVar;
    }

    public static final String c(String str, String str2) {
        return "Failed to load image from disk cache: " + str + "/" + str2;
    }

    public static final String d(String str, String str2) {
        return "Error while producing output stream or compressing bitmap for key " + str + " diskKey " + str2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean a(final String str) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(str, "key");
        final String strValueOf = String.valueOf(str.hashCode());
        try {
            com.braze.lrucache.e eVarB = this.a.b(strValueOf);
            boolean z = eVarB != null;
            CloseableKt.closeFinally(eVarB, (Throwable) null);
            return z;
        } catch (Throwable th2) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, th2, false, new Function0() { // from class: ef.r
                public final Object invoke() {
                    return com.braze.images.a.a(str, strValueOf);
                }
            }, 4, (Object) null);
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Bitmap b(final String str) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(str, "key");
        final String strValueOf = String.valueOf(str.hashCode());
        try {
            com.braze.lrucache.e eVarB = this.a.b(strValueOf);
            try {
                Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(eVarB.a[0]);
                CloseableKt.closeFinally(eVarB, (Throwable) null);
                return bitmapDecodeStream;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(eVarB, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.E, th4, false, new Function0() { // from class: ef.t
                public final Object invoke() {
                    return com.braze.images.a.b(str, strValueOf);
                }
            }, 4, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ef.u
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
            com.braze.lrucache.f fVar = this.a;
            synchronized (fVar) {
                try {
                    if (fVar.i == null) {
                        return;
                    }
                    Iterator it = new ArrayList(fVar.j.values()).iterator();
                    while (it.hasNext()) {
                        com.braze.lrucache.d dVar = ((com.braze.lrucache.g) it.next()).d;
                        if (dVar != null) {
                            dVar.d.a(dVar, false);
                        }
                    }
                    while (fVar.h > fVar.f) {
                        fVar.d((String) ((Map.Entry) fVar.j.entrySet().iterator().next()).getKey());
                    }
                    fVar.i.close();
                    fVar.i = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, th3, false, new Function0() { // from class: ef.q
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
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        final String strValueOf = String.valueOf(str.hashCode());
        try {
            com.braze.lrucache.d dVarA = this.a.a(strValueOf);
            OutputStream outputStreamA = dVarA.a();
            try {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStreamA);
                outputStreamA.flush();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(outputStreamA, (Throwable) null);
                if (dVarA.c) {
                    dVarA.d.a(dVarA, false);
                    dVarA.d.d(dVarA.a.a);
                } else {
                    dVarA.d.a(dVarA, true);
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(outputStreamA, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, th4, false, new Function0() { // from class: ef.s
                public final Object invoke() {
                    return com.braze.images.a.d(str, strValueOf);
                }
            }, 4, (Object) null);
        }
    }
}
