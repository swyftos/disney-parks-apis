package com.disney.wdpro.ticketsandpasses.service.model.lexvas.model;

import com.disney.wdpro.ticketsandpasses.service.model.UsageType;
import com.google.common.base.p;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class Policy implements Serializable {
    private Map<String, Description> descriptions;
    private String group;
    private String id;
    private String name;
    private String subgroup;

    public static class Description implements Serializable {
        private int id;
        private String key;
        private String text;
        private String type;
        private p<UsageType> usageType;

        public Description(int i, String str, String str2, String str3, UsageType usageType) {
            this.usageType = p.a();
            this.id = i;
            this.key = str;
            this.text = str2;
            this.type = str3;
            this.usageType = p.b(usageType);
        }

        public int getId() {
            return this.id;
        }

        public String getKey() {
            return this.key;
        }

        public String getText() {
            return this.text;
        }

        public String getType() {
            return this.type;
        }

        public p<UsageType> getUsageType() {
            p<UsageType> pVar = this.usageType;
            return pVar == null ? p.a() : pVar;
        }
    }

    public Policy(String str, String str2, Map<String, Description> map, String str3, String str4) {
        this.id = str;
        this.name = str2;
        this.descriptions = map;
        this.group = str3;
        this.subgroup = str4;
    }

    public Map<String, Description> getDescriptions() {
        return this.descriptions;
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

    public String getSubgroup() {
        return this.subgroup;
    }
}
