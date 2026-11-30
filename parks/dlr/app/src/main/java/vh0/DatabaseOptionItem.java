package vh0;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: vh0.i, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0081\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u001c\b\u0002\u0010\f\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u000b\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001b\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0013R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u0019\u001a\u0004\b\u001c\u0010\u0011R+\u0010\f\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001b\u0010#\u001a\u0004\b\u0018\u0010$R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b \u0010\u0011¨\u0006%"}, d2 = {"Lvh0/i;", "", "", "optionId", "title", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat$FormatType;", EADetailsManagerImpl.TYPE, "", "sortId", "optionValue", "", "", "experienceTypeValue", "parentId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat$FormatType;ILjava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "f", "c", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat$FormatType;", "g", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat$FormatType;", "d", "I", "e", "Ljava/util/List;", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseOptionItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String optionId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    private final String title;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final MessageFormat.FormatType type;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final int sortId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    private final String optionValue;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    private final List<Map<String, Object>> experienceTypeValue;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    private final String parentId;

    /* JADX WARN: Multi-variable type inference failed */
    public DatabaseOptionItem(@NotNull String str, @Nullable String str2, @NotNull MessageFormat.FormatType formatType, int i, @Nullable String str3, @Nullable List<? extends Map<String, ? extends Object>> list, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "optionId");
        Intrinsics.checkNotNullParameter(formatType, EADetailsManagerImpl.TYPE);
        Intrinsics.checkNotNullParameter(str4, "parentId");
        this.optionId = str;
        this.title = str2;
        this.type = formatType;
        this.sortId = i;
        this.optionValue = str3;
        this.experienceTypeValue = list;
        this.parentId = str4;
    }

    @Nullable
    public final List<Map<String, Object>> a() {
        return this.experienceTypeValue;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getOptionId() {
        return this.optionId;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getOptionValue() {
        return this.optionValue;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getParentId() {
        return this.parentId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getSortId() {
        return this.sortId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseOptionItem)) {
            return false;
        }
        DatabaseOptionItem databaseOptionItem = (DatabaseOptionItem) other;
        return Intrinsics.areEqual(this.optionId, databaseOptionItem.optionId) && Intrinsics.areEqual(this.title, databaseOptionItem.title) && Intrinsics.areEqual(this.type, databaseOptionItem.type) && this.sortId == databaseOptionItem.sortId && Intrinsics.areEqual(this.optionValue, databaseOptionItem.optionValue) && Intrinsics.areEqual(this.experienceTypeValue, databaseOptionItem.experienceTypeValue) && Intrinsics.areEqual(this.parentId, databaseOptionItem.parentId);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final MessageFormat.FormatType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.optionId.hashCode() * 31;
        String str = this.title;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.type.hashCode()) * 31) + Integer.hashCode(this.sortId)) * 31;
        String str2 = this.optionValue;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Map<String, Object>> list = this.experienceTypeValue;
        return ((iHashCode3 + (list != null ? list.hashCode() : 0)) * 31) + this.parentId.hashCode();
    }

    @NotNull
    public String toString() {
        return "DatabaseOptionItem(optionId=" + this.optionId + ", title=" + this.title + ", type=" + this.type + ", sortId=" + this.sortId + ", optionValue=" + this.optionValue + ", experienceTypeValue=" + this.experienceTypeValue + ", parentId=" + this.parentId + ")";
    }
}
