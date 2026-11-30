package com.disney.wdpro.analytics;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class q {
    private String defaultContent;
    private String name;
    private String orderId;
    private double orderTotal;
    private Map<String, String> parameters;
    private String productCategoryId;
    private String productId;
    private Map<String, String> profileParameters;
    private List<String> purchasedIds;
    private com.disney.wdpro.analytics.a.InterfaceC0138a result;

    public static class a {
        private String defaultContent;
        private String name;
        private String orderId;
        private double orderTotal;
        private Map<String, String> parameters;
        private String productCategoryId;
        private String productId;
        private Map<String, String> profileParameters;
        private List<String> purchasedIds;
        private com.disney.wdpro.analytics.a.InterfaceC0138a result;

        public a(String str, String str2, double d) {
            this.name = str;
            this.orderId = str2;
            this.orderTotal = d;
        }

        public q a() {
            q qVar = new q();
            qVar.name = this.name;
            qVar.orderId = this.orderId;
            qVar.orderTotal = this.orderTotal;
            qVar.purchasedIds = this.purchasedIds;
            qVar.productId = this.productId;
            qVar.productCategoryId = this.productCategoryId;
            qVar.defaultContent = this.defaultContent;
            qVar.parameters = this.parameters;
            qVar.profileParameters = this.profileParameters;
            qVar.result = this.result;
            return qVar;
        }

        public a b(com.disney.wdpro.analytics.a.InterfaceC0138a interfaceC0138a) {
            this.result = interfaceC0138a;
            return this;
        }

        public a c(Map<String, String> map) {
            this.parameters = map;
            return this;
        }

        public a d(List<String> list) {
            this.purchasedIds = list;
            return this;
        }
    }

    public String k() {
        return this.defaultContent;
    }

    public String l() {
        return this.name;
    }

    public String m() {
        return this.orderId;
    }

    public double n() {
        return this.orderTotal;
    }

    public Map<String, String> o() {
        return this.parameters;
    }

    public String p() {
        return this.productCategoryId;
    }

    public String q() {
        return this.productId;
    }

    public Map<String, String> r() {
        return this.profileParameters;
    }

    public List<String> s() {
        return this.purchasedIds;
    }

    public com.disney.wdpro.analytics.a.InterfaceC0138a t() {
        return this.result;
    }
}
