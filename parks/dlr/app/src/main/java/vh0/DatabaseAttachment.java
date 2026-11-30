package vh0;

import bi0.DatabaseAttachmentUploadResult;
import com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.messageUpdated.AttachmentUploadResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: vh0.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001c\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001d\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0018\u0010 R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u0010¨\u0006!"}, d2 = {"Lvh0/a;", "", "", "id", "name", "mimeType", ItineraryHybridActivity.URL_PARAM, "Lbi0/a;", "attachmentUploadResult", "parentEntryId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbi0/a;Ljava/lang/String;)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult;", "g", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "d", "c", "f", "e", "Lbi0/a;", "()Lbi0/a;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseAttachment {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final String mimeType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    private final String url;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    private final DatabaseAttachmentUploadResult attachmentUploadResult;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    private final String parentEntryId;

    public DatabaseAttachment(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable DatabaseAttachmentUploadResult databaseAttachmentUploadResult, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "name");
        Intrinsics.checkNotNullParameter(str3, "mimeType");
        Intrinsics.checkNotNullParameter(str5, "parentEntryId");
        this.id = str;
        this.name = str2;
        this.mimeType = str3;
        this.url = str4;
        this.attachmentUploadResult = databaseAttachmentUploadResult;
        this.parentEntryId = str5;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final DatabaseAttachmentUploadResult getAttachmentUploadResult() {
        return this.attachmentUploadResult;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getParentEntryId() {
        return this.parentEntryId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseAttachment)) {
            return false;
        }
        DatabaseAttachment databaseAttachment = (DatabaseAttachment) other;
        return Intrinsics.areEqual(this.id, databaseAttachment.id) && Intrinsics.areEqual(this.name, databaseAttachment.name) && Intrinsics.areEqual(this.mimeType, databaseAttachment.mimeType) && Intrinsics.areEqual(this.url, databaseAttachment.url) && Intrinsics.areEqual(this.attachmentUploadResult, databaseAttachment.attachmentUploadResult) && Intrinsics.areEqual(this.parentEntryId, databaseAttachment.parentEntryId);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    public final AttachmentUploadResult g() {
        DatabaseAttachmentUploadResult databaseAttachmentUploadResult = this.attachmentUploadResult;
        if (databaseAttachmentUploadResult != null) {
            return DatabaseAttachmentUploadResult.INSTANCE.a(databaseAttachmentUploadResult);
        }
        return null;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.mimeType.hashCode()) * 31;
        String str = this.url;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        DatabaseAttachmentUploadResult databaseAttachmentUploadResult = this.attachmentUploadResult;
        return ((iHashCode2 + (databaseAttachmentUploadResult != null ? databaseAttachmentUploadResult.hashCode() : 0)) * 31) + this.parentEntryId.hashCode();
    }

    @NotNull
    public String toString() {
        return "DatabaseAttachment(id=" + this.id + ", name=" + this.name + ", mimeType=" + this.mimeType + ", url=" + this.url + ", attachmentUploadResult=" + this.attachmentUploadResult + ", parentEntryId=" + this.parentEntryId + ")";
    }
}
