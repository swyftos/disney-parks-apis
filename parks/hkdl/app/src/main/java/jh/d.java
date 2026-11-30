package jh;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class d implements b {
    private final Context a;
    final b.a b;

    d(Context context, b.a aVar) {
        this.a = context.getApplicationContext();
        this.b = aVar;
    }

    private void a() {
        r.a(this.a).d(this.b);
    }

    private void b() {
        r.a(this.a).e(this.b);
    }

    @Override // jh.l
    public void onDestroy() {
    }

    @Override // jh.l
    public void onStart() {
        a();
    }

    @Override // jh.l
    public void onStop() {
        b();
    }
}
