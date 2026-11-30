package com.disney.id.android.storage;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.telemetry.TelemetryEventKey;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: SharedStorage.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J;\u0010\u0002\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u0002H\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00040\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0002\u0010\fJ5\u0010\r\u001a\u0004\u0018\u0001H\u0004\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00040\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0002\u0010\u000eJ\"\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH¦@¢\u0006\u0002\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/storage/SharedStorage;", "", "put", "", "T", "key", "", "value", "type", "Ljava/lang/Class;", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Class;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Z", "get", "(Ljava/lang/String;Ljava/lang/Class;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Ljava/lang/Object;", "remove", "", "(Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface SharedStorage {
    <T> T get(String key, Class<T> type, TelemetryEventKey telemetryEventKey);

    <T> boolean put(String key, T value, Class<T> type, TelemetryEventKey telemetryEventKey);

    Object remove(String str, TelemetryEventKey telemetryEventKey, Continuation<? super Unit> continuation);

    /* JADX INFO: compiled from: SharedStorage.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object remove$default(SharedStorage sharedStorage, String str, TelemetryEventKey telemetryEventKey, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: remove");
        }
        if ((i & 2) != 0) {
            telemetryEventKey = null;
        }
        return sharedStorage.remove(str, telemetryEventKey, continuation);
    }
}
