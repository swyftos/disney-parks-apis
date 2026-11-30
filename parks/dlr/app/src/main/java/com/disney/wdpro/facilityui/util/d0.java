package com.disney.wdpro.facilityui.util;

import com.google.common.collect.h1;
import com.google.common.collect.n1;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class d0 {

    class a implements com.google.common.base.t<ro.a0> {
        final /* synthetic */ String val$propertyType;

        a(String str) {
            this.val$propertyType = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean apply(ro.a0 a0Var) {
            return a0Var.getFacilityId().contains(this.val$propertyType);
        }
    }

    private static List<ro.a0> a(List<ro.a0> list, String str) {
        return n1.j(h1.e(list, new a(str)));
    }

    public static List<ro.a0> b(List<ro.a0> list) {
        return a(list, "theme-park");
    }
}
