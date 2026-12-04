package com.bumptech.glide.manager;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import androidx.fragment.app.ActivityC0848u;
import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: RequestManagerRetriever.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class n implements Handler.Callback {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final b f16013f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile com.bumptech.glide.k f16014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f16015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final S.a<View, Fragment> f16016c = new S.a<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f16017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l f16018e;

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
        bVar = bVar == null ? f16013f : bVar;
        this.f16015b = bVar;
        this.f16018e = new l(bVar);
        this.f16017d = b();
    }

    @TargetApi(17)
    private static void a(Activity activity) {
        if (activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    private static i b() {
        return (com.bumptech.glide.load.resource.bitmap.r.f15963f && com.bumptech.glide.load.resource.bitmap.r.f15962e) ? new h() : new f();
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
        if (this.f16014a == null) {
            synchronized (this) {
                try {
                    if (this.f16014a == null) {
                        this.f16014a = this.f16015b.a(com.bumptech.glide.c.d(context.getApplicationContext()), new com.bumptech.glide.manager.a(), new g(), context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f16014a;
    }

    private static boolean g(Context context) {
        Activity activityC = c(context);
        return activityC == null || !activityC.isFinishing();
    }

    public com.bumptech.glide.k d(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (R3.l.t() && !(context instanceof Application)) {
            if (context instanceof ActivityC0848u) {
                return e((ActivityC0848u) context);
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

    public com.bumptech.glide.k e(ActivityC0848u activityC0848u) {
        if (R3.l.s()) {
            return d(activityC0848u.getApplicationContext());
        }
        a(activityC0848u);
        this.f16017d.a(activityC0848u);
        boolean zG = g(activityC0848u);
        return this.f16018e.b(activityC0848u, com.bumptech.glide.c.d(activityC0848u.getApplicationContext()), activityC0848u.getLifecycle(), activityC0848u.getSupportFragmentManager(), zG);
    }

    @Override // android.os.Handler.Callback
    @Deprecated
    public boolean handleMessage(Message message) {
        return false;
    }
}
