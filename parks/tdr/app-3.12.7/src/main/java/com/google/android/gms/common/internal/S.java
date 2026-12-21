package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class S extends I4.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AbstractC2597b f26620b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(AbstractC2597b abstractC2597b, Looper looper) {
        super(looper);
        this.f26620b = abstractC2597b;
    }

    private static final void a(Message message) {
        T t10 = (T) message.obj;
        t10.b();
        t10.e();
    }

    private static final boolean b(Message message) {
        int i10 = message.what;
        return i10 == 2 || i10 == 1 || i10 == 7;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.f26620b.f26637C.get() != message.arg1) {
            if (b(message)) {
                a(message);
                return;
            }
            return;
        }
        int i10 = message.what;
        if ((i10 == 1 || i10 == 7 || ((i10 == 4 && !this.f26620b.t()) || message.what == 5)) && !this.f26620b.d()) {
            a(message);
            return;
        }
        int i11 = message.what;
        if (i11 == 4) {
            this.f26620b.f26663z = new com.google.android.gms.common.b(message.arg2);
            if (AbstractC2597b.h0(this.f26620b)) {
                AbstractC2597b abstractC2597b = this.f26620b;
                if (!abstractC2597b.f26635A) {
                    abstractC2597b.i0(3, null);
                    return;
                }
            }
            AbstractC2597b abstractC2597b2 = this.f26620b;
            com.google.android.gms.common.b bVar = abstractC2597b2.f26663z != null ? abstractC2597b2.f26663z : new com.google.android.gms.common.b(8);
            this.f26620b.f26653p.a(bVar);
            this.f26620b.L(bVar);
            return;
        }
        if (i11 == 5) {
            AbstractC2597b abstractC2597b3 = this.f26620b;
            com.google.android.gms.common.b bVar2 = abstractC2597b3.f26663z != null ? abstractC2597b3.f26663z : new com.google.android.gms.common.b(8);
            this.f26620b.f26653p.a(bVar2);
            this.f26620b.L(bVar2);
            return;
        }
        if (i11 == 3) {
            Object obj = message.obj;
            com.google.android.gms.common.b bVar3 = new com.google.android.gms.common.b(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            this.f26620b.f26653p.a(bVar3);
            this.f26620b.L(bVar3);
            return;
        }
        if (i11 == 6) {
            this.f26620b.i0(5, null);
            AbstractC2597b abstractC2597b4 = this.f26620b;
            if (abstractC2597b4.f26658u != null) {
                abstractC2597b4.f26658u.S(message.arg2);
            }
            this.f26620b.M(message.arg2);
            AbstractC2597b.g0(this.f26620b, 5, 1, null);
            return;
        }
        if (i11 == 2 && !this.f26620b.b()) {
            a(message);
            return;
        }
        if (b(message)) {
            ((T) message.obj).c();
            return;
        }
        Log.wtf("GmsClient", "Don't know how to handle message: " + message.what, new Exception());
    }
}
