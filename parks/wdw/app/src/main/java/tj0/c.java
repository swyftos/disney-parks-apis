package tj0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.result.FormResult;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012 \b\u0002\u0010\n\u001a\u001a\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\bj\u0002`\t\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\r\u0010\u0010R/\u0010\n\u001a\u001a\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\bj\u0002`\t\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, d2 = {"Ltj0/c;", "", "", "parentEntryId", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormResult$FormResultType;", "resultType", "formTitle", "", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeValue;", "inputValues", "<init>", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormResult$FormResultType;Ljava/lang/String;Ljava/util/List;)V", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "b", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormResult$FormResultType;", "d", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/FormResult$FormResultType;", "Ljava/util/List;", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String parentEntryId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final FormResult.FormResultType resultType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final String formTitle;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private final List<Map<String, Object>> inputValues;

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull String str, @Nullable FormResult.FormResultType formResultType, @Nullable String str2, @Nullable List<? extends Map<String, ? extends Object>> list) {
        Intrinsics.checkNotNullParameter(str, "parentEntryId");
        this.parentEntryId = str;
        this.resultType = formResultType;
        this.formTitle = str2;
        this.inputValues = list;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getFormTitle() {
        return this.formTitle;
    }

    @Nullable
    public final List<Map<String, Object>> b() {
        return this.inputValues;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getParentEntryId() {
        return this.parentEntryId;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final FormResult.FormResultType getResultType() {
        return this.resultType;
    }

    public /* synthetic */ c(String str, FormResult.FormResultType formResultType, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : formResultType, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : list);
    }
}
