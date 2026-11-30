package com.disney.wdpro.service.model.dining;

import com.google.common.base.m;
import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class TermsAndContidions implements Serializable {
    private static final long serialVersionUID = 1;
    private m<String> id = m.a();
    private m<String> type = m.a();
    private m<String> name = m.a();
    private m<List<Policy>> policies = m.a();
    private m<List<Map<String, String>>> disclaimers = m.a();

    public static class ContactAddress implements Serializable {
        private static final long serialVersionUID = 1;
        private String city;
        private String country;
        private String idattentionLine;
        private String line1;
        private String postalCode;
        private String recipientLine;
        private String stateOrProvince;

        public String getCity() {
            return this.city;
        }

        public String getCountry() {
            return this.country;
        }

        public String getIdattentionLine() {
            return this.idattentionLine;
        }

        public String getLine1() {
            return this.line1;
        }

        public String getPostalCode() {
            return this.postalCode;
        }

        public String getRecipientLine() {
            return this.recipientLine;
        }

        public String getStateOrProvince() {
            return this.stateOrProvince;
        }
    }

    public static class Policy implements Serializable {
        private static final long serialVersionUID = 1;
        private m<String> id = m.a();
        private m<String> name = m.a();
        private m<String> text = m.a();
        private m<String> category = m.a();
        private m<List<Map<String, PolicyDescription>>> descriptions = m.a();

        public String getCategory() {
            return (String) this.category.g();
        }

        public List<Map<String, PolicyDescription>> getDescriptions() {
            return (List) this.descriptions.g();
        }

        public String getId() {
            return (String) this.id.g();
        }

        public String getName() {
            return (String) this.name.g();
        }

        public String getText() {
            return (String) this.text.g();
        }
    }

    public static class PolicyDescription implements Serializable {
        private static final long serialVersionUID = 1;
        private m<String> id = m.a();
        private m<String> type = m.a();
        private m<String> text = m.a();
        private m<String> usageType = m.a();

        public String getId() {
            return (String) this.id.g();
        }

        public String getText() {
            return (String) this.text.g();
        }

        public String getType() {
            return (String) this.type.g();
        }

        public String getUsageType() {
            return (String) this.usageType.g();
        }
    }

    public List<Map<String, String>> getDisclaimers() {
        return (List) this.disclaimers.f(new LinkedList());
    }

    public String getId() {
        return (String) this.id.g();
    }

    public String getName() {
        return (String) this.name.g();
    }

    public List<Policy> getPolicies() {
        return (List) this.policies.g();
    }

    public String getType() {
        return (String) this.type.g();
    }
}
