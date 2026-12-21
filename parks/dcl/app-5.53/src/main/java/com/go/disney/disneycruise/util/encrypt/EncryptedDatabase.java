package com.go.disney.disneycruise.util.encrypt;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: EncryptedDatabaseFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/util/encrypt/EncryptedDatabase;", "", "<init>", "()V", "ChatDatabase", "OnBoardFolioDatabase", "MoreScreenDatabase", "ReservationsDatabase", "Lcom/go/disney/disneycruise/util/encrypt/EncryptedDatabase$ChatDatabase;", "Lcom/go/disney/disneycruise/util/encrypt/EncryptedDatabase$MoreScreenDatabase;", "Lcom/go/disney/disneycruise/util/encrypt/EncryptedDatabase$OnBoardFolioDatabase;", "Lcom/go/disney/disneycruise/util/encrypt/EncryptedDatabase$ReservationsDatabase;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class EncryptedDatabase {
    public /* synthetic */ EncryptedDatabase(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: EncryptedDatabaseFactory.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/util/encrypt/EncryptedDatabase$ChatDatabase;", "Lcom/go/disney/disneycruise/util/encrypt/EncryptedDatabase;", "<init>", "()V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class ChatDatabase extends EncryptedDatabase {
        public static final ChatDatabase INSTANCE = new ChatDatabase();

        private ChatDatabase() {
            super(null);
        }
    }

    private EncryptedDatabase() {
    }

    /* JADX INFO: compiled from: EncryptedDatabaseFactory.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/util/encrypt/EncryptedDatabase$OnBoardFolioDatabase;", "Lcom/go/disney/disneycruise/util/encrypt/EncryptedDatabase;", "<init>", "()V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class OnBoardFolioDatabase extends EncryptedDatabase {
        public static final OnBoardFolioDatabase INSTANCE = new OnBoardFolioDatabase();

        private OnBoardFolioDatabase() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: EncryptedDatabaseFactory.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/util/encrypt/EncryptedDatabase$MoreScreenDatabase;", "Lcom/go/disney/disneycruise/util/encrypt/EncryptedDatabase;", "<init>", "()V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class MoreScreenDatabase extends EncryptedDatabase {
        public static final MoreScreenDatabase INSTANCE = new MoreScreenDatabase();

        private MoreScreenDatabase() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: EncryptedDatabaseFactory.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/util/encrypt/EncryptedDatabase$ReservationsDatabase;", "Lcom/go/disney/disneycruise/util/encrypt/EncryptedDatabase;", "<init>", "()V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class ReservationsDatabase extends EncryptedDatabase {
        public static final ReservationsDatabase INSTANCE = new ReservationsDatabase();

        private ReservationsDatabase() {
            super(null);
        }
    }
}
