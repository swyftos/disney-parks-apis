package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.p001lifecycle.x1;
import com.baidu.location.LocationConst;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z f8233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l0 f8234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Fragment f8235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f8236d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f8237e = -1;

    class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f8238a;

        a(View view) {
            this.f8238a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f8238a.removeOnAttachStateChangeListener(this);
            androidx.core.view.q0.i0(this.f8238a);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8240a;

        static {
            int[] iArr = new int[androidx.lifecycle.u.b.values().length];
            f8240a = iArr;
            try {
                iArr[androidx.lifecycle.u.b.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8240a[androidx.lifecycle.u.b.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8240a[androidx.lifecycle.u.b.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8240a[androidx.lifecycle.u.b.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    j0(z zVar, l0 l0Var, Fragment fragment) {
        this.f8233a = zVar;
        this.f8234b = l0Var;
        this.f8235c = fragment;
    }

    private boolean l(View view) {
        if (view == this.f8235c.mView) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f8235c.mView) {
                return true;
            }
        }
        return false;
    }

    void a() {
        if (FragmentManager.S0(3)) {
            Objects.toString(this.f8235c);
        }
        Bundle bundle = this.f8235c.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        this.f8235c.performActivityCreated(bundle2);
        this.f8233a.a(this.f8235c, bundle2, false);
    }

    void b() {
        Fragment fragmentR0 = FragmentManager.r0(this.f8235c.mContainer);
        Fragment parentFragment = this.f8235c.getParentFragment();
        if (fragmentR0 != null && !fragmentR0.equals(parentFragment)) {
            Fragment fragment = this.f8235c;
            m5.c.o(fragment, fragmentR0, fragment.mContainerId);
        }
        int iJ = this.f8234b.j(this.f8235c);
        Fragment fragment2 = this.f8235c;
        fragment2.mContainer.addView(fragment2.mView, iJ);
    }

    void c() {
        if (FragmentManager.S0(3)) {
            Objects.toString(this.f8235c);
        }
        Fragment fragment = this.f8235c;
        Fragment fragment2 = fragment.mTarget;
        j0 j0VarN = null;
        if (fragment2 != null) {
            j0 j0VarN2 = this.f8234b.n(fragment2.mWho);
            if (j0VarN2 == null) {
                throw new IllegalStateException("Fragment " + this.f8235c + " declared target fragment " + this.f8235c.mTarget + " that does not belong to this FragmentManager!");
            }
            Fragment fragment3 = this.f8235c;
            fragment3.mTargetWho = fragment3.mTarget.mWho;
            fragment3.mTarget = null;
            j0VarN = j0VarN2;
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (j0VarN = this.f8234b.n(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f8235c + " declared target fragment " + this.f8235c.mTargetWho + " that does not belong to this FragmentManager!");
            }
        }
        if (j0VarN != null) {
            j0VarN.m();
        }
        Fragment fragment4 = this.f8235c;
        fragment4.mHost = fragment4.mFragmentManager.F0();
        Fragment fragment5 = this.f8235c;
        fragment5.mParentFragment = fragment5.mFragmentManager.I0();
        this.f8233a.g(this.f8235c, false);
        this.f8235c.performAttach();
        this.f8233a.b(this.f8235c, false);
    }

    int d() {
        Fragment fragment = this.f8235c;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int iMin = this.f8237e;
        int i6 = b.f8240a[fragment.mMaxState.ordinal()];
        if (i6 != 1) {
            if (i6 == 2) {
                iMin = Math.min(iMin, 5);
            } else if (i6 != 3) {
                iMin = i6 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0);
            } else {
                iMin = Math.min(iMin, 1);
            }
        }
        Fragment fragment2 = this.f8235c;
        if (fragment2.mFromLayout) {
            if (fragment2.mInLayout) {
                iMin = Math.max(this.f8237e, 2);
                View view = this.f8235c.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f8237e < 4 ? Math.min(iMin, fragment2.mState) : Math.min(iMin, 1);
            }
        }
        if (!this.f8235c.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        Fragment fragment3 = this.f8235c;
        ViewGroup viewGroup = fragment3.mContainer;
        v0.d.a aVarS = viewGroup != null ? v0.u(viewGroup, fragment3.getParentFragmentManager()).s(this) : null;
        if (aVarS == v0.d.a.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (aVarS == v0.d.a.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            Fragment fragment4 = this.f8235c;
            if (fragment4.mRemoving) {
                iMin = fragment4.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        Fragment fragment5 = this.f8235c;
        if (fragment5.mDeferStart && fragment5.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        Fragment fragment6 = this.f8235c;
        if (fragment6.mTransitioning && fragment6.mContainer != null) {
            iMin = Math.max(iMin, 3);
        }
        if (FragmentManager.S0(2)) {
            Objects.toString(this.f8235c);
        }
        return iMin;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    void e() throws NoWhenBranchMatchedException {
        if (FragmentManager.S0(3)) {
            Objects.toString(this.f8235c);
        }
        Bundle bundle = this.f8235c.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        Fragment fragment = this.f8235c;
        if (fragment.mIsCreated) {
            fragment.mState = 1;
            fragment.restoreChildFragmentState();
        } else {
            this.f8233a.h(fragment, bundle2, false);
            this.f8235c.performCreate(bundle2);
            this.f8233a.c(this.f8235c, bundle2, false);
        }
    }

    void f() {
        String resourceName;
        if (this.f8235c.mFromLayout) {
            return;
        }
        if (FragmentManager.S0(3)) {
            Objects.toString(this.f8235c);
        }
        Bundle bundle = this.f8235c.mSavedFragmentState;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterPerformGetLayoutInflater = this.f8235c.performGetLayoutInflater(bundle2);
        Fragment fragment = this.f8235c;
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i6 = fragment.mContainerId;
            if (i6 != 0) {
                if (i6 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f8235c + " for a container view with no id");
                }
                viewGroup = (ViewGroup) fragment.mFragmentManager.z0().c(this.f8235c.mContainerId);
                if (viewGroup == null) {
                    Fragment fragment2 = this.f8235c;
                    if (!fragment2.mRestored) {
                        try {
                            resourceName = fragment2.getResources().getResourceName(this.f8235c.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f8235c.mContainerId) + " (" + resourceName + ") for fragment " + this.f8235c);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    m5.c.n(this.f8235c, viewGroup);
                }
            }
        }
        Fragment fragment3 = this.f8235c;
        fragment3.mContainer = viewGroup;
        fragment3.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup, bundle2);
        if (this.f8235c.mView != null) {
            if (FragmentManager.S0(3)) {
                Objects.toString(this.f8235c);
            }
            this.f8235c.mView.setSaveFromParentEnabled(false);
            Fragment fragment4 = this.f8235c;
            fragment4.mView.setTag(l5.b.f19764a, fragment4);
            if (viewGroup != null) {
                b();
            }
            Fragment fragment5 = this.f8235c;
            if (fragment5.mHidden) {
                fragment5.mView.setVisibility(8);
            }
            if (this.f8235c.mView.isAttachedToWindow()) {
                androidx.core.view.q0.i0(this.f8235c.mView);
            } else {
                View view = this.f8235c.mView;
                view.addOnAttachStateChangeListener(new a(view));
            }
            this.f8235c.performViewCreated();
            z zVar = this.f8233a;
            Fragment fragment6 = this.f8235c;
            zVar.m(fragment6, fragment6.mView, bundle2, false);
            int visibility = this.f8235c.mView.getVisibility();
            this.f8235c.setPostOnViewCreatedAlpha(this.f8235c.mView.getAlpha());
            Fragment fragment7 = this.f8235c;
            if (fragment7.mContainer != null && visibility == 0) {
                View viewFindFocus = fragment7.mView.findFocus();
                if (viewFindFocus != null) {
                    this.f8235c.setFocusedView(viewFindFocus);
                    if (FragmentManager.S0(2)) {
                        viewFindFocus.toString();
                        Objects.toString(this.f8235c);
                    }
                }
                this.f8235c.mView.setAlpha(0.0f);
            }
        }
        this.f8235c.mState = 2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    void g() throws NoWhenBranchMatchedException {
        Fragment fragmentF;
        if (FragmentManager.S0(3)) {
            Objects.toString(this.f8235c);
        }
        Fragment fragment = this.f8235c;
        boolean zIsChangingConfigurations = true;
        boolean z6 = fragment.mRemoving && !fragment.isInBackStack();
        if (z6) {
            Fragment fragment2 = this.f8235c;
            if (!fragment2.mBeingSaved) {
                this.f8234b.B(fragment2.mWho, null);
            }
        }
        if (!z6 && !this.f8234b.p().Q(this.f8235c)) {
            String str = this.f8235c.mTargetWho;
            if (str != null && (fragmentF = this.f8234b.f(str)) != null && fragmentF.mRetainInstance) {
                this.f8235c.mTarget = fragmentF;
            }
            this.f8235c.mState = 0;
            return;
        }
        w<?> wVar = this.f8235c.mHost;
        if (wVar instanceof x1) {
            zIsChangingConfigurations = this.f8234b.p().N();
        } else if (wVar.getContext() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) wVar.getContext()).isChangingConfigurations();
        }
        if ((z6 && !this.f8235c.mBeingSaved) || zIsChangingConfigurations) {
            this.f8234b.p().F(this.f8235c, false);
        }
        this.f8235c.performDestroy();
        this.f8233a.d(this.f8235c, false);
        for (j0 j0Var : this.f8234b.k()) {
            if (j0Var != null) {
                Fragment fragmentK = j0Var.k();
                if (this.f8235c.mWho.equals(fragmentK.mTargetWho)) {
                    fragmentK.mTarget = this.f8235c;
                    fragmentK.mTargetWho = null;
                }
            }
        }
        Fragment fragment3 = this.f8235c;
        String str2 = fragment3.mTargetWho;
        if (str2 != null) {
            fragment3.mTarget = this.f8234b.f(str2);
        }
        this.f8234b.s(this);
    }

    void h() {
        View view;
        if (FragmentManager.S0(3)) {
            Objects.toString(this.f8235c);
        }
        Fragment fragment = this.f8235c;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        this.f8235c.performDestroyView();
        this.f8233a.n(this.f8235c, false);
        Fragment fragment2 = this.f8235c;
        fragment2.mContainer = null;
        fragment2.mView = null;
        fragment2.mViewLifecycleOwner = null;
        fragment2.mViewLifecycleOwnerLiveData.setValue(null);
        this.f8235c.mInLayout = false;
    }

    void i() {
        if (FragmentManager.S0(3)) {
            Objects.toString(this.f8235c);
        }
        this.f8235c.performDetach();
        this.f8233a.e(this.f8235c, false);
        Fragment fragment = this.f8235c;
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if ((!fragment.mRemoving || fragment.isInBackStack()) && !this.f8234b.p().Q(this.f8235c)) {
            return;
        }
        if (FragmentManager.S0(3)) {
            Objects.toString(this.f8235c);
        }
        this.f8235c.initState();
    }

    void j() {
        Fragment fragment = this.f8235c;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (FragmentManager.S0(3)) {
                Objects.toString(this.f8235c);
            }
            Bundle bundle = this.f8235c.mSavedFragmentState;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            Fragment fragment2 = this.f8235c;
            fragment2.performCreateView(fragment2.performGetLayoutInflater(bundle2), null, bundle2);
            View view = this.f8235c.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f8235c;
                fragment3.mView.setTag(l5.b.f19764a, fragment3);
                Fragment fragment4 = this.f8235c;
                if (fragment4.mHidden) {
                    fragment4.mView.setVisibility(8);
                }
                this.f8235c.performViewCreated();
                z zVar = this.f8233a;
                Fragment fragment5 = this.f8235c;
                zVar.m(fragment5, fragment5.mView, bundle2, false);
                this.f8235c.mState = 2;
            }
        }
    }

    Fragment k() {
        return this.f8235c;
    }

    void m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f8236d) {
            if (FragmentManager.S0(2)) {
                Objects.toString(k());
                return;
            }
            return;
        }
        try {
            this.f8236d = true;
            boolean z6 = false;
            while (true) {
                int iD = d();
                Fragment fragment = this.f8235c;
                int i6 = fragment.mState;
                if (iD == i6) {
                    if (!z6 && i6 == -1 && fragment.mRemoving && !fragment.isInBackStack() && !this.f8235c.mBeingSaved) {
                        if (FragmentManager.S0(3)) {
                            Objects.toString(this.f8235c);
                        }
                        this.f8234b.p().F(this.f8235c, true);
                        this.f8234b.s(this);
                        if (FragmentManager.S0(3)) {
                            Objects.toString(this.f8235c);
                        }
                        this.f8235c.initState();
                    }
                    Fragment fragment2 = this.f8235c;
                    if (fragment2.mHiddenChanged) {
                        if (fragment2.mView != null && (viewGroup = fragment2.mContainer) != null) {
                            v0 v0VarU = v0.u(viewGroup, fragment2.getParentFragmentManager());
                            if (this.f8235c.mHidden) {
                                v0VarU.k(this);
                            } else {
                                v0VarU.m(this);
                            }
                        }
                        Fragment fragment3 = this.f8235c;
                        FragmentManager fragmentManager = fragment3.mFragmentManager;
                        if (fragmentManager != null) {
                            fragmentManager.Q0(fragment3);
                        }
                        Fragment fragment4 = this.f8235c;
                        fragment4.mHiddenChanged = false;
                        fragment4.onHiddenChanged(fragment4.mHidden);
                        this.f8235c.mChildFragmentManager.O();
                    }
                    return;
                }
                if (iD <= i6) {
                    switch (i6 - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            if (fragment.mBeingSaved && this.f8234b.q(fragment.mWho) == null) {
                                this.f8234b.B(this.f8235c.mWho, r());
                            }
                            g();
                            break;
                        case 1:
                            h();
                            this.f8235c.mState = 1;
                            break;
                        case 2:
                            fragment.mInLayout = false;
                            fragment.mState = 2;
                            break;
                        case 3:
                            if (FragmentManager.S0(3)) {
                                Objects.toString(this.f8235c);
                            }
                            Fragment fragment5 = this.f8235c;
                            if (fragment5.mBeingSaved) {
                                this.f8234b.B(fragment5.mWho, r());
                            } else if (fragment5.mView != null && fragment5.mSavedViewState == null) {
                                s();
                            }
                            Fragment fragment6 = this.f8235c;
                            if (fragment6.mView != null && (viewGroup2 = fragment6.mContainer) != null) {
                                v0.u(viewGroup2, fragment6.getParentFragmentManager()).l(this);
                            }
                            this.f8235c.mState = 3;
                            break;
                        case 4:
                            v();
                            break;
                        case 5:
                            fragment.mState = 5;
                            break;
                        case 6:
                            n();
                            break;
                    }
                } else {
                    switch (i6 + 1) {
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
                                v0.u(viewGroup3, fragment.getParentFragmentManager()).j(v0.d.b.from(this.f8235c.mView.getVisibility()), this);
                            }
                            this.f8235c.mState = 4;
                            break;
                        case 5:
                            u();
                            break;
                        case 6:
                            fragment.mState = 6;
                            break;
                        case 7:
                            p();
                            break;
                    }
                }
                z6 = true;
            }
        } finally {
            this.f8236d = false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    void n() throws NoWhenBranchMatchedException {
        if (FragmentManager.S0(3)) {
            Objects.toString(this.f8235c);
        }
        this.f8235c.performPause();
        this.f8233a.f(this.f8235c, false);
    }

    void o(ClassLoader classLoader) {
        Bundle bundle = this.f8235c.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (this.f8235c.mSavedFragmentState.getBundle("savedInstanceState") == null) {
            this.f8235c.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
        }
        try {
            Fragment fragment = this.f8235c;
            fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("viewState");
            Fragment fragment2 = this.f8235c;
            fragment2.mSavedViewRegistryState = fragment2.mSavedFragmentState.getBundle("viewRegistryState");
            FragmentState fragmentState = (FragmentState) this.f8235c.mSavedFragmentState.getParcelable(LocationConst.HDYawConst.KEY_HD_YAW_STATE);
            if (fragmentState != null) {
                Fragment fragment3 = this.f8235c;
                fragment3.mTargetWho = fragmentState.f8150l;
                fragment3.mTargetRequestCode = fragmentState.f8151m;
                Boolean bool = fragment3.mSavedUserVisibleHint;
                if (bool != null) {
                    fragment3.mUserVisibleHint = bool.booleanValue();
                    this.f8235c.mSavedUserVisibleHint = null;
                } else {
                    fragment3.mUserVisibleHint = fragmentState.f8152n;
                }
            }
            Fragment fragment4 = this.f8235c;
            if (fragment4.mUserVisibleHint) {
                return;
            }
            fragment4.mDeferStart = true;
        } catch (BadParcelableException e7) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + k(), e7);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    void p() throws NoWhenBranchMatchedException {
        if (FragmentManager.S0(3)) {
            Objects.toString(this.f8235c);
        }
        View focusedView = this.f8235c.getFocusedView();
        if (focusedView != null && l(focusedView)) {
            focusedView.requestFocus();
            if (FragmentManager.S0(2)) {
                focusedView.toString();
                Objects.toString(this.f8235c);
                Objects.toString(this.f8235c.mView.findFocus());
            }
        }
        this.f8235c.setFocusedView(null);
        this.f8235c.performResume();
        this.f8233a.i(this.f8235c, false);
        this.f8234b.B(this.f8235c.mWho, null);
        Fragment fragment = this.f8235c;
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    Fragment.SavedState q() {
        if (this.f8235c.mState > -1) {
            return new Fragment.SavedState(r());
        }
        return null;
    }

    Bundle r() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        Fragment fragment = this.f8235c;
        if (fragment.mState == -1 && (bundle = fragment.mSavedFragmentState) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable(LocationConst.HDYawConst.KEY_HD_YAW_STATE, new FragmentState(this.f8235c));
        if (this.f8235c.mState > -1) {
            Bundle bundle3 = new Bundle();
            this.f8235c.performSaveInstanceState(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f8233a.j(this.f8235c, bundle3, false);
            Bundle bundle4 = new Bundle();
            this.f8235c.mSavedStateRegistryController.e(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleD1 = this.f8235c.mChildFragmentManager.D1();
            if (!bundleD1.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleD1);
            }
            if (this.f8235c.mView != null) {
                s();
            }
            SparseArray<Parcelable> sparseArray = this.f8235c.mSavedViewState;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = this.f8235c.mSavedViewRegistryState;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = this.f8235c.mArguments;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    void s() {
        if (this.f8235c.mView == null) {
            return;
        }
        if (FragmentManager.S0(2)) {
            Objects.toString(this.f8235c);
            Objects.toString(this.f8235c.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f8235c.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f8235c.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f8235c.mViewLifecycleOwner.e(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f8235c.mSavedViewRegistryState = bundle;
    }

    void t(int i6) {
        this.f8237e = i6;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    void u() throws NoWhenBranchMatchedException {
        if (FragmentManager.S0(3)) {
            Objects.toString(this.f8235c);
        }
        this.f8235c.performStart();
        this.f8233a.k(this.f8235c, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    void v() throws NoWhenBranchMatchedException {
        if (FragmentManager.S0(3)) {
            Objects.toString(this.f8235c);
        }
        this.f8235c.performStop();
        this.f8233a.l(this.f8235c, false);
    }

    j0(z zVar, l0 l0Var, ClassLoader classLoader, v vVar, Bundle bundle) {
        this.f8233a = zVar;
        this.f8234b = l0Var;
        Fragment fragmentA = ((FragmentState) bundle.getParcelable(LocationConst.HDYawConst.KEY_HD_YAW_STATE)).a(vVar, classLoader);
        this.f8235c = fragmentA;
        fragmentA.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        fragmentA.setArguments(bundle2);
        if (FragmentManager.S0(2)) {
            Objects.toString(fragmentA);
        }
    }

    j0(z zVar, l0 l0Var, Fragment fragment, Bundle bundle) {
        this.f8233a = zVar;
        this.f8234b = l0Var;
        this.f8235c = fragment;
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
}
