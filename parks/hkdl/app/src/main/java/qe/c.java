package qe;

import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class c implements s {
    private MethodChannel.Result a;

    public c(MethodChannel.Result result) {
        this.a = result;
    }

    @Override // qe.s
    public void a(boolean z) {
        this.a.success(Boolean.valueOf(z));
    }

    @Override // qe.s
    public void b(pe.b bVar) {
        this.a.error(bVar.toString(), bVar.toDescription(), (Object) null);
    }
}
