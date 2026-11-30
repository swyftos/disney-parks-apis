package yh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.experienceType.ExperienceTypeChoicesResponse;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.ChoicesResponseFormat;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/ChoicesResponseFormat$ExperienceTypeFormat;", "", "entryId", "Lyh0/e;", "a", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/ChoicesResponseFormat$ExperienceTypeFormat;Ljava/lang/String;)Lyh0/e;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class f {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final DatabaseExperienceTypeResponse a(@NotNull ChoicesResponseFormat.ExperienceTypeFormat experienceTypeFormat, @NotNull String str) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(experienceTypeFormat, "<this>");
        Intrinsics.checkNotNullParameter(str, "entryId");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        ExperienceTypeChoicesResponse.ExperienceTypeResponseType responseType = experienceTypeFormat.getExperienceTypeResponse().getResponseType();
        ExperienceTypeChoicesResponse experienceTypeResponse = experienceTypeFormat.getExperienceTypeResponse();
        if (experienceTypeResponse instanceof ExperienceTypeChoicesResponse.ExperienceTypeChoicesResponseSelection) {
            return new DatabaseExperienceTypeResponse(string, str, responseType, ((ExperienceTypeChoicesResponse.ExperienceTypeChoicesResponseSelection) experienceTypeResponse).getSelectedValues());
        }
        throw new NoWhenBranchMatchedException();
    }
}
