package com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ticketOrder.generalSales;

import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ticketOrder.Links;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ticketOrder.OrderItemComponent;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ticketOrder.TicketOrderResponse;
import com.google.common.base.p;
import com.google.common.collect.i3;
import com.google.common.collect.w2;
import com.google.common.collect.y0;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.Serializable;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes21.dex */
@SuppressFBWarnings
public final class TicketOrderItemComponent implements OrderItemComponent {
    private static final long serialVersionUID = 1;
    private Ticket ticket;

    @SuppressFBWarnings
    private static final class Ticket implements Serializable {
        private static final long serialVersionUID = 1;
        private List<ProductEntry> products;

        @SuppressFBWarnings
        private static final class ProductEntry implements Serializable {
            private static final long serialVersionUID = 1;
            private String calendarId;
            private Links links;
            private int quantity;

            private ProductEntry() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public p<String> getCalendarId() {
                return p.b(this.calendarId);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public String getInstanceId() {
                if (this.links.getSelfLink().d() && ((Links.Link) this.links.getSelfLink().c()).getHrefUrl().d()) {
                    return TicketOrderResponse.getLastSegment((String) ((Links.Link) this.links.getSelfLink().c()).getHrefUrl().c());
                }
                return null;
            }
        }

        private Ticket() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public y0<ProductEntry> getProducts() {
            return y0.s(this.products);
        }
    }

    private TicketOrderItemComponent() {
    }

    @Override // com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ticketOrder.OrderItemComponent
    public p<String> getCalendarId() {
        return ((Ticket.ProductEntry) this.ticket.getProducts().get(0)).getCalendarId();
    }

    @Override // com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ticketOrder.OrderItemComponent
    public String getItemName() {
        return null;
    }

    @Override // com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ticketOrder.OrderItemComponent
    public Set<String> getProductInstanceIds() {
        HashSet hashSetG = w2.g();
        y0 products = this.ticket.getProducts();
        products.size();
        i3 i3VarJ = products.j();
        while (i3VarJ.hasNext()) {
            hashSetG.add(((Ticket.ProductEntry) i3VarJ.next()).getInstanceId());
        }
        return hashSetG;
    }

    @Override // com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ticketOrder.OrderItemComponent
    public int getQuantity() {
        i3 i3VarJ = this.ticket.getProducts().j();
        int i = 0;
        while (i3VarJ.hasNext()) {
            i += ((Ticket.ProductEntry) i3VarJ.next()).quantity;
        }
        return i;
    }
}
