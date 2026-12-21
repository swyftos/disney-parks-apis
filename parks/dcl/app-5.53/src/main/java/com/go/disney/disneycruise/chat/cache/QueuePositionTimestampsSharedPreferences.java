package com.go.disney.disneycruise.chat.cache;

import android.content.SharedPreferences;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QueuePositionTimestampsSharedPreferences.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/chat/cache/QueuePositionTimestampsSharedPreferences;", "", "Landroid/content/SharedPreferences;", "preferences", "<init>", "(Landroid/content/SharedPreferences;)V", "", "getQueuePositionTimestamps", "()Ljava/lang/String;", "queuePositionTimestamps", "", "setQueuePositionTimestamps", "(Ljava/lang/String;)V", "Landroid/content/SharedPreferences;", "getPreferences", "()Landroid/content/SharedPreferences;", "Companion", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class QueuePositionTimestampsSharedPreferences {
    private final SharedPreferences preferences;

    @Inject
    public QueuePositionTimestampsSharedPreferences(@Named("QueuePositionTimestampsSharedPreferences") SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "preferences");
        this.preferences = sharedPreferences;
    }

    public final String getQueuePositionTimestamps() {
        return this.preferences.getString("QueuePositionTimestamps", "");
    }

    public final void setQueuePositionTimestamps(String queuePositionTimestamps) {
        Intrinsics.checkNotNullParameter(queuePositionTimestamps, "queuePositionTimestamps");
        this.preferences.edit().putString("QueuePositionTimestamps", queuePositionTimestamps).apply();
    }
}
