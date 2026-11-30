package fb0;

import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
@Instrumented
public final class g implements eb0.b0 {
    private final Context a;
    private final com.google.android.play.core.splitcompat.g b;
    private final i c;
    private final Executor d;
    private final com.google.android.play.core.splitcompat.u e;

    public g(Context context, Executor executor, i iVar, com.google.android.play.core.splitcompat.g gVar, com.google.android.play.core.splitcompat.u uVar) {
        this.a = context;
        this.b = gVar;
        this.c = iVar;
        this.d = executor;
        this.e = uVar;
    }

    static /* bridge */ /* synthetic */ void c(g gVar, List list, eb0.z zVar) {
        Integer numE = gVar.e(list);
        if (numE == null) {
            return;
        }
        if (numE.intValue() == 0) {
            zVar.zzc();
        } else {
            zVar.zzb(numE.intValue());
        }
    }

    static /* bridge */ /* synthetic */ void d(g gVar, eb0.z zVar) {
        try {
            if (com.google.android.play.core.splitcompat.a.e(b0.a(gVar.a))) {
                LogInstrumentation.i("SplitCompat", "Splits installed.");
                zVar.zza();
            } else {
                LogInstrumentation.e("SplitCompat", "Emulating splits failed.");
                zVar.zzb(-12);
            }
        } catch (Exception e) {
            LogInstrumentation.e("SplitCompat", "Error emulating splits.", e);
            zVar.zzb(-12);
        }
    }

    private final Integer e(List list) {
        FileLock fileLockTryLock;
        int i;
        try {
            FileChannel channel = new RandomAccessFile(this.b.d(), "rw").getChannel();
            Integer numValueOf = null;
            try {
                try {
                    fileLockTryLock = channel.tryLock();
                } catch (OverlappingFileLockException unused) {
                    fileLockTryLock = null;
                }
                if (fileLockTryLock != null) {
                    try {
                        LogInstrumentation.i("SplitCompat", "Copying splits.");
                        Iterator it = list.iterator();
                        while (true) {
                            i = 0;
                            if (!it.hasNext()) {
                                break;
                            }
                            Intent intent = (Intent) it.next();
                            String stringExtra = intent.getStringExtra("split_id");
                            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.a.getContentResolver().openAssetFileDescriptor(intent.getData(), "r");
                            try {
                                File fileE = this.b.e(stringExtra);
                                if ((fileE.exists() && fileE.length() != assetFileDescriptorOpenAssetFileDescriptor.getLength()) || !fileE.exists()) {
                                    if (!this.b.g(stringExtra).exists()) {
                                        BufferedInputStream bufferedInputStream = new BufferedInputStream(assetFileDescriptorOpenAssetFileDescriptor.createInputStream());
                                        try {
                                            FileOutputStream fileOutputStream = new FileOutputStream(fileE);
                                            try {
                                                byte[] bArr = new byte[4096];
                                                while (true) {
                                                    int i2 = bufferedInputStream.read(bArr);
                                                    if (i2 <= 0) {
                                                        break;
                                                    }
                                                    fileOutputStream.write(bArr, 0, i2);
                                                    try {
                                                        bufferedInputStream.close();
                                                    } catch (Throwable th) {
                                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th);
                                                    }
                                                    throw th;
                                                }
                                                fileOutputStream.close();
                                                bufferedInputStream.close();
                                            } catch (Throwable th2) {
                                                try {
                                                    fileOutputStream.close();
                                                } catch (Throwable th3) {
                                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                                                }
                                                throw th2;
                                            }
                                        } catch (Throwable th4) {
                                            bufferedInputStream.close();
                                            throw th4;
                                        }
                                    }
                                }
                                if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                                    assetFileDescriptorOpenAssetFileDescriptor.close();
                                }
                            } catch (Throwable th5) {
                                if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                                    try {
                                        assetFileDescriptorOpenAssetFileDescriptor.close();
                                    } catch (Throwable th6) {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th5, th6);
                                    }
                                }
                                throw th5;
                            }
                            LogInstrumentation.e("SplitCompat", "Error locking files.", e);
                            return -13;
                        }
                        LogInstrumentation.i("SplitCompat", "Splits copied.");
                        try {
                            File[] fileArrListFiles = this.b.b().listFiles();
                            try {
                                if (this.c.c(fileArrListFiles) && this.c.a(fileArrListFiles)) {
                                    try {
                                        File[] fileArrListFiles2 = this.b.b().listFiles();
                                        Arrays.sort(fileArrListFiles2);
                                        int length = fileArrListFiles2.length;
                                        while (true) {
                                            length--;
                                            if (length < 0) {
                                                break;
                                            }
                                            com.google.android.play.core.splitcompat.g.m(fileArrListFiles2[length]);
                                            File file = fileArrListFiles2[length];
                                            file.renameTo(this.b.f(file));
                                        }
                                        LogInstrumentation.i("SplitCompat", "Splits verified.");
                                    } catch (IOException e) {
                                        LogInstrumentation.e("SplitCompat", "Cannot write verified split.", e);
                                        i = -13;
                                    }
                                } else {
                                    LogInstrumentation.e("SplitCompat", "Split verification failed.");
                                    i = -11;
                                }
                            } catch (Exception e2) {
                                LogInstrumentation.e("SplitCompat", "Error verifying splits.", e2);
                            }
                        } catch (IOException e3) {
                            LogInstrumentation.e("SplitCompat", "Cannot access directory for unverified splits.", e3);
                        }
                    } catch (Exception e4) {
                        LogInstrumentation.e("SplitCompat", "Error copying splits.", e4);
                    }
                    numValueOf = Integer.valueOf(i);
                    fileLockTryLock.release();
                }
                if (channel != null) {
                    channel.close();
                }
                return numValueOf;
            } catch (Throwable th7) {
                if (channel != null) {
                    try {
                        channel.close();
                    } catch (Throwable th8) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th7, th8);
                    }
                }
                throw th7;
            }
        } catch (Exception e5) {
            LogInstrumentation.e("SplitCompat", "Error locking files.", e5);
            return -13;
        }
    }

    @Override // eb0.b0
    public final void a(List list, eb0.z zVar) {
        if (!com.google.android.play.core.splitcompat.a.f()) {
            throw new IllegalStateException("Ingestion should only be called in SplitCompat mode.");
        }
        this.d.execute(new f(this, list, zVar));
    }
}
