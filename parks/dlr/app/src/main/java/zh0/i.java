package zh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.InputSection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\b\u0001\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b\r\u0010\u0019¨\u0006\u001a"}, d2 = {"Lzh0/i;", "", "", "parentEntryId", "nextSectionInputId", "", "submitForm", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection$SectionType;", "sectionType", "", "id", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection$SectionType;J)V", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "b", "Ljava/lang/Boolean;", "e", "()Ljava/lang/Boolean;", "d", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection$SectionType;", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection$SectionType;", "J", "()J", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String parentEntryId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final String nextSectionInputId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final Boolean submitForm;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final InputSection.SectionType sectionType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final long id;

    public i(@NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull InputSection.SectionType sectionType, long j) {
        Intrinsics.checkNotNullParameter(str, "parentEntryId");
        Intrinsics.checkNotNullParameter(sectionType, "sectionType");
        this.parentEntryId = str;
        this.nextSectionInputId = str2;
        this.submitForm = bool;
        this.sectionType = sectionType;
        this.id = j;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getNextSectionInputId() {
        return this.nextSectionInputId;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getParentEntryId() {
        return this.parentEntryId;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final InputSection.SectionType getSectionType() {
        return this.sectionType;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final Boolean getSubmitForm() {
        return this.submitForm;
    }

    public /* synthetic */ i(String str, String str2, Boolean bool, InputSection.SectionType sectionType, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, bool, (i & 8) != 0 ? InputSection.SectionType.SingleInputSection : sectionType, (i & 16) != 0 ? 0L : j);
    }
}
