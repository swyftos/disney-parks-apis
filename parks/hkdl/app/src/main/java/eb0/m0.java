package eb0;

import android.content.Context;
import android.content.Intent;
import fb0.u0;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class m0 implements z {
    final /* synthetic */ d a;
    final /* synthetic */ Intent b;
    final /* synthetic */ Context c;
    final /* synthetic */ o0 d;

    m0(o0 o0Var, d dVar, Intent intent, Context context) {
        this.d = o0Var;
        this.a = dVar;
        this.b = intent;
        this.c = context;
    }

    @Override // eb0.z
    public final void zza() {
        o0 o0Var = this.d;
        o0Var.g.post(new n0(o0Var, this.a, 5, 0));
    }

    @Override // eb0.z
    public final void zzb(int i) {
        o0 o0Var = this.d;
        o0Var.g.post(new n0(o0Var, this.a, 6, i));
    }

    @Override // eb0.z
    public final void zzc() {
        if (this.b.getBooleanExtra("triggered_from_app_after_verification", false)) {
            ((u0) this.d).a.b("Splits copied and verified more than once.", new Object[0]);
        } else {
            this.b.putExtra("triggered_from_app_after_verification", true);
            this.c.sendBroadcast(this.b);
        }
    }
}
