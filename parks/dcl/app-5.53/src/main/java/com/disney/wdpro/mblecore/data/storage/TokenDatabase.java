package com.disney.wdpro.mblecore.data.storage;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TokenDatabase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/mblecore/data/storage/TokenDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "tokenDao", "Lcom/disney/wdpro/mblecore/data/storage/TokenDao;", "Companion", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class TokenDatabase extends RoomDatabase {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DB_NAME = "token_info.db";
    private static TokenDatabase tokenDatabase;

    public abstract TokenDao tokenDao();

    /* JADX INFO: compiled from: TokenDatabase.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/mblecore/data/storage/TokenDatabase$Companion;", "", "<init>", "()V", "DB_NAME", "", "tokenDatabase", "Lcom/disney/wdpro/mblecore/data/storage/TokenDatabase;", "getInstance", "context", "Landroid/content/Context;", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TokenDatabase getInstance(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (TokenDatabase.tokenDatabase == null) {
                TokenDatabase.tokenDatabase = (TokenDatabase) Room.databaseBuilder(context, TokenDatabase.class, TokenDatabase.DB_NAME).fallbackToDestructiveMigration().build();
            }
            TokenDatabase tokenDatabase = TokenDatabase.tokenDatabase;
            Intrinsics.checkNotNull(tokenDatabase);
            return tokenDatabase;
        }
    }
}
