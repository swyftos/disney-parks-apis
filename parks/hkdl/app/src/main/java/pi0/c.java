package pi0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.ChoicesFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/ChoicesFormat$ExperienceTypeFormat;", "", "entryId", "Lpi0/b;", "a", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/ChoicesFormat$ExperienceTypeFormat;Ljava/lang/String;)Lpi0/b;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class c {
    public static final DatabaseExperienceTypeChoices a(ChoicesFormat.ExperienceTypeFormat experienceTypeFormat, String str) {
        Intrinsics.checkNotNullParameter(experienceTypeFormat, "<this>");
        Intrinsics.checkNotNullParameter(str, "entryId");
        return new DatabaseExperienceTypeChoices(str, str, experienceTypeFormat.getMessage(), experienceTypeFormat.getTargetType(), experienceTypeFormat.getTargetProperty(), experienceTypeFormat.getSourceType(), experienceTypeFormat.getSourceProperty(), experienceTypeFormat.getOptionType());
    }
}
