package com.disney.wdpro.service.model.dining;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class SpecialRequest implements Serializable {
    private static final long serialVersionUID = 1;
    private SpecialRequestForm form;
    private Map links;

    public static class SpecialRequestForm implements Serializable {
        private static final long serialVersionUID = 1;
        private SpecialRequestItem accessibilityRequests;
        private SpecialRequestItem allergies;

        public SpecialRequestItem getAccessibilityRequests() {
            return this.accessibilityRequests;
        }

        public SpecialRequestItem getAllergies() {
            return this.allergies;
        }
    }

    public static class SpecialRequestItem implements Serializable {
        private static final long serialVersionUID = 1;
        private boolean multi;
        private List<SpecialRequestOption> options;
        private String type;

        public List<SpecialRequestOption> getOptions() {
            return this.options;
        }

        public String getType() {
            return this.type;
        }

        public boolean isMulti() {
            return this.multi;
        }
    }

    public static class SpecialRequestOption implements Serializable {
        private static final long serialVersionUID = 1;
        private boolean isSelected;
        private String text;
        private String value;

        public String getText() {
            return this.text;
        }

        public String getValue() {
            return this.value;
        }

        public boolean isSelected() {
            return this.isSelected;
        }

        public void setSelected(boolean z) {
            this.isSelected = z;
        }
    }

    public SpecialRequestForm getForm() {
        return this.form;
    }

    public Map getLinks() {
        return this.links;
    }
}
