package com.google.common.graph;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
interface GraphConnections {
    void addPredecessor(Object obj, Object obj2);

    Object addSuccessor(Object obj, Object obj2);

    Set adjacentNodes();

    Iterator incidentEdgeIterator(Object obj);

    Set predecessors();

    void removePredecessor(Object obj);

    Object removeSuccessor(Object obj);

    Set successors();

    Object value(Object obj);
}
