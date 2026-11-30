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

/* JADX INFO: loaded from: classes13.dex */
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
            Set<t> setJ0 = t.this.j0();
            HashSet hashSet = new HashSet(setJ0.size());
            for (t tVar : setJ0) {
                if (tVar.m0() != null) {
                    hashSet.add(tVar.m0());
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

    private void h0(t tVar) {
        this.c.add(tVar);
    }

    private Fragment l0() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f;
    }

    private static FragmentManager p0(Fragment fragment) {
        while (fragment.getParentFragment() != null) {
            fragment = fragment.getParentFragment();
        }
        return fragment.getFragmentManager();
    }

    private boolean q0(Fragment fragment) {
        Fragment fragmentL0 = l0();
        while (true) {
            Fragment parentFragment = fragment.getParentFragment();
            if (parentFragment == null) {
                return false;
            }
            if (parentFragment.equals(fragmentL0)) {
                return true;
            }
            fragment = fragment.getParentFragment();
        }
    }

    private void r0(Context context, FragmentManager fragmentManager) {
        v0();
        t tVarR = com.bumptech.glide.b.c(context).k().r(fragmentManager);
        this.d = tVarR;
        if (equals(tVarR)) {
            return;
        }
        this.d.h0(this);
    }

    private void s0(t tVar) {
        this.c.remove(tVar);
    }

    private void v0() {
        t tVar = this.d;
        if (tVar != null) {
            tVar.s0(this);
            this.d = null;
        }
    }

    Set<t> j0() {
        t tVar = this.d;
        if (tVar == null) {
            return Collections.EMPTY_SET;
        }
        if (equals(tVar)) {
            return Collections.unmodifiableSet(this.c);
        }
        HashSet hashSet = new HashSet();
        for (t tVar2 : this.d.j0()) {
            if (q0(tVar2.l0())) {
                hashSet.add(tVar2);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    mh.a k0() {
        return this.a;
    }

    public com.bumptech.glide.k m0() {
        return this.e;
    }

    public q o0() {
        return this.b;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        FragmentManager fragmentManagerP0 = p0(this);
        if (fragmentManagerP0 == null) {
            if (Log.isLoggable("SupportRMFragment", 5)) {
                LogInstrumentation.w("SupportRMFragment", "Unable to register fragment with root, ancestor detached");
            }
        } else {
            try {
                r0(getContext(), fragmentManagerP0);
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
        v0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f = null;
        v0();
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

    void t0(Fragment fragment) {
        FragmentManager fragmentManagerP0;
        this.f = fragment;
        if (fragment == null || fragment.getContext() == null || (fragmentManagerP0 = p0(fragment)) == null) {
            return;
        }
        r0(fragment.getContext(), fragmentManagerP0);
    }

    @Override // androidx.fragment.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + l0() + "}";
    }

    public void u0(com.bumptech.glide.k kVar) {
        this.e = kVar;
    }

    @SuppressLint({"ValidFragment"})
    public t(mh.a aVar) {
        this.b = new a();
        this.c = new HashSet();
        this.a = aVar;
    }
}
