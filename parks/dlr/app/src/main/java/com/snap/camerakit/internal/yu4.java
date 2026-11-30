package com.snap.camerakit.internal;

import android.content.Context;
import android.os.Looper;
import android.view.accessibility.CaptioningManager;
import java.util.Locale;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class yu4 {
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final if5 l;
    public final if5 m;
    public final int n;
    public final int o;
    public final int p;
    public final if5 q;
    public if5 r;
    public int s;
    public final boolean t;
    public final boolean u;
    public final boolean v;
    public final bl4 w;
    public final xz3 x;
    public final int a = IntCompanionObject.MAX_VALUE;
    public final int b = IntCompanionObject.MAX_VALUE;
    public final int c = IntCompanionObject.MAX_VALUE;
    public final int d = IntCompanionObject.MAX_VALUE;
    public int i = IntCompanionObject.MAX_VALUE;
    public int j = IntCompanionObject.MAX_VALUE;
    public boolean k = true;

    public yu4() {
        mk2 mk2Var = u43.b;
        if5 if5Var = if5.e;
        this.l = if5Var;
        this.m = if5Var;
        this.n = 0;
        this.o = IntCompanionObject.MAX_VALUE;
        this.p = IntCompanionObject.MAX_VALUE;
        this.q = if5Var;
        this.r = if5Var;
        this.s = 0;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = bl4.b;
        int i = xz3.c;
        this.x = lq.i;
    }

    public void a(Context context) {
        CaptioningManager captioningManager;
        int i = up3.a;
        if (i >= 19) {
            if ((i >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
                this.s = 1088;
                Locale locale = captioningManager.getLocale();
                if (locale != null) {
                    this.r = u43.h(up3.k(locale));
                }
            }
        }
    }
}
