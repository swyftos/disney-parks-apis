package jh;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class o implements Handler.Callback {
    private static final b f = new a();
    private volatile com.bumptech.glide.o a;
    private final b b;
    private final androidx.collection.a<View, Fragment> c = new androidx.collection.a<>();
    private final i d;
    private final m e;

    class a implements b {
        a() {
        }

        @Override // jh.o.b
        public com.bumptech.glide.o a(com.bumptech.glide.b bVar, j jVar, p pVar, Context context) {
            return new com.bumptech.glide.o(bVar, jVar, pVar, context);
        }
    }

    public interface b {
        com.bumptech.glide.o a(com.bumptech.glide.b bVar, j jVar, p pVar, Context context);
    }

    public o(b bVar) {
        bVar = bVar == null ? f : bVar;
        this.b = bVar;
        this.e = new m(bVar);
        this.d = b();
    }

    @TargetApi(17)
    private static void a(Activity activity) {
        if (activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    private static i b() {
        return (dh.r.f && dh.r.e) ? new h() : new f();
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

    private static void d(Collection<Fragment> collection, Map<View, Fragment> map) {
        if (collection == null) {
            return;
        }
        for (Fragment fragment : collection) {
            if (fragment != null && fragment.getView() != null) {
                map.put(fragment.getView(), fragment);
                d(fragment.getChildFragmentManager().E0(), map);
            }
        }
    }

    private Fragment e(View view, androidx.fragment.app.r rVar) {
        this.c.clear();
        d(rVar.getSupportFragmentManager().E0(), this.c);
        View viewFindViewById = rVar.findViewById(R.id.content);
        Fragment fragment = null;
        while (!view.equals(viewFindViewById) && (fragment = (Fragment) this.c.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.c.clear();
        return fragment;
    }

    private com.bumptech.glide.o j(Context context) {
        if (this.a == null) {
            synchronized (this) {
                try {
                    if (this.a == null) {
                        this.a = this.b.a(com.bumptech.glide.b.c(context.getApplicationContext()), new jh.a(), new g(), context.getApplicationContext());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.a;
    }

    private static boolean k(Context context) {
        Activity activityC = c(context);
        return activityC == null || !activityC.isFinishing();
    }

    public com.bumptech.glide.o f(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (ph.l.s() && !(context instanceof Application)) {
            if (context instanceof androidx.fragment.app.r) {
                return i((androidx.fragment.app.r) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return f(contextWrapper.getBaseContext());
                }
            }
        }
        return j(context);
    }

    public com.bumptech.glide.o g(View view) {
        if (ph.l.r()) {
            return f(view.getContext().getApplicationContext());
        }
        ph.k.e(view);
        ph.k.f(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity activityC = c(view.getContext());
        if (activityC != null && (activityC instanceof androidx.fragment.app.r)) {
            androidx.fragment.app.r rVar = (androidx.fragment.app.r) activityC;
            Fragment fragmentE = e(view, rVar);
            return fragmentE != null ? h(fragmentE) : i(rVar);
        }
        return f(view.getContext().getApplicationContext());
    }

    public com.bumptech.glide.o h(Fragment fragment) {
        ph.k.f(fragment.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (ph.l.r()) {
            return f(fragment.getContext().getApplicationContext());
        }
        if (fragment.getActivity() != null) {
            this.d.a(fragment.getActivity());
        }
        FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        Context context = fragment.getContext();
        return this.e.b(context, com.bumptech.glide.b.c(context.getApplicationContext()), fragment.getLifecycle(), childFragmentManager, fragment.isVisible());
    }

    @Override // android.os.Handler.Callback
    @Deprecated
    public boolean handleMessage(Message message) {
        return false;
    }

    public com.bumptech.glide.o i(androidx.fragment.app.r rVar) {
        if (ph.l.r()) {
            return f(rVar.getApplicationContext());
        }
        a(rVar);
        this.d.a(rVar);
        boolean zK = k(rVar);
        return this.e.b(rVar, com.bumptech.glide.b.c(rVar.getApplicationContext()), rVar.getLifecycle(), rVar.getSupportFragmentManager(), zK);
    }
}
