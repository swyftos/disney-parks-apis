package com.disney.wdpro.service.model.dining;

import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class OrderConfirmation implements Serializable {
    private static final long serialVersionUID = 1;
    private String confirmationNumber;

    public OrderConfirmation(String str) {
        this.confirmationNumber = str;
    }

    public String getConfirmationNumber() {
        return this.confirmationNumber;
    }
}
