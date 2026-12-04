package com.amazonaws.services.s3.model.metrics;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
abstract class MetricsNAryOperator extends MetricsFilterPredicate {
    private final List operands;

    public MetricsNAryOperator(List list) {
        this.operands = list;
    }

    public List getOperands() {
        return this.operands;
    }
}
