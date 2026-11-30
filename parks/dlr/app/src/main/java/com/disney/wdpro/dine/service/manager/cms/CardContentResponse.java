package com.disney.wdpro.dine.service.manager.cms;

import com.google.common.base.p;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class CardContentResponse implements Serializable {
    private static final long serialVersionUID = 1;
    private p<Map<String, CardContent>> products = p.a();
    private p<Map<String, CardContent>> issuers = p.a();
    private p<Map<String, CardContent>> dvis = p.a();

    public static class CardContent implements Serializable {
        private static final long serialVersionUID = 1;
        private p<String> name = p.a();
        private p<CardContentMedia> media = p.a();

        public CardContentMedia getMedia() {
            return (CardContentMedia) this.media.h();
        }

        public String getName() {
            return (String) this.name.h();
        }
    }

    public static class CardContentMedia implements Serializable {
        private static final long serialVersionUID = 1;
        private p<String> alt = p.a();
        private p<String> transcodeTemplate = p.a();
        private p<String> s = p.a();
        private p<String> m = p.a();
        private p<String> l = p.a();

        public String getAlt() {
            return (String) this.alt.h();
        }

        public String getL() {
            return (String) this.l.h();
        }

        public String getM() {
            return (String) this.m.h();
        }

        public String getS() {
            return (String) this.s.h();
        }

        public String getTranscodeTemplate() {
            return (String) this.transcodeTemplate.h();
        }
    }

    public Map<String, CardContent> getDvis() {
        return (Map) this.dvis.h();
    }

    public Map<String, CardContent> getIssuers() {
        return (Map) this.issuers.h();
    }

    public Map<String, CardContent> getProducts() {
        return (Map) this.products.h();
    }
}
