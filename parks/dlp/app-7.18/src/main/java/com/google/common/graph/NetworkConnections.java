package com.google.common.graph;

import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
interface NetworkConnections {
    void addInEdge(Object obj, Object obj2, boolean z);

    void addOutEdge(Object obj, Object obj2);

    Object adjacentNode(Object obj);

    Set adjacentNodes();

    Set edgesConnecting(Object obj);

    Set inEdges();

    Set incidentEdges();

    Set outEdges();

    Set predecessors();

    Object removeInEdge(Object obj, boolean z);

    Object removeOutEdge(Object obj);

    Set successors();
}
