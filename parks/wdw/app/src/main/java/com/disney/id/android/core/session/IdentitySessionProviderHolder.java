package com.disney.id.android.core.session;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.SessionProvider;
import com.disney.id.android.core.logging.Stumper;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0016R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/id/android/core/session/IdentitySessionProviderHolder;", "Lcom/disney/id/android/core/session/SessionProviderHolder;", "<init>", "()V", "provider", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/disney/id/android/SessionProvider;", "get", "set", C4Constants.LogDomain.DEFAULT, "sessionProvider", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class IdentitySessionProviderHolder implements SessionProviderHolder {

    @NotNull
    private static final String TAG = "SessionProviderHolder";

    @NotNull
    private final AtomicReference<SessionProvider> provider = new AtomicReference<>(null);
    public static final int $stable = 8;

    @Override // com.disney.id.android.core.session.SessionProviderHolder
    @Nullable
    public SessionProvider get() {
        SessionProvider sessionProvider = this.provider.get();
        if (sessionProvider != null) {
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Returning SessionProvider from Memory", null, null, 12, null);
            return sessionProvider;
        }
        Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "No SessionProvider Found", null, null, 12, null);
        return sessionProvider;
    }

    @Override // com.disney.id.android.core.session.SessionProviderHolder
    public void set(@Nullable SessionProvider sessionProvider) {
        if (sessionProvider != null) {
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Storing SessionProvider in Memory", null, null, 12, null);
        } else {
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Removing SessionProvider from Memory", null, null, 12, null);
        }
        this.provider.set(sessionProvider);
    }
}
