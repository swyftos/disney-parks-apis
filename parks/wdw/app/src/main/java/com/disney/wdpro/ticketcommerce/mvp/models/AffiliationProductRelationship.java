package com.disney.wdpro.ticketcommerce.mvp.models;

import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class AffiliationProductRelationship implements Comparable<AffiliationProductRelationship> {
    private final String affiliation;
    private final int priority;
    private final List<SellableProduct> sellableProducts;
    private final String subtitle;

    public static class Builder {
        private String affiliation;
        private int priority;
        private List<SellableProduct> sellableProducts;
        private String subtitle;

        public AffiliationProductRelationship build() {
            return new AffiliationProductRelationship(this);
        }

        public Builder setAffiliation(String str) {
            this.affiliation = str;
            return this;
        }

        public Builder setPriority(int i) {
            this.priority = i;
            return this;
        }

        public Builder setSellableProducts(List<SellableProduct> list) {
            this.sellableProducts = list;
            return this;
        }

        public Builder setSubtitle(String str) {
            this.subtitle = str;
            return this;
        }
    }

    public AffiliationProductRelationship(Builder builder) {
        this.priority = builder.priority;
        this.affiliation = builder.affiliation;
        this.subtitle = builder.subtitle;
        this.sellableProducts = builder.sellableProducts;
    }

    public String getAffiliation() {
        return this.affiliation;
    }

    public int getPriority() {
        return this.priority;
    }

    public List<SellableProduct> getSellableProducts() {
        return this.sellableProducts;
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    @Override // java.lang.Comparable
    public int compareTo(AffiliationProductRelationship affiliationProductRelationship) {
        return this.priority - affiliationProductRelationship.getPriority();
    }
}
