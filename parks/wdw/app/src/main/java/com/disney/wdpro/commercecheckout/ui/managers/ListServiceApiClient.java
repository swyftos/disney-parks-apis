package com.disney.wdpro.commercecheckout.ui.managers;

import com.google.gson.JsonParseException;
import java.io.IOException;

/* JADX INFO: loaded from: classes35.dex */
public interface ListServiceApiClient {

    public static class DirtyWordCheckResponse {
        protected boolean dirtyWordFound;
    }

    DirtyWordCheckResponse checkDirtyWord(String str, boolean z) throws JsonParseException, IOException;

    boolean isDirtyWordFoundInText(DirtyWordCheckResponse dirtyWordCheckResponse);

    boolean isLastName();
}
