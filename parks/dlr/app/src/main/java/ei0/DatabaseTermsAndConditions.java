package ei0;

import com.salesforce.android.smi.network.data.domain.prechat.PreChatErrorType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: ei0.d, reason: from toString */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0014\b\u0080\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010 \u001a\u0004\b\u0014\u0010!¨\u0006\""}, d2 = {"Lei0/d;", "", "", "isTermsAndConditionsEnabled", "isTermsAndConditionsRequired", "", "label", "isChecked", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "errorType", "<init>", "(ZLjava/lang/Boolean;Ljava/lang/String;ZLcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "d", "()Z", "b", "Ljava/lang/Boolean;", "e", "()Ljava/lang/Boolean;", "c", "Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "()Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseTermsAndConditions {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final boolean isTermsAndConditionsEnabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    private final Boolean isTermsAndConditionsRequired;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    private String label;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final boolean isChecked;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    private final PreChatErrorType errorType;

    public DatabaseTermsAndConditions(boolean z, @Nullable Boolean bool, @Nullable String str, boolean z2, @NotNull PreChatErrorType preChatErrorType) {
        Intrinsics.checkNotNullParameter(preChatErrorType, "errorType");
        this.isTermsAndConditionsEnabled = z;
        this.isTermsAndConditionsRequired = bool;
        this.label = str;
        this.isChecked = z2;
        this.errorType = preChatErrorType;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final PreChatErrorType getErrorType() {
        return this.errorType;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsChecked() {
        return this.isChecked;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsTermsAndConditionsEnabled() {
        return this.isTermsAndConditionsEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final Boolean getIsTermsAndConditionsRequired() {
        return this.isTermsAndConditionsRequired;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseTermsAndConditions)) {
            return false;
        }
        DatabaseTermsAndConditions databaseTermsAndConditions = (DatabaseTermsAndConditions) other;
        return this.isTermsAndConditionsEnabled == databaseTermsAndConditions.isTermsAndConditionsEnabled && Intrinsics.areEqual(this.isTermsAndConditionsRequired, databaseTermsAndConditions.isTermsAndConditionsRequired) && Intrinsics.areEqual(this.label, databaseTermsAndConditions.label) && this.isChecked == databaseTermsAndConditions.isChecked && this.errorType == databaseTermsAndConditions.errorType;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isTermsAndConditionsEnabled) * 31;
        Boolean bool = this.isTermsAndConditionsRequired;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.label;
        return ((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.isChecked)) * 31) + this.errorType.hashCode();
    }

    @NotNull
    public String toString() {
        return "DatabaseTermsAndConditions(isTermsAndConditionsEnabled=" + this.isTermsAndConditionsEnabled + ", isTermsAndConditionsRequired=" + this.isTermsAndConditionsRequired + ", label=" + this.label + ", isChecked=" + this.isChecked + ", errorType=" + this.errorType + ")";
    }
}
