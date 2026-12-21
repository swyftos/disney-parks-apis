package com.contentsquare.android.sdk;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.annotation.CallSuper;
import ch.qos.logback.core.net.SyslogConstants;
import com.amplitude.android.migration.DatabaseConstants;
import com.contentsquare.android.core.utils.SystemInstantiable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class X1 {

    @Nullable
    public final Context a;

    @NotNull
    public final SystemInstantiable b;

    @Nullable
    public VelocityTracker c;
    public double d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public long m;
    public double n;
    public long o;

    @Nullable
    public a p;

    public interface a {
        void a(@NotNull C0177f2 c0177f2);
    }

    public X1(@Nullable Context context, @NotNull SystemInstantiable systemInstantiable) {
        Intrinsics.checkNotNullParameter(systemInstantiable, "systemInstantiable");
        this.a = context;
        this.b = systemInstantiable;
        this.m = Long.MIN_VALUE;
    }

    @CallSuper
    public void a() {
        VelocityTracker velocityTracker = this.c;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        this.m = Long.MIN_VALUE;
    }

    @CallSuper
    public final void b(@NotNull MotionEvent motionEvent) {
        int i;
        Resources resources;
        DisplayMetrics displayMetrics;
        Resources resources2;
        DisplayMetrics displayMetrics2;
        Intrinsics.checkNotNullParameter(motionEvent, DatabaseConstants.EVENT_FIELD);
        if (this.m == Long.MIN_VALUE) {
            return;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        VelocityTracker velocityTracker = this.c;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        VelocityTracker velocityTracker2 = this.c;
        if (velocityTracker2 != null) {
            velocityTracker2.computeCurrentVelocity(1000);
            VelocityTracker velocityTracker3 = this.c;
            int xVelocity = (int) ((velocityTracker3 != null ? velocityTracker3.getXVelocity(pointerId) : 0.0f) + 0.5f);
            VelocityTracker velocityTracker4 = this.c;
            int yVelocity = (int) ((velocityTracker4 != null ? velocityTracker4.getYVelocity(pointerId) : 0.0f) + 0.5f);
            Context context = this.a;
            int i2 = SyslogConstants.LOG_LOCAL4;
            int i3 = (context == null || (resources2 = context.getResources()) == null || (displayMetrics2 = resources2.getDisplayMetrics()) == null) ? 160 : displayMetrics2.densityDpi;
            float f = SyslogConstants.LOG_LOCAL4;
            int i4 = (int) ((xVelocity / (i3 / f)) + 0.5f);
            Context context2 = this.a;
            if (context2 != null && (resources = context2.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                i2 = displayMetrics.densityDpi;
            }
            this.d = Math.sqrt(Math.pow((int) ((yVelocity / (i2 / f)) + 0.5f), 2.0d) + Math.pow(i4, 2.0d));
        }
        this.i = v8.a.a(rawX, this.a);
        int iA = v8.a.a(rawY, this.a);
        this.j = iA;
        this.k = rawX;
        this.l = rawY;
        float f2 = this.g;
        float f3 = this.h;
        float f4 = this.i - f2;
        float f5 = iA - f3;
        this.n = Math.sqrt((f5 * f5) + (f4 * f4));
        this.o = this.b.currentTimeMillis() - this.m;
        C0177f2 c0177f2 = new C0177f2();
        c0177f2.e = this.n;
        c0177f2.f = this.d;
        double d = this.k;
        c0177f2.g = d;
        c0177f2.h = this.l;
        c0177f2.i = v8.a.a((int) d, this.a);
        c0177f2.j = v8.a.a((int) c0177f2.h, this.a);
        if (this.n > 24.0d) {
            c0177f2.b = this.d > 1000.0d ? 10 : 9;
            float f6 = this.i - this.g;
            float f7 = this.j - this.h;
            if (Math.abs(f6) > Math.abs(f7)) {
                i = f6 > 0.0f ? 4 : 3;
            } else {
                i = f7 > 0.0f ? 2 : 1;
            }
            c0177f2.d = i;
        } else {
            c0177f2.b = this.o < 500 ? 6 : 8;
        }
        a(c0177f2);
        a aVar = this.p;
        if (aVar != null) {
            aVar.a(c0177f2);
        }
        a();
    }

    @CallSuper
    public final void a(@NotNull MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, DatabaseConstants.EVENT_FIELD);
        Intrinsics.checkNotNullParameter(motionEvent, DatabaseConstants.EVENT_FIELD);
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        this.e = rawX;
        this.f = rawY;
        this.g = v8.a.a(rawX, this.a);
        this.h = v8.a.a(rawY, this.a);
        this.m = this.b.currentTimeMillis();
        VelocityTracker velocityTracker = this.c;
        if (velocityTracker == null) {
            this.c = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        VelocityTracker velocityTracker2 = this.c;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
    }

    public void a(@NotNull C0177f2 c0177f2) {
        Intrinsics.checkNotNullParameter(c0177f2, "gestureResult");
    }
}
