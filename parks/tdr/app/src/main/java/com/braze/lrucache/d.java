package com.braze.lrucache;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f14532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean[] f14533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f14535d;

    public d(f fVar, g gVar) {
        this.f14535d = fVar;
        this.f14532a = gVar;
        this.f14533b = gVar.f14556c ? null : new boolean[fVar.f14546g];
    }

    public final OutputStream a() {
        FileOutputStream fileOutputStream;
        c cVar;
        f fVar = this.f14535d;
        if (fVar.f14546g <= 0) {
            throw new IllegalArgumentException("Expected index 0 to be greater than 0 and less than the maximum value count of " + this.f14535d.f14546g);
        }
        synchronized (fVar) {
            try {
                g gVar = this.f14532a;
                if (gVar.f14557d != this) {
                    throw new IllegalStateException();
                }
                if (!gVar.f14556c) {
                    this.f14533b[0] = true;
                }
                File fileA = gVar.a(0);
                try {
                    fileOutputStream = new FileOutputStream(fileA);
                } catch (FileNotFoundException unused) {
                    this.f14535d.f14540a.mkdirs();
                    try {
                        fileOutputStream = new FileOutputStream(fileA);
                    } catch (FileNotFoundException unused2) {
                        return f.f14539q;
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
