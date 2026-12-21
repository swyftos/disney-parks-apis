package com.braze.managers;

import android.content.Context;
import com.amazon.device.messaging.ADM;
import com.braze.support.BrazeLogger;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f24052c = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f24053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q0 f24054b;

    public c(Context context, q0 admRegistrationDataProvider) {
        C4448t.f(context, "context");
        C4448t.f(admRegistrationDataProvider, "admRegistrationDataProvider");
        this.f24053a = context;
        this.f24054b = admRegistrationDataProvider;
    }

    public static final String b() {
        return "Registering with ADM server...";
    }

    public final void a() {
        if (((z0) this.f24054b).b() != null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: L2.O
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.c.a(this.f5194a);
                }
            }, 6, (Object) null);
            z0 z0Var = (z0) this.f24054b;
            z0Var.a(z0Var.b());
        } else {
            ADM adm = new ADM(this.f24053a);
            if (adm.isSupported()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: L2.P
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.managers.c.b();
                    }
                }, 6, (Object) null);
                adm.startRegister();
            }
        }
    }

    public static final String a(c cVar) {
        return "The device is already registered with the ADM server and is eligible to receive ADM messages.ADM registration id: " + ((z0) cVar.f24054b).b();
    }
}
