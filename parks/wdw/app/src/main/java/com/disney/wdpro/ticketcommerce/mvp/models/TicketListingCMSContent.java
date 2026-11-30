package com.disney.wdpro.ticketcommerce.mvp.models;

import com.google.common.collect.q1;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class TicketListingCMSContent implements Serializable {
    private List<Description> descriptionList;
    private String title;

    public static class Description implements Serializable {
        private String description;
        private List<Description> descriptionList = q1.i();
        private String type;

        public String getDescription() {
            return this.description;
        }

        public List<Description> getDescriptionList() {
            return this.descriptionList;
        }

        public String getType() {
            return this.type;
        }

        public void setDescription(String str) {
            this.description = str;
        }

        public void setDescriptionList(List<Description> list) {
            this.descriptionList = list;
        }

        public void setType(String str) {
            this.type = str;
        }
    }

    public TicketListingCMSContent(String str, List<Description> list) {
        q1.i();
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
