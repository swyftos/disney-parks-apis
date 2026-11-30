package com.disney.wdpro.secommerce.mvp.interactors;

import android.content.Context;
import android.os.Environment;
import com.disney.wdpro.secommerce.api.lexvas.SpecialEventsResponseEvent;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.CompletableFuture;
import javax.inject.Inject;
import okio.BufferedSource;
import okio.a0;
import okio.g0;
import okio.j;
import okio.k;
import okio.o0;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class PersistenceInteractorImpl implements PersistenceInteractor {
    private static final String BIN = ".bin";
    private static final String DISK_CACHE_SUBDIR = "specialevents";
    private static final String TEMP = ".tmp";
    private String currentSwid;
    private String currentSwidKey;
    private final g0 path;
    private final Object lock = new Object();
    private final k fileSystem = k.SYSTEM;

    @Inject
    PersistenceInteractorImpl(Context context) {
        this.path = g0.c(getDiskCacheDir(context, "specialevents"));
        CompletableFuture.runAsync(new Runnable() { // from class: com.disney.wdpro.secommerce.mvp.interactors.b
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$new$0();
            }
        });
    }

    public static File getDiskCacheDir(Context context, String str) {
        return new File((isExternalStorageWritable() ? context.getExternalCacheDir().getPath() : context.getCacheDir().getPath()) + File.separator + str);
    }

    private String getHashedKey(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(String.format("%02x", Byte.valueOf(b)));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException unused) {
            return str;
        }
    }

    private SpecialEventsResponseEvent getSpecialEventsResponseEventFromFileSystem(String str) {
        synchronized (this.lock) {
            String hashedKey = getHashedKey(str);
            g0 g0VarK = this.path.k(hashedKey + BIN);
            try {
                j jVarMetadata = this.fileSystem.metadata(g0VarK);
                BufferedSource bufferedSourceC = a0.c(this.fileSystem.source(g0VarK));
                if (jVarMetadata.d() != null && jVarMetadata.d().longValue() > 0) {
                    ObjectInputStream objectInputStream = new ObjectInputStream(bufferedSourceC.e2());
                    SpecialEventsResponseEvent specialEventsResponseEvent = (SpecialEventsResponseEvent) objectInputStream.readObject();
                    objectInputStream.close();
                    return specialEventsResponseEvent;
                }
                resetFileSystem();
                return null;
            } catch (IOException e) {
                e.getMessage();
                return null;
            } catch (ClassNotFoundException unused) {
                return null;
            }
        }
    }

    private void initOkioFileSystem(g0 g0Var) {
        synchronized (this.lock) {
            try {
                try {
                    this.fileSystem.createDirectories(g0Var);
                } catch (IOException unused) {
                } finally {
                    this.lock.notifyAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean isExternalStorageWritable() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        initOkioFileSystem(this.path);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$writeSpecialEventsToDisk$1(SpecialEventsResponseEvent specialEventsResponseEvent) {
        putSpecialEventsResponseEventToFileSystem(this.currentSwidKey, specialEventsResponseEvent);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0092 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x008d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:? A[Catch: all -> 0x0066, SYNTHETIC, TRY_ENTER, TryCatch #2 {, blocks: (B:4:0x0003, B:9:0x0062, B:13:0x0068, B:32:0x0088, B:36:0x008d, B:38:0x0092, B:39:0x0095, B:29:0x0082), top: B:49:0x0003 }] */
    private void putSpecialEventsResponseEventToFileSystem(String str, SpecialEventsResponseEvent specialEventsResponseEvent) {
        ObjectOutputStream objectOutputStream;
        synchronized (this.lock) {
            String hashedKey = getHashedKey(str);
            g0 g0VarK = this.path.k(hashedKey + BIN);
            g0 g0VarK2 = this.path.k(hashedKey + TEMP);
            o0 o0Var = null;
            try {
                this.fileSystem.delete(g0VarK2, false);
                o0 o0VarB = a0.b(this.fileSystem.sink(g0VarK2, false));
                try {
                    objectOutputStream = new ObjectOutputStream(o0VarB.d2());
                    try {
                        objectOutputStream.writeObject(specialEventsResponseEvent);
                        objectOutputStream.close();
                        o0VarB.close();
                        this.fileSystem.delete(g0VarK);
                        this.fileSystem.atomicMove(g0VarK2, g0VarK);
                        try {
                            o0VarB.close();
                        } catch (IOException unused) {
                        }
                    } catch (IOException e) {
                        e = e;
                        o0Var = o0VarB;
                        try {
                            e.getMessage();
                            if (o0Var != null) {
                                try {
                                    o0Var.close();
                                } catch (IOException unused2) {
                                }
                            }
                            if (objectOutputStream != null) {
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (o0Var != null) {
                                try {
                                    o0Var.close();
                                } catch (IOException unused3) {
                                }
                            }
                            if (objectOutputStream != null) {
                                throw th;
                            }
                            try {
                                objectOutputStream.close();
                                throw th;
                            } catch (IOException unused4) {
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        o0Var = o0VarB;
                        if (o0Var != null) {
                            o0Var.close();
                        }
                        if (objectOutputStream != null) {
                            throw th;
                        }
                        objectOutputStream.close();
                        throw th;
                    }
                } catch (IOException e2) {
                    e = e2;
                    objectOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    objectOutputStream = null;
                }
            } catch (IOException e3) {
                e = e3;
                objectOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                objectOutputStream = null;
            }
            try {
                objectOutputStream.close();
            } catch (IOException unused5) {
            }
        }
    }

    private void resetFileSystem() throws IOException {
        synchronized (this.lock) {
            try {
                if (this.fileSystem.exists(this.path)) {
                    this.fileSystem.deleteRecursively(this.path, false);
                }
                this.fileSystem.createDirectories(this.path);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void updateAffiliationKey(String str) {
        String str2 = this.currentSwid;
        if (str2 == null || !str.equals(str2)) {
            this.currentSwidKey = str.toLowerCase().replaceAll("[^a-z0-9]", "");
        }
        this.currentSwid = str;
    }

    @Override // com.disney.wdpro.secommerce.mvp.interactors.PersistenceInteractor
    public SpecialEventsResponseEvent retrieveSpecialEventsFromDisk(String str) {
        updateAffiliationKey(str);
        synchronized (this.lock) {
            try {
                try {
                    if (!this.fileSystem.exists(this.path)) {
                        return null;
                    }
                    return getSpecialEventsResponseEventFromFileSystem(this.currentSwidKey);
                } catch (IOException unused) {
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.disney.wdpro.secommerce.mvp.interactors.PersistenceInteractor
    public void writeSpecialEventsToDisk(String str, final SpecialEventsResponseEvent specialEventsResponseEvent) {
        updateAffiliationKey(str);
        CompletableFuture.runAsync(new Runnable() { // from class: com.disney.wdpro.secommerce.mvp.interactors.c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$writeSpecialEventsToDisk$1(specialEventsResponseEvent);
            }
        });
    }
}
