package ff0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
class d implements ff0.a {
    final ff0.a a;
    private final b b;

    private class a implements ff0.a.InterfaceC0064a {
        private final ff0.a.InterfaceC0064a a;

        public a(ff0.a.InterfaceC0064a interfaceC0064a) {
            this.a = interfaceC0064a;
        }

        @Override // ff0.a.InterfaceC0064a
        public void a(b bVar, String str, Object obj) {
            if (e(bVar)) {
                this.a.a(bVar, str, obj);
            }
        }

        @Override // ff0.a.InterfaceC0064a
        public void b(b bVar, Object obj) {
            if (e(bVar)) {
                this.a.b(bVar, obj);
            }
        }

        @Override // ff0.a.InterfaceC0064a
        public void c(b bVar, String str, Object... objArr) {
            if (e(bVar)) {
                this.a.c(bVar, str, objArr);
            }
        }

        @Override // ff0.a.InterfaceC0064a
        public void d(b bVar, String str, Object obj, Object obj2) {
            if (e(bVar)) {
                this.a.d(bVar, str, obj, obj2);
            }
        }

        @Override // ff0.a.InterfaceC0064a
        public boolean e(b bVar) {
            return d.this.b.compareTo(bVar) <= 0 && this.a.e(bVar);
        }
    }

    public d(ff0.a aVar, b bVar) {
        this.a = aVar;
        this.b = bVar == null ? b.DEBUG : bVar;
    }

    @Override // ff0.a
    public ff0.a.InterfaceC0064a a(String str) {
        return new a(this.a.a(str));
    }
}
