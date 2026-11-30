package gy;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class a {
    private final c fraudIdentificationInfo;
    private final d fraudOrderInfo;
    private final List<e> productDetailInfoList;
    private final f shippingInfo;
    private final h storeInfo;

    /* JADX INFO: renamed from: gy.a$a, reason: collision with other inner class name */
    public static class C0043a {
        private c fraudIdentificationInfo;
        private d fraudOrderInfo;
        private List<e> productDetailInfoList;
        private f shippingInfo;
        private h storeInfo;

        public a f() {
            return new a(this);
        }

        public C0043a g(c cVar) {
            this.fraudIdentificationInfo = cVar;
            return this;
        }

        public C0043a h(d dVar) {
            this.fraudOrderInfo = dVar;
            return this;
        }

        public C0043a i(List<e> list) {
            this.productDetailInfoList = list;
            return this;
        }

        public C0043a j(f fVar) {
            this.shippingInfo = fVar;
            return this;
        }

        public C0043a k(h hVar) {
            this.storeInfo = hVar;
            return this;
        }
    }

    private a(C0043a c0043a) {
        this.fraudOrderInfo = c0043a.fraudOrderInfo;
        this.fraudIdentificationInfo = c0043a.fraudIdentificationInfo;
        this.shippingInfo = c0043a.shippingInfo;
        this.productDetailInfoList = c0043a.productDetailInfoList;
        this.storeInfo = c0043a.storeInfo;
    }
}
