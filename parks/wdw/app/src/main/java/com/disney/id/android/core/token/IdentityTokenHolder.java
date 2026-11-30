package com.disney.id.android.core.token;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.logging.LogCategory;
import com.disney.id.android.core.logging.Stumper;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007H\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u000e\u0010\u0004\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007H\u0016J\u0010\u0010\r\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007H\u0016J\u0018\u0010\u000e\u001a\u00020\f2\u000e\u0010\t\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007H\u0016R.\u0010\u0004\u001a\"\u0012\f\u0012\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00070\u0005j\u0010\u0012\f\u0012\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010\t\u001a\"\u0012\f\u0012\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00070\u0005j\u0010\u0012\f\u0012\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/id/android/core/token/IdentityTokenHolder;", "Lcom/disney/id/android/core/token/TokenHolder;", "<init>", "()V", "deviceToken", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/disney/id/android/model/Token;", "Lcom/disney/id/android/model/StreamingToken;", "Landroidx/lifecycle/AtomicReference;", "streamingToken", "getDeviceToken", "setDeviceToken", C4Constants.LogDomain.DEFAULT, "getStreamingToken", "setStreamingToken", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class IdentityTokenHolder implements TokenHolder {

    @NotNull
    private static final String TAG = "IdentityTokenHolder";

    @NotNull
    private final AtomicReference<com.disney.id.android.model.Token> deviceToken = new AtomicReference<>(null);

    @NotNull
    private final AtomicReference<com.disney.id.android.model.Token> streamingToken = new AtomicReference<>(null);
    public static final int $stable = 8;

    @Override // com.disney.id.android.core.token.TokenHolder
    @Nullable
    public com.disney.id.android.model.Token getDeviceToken() {
        com.disney.id.android.model.Token token = this.deviceToken.get();
        if (token != null) {
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Returning Device Token from Memory", LogCategory.TOKEN, null, 8, null);
            return token;
        }
        Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "No Device Token Found", LogCategory.TOKEN, null, 8, null);
        return token;
    }

    @Override // com.disney.id.android.core.token.TokenHolder
    @Nullable
    public com.disney.id.android.model.Token getStreamingToken() {
        com.disney.id.android.model.Token token = this.streamingToken.get();
        if (token != null) {
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Returning Streaming Token from Memory", LogCategory.TOKEN, null, 8, null);
            return token;
        }
        Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "No Streaming Token Found", LogCategory.TOKEN, null, 8, null);
        return token;
    }

    @Override // com.disney.id.android.core.token.TokenHolder
    public void setDeviceToken(@Nullable com.disney.id.android.model.Token deviceToken) {
        if (deviceToken != null) {
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Storing Device Token in Memory", LogCategory.TOKEN, null, 8, null);
        } else {
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Removing Device Token from Memory", LogCategory.TOKEN, null, 8, null);
        }
        this.deviceToken.set(deviceToken);
    }

    @Override // com.disney.id.android.core.token.TokenHolder
    public void setStreamingToken(@Nullable com.disney.id.android.model.Token streamingToken) {
        if (streamingToken != null) {
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Storing Streaming Token in Memory", LogCategory.TOKEN, null, 8, null);
        } else {
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Removing Streaming Token from Memory", LogCategory.TOKEN, null, 8, null);
        }
        this.streamingToken.set(streamingToken);
    }
}
