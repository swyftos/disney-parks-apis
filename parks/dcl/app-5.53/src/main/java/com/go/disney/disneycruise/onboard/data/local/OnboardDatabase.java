package com.go.disney.disneycruise.onboard.data.local;

import android.app.Application;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.local.VirtualQueueDao;
import com.go.disney.disneycruise.util.DbCipherUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnboardDatabase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/local/OnboardDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "virtualQueueDao", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/local/VirtualQueueDao;", "Companion", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class OnboardDatabase extends RoomDatabase {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DATABASE_NAME = "onboard.db";

    public abstract VirtualQueueDao virtualQueueDao();

    /* JADX INFO: compiled from: OnboardDatabase.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/local/OnboardDatabase$Companion;", "", "<init>", "()V", "DATABASE_NAME", "", "getDATABASE_NAME$annotations", "getDATABASE_NAME", "()Ljava/lang/String;", "newInstance", "Lcom/go/disney/disneycruise/onboard/data/local/OnboardDatabase;", "application", "Landroid/app/Application;", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getDATABASE_NAME$annotations() {
        }

        private Companion() {
        }

        public final String getDATABASE_NAME() {
            return OnboardDatabase.DATABASE_NAME;
        }

        public final OnboardDatabase newInstance(Application application) {
            Intrinsics.checkNotNullParameter(application, "application");
            DbCipherUtils.INSTANCE.fixCorruptDB(application, getDATABASE_NAME());
            return (OnboardDatabase) Room.databaseBuilder(application, OnboardDatabase.class, getDATABASE_NAME()).fallbackToDestructiveMigration().build();
        }
    }
}
