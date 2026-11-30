package rh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.NetworkError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0000*\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/NetworkError;", "Lrh0/l;", "a", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/NetworkError;)Lrh0/l;", "b", "(Lrh0/l;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/NetworkError;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class m {
    @Nullable
    public static final DatabaseNetworkError a(@NotNull NetworkError networkError) {
        Intrinsics.checkNotNullParameter(networkError, "<this>");
        return new DatabaseNetworkError(networkError.getMessage(), Integer.valueOf(networkError.getCode()));
    }

    @Nullable
    public static final NetworkError b(@NotNull DatabaseNetworkError databaseNetworkError) {
        Intrinsics.checkNotNullParameter(databaseNetworkError, "<this>");
        return NetworkError.INSTANCE.fromCode(databaseNetworkError.getErrorMessage(), databaseNetworkError.getErrorCode());
    }
}
