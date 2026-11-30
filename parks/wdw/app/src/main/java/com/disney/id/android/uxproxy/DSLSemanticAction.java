package com.disney.id.android.uxproxy;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\b\u0081\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003H\u0002J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006HÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/disney/id/android/uxproxy/DSLSemanticAction;", C4Constants.LogDomain.DEFAULT, "type", C4Constants.LogDomain.DEFAULT, "version", UXProxyConstants.FlowControl.PARAMS_KEY, C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getType", "()Ljava/lang/String;", "getVersion", "getParams", "()Ljava/util/Map;", "isVersionSupported", C4Constants.LogDomain.DEFAULT, "isVersionCompatible", "clientVersion", "serverVersion", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nSemanticAction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticAction.kt\ncom/disney/id/android/uxproxy/DSLSemanticAction\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n1617#2,9:169\n1869#2:178\n1870#2:180\n1626#2:181\n1617#2,9:182\n1869#2:191\n1870#2:193\n1626#2:194\n1#3:179\n1#3:192\n*S KotlinDebug\n*F\n+ 1 SemanticAction.kt\ncom/disney/id/android/uxproxy/DSLSemanticAction\n*L\n145#1:169,9\n145#1:178\n145#1:180\n145#1:181\n146#1:182,9\n146#1:191\n146#1:193\n146#1:194\n145#1:179\n146#1:192\n*E\n"})
public final /* data */ class DSLSemanticAction {

    @Nullable
    private final Map<String, Object> params;

    @NotNull
    private final String type;

    @NotNull
    private final String version;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final Map<String, String> SUPPORTED_VERSIONS = MapsKt.mapOf(new Pair[]{TuplesKt.to(UXProxyConstants.SemanticAction.EXCHANGE_CREDENTIALS_FOR_TOKEN, UXProxyConstants.DeviceCapabilities.VERSION_CAPABILITIES), TuplesKt.to(UXProxyConstants.SemanticAction.EXECUTE_INVISIBLE_CHALLENGE, UXProxyConstants.DeviceCapabilities.VERSION_CAPABILITIES), TuplesKt.to(UXProxyConstants.SemanticAction.FINISH_AUTHORIZE, UXProxyConstants.DeviceCapabilities.VERSION_CAPABILITIES), TuplesKt.to(UXProxyConstants.SemanticAction.PERFORM_RECAPTCHA_CHALLENGE, UXProxyConstants.DeviceCapabilities.VERSION_CAPABILITIES), TuplesKt.to("register", UXProxyConstants.DeviceCapabilities.VERSION_CAPABILITIES), TuplesKt.to(UXProxyConstants.SemanticAction.REDEEM_AUTHENTICATED_OTP, UXProxyConstants.DeviceCapabilities.VERSION_CAPABILITIES), TuplesKt.to(UXProxyConstants.SemanticAction.REDEEM_UNAUTHENTICATED_OTP, UXProxyConstants.DeviceCapabilities.VERSION_CAPABILITIES), TuplesKt.to(UXProxyConstants.SemanticAction.REDEEM_SMS_OTP_FOR_VERIFY_MOBILE, UXProxyConstants.DeviceCapabilities.VERSION_CAPABILITIES), TuplesKt.to(UXProxyConstants.SemanticAction.UPDATE_PASSWORD, UXProxyConstants.DeviceCapabilities.VERSION_CAPABILITIES)});

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/id/android/uxproxy/DSLSemanticAction$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "SUPPORTED_VERSIONS", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "getSUPPORTED_VERSIONS", "()Ljava/util/Map;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Map<String, String> getSUPPORTED_VERSIONS() {
            return DSLSemanticAction.SUPPORTED_VERSIONS;
        }

        private Companion() {
        }
    }

    public DSLSemanticAction(@NotNull String str, @NotNull String str2, @Nullable Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(str2, "version");
        this.type = str;
        this.version = str2;
        this.params = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DSLSemanticAction copy$default(DSLSemanticAction dSLSemanticAction, String str, String str2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dSLSemanticAction.type;
        }
        if ((i & 2) != 0) {
            str2 = dSLSemanticAction.version;
        }
        if ((i & 4) != 0) {
            map = dSLSemanticAction.params;
        }
        return dSLSemanticAction.copy(str, str2, map);
    }

    private final boolean isVersionCompatible(String clientVersion, String serverVersion) {
        List listSplit$default = StringsKt.split$default(clientVersion, new String[]{"."}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            Integer intOrNull = StringsKt.toIntOrNull((String) it.next());
            if (intOrNull != null) {
                arrayList.add(intOrNull);
            }
        }
        List listSplit$default2 = StringsKt.split$default(serverVersion, new String[]{"."}, false, 0, 6, (Object) null);
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = listSplit$default2.iterator();
        while (it2.hasNext()) {
            Integer intOrNull2 = StringsKt.toIntOrNull((String) it2.next());
            if (intOrNull2 != null) {
                arrayList2.add(intOrNull2);
            }
        }
        if (arrayList.size() == 3 && arrayList2.size() == 3 && ((Number) arrayList2.get(0)).intValue() == ((Number) arrayList.get(0)).intValue() && ((Number) arrayList2.get(1)).intValue() >= ((Number) arrayList.get(1)).intValue()) {
            return ((Number) arrayList2.get(1)).intValue() != ((Number) arrayList.get(1)).intValue() || ((Number) arrayList2.get(2)).intValue() >= ((Number) arrayList.get(2)).intValue();
        }
        return false;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @Nullable
    public final Map<String, Object> component3() {
        return this.params;
    }

    @NotNull
    public final DSLSemanticAction copy(@NotNull String type, @NotNull String version, @Nullable Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(version, "version");
        return new DSLSemanticAction(type, version, params);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DSLSemanticAction)) {
            return false;
        }
        DSLSemanticAction dSLSemanticAction = (DSLSemanticAction) other;
        return Intrinsics.areEqual(this.type, dSLSemanticAction.type) && Intrinsics.areEqual(this.version, dSLSemanticAction.version) && Intrinsics.areEqual(this.params, dSLSemanticAction.params);
    }

    @Nullable
    public final Map<String, Object> getParams() {
        return this.params;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iHashCode = ((this.type.hashCode() * 31) + this.version.hashCode()) * 31;
        Map<String, Object> map = this.params;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final boolean isVersionSupported() {
        String str = SUPPORTED_VERSIONS.get(this.type);
        if (str == null) {
            return false;
        }
        return isVersionCompatible(str, this.version);
    }

    @NotNull
    public String toString() {
        return "DSLSemanticAction(type=" + this.type + ", version=" + this.version + ", params=" + this.params + ")";
    }
}
