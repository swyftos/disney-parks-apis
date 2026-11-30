package com.disney.wdpro.sag.data.service.metadata.payment.model;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public class DescriptorType {
    private String name;
    private String value;

    public DescriptorType() {
        this.name = null;
        this.value = null;
    }

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            DescriptorType descriptorType = (DescriptorType) obj;
            if (Objects.equals(this.name, descriptorType.name) && Objects.equals(this.value, descriptorType.value)) {
                return true;
            }
        }
        return false;
    }

    public String getName() {
        return this.name;
    }

    public String getValue() {
        return this.value;
    }

    public int hashCode() {
        return Objects.hash(this.name, this.value);
    }

    public String toString() {
        return "class DescriptorType {\n    name: " + toIndentedString(this.name) + "\n    value: " + toIndentedString(this.value) + "\n}";
    }

    public DescriptorType(String str, String str2) {
        this.name = str;
        this.value = str2;
    }
}
