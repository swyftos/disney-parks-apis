package com.disney.wdpro.photopasscommons.ext;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\nJ$\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u00042\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\fH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/photopasscommons/ext/i;", "Lz9/a;", "T", "Lkotlin/properties/ReadOnlyProperty;", "Landroidx/fragment/app/Fragment;", "fragment", "Lkotlin/Function1;", "Landroid/view/View;", "viewBindingFactory", "<init>", "(Landroidx/fragment/app/Fragment;Lkotlin/jvm/functions/Function1;)V", "thisRef", "Lkotlin/reflect/KProperty;", "property", "c", "(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KProperty;)Lz9/a;", "Landroidx/fragment/app/Fragment;", "b", "()Landroidx/fragment/app/Fragment;", "Lkotlin/jvm/functions/Function1;", "getViewBindingFactory", "()Lkotlin/jvm/functions/Function1;", "binding", "Lz9/a;", "photopasscommons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFragmentViewBindingDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewBindingDelegate.kt\ncom/disney/wdpro/photopasscommons/ext/FragmentViewBindingDelegate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,60:1\n1#2:61\n*E\n"})
public final class i<T extends z9.a> implements ReadOnlyProperty<Fragment, T> {

    @Nullable
    private T binding;

    @NotNull
    private final Fragment fragment;

    @NotNull
    private final Function1<View, T> viewBindingFactory;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/disney/wdpro/photopasscommons/ext/i$a", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Landroidx/lifecycle/e0;", "owner", "", "onCreate", "(Landroidx/lifecycle/e0;)V", "onDestroy", "Landroidx/lifecycle/s0;", "viewLifecycleOwnerLiveDataObserver", "Landroidx/lifecycle/s0;", "getViewLifecycleOwnerLiveDataObserver", "()Landroidx/lifecycle/s0;", "photopasscommons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements DefaultLifecycleObserver {
        final /* synthetic */ i<T> this$0;
        private final s0<e0> viewLifecycleOwnerLiveDataObserver;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasscommons.ext.i$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/photopasscommons/ext/i$a$a", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Landroidx/lifecycle/e0;", "owner", "", "onDestroy", "(Landroidx/lifecycle/e0;)V", "photopasscommons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0036a implements DefaultLifecycleObserver {
            final /* synthetic */ i<T> this$0;

            C0036a(i<T> iVar) {
                this.this$0 = iVar;
            }

            public /* bridge */ void onCreate(e0 e0Var) {
                super.onCreate(e0Var);
            }

            public void onDestroy(e0 owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                ((i) this.this$0).binding = null;
            }

            public /* bridge */ void onPause(e0 e0Var) {
                super.onPause(e0Var);
            }

            public /* bridge */ void onResume(e0 e0Var) {
                super.onResume(e0Var);
            }

            public /* bridge */ void onStart(e0 e0Var) {
                super.onStart(e0Var);
            }

            public /* bridge */ void onStop(e0 e0Var) {
                super.onStop(e0Var);
            }
        }

        a(final i<T> iVar) {
            this.this$0 = iVar;
            this.viewLifecycleOwnerLiveDataObserver = new s0() { // from class: com.disney.wdpro.photopasscommons.ext.h
                public final void onChanged(Object obj) {
                    i.a.b(iVar, (e0) obj);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(i iVar, e0 e0Var) {
            if (e0Var == null) {
                return;
            }
            e0Var.getLifecycle().a(new C0036a(iVar));
        }

        public void onCreate(e0 owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            this.this$0.getFragment().getViewLifecycleOwnerLiveData().observeForever(this.viewLifecycleOwnerLiveDataObserver);
        }

        public void onDestroy(e0 owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            this.this$0.getFragment().getViewLifecycleOwnerLiveData().removeObserver(this.viewLifecycleOwnerLiveDataObserver);
        }

        public /* bridge */ void onPause(e0 e0Var) {
            super.onPause(e0Var);
        }

        public /* bridge */ void onResume(e0 e0Var) {
            super.onResume(e0Var);
        }

        public /* bridge */ void onStart(e0 e0Var) {
            super.onStart(e0Var);
        }

        public /* bridge */ void onStop(e0 e0Var) {
            super.onStop(e0Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i(@NotNull Fragment fragment, @NotNull Function1<? super View, ? extends T> function1) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(function1, "viewBindingFactory");
        this.fragment = fragment;
        this.viewBindingFactory = function1;
        fragment.getLifecycle().a(new a(this));
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Fragment getFragment() {
        return this.fragment;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public T getValue(@NotNull Fragment thisRef, @NotNull KProperty<?> property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        T t = this.binding;
        if (t != null) {
            return t;
        }
        if (!this.fragment.getViewLifecycleOwner().getLifecycle().b().isAtLeast(u.b.INITIALIZED)) {
            throw new IllegalStateException("Should not attempt to get bindings when Fragment views are destroyed.");
        }
        Function1<View, T> function1 = this.viewBindingFactory;
        View viewRequireView = thisRef.requireView();
        Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
        T t2 = (T) function1.invoke(viewRequireView);
        this.binding = t2;
        return t2;
    }
}
