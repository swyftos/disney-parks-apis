package com.adobe.marketing.mobile.internal.util;

import android.os.Bundle;
import android.view.View;
import androidx.activity.a1;
import androidx.activity.t0;
import androidx.activity.v0;
import androidx.lifecycle.e0;
import androidx.lifecycle.g0;
import androidx.lifecycle.u;
import androidx.lifecycle.w1;
import androidx.lifecycle.x1;
import androidx.lifecycle.y1;
import androidx.lifecycle.z1;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\u0006J\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/adobe/marketing/mobile/internal/util/b;", "Landroidx/lifecycle/e0;", "Landroidx/lifecycle/x1;", "Ln9/j;", "Landroidx/activity/v0;", "<init>", "()V", "", "e", "f", "Landroid/view/View;", "view", "b", "(Landroid/view/View;)V", "c", "Landroidx/lifecycle/g0;", "a", "Landroidx/lifecycle/g0;", "lifecycleRegistry", "Landroidx/lifecycle/w1;", "Landroidx/lifecycle/w1;", "store", "Ln9/i;", "Ln9/i;", "savedStateRegistryController", "Landroidx/activity/t0;", "d", "Landroidx/activity/t0;", "dispatcher", "Landroidx/lifecycle/u;", "getLifecycle", "()Landroidx/lifecycle/u;", "lifecycle", "getViewModelStore", "()Landroidx/lifecycle/w1;", "viewModelStore", "Ln9/g;", "getSavedStateRegistry", "()Ln9/g;", "savedStateRegistry", "getOnBackPressedDispatcher", "()Landroidx/activity/t0;", "onBackPressedDispatcher", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class b implements e0, x1, n9.j, v0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final g0 lifecycleRegistry = new g0(this);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final w1 store = new w1();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final n9.i savedStateRegistryController = n9.i.c.b(this);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final t0 dispatcher = new t0(new Runnable() { // from class: com.adobe.marketing.mobile.internal.util.a
        @Override // java.lang.Runnable
        public final void run() {
            b.d();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d() {
    }

    public final void b(@Nullable View view) {
        if (view != null) {
            y1.b(view, this);
            z1.b(view, this);
            n9.n.b(view, this);
            a1.b(view, this);
        }
    }

    public final void c(@Nullable View view) {
        if (view != null) {
            y1.b(view, (e0) null);
            z1.b(view, (x1) null);
            n9.n.b(view, (n9.j) null);
        }
    }

    public final void e() {
        this.savedStateRegistryController.d((Bundle) null);
        this.lifecycleRegistry.i(u.a.ON_CREATE);
    }

    public final void f() {
        this.lifecycleRegistry.i(u.a.ON_DESTROY);
        this.store.a();
    }

    @NotNull
    public u getLifecycle() {
        return this.lifecycleRegistry;
    }

    @NotNull
    /* JADX INFO: renamed from: getOnBackPressedDispatcher, reason: from getter */
    public t0 getDispatcher() {
        return this.dispatcher;
    }

    @NotNull
    public n9.g getSavedStateRegistry() {
        return this.savedStateRegistryController.b();
    }

    @NotNull
    /* JADX INFO: renamed from: getViewModelStore, reason: from getter */
    public w1 getStore() {
        return this.store;
    }
}
