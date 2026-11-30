package com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ticketOrder;

import com.google.common.base.p;
import com.google.common.base.y;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@SuppressFBWarnings
public final class Links implements Serializable {
    private static final long serialVersionUID = 1;
    private Link self;
    private Link update;

    public static final class Link implements Serializable {
        private static final long serialVersionUID = 1;
        private String href;

        private Link() {
        }

        public p<String> getHrefUrl() {
            String strA = y.a(this.href);
            this.href = strA;
            return p.b(strA);
        }
    }

    private Links() {
    }

    public p<Link> getSelfLink() {
        return p.b(this.self);
    }
}
