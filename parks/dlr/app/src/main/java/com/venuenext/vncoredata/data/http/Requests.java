package com.venuenext.vncoredata.data.http;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import androidx.collection.d0;
import com.android.volley.b;
import com.android.volley.h;
import com.android.volley.n;
import com.android.volley.o;
import com.android.volley.toolbox.c;
import com.android.volley.toolbox.e;
import com.android.volley.toolbox.i;
import com.android.volley.toolbox.j;
import com.venuenext.vncoredata.R;
import com.venuenext.vncoredata.data.AppActivity;
import com.venuenext.vncoredata.data.Environments;
import com.venuenext.vncoredata.utils.Screen;
import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class Requests implements AppActivity {
    protected static Requests g_Instance = null;
    private static final int m_ThreadPoolSize = 8;
    private String m_Agent;
    private BitmapLruCache m_Cache;
    private j m_ImageLoader;
    private StadiumRequestQueue m_Queue;
    private String m_SessionId;
    private Integer m_httpRequestStaleInSecs;
    private Integer m_httpRequestTimeoutInSecs;

    public static class BitmapLruCache extends d0<String, Bitmap> implements j.a {
        public BitmapLruCache(int i) {
            super(i);
        }

        @TargetApi(19)
        private int getBitmapSize(Bitmap bitmap) {
            return bitmap.getAllocationByteCount();
        }

        public Bitmap getBitmap(String str) {
            return (Bitmap) get(str);
        }

        public void putBitmap(String str, Bitmap bitmap) {
            put(str, bitmap);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public int sizeOf(String str, Bitmap bitmap) {
            return getBitmapSize(bitmap);
        }
    }

    private Requests(Context context) {
        File file = new File(context.getCacheDir(), "venuenext");
        this.m_Agent = Utils.Str.removeNonAsciiChars(context.getResources().getString(R.string.app_name) + Constants.SEPARATOR + context.getResources().getString(R.string.app_version) + Constants.SINGLE_SPACE + System.getProperty("http.agent"));
        c cVar = new c(new i());
        int iWidth = Screen.width() * Screen.height();
        StadiumRequestQueue stadiumRequestQueue = new StadiumRequestQueue(new e(file, iWidth * 48), cVar, 8);
        this.m_Queue = stadiumRequestQueue;
        BitmapLruCache bitmapLruCache = new BitmapLruCache(iWidth * 12);
        this.m_Cache = bitmapLruCache;
        this.m_ImageLoader = new j(stadiumRequestQueue, bitmapLruCache);
    }

    public static void clearInstance() {
        g_Instance.terminate();
        g_Instance = null;
    }

    public static Requests getInstance() {
        return g_Instance;
    }

    public static Requests initInstance(Context context) {
        Requests requests = new Requests(context);
        g_Instance = requests;
        return requests;
    }

    private void terminate() {
        this.m_Queue.cancelAll(new o.b() { // from class: com.venuenext.vncoredata.data.http.Requests.1
            public boolean apply(n<?> nVar) {
                return true;
            }
        });
        this.m_Queue.stop();
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void activate() {
        this.m_Queue.start();
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void clear() {
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void deactivate() {
        this.m_Queue.stop();
    }

    public String getAgent() {
        return this.m_Agent;
    }

    public int getHttpRequestStaleInSecs() {
        Environments.Environment environment;
        Integer num = this.m_httpRequestStaleInSecs;
        if (num != null) {
            return num.intValue();
        }
        if (Environments.getInstance() == null || (environment = Environments.getInstance().getEnvironment()) == null) {
            return 1800;
        }
        return environment.getHttpStale();
    }

    public int getHttpRequestTimeoutInSecs() {
        Environments.Environment environment;
        Integer num = this.m_httpRequestTimeoutInSecs;
        if (num != null) {
            return num.intValue();
        }
        if (Environments.getInstance() == null || (environment = Environments.getInstance().getEnvironment()) == null) {
            return 30;
        }
        return environment.getHttpTimeout();
    }

    public BitmapLruCache getImageCache() {
        return this.m_Cache;
    }

    public j getImageLoader() {
        return this.m_ImageLoader;
    }

    public StadiumRequestQueue getQueue() {
        return this.m_Queue;
    }

    public String getSessionId() {
        return this.m_SessionId;
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void initFromStorage() {
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void initOnline(boolean z) {
    }

    public void lowMemory() {
        this.m_Cache.evictAll();
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void onActivityResult(Activity activity, int i, int i2, Intent intent) {
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void onCreate(Activity activity) {
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void onDestroy(Activity activity) {
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void onFCMMessageReceived(Map map) {
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void onLowMemory(Activity activity) {
        lowMemory();
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void onPause(Activity activity) {
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void onResume(Activity activity) {
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void onStart(Activity activity) {
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void onStop(Activity activity) {
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void refresh() {
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void reload() {
    }

    public void setHttpRequestStaleInSecs(int i) {
        if (i > 0) {
            this.m_httpRequestStaleInSecs = Integer.valueOf(i);
        }
    }

    public void setHttpRequestTimeoutInSecs(int i) {
        if (i > 0) {
            this.m_httpRequestTimeoutInSecs = Integer.valueOf(i);
        }
    }

    public void setSessionId(String str) {
        this.m_SessionId = str;
    }

    public static class StadiumRequestQueue extends o {
        public static final float DEFAULT_BACKOFF_MULT = 1.0f;
        public static final int DEFAULT_MAX_RETRIES = 0;

        public StadiumRequestQueue(b bVar, h hVar, int i) {
            super(bVar, hVar, i);
        }

        public <T> n<T> add(n<T> nVar) {
            nVar.setRetryPolicy(new com.android.volley.e(Requests.getInstance().getHttpRequestTimeoutInSecs() * 1000, 0, 1.0f));
            return super.add(nVar);
        }

        public <T> n<T> add(n<T> nVar, int i, int i2) {
            nVar.setRetryPolicy(new com.android.volley.e(i, i2, 1.0f));
            return super.add(nVar);
        }
    }
}
