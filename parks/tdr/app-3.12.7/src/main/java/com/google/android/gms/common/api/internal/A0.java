package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import androidx.fragment.app.ActivityC2321u;
import androidx.fragment.app.Fragment;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class A0 extends Fragment implements InterfaceC2577g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final WeakHashMap f26384d = new WeakHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f26385a = Collections.synchronizedMap(new S.a());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f26386b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bundle f26387c;

    public static A0 v(ActivityC2321u activityC2321u) {
        A0 a10;
        WeakHashMap weakHashMap = f26384d;
        WeakReference weakReference = (WeakReference) weakHashMap.get(activityC2321u);
        if (weakReference != null && (a10 = (A0) weakReference.get()) != null) {
            return a10;
        }
        try {
            A0 a11 = (A0) activityC2321u.getSupportFragmentManager().n0("SupportLifecycleFragmentImpl");
            if (a11 == null || a11.isRemoving()) {
                a11 = new A0();
                activityC2321u.getSupportFragmentManager().r().e(a11, "SupportLifecycleFragmentImpl").j();
            }
            weakHashMap.put(activityC2321u, new WeakReference(a11));
            return a11;
        } catch (ClassCastException e10) {
            throw new IllegalStateException("Fragment with tag SupportLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e10);
        }
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC2577g
    public final void a(String str, LifecycleCallback lifecycleCallback) {
        if (this.f26385a.containsKey(str)) {
            throw new IllegalArgumentException("LifecycleCallback with tag " + str + " already added to this fragment.");
        }
        this.f26385a.put(str, lifecycleCallback);
        if (this.f26386b > 0) {
            new I4.c(Looper.getMainLooper()).post(new z0(this, lifecycleCallback, str));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = this.f26385a.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).a(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC2577g
    public final <T extends LifecycleCallback> T e(String str, Class<T> cls) {
        return cls.cast(this.f26385a.get(str));
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC2577g
    public final /* synthetic */ Activity o() {
        return getActivity();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        Iterator it = this.f26385a.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).e(i10, i11, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f26386b = 1;
        this.f26387c = bundle;
        for (Map.Entry entry : this.f26385a.entrySet()) {
            ((LifecycleCallback) entry.getValue()).f(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f26386b = 5;
        Iterator it = this.f26385a.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).g();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f26386b = 3;
        Iterator it = this.f26385a.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).h();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : this.f26385a.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((LifecycleCallback) entry.getValue()).i(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f26386b = 2;
        Iterator it = this.f26385a.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).j();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f26386b = 4;
        Iterator it = this.f26385a.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).k();
        }
    }
}
