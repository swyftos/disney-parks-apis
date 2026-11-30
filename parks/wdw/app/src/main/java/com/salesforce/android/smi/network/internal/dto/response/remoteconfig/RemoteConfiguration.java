package com.salesforce.android.smi.network.internal.dto.response.remoteconfig;

import com.salesforce.android.smi.network.data.domain.prechat.choicelist.ChoiceListConfiguration;
import com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions.TermsAndConditions;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u00102\u001a\u00020\u000eHÆ\u0003J\t\u00103\u001a\u00020\u0010HÆ\u0003J\t\u00104\u001a\u00020\u0012HÆ\u0003J\t\u00105\u001a\u00020\u0014HÆ\u0003J\t\u00106\u001a\u00020\u0016HÆ\u0003Jw\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016HÆ\u0001J\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010;\u001a\u00020<HÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,¨\u0006>"}, d2 = {"Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "", "name", "", "deploymentType", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/DeploymentType;", "forms", "", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/PreChatConfiguration;", "choiceListConfiguration", "Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListConfiguration;", "termsAndConditions", "Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;", "attachments", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;", "transcript", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/TranscriptConfiguration;", "fallbackMessage", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/FallbackMessageConfiguration;", "messagingChannel", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/MessagingChannelConfiguration;", "timestamp", "", "<init>", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/DeploymentType;Ljava/util/List;Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListConfiguration;Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/TranscriptConfiguration;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/FallbackMessageConfiguration;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/MessagingChannelConfiguration;J)V", "getName", "()Ljava/lang/String;", "getDeploymentType", "()Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/DeploymentType;", "getForms", "()Ljava/util/List;", "getChoiceListConfiguration", "()Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListConfiguration;", "getTermsAndConditions", "()Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;", "getAttachments", "()Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;", "getTranscript", "()Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/TranscriptConfiguration;", "getFallbackMessage", "()Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/FallbackMessageConfiguration;", "getMessagingChannel", "()Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/MessagingChannelConfiguration;", "getTimestamp", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RemoteConfiguration {

    @NotNull
    private final AttachmentConfiguration attachments;

    @Nullable
    private final ChoiceListConfiguration choiceListConfiguration;

    @NotNull
    private final DeploymentType deploymentType;

    @NotNull
    private final FallbackMessageConfiguration fallbackMessage;

    @NotNull
    private final List<PreChatConfiguration> forms;

    @NotNull
    private final MessagingChannelConfiguration messagingChannel;

    @NotNull
    private final String name;

    @Nullable
    private final TermsAndConditions termsAndConditions;
    private final long timestamp;

    @NotNull
    private final TranscriptConfiguration transcript;

    public RemoteConfiguration(@NotNull String str, @NotNull DeploymentType deploymentType, @NotNull List<PreChatConfiguration> list, @Json(name = "choiceListConfig") @Nullable ChoiceListConfiguration choiceListConfiguration, @Nullable TermsAndConditions termsAndConditions, @NotNull AttachmentConfiguration attachmentConfiguration, @NotNull TranscriptConfiguration transcriptConfiguration, @NotNull FallbackMessageConfiguration fallbackMessageConfiguration, @NotNull MessagingChannelConfiguration messagingChannelConfiguration, long j) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(deploymentType, "deploymentType");
        Intrinsics.checkNotNullParameter(list, "forms");
        Intrinsics.checkNotNullParameter(attachmentConfiguration, "attachments");
        Intrinsics.checkNotNullParameter(transcriptConfiguration, "transcript");
        Intrinsics.checkNotNullParameter(fallbackMessageConfiguration, "fallbackMessage");
        Intrinsics.checkNotNullParameter(messagingChannelConfiguration, "messagingChannel");
        this.name = str;
        this.deploymentType = deploymentType;
        this.forms = list;
        this.choiceListConfiguration = choiceListConfiguration;
        this.termsAndConditions = termsAndConditions;
        this.attachments = attachmentConfiguration;
        this.transcript = transcriptConfiguration;
        this.fallbackMessage = fallbackMessageConfiguration;
        this.messagingChannel = messagingChannelConfiguration;
        this.timestamp = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RemoteConfiguration copy$default(RemoteConfiguration remoteConfiguration, String str, DeploymentType deploymentType, List list, ChoiceListConfiguration choiceListConfiguration, TermsAndConditions termsAndConditions, AttachmentConfiguration attachmentConfiguration, TranscriptConfiguration transcriptConfiguration, FallbackMessageConfiguration fallbackMessageConfiguration, MessagingChannelConfiguration messagingChannelConfiguration, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = remoteConfiguration.name;
        }
        if ((i & 2) != 0) {
            deploymentType = remoteConfiguration.deploymentType;
        }
        if ((i & 4) != 0) {
            list = remoteConfiguration.forms;
        }
        if ((i & 8) != 0) {
            choiceListConfiguration = remoteConfiguration.choiceListConfiguration;
        }
        if ((i & 16) != 0) {
            termsAndConditions = remoteConfiguration.termsAndConditions;
        }
        if ((i & 32) != 0) {
            attachmentConfiguration = remoteConfiguration.attachments;
        }
        if ((i & 64) != 0) {
            transcriptConfiguration = remoteConfiguration.transcript;
        }
        if ((i & 128) != 0) {
            fallbackMessageConfiguration = remoteConfiguration.fallbackMessage;
        }
        if ((i & 256) != 0) {
            messagingChannelConfiguration = remoteConfiguration.messagingChannel;
        }
        if ((i & 512) != 0) {
            j = remoteConfiguration.timestamp;
        }
        long j2 = j;
        FallbackMessageConfiguration fallbackMessageConfiguration2 = fallbackMessageConfiguration;
        MessagingChannelConfiguration messagingChannelConfiguration2 = messagingChannelConfiguration;
        AttachmentConfiguration attachmentConfiguration2 = attachmentConfiguration;
        TranscriptConfiguration transcriptConfiguration2 = transcriptConfiguration;
        TermsAndConditions termsAndConditions2 = termsAndConditions;
        List list2 = list;
        return remoteConfiguration.copy(str, deploymentType, list2, choiceListConfiguration, termsAndConditions2, attachmentConfiguration2, transcriptConfiguration2, fallbackMessageConfiguration2, messagingChannelConfiguration2, j2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DeploymentType getDeploymentType() {
        return this.deploymentType;
    }

    @NotNull
    public final List<PreChatConfiguration> component3() {
        return this.forms;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ChoiceListConfiguration getChoiceListConfiguration() {
        return this.choiceListConfiguration;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TermsAndConditions getTermsAndConditions() {
        return this.termsAndConditions;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AttachmentConfiguration getAttachments() {
        return this.attachments;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TranscriptConfiguration getTranscript() {
        return this.transcript;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final FallbackMessageConfiguration getFallbackMessage() {
        return this.fallbackMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final MessagingChannelConfiguration getMessagingChannel() {
        return this.messagingChannel;
    }

    @NotNull
    public final RemoteConfiguration copy(@NotNull String name, @NotNull DeploymentType deploymentType, @NotNull List<PreChatConfiguration> forms, @Json(name = "choiceListConfig") @Nullable ChoiceListConfiguration choiceListConfiguration, @Nullable TermsAndConditions termsAndConditions, @NotNull AttachmentConfiguration attachments, @NotNull TranscriptConfiguration transcript, @NotNull FallbackMessageConfiguration fallbackMessage, @NotNull MessagingChannelConfiguration messagingChannel, long timestamp) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(deploymentType, "deploymentType");
        Intrinsics.checkNotNullParameter(forms, "forms");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(transcript, "transcript");
        Intrinsics.checkNotNullParameter(fallbackMessage, "fallbackMessage");
        Intrinsics.checkNotNullParameter(messagingChannel, "messagingChannel");
        return new RemoteConfiguration(name, deploymentType, forms, choiceListConfiguration, termsAndConditions, attachments, transcript, fallbackMessage, messagingChannel, timestamp);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteConfiguration)) {
            return false;
        }
        RemoteConfiguration remoteConfiguration = (RemoteConfiguration) other;
        return Intrinsics.areEqual(this.name, remoteConfiguration.name) && this.deploymentType == remoteConfiguration.deploymentType && Intrinsics.areEqual(this.forms, remoteConfiguration.forms) && Intrinsics.areEqual(this.choiceListConfiguration, remoteConfiguration.choiceListConfiguration) && Intrinsics.areEqual(this.termsAndConditions, remoteConfiguration.termsAndConditions) && Intrinsics.areEqual(this.attachments, remoteConfiguration.attachments) && Intrinsics.areEqual(this.transcript, remoteConfiguration.transcript) && Intrinsics.areEqual(this.fallbackMessage, remoteConfiguration.fallbackMessage) && Intrinsics.areEqual(this.messagingChannel, remoteConfiguration.messagingChannel) && this.timestamp == remoteConfiguration.timestamp;
    }

    @NotNull
    public final AttachmentConfiguration getAttachments() {
        return this.attachments;
    }

    @Nullable
    public final ChoiceListConfiguration getChoiceListConfiguration() {
        return this.choiceListConfiguration;
    }

    @NotNull
    public final DeploymentType getDeploymentType() {
        return this.deploymentType;
    }

    @NotNull
    public final FallbackMessageConfiguration getFallbackMessage() {
        return this.fallbackMessage;
    }

    @NotNull
    public final List<PreChatConfiguration> getForms() {
        return this.forms;
    }

    @NotNull
    public final MessagingChannelConfiguration getMessagingChannel() {
        return this.messagingChannel;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final TermsAndConditions getTermsAndConditions() {
        return this.termsAndConditions;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public final TranscriptConfiguration getTranscript() {
        return this.transcript;
    }

    public int hashCode() {
        int iHashCode = ((((this.name.hashCode() * 31) + this.deploymentType.hashCode()) * 31) + this.forms.hashCode()) * 31;
        ChoiceListConfiguration choiceListConfiguration = this.choiceListConfiguration;
        int iHashCode2 = (iHashCode + (choiceListConfiguration == null ? 0 : choiceListConfiguration.hashCode())) * 31;
        TermsAndConditions termsAndConditions = this.termsAndConditions;
        return ((((((((((iHashCode2 + (termsAndConditions != null ? termsAndConditions.hashCode() : 0)) * 31) + this.attachments.hashCode()) * 31) + this.transcript.hashCode()) * 31) + this.fallbackMessage.hashCode()) * 31) + this.messagingChannel.hashCode()) * 31) + Long.hashCode(this.timestamp);
    }

    @NotNull
    public String toString() {
        return "RemoteConfiguration(name=" + this.name + ", deploymentType=" + this.deploymentType + ", forms=" + this.forms + ", choiceListConfiguration=" + this.choiceListConfiguration + ", termsAndConditions=" + this.termsAndConditions + ", attachments=" + this.attachments + ", transcript=" + this.transcript + ", fallbackMessage=" + this.fallbackMessage + ", messagingChannel=" + this.messagingChannel + ", timestamp=" + this.timestamp + ")";
    }

    public /* synthetic */ RemoteConfiguration(String str, DeploymentType deploymentType, List list, ChoiceListConfiguration choiceListConfiguration, TermsAndConditions termsAndConditions, AttachmentConfiguration attachmentConfiguration, TranscriptConfiguration transcriptConfiguration, FallbackMessageConfiguration fallbackMessageConfiguration, MessagingChannelConfiguration messagingChannelConfiguration, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, deploymentType, list, choiceListConfiguration, termsAndConditions, (i & 32) != 0 ? new AttachmentConfiguration(false, null, 0L, 7, null) : attachmentConfiguration, (i & 64) != 0 ? new TranscriptConfiguration(false, 1, null) : transcriptConfiguration, (i & 128) != 0 ? new FallbackMessageConfiguration(false, null, 3, null) : fallbackMessageConfiguration, (i & 256) != 0 ? new MessagingChannelConfiguration(false, null, 3, null) : messagingChannelConfiguration, (i & 512) != 0 ? new Date().getTime() : j);
    }
}
