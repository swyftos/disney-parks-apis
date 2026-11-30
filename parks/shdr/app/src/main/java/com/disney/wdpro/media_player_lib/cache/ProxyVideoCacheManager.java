package com.disney.wdpro.media_player_lib.cache;

import android.content.Context;
import com.disney.wdpro.media_player_lib.cache.http.HttpProxyCacheServer;
import com.disney.wdpro.media_player_lib.cache.http.StorageUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class ProxyVideoCacheManager {
    private static HttpProxyCacheServer sharedProxy;

    public static boolean clearAllCache(Context context) {
        getProxy(context);
        return StorageUtils.deleteFiles(sharedProxy.getCacheRoot());
    }

    public static HttpProxyCacheServer getProxy(Context context) {
        HttpProxyCacheServer httpProxyCacheServer = sharedProxy;
        if (httpProxyCacheServer != null) {
            return httpProxyCacheServer;
        }
        HttpProxyCacheServer httpProxyCacheServerNewProxy = newProxy(context);
        sharedProxy = httpProxyCacheServerNewProxy;
        return httpProxyCacheServerNewProxy;
    }

    private static HttpProxyCacheServer newProxy(Context context) {
        return new HttpProxyCacheServer.Builder(context).maxCacheSize(1073741824L).cacheDirectory(context.getCacheDir()).build(context);
    }
}
