package y30;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class j implements b {
    private final Context _context;

    public j(Context context) {
        this._context = context;
    }

    @Override // y30.b
    public void a(String str) {
        Intent intent = new Intent("on-queue-passed");
        intent.putExtra("queue-it-token", str);
        w5.a.b(this._context).d(intent);
    }

    @Override // y30.b
    public void b(String str) {
        Intent intent = new Intent("on-changed-queue-url");
        intent.putExtra("url", str);
        w5.a.b(this._context).d(intent);
    }

    @Override // y30.b
    public void c() {
        w5.a.b(this._context).d(new Intent("on-webview-close"));
    }

    @Override // y30.b
    public void d() {
        w5.a.b(this._context).d(new Intent("queue-activity-closed"));
    }

    @Override // y30.b
    public void e() {
        w5.a.b(this._context).d(new Intent("on-session-restart"));
    }

    @Override // y30.b
    public void f(String str) {
        Intent intent = new Intent("on-queue-error");
        intent.putExtra("error-message", str);
        w5.a.b(this._context).d(intent);
    }
}
