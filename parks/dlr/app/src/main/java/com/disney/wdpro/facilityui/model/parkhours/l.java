package com.disney.wdpro.facilityui.model.parkhours;

import android.content.Context;
import com.disney.wdpro.facilityui.f2;
import com.disney.wdpro.facilityui.n2;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class l implements com.disney.wdpro.commons.adapter.g {
    private final int headerColor;
    private final int itemCount;
    private final String title;

    public static class a {
        private int headerColor = f2.text_gray;
        private int itemCount;
        private String title;

        public l d() {
            return new l(this);
        }

        public a e(int i) {
            this.headerColor = i;
            return this;
        }

        public a f(int i) {
            this.itemCount = i;
            return this;
        }

        public a g(String str) {
            this.title = str;
            return this;
        }
    }

    public String a(Context context) {
        com.disney.wdpro.support.accessibility.d dVarM = new com.disney.wdpro.support.accessibility.d(context).m(this.title);
        dVarM.m(com.disney.wdpro.commons.utils.m.e(context.getString(n2.accessibility_items_in_list), new Object[]{Integer.valueOf(this.itemCount)}));
        return dVarM.toString();
    }

    public int b() {
        return this.headerColor;
    }

    public String c() {
        return this.title;
    }

    public int getViewType() {
        return 16001;
    }

    private l(a aVar) {
        this.title = aVar.title;
        this.itemCount = aVar.itemCount;
        this.headerColor = aVar.headerColor;
    }
}
