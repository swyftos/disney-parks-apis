package jh0;

import di0.AuthorizationLastEventIdUpdate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rh0.DatabaseAuthorizationToken;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b!\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0005H§@¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH§@¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH§@¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Ljh0/c;", "Ljh0/e7;", "Lrh0/a;", "<init>", "()V", "", "isAuthenticated", "k", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ldi0/a;", "update", "", "l", "(Ldi0/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "j", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class c extends e7<DatabaseAuthorizationToken> {
    @Nullable
    public abstract Object j(@NotNull Continuation<? super Unit> continuation);

    @Nullable
    public abstract Object k(boolean z, @NotNull Continuation<? super DatabaseAuthorizationToken> continuation);

    @Nullable
    public abstract Object l(@NotNull AuthorizationLastEventIdUpdate authorizationLastEventIdUpdate, @NotNull Continuation<? super Integer> continuation);
}
