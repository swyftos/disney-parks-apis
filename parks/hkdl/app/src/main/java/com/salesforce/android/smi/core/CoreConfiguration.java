package com.salesforce.android.smi.core;

import com.salesforce.android.smi.multimedia.common.api.extension.MultimediaCoreExtension;
import com.squareup.moshi.d;
import com.squareup.moshi.e;
import java.net.URL;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rh0.a;
import rh0.b;
import rh0.c;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@e(generateAdapter = true)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0087\b\u0018\u0000 =2\u00020\u0001:\u0001>Be\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012Ba\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0013B\u0011\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0001¢\u0006\u0004\b\u0011\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0017J\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0017J\u0010\u0010\u001c\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u001c\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\tHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b$\u0010%Jn\u0010&\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fHÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010-\u001a\u00020\u00072\b\u0010,\u001a\u0004\u0018\u00010+HÖ\u0003¢\u0006\u0004\b-\u0010.R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u00101\u001a\u0004\b2\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u00101\u001a\u0004\b3\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u00104\u001a\u0004\b\b\u0010\u001dR&\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u00105\u001a\u0004\b6\u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u00107\u001a\u0004\b8\u0010!R\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u00109\u001a\u0004\b:\u0010#R\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010;\u001a\u0004\b<\u0010%¨\u0006?"}, d2 = {"Lcom/salesforce/android/smi/core/CoreConfiguration;", "Lrh0/c;", "Ljava/net/URL;", "serviceAPI", "", "organizationId", "developerName", "", "isUserVerificationRequired", "", "remoteLocaleMap", "Lcom/salesforce/android/smi/multimedia/common/api/extension/MultimediaCoreExtension;", "multimediaExtension", "Lrh0/b;", "clientType", "Lrh0/a;", "clientName", "<init>", "(Ljava/net/URL;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;Lcom/salesforce/android/smi/multimedia/common/api/extension/MultimediaCoreExtension;Lrh0/b;Lrh0/a;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;Lcom/salesforce/android/smi/multimedia/common/api/extension/MultimediaCoreExtension;Lrh0/b;Lrh0/a;)V", "configuration", "(Lrh0/c;)V", "toString", "()Ljava/lang/String;", "component1", "()Ljava/net/URL;", "component2", "component3", "component4", "()Z", "component5", "()Ljava/util/Map;", "component6", "()Lcom/salesforce/android/smi/multimedia/common/api/extension/MultimediaCoreExtension;", "component7", "()Lrh0/b;", "component8", "()Lrh0/a;", "copy", "(Ljava/net/URL;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;Lcom/salesforce/android/smi/multimedia/common/api/extension/MultimediaCoreExtension;Lrh0/b;Lrh0/a;)Lcom/salesforce/android/smi/core/CoreConfiguration;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/net/URL;", "getServiceAPI", "Ljava/lang/String;", "getOrganizationId", "getDeveloperName", "Z", "Ljava/util/Map;", "getRemoteLocaleMap", "Lcom/salesforce/android/smi/multimedia/common/api/extension/MultimediaCoreExtension;", "getMultimediaExtension", "Lrh0/b;", "getClientType", "Lrh0/a;", "getClientName", "Companion", "a", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CoreConfiguration implements c {
    private final transient a clientName;
    private final transient b clientType;
    private final String developerName;
    private final transient boolean isUserVerificationRequired;
    private final transient MultimediaCoreExtension multimediaExtension;
    private final String organizationId;
    private final transient Map<String, String> remoteLocaleMap;
    private final URL serviceAPI;

    public CoreConfiguration(@d(name = "Url") URL url, @d(name = "OrganizationId") String str, @d(name = "DeveloperName") String str2, boolean z, Map<String, String> map, MultimediaCoreExtension multimediaCoreExtension, b bVar, a aVar) {
        Intrinsics.checkNotNullParameter(url, "serviceAPI");
        Intrinsics.checkNotNullParameter(str, "organizationId");
        Intrinsics.checkNotNullParameter(str2, "developerName");
        Intrinsics.checkNotNullParameter(map, "remoteLocaleMap");
        Intrinsics.checkNotNullParameter(bVar, "clientType");
        Intrinsics.checkNotNullParameter(aVar, "clientName");
        this.serviceAPI = url;
        this.organizationId = str;
        this.developerName = str2;
        this.isUserVerificationRequired = z;
        this.remoteLocaleMap = map;
        this.multimediaExtension = multimediaCoreExtension;
        this.clientType = bVar;
        this.clientName = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CoreConfiguration copy$default(CoreConfiguration coreConfiguration, URL url, String str, String str2, boolean z, Map map, MultimediaCoreExtension multimediaCoreExtension, b bVar, a aVar, int i, Object obj) {
        if ((i & 1) != 0) {
            url = coreConfiguration.serviceAPI;
        }
        if ((i & 2) != 0) {
            str = coreConfiguration.organizationId;
        }
        if ((i & 4) != 0) {
            str2 = coreConfiguration.developerName;
        }
        if ((i & 8) != 0) {
            z = coreConfiguration.isUserVerificationRequired;
        }
        if ((i & 16) != 0) {
            map = coreConfiguration.remoteLocaleMap;
        }
        if ((i & 32) != 0) {
            multimediaCoreExtension = coreConfiguration.multimediaExtension;
        }
        if ((i & 64) != 0) {
            bVar = coreConfiguration.clientType;
        }
        if ((i & 128) != 0) {
            aVar = coreConfiguration.clientName;
        }
        b bVar2 = bVar;
        a aVar2 = aVar;
        Map map2 = map;
        MultimediaCoreExtension multimediaCoreExtension2 = multimediaCoreExtension;
        return coreConfiguration.copy(url, str, str2, z, map2, multimediaCoreExtension2, bVar2, aVar2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final URL getServiceAPI() {
        return this.serviceAPI;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrganizationId() {
        return this.organizationId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeveloperName() {
        return this.developerName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsUserVerificationRequired() {
        return this.isUserVerificationRequired;
    }

    public final Map<String, String> component5() {
        return this.remoteLocaleMap;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MultimediaCoreExtension getMultimediaExtension() {
        return this.multimediaExtension;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final b getClientType() {
        return this.clientType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final a getClientName() {
        return this.clientName;
    }

    public final CoreConfiguration copy(@d(name = "Url") URL serviceAPI, @d(name = "OrganizationId") String organizationId, @d(name = "DeveloperName") String developerName, boolean isUserVerificationRequired, Map<String, String> remoteLocaleMap, MultimediaCoreExtension multimediaExtension, b clientType, a clientName) {
        Intrinsics.checkNotNullParameter(serviceAPI, "serviceAPI");
        Intrinsics.checkNotNullParameter(organizationId, "organizationId");
        Intrinsics.checkNotNullParameter(developerName, "developerName");
        Intrinsics.checkNotNullParameter(remoteLocaleMap, "remoteLocaleMap");
        Intrinsics.checkNotNullParameter(clientType, "clientType");
        Intrinsics.checkNotNullParameter(clientName, "clientName");
        return new CoreConfiguration(serviceAPI, organizationId, developerName, isUserVerificationRequired, remoteLocaleMap, multimediaExtension, clientType, clientName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CoreConfiguration)) {
            return false;
        }
        CoreConfiguration coreConfiguration = (CoreConfiguration) other;
        return Intrinsics.areEqual(this.serviceAPI, coreConfiguration.serviceAPI) && Intrinsics.areEqual(this.organizationId, coreConfiguration.organizationId) && Intrinsics.areEqual(this.developerName, coreConfiguration.developerName) && this.isUserVerificationRequired == coreConfiguration.isUserVerificationRequired && Intrinsics.areEqual(this.remoteLocaleMap, coreConfiguration.remoteLocaleMap) && Intrinsics.areEqual(this.multimediaExtension, coreConfiguration.multimediaExtension) && this.clientType == coreConfiguration.clientType && this.clientName == coreConfiguration.clientName;
    }

    @Override // rh0.c
    public a getClientName() {
        return this.clientName;
    }

    @Override // rh0.c
    public b getClientType() {
        return this.clientType;
    }

    @Override // rh0.c
    public String getDeveloperName() {
        return this.developerName;
    }

    @Override // rh0.c
    public MultimediaCoreExtension getMultimediaExtension() {
        return this.multimediaExtension;
    }

    @Override // rh0.c
    public String getOrganizationId() {
        return this.organizationId;
    }

    @Override // rh0.c
    public Map<String, String> getRemoteLocaleMap() {
        return this.remoteLocaleMap;
    }

    @Override // rh0.c
    public URL getServiceAPI() {
        return this.serviceAPI;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.serviceAPI.hashCode() * 31) + this.organizationId.hashCode()) * 31) + this.developerName.hashCode()) * 31) + Boolean.hashCode(this.isUserVerificationRequired)) * 31) + this.remoteLocaleMap.hashCode()) * 31;
        MultimediaCoreExtension multimediaCoreExtension = this.multimediaExtension;
        return ((((iHashCode + (multimediaCoreExtension == null ? 0 : multimediaCoreExtension.hashCode())) * 31) + this.clientType.hashCode()) * 31) + this.clientName.hashCode();
    }

    @Override // rh0.c
    public boolean isUserVerificationRequired() {
        return this.isUserVerificationRequired;
    }

    public String toString() {
        return "CoreConfiguration:\nserviceAPI: " + getServiceAPI() + "\norganizationId: " + getOrganizationId() + "\ndeveloperName: " + getDeveloperName() + "\nuserVerified: " + isUserVerificationRequired();
    }

    public /* synthetic */ CoreConfiguration(URL url, String str, String str2, boolean z, Map map, MultimediaCoreExtension multimediaCoreExtension, b bVar, a aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(url, str, str2, (i & 8) != 0 ? false : z, (Map<String, String>) ((i & 16) != 0 ? MapsKt.emptyMap() : map), (i & 32) != 0 ? null : multimediaCoreExtension, (i & 64) != 0 ? b.MIAW_MOBILE_V1 : bVar, (i & 128) != 0 ? a.MOBILE_IN_APP_SDK : aVar);
    }

    public /* synthetic */ CoreConfiguration(String str, String str2, String str3, boolean z, Map map, MultimediaCoreExtension multimediaCoreExtension, b bVar, a aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? false : z, (Map<String, String>) ((i & 16) != 0 ? MapsKt.emptyMap() : map), (i & 32) != 0 ? null : multimediaCoreExtension, (i & 64) != 0 ? b.MIAW_MOBILE_V1 : bVar, (i & 128) != 0 ? a.MOBILE_IN_APP_SDK : aVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CoreConfiguration(String str, String str2, String str3, boolean z, Map<String, String> map, MultimediaCoreExtension multimediaCoreExtension, b bVar, a aVar) {
        this(new URL(str), str2, str3, z, map, multimediaCoreExtension, bVar, aVar);
        Intrinsics.checkNotNullParameter(str, "serviceAPI");
        Intrinsics.checkNotNullParameter(str2, "organizationId");
        Intrinsics.checkNotNullParameter(str3, "developerName");
        Intrinsics.checkNotNullParameter(map, "remoteLocaleMap");
        Intrinsics.checkNotNullParameter(bVar, "clientType");
        Intrinsics.checkNotNullParameter(aVar, "clientName");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CoreConfiguration(c cVar) {
        this(cVar.getServiceAPI(), cVar.getOrganizationId(), cVar.getDeveloperName(), cVar.isUserVerificationRequired(), cVar.getRemoteLocaleMap(), cVar.getMultimediaExtension(), cVar.getClientType(), cVar.getClientName());
        Intrinsics.checkNotNullParameter(cVar, "configuration");
    }
}
