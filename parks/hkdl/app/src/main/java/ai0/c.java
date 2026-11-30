package ai0;

import ii0.DatabaseAuthorizationToken;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import ui0.AuthorizationLastEventIdUpdate;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b!\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0005H§@¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH§@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lai0/c;", "Lai0/c7;", "Lii0/a;", "<init>", "()V", "", "isAuthenticated", "j", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lui0/a;", "update", "", "k", "(Lui0/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class c extends c7<DatabaseAuthorizationToken> {
    public abstract Object j(boolean z, Continuation<? super DatabaseAuthorizationToken> continuation);

    public abstract Object k(AuthorizationLastEventIdUpdate authorizationLastEventIdUpdate, Continuation<? super Integer> continuation);
}
