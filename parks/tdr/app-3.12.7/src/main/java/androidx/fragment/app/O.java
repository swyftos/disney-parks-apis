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
import androidx.p013lifecycle.AbstractC2335h;
import com.densowave.qrdecodelib.BuildConfig;

/* JADX INFO: compiled from: FragmentStateManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f18729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final P f18730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Fragment f18731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f18732d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f18733e = -1;

    /* JADX INFO: compiled from: FragmentStateManager.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18736a;

        static {
            int[] iArr = new int[AbstractC2335h.b.values().length];
            f18736a = iArr;
            try {
                iArr[AbstractC2335h.b.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18736a[AbstractC2335h.b.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18736a[AbstractC2335h.b.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18736a[AbstractC2335h.b.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    O(B b10, P p10, Fragment fragment) {
        this.f18729a = b10;
        this.f18730b = p10;
        this.f18731c = fragment;
    }

    private boolean l(View view) {
        if (view == this.f18731c.mView) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f18731c.mView) {
                return true;
            }
        }
        return false;
    }

    void a() {
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f18731c);
        }
        Bundle bundle = this.f18731c.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        this.f18731c.performActivityCreated(bundle2);
        this.f18729a.a(this.f18731c, bundle2, false);
    }

    void b() {
        Fragment fragmentQ0 = FragmentManager.q0(this.f18731c.mContainer);
        Fragment parentFragment = this.f18731c.getParentFragment();
        if (fragmentQ0 != null && !fragmentQ0.equals(parentFragment)) {
            Fragment fragment = this.f18731c;
            D0.b.n(fragment, fragmentQ0, fragment.mContainerId);
        }
        int iJ = this.f18730b.j(this.f18731c);
        Fragment fragment2 = this.f18731c;
        fragment2.mContainer.addView(fragment2.mView, iJ);
    }

    void c() {
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f18731c);
        }
        Fragment fragment = this.f18731c;
        Fragment fragment2 = fragment.mTarget;
        O oN = null;
        if (fragment2 != null) {
            O oN2 = this.f18730b.n(fragment2.mWho);
            if (oN2 == null) {
                throw new IllegalStateException("Fragment " + this.f18731c + " declared target fragment " + this.f18731c.mTarget + " that does not belong to this FragmentManager!");
            }
            Fragment fragment3 = this.f18731c;
            fragment3.mTargetWho = fragment3.mTarget.mWho;
            fragment3.mTarget = null;
            oN = oN2;
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (oN = this.f18730b.n(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f18731c + " declared target fragment " + this.f18731c.mTargetWho + " that does not belong to this FragmentManager!");
            }
        }
        if (oN != null) {
            oN.m();
        }
        Fragment fragment4 = this.f18731c;
        fragment4.mHost = fragment4.mFragmentManager.C0();
        Fragment fragment5 = this.f18731c;
        fragment5.mParentFragment = fragment5.mFragmentManager.F0();
        this.f18729a.g(this.f18731c, false);
        this.f18731c.performAttach();
        this.f18729a.b(this.f18731c, false);
    }

    int d() {
        Fragment fragment = this.f18731c;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int iMin = this.f18733e;
        int i10 = b.f18736a[fragment.mMaxState.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                iMin = Math.min(iMin, 5);
            } else if (i10 != 3) {
                iMin = i10 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0);
            } else {
                iMin = Math.min(iMin, 1);
            }
        }
        Fragment fragment2 = this.f18731c;
        if (fragment2.mFromLayout) {
            if (fragment2.mInLayout) {
                iMin = Math.max(this.f18733e, 2);
                View view = this.f18731c.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f18733e < 4 ? Math.min(iMin, fragment2.mState) : Math.min(iMin, 1);
            }
        }
        Fragment fragment3 = this.f18731c;
        if (fragment3.mInDynamicContainer && fragment3.mContainer == null) {
            iMin = Math.min(iMin, 4);
        }
        if (!this.f18731c.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        Fragment fragment4 = this.f18731c;
        ViewGroup viewGroup = fragment4.mContainer;
        Z.d.a aVarS = viewGroup != null ? Z.u(viewGroup, fragment4.getParentFragmentManager()).s(this) : null;
        if (aVarS == Z.d.a.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (aVarS == Z.d.a.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            Fragment fragment5 = this.f18731c;
            if (fragment5.mRemoving) {
                iMin = fragment5.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        Fragment fragment6 = this.f18731c;
        if (fragment6.mDeferStart && fragment6.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (this.f18731c.mTransitioning) {
            iMin = Math.max(iMin, 3);
        }
        if (FragmentManager.P0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + this.f18731c);
        }
        return iMin;
    }

    void e() {
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f18731c);
        }
        Bundle bundle = this.f18731c.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        Fragment fragment = this.f18731c;
        if (fragment.mIsCreated) {
            fragment.mState = 1;
            fragment.restoreChildFragmentState();
        } else {
            this.f18729a.h(fragment, bundle2, false);
            this.f18731c.performCreate(bundle2);
            this.f18729a.c(this.f18731c, bundle2, false);
        }
    }

    void f() {
        String resourceName;
        if (this.f18731c.mFromLayout) {
            return;
        }
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f18731c);
        }
        Bundle bundle = this.f18731c.mSavedFragmentState;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterPerformGetLayoutInflater = this.f18731c.performGetLayoutInflater(bundle2);
        Fragment fragment = this.f18731c;
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i10 = fragment.mContainerId;
            if (i10 != 0) {
                if (i10 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f18731c + " for a container view with no id");
                }
                viewGroup = (ViewGroup) fragment.mFragmentManager.x0().c(this.f18731c.mContainerId);
                if (viewGroup == null) {
                    Fragment fragment2 = this.f18731c;
                    if (!fragment2.mRestored && !fragment2.mInDynamicContainer) {
                        try {
                            resourceName = fragment2.getResources().getResourceName(this.f18731c.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f18731c.mContainerId) + " (" + resourceName + ") for fragment " + this.f18731c);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    D0.b.m(this.f18731c, viewGroup);
                }
            }
        }
        Fragment fragment3 = this.f18731c;
        fragment3.mContainer = viewGroup;
        fragment3.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup, bundle2);
        if (this.f18731c.mView != null) {
            if (FragmentManager.P0(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + this.f18731c);
            }
            this.f18731c.mView.setSaveFromParentEnabled(false);
            Fragment fragment4 = this.f18731c;
            fragment4.mView.setTag(R$id.fragment_container_view_tag, fragment4);
            if (viewGroup != null) {
                b();
            }
            Fragment fragment5 = this.f18731c;
            if (fragment5.mHidden) {
                fragment5.mView.setVisibility(8);
            }
            if (this.f18731c.mView.isAttachedToWindow()) {
                p159m0.Q.h0(this.f18731c.mView);
            } else {
                View view = this.f18731c.mView;
                view.addOnAttachStateChangeListener(new a(view));
            }
            this.f18731c.performViewCreated();
            B b10 = this.f18729a;
            Fragment fragment6 = this.f18731c;
            b10.m(fragment6, fragment6.mView, bundle2, false);
            int visibility = this.f18731c.mView.getVisibility();
            this.f18731c.setPostOnViewCreatedAlpha(this.f18731c.mView.getAlpha());
            Fragment fragment7 = this.f18731c;
            if (fragment7.mContainer != null && visibility == 0) {
                View viewFindFocus = fragment7.mView.findFocus();
                if (viewFindFocus != null) {
                    this.f18731c.setFocusedView(viewFindFocus);
                    if (FragmentManager.P0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + this.f18731c);
                    }
                }
                this.f18731c.mView.setAlpha(0.0f);
            }
        }
        this.f18731c.mState = 2;
    }

    void g() {
        Fragment fragmentF;
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f18731c);
        }
        Fragment fragment = this.f18731c;
        boolean zIsChangingConfigurations = true;
        boolean z10 = fragment.mRemoving && !fragment.isInBackStack();
        if (z10) {
            Fragment fragment2 = this.f18731c;
            if (!fragment2.mBeingSaved) {
                this.f18730b.B(fragment2.mWho, null);
            }
        }
        if (!z10 && !this.f18730b.p().I(this.f18731c)) {
            String str = this.f18731c.mTargetWho;
            if (str != null && (fragmentF = this.f18730b.f(str)) != null && fragmentF.mRetainInstance) {
                this.f18731c.mTarget = fragmentF;
            }
            this.f18731c.mState = 0;
            return;
        }
        AbstractC2326z<?> abstractC2326z = this.f18731c.mHost;
        if (abstractC2326z instanceof androidx.p013lifecycle.N) {
            zIsChangingConfigurations = this.f18730b.p().F();
        } else if (abstractC2326z.getContext() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) abstractC2326z.getContext()).isChangingConfigurations();
        }
        if ((z10 && !this.f18731c.mBeingSaved) || zIsChangingConfigurations) {
            this.f18730b.p().x(this.f18731c, false);
        }
        this.f18731c.performDestroy();
        this.f18729a.d(this.f18731c, false);
        for (O o10 : this.f18730b.k()) {
            if (o10 != null) {
                Fragment fragmentK = o10.k();
                if (this.f18731c.mWho.equals(fragmentK.mTargetWho)) {
                    fragmentK.mTarget = this.f18731c;
                    fragmentK.mTargetWho = null;
                }
            }
        }
        Fragment fragment3 = this.f18731c;
        String str2 = fragment3.mTargetWho;
        if (str2 != null) {
            fragment3.mTarget = this.f18730b.f(str2);
        }
        this.f18730b.s(this);
    }

    void h() {
        View view;
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f18731c);
        }
        Fragment fragment = this.f18731c;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        this.f18731c.performDestroyView();
        this.f18729a.n(this.f18731c, false);
        Fragment fragment2 = this.f18731c;
        fragment2.mContainer = null;
        fragment2.mView = null;
        fragment2.mViewLifecycleOwner = null;
        fragment2.mViewLifecycleOwnerLiveData.p(null);
        this.f18731c.mInLayout = false;
    }

    void i() {
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f18731c);
        }
        this.f18731c.performDetach();
        this.f18729a.e(this.f18731c, false);
        Fragment fragment = this.f18731c;
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if ((!fragment.mRemoving || fragment.isInBackStack()) && !this.f18730b.p().I(this.f18731c)) {
            return;
        }
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + this.f18731c);
        }
        this.f18731c.initState();
    }

    void j() {
        Fragment fragment = this.f18731c;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (FragmentManager.P0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f18731c);
            }
            Bundle bundle = this.f18731c.mSavedFragmentState;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            Fragment fragment2 = this.f18731c;
            fragment2.performCreateView(fragment2.performGetLayoutInflater(bundle2), null, bundle2);
            View view = this.f18731c.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f18731c;
                fragment3.mView.setTag(R$id.fragment_container_view_tag, fragment3);
                Fragment fragment4 = this.f18731c;
                if (fragment4.mHidden) {
                    fragment4.mView.setVisibility(8);
                }
                this.f18731c.performViewCreated();
                B b10 = this.f18729a;
                Fragment fragment5 = this.f18731c;
                b10.m(fragment5, fragment5.mView, bundle2, false);
                this.f18731c.mState = 2;
            }
        }
    }

    Fragment k() {
        return this.f18731c;
    }

    void m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f18732d) {
            if (FragmentManager.P0(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + k());
                return;
            }
            return;
        }
        try {
            this.f18732d = true;
            boolean z10 = false;
            while (true) {
                int iD = d();
                Fragment fragment = this.f18731c;
                int i10 = fragment.mState;
                if (iD == i10) {
                    if (!z10 && i10 == -1 && fragment.mRemoving && !fragment.isInBackStack() && !this.f18731c.mBeingSaved) {
                        if (FragmentManager.P0(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + this.f18731c);
                        }
                        this.f18730b.p().x(this.f18731c, true);
                        this.f18730b.s(this);
                        if (FragmentManager.P0(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + this.f18731c);
                        }
                        this.f18731c.initState();
                    }
                    Fragment fragment2 = this.f18731c;
                    if (fragment2.mHiddenChanged) {
                        if (fragment2.mView != null && (viewGroup = fragment2.mContainer) != null) {
                            Z zU = Z.u(viewGroup, fragment2.getParentFragmentManager());
                            if (this.f18731c.mHidden) {
                                zU.k(this);
                            } else {
                                zU.m(this);
                            }
                        }
                        Fragment fragment3 = this.f18731c;
                        FragmentManager fragmentManager = fragment3.mFragmentManager;
                        if (fragmentManager != null) {
                            fragmentManager.N0(fragment3);
                        }
                        Fragment fragment4 = this.f18731c;
                        fragment4.mHiddenChanged = false;
                        fragment4.onHiddenChanged(fragment4.mHidden);
                        this.f18731c.mChildFragmentManager.N();
                    }
                    return;
                }
                if (iD <= i10) {
                    switch (i10 - 1) {
                        case BuildConfig.VERSION_CODE /* -1 */:
                            i();
                            break;
                        case 0:
                            if (fragment.mBeingSaved && this.f18730b.q(fragment.mWho) == null) {
                                this.f18730b.B(this.f18731c.mWho, q());
                            }
                            g();
                            break;
                        case 1:
                            h();
                            this.f18731c.mState = 1;
                            break;
                        case 2:
                            fragment.mInLayout = false;
                            fragment.mState = 2;
                            break;
                        case 3:
                            if (FragmentManager.P0(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f18731c);
                            }
                            Fragment fragment5 = this.f18731c;
                            if (fragment5.mBeingSaved) {
                                this.f18730b.B(fragment5.mWho, q());
                            } else if (fragment5.mView != null && fragment5.mSavedViewState == null) {
                                r();
                            }
                            Fragment fragment6 = this.f18731c;
                            if (fragment6.mView != null && (viewGroup2 = fragment6.mContainer) != null) {
                                Z.u(viewGroup2, fragment6.getParentFragmentManager()).l(this);
                            }
                            this.f18731c.mState = 3;
                            break;
                        case 4:
                            u();
                            break;
                        case 5:
                            fragment.mState = 5;
                            break;
                        case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                            n();
                            break;
                    }
                } else {
                    switch (i10 + 1) {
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
                                Z.u(viewGroup3, fragment.getParentFragmentManager()).j(Z.d.b.g(this.f18731c.mView.getVisibility()), this);
                            }
                            this.f18731c.mState = 4;
                            break;
                        case 5:
                            t();
                            break;
                        case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                            fragment.mState = 6;
                            break;
                        case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                            p();
                            break;
                    }
                }
                z10 = true;
            }
        } finally {
            this.f18732d = false;
        }
    }

    void n() {
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f18731c);
        }
        this.f18731c.performPause();
        this.f18729a.f(this.f18731c, false);
    }

    void o(ClassLoader classLoader) {
        Bundle bundle = this.f18731c.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (this.f18731c.mSavedFragmentState.getBundle("savedInstanceState") == null) {
            this.f18731c.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
        }
        try {
            Fragment fragment = this.f18731c;
            fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("viewState");
            Fragment fragment2 = this.f18731c;
            fragment2.mSavedViewRegistryState = fragment2.mSavedFragmentState.getBundle("viewRegistryState");
            N n10 = (N) this.f18731c.mSavedFragmentState.getParcelable("state");
            if (n10 != null) {
                Fragment fragment3 = this.f18731c;
                fragment3.mTargetWho = n10.f18726m;
                fragment3.mTargetRequestCode = n10.f18727n;
                Boolean bool = fragment3.mSavedUserVisibleHint;
                if (bool != null) {
                    fragment3.mUserVisibleHint = bool.booleanValue();
                    this.f18731c.mSavedUserVisibleHint = null;
                } else {
                    fragment3.mUserVisibleHint = n10.f18728o;
                }
            }
            Fragment fragment4 = this.f18731c;
            if (fragment4.mUserVisibleHint) {
                return;
            }
            fragment4.mDeferStart = true;
        } catch (BadParcelableException e10) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + k(), e10);
        }
    }

    void p() {
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f18731c);
        }
        View focusedView = this.f18731c.getFocusedView();
        if (focusedView != null && l(focusedView)) {
            boolean zRequestFocus = focusedView.requestFocus();
            if (FragmentManager.P0(2)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("requestFocus: Restoring focused view ");
                sb2.append(focusedView);
                sb2.append(" ");
                sb2.append(zRequestFocus ? "succeeded" : "failed");
                sb2.append(" on Fragment ");
                sb2.append(this.f18731c);
                sb2.append(" resulting in focused view ");
                sb2.append(this.f18731c.mView.findFocus());
                Log.v("FragmentManager", sb2.toString());
            }
        }
        this.f18731c.setFocusedView(null);
        this.f18731c.performResume();
        this.f18729a.i(this.f18731c, false);
        this.f18730b.B(this.f18731c.mWho, null);
        Fragment fragment = this.f18731c;
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    Bundle q() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        Fragment fragment = this.f18731c;
        if (fragment.mState == -1 && (bundle = fragment.mSavedFragmentState) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new N(this.f18731c));
        if (this.f18731c.mState > 0) {
            Bundle bundle3 = new Bundle();
            this.f18731c.performSaveInstanceState(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f18729a.j(this.f18731c, bundle3, false);
            Bundle bundle4 = new Bundle();
            this.f18731c.mSavedStateRegistryController.e(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleT1 = this.f18731c.mChildFragmentManager.t1();
            if (!bundleT1.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleT1);
            }
            if (this.f18731c.mView != null) {
                r();
            }
            SparseArray<Parcelable> sparseArray = this.f18731c.mSavedViewState;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = this.f18731c.mSavedViewRegistryState;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = this.f18731c.mArguments;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    void r() {
        if (this.f18731c.mView == null) {
            return;
        }
        if (FragmentManager.P0(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + this.f18731c + " with view " + this.f18731c.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f18731c.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f18731c.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f18731c.mViewLifecycleOwner.e(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f18731c.mSavedViewRegistryState = bundle;
    }

    void s(int i10) {
        this.f18733e = i10;
    }

    void t() {
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f18731c);
        }
        this.f18731c.performStart();
        this.f18729a.k(this.f18731c, false);
    }

    void u() {
        if (FragmentManager.P0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f18731c);
        }
        this.f18731c.performStop();
        this.f18729a.l(this.f18731c, false);
    }

    O(B b10, P p10, ClassLoader classLoader, C2325y c2325y, Bundle bundle) {
        this.f18729a = b10;
        this.f18730b = p10;
        Fragment fragmentA = ((N) bundle.getParcelable("state")).a(c2325y, classLoader);
        this.f18731c = fragmentA;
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

    O(B b10, P p10, Fragment fragment, Bundle bundle) {
        this.f18729a = b10;
        this.f18730b = p10;
        this.f18731c = fragment;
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
        final /* synthetic */ View f18734a;

        a(View view) {
            this.f18734a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f18734a.removeOnAttachStateChangeListener(this);
            p159m0.Q.h0(this.f18734a);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
