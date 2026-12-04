package com.google.android.gms.common.moduleinstall.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.internal.InterfaceC0785d;
import com.google.android.gms.common.api.internal.InterfaceC0792k;
import com.google.android.gms.common.internal.AbstractC0813g;
import com.google.android.gms.common.internal.C0810d;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class l extends AbstractC0813g {
    protected l(Context context, Looper looper, C0810d c0810d, InterfaceC0785d interfaceC0785d, InterfaceC0792k interfaceC0792k) {
        super(context, looper, 308, c0810d, interfaceC0785d, interfaceC0792k);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b
    protected final String E() {
        return "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b
    protected final String F() {
        return "com.google.android.gms.chimera.container.moduleinstall.ModuleInstallService.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b
    protected final boolean I() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b
    public final boolean S() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b, com.google.android.gms.common.api.a.f
    public final int n() {
        return 17895000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
        return iInterfaceQueryLocalInterface instanceof zaf ? (zaf) iInterfaceQueryLocalInterface : new zaf(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b
    public final com.google.android.gms.common.d[] v() {
        return H4.i.b;
    }
}
