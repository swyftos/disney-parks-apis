package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class y implements LayoutInflater.Factory2 {
    final FragmentManager a;

    class a implements View.OnAttachStateChangeListener {
        final /* synthetic */ k0 a;

        a(k0 k0Var) {
            this.a = k0Var;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Fragment fragmentK = this.a.k();
            this.a.m();
            w0.u((ViewGroup) fragmentK.mView.getParent(), y.this.a).q();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    y(FragmentManager fragmentManager) {
        this.a = fragmentManager;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        k0 k0VarA;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.a);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r5.c.a);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(r5.c.b);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(r5.c.c, -1);
        String string = typedArrayObtainStyledAttributes.getString(r5.c.d);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !v.b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment fragmentN0 = resourceId != -1 ? this.a.n0(resourceId) : null;
        if (fragmentN0 == null && string != null) {
            fragmentN0 = this.a.o0(string);
        }
        if (fragmentN0 == null && id != -1) {
            fragmentN0 = this.a.n0(id);
        }
        if (fragmentN0 == null) {
            fragmentN0 = this.a.C0().a(context.getClassLoader(), attributeValue);
            fragmentN0.mFromLayout = true;
            fragmentN0.mFragmentId = resourceId != 0 ? resourceId : id;
            fragmentN0.mContainerId = id;
            fragmentN0.mTag = string;
            fragmentN0.mInLayout = true;
            FragmentManager fragmentManager = this.a;
            fragmentN0.mFragmentManager = fragmentManager;
            fragmentN0.mHost = fragmentManager.F0();
            fragmentN0.onInflate(this.a.F0().getContext(), attributeSet, fragmentN0.mSavedFragmentState);
            k0VarA = this.a.k(fragmentN0);
            if (FragmentManager.S0(2)) {
                fragmentN0.toString();
                Integer.toHexString(resourceId);
            }
        } else {
            if (fragmentN0.mInLayout) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
            }
            fragmentN0.mInLayout = true;
            FragmentManager fragmentManager2 = this.a;
            fragmentN0.mFragmentManager = fragmentManager2;
            fragmentN0.mHost = fragmentManager2.F0();
            fragmentN0.onInflate(this.a.F0().getContext(), attributeSet, fragmentN0.mSavedFragmentState);
            k0VarA = this.a.A(fragmentN0);
            if (FragmentManager.S0(2)) {
                fragmentN0.toString();
                Integer.toHexString(resourceId);
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        s5.c.g(fragmentN0, viewGroup);
        fragmentN0.mContainer = viewGroup;
        k0VarA.m();
        k0VarA.j();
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
        fragmentN0.mView.addOnAttachStateChangeListener(new a(k0VarA));
        return fragmentN0.mView;
    }
}
