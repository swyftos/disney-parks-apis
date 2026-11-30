package com.disney.wdpro.facility.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.google.common.collect.j0;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@JsonDeserialize(builder = Builder.class)
public final class FacilityPolicy implements Serializable {
    private static final long serialVersionUID = 5179877096405751433L;
    private List<FacilityPolicyDescription> descriptions;
    private FacilityPolicyGroup group;
    private String id;
    private String name;
    private String text;
    private String type;

    @JsonPOJOBuilder(withPrefix = "")
    public static final class Builder {
        private List<FacilityPolicyDescription> descriptions;
        private FacilityPolicyGroup group;
        private String id;
        private String name;
        private String text;
        private String type;

        public Builder() {
        }

        public FacilityPolicy build() {
            return new FacilityPolicy(this);
        }

        public Builder descriptions(List<FacilityPolicyDescription> list) {
            this.descriptions = list;
            return this;
        }

        public Builder group(FacilityPolicyGroup facilityPolicyGroup) {
            this.group = facilityPolicyGroup;
            return this;
        }

        public Builder id(String str) {
            this.id = str;
            return this;
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }

        public Builder text(String str) {
            this.text = str;
            return this;
        }

        public Builder type(String str) {
            this.type = str;
            return this;
        }

        public Builder(FacilityPolicy facilityPolicy) {
            this.name = facilityPolicy.name;
            this.id = facilityPolicy.id;
            this.group = facilityPolicy.group;
            this.type = facilityPolicy.type;
            this.text = facilityPolicy.text;
        }

        @JsonProperty("group")
        public Builder group(String str) {
            this.group = FacilityPolicyGroup.findByGroup(str);
            return this;
        }
    }

    public static final class FacilityPolicyDescription implements Serializable {
        private static final long serialVersionUID = -2568065753356614942L;
        private String text;
        private String type;

        public String getText() {
            return this.text;
        }

        public String getType() {
            return this.type;
        }
    }

    public enum FacilityPolicyGroup {
        GUEST_POLICIES("Guest Policies"),
        DISCOUNT_POLICIES("Discount Policies"),
        UNKNOWN("Unknown");

        private String group;

        FacilityPolicyGroup(String str) {
            this.group = str;
        }

        public static FacilityPolicyGroup findByGroup(String str) {
            for (FacilityPolicyGroup facilityPolicyGroup : values()) {
                if (facilityPolicyGroup.getGroup().equals(str)) {
                    return facilityPolicyGroup;
                }
            }
            return UNKNOWN;
        }

        public String getGroup() {
            return this.group;
        }
    }

    private static List<FacilityPolicy> filterByCategory(List<FacilityPolicy> list, final FacilityPolicyGroup facilityPolicyGroup) {
        com.google.common.base.p.s(list);
        com.google.common.base.p.s(facilityPolicyGroup);
        return j0.q(com.google.common.collect.q.b(list, new com.google.common.base.q<FacilityPolicy>() { // from class: com.disney.wdpro.facility.model.FacilityPolicy.1
            public boolean apply(FacilityPolicy facilityPolicy) {
                return facilityPolicy != null && facilityPolicy.getGroup() == facilityPolicyGroup;
            }
        }));
    }

    public static List<FacilityPolicy> filterDiscountPolicies(List<FacilityPolicy> list) {
        return filterByCategory(list, FacilityPolicyGroup.DISCOUNT_POLICIES);
    }

    public static List<FacilityPolicy> filterGuestPolicies(List<FacilityPolicy> list) {
        return filterByCategory(list, FacilityPolicyGroup.GUEST_POLICIES);
    }

    public FacilityPolicyGroup getGroup() {
        return this.group;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getText() {
        List<FacilityPolicyDescription> list = this.descriptions;
        return (list == null || list.isEmpty()) ? this.text : this.descriptions.get(0).getText();
    }

    public String getType() {
        List<FacilityPolicyDescription> list = this.descriptions;
        return (list == null || list.isEmpty()) ? this.type : this.descriptions.get(0).getType();
    }

    private FacilityPolicy(Builder builder) {
        this.name = builder.name;
        this.id = builder.id;
        this.group = builder.group;
        this.type = builder.type;
        this.text = builder.text;
        this.descriptions = builder.descriptions;
    }
}
