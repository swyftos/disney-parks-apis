package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.services.di.MAHeaderProvider;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0010H\u0016J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006HÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0019\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/di/OrionVASHeaderProvider;", "Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;", "clientId", "", "clientVersion", "guestSwidProvider", "Lkotlin/Function0;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getClientId", "()Ljava/lang/String;", "getClientVersion", "getGuestSwidProvider", "()Lkotlin/jvm/functions/Function0;", "_conversationId", "getMAHeaderMap", "", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionVASHeaderProvider implements MAHeaderProvider {
    public static final int $stable = 0;

    @NotNull
    private static final String CLIENT_ID_HEADER = "x-client-id";

    @NotNull
    private static final String CLIENT_VERSION_HEADER = "x-client-version";

    @NotNull
    private static final String CONVERSATION_ID_HEADER = "x-conversation-id";

    @NotNull
    private static final String CORRELATION_ID_HEADER = "x-correlation-id";

    @NotNull
    private static final String USER_ID_HEADER = "x-user-id";

    @NotNull
    private final String _conversationId;

    @NotNull
    private final String clientId;

    @NotNull
    private final String clientVersion;

    @NotNull
    private final Function0<String> guestSwidProvider;

    public OrionVASHeaderProvider(@NotNull String str, @NotNull String str2, @NotNull Function0<String> function0) {
        Intrinsics.checkNotNullParameter(str, "clientId");
        Intrinsics.checkNotNullParameter(str2, "clientVersion");
        Intrinsics.checkNotNullParameter(function0, "guestSwidProvider");
        this.clientId = str;
        this.clientVersion = str2;
        this.guestSwidProvider = function0;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this._conversationId = string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionVASHeaderProvider copy$default(OrionVASHeaderProvider orionVASHeaderProvider, String str, String str2, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionVASHeaderProvider.clientId;
        }
        if ((i & 2) != 0) {
            str2 = orionVASHeaderProvider.clientVersion;
        }
        if ((i & 4) != 0) {
            function0 = orionVASHeaderProvider.guestSwidProvider;
        }
        return orionVASHeaderProvider.copy(str, str2, function0);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getClientVersion() {
        return this.clientVersion;
    }

    @NotNull
    public final Function0<String> component3() {
        return this.guestSwidProvider;
    }

    @NotNull
    public final OrionVASHeaderProvider copy(@NotNull String clientId, @NotNull String clientVersion, @NotNull Function0<String> guestSwidProvider) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(clientVersion, "clientVersion");
        Intrinsics.checkNotNullParameter(guestSwidProvider, "guestSwidProvider");
        return new OrionVASHeaderProvider(clientId, clientVersion, guestSwidProvider);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionVASHeaderProvider)) {
            return false;
        }
        OrionVASHeaderProvider orionVASHeaderProvider = (OrionVASHeaderProvider) other;
        return Intrinsics.areEqual(this.clientId, orionVASHeaderProvider.clientId) && Intrinsics.areEqual(this.clientVersion, orionVASHeaderProvider.clientVersion) && Intrinsics.areEqual(this.guestSwidProvider, orionVASHeaderProvider.guestSwidProvider);
    }

    @NotNull
    public final String getClientId() {
        return this.clientId;
    }

    @NotNull
    public final String getClientVersion() {
        return this.clientVersion;
    }

    @NotNull
    public final Function0<String> getGuestSwidProvider() {
        return this.guestSwidProvider;
    }

    @Override // com.disney.wdpro.ma.services.di.MAHeaderProvider
    @NotNull
    public Map<String, String> getMAHeaderMap() {
        String str = (String) this.guestSwidProvider.invoke();
        if (str == null) {
            str = "";
        }
        return MapsKt.mapOf(new Pair[]{TuplesKt.to(USER_ID_HEADER, str), TuplesKt.to(CLIENT_ID_HEADER, this.clientId), TuplesKt.to(CLIENT_VERSION_HEADER, this.clientVersion), TuplesKt.to(CONVERSATION_ID_HEADER, this._conversationId), TuplesKt.to(CORRELATION_ID_HEADER, UUID.randomUUID().toString())});
    }

    public int hashCode() {
        return (((this.clientId.hashCode() * 31) + this.clientVersion.hashCode()) * 31) + this.guestSwidProvider.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionVASHeaderProvider(clientId=" + this.clientId + ", clientVersion=" + this.clientVersion + ", guestSwidProvider=" + this.guestSwidProvider + ")";
    }
}
