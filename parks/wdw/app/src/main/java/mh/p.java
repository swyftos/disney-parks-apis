package mh;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.n0;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public class p implements Handler.Callback {
    private static final b j = new a();
    private volatile com.bumptech.glide.k a;
    private final Handler d;
    private final b e;
    private final k i;
    final Map<FragmentManager, o> b = new HashMap();
    final Map<androidx.fragment.app.FragmentManager, t> c = new HashMap();
    private final androidx.collection.a<View, Fragment> f = new androidx.collection.a<>();
    private final androidx.collection.a<View, android.app.Fragment> g = new androidx.collection.a<>();
    private final Bundle h = new Bundle();

    class a implements b {
        a() {
        }

        @Override // mh.p.b
        public com.bumptech.glide.k a(com.bumptech.glide.b bVar, l lVar, q qVar, Context context) {
            return new com.bumptech.glide.k(bVar, lVar, qVar, context);
        }
    }

    public interface b {
        com.bumptech.glide.k a(com.bumptech.glide.b bVar, l lVar, q qVar, Context context);
    }

    public p(b bVar, com.bumptech.glide.e eVar) {
        this.e = bVar == null ? j : bVar;
        this.d = new Handler(Looper.getMainLooper(), this);
        this.i = b(eVar);
    }

    @TargetApi(17)
    private static void a(Activity activity) {
        if (activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    private static k b(com.bumptech.glide.e eVar) {
        if (gh.s.h && gh.s.g) {
            return eVar.a(com.bumptech.glide.c.e.class) ? new i() : new j();
        }
        return new g();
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

    @TargetApi(26)
    @Deprecated
    private void d(FragmentManager fragmentManager, androidx.collection.a<View, android.app.Fragment> aVar) {
        for (android.app.Fragment fragment : fragmentManager.getFragments()) {
            if (fragment.getView() != null) {
                aVar.put(fragment.getView(), fragment);
                d(fragment.getChildFragmentManager(), aVar);
            }
        }
    }

    private static void e(Collection<Fragment> collection, Map<View, Fragment> map) {
        if (collection == null) {
            return;
        }
        for (Fragment fragment : collection) {
            if (fragment != null && fragment.getView() != null) {
                map.put(fragment.getView(), fragment);
                e(fragment.getChildFragmentManager().F0(), map);
            }
        }
    }

    @Deprecated
    private android.app.Fragment f(View view, Activity activity) {
        this.g.clear();
        d(activity.getFragmentManager(), this.g);
        View viewFindViewById = activity.findViewById(R.id.content);
        android.app.Fragment fragment = null;
        while (!view.equals(viewFindViewById) && (fragment = (android.app.Fragment) this.g.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.g.clear();
        return fragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Fragment g(View view, androidx.fragment.app.r rVar) {
        this.f.clear();
        e(rVar.getSupportFragmentManager().F0(), this.f);
        View viewFindViewById = rVar.findViewById(R.id.content);
        Fragment fragment = null;
        while (!view.equals(viewFindViewById) && (fragment = (Fragment) this.f.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f.clear();
        return fragment;
    }

    @Deprecated
    private com.bumptech.glide.k h(Context context, FragmentManager fragmentManager, android.app.Fragment fragment, boolean z) {
        o oVarQ = q(fragmentManager, fragment);
        com.bumptech.glide.k kVarE = oVarQ.e();
        if (kVarE != null) {
            return kVarE;
        }
        com.bumptech.glide.k kVarA = this.e.a(com.bumptech.glide.b.c(context), oVarQ.c(), oVarQ.f(), context);
        if (z) {
            kVarA.onStart();
        }
        oVarQ.k(kVarA);
        return kVarA;
    }

    private com.bumptech.glide.k o(Context context) {
        if (this.a == null) {
            synchronized (this) {
                try {
                    if (this.a == null) {
                        this.a = this.e.a(com.bumptech.glide.b.c(context.getApplicationContext()), new mh.b(), new h(), context.getApplicationContext());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.a;
    }

    private o q(FragmentManager fragmentManager, android.app.Fragment fragment) {
        o oVar = this.b.get(fragmentManager);
        if (oVar != null) {
            return oVar;
        }
        o oVar2 = (o) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (oVar2 != null) {
            return oVar2;
        }
        o oVar3 = new o();
        oVar3.j(fragment);
        this.b.put(fragmentManager, oVar3);
        fragmentManager.beginTransaction().add(oVar3, "com.bumptech.glide.manager").commitAllowingStateLoss();
        this.d.obtainMessage(1, fragmentManager).sendToTarget();
        return oVar3;
    }

    private t s(androidx.fragment.app.FragmentManager fragmentManager, Fragment fragment) {
        t tVar = this.c.get(fragmentManager);
        if (tVar != null) {
            return tVar;
        }
        t tVar2 = (t) fragmentManager.p0("com.bumptech.glide.manager");
        if (tVar2 != null) {
            return tVar2;
        }
        t tVar3 = new t();
        tVar3.t0(fragment);
        this.c.put(fragmentManager, tVar3);
        fragmentManager.r().f(tVar3, "com.bumptech.glide.manager").l();
        this.d.obtainMessage(2, fragmentManager).sendToTarget();
        return tVar3;
    }

    private static boolean t(Context context) {
        Activity activityC = c(context);
        return activityC == null || !activityC.isFinishing();
    }

    private com.bumptech.glide.k u(Context context, androidx.fragment.app.FragmentManager fragmentManager, Fragment fragment, boolean z) {
        t tVarS = s(fragmentManager, fragment);
        com.bumptech.glide.k kVarM0 = tVarS.m0();
        if (kVarM0 != null) {
            return kVarM0;
        }
        com.bumptech.glide.k kVarA = this.e.a(com.bumptech.glide.b.c(context), tVarS.k0(), tVarS.o0(), context);
        if (z) {
            kVarA.onStart();
        }
        tVarS.u0(kVarA);
        return kVarA;
    }

    private boolean v(FragmentManager fragmentManager, boolean z) {
        o oVar = this.b.get(fragmentManager);
        o oVar2 = (o) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (oVar2 == oVar) {
            return true;
        }
        if (oVar2 != null && oVar2.e() != null) {
            throw new IllegalStateException("We've added two fragments with requests! Old: " + oVar2 + " New: " + oVar);
        }
        if (z || fragmentManager.isDestroyed()) {
            if (Log.isLoggable("RMRetriever", 5)) {
                if (fragmentManager.isDestroyed()) {
                    LogInstrumentation.w("RMRetriever", "Parent was destroyed before our Fragment could be added");
                } else {
                    LogInstrumentation.w("RMRetriever", "Tried adding Fragment twice and failed twice, giving up!");
                }
            }
            oVar.c().c();
            return true;
        }
        FragmentTransaction fragmentTransactionAdd = fragmentManager.beginTransaction().add(oVar, "com.bumptech.glide.manager");
        if (oVar2 != null) {
            fragmentTransactionAdd.remove(oVar2);
        }
        fragmentTransactionAdd.commitAllowingStateLoss();
        this.d.obtainMessage(1, 1, 0, fragmentManager).sendToTarget();
        if (Log.isLoggable("RMRetriever", 3)) {
            LogInstrumentation.d("RMRetriever", "We failed to add our Fragment the first time around, trying again...");
        }
        return false;
    }

    private boolean w(androidx.fragment.app.FragmentManager fragmentManager, boolean z) {
        t tVar = this.c.get(fragmentManager);
        t tVar2 = (t) fragmentManager.p0("com.bumptech.glide.manager");
        if (tVar2 == tVar) {
            return true;
        }
        if (tVar2 != null && tVar2.m0() != null) {
            throw new IllegalStateException("We've added two fragments with requests! Old: " + tVar2 + " New: " + tVar);
        }
        if (z || fragmentManager.S0()) {
            if (fragmentManager.S0()) {
                if (Log.isLoggable("RMRetriever", 5)) {
                    LogInstrumentation.w("RMRetriever", "Parent was destroyed before our Fragment could be added, all requests for the destroyed parent are cancelled");
                }
            } else if (Log.isLoggable("RMRetriever", 6)) {
                LogInstrumentation.e("RMRetriever", "ERROR: Tried adding Fragment twice and failed twice, giving up and cancelling all associated requests! This probably means you're starting loads in a unit test with an Activity that you haven't created and never create. If you're using Robolectric, create the Activity as part of your test setup");
            }
            tVar.k0().c();
            return true;
        }
        n0 n0VarF = fragmentManager.r().f(tVar, "com.bumptech.glide.manager");
        if (tVar2 != null) {
            n0VarF.u(tVar2);
        }
        n0VarF.n();
        this.d.obtainMessage(2, 1, 0, fragmentManager).sendToTarget();
        if (Log.isLoggable("RMRetriever", 3)) {
            LogInstrumentation.d("RMRetriever", "We failed to add our Fragment the first time around, trying again...");
        }
        return false;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        androidx.fragment.app.FragmentManager fragmentManager;
        androidx.fragment.app.FragmentManager fragmentManager2;
        boolean z = true;
        boolean z2 = false;
        boolean z3 = message.arg1 == 1;
        int i = message.what;
        Object objRemove = null;
        if (i != 1) {
            if (i != 2) {
                z = false;
            } else {
                androidx.fragment.app.FragmentManager fragmentManager3 = (androidx.fragment.app.FragmentManager) message.obj;
                if (w(fragmentManager3, z3)) {
                    objRemove = this.c.remove(fragmentManager3);
                    fragmentManager = fragmentManager3;
                    z2 = true;
                    fragmentManager2 = fragmentManager;
                }
                z2 = true;
                z = false;
            }
            fragmentManager2 = null;
        } else {
            FragmentManager fragmentManager4 = (FragmentManager) message.obj;
            if (v(fragmentManager4, z3)) {
                objRemove = this.b.remove(fragmentManager4);
                fragmentManager = fragmentManager4;
                z2 = true;
                fragmentManager2 = fragmentManager;
            }
            z2 = true;
            z = false;
            fragmentManager2 = null;
        }
        if (Log.isLoggable("RMRetriever", 5) && z && objRemove == null) {
            LogInstrumentation.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + fragmentManager2);
        }
        return z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public com.bumptech.glide.k i(Activity activity) {
        if (sh.l.q()) {
            return k(activity.getApplicationContext());
        }
        if (activity instanceof androidx.fragment.app.r) {
            return n((androidx.fragment.app.r) activity);
        }
        a(activity);
        this.i.a(activity);
        return h(activity, activity.getFragmentManager(), null, t(activity));
    }

    @TargetApi(17)
    @Deprecated
    public com.bumptech.glide.k j(android.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
        }
        if (sh.l.q()) {
            return k(fragment.getActivity().getApplicationContext());
        }
        if (fragment.getActivity() != null) {
            this.i.a(fragment.getActivity());
        }
        return h(fragment.getActivity(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public com.bumptech.glide.k k(Context context) {
        if (context == 0) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (sh.l.r() && !(context instanceof Application)) {
            if (context instanceof androidx.fragment.app.r) {
                return n((androidx.fragment.app.r) context);
            }
            if (context instanceof Activity) {
                return i((Activity) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return k(contextWrapper.getBaseContext());
                }
            }
        }
        return o(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public com.bumptech.glide.k l(View view) {
        if (sh.l.q()) {
            return k(view.getContext().getApplicationContext());
        }
        sh.k.d(view);
        sh.k.e(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity activityC = c(view.getContext());
        if (activityC == 0) {
            return k(view.getContext().getApplicationContext());
        }
        if (!(activityC instanceof androidx.fragment.app.r)) {
            android.app.Fragment fragmentF = f(view, activityC);
            return fragmentF == null ? i(activityC) : j(fragmentF);
        }
        androidx.fragment.app.r rVar = (androidx.fragment.app.r) activityC;
        Fragment fragmentG = g(view, rVar);
        return fragmentG != null ? m(fragmentG) : n(rVar);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public com.bumptech.glide.k m(Fragment fragment) {
        sh.k.e(fragment.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (sh.l.q()) {
            return k(fragment.getContext().getApplicationContext());
        }
        if (fragment.getActivity() != null) {
            this.i.a(fragment.getActivity());
        }
        return u(fragment.getContext(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public com.bumptech.glide.k n(androidx.fragment.app.r rVar) {
        if (sh.l.q()) {
            return k(rVar.getApplicationContext());
        }
        a(rVar);
        this.i.a(rVar);
        return u(rVar, rVar.getSupportFragmentManager(), null, t(rVar));
    }

    @Deprecated
    o p(Activity activity) {
        return q(activity.getFragmentManager(), null);
    }

    t r(androidx.fragment.app.FragmentManager fragmentManager) {
        return s(fragmentManager, null);
    }
}
