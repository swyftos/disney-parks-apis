package com.go.disney.disneycruise.vo;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class Resource<T> {
    public final T data;
    public final String message;
    public final Status status;

    public Resource(Status status, T t, String str) {
        this.status = status;
        this.data = t;
        this.message = str;
    }

    public static <T> Resource<T> success(T t) {
        return new Resource<>(Status.SUCCESS, t, null);
    }

    public static <T> Resource<T> error(String str, T t) {
        return new Resource<>(Status.ERROR, t, str);
    }

    public static <T> Resource<T> loading(T t) {
        return new Resource<>(Status.LOADING, t, null);
    }
}
