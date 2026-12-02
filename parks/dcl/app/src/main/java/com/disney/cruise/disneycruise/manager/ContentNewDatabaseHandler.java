package com.disney.cruise.disneycruise.manager;

import com.disney.cruise.disneycruise.model.Content;
import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class ContentNewDatabaseHandler extends DatabaseHandler<Boolean> {
    private final Content content;
    private final ContentDatabase contentDatabase;

    public ContentNewDatabaseHandler(Content content, ContentDatabase contentDatabase) {
        this.content = content;
        this.contentDatabase = contentDatabase;
    }

    @Override // com.disney.cruise.disneycruise.manager.DatabaseHandler
    protected Object executeRealTransaction(Continuation<? super Boolean> $completion) throws Exception {
        saveContentNewDatabase(this.content);
        return Boolean.TRUE;
    }

    private void saveContentNewDatabase(Content content) {
        this.contentDatabase.contentDao().update(content);
    }
}
