package io.flutter.embedding.android;

import android.app.Activity;
import ha.j;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class WindowInfoRepositoryCallbackAdapterWrapper {
    final ga.a adapter;

    public WindowInfoRepositoryCallbackAdapterWrapper(ga.a aVar) {
        this.adapter = aVar;
    }

    public void addWindowLayoutInfoListener(Activity activity, Executor executor, x4.b<j> bVar) {
        this.adapter.b(activity, executor, bVar);
    }

    public void removeWindowLayoutInfoListener(x4.b<j> bVar) {
        this.adapter.c(bVar);
    }
}
