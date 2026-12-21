package com.google.common.graph;

import com.google.common.base.Optional;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
abstract class AbstractGraphBuilder {
    final boolean directed;
    boolean allowsSelfLoops = false;
    ElementOrder nodeOrder = ElementOrder.insertion();
    ElementOrder incidentEdgeOrder = ElementOrder.unordered();
    Optional expectedNodeCount = Optional.absent();

    AbstractGraphBuilder(boolean z) {
        this.directed = z;
    }
}
