package ih0;

import com.salesforce.android.smi.network.data.domain.prechat.PreChatErrorType;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lih0/e;", "", "<init>", "()V", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "status", "", "a", "(Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;)Ljava/lang/String;", "value", "b", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e {

    @NotNull
    public static final e a = new e();

    private e() {
    }

    @JvmStatic
    @NotNull
    public static final String a(@NotNull PreChatErrorType status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return status.name();
    }

    @JvmStatic
    @NotNull
    public static final PreChatErrorType b(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return PreChatErrorType.valueOf(value);
    }
}
