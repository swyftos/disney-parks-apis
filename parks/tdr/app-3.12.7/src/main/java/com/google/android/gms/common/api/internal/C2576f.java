package com.google.android.gms.common.api.internal;

import android.app.Activity;
import androidx.fragment.app.ActivityC2321u;
import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C2576f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f26474a;

    public C2576f(Activity activity) {
        C2608m.m(activity, "Activity must not be null");
        this.f26474a = activity;
    }

    public final Activity a() {
        return (Activity) this.f26474a;
    }

    public final ActivityC2321u b() {
        return (ActivityC2321u) this.f26474a;
    }

    public final boolean c() {
        return this.f26474a instanceof Activity;
    }

    public final boolean d() {
        return this.f26474a instanceof ActivityC2321u;
    }
}
