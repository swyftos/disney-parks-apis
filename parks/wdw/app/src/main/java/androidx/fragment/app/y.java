package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes13.dex */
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
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r5.c.Fragment);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(r5.c.Fragment_android_name);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(r5.c.Fragment_android_id, -1);
        String string = typedArrayObtainStyledAttributes.getString(r5.c.Fragment_android_tag);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !v.b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment fragmentO0 = resourceId != -1 ? this.a.o0(resourceId) : null;
        if (fragmentO0 == null && string != null) {
            fragmentO0 = this.a.p0(string);
        }
        if (fragmentO0 == null && id != -1) {
            fragmentO0 = this.a.o0(id);
        }
        if (fragmentO0 == null) {
            fragmentO0 = this.a.D0().a(context.getClassLoader(), attributeValue);
            fragmentO0.mFromLayout = true;
            fragmentO0.mFragmentId = resourceId != 0 ? resourceId : id;
            fragmentO0.mContainerId = id;
            fragmentO0.mTag = string;
            fragmentO0.mInLayout = true;
            FragmentManager fragmentManager = this.a;
            fragmentO0.mFragmentManager = fragmentManager;
            fragmentO0.mHost = fragmentManager.G0();
            fragmentO0.onInflate(this.a.G0().getContext(), attributeSet, fragmentO0.mSavedFragmentState);
            k0VarA = this.a.k(fragmentO0);
            if (FragmentManager.T0(2)) {
                fragmentO0.toString();
                Integer.toHexString(resourceId);
            }
        } else {
            if (fragmentO0.mInLayout) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
            }
            fragmentO0.mInLayout = true;
            FragmentManager fragmentManager2 = this.a;
            fragmentO0.mFragmentManager = fragmentManager2;
            fragmentO0.mHost = fragmentManager2.G0();
            fragmentO0.onInflate(this.a.G0().getContext(), attributeSet, fragmentO0.mSavedFragmentState);
            k0VarA = this.a.A(fragmentO0);
            if (FragmentManager.T0(2)) {
                fragmentO0.toString();
                Integer.toHexString(resourceId);
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        s5.c.g(fragmentO0, viewGroup);
        fragmentO0.mContainer = viewGroup;
        k0VarA.m();
        k0VarA.j();
        View view2 = fragmentO0.mView;
        if (view2 == null) {
            throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (fragmentO0.mView.getTag() == null) {
            fragmentO0.mView.setTag(string);
        }
        fragmentO0.mView.addOnAttachStateChangeListener(new a(k0VarA));
        return fragmentO0.mView;
    }
}
