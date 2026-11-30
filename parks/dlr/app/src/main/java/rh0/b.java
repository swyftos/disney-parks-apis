package rh0;

import com.salesforce.android.smi.network.data.domain.auth.Auth;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0000*\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/auth/Auth;", "Lrh0/a;", "a", "(Lcom/salesforce/android/smi/network/data/domain/auth/Auth;)Lrh0/a;", "b", "(Lrh0/a;)Lcom/salesforce/android/smi/network/data/domain/auth/Auth;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class b {
    @NotNull
    public static final DatabaseAuthorizationToken a(@NotNull Auth auth) {
        Intrinsics.checkNotNullParameter(auth, "<this>");
        return new DatabaseAuthorizationToken(auth.getRawJwt(), auth.getRefreshToken(), auth.getLastEventId(), auth.isAuthenticated());
    }

    @NotNull
    public static final Auth b(@NotNull DatabaseAuthorizationToken databaseAuthorizationToken) {
        Intrinsics.checkNotNullParameter(databaseAuthorizationToken, "<this>");
        return Auth.Companion.parseJwt$default(Auth.INSTANCE, databaseAuthorizationToken.getJwt(), databaseAuthorizationToken.getRefreshToken(), databaseAuthorizationToken.getLastEventId(), databaseAuthorizationToken.getIsAuthenticated(), false, 16, null);
    }
}
