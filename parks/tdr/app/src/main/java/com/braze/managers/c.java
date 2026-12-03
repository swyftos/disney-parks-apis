package com.braze.managers;

import android.content.Context;
import com.amazon.device.messaging.ADM;
import com.braze.support.BrazeLogger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f14574c = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q0 f14576b;

    public c(Context context, q0 q0Var) {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(q0Var, "admRegistrationDataProvider");
        this.f14575a = context;
        this.f14576b = q0Var;
    }

    public static final String b() {
        return "Registering with ADM server...";
    }

    public final void a() {
        if (((z0) this.f14576b).b() != null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: M2.O
                public final Object invoke() {
                    return com.braze.managers.c.a(this.f2871a);
                }
            }, 6, (Object) null);
            z0 z0Var = (z0) this.f14576b;
            z0Var.a(z0Var.b());
        } else {
            ADM adm = new ADM(this.f14575a);
            if (adm.isSupported()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: M2.P
                    public final Object invoke() {
                        return com.braze.managers.c.b();
                    }
                }, 6, (Object) null);
                adm.startRegister();
            }
        }
    }

    public static final String a(c cVar) {
        return "The device is already registered with the ADM server and is eligible to receive ADM messages.ADM registration id: " + ((z0) cVar.f14576b).b();
    }
}
