package com.disney.wdpro.facilityui.util;

import com.google.common.collect.k1;
import com.google.common.collect.q1;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class g0 {

    class a implements com.google.common.base.t<gp.b0> {
        final /* synthetic */ String val$propertyType;

        a(String str) {
            this.val$propertyType = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean apply(gp.b0 b0Var) {
            return b0Var.getFacilityId().contains(this.val$propertyType);
        }
    }

    private static List<gp.b0> a(List<gp.b0> list, String str) {
        return q1.j(k1.e(list, new a(str)));
    }

    public static List<gp.b0> b(List<gp.b0> list) {
        return a(list, "theme-park");
    }
}
