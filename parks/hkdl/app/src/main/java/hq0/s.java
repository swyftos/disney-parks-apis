package hq0;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
class s implements Runnable {
    s() {
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (t.c == null || !t.f() || t.c.getLinkAddresses().isEmpty()) {
                t.d.postDelayed(this, 100L);
                return;
            }
            if (t.b != null && !com.cyberfend.cyfsecurity.c.f()) {
                com.cyberfend.cyfsecurity.c.e(false, t.b);
            }
            t.d.removeCallbacks(this);
            t.i();
        } catch (Exception unused) {
        }
    }
}
