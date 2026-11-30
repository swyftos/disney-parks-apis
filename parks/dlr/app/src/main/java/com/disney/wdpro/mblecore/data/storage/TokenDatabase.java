package com.disney.wdpro.mblecore.data.storage;

import android.content.Context;
import androidx.room.f0;
import androidx.room.x;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mblecore/data/storage/TokenDatabase;", "Landroidx/room/f0;", "<init>", "()V", "Lcom/disney/wdpro/mblecore/data/storage/TokenDao;", "tokenDao", "()Lcom/disney/wdpro/mblecore/data/storage/TokenDao;", "Companion", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class TokenDatabase extends f0 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String DB_NAME = "token_info.db";

    @Nullable
    private static TokenDatabase tokenDatabase;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/mblecore/data/storage/TokenDatabase$Companion;", "", "<init>", "()V", "DB_NAME", "", "tokenDatabase", "Lcom/disney/wdpro/mblecore/data/storage/TokenDatabase;", "getInstance", "context", "Landroid/content/Context;", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TokenDatabase getInstance(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (TokenDatabase.tokenDatabase == null) {
                TokenDatabase.tokenDatabase = (TokenDatabase) x.a(context, TokenDatabase.class, TokenDatabase.DB_NAME).f().e();
            }
            TokenDatabase tokenDatabase = TokenDatabase.tokenDatabase;
            Intrinsics.checkNotNull(tokenDatabase);
            return tokenDatabase;
        }

        private Companion() {
        }
    }

    @NotNull
    public abstract TokenDao tokenDao();
}
