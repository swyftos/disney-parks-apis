package com.disney.wdpro.ticketcommerce.mvp.models;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class MobilePolicy implements Serializable {
    private List<Description> descriptionList;
    private String title;

    public static class Description implements Serializable {
        private String description;
        private String link;
        private String subtype;
        private String type;

        public String getDescription() {
            return this.description;
        }

        public String getLink() {
            return this.link;
        }

        public String getSubtype() {
            return this.subtype;
        }

        public String getType() {
            return this.type;
        }

        public void setDescription(String str) {
            this.description = str;
        }

        public void setLink(String str) {
            this.link = str;
        }

        public void setSubtype(String str) {
            this.subtype = str;
        }

        public void setType(String str) {
            this.type = str;
        }
    }

    public MobilePolicy(String str, List<Description> list) {
        this.title = str;
        this.descriptionList = list;
    }

    public List<Description> getDescriptionList() {
        return this.descriptionList;
    }

    public String getTitle() {
        return this.title;
    }
}
