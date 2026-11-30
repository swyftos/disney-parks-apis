package com.disney.wdpro.media_player_lib.cache;

import android.content.Context;
import androidx.collection.ArrayMap;
import com.disney.wdpro.media_player_lib.cache.http.HttpProxyCacheServer;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PreloadManager {
    private static PreloadManager sPreloadManager;
    private HttpProxyCacheServer mHttpProxyCacheServer;
    private final ExecutorService mExecutorService = Executors.newSingleThreadExecutor();
    private final ArrayMap mPreloadTasks = new ArrayMap();
    private final ArrayMap mNoStarTasks = new ArrayMap();
    private boolean mIsStartPreload = true;

    private PreloadManager(Context context) {
        this.mHttpProxyCacheServer = ProxyVideoCacheManager.getProxy(context);
    }

    public static PreloadManager getInstance(Context context) {
        if (sPreloadManager == null) {
            synchronized (PreloadManager.class) {
                try {
                    if (sPreloadManager == null) {
                        sPreloadManager = new PreloadManager(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sPreloadManager;
    }

    private boolean isPreloaded(String str) {
        File cacheFile = this.mHttpProxyCacheServer.getCacheFile(str);
        if (!cacheFile.exists()) {
            File tempCacheFile = this.mHttpProxyCacheServer.getTempCacheFile(str);
            return tempCacheFile.exists() && tempCacheFile.length() >= 5242880;
        }
        if (cacheFile.length() >= 1024) {
            return true;
        }
        cacheFile.delete();
        return false;
    }

    public void addPreloadTask(String str, int i) {
        if (isPreloaded(str)) {
            return;
        }
        PreloadTask preloadTask = new PreloadTask();
        preloadTask.mRawUrl = str;
        preloadTask.mPosition = i;
        preloadTask.mCacheServer = this.mHttpProxyCacheServer;
        this.mPreloadTasks.put(str, preloadTask);
        if (this.mIsStartPreload) {
            preloadTask.executeOn(this.mExecutorService);
        }
    }

    public String getPlayUrlWithCache(String str) {
        return isPreloaded(str) ? this.mHttpProxyCacheServer.getProxyUrl(str) : str;
    }

    public void pausePreload(int i, boolean z) {
        this.mIsStartPreload = false;
        Iterator<Map.Entry<Object, Object>> it = this.mPreloadTasks.entrySet().iterator();
        while (it.hasNext()) {
            PreloadTask preloadTask = (PreloadTask) it.next().getValue();
            if (z) {
                if (preloadTask.mPosition >= i) {
                    preloadTask.cancel();
                }
            } else if (preloadTask.mPosition <= i) {
                preloadTask.cancel();
            }
        }
    }

    public void removeAllPreloadTask() {
        Iterator<Map.Entry<Object, Object>> it = this.mPreloadTasks.entrySet().iterator();
        while (it.hasNext()) {
            ((PreloadTask) it.next().getValue()).cancel();
            it.remove();
        }
    }

    public void resumePreload(int i, boolean z) {
        this.mIsStartPreload = true;
        Iterator<Map.Entry<Object, Object>> it = this.mPreloadTasks.entrySet().iterator();
        while (it.hasNext()) {
            PreloadTask preloadTask = (PreloadTask) it.next().getValue();
            if (z) {
                if (preloadTask.mPosition < i && !isPreloaded(preloadTask.mRawUrl)) {
                    preloadTask.executeOn(this.mExecutorService);
                }
            } else if (preloadTask.mPosition > i && !isPreloaded(preloadTask.mRawUrl)) {
                preloadTask.executeOn(this.mExecutorService);
            }
        }
    }
}
