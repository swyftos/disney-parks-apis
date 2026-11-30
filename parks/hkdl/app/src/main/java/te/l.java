package te;

import android.content.Context;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class l implements MethodChannel.MethodCallHandler {
    private final Context a;
    private final a b;
    private final n c;
    private final p d;

    l(Context context, a aVar, n nVar, p pVar) {
        this.a = context;
        this.b = aVar;
        this.c = nVar;
        this.d = pVar;
    }

    public void onMethodCall(MethodCall methodCall, final MethodChannel.Result result) {
        String str = methodCall.method;
        str.getClass();
        switch (str) {
            case "checkServiceStatus":
                int i = Integer.parseInt(methodCall.arguments.toString());
                p pVar = this.d;
                Context context = this.a;
                Objects.requireNonNull(result);
                pVar.a(i, context, new p.a() { // from class: te.c
                    @Override // te.p.a
                    public final void a(int i2) {
                        result.success(Integer.valueOf(i2));
                    }
                }, new b() { // from class: te.d
                    @Override // te.b
                    public final void onError(String str2, String str3) {
                        result.error(str2, str3, (Object) null);
                    }
                });
                break;
            case "shouldShowRequestPermissionRationale":
                int i2 = Integer.parseInt(methodCall.arguments.toString());
                n nVar = this.c;
                Objects.requireNonNull(result);
                nVar.i(i2, new n.c() { // from class: te.h
                    @Override // te.n.c
                    public final void a(boolean z) {
                        result.success(Boolean.valueOf(z));
                    }
                }, new b() { // from class: te.i
                    @Override // te.b
                    public final void onError(String str2, String str3) {
                        result.error(str2, str3, (Object) null);
                    }
                });
                break;
            case "checkPermissionStatus":
                int i3 = Integer.parseInt(methodCall.arguments.toString());
                n nVar2 = this.c;
                Objects.requireNonNull(result);
                nVar2.c(i3, new n.a() { // from class: te.e
                    @Override // te.n.a
                    public final void a(int i4) {
                        result.success(Integer.valueOf(i4));
                    }
                });
                break;
            case "openAppSettings":
                a aVar = this.b;
                Context context2 = this.a;
                Objects.requireNonNull(result);
                aVar.a(context2, new a.InterfaceC0251a() { // from class: te.j
                    @Override // te.a.InterfaceC0251a
                    public final void a(boolean z) {
                        result.success(Boolean.valueOf(z));
                    }
                }, new b() { // from class: te.k
                    @Override // te.b
                    public final void onError(String str2, String str3) {
                        result.error(str2, str3, (Object) null);
                    }
                });
                break;
            case "requestPermissions":
                List<Integer> list = (List) methodCall.arguments();
                n nVar3 = this.c;
                Objects.requireNonNull(result);
                nVar3.g(list, new n.b() { // from class: te.f
                    @Override // te.n.b
                    public final void onSuccess(Map map) {
                        result.success(map);
                    }
                }, new b() { // from class: te.g
                    @Override // te.b
                    public final void onError(String str2, String str3) {
                        result.error(str2, str3, (Object) null);
                    }
                });
                break;
            default:
                result.notImplemented();
                break;
        }
    }
}
