package ei0;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatErrorType;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatFieldType;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatLabels;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: ei0.a, reason: from toString */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b'\b\u0081\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\n\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b%\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b*\u0010\u0019R\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001e\u001a\u0004\b.\u0010\u0017\"\u0004\b/\u00100R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u00101\u001a\u0004\b#\u00102\"\u0004\b3\u00104R\u001a\u0010\u0010\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010+\u001a\u0004\b5\u0010-R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b.\u00106\u001a\u0004\b \u00107R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b5\u0010\u001e\u001a\u0004\b\u001d\u0010\u0017¨\u00068"}, d2 = {"Lei0/a;", "", "", "name", "", "order", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatLabels;", "labels", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatFieldType;", EADetailsManagerImpl.TYPE, "", "required", "maxLength", "userInput", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "errorType", "isHidden", "Ljava/util/UUID;", "conversationId", "choiceListId", "<init>", "(Ljava/lang/String;ILcom/salesforce/android/smi/network/data/domain/prechat/PreChatLabels;Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatFieldType;ZILjava/lang/String;Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;ZLjava/util/UUID;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "f", "b", "I", "g", "c", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatLabels;", "d", "()Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatLabels;", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatFieldType;", "i", "()Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatFieldType;", "e", "Z", "h", "()Z", "j", "setUserInput", "(Ljava/lang/String;)V", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "()Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "setErrorType", "(Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;)V", "k", "Ljava/util/UUID;", "()Ljava/util/UUID;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabasePreChatField {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final int order;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final PreChatLabels labels;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    private final PreChatFieldType type;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final boolean required;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final int maxLength;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    private String userInput;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    private PreChatErrorType errorType;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final boolean isHidden;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    private final UUID conversationId;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    @Nullable
    private final String choiceListId;

    public DatabasePreChatField(@NotNull String str, int i, @NotNull PreChatLabels preChatLabels, @NotNull PreChatFieldType preChatFieldType, boolean z, int i2, @NotNull String str2, @NotNull PreChatErrorType preChatErrorType, boolean z2, @NotNull UUID uuid, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(preChatLabels, "labels");
        Intrinsics.checkNotNullParameter(preChatFieldType, EADetailsManagerImpl.TYPE);
        Intrinsics.checkNotNullParameter(str2, "userInput");
        Intrinsics.checkNotNullParameter(preChatErrorType, "errorType");
        Intrinsics.checkNotNullParameter(uuid, "conversationId");
        this.name = str;
        this.order = i;
        this.labels = preChatLabels;
        this.type = preChatFieldType;
        this.required = z;
        this.maxLength = i2;
        this.userInput = str2;
        this.errorType = preChatErrorType;
        this.isHidden = z2;
        this.conversationId = uuid;
        this.choiceListId = str3;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getChoiceListId() {
        return this.choiceListId;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final UUID getConversationId() {
        return this.conversationId;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final PreChatErrorType getErrorType() {
        return this.errorType;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final PreChatLabels getLabels() {
        return this.labels;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getMaxLength() {
        return this.maxLength;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabasePreChatField)) {
            return false;
        }
        DatabasePreChatField databasePreChatField = (DatabasePreChatField) other;
        return Intrinsics.areEqual(this.name, databasePreChatField.name) && this.order == databasePreChatField.order && Intrinsics.areEqual(this.labels, databasePreChatField.labels) && this.type == databasePreChatField.type && this.required == databasePreChatField.required && this.maxLength == databasePreChatField.maxLength && Intrinsics.areEqual(this.userInput, databasePreChatField.userInput) && this.errorType == databasePreChatField.errorType && this.isHidden == databasePreChatField.isHidden && Intrinsics.areEqual(this.conversationId, databasePreChatField.conversationId) && Intrinsics.areEqual(this.choiceListId, databasePreChatField.choiceListId);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getRequired() {
        return this.required;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((this.name.hashCode() * 31) + Integer.hashCode(this.order)) * 31) + this.labels.hashCode()) * 31) + this.type.hashCode()) * 31) + Boolean.hashCode(this.required)) * 31) + Integer.hashCode(this.maxLength)) * 31) + this.userInput.hashCode()) * 31) + this.errorType.hashCode()) * 31) + Boolean.hashCode(this.isHidden)) * 31) + this.conversationId.hashCode()) * 31;
        String str = this.choiceListId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final PreChatFieldType getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getUserInput() {
        return this.userInput;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getIsHidden() {
        return this.isHidden;
    }

    @NotNull
    public String toString() {
        return "DatabasePreChatField(name=" + this.name + ", order=" + this.order + ", labels=" + this.labels + ", type=" + this.type + ", required=" + this.required + ", maxLength=" + this.maxLength + ", userInput=" + this.userInput + ", errorType=" + this.errorType + ", isHidden=" + this.isHidden + ", conversationId=" + this.conversationId + ", choiceListId=" + this.choiceListId + ")";
    }
}
