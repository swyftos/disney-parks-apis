package androidx.preference;

import android.R;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class g extends Fragment implements j.c, j.a, j.b, DialogPreference.a {
    private boolean mHavePrefs;
    private boolean mInitDone;
    RecyclerView mList;
    private j mPreferenceManager;
    private Runnable mSelectPreferenceRunnable;
    private final c mDividerDecoration = new c();
    private int mLayoutResId = p.c;
    private final Handler mHandler = new a(Looper.getMainLooper());
    private final Runnable mRequestFocus = new b();

    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            g.this.p2();
        }
    }

    class b implements Runnable {
        b() {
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
        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = g.this.mList;
            recyclerView.focusableViewAvailable(recyclerView);
        }
    }

    private class c extends RecyclerView.p {
        private Drawable a;
        private int b;
        private boolean c = true;

        c() {
        }

        private boolean g(View view, RecyclerView recyclerView) {
            RecyclerView.f0 f0VarZ0 = recyclerView.z0(view);
            if (!(f0VarZ0 instanceof l) || !((l) f0VarZ0).h()) {
                return false;
            }
            boolean z = this.c;
            int iIndexOfChild = recyclerView.indexOfChild(view);
            if (iIndexOfChild >= recyclerView.getChildCount() - 1) {
                return z;
            }
            RecyclerView.f0 f0VarZ1 = recyclerView.z0(recyclerView.getChildAt(iIndexOfChild + 1));
            return (f0VarZ1 instanceof l) && ((l) f0VarZ1).g();
        }

        public void d(boolean z) {
            this.c = z;
        }

        public void e(Drawable drawable) {
            if (drawable != null) {
                this.b = drawable.getIntrinsicHeight();
            } else {
                this.b = 0;
            }
            this.a = drawable;
            g.this.mList.Q0();
        }

        public void f(int i) {
            this.b = i;
            g.this.mList.Q0();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.b0 b0Var) {
            if (g(view, recyclerView)) {
                rect.bottom = this.b;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.b0 b0Var) {
            if (this.a == null) {
                return;
            }
            int childCount = recyclerView.getChildCount();
            int width = recyclerView.getWidth();
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                if (g(childAt, recyclerView)) {
                    int y = ((int) childAt.getY()) + childAt.getHeight();
                    this.a.setBounds(0, y, width, this.b + y);
                    this.a.draw(canvas);
                }
            }
        }
    }

    public interface d {
        boolean a(g gVar, Preference preference);
    }

    public interface e {
        boolean a(g gVar, Preference preference);
    }

    public interface f {
        boolean a(g gVar, PreferenceScreen preferenceScreen);
    }

    private void A2() {
        if (this.mHandler.hasMessages(1)) {
            return;
        }
        this.mHandler.obtainMessage(1).sendToTarget();
    }

    private void B2() {
        if (this.mPreferenceManager == null) {
            throw new RuntimeException("This should be called after super.onCreate.");
        }
    }

    private void G2() {
        r2().setAdapter(null);
        PreferenceScreen preferenceScreenT2 = t2();
        if (preferenceScreenT2 != null) {
            preferenceScreenT2.V();
        }
        z2();
    }

    public void C2(Drawable drawable) {
        this.mDividerDecoration.e(drawable);
    }

    @Override // androidx.preference.j.b
    public void D1(PreferenceScreen preferenceScreen) {
        boolean zA = q2() instanceof f ? q2().a(this, preferenceScreen) : false;
        for (Fragment parentFragment = this; !zA && parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
            if (parentFragment instanceof f) {
                zA = ((f) parentFragment).a(this, preferenceScreen);
            }
        }
        if (!zA && (getContext() instanceof f)) {
            zA = ((f) getContext()).a(this, preferenceScreen);
        }
        if (zA || !(getActivity() instanceof f)) {
            return;
        }
        getActivity().a(this, preferenceScreen);
    }

    public void D2(int i) {
        this.mDividerDecoration.f(i);
    }

    public void E2(PreferenceScreen preferenceScreen) {
        if (!this.mPreferenceManager.r(preferenceScreen) || preferenceScreen == null) {
            return;
        }
        z2();
        this.mHavePrefs = true;
        if (this.mInitDone) {
            A2();
        }
    }

    public void F2(int i, String str) {
        Preference preferenceK0;
        B2();
        PreferenceScreen preferenceScreenM = this.mPreferenceManager.m(requireContext(), i, null);
        Preference preference = preferenceScreenM;
        if (str != null) {
            preferenceK0 = preferenceScreenM.K0(str);
            if (!(preferenceK0 instanceof PreferenceScreen)) {
                preference = preferenceK0;
                throw new IllegalArgumentException("Preference object with key " + str + " is not a PreferenceScreen");
            }
        }
        preference = preferenceK0;
        E2((PreferenceScreen) preference);
    }

    @Override // androidx.preference.j.a
    public void I0(Preference preference) {
        Fragment fragmentY2;
        boolean zA = q2() instanceof d ? q2().a(this, preference) : false;
        for (Fragment parentFragment = this; !zA && parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
            if (parentFragment instanceof d) {
                zA = ((d) parentFragment).a(this, preference);
            }
        }
        if (!zA && (getContext() instanceof d)) {
            zA = ((d) getContext()).a(this, preference);
        }
        if (!zA && (getActivity() instanceof d)) {
            zA = getActivity().a(this, preference);
        }
        if (!zA && getParentFragmentManager().o0("androidx.preference.PreferenceFragment.DIALOG") == null) {
            if (preference instanceof EditTextPreference) {
                fragmentY2 = androidx.preference.a.z2(preference.r());
            } else if (preference instanceof ListPreference) {
                fragmentY2 = androidx.preference.c.y2(preference.r());
            } else {
                if (!(preference instanceof MultiSelectListPreference)) {
                    throw new IllegalArgumentException("Cannot display dialog for an unknown Preference type: " + preference.getClass().getSimpleName() + ". Make sure to implement onPreferenceDisplayDialog() to handle displaying a custom dialog for this Preference.");
                }
                fragmentY2 = androidx.preference.d.y2(preference.r());
            }
            fragmentY2.setTargetFragment(this, 0);
            fragmentY2.show(getParentFragmentManager(), "androidx.preference.PreferenceFragment.DIALOG");
        }
    }

    @Override // androidx.preference.j.c
    public boolean K0(Preference preference) {
        if (preference.o() == null) {
            return false;
        }
        boolean zA = q2() instanceof e ? q2().a(this, preference) : false;
        for (Fragment parentFragment = this; !zA && parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
            if (parentFragment instanceof e) {
                zA = ((e) parentFragment).a(this, preference);
            }
        }
        if (!zA && (getContext() instanceof e)) {
            zA = ((e) getContext()).a(this, preference);
        }
        if (!zA && (getActivity() instanceof e)) {
            zA = getActivity().a(this, preference);
        }
        if (zA) {
            return true;
        }
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Bundle bundleM = preference.m();
        Fragment fragmentA = parentFragmentManager.C0().a(requireActivity().getClassLoader(), preference.o());
        fragmentA.setArguments(bundleM);
        fragmentA.setTargetFragment(this, 0);
        parentFragmentManager.r().v(((View) requireView().getParent()).getId(), fragmentA).i((String) null).k();
        return true;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TypedValue typedValue = new TypedValue();
        requireContext().getTheme().resolveAttribute(m.i, typedValue, true);
        int i = typedValue.resourceId;
        if (i == 0) {
            i = r.a;
        }
        requireContext().getTheme().applyStyle(i, false);
        j jVar = new j(requireContext());
        this.mPreferenceManager = jVar;
        jVar.p(this);
        x2(bundle, getArguments() != null ? getArguments().getString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT") : null);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        TypedArray typedArrayObtainStyledAttributes = requireContext().obtainStyledAttributes(null, s.v0, m.f, 0);
        this.mLayoutResId = typedArrayObtainStyledAttributes.getResourceId(s.w0, this.mLayoutResId);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(s.x0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(s.y0, -1);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(s.z0, true);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(requireContext());
        View viewInflate = layoutInflaterCloneInContext.inflate(this.mLayoutResId, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(R.id.list_container);
        if (!(viewFindViewById instanceof ViewGroup)) {
            throw new IllegalStateException("Content has view with id attribute 'android.R.id.list_container' that is not a ViewGroup class");
        }
        ViewGroup viewGroup2 = (ViewGroup) viewFindViewById;
        RecyclerView recyclerViewY2 = y2(layoutInflaterCloneInContext, viewGroup2, bundle);
        if (recyclerViewY2 == null) {
            throw new RuntimeException("Could not create RecyclerView");
        }
        this.mList = recyclerViewY2;
        recyclerViewY2.s(this.mDividerDecoration);
        C2(drawable);
        if (dimensionPixelSize != -1) {
            D2(dimensionPixelSize);
        }
        this.mDividerDecoration.d(z);
        if (this.mList.getParent() == null) {
            viewGroup2.addView(this.mList);
        }
        this.mHandler.post(this.mRequestFocus);
        return viewInflate;
    }

    public void onDestroyView() {
        this.mHandler.removeCallbacks(this.mRequestFocus);
        this.mHandler.removeMessages(1);
        if (this.mHavePrefs) {
            G2();
        }
        this.mList = null;
        super.onDestroyView();
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        PreferenceScreen preferenceScreenT2 = t2();
        if (preferenceScreenT2 != null) {
            Bundle bundle2 = new Bundle();
            preferenceScreenT2.m0(bundle2);
            bundle.putBundle("android:preferences", bundle2);
        }
    }

    public void onStart() {
        super.onStart();
        this.mPreferenceManager.q(this);
        this.mPreferenceManager.o(this);
    }

    public void onStop() {
        super.onStop();
        this.mPreferenceManager.q(null);
        this.mPreferenceManager.o(null);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Bundle bundle2;
        PreferenceScreen preferenceScreenT2;
        super.onViewCreated(view, bundle);
        if (bundle != null && (bundle2 = bundle.getBundle("android:preferences")) != null && (preferenceScreenT2 = t2()) != null) {
            preferenceScreenT2.l0(bundle2);
        }
        if (this.mHavePrefs) {
            p2();
            Runnable runnable = this.mSelectPreferenceRunnable;
            if (runnable != null) {
                runnable.run();
                this.mSelectPreferenceRunnable = null;
            }
        }
        this.mInitDone = true;
    }

    void p2() {
        PreferenceScreen preferenceScreenT2 = t2();
        if (preferenceScreenT2 != null) {
            r2().setAdapter(v2(preferenceScreenT2));
            preferenceScreenT2.P();
        }
        u2();
    }

    public Fragment q2() {
        return null;
    }

    @Override // androidx.preference.DialogPreference.a
    public <T extends Preference> T r0(CharSequence charSequence) {
        j jVar = this.mPreferenceManager;
        if (jVar == null) {
            return null;
        }
        return (T) jVar.a(charSequence);
    }

    public final RecyclerView r2() {
        return this.mList;
    }

    public j s2() {
        return this.mPreferenceManager;
    }

    public PreferenceScreen t2() {
        return this.mPreferenceManager.k();
    }

    protected void u2() {
    }

    protected RecyclerView.h v2(PreferenceScreen preferenceScreen) {
        return new h(preferenceScreen);
    }

    public RecyclerView.q w2() {
        return new LinearLayoutManager(requireContext());
    }

    public abstract void x2(Bundle bundle, String str);

    public RecyclerView y2(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView recyclerView;
        if (requireContext().getPackageManager().hasSystemFeature("android.hardware.type.automotive") && (recyclerView = (RecyclerView) viewGroup.findViewById(o.b)) != null) {
            return recyclerView;
        }
        RecyclerView recyclerView2 = (RecyclerView) layoutInflater.inflate(p.d, viewGroup, false);
        recyclerView2.setLayoutManager(w2());
        recyclerView2.setAccessibilityDelegateCompat(new k(recyclerView2));
        return recyclerView2;
    }

    protected void z2() {
    }
}
