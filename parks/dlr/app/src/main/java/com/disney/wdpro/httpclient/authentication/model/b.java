package com.disney.wdpro.httpclient.authentication.model;

import com.disney.wdpro.dine.util.DineCrashHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0010\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/b;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "id", "Ljava/lang/String;", "b", "()Ljava/lang/String;", DineCrashHelper.DINE_APP_CLIENT_ID, "a", "isInformationRequired", "Z", "c", "()Z", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b {

    @NotNull
    private final String clientId;

    @NotNull
    private final String id;
    private final boolean isInformationRequired;

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsInformationRequired() {
        return this.isInformationRequired;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        String str = this.id;
        b bVar = other instanceof b ? (b) other : null;
        return Intrinsics.areEqual(str, bVar != null ? bVar.id : null);
    }

    public int hashCode() {
        return this.id.hashCode();
    }
}
