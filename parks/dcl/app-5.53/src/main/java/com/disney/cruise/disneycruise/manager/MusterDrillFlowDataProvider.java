package com.disney.cruise.disneycruise.manager;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.db.entities.CheckInFlow;
import com.disney.cruise.disneycruise.db.entities.MusterDatabase;
import com.disney.cruise.disneycruise.db.entities.MusterDrillFlow;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusterDrillFlowDataProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0002H\u0094@¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/cruise/disneycruise/manager/MusterDrillFlowDataProvider;", "Lcom/disney/cruise/disneycruise/manager/DatabaseHandler;", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow;", "<init>", "()V", "executeRealTransaction", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class MusterDrillFlowDataProvider extends DatabaseHandler<CheckInFlow> {
    public MusterDrillFlowDataProvider() {
        super(false, null, 3, null);
    }

    @Override // com.disney.cruise.disneycruise.manager.DatabaseHandler
    protected Object executeRealTransaction(Continuation<? super CheckInFlow> continuation) throws JsonParseException {
        MusterDatabase.Companion companion = MusterDatabase.INSTANCE;
        Context applicationContext = DclApplication.getInstance().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        MusterDrillFlow musterDrillFlowContent = companion.getInstance(applicationContext).musterDrillFlowDao().getMusterDrillFlowContent();
        Object objFromJson = GsonInstrumentation.fromJson(new Gson(), musterDrillFlowContent != null ? musterDrillFlowContent.getCheckInFlow() : null, new TypeToken<CheckInFlow>() { // from class: com.disney.cruise.disneycruise.manager.MusterDrillFlowDataProvider$executeRealTransaction$listType$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return objFromJson;
    }
}
