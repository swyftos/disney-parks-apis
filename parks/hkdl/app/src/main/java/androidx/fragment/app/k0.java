package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Deprecated
public abstract class k0 extends androidx.viewpager.widget.a {
    private final int mBehavior;
    private m0 mCurTransaction;
    private Fragment mCurrentPrimaryItem;
    private boolean mExecutingFinishUpdate;
    private final FragmentManager mFragmentManager;
    private ArrayList<Fragment> mFragments;
    private ArrayList<Fragment.SavedState> mSavedState;

    @Deprecated
    public k0(FragmentManager fragmentManager) {
        this(fragmentManager, 0);
    }

    public void a(ViewGroup viewGroup, int i6, Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.mCurTransaction == null) {
            this.mCurTransaction = this.mFragmentManager.r();
        }
        while (this.mSavedState.size() <= i6) {
            this.mSavedState.add(null);
        }
        this.mSavedState.set(i6, fragment.isAdded() ? this.mFragmentManager.G1(fragment) : null);
        this.mFragments.set(i6, null);
        this.mCurTransaction.u(fragment);
        if (fragment.equals(this.mCurrentPrimaryItem)) {
            this.mCurrentPrimaryItem = null;
        }
    }

    public void b(ViewGroup viewGroup) {
        m0 m0Var = this.mCurTransaction;
        if (m0Var != null) {
            if (!this.mExecutingFinishUpdate) {
                try {
                    this.mExecutingFinishUpdate = true;
                    m0Var.n();
                    this.mExecutingFinishUpdate = false;
                } catch (Throwable th) {
                    this.mExecutingFinishUpdate = false;
                    throw th;
                }
            }
            this.mCurTransaction = null;
        }
    }

    public Object g(ViewGroup viewGroup, int i6) {
        Fragment.SavedState savedState;
        Fragment fragment;
        if (this.mFragments.size() > i6 && (fragment = this.mFragments.get(i6)) != null) {
            return fragment;
        }
        if (this.mCurTransaction == null) {
            this.mCurTransaction = this.mFragmentManager.r();
        }
        Fragment fragmentP = p(i6);
        if (this.mSavedState.size() > i6 && (savedState = this.mSavedState.get(i6)) != null) {
            fragmentP.setInitialSavedState(savedState);
        }
        while (this.mFragments.size() <= i6) {
            this.mFragments.add(null);
        }
        fragmentP.setMenuVisibility(false);
        if (this.mBehavior == 0) {
            fragmentP.setUserVisibleHint(false);
        }
        this.mFragments.set(i6, fragmentP);
        this.mCurTransaction.b(viewGroup.getId(), fragmentP);
        if (this.mBehavior == 1) {
            this.mCurTransaction.y(fragmentP, androidx.lifecycle.u.b.STARTED);
        }
        return fragmentP;
    }

    public boolean h(View view, Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    public void j(Parcelable parcelable, ClassLoader classLoader) {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            this.mSavedState.clear();
            this.mFragments.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    this.mSavedState.add((Fragment.SavedState) parcelable2);
                }
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    int i6 = Integer.parseInt(str.substring(1));
                    Fragment fragmentA0 = this.mFragmentManager.A0(bundle, str);
                    if (fragmentA0 != null) {
                        while (this.mFragments.size() <= i6) {
                            this.mFragments.add(null);
                        }
                        fragmentA0.setMenuVisibility(false);
                        this.mFragments.set(i6, fragmentA0);
                    }
                }
            }
        }
    }

    public Parcelable k() {
        Bundle bundle;
        if (this.mSavedState.size() > 0) {
            bundle = new Bundle();
            Fragment.SavedState[] savedStateArr = new Fragment.SavedState[this.mSavedState.size()];
            this.mSavedState.toArray(savedStateArr);
            bundle.putParcelableArray("states", savedStateArr);
        } else {
            bundle = null;
        }
        for (int i6 = 0; i6 < this.mFragments.size(); i6++) {
            Fragment fragment = this.mFragments.get(i6);
            if (fragment != null && fragment.isAdded()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                this.mFragmentManager.s1(bundle, "f" + i6, fragment);
            }
        }
        return bundle;
    }

    public void l(ViewGroup viewGroup, int i6, Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.mCurrentPrimaryItem;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                if (this.mBehavior == 1) {
                    if (this.mCurTransaction == null) {
                        this.mCurTransaction = this.mFragmentManager.r();
                    }
                    this.mCurTransaction.y(this.mCurrentPrimaryItem, androidx.lifecycle.u.b.STARTED);
                } else {
                    this.mCurrentPrimaryItem.setUserVisibleHint(false);
                }
            }
            fragment.setMenuVisibility(true);
            if (this.mBehavior == 1) {
                if (this.mCurTransaction == null) {
                    this.mCurTransaction = this.mFragmentManager.r();
                }
                this.mCurTransaction.y(fragment, androidx.lifecycle.u.b.RESUMED);
            } else {
                fragment.setUserVisibleHint(true);
            }
            this.mCurrentPrimaryItem = fragment;
        }
    }

    public void n(ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }

    public abstract Fragment p(int i6);

    public k0(FragmentManager fragmentManager, int i6) {
        this.mCurTransaction = null;
        this.mSavedState = new ArrayList<>();
        this.mFragments = new ArrayList<>();
        this.mCurrentPrimaryItem = null;
        this.mFragmentManager = fragmentManager;
        this.mBehavior = i6;
    }
}
