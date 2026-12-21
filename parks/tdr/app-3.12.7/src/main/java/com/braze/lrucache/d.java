package com.braze.lrucache;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f24010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean[] f24011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f24012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f24013d;

    public d(f fVar, g gVar) {
        this.f24013d = fVar;
        this.f24010a = gVar;
        this.f24011b = gVar.f24034c ? null : new boolean[fVar.f24024g];
    }

    public final OutputStream a() {
        FileOutputStream fileOutputStream;
        c cVar;
        f fVar = this.f24013d;
        if (fVar.f24024g <= 0) {
            throw new IllegalArgumentException("Expected index 0 to be greater than 0 and less than the maximum value count of " + this.f24013d.f24024g);
        }
        synchronized (fVar) {
            try {
                g gVar = this.f24010a;
                if (gVar.f24035d != this) {
                    throw new IllegalStateException();
                }
                if (!gVar.f24034c) {
                    this.f24011b[0] = true;
                }
                File fileA = gVar.a(0);
                try {
                    fileOutputStream = new FileOutputStream(fileA);
                } catch (FileNotFoundException unused) {
                    this.f24013d.f24018a.mkdirs();
                    try {
                        fileOutputStream = new FileOutputStream(fileA);
                    } catch (FileNotFoundException unused2) {
                        return f.f24017q;
                    }
                }
                cVar = new c(this, fileOutputStream);
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }
}
