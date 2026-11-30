package hy;

import com.google.common.base.h;
import com.google.common.base.v;
import com.venuenext.vnfmdata.data.Promotion;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class b {
    public static final h<Promotion, String> PROMOTIONS_MAPPER_FUNCTION = new a();

    class a implements h<Promotion, String> {
        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String apply(Promotion promotion) {
            return promotion.getUuid();
        }
    }

    public static String a(String str, String str2) {
        if (v.b(str)) {
            return str2;
        }
        if (str.length() <= 26) {
            return str;
        }
        return str.substring(0, 23) + "...";
    }
}
