package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.android.gms.common.internal.C0819m;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class LifecycleCallback {
    protected final InterfaceC0788g a;

    protected LifecycleCallback(InterfaceC0788g interfaceC0788g) {
        this.a = interfaceC0788g;
    }

    public static InterfaceC0788g c(Activity activity) {
        return d(new C0787f(activity));
    }

    protected static InterfaceC0788g d(C0787f c0787f) {
        if (c0787f.d()) {
            return A0.v(c0787f.b());
        }
        if (c0787f.c()) {
            return y0.e(c0787f.a());
        }
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }

    @Keep
    private static InterfaceC0788g getChimeraLifecycleFragmentImpl(C0787f c0787f) {
        throw new IllegalStateException("Method not available in SDK.");
    }

    public Activity b() {
        Activity activityN = this.a.n();
        C0819m.l(activityN);
        return activityN;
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

    public void e(int i, int i2, Intent intent) {
    }

    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
