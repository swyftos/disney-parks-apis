package com.disney.wdpro.digital_key_core.domain.models;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceRegistrationInfo.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010$\n\u0000\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/digital_key_core/domain/models/DeviceRegistrationInfo;", "", "applicationName", "", "deviceVersion", "deviceIdType", "deviceToken", "swid", "username", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApplicationName", "()Ljava/lang/String;", "getDeviceIdType", "getDeviceToken", "getDeviceVersion", "getSwid", "getUsername", "serializeDeviceModel", "", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class DeviceRegistrationInfo {
    private final String applicationName;
    private final String deviceIdType;
    private final String deviceToken;
    private final String deviceVersion;
    private final String swid;
    private final String username;

    public DeviceRegistrationInfo(String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(str, "applicationName");
        Intrinsics.checkNotNullParameter(str2, "deviceVersion");
        Intrinsics.checkNotNullParameter(str3, "deviceIdType");
        Intrinsics.checkNotNullParameter(str4, "deviceToken");
        Intrinsics.checkNotNullParameter(str5, "swid");
        Intrinsics.checkNotNullParameter(str6, "username");
        this.applicationName = str;
        this.deviceVersion = str2;
        this.deviceIdType = str3;
        this.deviceToken = str4;
        this.swid = str5;
        this.username = str6;
    }

    public final String getApplicationName() {
        return this.applicationName;
    }

    public final String getDeviceVersion() {
        return this.deviceVersion;
    }

    public final String getDeviceIdType() {
        return this.deviceIdType;
    }

    public final String getDeviceToken() {
        return this.deviceToken;
    }

    public final String getSwid() {
        return this.swid;
    }

    public final String getUsername() {
        return this.username;
    }

    public final Map<String, Object> serializeDeviceModel() {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("applicationName", this.applicationName), TuplesKt.to("ownerReferences", CollectionsKt.listOf(MapsKt.mapOf(new Pair[]{TuplesKt.to("type", "SWID"), TuplesKt.to("value", this.swid)}))), TuplesKt.to("device", MapsKt.mapOf(new Pair[]{TuplesKt.to("version", this.deviceVersion), TuplesKt.to("deviceIdentifiers", CollectionsKt.listOf(MapsKt.mapOf(new Pair[]{TuplesKt.to("type", "DEVICE_TOKEN"), TuplesKt.to("value", this.deviceToken)}))), TuplesKt.to("deviceType", this.deviceIdType)}))});
    }
}
