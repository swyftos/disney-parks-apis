package com.disney.id.android.storage;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.telemetry.TelemetryEventKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalStorage.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a8\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u0001H\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0086\b¢\u0006\u0002\u0010\t\u001a6\u0010\n\u001a\u0002H\u0002\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u0002H\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0086\b¢\u0006\u0002\u0010\f\u001a<\u0010\r\u001a\u0004\u0018\u0001H\u0002\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u0001H\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0086\b¢\u0006\u0002\u0010\f¨\u0006\u000e"}, d2 = {"put", "", "T", "Lcom/disney/id/android/storage/LocalStorage;", "key", "", "value", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "(Lcom/disney/id/android/storage/LocalStorage;Ljava/lang/String;Ljava/lang/Object;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Z", "get", "defaultValue", "(Lcom/disney/id/android/storage/LocalStorage;Ljava/lang/String;Ljava/lang/Object;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Ljava/lang/Object;", "getOptional", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class LocalStorageKt {
    public static final /* synthetic */ <T> boolean put(LocalStorage localStorage, String str, T t, TelemetryEventKey telemetryEventKey) {
        Intrinsics.checkNotNullParameter(localStorage, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.reifiedOperationMarker(4, "T");
        return localStorage.put(str, t, Object.class, telemetryEventKey);
    }

    public static /* synthetic */ boolean put$default(LocalStorage localStorage, String str, Object obj, TelemetryEventKey telemetryEventKey, int i, Object obj2) {
        if ((i & 4) != 0) {
            telemetryEventKey = null;
        }
        Intrinsics.checkNotNullParameter(localStorage, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.reifiedOperationMarker(4, "T");
        return localStorage.put(str, obj, Object.class, telemetryEventKey);
    }

    public static final /* synthetic */ <T> T get(LocalStorage localStorage, String str, T t, TelemetryEventKey telemetryEventKey) {
        Intrinsics.checkNotNullParameter(localStorage, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T) localStorage.get(str, t, Object.class, telemetryEventKey);
    }

    public static /* synthetic */ Object get$default(LocalStorage localStorage, String str, Object obj, TelemetryEventKey telemetryEventKey, int i, Object obj2) {
        if ((i & 4) != 0) {
            telemetryEventKey = null;
        }
        Intrinsics.checkNotNullParameter(localStorage, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.reifiedOperationMarker(4, "T");
        return localStorage.get(str, obj, Object.class, telemetryEventKey);
    }

    public static final /* synthetic */ <T> T getOptional(LocalStorage localStorage, String str, T t, TelemetryEventKey telemetryEventKey) {
        Intrinsics.checkNotNullParameter(localStorage, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T) localStorage.getOptional(str, t, Object.class, telemetryEventKey);
    }

    public static /* synthetic */ Object getOptional$default(LocalStorage localStorage, String str, Object obj, TelemetryEventKey telemetryEventKey, int i, Object obj2) {
        if ((i & 2) != 0) {
            obj = null;
        }
        if ((i & 4) != 0) {
            telemetryEventKey = null;
        }
        Intrinsics.checkNotNullParameter(localStorage, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.reifiedOperationMarker(4, "T");
        return localStorage.getOptional(str, obj, Object.class, telemetryEventKey);
    }
}
