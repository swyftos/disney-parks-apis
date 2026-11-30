package rv;

import android.content.Context;
import androidx.room.x;
import com.disney.wdpro.hawkeye.domain.media.mbp.db.HawkeyeTokenListConverter;
import com.disney.wdpro.hawkeye.domain.media.mbp.db.HawkeyeTokensDatabase;
import com.google.gson.Gson;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lrv/d;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/HawkeyeTokenListConverter;", "c", "()Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/HawkeyeTokenListConverter;", "Landroid/content/Context;", "context", "tokenListConverter", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/b;", "b", "(Landroid/content/Context;Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/HawkeyeTokenListConverter;)Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/b;", "Lku/a;", "vasApiClient", "Lpu/m;", "a", "(Lku/a;)Lpu/m;", "Companion", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d {
    public static final int $stable = 0;

    @NotNull
    private static final String TOKENS_DB_NAME = "hawkeye_server_tokens.db";

    @Singleton
    @NotNull
    public final pu.m a(@NotNull ku.a vasApiClient) {
        Intrinsics.checkNotNullParameter(vasApiClient, "vasApiClient");
        return vasApiClient.a();
    }

    @Singleton
    @NotNull
    public final com.disney.wdpro.hawkeye.domain.media.mbp.db.b b(@NotNull Context context, @NotNull HawkeyeTokenListConverter tokenListConverter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tokenListConverter, "tokenListConverter");
        return x.a(context, HawkeyeTokensDatabase.class, TOKENS_DB_NAME).c(tokenListConverter).e().e();
    }

    @Singleton
    @NotNull
    public final HawkeyeTokenListConverter c() {
        return new HawkeyeTokenListConverter(new Gson());
    }
}
