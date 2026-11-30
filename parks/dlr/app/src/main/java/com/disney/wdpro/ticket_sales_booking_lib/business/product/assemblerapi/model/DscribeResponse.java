package com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.model;

import com.google.common.base.p;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class DscribeResponse {
    private Map<String, DscribeDescription> descriptions;
    private List<String> sourceOrder;

    public class DscribeDescription {
        private DscribeSection sections;

        public DscribeDescription() {
        }

        public DscribeSection getSections() {
            return this.sections;
        }
    }

    public class DscribeSection {
        private p<String> anchor;
        private p<String> body;
        private p<String> header;

        public DscribeSection() {
        }

        public String getAnchor() {
            return (String) this.anchor.h();
        }

        public String getBody() {
            return (String) this.body.h();
        }

        public String getHeader() {
            return (String) this.header.h();
        }
    }

    public Map<String, DscribeDescription> getDescriptions() {
        return this.descriptions;
    }

    public List<String> getSourceOrder() {
        return this.sourceOrder;
    }
}
