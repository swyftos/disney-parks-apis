package com.disney.wdpro.service.business.dining;

import com.disney.wdpro.service.dto.LinkDTO;
import com.disney.wdpro.service.model.dining.DiningOrderAddOns;
import com.google.common.base.p;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class DineOrderConfirmation implements Serializable {
    private OrderItems orderItems;
    private Map<String, LinkDTO> links = q1.t();
    private p<PreOrder> preOrder = p.a();
    private p<DiningOrderAddOns> diningOrderAddOns = p.a();
    private p<List<Payment>> payments = p.a();

    public static class OrderItems implements Serializable {
        private Map<String, LinkDTO> links = q1.t();
        private List<Entry> entries = n1.i();

        public static class Entry implements Serializable {
            private String confirmationNumber;
            private Map<String, LinkDTO> links = q1.t();

            public String getConfirmationNumber() {
                return this.confirmationNumber;
            }

            public Map<String, LinkDTO> getLinks() {
                return this.links;
            }
        }

        public List<Entry> getEntries() {
            return this.entries;
        }

        public Map<String, LinkDTO> getLinks() {
            return this.links;
        }
    }

    public static class Payment implements Serializable {
        private static final long serialVersionUID = -1;
        private String amount;
        private boolean diningPlanUsed;
        private Map<String, LinkDTO> links = q1.t();
        private PaymentCard paymentCard;

        public String getAmount() {
            return this.amount;
        }

        public Map<String, LinkDTO> getLinks() {
            return this.links;
        }

        public PaymentCard getPaymentCard() {
            return this.paymentCard;
        }

        public boolean isDiningPlanUsed() {
            return this.diningPlanUsed;
        }
    }

    public static class PaymentCard implements Serializable {
        private static final long serialVersionUID = 1;
        private String cardNumber;
        private String cardSubType;

        public String getCardNumber() {
            return this.cardNumber;
        }

        public String getCardSubType() {
            return this.cardSubType;
        }
    }

    public static class PreOrder implements Serializable {
        private boolean eligible;

        public boolean isEligible() {
            return this.eligible;
        }
    }

    public DiningOrderAddOns getDiningOrderAddOns() {
        return (DiningOrderAddOns) this.diningOrderAddOns.h();
    }

    public Map<String, LinkDTO> getLinks() {
        return this.links;
    }

    public OrderItems getOrderItems() {
        return this.orderItems;
    }

    public List<Payment> getPayments() {
        return (List) this.payments.h();
    }

    public PreOrder getPreOrder() {
        return (PreOrder) this.preOrder.h();
    }

    public void setDiningOrderAddOns(DiningOrderAddOns diningOrderAddOns) {
        this.diningOrderAddOns = p.e(diningOrderAddOns);
    }
}
