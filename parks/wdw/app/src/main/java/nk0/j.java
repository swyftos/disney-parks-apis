package nk0;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.salesforce.android.smi.multimedia.common.api.extension.MultimediaCoreExtension;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AgentConfiguration;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AllowedFileTypes;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AttachmentConfiguration;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.ConversationOptionsConfiguration;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.TranscriptConfiguration;
import java.net.URL;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b3\b\u0087\b\u0018\u00002\u00020\u0001B³\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e\u0012\f\b\u0002\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011\u0012\f\b\u0002\u0010\u0015\u001a\u00060\u0013j\u0002`\u0014\u0012\f\b\u0002\u0010\u0018\u001a\u00060\u0016j\u0002`\u0017\u0012\f\b\u0002\u0010\u001b\u001a\u00060\u0019j\u0002`\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e\u0012\b\b\u0002\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#Be\b\u0016\u0012\u0006\u0010$\u001a\u00020\u0001\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\f\b\u0002\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011\u0012\f\b\u0002\u0010\u0015\u001a\u00060\u0013j\u0002`\u0014\u0012\f\b\u0002\u0010\u0018\u001a\u00060\u0016j\u0002`\u0017\u0012\f\b\u0002\u0010\u001b\u001a\u00060\u0019j\u0002`\u001a¢\u0006\u0004\b\"\u0010%J\u000f\u0010&\u001a\u00020\u0004H\u0016¢\u0006\u0004\b&\u0010'J\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010-\u001a\u00020\t2\b\u0010,\u001a\u0004\u0018\u00010+HÖ\u0003¢\u0006\u0004\b-\u0010.R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u0010'R\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00104\u001a\u0004\b7\u0010'R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b6\u0010:R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b;\u0010=R\u001a\u0010\u000b\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u0010<\u001a\u0004\b\u000b\u0010=R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b?\u0010AR&\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u001b\u0010\u0012\u001a\u00060\u0010j\u0002`\u00118\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\b3\u0010HR\u001b\u0010\u0015\u001a\u00060\u0013j\u0002`\u00148\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\b>\u0010KR\u001b\u0010\u0018\u001a\u00060\u0016j\u0002`\u00178\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\b/\u0010NR\u001b\u0010\u001b\u001a\u00060\u0019j\u0002`\u001a8\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\b8\u0010QR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u001a\u0010\u001f\u001a\u00020\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u001a\u0010!\u001a\u00020 8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]¨\u0006^"}, d2 = {"Lnk0/j;", "Lti0/c;", "Ljava/net/URL;", "serviceAPI", "", "organizationId", "developerName", "Ljava/util/UUID;", "conversationId", "", "createConversationOnSubmit", "isUserVerificationRequired", "Lnk0/k;", "urlDisplayMode", "", "remoteLocaleMap", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/AttachmentConfiguration;", "attachmentConfiguration", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/TranscriptConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/TranscriptConfiguration;", "transcriptConfiguration", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AgentConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/AgentConfiguration;", "agentConfiguration", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/ConversationOptionsConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/ConversationOptionsConfiguration;", "conversationOptionsConfiguration", "Lcom/salesforce/android/smi/multimedia/common/api/extension/MultimediaCoreExtension;", "multimediaExtension", "Lti0/b;", "clientType", "Lti0/a;", "clientName", "<init>", "(Ljava/net/URL;Ljava/lang/String;Ljava/lang/String;Ljava/util/UUID;ZZLnk0/k;Ljava/util/Map;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/TranscriptConfiguration;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AgentConfiguration;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/ConversationOptionsConfiguration;Lcom/salesforce/android/smi/multimedia/common/api/extension/MultimediaCoreExtension;Lti0/b;Lti0/a;)V", "configuration", "(Lti0/c;Ljava/util/UUID;ZLnk0/k;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/TranscriptConfiguration;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AgentConfiguration;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/ConversationOptionsConfiguration;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", MADetailCMSLabelInfo.OTHER, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/net/URL;", "getServiceAPI", "()Ljava/net/URL;", "b", "Ljava/lang/String;", "getOrganizationId", "c", "getDeveloperName", "d", "Ljava/util/UUID;", "()Ljava/util/UUID;", "e", "Z", "()Z", "f", "g", "Lnk0/k;", "()Lnk0/k;", "h", "Ljava/util/Map;", "getRemoteLocaleMap", "()Ljava/util/Map;", "i", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;", "()Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;", "j", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/TranscriptConfiguration;", "()Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/TranscriptConfiguration;", "k", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AgentConfiguration;", "()Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AgentConfiguration;", "l", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/ConversationOptionsConfiguration;", "()Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/ConversationOptionsConfiguration;", "m", "Lcom/salesforce/android/smi/multimedia/common/api/extension/MultimediaCoreExtension;", "getMultimediaExtension", "()Lcom/salesforce/android/smi/multimedia/common/api/extension/MultimediaCoreExtension;", "n", "Lti0/b;", "getClientType", "()Lti0/b;", "o", "Lti0/a;", "getClientName", "()Lti0/a;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class j implements ti0.c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final URL serviceAPI;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String organizationId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final String developerName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final UUID conversationId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final boolean createConversationOnSubmit;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean isUserVerificationRequired;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final k urlDisplayMode;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final Map<String, String> remoteLocaleMap;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final AttachmentConfiguration attachmentConfiguration;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final TranscriptConfiguration transcriptConfiguration;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final AgentConfiguration agentConfiguration;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private final ConversationOptionsConfiguration conversationOptionsConfiguration;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    private final MultimediaCoreExtension multimediaExtension;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    private final ti0.b clientType;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    private final ti0.a clientName;

    public j(@NotNull URL url, @NotNull String str, @NotNull String str2, @NotNull UUID uuid, boolean z, boolean z2, @NotNull k kVar, @NotNull Map<String, String> map, @NotNull AttachmentConfiguration attachmentConfiguration, @NotNull TranscriptConfiguration transcriptConfiguration, @NotNull AgentConfiguration agentConfiguration, @NotNull ConversationOptionsConfiguration conversationOptionsConfiguration, @Nullable MultimediaCoreExtension multimediaCoreExtension, @NotNull ti0.b bVar, @NotNull ti0.a aVar) {
        Intrinsics.checkNotNullParameter(url, "serviceAPI");
        Intrinsics.checkNotNullParameter(str, "organizationId");
        Intrinsics.checkNotNullParameter(str2, "developerName");
        Intrinsics.checkNotNullParameter(uuid, "conversationId");
        Intrinsics.checkNotNullParameter(kVar, "urlDisplayMode");
        Intrinsics.checkNotNullParameter(map, "remoteLocaleMap");
        Intrinsics.checkNotNullParameter(attachmentConfiguration, "attachmentConfiguration");
        Intrinsics.checkNotNullParameter(transcriptConfiguration, "transcriptConfiguration");
        Intrinsics.checkNotNullParameter(agentConfiguration, "agentConfiguration");
        Intrinsics.checkNotNullParameter(conversationOptionsConfiguration, "conversationOptionsConfiguration");
        Intrinsics.checkNotNullParameter(bVar, "clientType");
        Intrinsics.checkNotNullParameter(aVar, "clientName");
        this.serviceAPI = url;
        this.organizationId = str;
        this.developerName = str2;
        this.conversationId = uuid;
        this.createConversationOnSubmit = z;
        this.isUserVerificationRequired = z2;
        this.urlDisplayMode = kVar;
        this.remoteLocaleMap = map;
        this.attachmentConfiguration = attachmentConfiguration;
        this.transcriptConfiguration = transcriptConfiguration;
        this.agentConfiguration = agentConfiguration;
        this.conversationOptionsConfiguration = conversationOptionsConfiguration;
        this.multimediaExtension = multimediaCoreExtension;
        this.clientType = bVar;
        this.clientName = aVar;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final AgentConfiguration getAgentConfiguration() {
        return this.agentConfiguration;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final AttachmentConfiguration getAttachmentConfiguration() {
        return this.attachmentConfiguration;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final UUID getConversationId() {
        return this.conversationId;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final ConversationOptionsConfiguration getConversationOptionsConfiguration() {
        return this.conversationOptionsConfiguration;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getCreateConversationOnSubmit() {
        return this.createConversationOnSubmit;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof j)) {
            return false;
        }
        j jVar = (j) other;
        return Intrinsics.areEqual(this.serviceAPI, jVar.serviceAPI) && Intrinsics.areEqual(this.organizationId, jVar.organizationId) && Intrinsics.areEqual(this.developerName, jVar.developerName) && Intrinsics.areEqual(this.conversationId, jVar.conversationId) && this.createConversationOnSubmit == jVar.createConversationOnSubmit && this.isUserVerificationRequired == jVar.isUserVerificationRequired && this.urlDisplayMode == jVar.urlDisplayMode && Intrinsics.areEqual(this.remoteLocaleMap, jVar.remoteLocaleMap) && Intrinsics.areEqual(this.attachmentConfiguration, jVar.attachmentConfiguration) && Intrinsics.areEqual(this.transcriptConfiguration, jVar.transcriptConfiguration) && Intrinsics.areEqual(this.agentConfiguration, jVar.agentConfiguration) && Intrinsics.areEqual(this.conversationOptionsConfiguration, jVar.conversationOptionsConfiguration) && Intrinsics.areEqual(this.multimediaExtension, jVar.multimediaExtension) && this.clientType == jVar.clientType && this.clientName == jVar.clientName;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final TranscriptConfiguration getTranscriptConfiguration() {
        return this.transcriptConfiguration;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final k getUrlDisplayMode() {
        return this.urlDisplayMode;
    }

    @NotNull
    public ti0.a getClientName() {
        return this.clientName;
    }

    @NotNull
    public ti0.b getClientType() {
        return this.clientType;
    }

    @NotNull
    public String getDeveloperName() {
        return this.developerName;
    }

    @Nullable
    public MultimediaCoreExtension getMultimediaExtension() {
        return this.multimediaExtension;
    }

    @NotNull
    public String getOrganizationId() {
        return this.organizationId;
    }

    @NotNull
    public Map<String, String> getRemoteLocaleMap() {
        return this.remoteLocaleMap;
    }

    @NotNull
    public URL getServiceAPI() {
        return this.serviceAPI;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((this.serviceAPI.hashCode() * 31) + this.organizationId.hashCode()) * 31) + this.developerName.hashCode()) * 31) + this.conversationId.hashCode()) * 31) + Boolean.hashCode(this.createConversationOnSubmit)) * 31) + Boolean.hashCode(this.isUserVerificationRequired)) * 31) + this.urlDisplayMode.hashCode()) * 31) + this.remoteLocaleMap.hashCode()) * 31) + this.attachmentConfiguration.hashCode()) * 31) + this.transcriptConfiguration.hashCode()) * 31) + this.agentConfiguration.hashCode()) * 31) + this.conversationOptionsConfiguration.hashCode()) * 31;
        MultimediaCoreExtension multimediaCoreExtension = this.multimediaExtension;
        return ((((iHashCode + (multimediaCoreExtension == null ? 0 : multimediaCoreExtension.hashCode())) * 31) + this.clientType.hashCode()) * 31) + this.clientName.hashCode();
    }

    /* JADX INFO: renamed from: isUserVerificationRequired, reason: from getter */
    public boolean getIsUserVerificationRequired() {
        return this.isUserVerificationRequired;
    }

    @NotNull
    public String toString() {
        return StringsKt.trimIndent("\n        UIConfiguration:\n        serviceAPI: " + getServiceAPI() + "\n        organizationId: " + getOrganizationId() + "\n        developerName: " + getDeveloperName() + "\n        conversationId: " + this.conversationId + "\n        createConversationOnSubmit: " + this.createConversationOnSubmit + "\n        urlDisplayMode: " + this.urlDisplayMode.name() + "\n        isUserVerificationRequired: " + getIsUserVerificationRequired() + "\n        remoteLocaleMap: " + getRemoteLocaleMap() + "\n        attachmentConfiguration: " + this.attachmentConfiguration.getEndUserToAgent() + ",\n        transcriptConfiguration: " + this.transcriptConfiguration.getAllowTranscriptDownload() + "\n        ");
    }

    public /* synthetic */ j(ti0.c cVar, UUID uuid, boolean z, k kVar, AttachmentConfiguration attachmentConfiguration, TranscriptConfiguration transcriptConfiguration, AgentConfiguration agentConfiguration, ConversationOptionsConfiguration conversationOptionsConfiguration, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, uuid, (i & 4) != 0 ? true : z, (i & 8) != 0 ? k.InlineBrowser : kVar, (i & 16) != 0 ? new AttachmentConfiguration(false, (AllowedFileTypes) null, 0L, 7, (DefaultConstructorMarker) null) : attachmentConfiguration, (i & 32) != 0 ? new TranscriptConfiguration(false, 1, (DefaultConstructorMarker) null) : transcriptConfiguration, (i & 64) != 0 ? new AgentConfiguration(false, false, 3, (DefaultConstructorMarker) null) : agentConfiguration, (i & 128) != 0 ? new ConversationOptionsConfiguration(false, 1, (DefaultConstructorMarker) null) : conversationOptionsConfiguration);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j(@NotNull ti0.c cVar, @NotNull UUID uuid, boolean z, @NotNull k kVar, @NotNull AttachmentConfiguration attachmentConfiguration, @NotNull TranscriptConfiguration transcriptConfiguration, @NotNull AgentConfiguration agentConfiguration, @NotNull ConversationOptionsConfiguration conversationOptionsConfiguration) {
        this(cVar.getServiceAPI(), cVar.getOrganizationId(), cVar.getDeveloperName(), uuid, z, cVar.isUserVerificationRequired(), kVar, cVar.getRemoteLocaleMap(), attachmentConfiguration, transcriptConfiguration, agentConfiguration, conversationOptionsConfiguration, cVar.getMultimediaExtension(), cVar.getClientType(), cVar.getClientName());
        Intrinsics.checkNotNullParameter(cVar, "configuration");
        Intrinsics.checkNotNullParameter(uuid, "conversationId");
        Intrinsics.checkNotNullParameter(kVar, "urlDisplayMode");
        Intrinsics.checkNotNullParameter(attachmentConfiguration, "attachmentConfiguration");
        Intrinsics.checkNotNullParameter(transcriptConfiguration, "transcriptConfiguration");
        Intrinsics.checkNotNullParameter(agentConfiguration, "agentConfiguration");
        Intrinsics.checkNotNullParameter(conversationOptionsConfiguration, "conversationOptionsConfiguration");
    }
}
