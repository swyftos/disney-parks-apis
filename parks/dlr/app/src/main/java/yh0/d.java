package yh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0006\u001a\u00020\u0000*\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$ExperienceTypeFormat;", "", "entryId", "Lyh0/a;", "a", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$ExperienceTypeFormat;Ljava/lang/String;)Lyh0/a;", "b", "(Lyh0/a;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$ExperienceTypeFormat;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class d {
    @NotNull
    public static final DatabaseExperienceType a(@NotNull StaticContentFormat.ExperienceTypeFormat experienceTypeFormat, @NotNull String str) {
        Intrinsics.checkNotNullParameter(experienceTypeFormat, "<this>");
        Intrinsics.checkNotNullParameter(str, "entryId");
        return new DatabaseExperienceType(str, experienceTypeFormat.getMessage(), experienceTypeFormat.getValues());
    }

    @NotNull
    public static final StaticContentFormat.ExperienceTypeFormat b(@NotNull DatabaseExperienceType databaseExperienceType) {
        Intrinsics.checkNotNullParameter(databaseExperienceType, "<this>");
        return new StaticContentFormat.ExperienceTypeFormat(databaseExperienceType.getMessage(), databaseExperienceType.c());
    }
}
