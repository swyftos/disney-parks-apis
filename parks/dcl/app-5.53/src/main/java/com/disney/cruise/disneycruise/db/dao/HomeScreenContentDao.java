package com.disney.cruise.disneycruise.db.dao;

import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.onboard.data.futurecruisecontent.model.Template;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: HomeScreenContentDao.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b\u000b\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/db/dao/HomeScreenContentDao;", "", "Lcom/go/disney/disneycruise/onboard/data/futurecruisecontent/model/Template;", "template", "", "insertTemplate", "(Lcom/go/disney/disneycruise/onboard/data/futurecruisecontent/model/Template;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "name", "getTemplateByName", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTemplateByName", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface HomeScreenContentDao {
    Object deleteTemplateByName(String str, Continuation<? super Unit> continuation);

    Object getTemplateByName(String str, Continuation<? super Template> continuation);

    Object insertTemplate(Template template, Continuation<? super Unit> continuation);
}
