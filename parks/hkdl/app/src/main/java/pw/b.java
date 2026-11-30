package pw;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class b {
    private List<String> itemsId;

    public static class a {
        private List<String> itemsId;

        public a(List<String> list) {
            this.itemsId = list;
        }

        public b b() {
            return new b(this);
        }
    }

    public List<String> a() {
        return this.itemsId;
    }

    private b(a aVar) {
        this.itemsId = aVar.itemsId;
    }
}
