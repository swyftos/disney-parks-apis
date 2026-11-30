package xe;

import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class c implements s {
    private MethodChannel.Result a;

    public c(MethodChannel.Result result) {
        this.a = result;
    }

    @Override // xe.s
    public void a(boolean z) {
        this.a.success(Boolean.valueOf(z));
    }

    @Override // xe.s
    public void b(we.b bVar) {
        this.a.error(bVar.toString(), bVar.toDescription(), (Object) null);
    }
}
