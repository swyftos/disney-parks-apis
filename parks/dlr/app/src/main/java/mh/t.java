package mh;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Instrumented
public class t extends Fragment implements TraceFieldInterface {
    private final mh.a a;
    private final q b;
    private final Set<t> c;
    private t d;
    private com.bumptech.glide.k e;
    private Fragment f;

    private class a implements q {
        a() {
        }

        @Override // mh.q
        public Set<com.bumptech.glide.k> a() {
            Set<t> setS = t.this.S();
            HashSet hashSet = new HashSet(setS.size());
            for (t tVar : setS) {
                if (tVar.V() != null) {
                    hashSet.add(tVar.V());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + t.this + "}";
        }
    }

    public t() {
        this(new mh.a());
    }

    private void R(t tVar) {
        this.c.add(tVar);
    }

    private Fragment U() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f;
    }

    private static FragmentManager Z(Fragment fragment) {
        while (fragment.getParentFragment() != null) {
            fragment = fragment.getParentFragment();
        }
        return fragment.getFragmentManager();
    }

    private boolean a0(Fragment fragment) {
        Fragment fragmentU = U();
        while (true) {
            Fragment parentFragment = fragment.getParentFragment();
            if (parentFragment == null) {
                return false;
            }
            if (parentFragment.equals(fragmentU)) {
                return true;
            }
            fragment = fragment.getParentFragment();
        }
    }

    private void b0(Context context, FragmentManager fragmentManager) {
        g0();
        t tVarR = com.bumptech.glide.b.c(context).k().r(fragmentManager);
        this.d = tVarR;
        if (equals(tVarR)) {
            return;
        }
        this.d.R(this);
    }

    private void c0(t tVar) {
        this.c.remove(tVar);
    }

    private void g0() {
        t tVar = this.d;
        if (tVar != null) {
            tVar.c0(this);
            this.d = null;
        }
    }

    Set<t> S() {
        t tVar = this.d;
        if (tVar == null) {
            return Collections.EMPTY_SET;
        }
        if (equals(tVar)) {
            return Collections.unmodifiableSet(this.c);
        }
        HashSet hashSet = new HashSet();
        for (t tVar2 : this.d.S()) {
            if (a0(tVar2.U())) {
                hashSet.add(tVar2);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    mh.a T() {
        return this.a;
    }

    public com.bumptech.glide.k V() {
        return this.e;
    }

    public q X() {
        return this.b;
    }

    void e0(Fragment fragment) {
        FragmentManager fragmentManagerZ;
        this.f = fragment;
        if (fragment == null || fragment.getContext() == null || (fragmentManagerZ = Z(fragment)) == null) {
            return;
        }
        b0(fragment.getContext(), fragmentManagerZ);
    }

    public void f0(com.bumptech.glide.k kVar) {
        this.e = kVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        FragmentManager fragmentManagerZ = Z(this);
        if (fragmentManagerZ == null) {
            if (Log.isLoggable("SupportRMFragment", 5)) {
                LogInstrumentation.w("SupportRMFragment", "Unable to register fragment with root, ancestor detached");
            }
        } else {
            try {
                b0(getContext(), fragmentManagerZ);
            } catch (IllegalStateException e) {
                if (Log.isLoggable("SupportRMFragment", 5)) {
                    LogInstrumentation.w("SupportRMFragment", "Unable to register fragment with root", e);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.a.c();
        g0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f = null;
        g0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.a.d();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.a.e();
    }

    @Override // androidx.fragment.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + U() + "}";
    }

    @SuppressLint({"ValidFragment"})
    public t(mh.a aVar) {
        this.b = new a();
        this.c = new HashSet();
        this.a = aVar;
    }
}
