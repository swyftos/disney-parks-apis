package jh0;

import com.salesforce.android.smi.network.data.domain.auth.Auth;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rh0.DatabaseNotificationToken;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b!\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\tH§@¢\u0006\u0004\b\u0010\u0010\u0006¨\u0006\u0011"}, d2 = {"Ljh0/l5;", "Ljh0/e7;", "Lrh0/n;", "<init>", "()V", "k", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lki0/e;", "status", "", "m", "(Lki0/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", Auth.CAPABILITIES_KEY, "l", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class l5 extends e7<DatabaseNotificationToken> {
    @Nullable
    public abstract Object j(@NotNull Continuation<? super Integer> continuation);

    @Nullable
    public abstract Object k(@NotNull Continuation<? super DatabaseNotificationToken> continuation);

    @Nullable
    public abstract Object l(@NotNull String str, @NotNull Continuation<? super Integer> continuation);

    @Nullable
    public abstract Object m(@NotNull ki0.e eVar, @NotNull Continuation<? super Integer> continuation);
}
