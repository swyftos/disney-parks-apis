package com.disney.wdpro.payments.models;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class CardBalanceDetails implements Serializable {
    private static final long serialVersionUID = 1;
    private Map<String, StoredCardBalance> balances;

    public Map<String, StoredCardBalance> getBalances() {
        return this.balances;
    }
}
