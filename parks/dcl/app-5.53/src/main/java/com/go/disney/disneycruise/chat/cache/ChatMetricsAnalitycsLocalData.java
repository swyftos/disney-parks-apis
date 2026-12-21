package com.go.disney.disneycruise.chat.cache;

import android.content.SharedPreferences;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatMetricsAnalitycsLocalData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u000f\u0010\u000bJ\u0015\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\u0010\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/chat/cache/ChatMetricsAnalitycsLocalData;", "", "Landroid/content/SharedPreferences;", "preferences", "<init>", "(Landroid/content/SharedPreferences;)V", "", "", "data", "", "saveMessageInBackground", "(Ljava/util/Set;)V", "getMessageSavedInBackground", "()Ljava/util/Set;", "records", "saveUnsentRecords", "getUnsentRecords", "Landroid/content/SharedPreferences;", "getPreferences", "()Landroid/content/SharedPreferences;", "Companion", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ChatMetricsAnalitycsLocalData {
    private final SharedPreferences preferences;

    @Inject
    public ChatMetricsAnalitycsLocalData(@Named("ChatMetricsAnalitycsLocalDataSharedPreferences") SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "preferences");
        this.preferences = sharedPreferences;
    }

    public final void saveMessageInBackground(Set<String> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.preferences.edit().putStringSet("messagesSaved", data).apply();
    }

    public final Set<String> getMessageSavedInBackground() {
        return this.preferences.getStringSet("messagesSaved", null);
    }

    public final void saveUnsentRecords(Set<String> records) {
        Intrinsics.checkNotNullParameter(records, "records");
        this.preferences.edit().putStringSet("unsetRecords", records).apply();
    }

    public final Set<String> getUnsentRecords() {
        return this.preferences.getStringSet("unsetRecords", null);
    }
}
