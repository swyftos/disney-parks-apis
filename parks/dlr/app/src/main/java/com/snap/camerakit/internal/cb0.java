package com.snap.camerakit.internal;

import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cb0 implements tk0 {
    public final /* synthetic */ gp5 a;

    public cb0(gp5 gp5Var) {
        this.a = gp5Var;
    }

    @Override // com.snap.camerakit.internal.tk0
    public final va0 a(rk4 rk4Var, np5 np5Var) {
        Class cls = np5Var.a;
        if (cls == Calendar.class || cls == GregorianCalendar.class) {
            return this.a;
        }
        return null;
    }

    public final String toString() {
        return "Factory[type=" + Calendar.class.getName() + "+" + GregorianCalendar.class.getName() + ",adapter=" + this.a + "]";
    }
}
