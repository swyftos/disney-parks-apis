package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.Cursor;
import com.google.android.datatransport.runtime.TransportContext;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.datatransport:transport-runtime@@2.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final /* synthetic */ class SQLiteEventStore$$Lambda$15 implements SQLiteEventStore.Function {
    private final List arg$1;
    private final TransportContext arg$2;

    private SQLiteEventStore$$Lambda$15(List list, TransportContext transportContext) {
        this.arg$1 = list;
        this.arg$2 = transportContext;
    }

    public static SQLiteEventStore.Function lambdaFactory$(List list, TransportContext transportContext) {
        return new SQLiteEventStore$$Lambda$15(list, transportContext);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public Object apply(Object obj) {
        return SQLiteEventStore.lambda$loadEvents$12(this.arg$1, this.arg$2, (Cursor) obj);
    }
}
