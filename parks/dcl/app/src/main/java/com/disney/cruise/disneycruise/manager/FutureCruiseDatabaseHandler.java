package com.disney.cruise.disneycruise.manager;

import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentDatabase;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseContent;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class FutureCruiseDatabaseHandler extends DatabaseHandler<Boolean> {
    private final FutureCruiseContentDatabase contentDatabase;
    private final FutureCruiseContent futureCruiseContent;

    public FutureCruiseDatabaseHandler(FutureCruiseContent futureCruiseContent, FutureCruiseContentDatabase contentDatabase) {
        this.futureCruiseContent = futureCruiseContent;
        this.contentDatabase = contentDatabase;
    }

    @Override // com.disney.cruise.disneycruise.manager.DatabaseHandler
    protected Object executeRealTransaction(Continuation<? super Boolean> $completion) throws Exception {
        saveContentNewDatabase(this.futureCruiseContent);
        return Boolean.TRUE;
    }

    private void saveContentNewDatabase(FutureCruiseContent content) {
        this.contentDatabase.futureCruiseContentDao().update(content);
    }
}
