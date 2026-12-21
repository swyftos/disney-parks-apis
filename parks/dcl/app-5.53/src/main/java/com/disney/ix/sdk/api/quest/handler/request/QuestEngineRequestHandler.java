package com.disney.ix.sdk.api.quest.handler.request;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.sdk.api.core.handler.HandlerContext;
import com.disney.ix.sdk.api.core.handler.RequestHandler;
import com.disney.ix.sdk.api.quest.model.request.QuestContextRequest;
import com.disney.ix.sdk.api.quest.model.response.QuestResponse;
import kotlin.Metadata;

/* JADX INFO: compiled from: QuestEngineRequestHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/ix/sdk/api/quest/handler/request/QuestEngineRequestHandler;", "HC", "Lcom/disney/ix/sdk/api/core/handler/HandlerContext;", "Lcom/disney/ix/sdk/api/core/handler/RequestHandler;", "Lcom/disney/ix/sdk/api/quest/model/request/QuestContextRequest;", "Lcom/disney/ix/sdk/api/quest/model/response/QuestResponse;", "()V", "ix-container-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class QuestEngineRequestHandler<HC extends HandlerContext> extends RequestHandler<QuestContextRequest, QuestResponse, HC> {
    public QuestEngineRequestHandler() {
        super("QUEST_ENGINE_REQUEST");
    }
}
