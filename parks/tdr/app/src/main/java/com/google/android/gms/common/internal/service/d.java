package com.google.android.gms.common.internal.service;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.internal.InterfaceC0785d;
import com.google.android.gms.common.api.internal.InterfaceC0792k;
import com.google.android.gms.common.internal.AbstractC0813g;
import com.google.android.gms.common.internal.C0810d;
import com.google.android.gms.common.internal.C0825t;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class d extends AbstractC0813g {
    private final C0825t I;

    public d(Context context, Looper looper, C0810d c0810d, C0825t c0825t, InterfaceC0785d interfaceC0785d, InterfaceC0792k interfaceC0792k) {
        super(context, looper, 270, c0810d, interfaceC0785d, interfaceC0792k);
        this.I = c0825t;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b
    protected final Bundle A() {
        return this.I.d();
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b
    protected final String E() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b
    protected final String F() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b
    protected final boolean I() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b, com.google.android.gms.common.api.a.f
    public final int n() {
        return 203400000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof zai ? (zai) iInterfaceQueryLocalInterface : new zai(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b
    public final com.google.android.gms.common.d[] v() {
        return H4.d.b;
    }
}
