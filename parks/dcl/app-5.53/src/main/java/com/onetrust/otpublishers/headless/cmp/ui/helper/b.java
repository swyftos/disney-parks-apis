package com.onetrust.otpublishers.headless.cmp.ui.helper;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.viewbinding.ViewBinding;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SourceDebugExtension({"SMAP\nViewBindingDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewBindingDelegate.kt\ncom/onetrust/otpublishers/headless/cmp/ui/helper/FragmentViewBindingDelegate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n1#2:74\n*E\n"})
public final class b<T extends ViewBinding> implements ReadOnlyProperty<Fragment, T> {
    public final BottomSheetDialogFragment a;
    public final FunctionReferenceImpl b;
    public T c;

    public b(BottomSheetDialogFragment bottomSheetDialogFragment, Function1 function1) {
        Intrinsics.checkNotNullParameter(bottomSheetDialogFragment, "fragment");
        Intrinsics.checkNotNullParameter(function1, "viewBindingFactory");
        this.a = bottomSheetDialogFragment;
        this.b = (FunctionReferenceImpl) function1;
        bottomSheetDialogFragment.getLifecycle().addObserver(new a(this));
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final T getValue(Fragment fragment, KProperty<?> kProperty) {
        Intrinsics.checkNotNullParameter(fragment, "thisRef");
        Intrinsics.checkNotNullParameter(kProperty, "property");
        T t = this.c;
        if (t != null) {
            return t;
        }
        if (!this.a.getViewLifecycleOwner().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.INITIALIZED)) {
            throw new IllegalStateException("Should not attempt to get bindings when Fragment views are destroyed.");
        }
        FunctionReferenceImpl functionReferenceImpl = this.b;
        View viewRequireView = fragment.requireView();
        Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
        T t2 = (T) functionReferenceImpl.invoke(viewRequireView);
        this.c = t2;
        return t2;
    }
}
