package com.braze.storage;

import android.content.Context;
import com.braze.enums.DataStoreKey;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class v2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u2 f15325a;

    public v2(Context context) {
        kotlin.jvm.internal.t.f(context, "context");
        this.f15325a = new u2(context);
    }

    public final boolean a() {
        return kotlin.jvm.internal.t.a(this.f15325a.readBoolean(DataStoreKey.SDK_ENABLEMENT, Boolean.FALSE), Boolean.TRUE);
    }
}
