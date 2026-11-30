package le0;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
class d implements le0.a {
    final le0.a a;
    private final b b;

    private class a implements le0.a.InterfaceC0087a {
        private final le0.a.InterfaceC0087a a;

        public a(le0.a.InterfaceC0087a interfaceC0087a) {
            this.a = interfaceC0087a;
        }

        @Override // le0.a.InterfaceC0087a
        public void a(b bVar, String str, Object... objArr) {
            if (c(bVar)) {
                this.a.a(bVar, str, objArr);
            }
        }

        @Override // le0.a.InterfaceC0087a
        public void b(b bVar, String str, Object obj) {
            if (c(bVar)) {
                this.a.b(bVar, str, obj);
            }
        }

        @Override // le0.a.InterfaceC0087a
        public boolean c(b bVar) {
            return d.this.b.compareTo(bVar) <= 0 && this.a.c(bVar);
        }

        @Override // le0.a.InterfaceC0087a
        public void d(b bVar, String str, Object obj, Object obj2) {
            if (c(bVar)) {
                this.a.d(bVar, str, obj, obj2);
            }
        }

        @Override // le0.a.InterfaceC0087a
        public void e(b bVar, Object obj) {
            if (c(bVar)) {
                this.a.e(bVar, obj);
            }
        }
    }

    public d(le0.a aVar, b bVar) {
        this.a = aVar;
        this.b = bVar == null ? b.DEBUG : bVar;
    }

    @Override // le0.a
    public le0.a.InterfaceC0087a a(String str) {
        return new a(this.a.a(str));
    }
}
