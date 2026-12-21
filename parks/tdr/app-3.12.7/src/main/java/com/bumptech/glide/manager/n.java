package com.bumptech.glide.manager;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import androidx.fragment.app.ActivityC2321u;
import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: RequestManagerRetriever.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class n implements Handler.Callback {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final b f25491f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile com.bumptech.glide.k f25492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f25493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final S.a<View, Fragment> f25494c = new S.a<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f25495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l f25496e;

    /* JADX INFO: compiled from: RequestManagerRetriever.java */
    class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.manager.n.b
        public com.bumptech.glide.k a(com.bumptech.glide.c cVar, j jVar, o oVar, Context context) {
            return new com.bumptech.glide.k(cVar, jVar, oVar, context);
        }
    }

    /* JADX INFO: compiled from: RequestManagerRetriever.java */
    public interface b {
        com.bumptech.glide.k a(com.bumptech.glide.c cVar, j jVar, o oVar, Context context);
    }

    public n(b bVar) {
        bVar = bVar == null ? f25491f : bVar;
        this.f25493b = bVar;
        this.f25496e = new l(bVar);
        this.f25495d = b();
    }

    @TargetApi(17)
    private static void a(Activity activity) {
        if (activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    private static i b() {
        return (com.bumptech.glide.load.resource.bitmap.r.f25441f && com.bumptech.glide.load.resource.bitmap.r.f25440e) ? new h() : new f();
    }

    private static Activity c(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    private com.bumptech.glide.k f(Context context) {
        if (this.f25492a == null) {
            synchronized (this) {
                try {
                    if (this.f25492a == null) {
                        this.f25492a = this.f25493b.a(com.bumptech.glide.c.d(context.getApplicationContext()), new com.bumptech.glide.manager.a(), new g(), context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f25492a;
    }

    private static boolean g(Context context) {
        Activity activityC = c(context);
        return activityC == null || !activityC.isFinishing();
    }

    public com.bumptech.glide.k d(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (Q3.l.t() && !(context instanceof Application)) {
            if (context instanceof ActivityC2321u) {
                return e((ActivityC2321u) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return d(contextWrapper.getBaseContext());
                }
            }
        }
        return f(context);
    }

    public com.bumptech.glide.k e(ActivityC2321u activityC2321u) {
        if (Q3.l.s()) {
            return d(activityC2321u.getApplicationContext());
        }
        a(activityC2321u);
        this.f25495d.a(activityC2321u);
        boolean zG = g(activityC2321u);
        return this.f25496e.b(activityC2321u, com.bumptech.glide.c.d(activityC2321u.getApplicationContext()), activityC2321u.getLifecycle(), activityC2321u.getSupportFragmentManager(), zG);
    }

    @Override // android.os.Handler.Callback
    @Deprecated
    public boolean handleMessage(Message message) {
        return false;
    }
}
