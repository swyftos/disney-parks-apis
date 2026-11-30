package ey;

import com.google.common.base.v;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import t4.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class c implements Serializable {
    private static final long serialVersionUID = 1;
    private e<String, String> newPromoInfo;
    private List<String> promoCodeList;
    private List<String> promoUuidList;

    public static class a {
        private e<String, String> newPromoInfo;
        private List<String> promoCodeList = new ArrayList();
        private List<String> promoUuidList = new ArrayList();

        public a d(String str) {
            if (!v.b(str)) {
                this.promoCodeList.add(str);
            }
            return this;
        }

        public a e(String str) {
            if (!v.b(str)) {
                this.promoUuidList.add(str);
            }
            return this;
        }

        public c f() {
            return new c(this);
        }

        public a g(boolean z, String str) {
            if (v.b(str)) {
                return this;
            }
            this.newPromoInfo = new e<>(z ? "promoCode" : "promoUUID", str);
            return this;
        }
    }

    public c(a aVar) {
        this.promoCodeList = aVar.promoCodeList;
        this.promoUuidList = aVar.promoUuidList;
        this.newPromoInfo = aVar.newPromoInfo;
    }
}
