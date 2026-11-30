package com.salesforce.android.smi.core;

import com.salesforce.android.smi.multimedia.common.api.extension.MultimediaCoreExtension;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import java.net.URL;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ti0.a;
import ti0.b;
import ti0.c;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0087\b\u0018\u0000 =2\u00020\u0001:\u0001>Be\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012Ba\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0013B\u0011\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0001¢\u0006\u0004\b\u0011\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0017J\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0017J\u0010\u0010\u001c\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u001c\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\tHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b$\u0010%Jn\u0010&\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fHÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010-\u001a\u00020\u00072\b\u0010,\u001a\u0004\u0018\u00010+HÖ\u0003¢\u0006\u0004\b-\u0010.R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u00101\u001a\u0004\b2\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u00101\u001a\u0004\b3\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u00104\u001a\u0004\b\b\u0010\u001dR&\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u00105\u001a\u0004\b6\u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u00107\u001a\u0004\b8\u0010!R\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u00109\u001a\u0004\b:\u0010#R\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010;\u001a\u0004\b<\u0010%¨\u0006?"}, d2 = {"Lcom/salesforce/android/smi/core/CoreConfiguration;", "Lti0/c;", "Ljava/net/URL;", "serviceAPI", "", "organizationId", "developerName", "", "isUserVerificationRequired", "", "remoteLocaleMap", "Lcom/salesforce/android/smi/multimedia/common/api/extension/MultimediaCoreExtension;", "multimediaExtension", "Lti0/b;", "clientType", "Lti0/a;", "clientName", "<init>", "(Ljava/net/URL;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;Lcom/salesforce/android/smi/multimedia/common/api/extension/MultimediaCoreExtension;Lti0/b;Lti0/a;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;Lcom/salesforce/android/smi/multimedia/common/api/extension/MultimediaCoreExtension;Lti0/b;Lti0/a;)V", "configuration", "(Lti0/c;)V", "toString", "()Ljava/lang/String;", "component1", "()Ljava/net/URL;", "component2", "component3", "component4", "()Z", "component5", "()Ljava/util/Map;", "component6", "()Lcom/salesforce/android/smi/multimedia/common/api/extension/MultimediaCoreExtension;", "component7", "()Lti0/b;", "component8", "()Lti0/a;", "copy", "(Ljava/net/URL;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;Lcom/salesforce/android/smi/multimedia/common/api/extension/MultimediaCoreExtension;Lti0/b;Lti0/a;)Lcom/salesforce/android/smi/core/CoreConfiguration;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/net/URL;", "getServiceAPI", "Ljava/lang/String;", "getOrganizationId", "getDeveloperName", "Z", "Ljava/util/Map;", "getRemoteLocaleMap", "Lcom/salesforce/android/smi/multimedia/common/api/extension/MultimediaCoreExtension;", "getMultimediaExtension", "Lti0/b;", "getClientType", "Lti0/a;", "getClientName", "Companion", "a", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CoreConfiguration implements c {

    @NotNull
    private final transient a clientName;

    @NotNull
    private final transient b clientType;

    @NotNull
    private final String developerName;
    private final transient boolean isUserVerificationRequired;

    @Nullable
    private final transient MultimediaCoreExtension multimediaExtension;

    @NotNull
    private final String organizationId;

    @NotNull
    private final transient Map<String, String> remoteLocaleMap;

    @NotNull
    private final URL serviceAPI;

    public CoreConfiguration(@Json(name = "Url") @NotNull URL url, @Json(name = "OrganizationId") @NotNull String str, @Json(name = "DeveloperName") @NotNull String str2, boolean z, @NotNull Map<String, String> map, @Nullable MultimediaCoreExtension multimediaCoreExtension, @NotNull b bVar, @NotNull a aVar) {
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

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final URL getServiceAPI() {
        return this.serviceAPI;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrganizationId() {
        return this.organizationId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeveloperName() {
        return this.developerName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsUserVerificationRequired() {
        return this.isUserVerificationRequired;
    }

    @NotNull
    public final Map<String, String> component5() {
        return this.remoteLocaleMap;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MultimediaCoreExtension getMultimediaExtension() {
        return this.multimediaExtension;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final b getClientType() {
        return this.clientType;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final a getClientName() {
        return this.clientName;
    }

    @NotNull
    public final CoreConfiguration copy(@Json(name = "Url") @NotNull URL serviceAPI, @Json(name = "OrganizationId") @NotNull String organizationId, @Json(name = "DeveloperName") @NotNull String developerName, boolean isUserVerificationRequired, @NotNull Map<String, String> remoteLocaleMap, @Nullable MultimediaCoreExtension multimediaExtension, @NotNull b clientType, @NotNull a clientName) {
        Intrinsics.checkNotNullParameter(serviceAPI, "serviceAPI");
        Intrinsics.checkNotNullParameter(organizationId, "organizationId");
        Intrinsics.checkNotNullParameter(developerName, "developerName");
        Intrinsics.checkNotNullParameter(remoteLocaleMap, "remoteLocaleMap");
        Intrinsics.checkNotNullParameter(clientType, "clientType");
        Intrinsics.checkNotNullParameter(clientName, "clientName");
        return new CoreConfiguration(serviceAPI, organizationId, developerName, isUserVerificationRequired, remoteLocaleMap, multimediaExtension, clientType, clientName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CoreConfiguration)) {
            return false;
        }
        CoreConfiguration coreConfiguration = (CoreConfiguration) other;
        return Intrinsics.areEqual(this.serviceAPI, coreConfiguration.serviceAPI) && Intrinsics.areEqual(this.organizationId, coreConfiguration.organizationId) && Intrinsics.areEqual(this.developerName, coreConfiguration.developerName) && this.isUserVerificationRequired == coreConfiguration.isUserVerificationRequired && Intrinsics.areEqual(this.remoteLocaleMap, coreConfiguration.remoteLocaleMap) && Intrinsics.areEqual(this.multimediaExtension, coreConfiguration.multimediaExtension) && this.clientType == coreConfiguration.clientType && this.clientName == coreConfiguration.clientName;
    }

    @Override // ti0.c
    @NotNull
    public a getClientName() {
        return this.clientName;
    }

    @Override // ti0.c
    @NotNull
    public b getClientType() {
        return this.clientType;
    }

    @Override // ti0.c
    @NotNull
    public String getDeveloperName() {
        return this.developerName;
    }

    @Override // ti0.c
    @Nullable
    public MultimediaCoreExtension getMultimediaExtension() {
        return this.multimediaExtension;
    }

    @Override // ti0.c
    @NotNull
    public String getOrganizationId() {
        return this.organizationId;
    }

    @Override // ti0.c
    @NotNull
    public Map<String, String> getRemoteLocaleMap() {
        return this.remoteLocaleMap;
    }

    @Override // ti0.c
    @NotNull
    public URL getServiceAPI() {
        return this.serviceAPI;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.serviceAPI.hashCode() * 31) + this.organizationId.hashCode()) * 31) + this.developerName.hashCode()) * 31) + Boolean.hashCode(this.isUserVerificationRequired)) * 31) + this.remoteLocaleMap.hashCode()) * 31;
        MultimediaCoreExtension multimediaCoreExtension = this.multimediaExtension;
        return ((((iHashCode + (multimediaCoreExtension == null ? 0 : multimediaCoreExtension.hashCode())) * 31) + this.clientType.hashCode()) * 31) + this.clientName.hashCode();
    }

    @Override // ti0.c
    public boolean isUserVerificationRequired() {
        return this.isUserVerificationRequired;
    }

    @NotNull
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
    public CoreConfiguration(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, @NotNull Map<String, String> map, @Nullable MultimediaCoreExtension multimediaCoreExtension, @NotNull b bVar, @NotNull a aVar) {
        this(new URL(str), str2, str3, z, map, multimediaCoreExtension, bVar, aVar);
        Intrinsics.checkNotNullParameter(str, "serviceAPI");
        Intrinsics.checkNotNullParameter(str2, "organizationId");
        Intrinsics.checkNotNullParameter(str3, "developerName");
        Intrinsics.checkNotNullParameter(map, "remoteLocaleMap");
        Intrinsics.checkNotNullParameter(bVar, "clientType");
        Intrinsics.checkNotNullParameter(aVar, "clientName");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CoreConfiguration(@NotNull c cVar) {
        this(cVar.getServiceAPI(), cVar.getOrganizationId(), cVar.getDeveloperName(), cVar.isUserVerificationRequired(), cVar.getRemoteLocaleMap(), cVar.getMultimediaExtension(), cVar.getClientType(), cVar.getClientName());
        Intrinsics.checkNotNullParameter(cVar, "configuration");
    }
}
