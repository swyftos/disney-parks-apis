package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.android.gms.common.internal.C2608m;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class LifecycleCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final InterfaceC2577g f26412a;

    protected LifecycleCallback(InterfaceC2577g interfaceC2577g) {
        this.f26412a = interfaceC2577g;
    }

    public static InterfaceC2577g c(Activity activity) {
        return d(new C2576f(activity));
    }

    protected static InterfaceC2577g d(C2576f c2576f) {
        if (c2576f.d()) {
            return A0.v(c2576f.b());
        }
        if (c2576f.c()) {
            return y0.d(c2576f.a());
        }
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }

    @Keep
    private static InterfaceC2577g getChimeraLifecycleFragmentImpl(C2576f c2576f) {
        throw new IllegalStateException("Method not available in SDK.");
    }

    public Activity b() {
        Activity activityO = this.f26412a.o();
        C2608m.l(activityO);
        return activityO;
    }

    public void g() {
    }

    public void h() {
    }

    public void j() {
    }

    public void k() {
    }

    public void f(Bundle bundle) {
    }

    public void i(Bundle bundle) {
    }

    public void e(int i10, int i11, Intent intent) {
    }

    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
