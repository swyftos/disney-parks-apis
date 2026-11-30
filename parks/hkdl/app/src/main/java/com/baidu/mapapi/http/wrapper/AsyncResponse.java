package com.baidu.mapapi.http.wrapper;

import com.baidu.mapapi.a;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class AsyncResponse<T> {
    private static final ExecutorService threadPool = a.a();
    private Callback<T> callback;
    private T data;
    private Throwable e;
    private volatile boolean finish = false;
    private boolean success = false;
    private boolean hasCallback = false;

    public interface Callback<T> {
        void onFailed(Throwable th2);

        void onSuccess(T t);
    }

    protected void onFailed(Throwable th2) {
        synchronized (this) {
            this.e = th2;
            this.finish = true;
        }
        threadPool.submit(new Runnable() { // from class: com.baidu.mapapi.http.wrapper.AsyncResponse.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (this) {
                    try {
                        if (this.callback != null && !this.hasCallback) {
                            this.callback.onFailed(this.e);
                            this.hasCallback = true;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        });
    }

    protected void onSuccess(T t) {
        synchronized (this) {
            this.data = t;
            this.finish = true;
            this.success = true;
        }
        threadPool.submit(new Runnable() { // from class: com.baidu.mapapi.http.wrapper.AsyncResponse.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                synchronized (this) {
                    try {
                        if (this.callback != null && !this.hasCallback) {
                            this.callback.onSuccess(this.data);
                            this.hasCallback = true;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        });
    }

    public void setCallback(Callback<T> callback) {
        this.callback = callback;
        threadPool.submit(new Runnable() { // from class: com.baidu.mapapi.http.wrapper.AsyncResponse.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                synchronized (this) {
                    try {
                        if (this.finish && !this.hasCallback) {
                            if (this.success) {
                                this.callback.onSuccess(this.data);
                            } else {
                                this.callback.onFailed(this.e);
                            }
                            this.hasCallback = true;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        });
    }
}
