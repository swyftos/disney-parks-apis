package com.go.disney.disneycruise.common.model;

import kotlin.Metadata;

/* JADX INFO: compiled from: TipValue.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/common/model/ValidTip;", "Lcom/go/disney/disneycruise/common/model/TipValue;", "amount", "", "<init>", "(D)V", "getAmount", "()D", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ValidTip extends TipValue {
    private final double amount;

    public ValidTip(double d) {
        super(null);
        this.amount = d;
    }

    public final double getAmount() {
        return this.amount;
    }
}
