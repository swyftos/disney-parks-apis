package com.adobe.marketing.mobile.places;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
final class i {
    String a;
    boolean b;
    List<h> c;
    List<h> d;
    n e;

    i() {
    }

    void a(String str, n nVar) {
        this.a = str;
        this.b = false;
        this.e = nVar;
    }

    List<h> b() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.c);
        arrayList.addAll(this.d);
        return arrayList;
    }
}
