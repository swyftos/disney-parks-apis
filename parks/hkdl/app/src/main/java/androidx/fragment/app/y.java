package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class y implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final FragmentManager f8363a;

    class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j0 f8364a;

        a(j0 j0Var) {
            this.f8364a = j0Var;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Fragment fragmentK = this.f8364a.k();
            this.f8364a.m();
            v0.u((ViewGroup) fragmentK.mView.getParent(), y.this.f8363a).q();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    y(FragmentManager fragmentManager) {
        this.f8363a = fragmentManager;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        j0 j0VarB;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.f8363a);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l5.c.f19767a);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(l5.c.f19768b);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(l5.c.f19769c, -1);
        String string = typedArrayObtainStyledAttributes.getString(l5.c.f19770d);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !v.b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment fragmentN0 = resourceId != -1 ? this.f8363a.n0(resourceId) : null;
        if (fragmentN0 == null && string != null) {
            fragmentN0 = this.f8363a.o0(string);
        }
        if (fragmentN0 == null && id != -1) {
            fragmentN0 = this.f8363a.n0(id);
        }
        if (fragmentN0 == null) {
            fragmentN0 = this.f8363a.C0().a(context.getClassLoader(), attributeValue);
            fragmentN0.mFromLayout = true;
            fragmentN0.mFragmentId = resourceId != 0 ? resourceId : id;
            fragmentN0.mContainerId = id;
            fragmentN0.mTag = string;
            fragmentN0.mInLayout = true;
            FragmentManager fragmentManager = this.f8363a;
            fragmentN0.mFragmentManager = fragmentManager;
            fragmentN0.mHost = fragmentManager.F0();
            fragmentN0.onInflate(this.f8363a.F0().getContext(), attributeSet, fragmentN0.mSavedFragmentState);
            j0VarB = this.f8363a.k(fragmentN0);
            if (FragmentManager.S0(2)) {
                fragmentN0.toString();
                Integer.toHexString(resourceId);
            }
        } else {
            if (fragmentN0.mInLayout) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
            }
            fragmentN0.mInLayout = true;
            FragmentManager fragmentManager2 = this.f8363a;
            fragmentN0.mFragmentManager = fragmentManager2;
            fragmentN0.mHost = fragmentManager2.F0();
            fragmentN0.onInflate(this.f8363a.F0().getContext(), attributeSet, fragmentN0.mSavedFragmentState);
            j0VarB = this.f8363a.B(fragmentN0);
            if (FragmentManager.S0(2)) {
                fragmentN0.toString();
                Integer.toHexString(resourceId);
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        m5.c.g(fragmentN0, viewGroup);
        fragmentN0.mContainer = viewGroup;
        j0VarB.m();
        j0VarB.j();
        View view2 = fragmentN0.mView;
        if (view2 == null) {
            throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (fragmentN0.mView.getTag() == null) {
            fragmentN0.mView.setTag(string);
        }
        fragmentN0.mView.addOnAttachStateChangeListener(new a(j0VarB));
        return fragmentN0.mView;
    }
}
