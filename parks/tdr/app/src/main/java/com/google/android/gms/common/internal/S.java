package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class S extends J4.c {
    final /* synthetic */ AbstractC0808b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(AbstractC0808b abstractC0808b, Looper looper) {
        super(looper);
        this.b = abstractC0808b;
    }

    private static final void a(Message message) {
        T t = (T) message.obj;
        t.b();
        t.e();
    }

    private static final boolean b(Message message) {
        int i = message.what;
        return i == 2 || i == 1 || i == 7;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.b.C.get() != message.arg1) {
            if (b(message)) {
                a(message);
                return;
            }
            return;
        }
        int i = message.what;
        if ((i == 1 || i == 7 || ((i == 4 && !this.b.t()) || message.what == 5)) && !this.b.d()) {
            a(message);
            return;
        }
        int i2 = message.what;
        if (i2 == 4) {
            this.b.z = new com.google.android.gms.common.b(message.arg2);
            if (AbstractC0808b.h0(this.b)) {
                AbstractC0808b abstractC0808b = this.b;
                if (!abstractC0808b.A) {
                    abstractC0808b.i0(3, null);
                    return;
                }
            }
            AbstractC0808b abstractC0808b2 = this.b;
            com.google.android.gms.common.b bVar = abstractC0808b2.z != null ? abstractC0808b2.z : new com.google.android.gms.common.b(8);
            this.b.p.a(bVar);
            this.b.L(bVar);
            return;
        }
        if (i2 == 5) {
            AbstractC0808b abstractC0808b3 = this.b;
            com.google.android.gms.common.b bVar2 = abstractC0808b3.z != null ? abstractC0808b3.z : new com.google.android.gms.common.b(8);
            this.b.p.a(bVar2);
            this.b.L(bVar2);
            return;
        }
        if (i2 == 3) {
            Object obj = message.obj;
            com.google.android.gms.common.b bVar3 = new com.google.android.gms.common.b(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            this.b.p.a(bVar3);
            this.b.L(bVar3);
            return;
        }
        if (i2 == 6) {
            this.b.i0(5, null);
            AbstractC0808b abstractC0808b4 = this.b;
            if (abstractC0808b4.u != null) {
                abstractC0808b4.u.S(message.arg2);
            }
            this.b.M(message.arg2);
            AbstractC0808b.g0(this.b, 5, 1, null);
            return;
        }
        if (i2 == 2 && !this.b.b()) {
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
