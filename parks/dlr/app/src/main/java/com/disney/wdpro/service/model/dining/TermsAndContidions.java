package com.disney.wdpro.service.model.dining;

import com.google.common.base.p;
import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class TermsAndContidions implements Serializable {
    private static final long serialVersionUID = 1;
    private p<String> id = p.a();
    private p<String> type = p.a();
    private p<String> name = p.a();
    private p<List<Policy>> policies = p.a();
    private p<List<Map<String, String>>> disclaimers = p.a();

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
        private p<String> id = p.a();
        private p<String> name = p.a();
        private p<String> text = p.a();
        private p<String> category = p.a();
        private p<List<Map<String, PolicyDescription>>> descriptions = p.a();

        public String getCategory() {
            return (String) this.category.h();
        }

        public List<Map<String, PolicyDescription>> getDescriptions() {
            return (List) this.descriptions.h();
        }

        public String getId() {
            return (String) this.id.h();
        }

        public String getName() {
            return (String) this.name.h();
        }

        public String getText() {
            return (String) this.text.h();
        }
    }

    public static class PolicyDescription implements Serializable {
        private static final long serialVersionUID = 1;
        private p<String> id = p.a();
        private p<String> type = p.a();
        private p<String> text = p.a();
        private p<String> usageType = p.a();

        public String getId() {
            return (String) this.id.h();
        }

        public String getText() {
            return (String) this.text.h();
        }

        public String getType() {
            return (String) this.type.h();
        }

        public String getUsageType() {
            return (String) this.usageType.h();
        }
    }

    public List<Map<String, String>> getDisclaimers() {
        return (List) this.disclaimers.g(new LinkedList());
    }

    public String getId() {
        return (String) this.id.h();
    }

    public String getName() {
        return (String) this.name.h();
    }

    public List<Policy> getPolicies() {
        return (List) this.policies.h();
    }

    public String getType() {
        return (String) this.type.h();
    }
}
