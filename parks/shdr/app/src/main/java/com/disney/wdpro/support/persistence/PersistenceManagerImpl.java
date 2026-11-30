package com.disney.wdpro.support.persistence;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Environment;
import android.text.TextUtils;
import com.disney.wdpro.commons.utils.AppVersionUtils;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.util.Utils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import okhttp3.internal.cache.DiskLruCache;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.io.FileSystem;
import okio.Okio;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class PersistenceManagerImpl<T> implements PersistenceManager<T> {
    private static final int CACHE_COUNT = 1;
    private static final long DISK_CACHE_SIZE = 10485760;
    private static final String DISK_CACHE_SUB_DIR = "model";
    private final int appVersion;
    private String currentKetStr;
    private String currentKey;
    private final Object diskCacheLock = new Object();
    private DiskLruCache diskLruCache;

    @NBSInstrumented
    private class InitDiskCacheTask extends AsyncTask<File, Void, Void> {
        public transient NBSRunnableInspect nbsHandler;
        final /* synthetic */ PersistenceManagerImpl this$0;

        private InitDiskCacheTask(PersistenceManagerImpl persistenceManagerImpl) {
            this.nbsHandler = new NBSRunnableInspect();
            this.this$0 = persistenceManagerImpl;
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ Void doInBackground(File[] fileArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidDoInBackground2 = doInBackground2(fileArr);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidDoInBackground2;
        }

        /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
        protected Void doInBackground2(File... fileArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            synchronized (this.this$0.diskCacheLock) {
                try {
                    File file = fileArr[0];
                    this.this$0.diskLruCache = new DiskLruCache(FileSystem.SYSTEM, file, this.this$0.appVersion, 1, PersistenceManagerImpl.DISK_CACHE_SIZE, TaskRunner.INSTANCE);
                    this.this$0.diskCacheLock.notifyAll();
                } finally {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
            return null;
        }
    }

    @NBSInstrumented
    private class WriteDiskCacheTask extends AsyncTask<Object, Void, Void> {
        public transient NBSRunnableInspect nbsHandler;
        final /* synthetic */ PersistenceManagerImpl this$0;

        private WriteDiskCacheTask(PersistenceManagerImpl persistenceManagerImpl) {
            this.nbsHandler = new NBSRunnableInspect();
            this.this$0 = persistenceManagerImpl;
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ Void doInBackground(Object[] objArr) throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidDoInBackground2 = doInBackground2(objArr);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidDoInBackground2;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
        protected Void doInBackground2(Object... objArr) throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.this$0.putInfoModelToDisk(String.valueOf(objArr[0]), objArr[1]);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    public PersistenceManagerImpl(Context context) {
        this.appVersion = AppVersionUtils.getVersionCodeBase(context);
        File diskCacheDir = getDiskCacheDir(context, DISK_CACHE_SUB_DIR);
        if (diskCacheDir != null) {
            new InitDiskCacheTask().execute(diskCacheDir);
        }
    }

    private static File getDiskCacheDir(Context context, String str) {
        if (context.getExternalCacheDir() == null) {
            return null;
        }
        return new File((isExternalStorageWritable() ? context.getExternalCacheDir().getPath() : context.getCacheDir().getPath()) + File.separator + str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v6, types: [okhttp3.internal.cache.DiskLruCache$Snapshot] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    private T getModelFromDisk(String str) throws Throwable {
        DiskLruCache diskLruCache;
        ObjectInputStream objectInputStream;
        Object object;
        ?? r4;
        while (true) {
            diskLruCache = this.diskLruCache;
            if (diskLruCache != null) {
                break;
            }
            try {
                this.diskCacheLock.wait();
            } catch (InterruptedException e) {
                ExceptionHandler.interrupt(e);
            }
        }
        ObjectInputStream objectInputStream2 = null;
        try {
            if (diskLruCache != null) {
                try {
                    str = diskLruCache.get(str);
                    if (str != 0) {
                        try {
                            objectInputStream = new ObjectInputStream(Okio.buffer(str.getSource(0)).inputStream());
                            try {
                                object = objectInputStream.readObject();
                                objectInputStream2 = objectInputStream;
                                r4 = str;
                            } catch (IOException | ClassNotFoundException e2) {
                                e = e2;
                                e.getMessage();
                                Utils.close(objectInputStream);
                                Utils.close(str);
                                return null;
                            }
                        } catch (IOException | ClassNotFoundException e3) {
                            e = e3;
                            objectInputStream = null;
                        } catch (Throwable th) {
                            diskLruCache = null;
                            th = th;
                            Utils.close(diskLruCache);
                            Utils.close(str);
                            throw th;
                        }
                    } else {
                        object = null;
                        r4 = str;
                    }
                } catch (IOException | ClassNotFoundException e4) {
                    e = e4;
                    str = 0;
                    objectInputStream = null;
                } catch (Throwable th2) {
                    diskLruCache = null;
                    th = th2;
                    str = 0;
                }
            } else {
                r4 = 0;
                object = null;
            }
            Utils.close(objectInputStream2);
            Utils.close(r4);
            return (T) object;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static boolean isExternalStorageWritable() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:39:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public void putInfoModelToDisk(String str, Object obj) throws Throwable {
        ObjectOutputStream objectOutputStream;
        ObjectOutputStream objectOutputStream2 = null;
        DiskLruCache.Editor editor = null;
        try {
            try {
                DiskLruCache diskLruCache = this.diskLruCache;
                if (diskLruCache == null) {
                    Utils.close(null);
                    return;
                }
                DiskLruCache.Editor editorEdit = diskLruCache.edit(str);
                if (editorEdit == null) {
                    Utils.close(null);
                    return;
                }
                try {
                    objectOutputStream = new ObjectOutputStream(Okio.buffer(editorEdit.newSink(0)).outputStream());
                    try {
                        try {
                            objectOutputStream.writeObject(obj);
                            editorEdit.commit();
                            Utils.close(objectOutputStream);
                            return;
                        } catch (IOException e) {
                            e = e;
                            editor = editorEdit;
                            e.getMessage();
                            if (editor != null) {
                                try {
                                    editor.abort();
                                } catch (IOException e2) {
                                    e2.getMessage();
                                }
                            }
                            Utils.close(objectOutputStream);
                        }
                    } catch (Throwable th) {
                        th = th;
                        objectOutputStream2 = objectOutputStream;
                        Utils.close(objectOutputStream2);
                        throw th;
                    }
                } catch (IOException e3) {
                    e = e3;
                    objectOutputStream = null;
                }
            } catch (IOException e4) {
                e = e4;
                objectOutputStream = null;
            }
        } catch (Throwable th2) {
            th = th2;
            Utils.close(objectOutputStream2);
            throw th;
        }
        e.getMessage();
        if (editor != null) {
            editor.abort();
        }
        Utils.close(objectOutputStream);
    }

    private void updateKey(String str) {
        String str2 = this.currentKetStr;
        if (str2 == null || !str.equals(str2)) {
            this.currentKey = str.toLowerCase().replaceAll("[^a-z0-9]", "");
        }
        this.currentKetStr = str;
    }

    @Override // com.disney.wdpro.support.persistence.PersistenceManager
    public T retrieveModelFromDisk(String str) {
        updateKey(str);
        synchronized (this.diskCacheLock) {
            try {
                if (this.diskLruCache == null) {
                    return null;
                }
                return getModelFromDisk(this.currentKey);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.disney.wdpro.support.persistence.PersistenceManager
    public T retrieveModelFromDiskWithoutSwid(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.diskCacheLock) {
            try {
                if (this.diskLruCache == null) {
                    return null;
                }
                return getModelFromDisk(str.trim().replaceAll(" ", "").toLowerCase());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.disney.wdpro.support.persistence.PersistenceManager
    public void writeModelToDisk(String str, T t) {
        updateKey(str);
        new WriteDiskCacheTask().execute(this.currentKey, t);
    }

    @Override // com.disney.wdpro.support.persistence.PersistenceManager
    public void writeModelToDiskWithoutSwid(String str, T t) {
        new WriteDiskCacheTask().execute(str.trim().replaceAll(" ", "").toLowerCase(), t);
    }
}
