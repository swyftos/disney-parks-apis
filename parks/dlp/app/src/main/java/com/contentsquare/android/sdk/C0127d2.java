package com.contentsquare.android.sdk;

import android.app.Application;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import com.contentsquare.android.core.utils.SystemInstantiable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.d2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0127d2 implements X1.a {

    @NotNull
    public final SystemInstantiable a;

    @NotNull
    public final X1 b;
    public long c;

    @Nullable
    public InterfaceC0316w3 d;

    public C0127d2(Application application, SystemInstantiable systemInstantiable) {
        X1 x1 = new X1(application, systemInstantiable);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(systemInstantiable, "systemInstantiable");
        Intrinsics.checkNotNullParameter(x1, "genericGestureDetector");
        this.a = systemInstantiable;
        this.b = x1;
        x1.p = this;
    }

    @Override // com.contentsquare.android.sdk.X1.a
    public final void a(@NotNull C0147f2 c0147f2) {
        Z1 z1;
        InterfaceC0316w3 interfaceC0316w3;
        Intrinsics.checkNotNullParameter(c0147f2, "result");
        switch (c0147f2.b) {
            case 6:
            case 8:
            case 9:
            case 10:
                z1 = new Z1(this.c, c0147f2);
                break;
            case 7:
            default:
                z1 = null;
                break;
        }
        if (z1 == null || (interfaceC0316w3 = this.d) == null) {
            return;
        }
        interfaceC0316w3.a(z1);
    }

    public final void a(@NotNull MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        Intrinsics.checkNotNullParameter(motionEvent, "event");
        if (motionEvent.getPointerCount() > 1) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.c = this.a.currentTimeMillis();
            this.b.a();
            this.b.a(motionEvent);
        } else {
            if (actionMasked == 1) {
                this.b.b(motionEvent);
                return;
            }
            X1 x1 = this.b;
            if (actionMasked != 2) {
                x1.a();
                return;
            }
            x1.getClass();
            Intrinsics.checkNotNullParameter(motionEvent, "event");
            if (x1.m == Long.MIN_VALUE || (velocityTracker = x1.c) == null) {
                return;
            }
            velocityTracker.addMovement(motionEvent);
        }
    }
}
