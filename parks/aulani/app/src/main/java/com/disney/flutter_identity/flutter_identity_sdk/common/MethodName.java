package com.disney.flutter_identity.flutter_identity_sdk.common;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Constants.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/flutter_identity/flutter_identity_sdk/common/MethodName;", "", "method", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getMethod", "()Ljava/lang/String;", "INITIALIZE", "LOGIN", "LOGOUT", "IS_LOGGED_IN", "LAUNCH_PROFILE", "IS_HIGH_TRUST", "GET_SESSION_DATA", "CREATE_ACCOUNT", "REAUTH", "GET_CONSENT_TOKEN", "Companion", "flutter_identity_sdk_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum MethodName {
    INITIALIZE("INITIALIZE"),
    LOGIN("LOGIN"),
    LOGOUT("LOGOUT"),
    IS_LOGGED_IN("ISLOGGEDIN"),
    LAUNCH_PROFILE("LAUNCHPROFILE"),
    IS_HIGH_TRUST("ISHIGHTRUST"),
    GET_SESSION_DATA("GETSESSIONDATA"),
    CREATE_ACCOUNT("CREATEACCOUNT"),
    REAUTH("REAUTH"),
    GET_CONSENT_TOKEN("GETCONSENTTOKEN");

    private static final Map<String, MethodName> VALUES;
    private final String method;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<MethodName> getEntries() {
        return $ENTRIES;
    }

    MethodName(String str) {
        this.method = str;
    }

    public final String getMethod() {
        return this.method;
    }

    static {
        Iterable entries = getEntries();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(entries, 10)), 16));
        for (Object obj : entries) {
            linkedHashMap.put(((MethodName) obj).method, obj);
        }
        VALUES = linkedHashMap;
    }

    /* JADX INFO: compiled from: Constants.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/flutter_identity/flutter_identity_sdk/common/MethodName$Companion;", "", "<init>", "()V", "VALUES", "", "", "Lcom/disney/flutter_identity/flutter_identity_sdk/common/MethodName;", "fromString", "methodName", "flutter_identity_sdk_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final MethodName fromString(String methodName) {
            Intrinsics.checkNotNullParameter(methodName, "methodName");
            Map map = MethodName.VALUES;
            String upperCase = methodName.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return (MethodName) map.get(upperCase);
        }
    }
}
