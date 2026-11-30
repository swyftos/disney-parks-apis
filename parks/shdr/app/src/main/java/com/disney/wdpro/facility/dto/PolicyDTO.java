package com.disney.wdpro.facility.dto;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PolicyDTO {
    private List<PolicyDescriptionDTO> descriptions;
    private String group;
    private String id;
    private String name;

    public static final class PolicyDescriptionDTO {
        private String text;
        private String type;

        public String getText() {
            return this.text;
        }

        public String getType() {
            return this.type;
        }
    }

    public String getGroup() {
        return this.group;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getText() {
        List<PolicyDescriptionDTO> list = this.descriptions;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return this.descriptions.get(0).getText();
    }

    public String getType() {
        List<PolicyDescriptionDTO> list = this.descriptions;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return this.descriptions.get(0).getType();
    }
}
