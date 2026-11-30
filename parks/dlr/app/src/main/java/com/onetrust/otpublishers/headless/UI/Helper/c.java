package com.onetrust.otpublishers.headless.UI.Helper;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.u;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@SourceDebugExtension({"SMAP\nViewBindingDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewBindingDelegate.kt\ncom/onetrust/otpublishers/headless/UI/Helper/FragmentViewBindingDelegate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n1#2:74\n*E\n"})
public final class c<T extends z9.a> implements ReadOnlyProperty<Fragment, T> {

    @NotNull
    public final com.google.android.material.bottomsheet.b a;

    @NotNull
    public final FunctionReferenceImpl b;

    @Nullable
    public T c;

    public c(@NotNull com.google.android.material.bottomsheet.b bVar, @NotNull Function1 function1) {
        Intrinsics.checkNotNullParameter(bVar, "fragment");
        Intrinsics.checkNotNullParameter(function1, "viewBindingFactory");
        this.a = bVar;
        this.b = (FunctionReferenceImpl) function1;
        bVar.getLifecycle().a(new b(this));
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final T getValue(@NotNull Fragment fragment, @NotNull KProperty<?> kProperty) {
        Intrinsics.checkNotNullParameter(fragment, "thisRef");
        Intrinsics.checkNotNullParameter(kProperty, "property");
        T t = this.c;
        if (t != null) {
            return t;
        }
        if (!this.a.getViewLifecycleOwner().getLifecycle().b().isAtLeast(u.b.INITIALIZED)) {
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
