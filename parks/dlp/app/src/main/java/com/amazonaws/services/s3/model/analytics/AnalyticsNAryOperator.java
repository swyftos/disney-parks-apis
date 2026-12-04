package com.amazonaws.services.s3.model.analytics;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
abstract class AnalyticsNAryOperator extends AnalyticsFilterPredicate {
    private final List operands;

    public AnalyticsNAryOperator(List list) {
        this.operands = list;
    }

    public List getOperands() {
        return this.operands;
    }
}
