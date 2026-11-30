package tj0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.result.FormResult;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.value.ExperienceTypeFormResponse;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.FormResponseFormat;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormResponseFormat;", "", "parentEntryId", "Ltj0/c;", "a", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormResponseFormat;Ljava/lang/String;)Ltj0/c;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class d {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final c a(@NotNull FormResponseFormat formResponseFormat, @NotNull String str) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(formResponseFormat, "<this>");
        Intrinsics.checkNotNullParameter(str, "parentEntryId");
        if (formResponseFormat instanceof FormResponseFormat.InputsFormResponseFormat) {
            return new c(str, FormResult.FormResultType.FormInputsResponse, ((FormResponseFormat.InputsFormResponseFormat) formResponseFormat).getFormTitle().getTitle(), null, 8, null);
        }
        if (!(formResponseFormat instanceof FormResponseFormat.ExperienceTypeResponseFormat)) {
            if (formResponseFormat instanceof FormResponseFormat.ResultFormResponseFormat) {
                return new c(str, null, null, null, 14, null);
            }
            throw new NoWhenBranchMatchedException();
        }
        ExperienceTypeFormResponse experienceTypeResponse = ((FormResponseFormat.ExperienceTypeResponseFormat) formResponseFormat).getExperienceTypeResponse();
        if (experienceTypeResponse instanceof ExperienceTypeFormResponse.ExperienceTypeFormResponseValues) {
            return new c(str, null, null, ((ExperienceTypeFormResponse.ExperienceTypeFormResponseValues) experienceTypeResponse).getInputValues(), 6, null);
        }
        throw new NoWhenBranchMatchedException();
    }
}
