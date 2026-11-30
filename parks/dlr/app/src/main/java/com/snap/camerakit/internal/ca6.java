package com.snap.camerakit.internal;

import android.content.Context;
import android.net.Uri;
import java.io.BufferedOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ca6 extends ec2 implements hx {
    public final /* synthetic */ Context b;
    public final /* synthetic */ m9 c;
    public final /* synthetic */ byte[] d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca6(Context context, m9 m9Var, byte[] bArr) {
        super(1);
        this.b = context;
        this.c = m9Var;
        this.d = bArr;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) throws IllegalAccessException, IOException, InvocationTargetException {
        Uri uri = (Uri) obj;
        if (uri != null) {
            try {
                ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(this.b.getContentResolver().openOutputStream(uri)));
                byte[] bArr = this.d;
                try {
                    zipOutputStream.putNextEntry(new ZipEntry("diagnostics.bin"));
                    zipOutputStream.write(bArr);
                    zipOutputStream.closeEntry();
                    wd0.a(zipOutputStream, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        wd0.a(zipOutputStream, th);
                        throw th2;
                    }
                }
            } catch (FileNotFoundException e) {
                fu0.a.d("DiagnosticsRecordReceivers", e, "Failed to write diagnostics into provided uri: " + uri, new Object[0]);
            }
        }
        this.c.a();
        return u92.a;
    }
}
