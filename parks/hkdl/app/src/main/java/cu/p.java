package cu;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class p implements com.disney.wdpro.commons.adapter.g {
    private int subtitle;
    private int title;

    public static class a {
        private int subtitle;
        private int title;

        public p c() {
            return new p(this);
        }

        public a d(int i) {
            this.subtitle = i;
            return this;
        }

        public a e(int i) {
            this.title = i;
            return this;
        }
    }

    public int a() {
        return this.subtitle;
    }

    public int b() {
        return this.title;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 16004;
    }

    private p(a aVar) {
        this.title = aVar.title;
        this.subtitle = aVar.subtitle;
    }
}
