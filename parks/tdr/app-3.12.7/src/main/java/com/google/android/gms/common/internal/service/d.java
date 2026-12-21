package com.google.android.gms.common.internal.service;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.internal.InterfaceC2574d;
import com.google.android.gms.common.api.internal.InterfaceC2581k;
import com.google.android.gms.common.internal.AbstractC2602g;
import com.google.android.gms.common.internal.C2599d;
import com.google.android.gms.common.internal.C2614t;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class d extends AbstractC2602g {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final C2614t f26770I;

    public d(Context context, Looper looper, C2599d c2599d, C2614t c2614t, InterfaceC2574d interfaceC2574d, InterfaceC2581k interfaceC2581k) {
        super(context, looper, 270, c2599d, interfaceC2574d, interfaceC2581k);
        this.f26770I = c2614t;
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b
    protected final Bundle A() {
        return this.f26770I.d();
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b
    protected final String E() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b
    protected final String F() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b
    protected final boolean I() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b, com.google.android.gms.common.api.a.f
    public final int n() {
        return 203400000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof zai ? (zai) iInterfaceQueryLocalInterface : new zai(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b
    public final com.google.android.gms.common.d[] v() {
        return G4.d.f2325b;
    }
}
