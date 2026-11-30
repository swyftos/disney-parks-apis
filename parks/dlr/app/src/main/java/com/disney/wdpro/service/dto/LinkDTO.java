package com.disney.wdpro.service.dto;

import com.google.common.base.p;
import java.io.Serializable;
import java.util.Date;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class LinkDTO implements Serializable {
    private String href;
    private p<String> id;
    private p<Date> until;

    public static class Builder {
        private String href;
        private p<String> id;
        private p<Date> until;

        public LinkDTO build() {
            return new LinkDTO(this);
        }

        public Builder href(String str) {
            this.href = str;
            return this;
        }

        public Builder id(p<String> pVar) {
            this.id = pVar;
            return this;
        }

        public Builder until(p<Date> pVar) {
            this.until = pVar;
            return this;
        }
    }

    public LinkDTO() {
        this.id = p.a();
        this.until = p.a();
    }

    public String getHref() {
        return this.href;
    }

    public p<String> getId() {
        return this.id;
    }

    public p<Date> getUntil() {
        return this.until;
    }

    public LinkDTO(Builder builder) {
        this.id = p.a();
        this.until = p.a();
        this.href = builder.href;
        this.id = builder.id;
        this.until = builder.until;
    }
}
