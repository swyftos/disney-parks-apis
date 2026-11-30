package uf0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
class g implements Runnable {
    final /* synthetic */ e a;

    g(e eVar) {
        this.a = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.e) {
            this.a.a.setImageDrawable(this.a.d);
        } else {
            this.a.a.setImageDrawable(this.a.c);
        }
        this.a.a.requestLayout();
    }
}
