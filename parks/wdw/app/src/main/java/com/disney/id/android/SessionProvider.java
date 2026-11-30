package com.disney.id.android;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.model.FeatureFlagsChangedArgs;
import com.disney.id.android.model.SIResult;
import com.disney.id.android.model.SessionChangedArgs;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.i;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J&\u0010\u0006\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u00050\u0002H¦@¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\t\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003j\u0002`\b0\u0002H¦@¢\u0006\u0004\b\t\u0010\u0007J\u001e\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0018\u00010\u0001j\u0004\u0018\u0001`\n0\u0002H¦@¢\u0006\u0004\b\u000b\u0010\u0007J<\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00022\u000e\u0010\f\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\n2\b\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH¦@¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0018\u00010\u0001j\u0004\u0018\u0001`\n0\u0002H¦@¢\u0006\u0004\b\u0013\u0010\u0007J*\u0010\u0015\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u00140\u0002H¦@¢\u0006\u0004\b\u0015\u0010\u0007J.\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u00022\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003j\u0002`\u0014H¦@¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001c¨\u0006!"}, d2 = {"Lcom/disney/id/android/SessionProvider;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/model/SIResult;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/AdditionalHeaders;", "getAdditionalHeaders", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/SharedAttributes;", "getAttributes", "Lcom/disney/id/android/Session;", "getSession", "session", "accessToken", C4Constants.LogDomain.DEFAULT, "fetchFeatureFlags", C4Constants.LogDomain.DEFAULT, "setSession", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshSession", "Lcom/disney/id/android/FeatureFlags;", "getFeatureFlags", "featureFlags", "setFeatureFlags", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lpo0/i;", "Lcom/disney/id/android/model/FeatureFlagsChangedArgs;", "getFeatureFlagsChanged", "()Lpo0/i;", "featureFlagsChanged", "Lcom/disney/id/android/model/SessionChangedArgs;", "getSessionChanged", "sessionChanged", "IdentityStreamingInterface"}, k = 1, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface SessionProvider {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DefaultImpls {
        public static /* synthetic */ Object setSession$default(SessionProvider sessionProvider, Object obj, String str, Boolean bool, Continuation continuation, int i, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSession");
            }
            if ((i & 4) != 0) {
                bool = Boolean.TRUE;
            }
            return sessionProvider.setSession(obj, str, bool, continuation);
        }
    }

    @Nullable
    Object getAdditionalHeaders(@NotNull Continuation<? super SIResult<? extends Map<String, String>>> continuation);

    @Nullable
    Object getAttributes(@NotNull Continuation<? super SIResult<? extends Map<String, ? extends Object>>> continuation);

    @Nullable
    Object getFeatureFlags(@NotNull Continuation<? super SIResult<? extends Map<String, ? extends Object>>> continuation);

    @NotNull
    i<FeatureFlagsChangedArgs> getFeatureFlagsChanged();

    @Nullable
    Object getSession(@NotNull Continuation<? super SIResult<? extends Object>> continuation);

    @NotNull
    i<SessionChangedArgs> getSessionChanged();

    @Nullable
    Object refreshSession(@NotNull Continuation<? super SIResult<? extends Object>> continuation);

    @Nullable
    Object setFeatureFlags(@NotNull Map<String, ? extends Object> map, @NotNull Continuation<? super SIResult<Unit>> continuation);

    @Nullable
    Object setSession(@Nullable Object obj, @Nullable String str, @Nullable Boolean bool, @NotNull Continuation<? super SIResult<Unit>> continuation);
}
