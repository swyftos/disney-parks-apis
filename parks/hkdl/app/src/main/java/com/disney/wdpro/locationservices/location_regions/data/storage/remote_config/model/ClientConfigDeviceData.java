package com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigDeviceData;", C4Constants.LogDomain.DEFAULT, "manufacturer", C4Constants.LogDomain.DEFAULT, "model", "os", "platform", "version", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getManufacturer", "()Ljava/lang/String;", "getModel", "getOs", "getPlatform", "getVersion", "component1", "component2", "component3", "component4", "component5", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ClientConfigDeviceData {
    private final String manufacturer;
    private final String model;
    private final String os;
    private final String platform;
    private final String version;

    public ClientConfigDeviceData(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "manufacturer");
        Intrinsics.checkNotNullParameter(str2, "model");
        Intrinsics.checkNotNullParameter(str3, "os");
        Intrinsics.checkNotNullParameter(str4, "platform");
        Intrinsics.checkNotNullParameter(str5, "version");
        this.manufacturer = str;
        this.model = str2;
        this.os = str3;
        this.platform = str4;
        this.version = str5;
    }

    public static /* synthetic */ ClientConfigDeviceData copy$default(ClientConfigDeviceData clientConfigDeviceData, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = clientConfigDeviceData.manufacturer;
        }
        if ((i & 2) != 0) {
            str2 = clientConfigDeviceData.model;
        }
        if ((i & 4) != 0) {
            str3 = clientConfigDeviceData.os;
        }
        if ((i & 8) != 0) {
            str4 = clientConfigDeviceData.platform;
        }
        if ((i & 16) != 0) {
            str5 = clientConfigDeviceData.version;
        }
        String str6 = str5;
        String str7 = str3;
        return clientConfigDeviceData.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getManufacturer() {
        return this.manufacturer;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOs() {
        return this.os;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    public final ClientConfigDeviceData copy(String manufacturer, String model, String os, String platform, String version) {
        Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(os, "os");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(version, "version");
        return new ClientConfigDeviceData(manufacturer, model, os, platform, version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClientConfigDeviceData)) {
            return false;
        }
        ClientConfigDeviceData clientConfigDeviceData = (ClientConfigDeviceData) other;
        return Intrinsics.areEqual(this.manufacturer, clientConfigDeviceData.manufacturer) && Intrinsics.areEqual(this.model, clientConfigDeviceData.model) && Intrinsics.areEqual(this.os, clientConfigDeviceData.os) && Intrinsics.areEqual(this.platform, clientConfigDeviceData.platform) && Intrinsics.areEqual(this.version, clientConfigDeviceData.version);
    }

    public final String getManufacturer() {
        return this.manufacturer;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getOs() {
        return this.os;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return (((((((this.manufacturer.hashCode() * 31) + this.model.hashCode()) * 31) + this.os.hashCode()) * 31) + this.platform.hashCode()) * 31) + this.version.hashCode();
    }

    public String toString() {
        return "ClientConfigDeviceData(manufacturer=" + this.manufacturer + ", model=" + this.model + ", os=" + this.os + ", platform=" + this.platform + ", version=" + this.version + ")";
    }
}
