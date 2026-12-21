package com.google.android.gms.common.moduleinstall.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.internal.InterfaceC2574d;
import com.google.android.gms.common.api.internal.InterfaceC2581k;
import com.google.android.gms.common.internal.AbstractC2602g;
import com.google.android.gms.common.internal.C2599d;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class l extends AbstractC2602g {
    protected l(Context context, Looper looper, C2599d c2599d, InterfaceC2574d interfaceC2574d, InterfaceC2581k interfaceC2581k) {
        super(context, looper, 308, c2599d, interfaceC2574d, interfaceC2581k);
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b
    protected final String E() {
        return "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b
    protected final String F() {
        return "com.google.android.gms.chimera.container.moduleinstall.ModuleInstallService.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b
    protected final boolean I() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b
    public final boolean S() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b, com.google.android.gms.common.api.a.f
    public final int n() {
        return 17895000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
        return iInterfaceQueryLocalInterface instanceof zaf ? (zaf) iInterfaceQueryLocalInterface : new zaf(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b
    public final com.google.android.gms.common.d[] v() {
        return G4.i.f2329b;
    }
}
