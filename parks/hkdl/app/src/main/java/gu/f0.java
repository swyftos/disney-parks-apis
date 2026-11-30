package gu;

import com.google.common.collect.r0;
import com.google.common.collect.u0;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class f0 {

    class a implements com.google.common.base.q<au.a0> {
        final /* synthetic */ String val$propertyType;

        a(String str) {
            this.val$propertyType = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean apply(au.a0 a0Var) {
            return a0Var.getFacilityId().contains(this.val$propertyType);
        }
    }

    private static List<au.a0> a(List<au.a0> list, String str) {
        return u0.i(r0.e(list, new a(str)));
    }

    public static List<au.a0> b(List<au.a0> list) {
        return a(list, "theme-park");
    }
}
