package tf0;

/* JADX INFO: loaded from: classes3.dex */
class d implements tf0.a {
    final tf0.a a;
    private final b b;

    private class a implements tf0.a.InterfaceC0199a {
        private final tf0.a.InterfaceC0199a a;

        public a(tf0.a.InterfaceC0199a interfaceC0199a) {
            this.a = interfaceC0199a;
        }

        @Override // tf0.a.InterfaceC0199a
        public void a(b bVar, Object obj) {
            if (c(bVar)) {
                this.a.a(bVar, obj);
            }
        }

        @Override // tf0.a.InterfaceC0199a
        public void b(b bVar, String str, Object obj) {
            if (c(bVar)) {
                this.a.b(bVar, str, obj);
            }
        }

        @Override // tf0.a.InterfaceC0199a
        public boolean c(b bVar) {
            return d.this.b.compareTo(bVar) <= 0 && this.a.c(bVar);
        }

        @Override // tf0.a.InterfaceC0199a
        public void d(b bVar, String str, Object obj, Object obj2) {
            if (c(bVar)) {
                this.a.d(bVar, str, obj, obj2);
            }
        }

        @Override // tf0.a.InterfaceC0199a
        public void e(b bVar, String str, Object... objArr) {
            if (c(bVar)) {
                this.a.e(bVar, str, objArr);
            }
        }
    }

    public d(tf0.a aVar, b bVar) {
        this.a = aVar;
        this.b = bVar == null ? b.DEBUG : bVar;
    }

    @Override // tf0.a
    public tf0.a.InterfaceC0199a a(String str) {
        return new a(this.a.a(str));
    }
}
