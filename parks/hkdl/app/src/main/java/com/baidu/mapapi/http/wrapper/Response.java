package com.baidu.mapapi.http.wrapper;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class Response<T> {
    private T data;
    private Throwable e;

    public Response() {
    }

    public T getData() {
        return this.data;
    }

    public Throwable getE() {
        return this.e;
    }

    public void setData(T t) {
        this.data = t;
    }

    public void setE(Throwable th2) {
        this.e = th2;
    }

    public Response(T t, Throwable th2) {
        this.data = t;
        this.e = th2;
    }
}
