package co.ujet.android.clean.entity.audiblemessages;

import co.ujet.android.commons.libs.uson.SerializedName;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lco/ujet/android/clean/entity/audiblemessages/QueueLevelAudibleMessages;", "", "<init>", "()V", "Lco/ujet/android/clean/entity/audiblemessages/AudibleMessages$AudibleMessage;", "waiting", "Lco/ujet/android/clean/entity/audiblemessages/AudibleMessages$AudibleMessage;", "a", "()Lco/ujet/android/clean/entity/audiblemessages/AudibleMessages$AudibleMessage;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class QueueLevelAudibleMessages {

    @SerializedName("call.waiting")
    private final AudibleMessages.AudibleMessage waiting;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AudibleMessages.AudibleMessage getWaiting() {
        return this.waiting;
    }
}
