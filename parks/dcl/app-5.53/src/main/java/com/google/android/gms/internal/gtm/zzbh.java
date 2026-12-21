package com.google.android.gms.internal.gtm;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class zzbh extends zzan {
    private volatile String zzut;
    private Future<String> zzyh;

    protected zzbh(zzap zzapVar) {
        super(zzapVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzan
    protected final void zzaw() {
    }

    public final String zzeh() {
        String str;
        zzdb();
        synchronized (this) {
            try {
                if (this.zzut == null) {
                    this.zzyh = zzcq().zza(new zzbi(this));
                }
                Future<String> future = this.zzyh;
                if (future != null) {
                    try {
                        this.zzut = future.get();
                    } catch (InterruptedException e) {
                        zzd("ClientId loading or generation was interrupted", e);
                        this.zzut = "0";
                    } catch (ExecutionException e2) {
                        zze("Failed to load or generate client id", e2);
                        this.zzut = "0";
                    }
                    if (this.zzut == null) {
                        this.zzut = "0";
                    }
                    zza("Loaded clientId", this.zzut);
                    this.zzyh = null;
                }
                str = this.zzut;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    final String zzei() {
        synchronized (this) {
            this.zzut = null;
            this.zzyh = zzcq().zza(new zzbj(this));
        }
        return zzeh();
    }

    @VisibleForTesting
    final String zzej() throws Throwable {
        String strZzd = zzd(zzcq().getContext());
        return strZzd == null ? zzek() : strZzd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @VisibleForTesting
    public final String zzek() {
        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
        try {
            return !zzb(zzcq().getContext(), lowerCase) ? "0" : lowerCase;
        } catch (Exception e) {
            zze("Error saving clientId file", e);
            return "0";
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x007d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0032: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:14:0x0032 */
    private final String zzd(Context context) throws Throwable {
        FileInputStream fileInputStreamOpenFileInput;
        FileInputStream fileInputStream;
        Preconditions.checkNotMainThread("ClientId should be loaded from worker thread");
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStreamOpenFileInput = context.openFileInput("gaClientId");
                try {
                    byte[] bArr = new byte[36];
                    int i = fileInputStreamOpenFileInput.read(bArr, 0, 36);
                    if (fileInputStreamOpenFileInput.available() > 0) {
                        zzt("clientId file seems corrupted, deleting it.");
                        fileInputStreamOpenFileInput.close();
                        context.deleteFile("gaClientId");
                        try {
                            fileInputStreamOpenFileInput.close();
                        } catch (IOException e) {
                            zze("Failed to close client id reading stream", e);
                        }
                        return null;
                    }
                    if (i < 14) {
                        zzt("clientId file is empty, deleting it.");
                        fileInputStreamOpenFileInput.close();
                        context.deleteFile("gaClientId");
                        try {
                            fileInputStreamOpenFileInput.close();
                        } catch (IOException e2) {
                            zze("Failed to close client id reading stream", e2);
                        }
                        return null;
                    }
                    fileInputStreamOpenFileInput.close();
                    String str = new String(bArr, 0, i);
                    zza("Read client id from disk", str);
                    try {
                        fileInputStreamOpenFileInput.close();
                        return str;
                    } catch (IOException e3) {
                        zze("Failed to close client id reading stream", e3);
                        return str;
                    }
                } catch (FileNotFoundException unused) {
                    if (fileInputStreamOpenFileInput != null) {
                        try {
                            fileInputStreamOpenFileInput.close();
                        } catch (IOException e4) {
                            zze("Failed to close client id reading stream", e4);
                        }
                    }
                    return null;
                } catch (IOException e5) {
                    e = e5;
                    zze("Error reading client id file, deleting it", e);
                    context.deleteFile("gaClientId");
                    if (fileInputStreamOpenFileInput != null) {
                        try {
                            fileInputStreamOpenFileInput.close();
                        } catch (IOException e6) {
                            zze("Failed to close client id reading stream", e6);
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream2 = fileInputStream;
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException e7) {
                        zze("Failed to close client id reading stream", e7);
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException unused2) {
            fileInputStreamOpenFileInput = null;
        } catch (IOException e8) {
            e = e8;
            fileInputStreamOpenFileInput = null;
        } catch (Throwable th2) {
            th = th2;
            if (fileInputStream2 != null) {
                fileInputStream2.close();
            }
            throw th;
        }
    }

    private final boolean zzb(Context context, String str) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotMainThread("ClientId should be saved from worker thread");
        FileOutputStream fileOutputStreamOpenFileOutput = null;
        try {
            try {
                zza("Storing clientId", str);
                fileOutputStreamOpenFileOutput = context.openFileOutput("gaClientId", 0);
                fileOutputStreamOpenFileOutput.write(str.getBytes());
                try {
                    fileOutputStreamOpenFileOutput.close();
                    return true;
                } catch (IOException e) {
                    zze("Failed to close clientId writing stream", e);
                    return true;
                }
            } catch (Throwable th) {
                if (fileOutputStreamOpenFileOutput != null) {
                    try {
                        fileOutputStreamOpenFileOutput.close();
                    } catch (IOException e2) {
                        zze("Failed to close clientId writing stream", e2);
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException e3) {
            zze("Error creating clientId file", e3);
            if (fileOutputStreamOpenFileOutput != null) {
                try {
                    fileOutputStreamOpenFileOutput.close();
                } catch (IOException e4) {
                    zze("Failed to close clientId writing stream", e4);
                }
            }
            return false;
        } catch (IOException e5) {
            zze("Error writing to clientId file", e5);
            if (fileOutputStreamOpenFileOutput != null) {
                try {
                    fileOutputStreamOpenFileOutput.close();
                } catch (IOException e6) {
                    zze("Failed to close clientId writing stream", e6);
                }
            }
            return false;
        }
    }
}
