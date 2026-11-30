package com.go.disney.disneycruise.chat.data.database.dao;

import android.database.Cursor;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.go.disney.disneycruise.chat.data.database.entities.Contact;
import com.go.disney.disneycruise.chat.model.ChatContact;
import com.go.disney.disneycruise.chat.model.ChatGroupContactDetails;
import com.go.disney.disneycruise.chat.model.ConversationContactState;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public final class ContactDao_Impl implements ContactDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<Contact> __deletionAdapterOfContact;
    private final EntityInsertionAdapter<Contact> __insertionAdapterOfContact;
    private final EntityInsertionAdapter<Contact> __insertionAdapterOfContact_1;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final SharedSQLiteStatement __preparedStmtOfUpdateContactBlocked;
    private final SharedSQLiteStatement __preparedStmtOfUpdateContactNickname;
    private final SharedSQLiteStatement __preparedStmtOfUpdateContactPin;
    private final SharedSQLiteStatement __preparedStmtOfUpdateContactRosterStatus;
    private final SharedSQLiteStatement __preparedStmtOfUpdateContactStatus;
    private final EntityDeletionOrUpdateAdapter<Contact> __updateAdapterOfContact;

    public ContactDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfContact = new EntityInsertionAdapter<Contact>(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ContactDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR ABORT INTO `Contact` (`contact_id`,`contact_nickname`,`contact_jid`,`contact_presence`,`contact_type`,`contact_status`,`contact_blocked`,`contact_stateroom`,`contact_guest_id`,`contact_coppa_restricted`,`contact_nickname_overridden`,`pin`,`contact_added_to_roster`,`contact_hierarchy_order`,`contact_workgroup_id`,`contact_nickname_update_date`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, Contact contact) {
                supportSQLiteStatement.bindString(1, contact.getId());
                if (contact.getNickname() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, contact.getNickname());
                }
                if (contact.getUserName() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, contact.getUserName());
                }
                if (contact.getPresence() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, contact.getPresence());
                }
                if (contact.getType() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, contact.getType());
                }
                if (contact.getStatus() == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, contact.getStatus());
                }
                supportSQLiteStatement.bindLong(7, contact.isBlock() ? 1L : 0L);
                supportSQLiteStatement.bindLong(8, contact.getStateroom());
                supportSQLiteStatement.bindLong(9, contact.getGuestId());
                supportSQLiteStatement.bindLong(10, contact.isCoppaRestricted() ? 1L : 0L);
                supportSQLiteStatement.bindLong(11, contact.isNicknameOverridden() ? 1L : 0L);
                if (contact.getPin() == null) {
                    supportSQLiteStatement.bindNull(12);
                } else {
                    supportSQLiteStatement.bindLong(12, contact.getPin().intValue());
                }
                supportSQLiteStatement.bindLong(13, contact.isAddedToRoster() ? 1L : 0L);
                supportSQLiteStatement.bindLong(14, contact.getHierarchyOrder());
                if (contact.getWorkgroupId() == null) {
                    supportSQLiteStatement.bindNull(15);
                } else {
                    supportSQLiteStatement.bindString(15, contact.getWorkgroupId());
                }
                if (contact.getNicknameUpdateDate() == null) {
                    supportSQLiteStatement.bindNull(16);
                } else {
                    supportSQLiteStatement.bindString(16, contact.getNicknameUpdateDate());
                }
            }
        };
        this.__insertionAdapterOfContact_1 = new EntityInsertionAdapter<Contact>(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ContactDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `Contact` (`contact_id`,`contact_nickname`,`contact_jid`,`contact_presence`,`contact_type`,`contact_status`,`contact_blocked`,`contact_stateroom`,`contact_guest_id`,`contact_coppa_restricted`,`contact_nickname_overridden`,`pin`,`contact_added_to_roster`,`contact_hierarchy_order`,`contact_workgroup_id`,`contact_nickname_update_date`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, Contact contact) {
                supportSQLiteStatement.bindString(1, contact.getId());
                if (contact.getNickname() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, contact.getNickname());
                }
                if (contact.getUserName() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, contact.getUserName());
                }
                if (contact.getPresence() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, contact.getPresence());
                }
                if (contact.getType() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, contact.getType());
                }
                if (contact.getStatus() == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, contact.getStatus());
                }
                supportSQLiteStatement.bindLong(7, contact.isBlock() ? 1L : 0L);
                supportSQLiteStatement.bindLong(8, contact.getStateroom());
                supportSQLiteStatement.bindLong(9, contact.getGuestId());
                supportSQLiteStatement.bindLong(10, contact.isCoppaRestricted() ? 1L : 0L);
                supportSQLiteStatement.bindLong(11, contact.isNicknameOverridden() ? 1L : 0L);
                if (contact.getPin() == null) {
                    supportSQLiteStatement.bindNull(12);
                } else {
                    supportSQLiteStatement.bindLong(12, contact.getPin().intValue());
                }
                supportSQLiteStatement.bindLong(13, contact.isAddedToRoster() ? 1L : 0L);
                supportSQLiteStatement.bindLong(14, contact.getHierarchyOrder());
                if (contact.getWorkgroupId() == null) {
                    supportSQLiteStatement.bindNull(15);
                } else {
                    supportSQLiteStatement.bindString(15, contact.getWorkgroupId());
                }
                if (contact.getNicknameUpdateDate() == null) {
                    supportSQLiteStatement.bindNull(16);
                } else {
                    supportSQLiteStatement.bindString(16, contact.getNicknameUpdateDate());
                }
            }
        };
        this.__deletionAdapterOfContact = new EntityDeletionOrUpdateAdapter<Contact>(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ContactDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "DELETE FROM `Contact` WHERE `contact_id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final Contact entity) {
                statement.bindString(1, entity.getId());
            }
        };
        this.__updateAdapterOfContact = new EntityDeletionOrUpdateAdapter<Contact>(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ContactDao_Impl.4
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE OR ABORT `Contact` SET `contact_id` = ?,`contact_nickname` = ?,`contact_jid` = ?,`contact_presence` = ?,`contact_type` = ?,`contact_status` = ?,`contact_blocked` = ?,`contact_stateroom` = ?,`contact_guest_id` = ?,`contact_coppa_restricted` = ?,`contact_nickname_overridden` = ?,`pin` = ?,`contact_added_to_roster` = ?,`contact_hierarchy_order` = ?,`contact_workgroup_id` = ?,`contact_nickname_update_date` = ? WHERE `contact_id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, Contact contact) {
                supportSQLiteStatement.bindString(1, contact.getId());
                if (contact.getNickname() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, contact.getNickname());
                }
                if (contact.getUserName() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, contact.getUserName());
                }
                if (contact.getPresence() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, contact.getPresence());
                }
                if (contact.getType() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, contact.getType());
                }
                if (contact.getStatus() == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, contact.getStatus());
                }
                supportSQLiteStatement.bindLong(7, contact.isBlock() ? 1L : 0L);
                supportSQLiteStatement.bindLong(8, contact.getStateroom());
                supportSQLiteStatement.bindLong(9, contact.getGuestId());
                supportSQLiteStatement.bindLong(10, contact.isCoppaRestricted() ? 1L : 0L);
                supportSQLiteStatement.bindLong(11, contact.isNicknameOverridden() ? 1L : 0L);
                if (contact.getPin() == null) {
                    supportSQLiteStatement.bindNull(12);
                } else {
                    supportSQLiteStatement.bindLong(12, contact.getPin().intValue());
                }
                supportSQLiteStatement.bindLong(13, contact.isAddedToRoster() ? 1L : 0L);
                supportSQLiteStatement.bindLong(14, contact.getHierarchyOrder());
                if (contact.getWorkgroupId() == null) {
                    supportSQLiteStatement.bindNull(15);
                } else {
                    supportSQLiteStatement.bindString(15, contact.getWorkgroupId());
                }
                if (contact.getNicknameUpdateDate() == null) {
                    supportSQLiteStatement.bindNull(16);
                } else {
                    supportSQLiteStatement.bindString(16, contact.getNicknameUpdateDate());
                }
                supportSQLiteStatement.bindString(17, contact.getId());
            }
        };
        this.__preparedStmtOfUpdateContactNickname = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ContactDao_Impl.5
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE Contact SET contact_nickname = ?, contact_nickname_overridden = ?, contact_nickname_update_date = ? WHERE contact_id = ?";
            }
        };
        this.__preparedStmtOfUpdateContactBlocked = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ContactDao_Impl.6
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE Contact SET contact_blocked = ? WHERE contact_id = ?";
            }
        };
        this.__preparedStmtOfUpdateContactPin = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ContactDao_Impl.7
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE Contact SET pin = ? WHERE contact_id = ?";
            }
        };
        this.__preparedStmtOfUpdateContactStatus = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ContactDao_Impl.8
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE Contact SET contact_status = ? WHERE contact_id = ?";
            }
        };
        this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ContactDao_Impl.9
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM Contact";
            }
        };
        this.__preparedStmtOfUpdateContactRosterStatus = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ContactDao_Impl.10
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE Contact SET contact_added_to_roster = ? WHERE contact_id = ?";
            }
        };
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ContactDao
    public void insert(final Contact contact) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfContact_1.insert(contact);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ContactDao, com.go.disney.disneycruise.db.dao.BaseDao
    public void insertAll(final List<Contact> contacts) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfContact_1.insert(contacts);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ContactDao
    public void updateContactNickname(String str, String str2, boolean z, String str3) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfUpdateContactNickname.acquire();
        supportSQLiteStatementAcquire.bindString(1, str2);
        supportSQLiteStatementAcquire.bindLong(2, z ? 1L : 0L);
        supportSQLiteStatementAcquire.bindString(3, str3);
        supportSQLiteStatementAcquire.bindString(4, str);
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfUpdateContactNickname.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfUpdateContactNickname.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ContactDao
    public void updateContactBlocked(String str, boolean z) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfUpdateContactBlocked.acquire();
        supportSQLiteStatementAcquire.bindLong(1, z ? 1L : 0L);
        supportSQLiteStatementAcquire.bindString(2, str);
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfUpdateContactBlocked.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfUpdateContactBlocked.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ContactDao
    public void updateContactPin(final String contactId, final Integer pin) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfUpdateContactPin.acquire();
        if (pin == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindLong(1, pin.intValue());
        }
        supportSQLiteStatementAcquire.bindString(2, contactId);
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfUpdateContactPin.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfUpdateContactPin.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ContactDao
    public void updateContactStatus(final String contactId, final String status) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfUpdateContactStatus.acquire();
        supportSQLiteStatementAcquire.bindString(1, status);
        supportSQLiteStatementAcquire.bindString(2, contactId);
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfUpdateContactStatus.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfUpdateContactStatus.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ContactDao
    public void updateContactRosterStatus(String str, boolean z) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfUpdateContactRosterStatus.acquire();
        supportSQLiteStatementAcquire.bindLong(1, z ? 1L : 0L);
        supportSQLiteStatementAcquire.bindString(2, str);
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfUpdateContactRosterStatus.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfUpdateContactRosterStatus.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ContactDao
    public LiveData<List<Contact>> getContactsLiveData() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM Contact WHERE Contact.contact_type NOT IN ('system', 'help_desk')ORDER BY Contact.contact_nickname", 0);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"Contact"}, false, new Callable<List<Contact>>() { // from class: com.go.disney.disneycruise.chat.data.database.dao.ContactDao_Impl.11
            @Override // java.util.concurrent.Callable
            public List<Contact> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(ContactDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_id");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_nickname");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_jid");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_presence");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_type");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_status");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_blocked");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_stateroom");
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_guest_id");
                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_coppa_restricted");
                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_nickname_overridden");
                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pin");
                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_added_to_roster");
                    int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_hierarchy_order");
                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_workgroup_id");
                    int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_nickname_update_date");
                    int i = columnIndexOrThrow14;
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        Contact contact = new Contact();
                        ArrayList arrayList2 = arrayList;
                        contact.setId(cursorQuery.getString(columnIndexOrThrow));
                        contact.setNickname(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                        contact.setUserName(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                        contact.setPresence(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                        contact.setType(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                        contact.setStatus(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                        contact.setBlock(cursorQuery.getInt(columnIndexOrThrow7) != 0);
                        int i2 = columnIndexOrThrow2;
                        contact.setStateroom(cursorQuery.getLong(columnIndexOrThrow8));
                        contact.setGuestId(cursorQuery.getLong(columnIndexOrThrow9));
                        contact.setCoppaRestricted(cursorQuery.getInt(columnIndexOrThrow10) != 0);
                        contact.setNicknameOverridden(cursorQuery.getInt(columnIndexOrThrow11) != 0);
                        contact.setPin(cursorQuery.isNull(columnIndexOrThrow12) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow12)));
                        contact.setAddedToRoster(cursorQuery.getInt(columnIndexOrThrow13) != 0);
                        int i3 = i;
                        contact.setHierarchyOrder(cursorQuery.getInt(i3));
                        int i4 = columnIndexOrThrow15;
                        contact.setWorkgroupId(cursorQuery.isNull(i4) ? null : cursorQuery.getString(i4));
                        columnIndexOrThrow16 = columnIndexOrThrow16;
                        contact.setNicknameUpdateDate(cursorQuery.isNull(columnIndexOrThrow16) ? null : cursorQuery.getString(columnIndexOrThrow16));
                        arrayList2.add(contact);
                        arrayList = arrayList2;
                        columnIndexOrThrow = columnIndexOrThrow;
                        i = i3;
                        columnIndexOrThrow15 = i4;
                        columnIndexOrThrow2 = i2;
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ContactDao
    public List<Contact> getAllContacts() throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM Contact WHERE Contact.contact_type IS NOT 'system'ORDER BY Contact.contact_nickname", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_nickname");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_jid");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_presence");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_type");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_status");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_blocked");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_stateroom");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_guest_id");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_coppa_restricted");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_nickname_overridden");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pin");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_added_to_roster");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_hierarchy_order");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_workgroup_id");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_nickname_update_date");
                int i = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    Contact contact = new Contact();
                    ArrayList arrayList2 = arrayList;
                    contact.setId(cursorQuery.getString(columnIndexOrThrow));
                    contact.setNickname(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    contact.setUserName(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    contact.setPresence(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    contact.setType(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    contact.setStatus(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    contact.setBlock(cursorQuery.getInt(columnIndexOrThrow7) != 0);
                    int i2 = columnIndexOrThrow;
                    contact.setStateroom(cursorQuery.getLong(columnIndexOrThrow8));
                    contact.setGuestId(cursorQuery.getLong(columnIndexOrThrow9));
                    contact.setCoppaRestricted(cursorQuery.getInt(columnIndexOrThrow10) != 0);
                    contact.setNicknameOverridden(cursorQuery.getInt(columnIndexOrThrow11) != 0);
                    contact.setPin(cursorQuery.isNull(columnIndexOrThrow12) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow12)));
                    contact.setAddedToRoster(cursorQuery.getInt(columnIndexOrThrow13) != 0);
                    i = i;
                    contact.setHierarchyOrder(cursorQuery.getInt(i));
                    int i3 = columnIndexOrThrow15;
                    contact.setWorkgroupId(cursorQuery.isNull(i3) ? null : cursorQuery.getString(i3));
                    columnIndexOrThrow16 = columnIndexOrThrow16;
                    contact.setNicknameUpdateDate(cursorQuery.isNull(columnIndexOrThrow16) ? null : cursorQuery.getString(columnIndexOrThrow16));
                    arrayList2.add(contact);
                    columnIndexOrThrow15 = i3;
                    arrayList = arrayList2;
                    columnIndexOrThrow = i2;
                }
                ArrayList arrayList3 = arrayList;
                cursorQuery.close();
                roomSQLiteQuery.release();
                return arrayList3;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ContactDao
    public Contact getContact(final String contactId) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        Contact contact;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM Contact WHERE Contact.contact_id = ?", 1);
        roomSQLiteQueryAcquire.bindString(1, contactId);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_nickname");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_jid");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_presence");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_type");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_status");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_blocked");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_stateroom");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_guest_id");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_coppa_restricted");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_nickname_overridden");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pin");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_added_to_roster");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_hierarchy_order");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_workgroup_id");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_nickname_update_date");
                if (cursorQuery.moveToFirst()) {
                    Contact contact2 = new Contact();
                    contact2.setId(cursorQuery.getString(columnIndexOrThrow));
                    contact2.setNickname(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    contact2.setUserName(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    contact2.setPresence(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    contact2.setType(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    contact2.setStatus(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    contact2.setBlock(cursorQuery.getInt(columnIndexOrThrow7) != 0);
                    contact2.setStateroom(cursorQuery.getLong(columnIndexOrThrow8));
                    contact2.setGuestId(cursorQuery.getLong(columnIndexOrThrow9));
                    contact2.setCoppaRestricted(cursorQuery.getInt(columnIndexOrThrow10) != 0);
                    contact2.setNicknameOverridden(cursorQuery.getInt(columnIndexOrThrow11) != 0);
                    contact2.setPin(cursorQuery.isNull(columnIndexOrThrow12) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow12)));
                    contact2.setAddedToRoster(cursorQuery.getInt(columnIndexOrThrow13) != 0);
                    contact2.setHierarchyOrder(cursorQuery.getInt(columnIndexOrThrow14));
                    contact2.setWorkgroupId(cursorQuery.isNull(columnIndexOrThrow15) ? null : cursorQuery.getString(columnIndexOrThrow15));
                    contact2.setNicknameUpdateDate(cursorQuery.isNull(columnIndexOrThrow16) ? null : cursorQuery.getString(columnIndexOrThrow16));
                    contact = contact2;
                } else {
                    contact = null;
                }
                cursorQuery.close();
                roomSQLiteQuery.release();
                return contact;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ContactDao
    public List<Contact> getStateroomContacts(final long stateroom) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM Contact WHERE Contact.contact_stateroom = ? ORDER BY Contact.contact_nickname", 1);
        roomSQLiteQueryAcquire.bindLong(1, stateroom);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_nickname");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_jid");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_presence");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_type");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_status");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_blocked");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_stateroom");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_guest_id");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_coppa_restricted");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_nickname_overridden");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pin");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_added_to_roster");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_hierarchy_order");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_workgroup_id");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_nickname_update_date");
                int i = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    Contact contact = new Contact();
                    ArrayList arrayList2 = arrayList;
                    contact.setId(cursorQuery.getString(columnIndexOrThrow));
                    contact.setNickname(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    contact.setUserName(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    contact.setPresence(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    contact.setType(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    contact.setStatus(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    contact.setBlock(cursorQuery.getInt(columnIndexOrThrow7) != 0);
                    int i2 = columnIndexOrThrow;
                    contact.setStateroom(cursorQuery.getLong(columnIndexOrThrow8));
                    contact.setGuestId(cursorQuery.getLong(columnIndexOrThrow9));
                    contact.setCoppaRestricted(cursorQuery.getInt(columnIndexOrThrow10) != 0);
                    contact.setNicknameOverridden(cursorQuery.getInt(columnIndexOrThrow11) != 0);
                    contact.setPin(cursorQuery.isNull(columnIndexOrThrow12) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow12)));
                    contact.setAddedToRoster(cursorQuery.getInt(columnIndexOrThrow13) != 0);
                    int i3 = i;
                    contact.setHierarchyOrder(cursorQuery.getInt(i3));
                    int i4 = columnIndexOrThrow15;
                    contact.setWorkgroupId(cursorQuery.isNull(i4) ? null : cursorQuery.getString(i4));
                    int i5 = columnIndexOrThrow16;
                    contact.setNicknameUpdateDate(cursorQuery.isNull(i5) ? null : cursorQuery.getString(i5));
                    arrayList2.add(contact);
                    columnIndexOrThrow16 = i5;
                    i = i3;
                    columnIndexOrThrow15 = i4;
                    arrayList = arrayList2;
                    columnIndexOrThrow = i2;
                }
                ArrayList arrayList3 = arrayList;
                cursorQuery.close();
                roomSQLiteQuery.release();
                return arrayList3;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ContactDao
    public List<Contact> getNotInRosterStateroomContacts(final long stateroom) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM Contact WHERE Contact.contact_stateroom = ? AND Contact.contact_added_to_roster = 0 AND Contact.contact_blocked = 0 ORDER BY Contact.contact_nickname", 1);
        roomSQLiteQueryAcquire.bindLong(1, stateroom);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_nickname");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_jid");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_presence");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_type");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_status");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_blocked");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_stateroom");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_guest_id");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_coppa_restricted");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_nickname_overridden");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pin");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_added_to_roster");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_hierarchy_order");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_workgroup_id");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_nickname_update_date");
                int i = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    Contact contact = new Contact();
                    ArrayList arrayList2 = arrayList;
                    contact.setId(cursorQuery.getString(columnIndexOrThrow));
                    contact.setNickname(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    contact.setUserName(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    contact.setPresence(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    contact.setType(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    contact.setStatus(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    contact.setBlock(cursorQuery.getInt(columnIndexOrThrow7) != 0);
                    int i2 = columnIndexOrThrow;
                    contact.setStateroom(cursorQuery.getLong(columnIndexOrThrow8));
                    contact.setGuestId(cursorQuery.getLong(columnIndexOrThrow9));
                    contact.setCoppaRestricted(cursorQuery.getInt(columnIndexOrThrow10) != 0);
                    contact.setNicknameOverridden(cursorQuery.getInt(columnIndexOrThrow11) != 0);
                    contact.setPin(cursorQuery.isNull(columnIndexOrThrow12) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow12)));
                    contact.setAddedToRoster(cursorQuery.getInt(columnIndexOrThrow13) != 0);
                    int i3 = i;
                    contact.setHierarchyOrder(cursorQuery.getInt(i3));
                    int i4 = columnIndexOrThrow15;
                    contact.setWorkgroupId(cursorQuery.isNull(i4) ? null : cursorQuery.getString(i4));
                    int i5 = columnIndexOrThrow16;
                    contact.setNicknameUpdateDate(cursorQuery.isNull(i5) ? null : cursorQuery.getString(i5));
                    arrayList2.add(contact);
                    columnIndexOrThrow16 = i5;
                    i = i3;
                    columnIndexOrThrow15 = i4;
                    arrayList = arrayList2;
                    columnIndexOrThrow = i2;
                }
                ArrayList arrayList3 = arrayList;
                cursorQuery.close();
                roomSQLiteQuery.release();
                return arrayList3;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ContactDao
    public Boolean isContactActive(final String contactId) {
        boolean z = true;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT (CASE Contact.contact_status WHEN 'active' THEN 1 ELSE 0 END) AS active FROM Contact WHERE Contact.contact_id = ?", 1);
        roomSQLiteQueryAcquire.bindString(1, contactId);
        this.__db.assertNotSuspendingTransaction();
        Boolean boolValueOf = null;
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            if (cursorQuery.moveToFirst()) {
                Integer numValueOf = cursorQuery.isNull(0) ? null : Integer.valueOf(cursorQuery.getInt(0));
                if (numValueOf != null) {
                    if (numValueOf.intValue() == 0) {
                        z = false;
                    }
                    boolValueOf = Boolean.valueOf(z);
                }
            }
            return boolValueOf;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ContactDao
    public List<Contact> getContactListByNickname(final List<String> selectedContactIdList, final String nickname) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT * FROM Contact WHERE Contact.contact_nickname LIKE '%' || ");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(" || '%' AND Contact.contact_id NOT IN (");
        int size = selectedContactIdList == null ? 1 : selectedContactIdList.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(") AND Contact.contact_type NOT IN ('system', 'help_desk') ORDER BY Contact.contact_nickname");
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size + 1);
        roomSQLiteQueryAcquire.bindString(1, nickname);
        int i = 2;
        if (selectedContactIdList == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            Iterator<String> it = selectedContactIdList.iterator();
            while (it.hasNext()) {
                roomSQLiteQueryAcquire.bindString(i, it.next());
                i++;
            }
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_nickname");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_jid");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_presence");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_type");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_status");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_blocked");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_stateroom");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_guest_id");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_coppa_restricted");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_nickname_overridden");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pin");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_added_to_roster");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_hierarchy_order");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_workgroup_id");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_nickname_update_date");
                int i2 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    Contact contact = new Contact();
                    ArrayList arrayList2 = arrayList;
                    contact.setId(cursorQuery.getString(columnIndexOrThrow));
                    contact.setNickname(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    contact.setUserName(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    contact.setPresence(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    contact.setType(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    contact.setStatus(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    contact.setBlock(cursorQuery.getInt(columnIndexOrThrow7) != 0);
                    int i3 = columnIndexOrThrow;
                    contact.setStateroom(cursorQuery.getLong(columnIndexOrThrow8));
                    contact.setGuestId(cursorQuery.getLong(columnIndexOrThrow9));
                    contact.setCoppaRestricted(cursorQuery.getInt(columnIndexOrThrow10) != 0);
                    contact.setNicknameOverridden(cursorQuery.getInt(columnIndexOrThrow11) != 0);
                    contact.setPin(cursorQuery.isNull(columnIndexOrThrow12) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow12)));
                    contact.setAddedToRoster(cursorQuery.getInt(columnIndexOrThrow13) != 0);
                    int i4 = i2;
                    contact.setHierarchyOrder(cursorQuery.getInt(i4));
                    int i5 = columnIndexOrThrow15;
                    contact.setWorkgroupId(cursorQuery.isNull(i5) ? null : cursorQuery.getString(i5));
                    int i6 = columnIndexOrThrow16;
                    contact.setNicknameUpdateDate(cursorQuery.isNull(i6) ? null : cursorQuery.getString(i6));
                    arrayList2.add(contact);
                    columnIndexOrThrow16 = i6;
                    i2 = i4;
                    columnIndexOrThrow15 = i5;
                    arrayList = arrayList2;
                    columnIndexOrThrow = i3;
                }
                ArrayList arrayList3 = arrayList;
                cursorQuery.close();
                roomSQLiteQuery.release();
                return arrayList3;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ContactDao
    public Contact getContactById(final List<String> selectedContactIdList, final String contactId) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        Contact contact;
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT * FROM Contact WHERE Contact.contact_id LIKE '%' || ");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(" || '%' AND Contact.contact_id NOT IN (");
        int size = selectedContactIdList == null ? 1 : selectedContactIdList.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(") AND Contact.contact_type IS NOT 'system' ORDER BY Contact.contact_nickname");
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size + 1);
        roomSQLiteQueryAcquire.bindString(1, contactId);
        int i = 2;
        if (selectedContactIdList == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            Iterator<String> it = selectedContactIdList.iterator();
            while (it.hasNext()) {
                roomSQLiteQueryAcquire.bindString(i, it.next());
                i++;
            }
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_nickname");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_jid");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_presence");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_type");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_status");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_blocked");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_stateroom");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_guest_id");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_coppa_restricted");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_nickname_overridden");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pin");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_added_to_roster");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_hierarchy_order");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_workgroup_id");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contact_nickname_update_date");
                if (cursorQuery.moveToFirst()) {
                    Contact contact2 = new Contact();
                    contact2.setId(cursorQuery.getString(columnIndexOrThrow));
                    contact2.setNickname(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    contact2.setUserName(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    contact2.setPresence(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    contact2.setType(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    contact2.setStatus(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    contact2.setBlock(cursorQuery.getInt(columnIndexOrThrow7) != 0);
                    contact2.setStateroom(cursorQuery.getLong(columnIndexOrThrow8));
                    contact2.setGuestId(cursorQuery.getLong(columnIndexOrThrow9));
                    contact2.setCoppaRestricted(cursorQuery.getInt(columnIndexOrThrow10) != 0);
                    contact2.setNicknameOverridden(cursorQuery.getInt(columnIndexOrThrow11) != 0);
                    contact2.setPin(cursorQuery.isNull(columnIndexOrThrow12) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow12)));
                    contact2.setAddedToRoster(cursorQuery.getInt(columnIndexOrThrow13) != 0);
                    contact2.setHierarchyOrder(cursorQuery.getInt(columnIndexOrThrow14));
                    contact2.setWorkgroupId(cursorQuery.isNull(columnIndexOrThrow15) ? null : cursorQuery.getString(columnIndexOrThrow15));
                    contact2.setNicknameUpdateDate(cursorQuery.isNull(columnIndexOrThrow16) ? null : cursorQuery.getString(columnIndexOrThrow16));
                    contact = contact2;
                } else {
                    contact = null;
                }
                cursorQuery.close();
                roomSQLiteQuery.release();
                return contact;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ContactDao
    public LiveData<List<Contact>> getContactListLiveData(final String chatId) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT DISTINCT contact_id, contact_nickname, contact_jid, contact_presence, contact_type, contact_status, contact_blocked, contact_stateroom, contact_guest_id, contact_coppa_restricted, contact_nickname_overridden, pin, contact_added_to_roster, contact_hierarchy_order FROM Contact JOIN ChatConversation ON ChatConversation.conversation_contact_id = Contact.contact_id WHERE ChatConversation.conversation_chat_id = ? ORDER BY ChatConversation.conversation_contact_joined DESC, Contact.contact_nickname", 1);
        roomSQLiteQueryAcquire.bindString(1, chatId);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"Contact", "ChatConversation"}, false, new Callable<List<Contact>>() { // from class: com.go.disney.disneycruise.chat.data.database.dao.ContactDao_Impl.14
            @Override // java.util.concurrent.Callable
            public List<Contact> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(ContactDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        Contact contact = new Contact();
                        contact.setId(cursorQuery.getString(0));
                        boolean z = true;
                        contact.setNickname(cursorQuery.isNull(1) ? null : cursorQuery.getString(1));
                        contact.setUserName(cursorQuery.isNull(2) ? null : cursorQuery.getString(2));
                        contact.setPresence(cursorQuery.isNull(3) ? null : cursorQuery.getString(3));
                        contact.setType(cursorQuery.isNull(4) ? null : cursorQuery.getString(4));
                        contact.setStatus(cursorQuery.isNull(5) ? null : cursorQuery.getString(5));
                        contact.setBlock(cursorQuery.getInt(6) != 0);
                        contact.setStateroom(cursorQuery.getLong(7));
                        contact.setGuestId(cursorQuery.getLong(8));
                        contact.setCoppaRestricted(cursorQuery.getInt(9) != 0);
                        contact.setNicknameOverridden(cursorQuery.getInt(10) != 0);
                        contact.setPin(cursorQuery.isNull(11) ? null : Integer.valueOf(cursorQuery.getInt(11)));
                        if (cursorQuery.getInt(12) == 0) {
                            z = false;
                        }
                        contact.setAddedToRoster(z);
                        contact.setHierarchyOrder(cursorQuery.getInt(13));
                        arrayList.add(contact);
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ContactDao
    public LiveData<List<ChatContact>> getChatContactListByChatId(final String chatId) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT Contact.contact_id AS contactId, Contact.contact_nickname AS nickname, Contact.contact_status AS status, Contact.contact_guest_id AS guestId, Contact.contact_blocked AS blocked, Contact.pin AS pin, ChatConversation.conversation_contact_joined AS contactActive FROM Contact JOIN ChatConversation ON ChatConversation.conversation_contact_id = Contact.contact_id WHERE ChatConversation.conversation_chat_id = ?", 1);
        roomSQLiteQueryAcquire.bindString(1, chatId);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"Contact", "ChatConversation"}, false, new Callable<List<ChatContact>>() { // from class: com.go.disney.disneycruise.chat.data.database.dao.ContactDao_Impl.15
            @Override // java.util.concurrent.Callable
            public List<ChatContact> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(ContactDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        ChatContact chatContact = new ChatContact();
                        chatContact.setContactId(cursorQuery.getString(0));
                        boolean z = true;
                        chatContact.setNickname(cursorQuery.getString(1));
                        chatContact.setStatus(cursorQuery.getString(2));
                        chatContact.setGuestId(cursorQuery.getLong(3));
                        chatContact.setBlocked(cursorQuery.getInt(4) != 0);
                        chatContact.setPin(cursorQuery.isNull(5) ? null : Integer.valueOf(cursorQuery.getInt(5)));
                        if (cursorQuery.getInt(6) == 0) {
                            z = false;
                        }
                        chatContact.setContactActive(z);
                        arrayList.add(chatContact);
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ContactDao
    public LiveData<ChatContact> getChatContactByChatId(final String chatId) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT Contact.contact_id AS contactId, Contact.contact_nickname AS nickname, Contact.contact_status AS status, Contact.contact_guest_id AS guestId, Contact.contact_blocked AS blocked, Contact.pin AS pin,1 AS contactActive FROM Contact WHERE Contact.contact_id = ? GROUP BY Contact.contact_id", 1);
        roomSQLiteQueryAcquire.bindString(1, chatId);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"Contact"}, false, new Callable<ChatContact>() { // from class: com.go.disney.disneycruise.chat.data.database.dao.ContactDao_Impl.16
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public ChatContact call() throws Exception {
                ChatContact chatContact = null;
                Integer numValueOf = null;
                Cursor cursorQuery = DBUtil.query(ContactDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    if (cursorQuery.moveToFirst()) {
                        ChatContact chatContact2 = new ChatContact();
                        chatContact2.setContactId(cursorQuery.getString(0));
                        chatContact2.setNickname(cursorQuery.getString(1));
                        chatContact2.setStatus(cursorQuery.getString(2));
                        chatContact2.setGuestId(cursorQuery.getLong(3));
                        chatContact2.setBlocked(cursorQuery.getInt(4) != 0);
                        if (!cursorQuery.isNull(5)) {
                            numValueOf = Integer.valueOf(cursorQuery.getInt(5));
                        }
                        chatContact2.setPin(numValueOf);
                        chatContact2.setContactActive(cursorQuery.getInt(6) != 0);
                        chatContact = chatContact2;
                    }
                    return chatContact;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ContactDao
    public LiveData<List<ChatContact>> getStateroomMinors() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT Contact.contact_id AS contactId, Contact.contact_nickname AS nickname, Contact.contact_status AS status, Contact.contact_guest_id AS guestId, Contact.contact_blocked AS blocked, Contact.pin AS pin, 1 AS contactActive FROM Contact WHERE Contact.contact_stateroom IS NOT 0 AND Contact.contact_coppa_restricted = 1 ", 0);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"Contact"}, false, new Callable<List<ChatContact>>() { // from class: com.go.disney.disneycruise.chat.data.database.dao.ContactDao_Impl.17
            @Override // java.util.concurrent.Callable
            public List<ChatContact> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(ContactDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        ChatContact chatContact = new ChatContact();
                        chatContact.setContactId(cursorQuery.getString(0));
                        boolean z = true;
                        chatContact.setNickname(cursorQuery.getString(1));
                        chatContact.setStatus(cursorQuery.getString(2));
                        chatContact.setGuestId(cursorQuery.getLong(3));
                        chatContact.setBlocked(cursorQuery.getInt(4) != 0);
                        chatContact.setPin(cursorQuery.isNull(5) ? null : Integer.valueOf(cursorQuery.getInt(5)));
                        if (cursorQuery.getInt(6) == 0) {
                            z = false;
                        }
                        chatContact.setContactActive(z);
                        arrayList.add(chatContact);
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ContactDao
    public LiveData<ConversationContactState> getConversationStateByChatId(final String chatId) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT ChatConversation.conversation_user_joined AS joinedGroup, Contact.contact_blocked AS contactBlocked, Contact.contact_status AS status, ChatConversation.conversation_type AS conversationType FROM ChatConversation JOIN Contact ON Contact.contact_id = ChatConversation.conversation_contact_id WHERE ChatConversation.conversation_chat_id = ? GROUP BY ChatConversation.conversation_chat_id ", 1);
        roomSQLiteQueryAcquire.bindString(1, chatId);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"ChatConversation", "Contact"}, false, new Callable<ConversationContactState>() { // from class: com.go.disney.disneycruise.chat.data.database.dao.ContactDao_Impl.18
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public ConversationContactState call() throws Exception {
                ConversationContactState conversationContactState = null;
                Cursor cursorQuery = DBUtil.query(ContactDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    if (cursorQuery.moveToFirst()) {
                        conversationContactState = new ConversationContactState();
                        conversationContactState.setJoinedGroup(cursorQuery.getInt(0) != 0);
                        conversationContactState.setContactBlocked(cursorQuery.getInt(1) != 0);
                        conversationContactState.setStatus(cursorQuery.getString(2));
                        conversationContactState.setConversationType(cursorQuery.getString(3));
                    }
                    return conversationContactState;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ContactDao
    public LiveData<Boolean> hasContactsBlockedByChatIdAndChatType(final String chatId, final String chatType) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT CASE ( SELECT COUNT(Contact.contact_blocked) FROM Contact JOIN ChatConversation ON ChatConversation.conversation_contact_id = Contact.contact_id WHERE ChatConversation.conversation_chat_id = ? AND Contact.contact_blocked = 1 AND ChatConversation.conversation_type = ?) WHEN 0 THEN 0 ELSE 1 END", 2);
        roomSQLiteQueryAcquire.bindString(1, chatId);
        roomSQLiteQueryAcquire.bindString(2, chatType);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"Contact", "ChatConversation"}, false, new Callable<Boolean>() { // from class: com.go.disney.disneycruise.chat.data.database.dao.ContactDao_Impl.19
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Boolean call() throws Exception {
                Boolean boolValueOf = null;
                Cursor cursorQuery = DBUtil.query(ContactDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    if (cursorQuery.moveToFirst()) {
                        Integer numValueOf = cursorQuery.isNull(0) ? null : Integer.valueOf(cursorQuery.getInt(0));
                        if (numValueOf != null) {
                            boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        }
                    }
                    return boolValueOf;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ContactDao
    public Boolean getContactBlockStatus(final String contactId) {
        boolean z = true;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT Contact.contact_blocked FROM Contact WHERE Contact.contact_id = ?", 1);
        roomSQLiteQueryAcquire.bindString(1, contactId);
        this.__db.assertNotSuspendingTransaction();
        Boolean boolValueOf = null;
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            if (cursorQuery.moveToFirst()) {
                Integer numValueOf = cursorQuery.isNull(0) ? null : Integer.valueOf(cursorQuery.getInt(0));
                if (numValueOf != null) {
                    if (numValueOf.intValue() == 0) {
                        z = false;
                    }
                    boolValueOf = Boolean.valueOf(z);
                }
            }
            return boolValueOf;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ContactDao
    public LiveData<Boolean> isContactMinor(final String contactId) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT (CASE WHEN Contact.contact_coppa_restricted = 1 AND Contact.contact_stateroom IS NOT NULL THEN 1 ELSE 0 END) FROM Contact WHERE Contact.contact_id = ?", 1);
        roomSQLiteQueryAcquire.bindString(1, contactId);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"Contact"}, false, new Callable<Boolean>() { // from class: com.go.disney.disneycruise.chat.data.database.dao.ContactDao_Impl.20
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Boolean call() throws Exception {
                Boolean boolValueOf = null;
                Cursor cursorQuery = DBUtil.query(ContactDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    if (cursorQuery.moveToFirst()) {
                        Integer numValueOf = cursorQuery.isNull(0) ? null : Integer.valueOf(cursorQuery.getInt(0));
                        if (numValueOf != null) {
                            boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        }
                    }
                    return boolValueOf;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ContactDao
    public LiveData<List<ChatGroupContactDetails>> getGroupContactDetailsByChatId(final String chatId) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT Contact.contact_nickname AS nickname, ChatConversation.conversation_contact_joined AS joinedGroupStatus FROM ChatConversation JOIN Contact ON Contact.contact_id = ChatConversation.conversation_contact_id WHERE ChatConversation.conversation_chat_id = ? ORDER BY Contact.contact_nickname", 1);
        roomSQLiteQueryAcquire.bindString(1, chatId);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"ChatConversation", "Contact"}, false, new Callable<List<ChatGroupContactDetails>>() { // from class: com.go.disney.disneycruise.chat.data.database.dao.ContactDao_Impl.21
            @Override // java.util.concurrent.Callable
            public List<ChatGroupContactDetails> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(ContactDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        ChatGroupContactDetails chatGroupContactDetails = new ChatGroupContactDetails();
                        chatGroupContactDetails.setNickname(cursorQuery.getString(0));
                        boolean z = true;
                        if (cursorQuery.getInt(1) == 0) {
                            z = false;
                        }
                        chatGroupContactDetails.setJoinedGroupStatus(z);
                        arrayList.add(chatGroupContactDetails);
                    }
                    cursorQuery.close();
                    return arrayList;
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ContactDao
    public LiveData<Boolean> hasMinors() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT (CASE COUNT(*) WHEN 0 THEN 0 ELSE 1 END) FROM Contact WHERE Contact.contact_coppa_restricted = 1 AND Contact.contact_stateroom IS NOT 0", 0);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"Contact"}, false, new Callable<Boolean>() { // from class: com.go.disney.disneycruise.chat.data.database.dao.ContactDao_Impl.22
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Boolean call() throws Exception {
                Boolean boolValueOf = null;
                Cursor cursorQuery = DBUtil.query(ContactDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    if (cursorQuery.moveToFirst()) {
                        Integer numValueOf = cursorQuery.isNull(0) ? null : Integer.valueOf(cursorQuery.getInt(0));
                        if (numValueOf != null) {
                            boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        }
                    }
                    return boolValueOf;
                } finally {
                    cursorQuery.close();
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
