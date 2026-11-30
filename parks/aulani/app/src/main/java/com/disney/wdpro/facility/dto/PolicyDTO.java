package com.disney.wdpro.facility.dto;

import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class PolicyDTO {
    private List<PolicyDescriptionDTO> descriptions;
    private String group;
    private String id;
    private String name;

    public String getName() {
        return this.name;
    }

    public String getId() {
        return this.id;
    }

    public String getGroup() {
        return this.group;
    }

    public String getType() {
        List<PolicyDescriptionDTO> list = this.descriptions;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return this.descriptions.get(0).getType();
    }

    public String getText() {
        List<PolicyDescriptionDTO> list = this.descriptions;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return this.descriptions.get(0).getText();
    }

    public static final class PolicyDescriptionDTO {
        private String text;
        private String type;

        public String getType() {
            return this.type;
        }

        public String getText() {
            return this.text;
        }
    }
}
