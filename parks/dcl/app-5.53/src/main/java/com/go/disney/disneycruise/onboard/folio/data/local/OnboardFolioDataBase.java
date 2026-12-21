package com.go.disney.disneycruise.onboard.folio.data.local;

import androidx.room.RoomDatabase;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: OnboardFolioDataBase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0013H&¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/data/local/OnboardFolioDataBase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "folioDao", "Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioDao;", "folioContentDao", "Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioContentDao;", "folioConfigDao", "Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioConfigDao;", "folioOrderDao", "Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioOrderDao;", "folioHomeScreenOrderDao", "Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioHomeScreenOrderDao;", "folioPersonDetailDao", "Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioPersonDetailDao;", "folioHomeScreenDataDao", "Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioHomeScreenDataDao;", "folioPaymentListDao", "Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioPaymentListDao;", "Companion", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class OnboardFolioDataBase extends RoomDatabase {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String DATABASE_NAME = "onboard.folio.db";

    public abstract FolioConfigDao folioConfigDao();

    public abstract FolioContentDao folioContentDao();

    public abstract FolioDao folioDao();

    public abstract FolioHomeScreenDataDao folioHomeScreenDataDao();

    public abstract FolioHomeScreenOrderDao folioHomeScreenOrderDao();

    public abstract FolioOrderDao folioOrderDao();

    public abstract FolioPaymentListDao folioPaymentListDao();

    public abstract FolioPersonDetailDao folioPersonDetailDao();

    /* JADX INFO: compiled from: OnboardFolioDataBase.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/data/local/OnboardFolioDataBase$Companion;", "", "<init>", "()V", "DATABASE_NAME", "", "getDATABASE_NAME$annotations", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getDATABASE_NAME$annotations() {
        }

        private Companion() {
        }
    }
}
