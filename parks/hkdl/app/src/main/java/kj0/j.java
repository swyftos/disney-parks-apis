package kj0;

import com.salesforce.android.smi.multimedia.common.api.extension.MultimediaCoreExtension;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AgentConfiguration;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AttachmentConfiguration;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.ConversationOptionsConfiguration;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.TranscriptConfiguration;
import java.net.URL;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0012\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0004R\u001a\u0010\u0019\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0004R\u0017\u0010\u001e\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u001dR\u0017\u0010\"\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u001a\u0010$\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010!R\u0017\u0010)\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R&\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020*8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001b\u00105\u001a\u000600j\u0002`18\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b\u0013\u00104R\u001b\u0010;\u001a\u000606j\u0002`78\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b#\u0010:R\u001b\u0010A\u001a\u00060<j\u0002`=8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b\u000e\u0010@R\u001b\u0010G\u001a\u00060Bj\u0002`C8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\b\u001b\u0010FR\u001c\u0010M\u001a\u0004\u0018\u00010H8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u001a\u0010S\u001a\u00020N8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u001a\u0010Y\u001a\u00020T8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X¨\u0006Z"}, d2 = {"Lkj0/j;", "Lrh0/c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/net/URL;", "a", "Ljava/net/URL;", "getServiceAPI", "()Ljava/net/URL;", "serviceAPI", "b", "Ljava/lang/String;", "getOrganizationId", "organizationId", "c", "getDeveloperName", "developerName", "Ljava/util/UUID;", "d", "Ljava/util/UUID;", "()Ljava/util/UUID;", "conversationId", "e", "Z", "()Z", "createConversationOnSubmit", "f", "isUserVerificationRequired", "Lkj0/k;", "g", "Lkj0/k;", "()Lkj0/k;", "urlDisplayMode", "", "h", "Ljava/util/Map;", "getRemoteLocaleMap", "()Ljava/util/Map;", "remoteLocaleMap", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/AttachmentConfiguration;", "i", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;", "()Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;", "attachmentConfiguration", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/TranscriptConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/TranscriptConfiguration;", "j", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/TranscriptConfiguration;", "()Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/TranscriptConfiguration;", "transcriptConfiguration", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AgentConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/AgentConfiguration;", "k", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AgentConfiguration;", "()Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AgentConfiguration;", "agentConfiguration", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/ConversationOptionsConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/ConversationOptionsConfiguration;", "l", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/ConversationOptionsConfiguration;", "()Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/ConversationOptionsConfiguration;", "conversationOptionsConfiguration", "Lcom/salesforce/android/smi/multimedia/common/api/extension/MultimediaCoreExtension;", "m", "Lcom/salesforce/android/smi/multimedia/common/api/extension/MultimediaCoreExtension;", "getMultimediaExtension", "()Lcom/salesforce/android/smi/multimedia/common/api/extension/MultimediaCoreExtension;", "multimediaExtension", "Lrh0/b;", "n", "Lrh0/b;", "getClientType", "()Lrh0/b;", "clientType", "Lrh0/a;", "o", "Lrh0/a;", "getClientName", "()Lrh0/a;", "clientName", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class j implements rh0.c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final URL serviceAPI;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String organizationId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String developerName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final UUID conversationId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final boolean createConversationOnSubmit;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean isUserVerificationRequired;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final k urlDisplayMode;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Map<String, String> remoteLocaleMap;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final AttachmentConfiguration attachmentConfiguration;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final TranscriptConfiguration transcriptConfiguration;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final AgentConfiguration agentConfiguration;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ConversationOptionsConfiguration conversationOptionsConfiguration;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final MultimediaCoreExtension multimediaExtension;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final rh0.b clientType;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final rh0.a clientName;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AgentConfiguration getAgentConfiguration() {
        return this.agentConfiguration;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final AttachmentConfiguration getAttachmentConfiguration() {
        return this.attachmentConfiguration;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final UUID getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ConversationOptionsConfiguration getConversationOptionsConfiguration() {
        return this.conversationOptionsConfiguration;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getCreateConversationOnSubmit() {
        return this.createConversationOnSubmit;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof j)) {
            return false;
        }
        j jVar = (j) other;
        return Intrinsics.areEqual(this.serviceAPI, jVar.serviceAPI) && Intrinsics.areEqual(this.organizationId, jVar.organizationId) && Intrinsics.areEqual(this.developerName, jVar.developerName) && Intrinsics.areEqual(this.conversationId, jVar.conversationId) && this.createConversationOnSubmit == jVar.createConversationOnSubmit && this.isUserVerificationRequired == jVar.isUserVerificationRequired && this.urlDisplayMode == jVar.urlDisplayMode && Intrinsics.areEqual(this.remoteLocaleMap, jVar.remoteLocaleMap) && Intrinsics.areEqual(this.attachmentConfiguration, jVar.attachmentConfiguration) && Intrinsics.areEqual(this.transcriptConfiguration, jVar.transcriptConfiguration) && Intrinsics.areEqual(this.agentConfiguration, jVar.agentConfiguration) && Intrinsics.areEqual(this.conversationOptionsConfiguration, jVar.conversationOptionsConfiguration) && Intrinsics.areEqual(this.multimediaExtension, jVar.multimediaExtension) && this.clientType == jVar.clientType && this.clientName == jVar.clientName;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final TranscriptConfiguration getTranscriptConfiguration() {
        return this.transcriptConfiguration;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final k getUrlDisplayMode() {
        return this.urlDisplayMode;
    }

    @Override // rh0.c
    public rh0.a getClientName() {
        return this.clientName;
    }

    @Override // rh0.c
    public rh0.b getClientType() {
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
        int iHashCode = ((((((((((((((((((((((this.serviceAPI.hashCode() * 31) + this.organizationId.hashCode()) * 31) + this.developerName.hashCode()) * 31) + this.conversationId.hashCode()) * 31) + Boolean.hashCode(this.createConversationOnSubmit)) * 31) + Boolean.hashCode(this.isUserVerificationRequired)) * 31) + this.urlDisplayMode.hashCode()) * 31) + this.remoteLocaleMap.hashCode()) * 31) + this.attachmentConfiguration.hashCode()) * 31) + this.transcriptConfiguration.hashCode()) * 31) + this.agentConfiguration.hashCode()) * 31) + this.conversationOptionsConfiguration.hashCode()) * 31;
        MultimediaCoreExtension multimediaCoreExtension = this.multimediaExtension;
        return ((((iHashCode + (multimediaCoreExtension == null ? 0 : multimediaCoreExtension.hashCode())) * 31) + this.clientType.hashCode()) * 31) + this.clientName.hashCode();
    }

    @Override // rh0.c
    /* JADX INFO: renamed from: isUserVerificationRequired, reason: from getter */
    public boolean getIsUserVerificationRequired() {
        return this.isUserVerificationRequired;
    }

    public String toString() {
        return StringsKt.trimIndent("\n        UIConfiguration:\n        serviceAPI: " + getServiceAPI() + "\n        organizationId: " + getOrganizationId() + "\n        developerName: " + getDeveloperName() + "\n        conversationId: " + this.conversationId + "\n        createConversationOnSubmit: " + this.createConversationOnSubmit + "\n        urlDisplayMode: " + this.urlDisplayMode.name() + "\n        isUserVerificationRequired: " + getIsUserVerificationRequired() + "\n        remoteLocaleMap: " + getRemoteLocaleMap() + "\n        attachmentConfiguration: " + this.attachmentConfiguration.getEndUserToAgent() + ",\n        transcriptConfiguration: " + this.transcriptConfiguration.getAllowTranscriptDownload() + "\n        ");
    }
}
