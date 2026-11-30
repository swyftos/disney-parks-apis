package co.ujet.android.common;

/* JADX INFO: loaded from: classes2.dex */
public interface TaskCallback<T> {
    void onTaskFailure();

    void onTaskSuccess(T t);
}
