package com.go.disney.disneycruise.onboard.folio.data.local;

import android.database.Cursor;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomDatabaseKt;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.go.disney.disneycruise.onboard.model.folio.Guest;
import com.go.disney.disneycruise.onboard.model.folio.PersonDetail;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes5.dex */
public final class FolioPersonDetailDao_Impl extends FolioPersonDetailDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<PersonDetail> __insertionAdapterOfPersonDetail;
    private final SharedSQLiteStatement __preparedStmtOfDeletePersonDetails;

    public FolioPersonDetailDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfPersonDetail = new EntityInsertionAdapter<PersonDetail>(__db) { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioPersonDetailDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `PersonDetail` (`balanceAmount`,`loggedInPerson`,`personId`,`sequence`,`guest_firstName`,`guest_lastName`,`guest_personId`) VALUES (?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, PersonDetail personDetail) {
                if (personDetail.getBalanceAmount() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindDouble(1, personDetail.getBalanceAmount().doubleValue());
                }
                Integer numValueOf = personDetail.getLoggedInPerson() == null ? null : Integer.valueOf(personDetail.getLoggedInPerson().booleanValue() ? 1 : 0);
                if (numValueOf == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindLong(2, numValueOf.intValue());
                }
                supportSQLiteStatement.bindLong(3, personDetail.getPersonId());
                supportSQLiteStatement.bindLong(4, personDetail.getSequence());
                Guest guest = personDetail.getGuest();
                if (guest != null) {
                    if (guest.getFirstName() == null) {
                        supportSQLiteStatement.bindNull(5);
                    } else {
                        supportSQLiteStatement.bindString(5, guest.getFirstName());
                    }
                    if (guest.getLastName() == null) {
                        supportSQLiteStatement.bindNull(6);
                    } else {
                        supportSQLiteStatement.bindString(6, guest.getLastName());
                    }
                    if (guest.getPersonId() == null) {
                        supportSQLiteStatement.bindNull(7);
                        return;
                    } else {
                        supportSQLiteStatement.bindLong(7, guest.getPersonId().longValue());
                        return;
                    }
                }
                supportSQLiteStatement.bindNull(5);
                supportSQLiteStatement.bindNull(6);
                supportSQLiteStatement.bindNull(7);
            }
        };
        this.__preparedStmtOfDeletePersonDetails = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioPersonDetailDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM PersonDetail";
            }
        };
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.FolioPersonDetailDao
    public Object insertPersonDetails(final List<PersonDetail> personDetails, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioPersonDetailDao_Impl.3
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                FolioPersonDetailDao_Impl.this.__db.beginTransaction();
                try {
                    FolioPersonDetailDao_Impl.this.__insertionAdapterOfPersonDetail.insert((Iterable) personDetails);
                    FolioPersonDetailDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    FolioPersonDetailDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$setPersonDetails$0(List list, Continuation continuation) {
        return super.setPersonDetails(list, continuation);
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.FolioPersonDetailDao
    public Object setPersonDetails(final List<PersonDetail> personDetails, final Continuation<? super Unit> $completion) {
        return RoomDatabaseKt.withTransaction(this.__db, new Function1() { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioPersonDetailDao_Impl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.lambda$setPersonDetails$0(personDetails, (Continuation) obj);
            }
        }, $completion);
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.FolioPersonDetailDao
    public void deletePersonDetails() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeletePersonDetails.acquire();
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfDeletePersonDetails.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfDeletePersonDetails.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.FolioPersonDetailDao
    public Flow<List<PersonDetail>> getPersonalDetails() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM PersonDetail ORDER BY sequence", 0);
        return CoroutinesRoom.createFlow(this.__db, true, new String[]{"PersonDetail"}, new Callable<List<PersonDetail>>() { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioPersonDetailDao_Impl.4
            @Override // java.util.concurrent.Callable
            public List<PersonDetail> call() throws Exception {
                Guest guest;
                Boolean boolValueOf;
                FolioPersonDetailDao_Impl.this.__db.beginTransaction();
                try {
                    Cursor cursorQuery = DBUtil.query(FolioPersonDetailDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                    try {
                        int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "balanceAmount");
                        int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "loggedInPerson");
                        int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "personId");
                        int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sequence");
                        int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "guest_firstName");
                        int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "guest_lastName");
                        int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "guest_personId");
                        ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                        while (cursorQuery.moveToNext()) {
                            if (cursorQuery.isNull(columnIndexOrThrow5) && cursorQuery.isNull(columnIndexOrThrow6) && cursorQuery.isNull(columnIndexOrThrow7)) {
                                guest = null;
                            } else {
                                guest = new Guest(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5), cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6), cursorQuery.isNull(columnIndexOrThrow7) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow7)));
                            }
                            PersonDetail personDetail = new PersonDetail();
                            personDetail.setBalanceAmount(cursorQuery.isNull(columnIndexOrThrow) ? null : Double.valueOf(cursorQuery.getDouble(columnIndexOrThrow)));
                            Integer numValueOf = cursorQuery.isNull(columnIndexOrThrow2) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow2));
                            if (numValueOf == null) {
                                boolValueOf = null;
                            } else {
                                boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                            }
                            personDetail.setLoggedInPerson(boolValueOf);
                            personDetail.setPersonId(cursorQuery.getLong(columnIndexOrThrow3));
                            personDetail.setSequence(cursorQuery.getInt(columnIndexOrThrow4));
                            personDetail.setGuest(guest);
                            arrayList.add(personDetail);
                        }
                        FolioPersonDetailDao_Impl.this.__db.setTransactionSuccessful();
                        cursorQuery.close();
                        FolioPersonDetailDao_Impl.this.__db.endTransaction();
                        return arrayList;
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    FolioPersonDetailDao_Impl.this.__db.endTransaction();
                    throw th2;
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
