package io.flutter.embedding.android;

import aa.j;
import android.app.Activity;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class WindowInfoRepositoryCallbackAdapterWrapper {
    final z9.a adapter;

    public WindowInfoRepositoryCallbackAdapterWrapper(z9.a aVar) {
        this.adapter = aVar;
    }

    public void addWindowLayoutInfoListener(Activity activity, Executor executor, t4.b<j> bVar) {
        this.adapter.b(activity, executor, bVar);
    }

    public void removeWindowLayoutInfoListener(t4.b<j> bVar) {
        this.adapter.c(bVar);
    }
}
