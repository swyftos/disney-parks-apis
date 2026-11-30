package com.disney.wdpro.payments.models;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class CardBalanceDetails implements Serializable {
    private static final long serialVersionUID = 1;
    private Map<String, StoredCardBalance> balances;

    public Map<String, StoredCardBalance> getBalances() {
        return this.balances;
    }
}
