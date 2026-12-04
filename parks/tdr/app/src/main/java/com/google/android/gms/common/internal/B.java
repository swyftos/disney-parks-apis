package com.google.android.gms.common.internal;

import android.content.Intent;
import com.google.android.gms.common.api.internal.InterfaceC0788g;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class B extends C {
    final /* synthetic */ Intent a;
    final /* synthetic */ InterfaceC0788g b;

    B(Intent intent, InterfaceC0788g interfaceC0788g, int i) {
        this.a = intent;
        this.b = interfaceC0788g;
    }

    @Override // com.google.android.gms.common.internal.C
    public final void a() {
        Intent intent = this.a;
        if (intent != null) {
            this.b.startActivityForResult(intent, 2);
        }
    }
}
