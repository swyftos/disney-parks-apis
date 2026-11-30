package com.braze.managers;

import android.content.Context;
import com.amazon.device.messaging.ADM;
import com.braze.support.BrazeLogger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b {
    public static final a c = new a();
    public final Context a;
    public final l0 b;

    public b(Context context, l0 l0Var) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(l0Var, "admRegistrationDataProvider");
        this.a = context;
        this.b = l0Var;
    }

    public static final String b() {
        return "Registering with ADM server...";
    }

    public final void a() {
        if (((u0) this.b).b() != null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: ff.l0
                public final Object invoke() {
                    return com.braze.managers.b.a(this.a);
                }
            }, 6, (Object) null);
            u0 u0Var = (u0) this.b;
            u0Var.a(u0Var.b());
        } else {
            ADM adm = new ADM(this.a);
            if (adm.isSupported()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: ff.m0
                    public final Object invoke() {
                        return com.braze.managers.b.b();
                    }
                }, 6, (Object) null);
                adm.startRegister();
            }
        }
    }

    public static final String a(b bVar) {
        return "The device is already registered with the ADM server and is eligible to receive ADM messages.ADM registration id: " + ((u0) bVar.b).b();
    }
}
