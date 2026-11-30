package xh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lxh0/e;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$ErrorMessageFormat;", "b", "(Lxh0/e;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$ErrorMessageFormat;", "", "entryId", "Lxh0/c;", "a", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$ErrorMessageFormat;Ljava/lang/String;)Lxh0/c;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class d {
    @NotNull
    public static final DatabaseErrorMessage a(@NotNull StaticContentFormat.ErrorMessageFormat errorMessageFormat, @NotNull String str) {
        Intrinsics.checkNotNullParameter(errorMessageFormat, "<this>");
        Intrinsics.checkNotNullParameter(str, "entryId");
        return new DatabaseErrorMessage(str, errorMessageFormat.getTitle(), errorMessageFormat.getErrorDetails().getErrorCode());
    }

    @NotNull
    public static final StaticContentFormat.ErrorMessageFormat b(@NotNull DatabaseErrorMessageWithRelated databaseErrorMessageWithRelated) {
        Intrinsics.checkNotNullParameter(databaseErrorMessageWithRelated, "<this>");
        return new StaticContentFormat.ErrorMessageFormat(databaseErrorMessageWithRelated.getErrorMessage().getTitle(), b.b(databaseErrorMessageWithRelated.a(), databaseErrorMessageWithRelated.getErrorMessage().getErrorCode()));
    }
}
