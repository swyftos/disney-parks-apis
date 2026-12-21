package com.go.disney.disneycruise.util;

import android.content.SharedPreferences;
import java.util.UUID;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ApiHeaderProvider {
    private final SharedPreferences preference;

    @Inject
    public ApiHeaderProvider(@Named("conversationId") SharedPreferences sharedPreferences) {
        this.preference = sharedPreferences;
    }

    public String getConversationId() {
        String string = this.preference.getString("conversationIdStore", null);
        if (string != null && string.length() > 0) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        storeConversationId(string2);
        return string2;
    }

    public void deleteConversationID() {
        if (this.preference.contains("conversationIdStore")) {
            SharedPreferences.Editor editorEdit = this.preference.edit();
            editorEdit.remove("conversationIdStore");
            editorEdit.apply();
        }
    }

    public String getCorrelationId() {
        String string = Long.toString(System.currentTimeMillis());
        storeLastCorrelationId(string);
        return string;
    }

    public String getLastCorrelationId() {
        return this.preference.getString("lastCorrelationIdStore", "");
    }

    private void storeConversationId(String str) {
        SharedPreferences.Editor editorEdit = this.preference.edit();
        editorEdit.putString("conversationIdStore", str);
        editorEdit.apply();
    }

    private void storeLastCorrelationId(String str) {
        SharedPreferences.Editor editorEdit = this.preference.edit();
        editorEdit.putString("lastCorrelationIdStore", str);
        editorEdit.apply();
    }
}
