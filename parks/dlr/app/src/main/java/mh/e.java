package mh;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class e implements c {
    private final Context a;
    final c.a b;

    e(Context context, c.a aVar) {
        this.a = context.getApplicationContext();
        this.b = aVar;
    }

    private void a() {
        s.a(this.a).d(this.b);
    }

    private void b() {
        s.a(this.a).e(this.b);
    }

    @Override // mh.m
    public void onDestroy() {
    }

    @Override // mh.m
    public void onStart() {
        a();
    }

    @Override // mh.m
    public void onStop() {
        b();
    }
}
