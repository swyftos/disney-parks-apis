package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: compiled from: com.google.android.datatransport:transport-runtime@@2.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final /* synthetic */ class SQLiteEventStore$$Lambda$7 implements SQLiteEventStore.Function {
    private final String arg$1;

    private SQLiteEventStore$$Lambda$7(String str) {
        this.arg$1 = str;
    }

    public static SQLiteEventStore.Function lambdaFactory$(String str) {
        return new SQLiteEventStore$$Lambda$7(str);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public Object apply(Object obj) {
        return SQLiteEventStore.lambda$recordFailure$3(this.arg$1, (SQLiteDatabase) obj);
    }
}
