package com.disney.adobe_sdk.flutter_adobe_sdk;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Keys.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, d2 = {"Lcom/disney/adobe_sdk/flutter_adobe_sdk/Method;", "", "methodName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getMethodName", "()Ljava/lang/String;", "CheckStatus", "CollectPii", "InitSdk", "SetLinkageFields", "ClearLinkageFields", "ResetIdentities", "SendIdentityMapEvent", "SyncAdobeCampaignClassic", "AskForPushNotificationPermission", "Companion", "flutter_adobe_sdk_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum Method {
    CheckStatus("flutter_adobe_sdk.checkStatus"),
    CollectPii("flutter_adobe_sdk.collectPii"),
    InitSdk("flutter_adobe_sdk.initSdk"),
    SetLinkageFields("flutter_adobe_sdk.setLinkageFields"),
    ClearLinkageFields("flutter_adobe_sdk.clearLinkageFields"),
    ResetIdentities("flutter_adobe_sdk.resetIdentities"),
    SendIdentityMapEvent("flutter_adobe_sdk.sendIdentityMapEvent"),
    SyncAdobeCampaignClassic("flutter_adobe_sdk.syncAdobeCampaignClassic"),
    AskForPushNotificationPermission("flutter_adobe_sdk.askForPushNotificationPermission");

    private final String methodName;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<Method> getEntries() {
        return $ENTRIES;
    }

    Method(String str) {
        this.methodName = str;
    }

    public final String getMethodName() {
        return this.methodName;
    }

    /* JADX INFO: compiled from: Keys.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/adobe_sdk/flutter_adobe_sdk/Method$Companion;", "", "<init>", "()V", "fromMethodName", "Lcom/disney/adobe_sdk/flutter_adobe_sdk/Method;", "methodName", "", "flutter_adobe_sdk_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Method fromMethodName(String methodName) {
            Intrinsics.checkNotNullParameter(methodName, "methodName");
            for (Method method : Method.values()) {
                if (Intrinsics.areEqual(method.getMethodName(), methodName)) {
                    return method;
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
    }
}
