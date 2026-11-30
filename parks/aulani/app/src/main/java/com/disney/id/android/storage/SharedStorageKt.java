package com.disney.id.android.storage;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.telemetry.TelemetryEventKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SharedStorage.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a6\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u0002H\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0086\b¢\u0006\u0002\u0010\t\u001a0\u0010\n\u001a\u0004\u0018\u0001H\u0002\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0086\b¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"put", "", "T", "Lcom/disney/id/android/storage/SharedStorage;", "key", "", "value", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "(Lcom/disney/id/android/storage/SharedStorage;Ljava/lang/String;Ljava/lang/Object;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Z", "get", "(Lcom/disney/id/android/storage/SharedStorage;Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Ljava/lang/Object;", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class SharedStorageKt {
    public static final /* synthetic */ <T> boolean put(SharedStorage sharedStorage, String str, T t, TelemetryEventKey telemetryEventKey) {
        Intrinsics.checkNotNullParameter(sharedStorage, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.reifiedOperationMarker(4, "T");
        return sharedStorage.put(str, t, Object.class, telemetryEventKey);
    }

    public static /* synthetic */ boolean put$default(SharedStorage sharedStorage, String str, Object obj, TelemetryEventKey telemetryEventKey, int i, Object obj2) {
        if ((i & 4) != 0) {
            telemetryEventKey = null;
        }
        Intrinsics.checkNotNullParameter(sharedStorage, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.reifiedOperationMarker(4, "T");
        return sharedStorage.put(str, obj, Object.class, telemetryEventKey);
    }

    public static final /* synthetic */ <T> T get(SharedStorage sharedStorage, String str, TelemetryEventKey telemetryEventKey) {
        Intrinsics.checkNotNullParameter(sharedStorage, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T) sharedStorage.get(str, Object.class, telemetryEventKey);
    }

    public static /* synthetic */ Object get$default(SharedStorage sharedStorage, String str, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if ((i & 2) != 0) {
            telemetryEventKey = null;
        }
        Intrinsics.checkNotNullParameter(sharedStorage, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.reifiedOperationMarker(4, "T");
        return sharedStorage.get(str, Object.class, telemetryEventKey);
    }
}
