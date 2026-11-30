package com.salesforce.android.smi.ui.internal.screens.chatfeed;

import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AttachmentConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.salesforce.android.smi.ui.internal.screens.chatfeed.x, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b.\b\u0081\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0014\u0010\u001a\u001a\u00060\u0006j\u0002`\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b)\u0010&J\u0010\u0010*\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b*\u0010 J\u001a\u0010,\u001a\u00020\u00102\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u00101\u001a\u0004\b2\u0010\u0019R\u001b\u0010\b\u001a\u00060\u0006j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u00103\u001a\u0004\b4\u0010\u001bR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001c\u00105\u001a\u0004\b6\u0010\u001dR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001e\u00105\u001a\u0004\b7\u0010\u001dR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001f\u00108\u001a\u0004\b9\u0010 R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b!\u0010:\u001a\u0004\b;\u0010\"R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b#\u0010<\u001a\u0004\b=\u0010$R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b%\u0010>\u001a\u0004\b?\u0010&R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b4\u0010@\u001a\u0004\bA\u0010(¨\u0006B"}, d2 = {"Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/x;", "", "Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/y$a;", "chatState", "", "openedTimestamp", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/AttachmentConfiguration;", "attachmentConfiguration", "Lui0/a$d;", "progressIndicator", "queuePosition", "", "unreadMessageCount", "Lyi0/e$a;", "networkIndicatorState", "", "businessHours", "", "openToEntryId", "Lui0/a;", "lastOutboundEntry", "<init>", "(Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/y$a;JLcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;Lui0/a$d;Lui0/a$d;ILyi0/e$a;ZLjava/lang/String;Lui0/a;)V", "b", "()J", "c", "()Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;", "d", "()Lui0/a$d;", "e", "f", "()I", "g", "()Lyi0/e$a;", "h", "()Z", "i", "()Ljava/lang/String;", "a", "()Lui0/a;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/y$a;", "k", "()Lcom/salesforce/android/smi/ui/internal/screens/chatfeed/y$a;", "J", "getOpenedTimestamp", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;", "j", "Lui0/a$d;", "getProgressIndicator", "getQueuePosition", "I", "getUnreadMessageCount", "Lyi0/e$a;", "getNetworkIndicatorState", "Z", "getBusinessHours", "Ljava/lang/String;", "getOpenToEntryId", "Lui0/a;", "getLastOutboundEntry", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ChatFeedState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final y.a chatState;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final long openedTimestamp;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final AttachmentConfiguration attachmentConfiguration;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    private final ui0.a.d progressIndicator;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    private final ui0.a.d queuePosition;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final int unreadMessageCount;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    private final yi0.e.a networkIndicatorState;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final boolean businessHours;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    private final String openToEntryId;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    private final ui0.a lastOutboundEntry;

    public ChatFeedState(@NotNull y.a aVar, long j, @NotNull AttachmentConfiguration attachmentConfiguration, @Nullable ui0.a.d dVar, @Nullable ui0.a.d dVar2, int i, @NotNull yi0.e.a aVar2, boolean z, @Nullable String str, @Nullable ui0.a aVar3) {
        Intrinsics.checkNotNullParameter(aVar, "chatState");
        Intrinsics.checkNotNullParameter(attachmentConfiguration, "attachmentConfiguration");
        Intrinsics.checkNotNullParameter(aVar2, "networkIndicatorState");
        this.chatState = aVar;
        this.openedTimestamp = j;
        this.attachmentConfiguration = attachmentConfiguration;
        this.progressIndicator = dVar;
        this.queuePosition = dVar2;
        this.unreadMessageCount = i;
        this.networkIndicatorState = aVar2;
        this.businessHours = z;
        this.openToEntryId = str;
        this.lastOutboundEntry = aVar3;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ui0.a getLastOutboundEntry() {
        return this.lastOutboundEntry;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getOpenedTimestamp() {
        return this.openedTimestamp;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final AttachmentConfiguration getAttachmentConfiguration() {
        return this.attachmentConfiguration;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final ui0.a.d getProgressIndicator() {
        return this.progressIndicator;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final ui0.a.d getQueuePosition() {
        return this.queuePosition;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatFeedState)) {
            return false;
        }
        ChatFeedState chatFeedState = (ChatFeedState) other;
        return this.chatState == chatFeedState.chatState && this.openedTimestamp == chatFeedState.openedTimestamp && Intrinsics.areEqual(this.attachmentConfiguration, chatFeedState.attachmentConfiguration) && Intrinsics.areEqual(this.progressIndicator, chatFeedState.progressIndicator) && Intrinsics.areEqual(this.queuePosition, chatFeedState.queuePosition) && this.unreadMessageCount == chatFeedState.unreadMessageCount && this.networkIndicatorState == chatFeedState.networkIndicatorState && this.businessHours == chatFeedState.businessHours && Intrinsics.areEqual(this.openToEntryId, chatFeedState.openToEntryId) && Intrinsics.areEqual(this.lastOutboundEntry, chatFeedState.lastOutboundEntry);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getUnreadMessageCount() {
        return this.unreadMessageCount;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final yi0.e.a getNetworkIndicatorState() {
        return this.networkIndicatorState;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getBusinessHours() {
        return this.businessHours;
    }

    public int hashCode() {
        int iHashCode = ((((this.chatState.hashCode() * 31) + Long.hashCode(this.openedTimestamp)) * 31) + this.attachmentConfiguration.hashCode()) * 31;
        ui0.a.d dVar = this.progressIndicator;
        int iHashCode2 = (iHashCode + (dVar == null ? 0 : dVar.hashCode())) * 31;
        ui0.a.d dVar2 = this.queuePosition;
        int iHashCode3 = (((((((iHashCode2 + (dVar2 == null ? 0 : dVar2.hashCode())) * 31) + Integer.hashCode(this.unreadMessageCount)) * 31) + this.networkIndicatorState.hashCode()) * 31) + Boolean.hashCode(this.businessHours)) * 31;
        String str = this.openToEntryId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        ui0.a aVar = this.lastOutboundEntry;
        return iHashCode4 + (aVar != null ? aVar.hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getOpenToEntryId() {
        return this.openToEntryId;
    }

    @NotNull
    public final AttachmentConfiguration j() {
        return this.attachmentConfiguration;
    }

    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public final y.a getChatState() {
        return this.chatState;
    }

    @NotNull
    public String toString() {
        return "ChatFeedState(chatState=" + this.chatState + ", openedTimestamp=" + this.openedTimestamp + ", attachmentConfiguration=" + this.attachmentConfiguration + ", progressIndicator=" + this.progressIndicator + ", queuePosition=" + this.queuePosition + ", unreadMessageCount=" + this.unreadMessageCount + ", networkIndicatorState=" + this.networkIndicatorState + ", businessHours=" + this.businessHours + ", openToEntryId=" + this.openToEntryId + ", lastOutboundEntry=" + this.lastOutboundEntry + ")";
    }
}
