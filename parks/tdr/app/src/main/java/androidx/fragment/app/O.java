package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.R$id;
import androidx.p005lifecycle.AbstractC0862h;
import com.densowave.qrdecodelib.BuildConfig;

/* JADX INFO: compiled from: FragmentStateManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f9377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final P f9378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Fragment f9379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f9380d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9381e = -1;

    /* JADX INFO: compiled from: FragmentStateManager.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9384a;

        static {
            int[] iArr = new int[AbstractC0862h.b.values().length];
            f9384a = iArr;
            try {
                iArr[AbstractC0862h.b.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9384a[AbstractC0862h.b.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9384a[AbstractC0862h.b.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9384a[AbstractC0862h.b.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    O(B b5, P p5, Fragment fragment) {
        this.f9377a = b5;
        this.f9378b = p5;
        this.f9379c = fragment;
    }

    private boolean l(View view) {
        if (view == this.f9379c.mView) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f9379c.mView) {
                return true;
            }
        }
        return false;
    }

    void a() {
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f9379c);
        }
        Bundle bundle = this.f9379c.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        this.f9379c.performActivityCreated(bundle2);
        this.f9377a.a(this.f9379c, bundle2, false);
    }

    void b() {
        Fragment fragmentQ0 = FragmentManager.q0(this.f9379c.mContainer);
        Fragment parentFragment = this.f9379c.getParentFragment();
        if (fragmentQ0 != null && !fragmentQ0.equals(parentFragment)) {
            Fragment fragment = this.f9379c;
            E0.b.n(fragment, fragmentQ0, fragment.mContainerId);
        }
        int iJ = this.f9378b.j(this.f9379c);
        Fragment fragment2 = this.f9379c;
        fragment2.mContainer.addView(fragment2.mView, iJ);
    }

    void c() {
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f9379c);
        }
        Fragment fragment = this.f9379c;
        Fragment fragment2 = fragment.mTarget;
        O oN = null;
        if (fragment2 != null) {
            O oN2 = this.f9378b.n(fragment2.mWho);
            if (oN2 == null) {
                throw new IllegalStateException("Fragment " + this.f9379c + " declared target fragment " + this.f9379c.mTarget + " that does not belong to this FragmentManager!");
            }
            Fragment fragment3 = this.f9379c;
            fragment3.mTargetWho = fragment3.mTarget.mWho;
            fragment3.mTarget = null;
            oN = oN2;
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (oN = this.f9378b.n(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f9379c + " declared target fragment " + this.f9379c.mTargetWho + " that does not belong to this FragmentManager!");
            }
        }
        if (oN != null) {
            oN.m();
        }
        Fragment fragment4 = this.f9379c;
        fragment4.mHost = fragment4.mFragmentManager.C0();
        Fragment fragment5 = this.f9379c;
        fragment5.mParentFragment = fragment5.mFragmentManager.F0();
        this.f9377a.g(this.f9379c, false);
        this.f9379c.performAttach();
        this.f9377a.b(this.f9379c, false);
    }

    int d() {
        Fragment fragment = this.f9379c;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int iMin = this.f9381e;
        int i5 = b.f9384a[fragment.mMaxState.ordinal()];
        if (i5 != 1) {
            if (i5 == 2) {
                iMin = Math.min(iMin, 5);
            } else if (i5 != 3) {
                iMin = i5 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0);
            } else {
                iMin = Math.min(iMin, 1);
            }
        }
        Fragment fragment2 = this.f9379c;
        if (fragment2.mFromLayout) {
            if (fragment2.mInLayout) {
                iMin = Math.max(this.f9381e, 2);
                View view = this.f9379c.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f9381e < 4 ? Math.min(iMin, fragment2.mState) : Math.min(iMin, 1);
            }
        }
        Fragment fragment3 = this.f9379c;
        if (fragment3.mInDynamicContainer && fragment3.mContainer == null) {
            iMin = Math.min(iMin, 4);
        }
        if (!this.f9379c.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        Fragment fragment4 = this.f9379c;
        ViewGroup viewGroup = fragment4.mContainer;
        Z.d.a aVarS = viewGroup != null ? Z.u(viewGroup, fragment4.getParentFragmentManager()).s(this) : null;
        if (aVarS == Z.d.a.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (aVarS == Z.d.a.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            Fragment fragment5 = this.f9379c;
            if (fragment5.mRemoving) {
                iMin = fragment5.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        Fragment fragment6 = this.f9379c;
        if (fragment6.mDeferStart && fragment6.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (this.f9379c.mTransitioning) {
            iMin = Math.max(iMin, 3);
        }
        if (FragmentManager.P0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + this.f9379c);
        }
        return iMin;
    }

    void e() {
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f9379c);
        }
        Bundle bundle = this.f9379c.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        Fragment fragment = this.f9379c;
        if (fragment.mIsCreated) {
            fragment.mState = 1;
            fragment.restoreChildFragmentState();
        } else {
            this.f9377a.h(fragment, bundle2, false);
            this.f9379c.performCreate(bundle2);
            this.f9377a.c(this.f9379c, bundle2, false);
        }
    }

    void f() {
        String resourceName;
        if (this.f9379c.mFromLayout) {
            return;
        }
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f9379c);
        }
        Bundle bundle = this.f9379c.mSavedFragmentState;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterPerformGetLayoutInflater = this.f9379c.performGetLayoutInflater(bundle2);
        Fragment fragment = this.f9379c;
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i5 = fragment.mContainerId;
            if (i5 != 0) {
                if (i5 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f9379c + " for a container view with no id");
                }
                viewGroup = (ViewGroup) fragment.mFragmentManager.x0().c(this.f9379c.mContainerId);
                if (viewGroup == null) {
                    Fragment fragment2 = this.f9379c;
                    if (!fragment2.mRestored && !fragment2.mInDynamicContainer) {
                        try {
                            resourceName = fragment2.getResources().getResourceName(this.f9379c.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f9379c.mContainerId) + " (" + resourceName + ") for fragment " + this.f9379c);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    E0.b.m(this.f9379c, viewGroup);
                }
            }
        }
        Fragment fragment3 = this.f9379c;
        fragment3.mContainer = viewGroup;
        fragment3.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup, bundle2);
        if (this.f9379c.mView != null) {
            if (FragmentManager.P0(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + this.f9379c);
            }
            this.f9379c.mView.setSaveFromParentEnabled(false);
            Fragment fragment4 = this.f9379c;
            fragment4.mView.setTag(R$id.fragment_container_view_tag, fragment4);
            if (viewGroup != null) {
                b();
            }
            Fragment fragment5 = this.f9379c;
            if (fragment5.mHidden) {
                fragment5.mView.setVisibility(8);
            }
            if (this.f9379c.mView.isAttachedToWindow()) {
                Ta.Q.h0(this.f9379c.mView);
            } else {
                View view = this.f9379c.mView;
                view.addOnAttachStateChangeListener(new a(view));
            }
            this.f9379c.performViewCreated();
            B b5 = this.f9377a;
            Fragment fragment6 = this.f9379c;
            b5.m(fragment6, fragment6.mView, bundle2, false);
            int visibility = this.f9379c.mView.getVisibility();
            this.f9379c.setPostOnViewCreatedAlpha(this.f9379c.mView.getAlpha());
            Fragment fragment7 = this.f9379c;
            if (fragment7.mContainer != null && visibility == 0) {
                View viewFindFocus = fragment7.mView.findFocus();
                if (viewFindFocus != null) {
                    this.f9379c.setFocusedView(viewFindFocus);
                    if (FragmentManager.P0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + this.f9379c);
                    }
                }
                this.f9379c.mView.setAlpha(0.0f);
            }
        }
        this.f9379c.mState = 2;
    }

    void g() {
        Fragment fragmentF;
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f9379c);
        }
        Fragment fragment = this.f9379c;
        boolean zIsChangingConfigurations = true;
        boolean z4 = fragment.mRemoving && !fragment.isInBackStack();
        if (z4) {
            Fragment fragment2 = this.f9379c;
            if (!fragment2.mBeingSaved) {
                this.f9378b.B(fragment2.mWho, null);
            }
        }
        if (!z4 && !this.f9378b.p().I(this.f9379c)) {
            String str = this.f9379c.mTargetWho;
            if (str != null && (fragmentF = this.f9378b.f(str)) != null && fragmentF.mRetainInstance) {
                this.f9379c.mTarget = fragmentF;
            }
            this.f9379c.mState = 0;
            return;
        }
        AbstractC0853z<?> abstractC0853z = this.f9379c.mHost;
        if (abstractC0853z instanceof androidx.p005lifecycle.N) {
            zIsChangingConfigurations = this.f9378b.p().F();
        } else if (abstractC0853z.getContext() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) abstractC0853z.getContext()).isChangingConfigurations();
        }
        if ((z4 && !this.f9379c.mBeingSaved) || zIsChangingConfigurations) {
            this.f9378b.p().x(this.f9379c, false);
        }
        this.f9379c.performDestroy();
        this.f9377a.d(this.f9379c, false);
        for (O o5 : this.f9378b.k()) {
            if (o5 != null) {
                Fragment fragmentK = o5.k();
                if (this.f9379c.mWho.equals(fragmentK.mTargetWho)) {
                    fragmentK.mTarget = this.f9379c;
                    fragmentK.mTargetWho = null;
                }
            }
        }
        Fragment fragment3 = this.f9379c;
        String str2 = fragment3.mTargetWho;
        if (str2 != null) {
            fragment3.mTarget = this.f9378b.f(str2);
        }
        this.f9378b.s(this);
    }

    void h() {
        View view;
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f9379c);
        }
        Fragment fragment = this.f9379c;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        this.f9379c.performDestroyView();
        this.f9377a.n(this.f9379c, false);
        Fragment fragment2 = this.f9379c;
        fragment2.mContainer = null;
        fragment2.mView = null;
        fragment2.mViewLifecycleOwner = null;
        fragment2.mViewLifecycleOwnerLiveData.p(null);
        this.f9379c.mInLayout = false;
    }

    void i() {
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f9379c);
        }
        this.f9379c.performDetach();
        this.f9377a.e(this.f9379c, false);
        Fragment fragment = this.f9379c;
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if ((!fragment.mRemoving || fragment.isInBackStack()) && !this.f9378b.p().I(this.f9379c)) {
            return;
        }
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + this.f9379c);
        }
        this.f9379c.initState();
    }

    void j() {
        Fragment fragment = this.f9379c;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (FragmentManager.P0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f9379c);
            }
            Bundle bundle = this.f9379c.mSavedFragmentState;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            Fragment fragment2 = this.f9379c;
            fragment2.performCreateView(fragment2.performGetLayoutInflater(bundle2), null, bundle2);
            View view = this.f9379c.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f9379c;
                fragment3.mView.setTag(R$id.fragment_container_view_tag, fragment3);
                Fragment fragment4 = this.f9379c;
                if (fragment4.mHidden) {
                    fragment4.mView.setVisibility(8);
                }
                this.f9379c.performViewCreated();
                B b5 = this.f9377a;
                Fragment fragment5 = this.f9379c;
                b5.m(fragment5, fragment5.mView, bundle2, false);
                this.f9379c.mState = 2;
            }
        }
    }

    Fragment k() {
        return this.f9379c;
    }

    void m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f9380d) {
            if (FragmentManager.P0(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + k());
                return;
            }
            return;
        }
        try {
            this.f9380d = true;
            boolean z4 = false;
            while (true) {
                int iD = d();
                Fragment fragment = this.f9379c;
                int i5 = fragment.mState;
                if (iD == i5) {
                    if (!z4 && i5 == -1 && fragment.mRemoving && !fragment.isInBackStack() && !this.f9379c.mBeingSaved) {
                        if (FragmentManager.P0(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + this.f9379c);
                        }
                        this.f9378b.p().x(this.f9379c, true);
                        this.f9378b.s(this);
                        if (FragmentManager.P0(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + this.f9379c);
                        }
                        this.f9379c.initState();
                    }
                    Fragment fragment2 = this.f9379c;
                    if (fragment2.mHiddenChanged) {
                        if (fragment2.mView != null && (viewGroup = fragment2.mContainer) != null) {
                            Z zU = Z.u(viewGroup, fragment2.getParentFragmentManager());
                            if (this.f9379c.mHidden) {
                                zU.k(this);
                            } else {
                                zU.m(this);
                            }
                        }
                        Fragment fragment3 = this.f9379c;
                        FragmentManager fragmentManager = fragment3.mFragmentManager;
                        if (fragmentManager != null) {
                            fragmentManager.N0(fragment3);
                        }
                        Fragment fragment4 = this.f9379c;
                        fragment4.mHiddenChanged = false;
                        fragment4.onHiddenChanged(fragment4.mHidden);
                        this.f9379c.mChildFragmentManager.N();
                    }
                    return;
                }
                if (iD <= i5) {
                    switch (i5 - 1) {
                        case BuildConfig.VERSION_CODE /* -1 */:
                            i();
                            break;
                        case 0:
                            if (fragment.mBeingSaved && this.f9378b.q(fragment.mWho) == null) {
                                this.f9378b.B(this.f9379c.mWho, q());
                            }
                            g();
                            break;
                        case 1:
                            h();
                            this.f9379c.mState = 1;
                            break;
                        case 2:
                            fragment.mInLayout = false;
                            fragment.mState = 2;
                            break;
                        case 3:
                            if (FragmentManager.P0(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f9379c);
                            }
                            Fragment fragment5 = this.f9379c;
                            if (fragment5.mBeingSaved) {
                                this.f9378b.B(fragment5.mWho, q());
                            } else if (fragment5.mView != null && fragment5.mSavedViewState == null) {
                                r();
                            }
                            Fragment fragment6 = this.f9379c;
                            if (fragment6.mView != null && (viewGroup2 = fragment6.mContainer) != null) {
                                Z.u(viewGroup2, fragment6.getParentFragmentManager()).l(this);
                            }
                            this.f9379c.mState = 3;
                            break;
                        case 4:
                            u();
                            break;
                        case 5:
                            fragment.mState = 5;
                            break;
                        case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                            n();
                            break;
                    }
                } else {
                    switch (i5 + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (fragment.mView != null && (viewGroup3 = fragment.mContainer) != null) {
                                Z.u(viewGroup3, fragment.getParentFragmentManager()).j(Z.d.b.g(this.f9379c.mView.getVisibility()), this);
                            }
                            this.f9379c.mState = 4;
                            break;
                        case 5:
                            t();
                            break;
                        case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                            fragment.mState = 6;
                            break;
                        case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                            p();
                            break;
                    }
                }
                z4 = true;
            }
        } finally {
            this.f9380d = false;
        }
    }

    void n() {
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f9379c);
        }
        this.f9379c.performPause();
        this.f9377a.f(this.f9379c, false);
    }

    void o(ClassLoader classLoader) {
        Bundle bundle = this.f9379c.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (this.f9379c.mSavedFragmentState.getBundle("savedInstanceState") == null) {
            this.f9379c.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
        }
        try {
            Fragment fragment = this.f9379c;
            fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("viewState");
            Fragment fragment2 = this.f9379c;
            fragment2.mSavedViewRegistryState = fragment2.mSavedFragmentState.getBundle("viewRegistryState");
            N n5 = (N) this.f9379c.mSavedFragmentState.getParcelable("state");
            if (n5 != null) {
                Fragment fragment3 = this.f9379c;
                fragment3.mTargetWho = n5.f9374m;
                fragment3.mTargetRequestCode = n5.f9375n;
                Boolean bool = fragment3.mSavedUserVisibleHint;
                if (bool != null) {
                    fragment3.mUserVisibleHint = bool.booleanValue();
                    this.f9379c.mSavedUserVisibleHint = null;
                } else {
                    fragment3.mUserVisibleHint = n5.f9376o;
                }
            }
            Fragment fragment4 = this.f9379c;
            if (fragment4.mUserVisibleHint) {
                return;
            }
            fragment4.mDeferStart = true;
        } catch (BadParcelableException e5) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + k(), e5);
        }
    }

    void p() {
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f9379c);
        }
        View focusedView = this.f9379c.getFocusedView();
        if (focusedView != null && l(focusedView)) {
            boolean zRequestFocus = focusedView.requestFocus();
            if (FragmentManager.P0(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("requestFocus: Restoring focused view ");
                sb.append(focusedView);
                sb.append(" ");
                sb.append(zRequestFocus ? "succeeded" : "failed");
                sb.append(" on Fragment ");
                sb.append(this.f9379c);
                sb.append(" resulting in focused view ");
                sb.append(this.f9379c.mView.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        this.f9379c.setFocusedView(null);
        this.f9379c.performResume();
        this.f9377a.i(this.f9379c, false);
        this.f9378b.B(this.f9379c.mWho, null);
        Fragment fragment = this.f9379c;
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    Bundle q() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        Fragment fragment = this.f9379c;
        if (fragment.mState == -1 && (bundle = fragment.mSavedFragmentState) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new N(this.f9379c));
        if (this.f9379c.mState > 0) {
            Bundle bundle3 = new Bundle();
            this.f9379c.performSaveInstanceState(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f9377a.j(this.f9379c, bundle3, false);
            Bundle bundle4 = new Bundle();
            this.f9379c.mSavedStateRegistryController.e(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleT1 = this.f9379c.mChildFragmentManager.t1();
            if (!bundleT1.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleT1);
            }
            if (this.f9379c.mView != null) {
                r();
            }
            SparseArray<Parcelable> sparseArray = this.f9379c.mSavedViewState;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = this.f9379c.mSavedViewRegistryState;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = this.f9379c.mArguments;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    void r() {
        if (this.f9379c.mView == null) {
            return;
        }
        if (FragmentManager.P0(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + this.f9379c + " with view " + this.f9379c.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f9379c.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f9379c.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f9379c.mViewLifecycleOwner.e(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f9379c.mSavedViewRegistryState = bundle;
    }

    void s(int i5) {
        this.f9381e = i5;
    }

    void t() {
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f9379c);
        }
        this.f9379c.performStart();
        this.f9377a.k(this.f9379c, false);
    }

    void u() {
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f9379c);
        }
        this.f9379c.performStop();
        this.f9377a.l(this.f9379c, false);
    }

    O(B b5, P p5, ClassLoader classLoader, C0852y c0852y, Bundle bundle) {
        this.f9377a = b5;
        this.f9378b = p5;
        Fragment fragmentA = ((N) bundle.getParcelable("state")).a(c0852y, classLoader);
        this.f9379c = fragmentA;
        fragmentA.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        fragmentA.setArguments(bundle2);
        if (FragmentManager.P0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + fragmentA);
        }
    }

    O(B b5, P p5, Fragment fragment, Bundle bundle) {
        this.f9377a = b5;
        this.f9378b = p5;
        this.f9379c = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        fragment.mSavedFragmentState = bundle;
        fragment.mArguments = bundle.getBundle("arguments");
    }

    /* JADX INFO: compiled from: FragmentStateManager.java */
    class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f9382a;

        a(View view) {
            this.f9382a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f9382a.removeOnAttachStateChangeListener(this);
            Ta.Q.h0(this.f9382a);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
