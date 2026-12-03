package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.R$styleable;

/* JADX INFO: compiled from: FragmentLayoutInflaterFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class A implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final FragmentManager f9214a;

    A(FragmentManager fragmentManager) {
        this.f9214a = fragmentManager;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        O oA;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.f9214a);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Fragment);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(R$styleable.Fragment_android_name);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.Fragment_android_id, -1);
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.Fragment_android_tag);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !C0852y.b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment fragmentM0 = resourceId != -1 ? this.f9214a.m0(resourceId) : null;
        if (fragmentM0 == null && string != null) {
            fragmentM0 = this.f9214a.n0(string);
        }
        if (fragmentM0 == null && id != -1) {
            fragmentM0 = this.f9214a.m0(id);
        }
        if (fragmentM0 == null) {
            fragmentM0 = this.f9214a.z0().a(context.getClassLoader(), attributeValue);
            fragmentM0.mFromLayout = true;
            fragmentM0.mFragmentId = resourceId != 0 ? resourceId : id;
            fragmentM0.mContainerId = id;
            fragmentM0.mTag = string;
            fragmentM0.mInLayout = true;
            FragmentManager fragmentManager = this.f9214a;
            fragmentM0.mFragmentManager = fragmentManager;
            fragmentM0.mHost = fragmentManager.C0();
            fragmentM0.onInflate(this.f9214a.C0().getContext(), attributeSet, fragmentM0.mSavedFragmentState);
            oA = this.f9214a.l(fragmentM0);
            if (FragmentManager.P0(2)) {
                Log.v("FragmentManager", "Fragment " + fragmentM0 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        } else {
            if (fragmentM0.mInLayout) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
            }
            fragmentM0.mInLayout = true;
            FragmentManager fragmentManager2 = this.f9214a;
            fragmentM0.mFragmentManager = fragmentManager2;
            fragmentM0.mHost = fragmentManager2.C0();
            fragmentM0.onInflate(this.f9214a.C0().getContext(), attributeSet, fragmentM0.mSavedFragmentState);
            oA = this.f9214a.A(fragmentM0);
            if (FragmentManager.P0(2)) {
                Log.v("FragmentManager", "Retained Fragment " + fragmentM0 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        E0.b.g(fragmentM0, viewGroup);
        fragmentM0.mContainer = viewGroup;
        oA.m();
        oA.j();
        View view2 = fragmentM0.mView;
        if (view2 == null) {
            throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (fragmentM0.mView.getTag() == null) {
            fragmentM0.mView.setTag(string);
        }
        fragmentM0.mView.addOnAttachStateChangeListener(new a(oA));
        return fragmentM0.mView;
    }

    /* JADX INFO: compiled from: FragmentLayoutInflaterFactory.java */
    class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ O f9215a;

        a(O o5) {
            this.f9215a = o5;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Fragment fragmentK = this.f9215a.k();
            this.f9215a.m();
            Z.u((ViewGroup) fragmentK.mView.getParent(), A.this.f9214a).q();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
