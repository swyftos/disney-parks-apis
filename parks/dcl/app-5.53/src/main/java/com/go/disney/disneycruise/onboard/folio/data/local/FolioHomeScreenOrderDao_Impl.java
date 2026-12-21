package com.go.disney.disneycruise.onboard.folio.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomDatabaseKt;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConverters;
import com.go.disney.disneycruise.onboard.model.folio.AdditionalGratuity;
import com.go.disney.disneycruise.onboard.model.folio.AutoGratuity;
import com.go.disney.disneycruise.onboard.model.folio.CrewMember;
import com.go.disney.disneycruise.onboard.model.folio.FinancialInfo;
import com.go.disney.disneycruise.onboard.model.folio.GratuityOption;
import com.go.disney.disneycruise.onboard.model.folio.HomeScreenOrder;
import com.go.disney.disneycruise.onboard.model.folio.ItemDetail;
import com.go.disney.disneycruise.onboard.model.folio.LedgerDetails;
import com.go.disney.disneycruise.onboard.model.folio.MediaData;
import com.go.disney.disneycruise.onboard.model.folio.PurchaseDetails;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FolioHomeScreenOrderDao_Impl extends FolioHomeScreenOrderDao {
    private final RoomDatabase __db;
    private final FolioConverters __folioConverters = new FolioConverters();
    private final EntityInsertionAdapter<HomeScreenOrder> __insertionAdapterOfHomeScreenOrder;
    private final SharedSQLiteStatement __preparedStmtOfDeleteOrders;
    private final SharedSQLiteStatement __preparedStmtOfUpdateOrder;

    public FolioHomeScreenOrderDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfHomeScreenOrder = new EntityInsertionAdapter<HomeScreenOrder>(__db) { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenOrderDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `HomeScreenOrder` (`expireTime`,`personName`,`cabin`,`ledgerDetails`,`gratuityEligible`,`orderId`,`personId`,`id`,`crewMember_employeeName`,`crewMember_employeeNo`,`financialInfo_gratuityOptions`,`financialInfo_subTotal`,`financialInfo_tax`,`financialInfo_totalCharge`,`financialInfo_type`,`financialInfo_additionalGratuity_amount`,`financialInfo_additionalGratuity_name`,`financialInfo_autoGratuity_amount`,`financialInfo_autoGratuity_name`,`financialInfo_gratuityHeaderMedia_title`,`financialInfo_gratuityHeaderMedia_type`,`financialInfo_gratuityHeaderMedia_url`,`financialInfo_gratuityHeaderMedia_alt`,`purchaseDetails_description`,`purchaseDetails_itemDetails`,`purchaseDetails_serviceTime`) VALUES (?,?,?,?,?,?,?,nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(SupportSQLiteStatement supportSQLiteStatement, HomeScreenOrder homeScreenOrder) {
                if (homeScreenOrder.getExpireTime() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, homeScreenOrder.getExpireTime());
                }
                if (homeScreenOrder.getPersonName() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, homeScreenOrder.getPersonName());
                }
                if (homeScreenOrder.getCabin() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, homeScreenOrder.getCabin());
                }
                String strFromLedgerDetailsList = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromLedgerDetailsList(homeScreenOrder.getLedgerDetails());
                if (strFromLedgerDetailsList == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, strFromLedgerDetailsList);
                }
                Integer numValueOf = homeScreenOrder.getGratuityEligible() == null ? null : Integer.valueOf(homeScreenOrder.getGratuityEligible().booleanValue() ? 1 : 0);
                if (numValueOf == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindLong(5, numValueOf.intValue());
                }
                if (homeScreenOrder.getOrderId() == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, homeScreenOrder.getOrderId());
                }
                if (homeScreenOrder.getPersonId() == null) {
                    supportSQLiteStatement.bindNull(7);
                } else {
                    supportSQLiteStatement.bindLong(7, homeScreenOrder.getPersonId().longValue());
                }
                supportSQLiteStatement.bindLong(8, homeScreenOrder.getId());
                CrewMember crewMember = homeScreenOrder.getCrewMember();
                if (crewMember != null) {
                    if (crewMember.getEmployeeName() == null) {
                        supportSQLiteStatement.bindNull(9);
                    } else {
                        supportSQLiteStatement.bindString(9, crewMember.getEmployeeName());
                    }
                    if (crewMember.getEmployeeNo() == null) {
                        supportSQLiteStatement.bindNull(10);
                    } else {
                        supportSQLiteStatement.bindLong(10, crewMember.getEmployeeNo().longValue());
                    }
                } else {
                    supportSQLiteStatement.bindNull(9);
                    supportSQLiteStatement.bindNull(10);
                }
                FinancialInfo financialInfo = homeScreenOrder.getFinancialInfo();
                if (financialInfo != null) {
                    String strFromGratuityOption = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromGratuityOption(financialInfo.getGratuityOptions());
                    if (strFromGratuityOption == null) {
                        supportSQLiteStatement.bindNull(11);
                    } else {
                        supportSQLiteStatement.bindString(11, strFromGratuityOption);
                    }
                    if (financialInfo.getSubTotal() == null) {
                        supportSQLiteStatement.bindNull(12);
                    } else {
                        supportSQLiteStatement.bindDouble(12, financialInfo.getSubTotal().doubleValue());
                    }
                    if (financialInfo.getTax() == null) {
                        supportSQLiteStatement.bindNull(13);
                    } else {
                        supportSQLiteStatement.bindDouble(13, financialInfo.getTax().doubleValue());
                    }
                    if (financialInfo.getTotalCharge() == null) {
                        supportSQLiteStatement.bindNull(14);
                    } else {
                        supportSQLiteStatement.bindDouble(14, financialInfo.getTotalCharge().doubleValue());
                    }
                    if (financialInfo.getType() == null) {
                        supportSQLiteStatement.bindNull(15);
                    } else {
                        supportSQLiteStatement.bindString(15, financialInfo.getType());
                    }
                    AdditionalGratuity additionalGratuity = financialInfo.getAdditionalGratuity();
                    if (additionalGratuity != null) {
                        if (additionalGratuity.getAmount() == null) {
                            supportSQLiteStatement.bindNull(16);
                        } else {
                            supportSQLiteStatement.bindDouble(16, additionalGratuity.getAmount().doubleValue());
                        }
                        if (additionalGratuity.getName() == null) {
                            supportSQLiteStatement.bindNull(17);
                        } else {
                            supportSQLiteStatement.bindString(17, additionalGratuity.getName());
                        }
                    } else {
                        supportSQLiteStatement.bindNull(16);
                        supportSQLiteStatement.bindNull(17);
                    }
                    AutoGratuity autoGratuity = financialInfo.getAutoGratuity();
                    if (autoGratuity != null) {
                        if (autoGratuity.getAmount() == null) {
                            supportSQLiteStatement.bindNull(18);
                        } else {
                            supportSQLiteStatement.bindDouble(18, autoGratuity.getAmount().doubleValue());
                        }
                        if (autoGratuity.getName() == null) {
                            supportSQLiteStatement.bindNull(19);
                        } else {
                            supportSQLiteStatement.bindString(19, autoGratuity.getName());
                        }
                    } else {
                        supportSQLiteStatement.bindNull(18);
                        supportSQLiteStatement.bindNull(19);
                    }
                    MediaData gratuityHeaderMedia = financialInfo.getGratuityHeaderMedia();
                    if (gratuityHeaderMedia != null) {
                        if (gratuityHeaderMedia.getTitle() == null) {
                            supportSQLiteStatement.bindNull(20);
                        } else {
                            supportSQLiteStatement.bindString(20, gratuityHeaderMedia.getTitle());
                        }
                        if (gratuityHeaderMedia.getType() == null) {
                            supportSQLiteStatement.bindNull(21);
                        } else {
                            supportSQLiteStatement.bindString(21, gratuityHeaderMedia.getType());
                        }
                        if (gratuityHeaderMedia.getUrl() == null) {
                            supportSQLiteStatement.bindNull(22);
                        } else {
                            supportSQLiteStatement.bindString(22, gratuityHeaderMedia.getUrl());
                        }
                        if (gratuityHeaderMedia.getAlt() == null) {
                            supportSQLiteStatement.bindNull(23);
                        } else {
                            supportSQLiteStatement.bindString(23, gratuityHeaderMedia.getAlt());
                        }
                    } else {
                        supportSQLiteStatement.bindNull(20);
                        supportSQLiteStatement.bindNull(21);
                        supportSQLiteStatement.bindNull(22);
                        supportSQLiteStatement.bindNull(23);
                    }
                } else {
                    supportSQLiteStatement.bindNull(11);
                    supportSQLiteStatement.bindNull(12);
                    supportSQLiteStatement.bindNull(13);
                    supportSQLiteStatement.bindNull(14);
                    supportSQLiteStatement.bindNull(15);
                    supportSQLiteStatement.bindNull(16);
                    supportSQLiteStatement.bindNull(17);
                    supportSQLiteStatement.bindNull(18);
                    supportSQLiteStatement.bindNull(19);
                    supportSQLiteStatement.bindNull(20);
                    supportSQLiteStatement.bindNull(21);
                    supportSQLiteStatement.bindNull(22);
                    supportSQLiteStatement.bindNull(23);
                }
                PurchaseDetails purchaseDetails = homeScreenOrder.getPurchaseDetails();
                if (purchaseDetails != null) {
                    if (purchaseDetails.getDescription() == null) {
                        supportSQLiteStatement.bindNull(24);
                    } else {
                        supportSQLiteStatement.bindString(24, purchaseDetails.getDescription());
                    }
                    String strFromItemDetailList = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromItemDetailList(purchaseDetails.getItemDetails());
                    if (strFromItemDetailList == null) {
                        supportSQLiteStatement.bindNull(25);
                    } else {
                        supportSQLiteStatement.bindString(25, strFromItemDetailList);
                    }
                    Long lDateToTimestamp = FolioHomeScreenOrderDao_Impl.this.__folioConverters.dateToTimestamp(purchaseDetails.getServiceTime());
                    if (lDateToTimestamp == null) {
                        supportSQLiteStatement.bindNull(26);
                        return;
                    } else {
                        supportSQLiteStatement.bindLong(26, lDateToTimestamp.longValue());
                        return;
                    }
                }
                supportSQLiteStatement.bindNull(24);
                supportSQLiteStatement.bindNull(25);
                supportSQLiteStatement.bindNull(26);
            }
        };
        this.__preparedStmtOfDeleteOrders = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenOrderDao_Impl.2
            public String createQuery() {
                return "DELETE FROM `HomeScreenOrder` ";
            }
        };
        this.__preparedStmtOfUpdateOrder = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenOrderDao_Impl.3
            public String createQuery() {
                return "UPDATE `HomeScreenOrder` set gratuityEligible = ? WHERE orderId = ?";
            }
        };
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenOrderDao
    public Object insertOrders(final List<HomeScreenOrder> orders, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenOrderDao_Impl.4
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                FolioHomeScreenOrderDao_Impl.this.__db.beginTransaction();
                try {
                    FolioHomeScreenOrderDao_Impl.this.__insertionAdapterOfHomeScreenOrder.insert(orders);
                    FolioHomeScreenOrderDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    FolioHomeScreenOrderDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$setOrders$0(List list, Continuation continuation) {
        return super.setOrders(list, continuation);
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenOrderDao
    public Object setOrders(final List<HomeScreenOrder> orders, final Continuation<? super Unit> $completion) {
        return RoomDatabaseKt.withTransaction(this.__db, new Function1() { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenOrderDao_Impl$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return this.f$0.lambda$setOrders$0(orders, (Continuation) obj);
            }
        }, $completion);
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenOrderDao
    public void deleteOrders() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeleteOrders.acquire();
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfDeleteOrders.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfDeleteOrders.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenOrderDao
    public Object updateOrder(final String orderId, final Boolean gratuityEligible, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenOrderDao_Impl.5
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = FolioHomeScreenOrderDao_Impl.this.__preparedStmtOfUpdateOrder.acquire();
                Boolean bool = gratuityEligible;
                Integer numValueOf = bool == null ? null : Integer.valueOf(bool.booleanValue() ? 1 : 0);
                if (numValueOf == null) {
                    supportSQLiteStatementAcquire.bindNull(1);
                } else {
                    supportSQLiteStatementAcquire.bindLong(1, numValueOf.intValue());
                }
                String str = orderId;
                if (str == null) {
                    supportSQLiteStatementAcquire.bindNull(2);
                } else {
                    supportSQLiteStatementAcquire.bindString(2, str);
                }
                try {
                    FolioHomeScreenOrderDao_Impl.this.__db.beginTransaction();
                    try {
                        supportSQLiteStatementAcquire.executeUpdateDelete();
                        FolioHomeScreenOrderDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        FolioHomeScreenOrderDao_Impl.this.__db.endTransaction();
                        FolioHomeScreenOrderDao_Impl.this.__preparedStmtOfUpdateOrder.release(supportSQLiteStatementAcquire);
                        return unit;
                    } catch (Throwable th) {
                        FolioHomeScreenOrderDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    FolioHomeScreenOrderDao_Impl.this.__preparedStmtOfUpdateOrder.release(supportSQLiteStatementAcquire);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenOrderDao
    public Flow<List<HomeScreenOrder>> getRecentOrdersForHomeScreen() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM `HomeScreenOrder` WHERE gratuityEligible = 1 ORDER BY purchaseDetails_serviceTime LIMIT 3", 0);
        return CoroutinesRoom.createFlow(this.__db, true, new String[]{"HomeScreenOrder"}, new Callable<List<HomeScreenOrder>>() { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenOrderDao_Impl.6
            /* JADX WARN: Code duplicated, block: B:104:0x028f  */
            /* JADX WARN: Code duplicated, block: B:106:0x0295 A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:4:0x0019, B:5:0x00da, B:7:0x00e0, B:11:0x00ef, B:15:0x00fe, B:19:0x010d, B:24:0x011c, B:35:0x014a, B:39:0x0159, B:43:0x016c, B:45:0x0176, B:61:0x01ad, B:63:0x01b3, B:65:0x01b9, B:67:0x01c1, B:69:0x01c9, B:71:0x01d1, B:73:0x01db, B:75:0x01e5, B:77:0x01ef, B:79:0x01f9, B:81:0x0203, B:83:0x020d, B:85:0x0217, B:102:0x0289, B:107:0x029e, B:111:0x02bb, B:115:0x02ce, B:119:0x02e1, B:123:0x02f0, B:125:0x02f6, B:139:0x0328, B:141:0x032e, B:154:0x035b, B:156:0x0361, B:158:0x0367, B:160:0x036d, B:182:0x03bb, B:183:0x03c4, B:185:0x03ca, B:187:0x03d2, B:193:0x03e8, B:197:0x03f4, B:202:0x0403, B:206:0x0417, B:201:0x03fe, B:196:0x03f0, B:164:0x037b, B:168:0x0387, B:172:0x0393, B:176:0x039f, B:181:0x03b4, B:180:0x03ab, B:175:0x039b, B:171:0x038f, B:167:0x0383, B:145:0x0338, B:149:0x0348, B:153:0x0354, B:152:0x0350, B:148:0x0340, B:129:0x0302, B:133:0x0312, B:138:0x0321, B:137:0x031c, B:132:0x030a, B:122:0x02ea, B:118:0x02d7, B:114:0x02c4, B:110:0x02b1, B:106:0x0295, B:51:0x0187, B:55:0x0193, B:60:0x01a6, B:59:0x019d, B:54:0x018f, B:42:0x0162, B:38:0x0153, B:30:0x013b, B:34:0x0144, B:27:0x012e, B:23:0x0117, B:18:0x0107, B:14:0x00f8, B:10:0x00e9), top: B:224:0x0019 }] */
            /* JADX WARN: Code duplicated, block: B:109:0x02ae  */
            /* JADX WARN: Code duplicated, block: B:110:0x02b1 A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:4:0x0019, B:5:0x00da, B:7:0x00e0, B:11:0x00ef, B:15:0x00fe, B:19:0x010d, B:24:0x011c, B:35:0x014a, B:39:0x0159, B:43:0x016c, B:45:0x0176, B:61:0x01ad, B:63:0x01b3, B:65:0x01b9, B:67:0x01c1, B:69:0x01c9, B:71:0x01d1, B:73:0x01db, B:75:0x01e5, B:77:0x01ef, B:79:0x01f9, B:81:0x0203, B:83:0x020d, B:85:0x0217, B:102:0x0289, B:107:0x029e, B:111:0x02bb, B:115:0x02ce, B:119:0x02e1, B:123:0x02f0, B:125:0x02f6, B:139:0x0328, B:141:0x032e, B:154:0x035b, B:156:0x0361, B:158:0x0367, B:160:0x036d, B:182:0x03bb, B:183:0x03c4, B:185:0x03ca, B:187:0x03d2, B:193:0x03e8, B:197:0x03f4, B:202:0x0403, B:206:0x0417, B:201:0x03fe, B:196:0x03f0, B:164:0x037b, B:168:0x0387, B:172:0x0393, B:176:0x039f, B:181:0x03b4, B:180:0x03ab, B:175:0x039b, B:171:0x038f, B:167:0x0383, B:145:0x0338, B:149:0x0348, B:153:0x0354, B:152:0x0350, B:148:0x0340, B:129:0x0302, B:133:0x0312, B:138:0x0321, B:137:0x031c, B:132:0x030a, B:122:0x02ea, B:118:0x02d7, B:114:0x02c4, B:110:0x02b1, B:106:0x0295, B:51:0x0187, B:55:0x0193, B:60:0x01a6, B:59:0x019d, B:54:0x018f, B:42:0x0162, B:38:0x0153, B:30:0x013b, B:34:0x0144, B:27:0x012e, B:23:0x0117, B:18:0x0107, B:14:0x00f8, B:10:0x00e9), top: B:224:0x0019 }] */
            /* JADX WARN: Code duplicated, block: B:113:0x02c1  */
            /* JADX WARN: Code duplicated, block: B:114:0x02c4 A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:4:0x0019, B:5:0x00da, B:7:0x00e0, B:11:0x00ef, B:15:0x00fe, B:19:0x010d, B:24:0x011c, B:35:0x014a, B:39:0x0159, B:43:0x016c, B:45:0x0176, B:61:0x01ad, B:63:0x01b3, B:65:0x01b9, B:67:0x01c1, B:69:0x01c9, B:71:0x01d1, B:73:0x01db, B:75:0x01e5, B:77:0x01ef, B:79:0x01f9, B:81:0x0203, B:83:0x020d, B:85:0x0217, B:102:0x0289, B:107:0x029e, B:111:0x02bb, B:115:0x02ce, B:119:0x02e1, B:123:0x02f0, B:125:0x02f6, B:139:0x0328, B:141:0x032e, B:154:0x035b, B:156:0x0361, B:158:0x0367, B:160:0x036d, B:182:0x03bb, B:183:0x03c4, B:185:0x03ca, B:187:0x03d2, B:193:0x03e8, B:197:0x03f4, B:202:0x0403, B:206:0x0417, B:201:0x03fe, B:196:0x03f0, B:164:0x037b, B:168:0x0387, B:172:0x0393, B:176:0x039f, B:181:0x03b4, B:180:0x03ab, B:175:0x039b, B:171:0x038f, B:167:0x0383, B:145:0x0338, B:149:0x0348, B:153:0x0354, B:152:0x0350, B:148:0x0340, B:129:0x0302, B:133:0x0312, B:138:0x0321, B:137:0x031c, B:132:0x030a, B:122:0x02ea, B:118:0x02d7, B:114:0x02c4, B:110:0x02b1, B:106:0x0295, B:51:0x0187, B:55:0x0193, B:60:0x01a6, B:59:0x019d, B:54:0x018f, B:42:0x0162, B:38:0x0153, B:30:0x013b, B:34:0x0144, B:27:0x012e, B:23:0x0117, B:18:0x0107, B:14:0x00f8, B:10:0x00e9), top: B:224:0x0019 }] */
            /* JADX WARN: Code duplicated, block: B:117:0x02d4  */
            /* JADX WARN: Code duplicated, block: B:118:0x02d7 A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:4:0x0019, B:5:0x00da, B:7:0x00e0, B:11:0x00ef, B:15:0x00fe, B:19:0x010d, B:24:0x011c, B:35:0x014a, B:39:0x0159, B:43:0x016c, B:45:0x0176, B:61:0x01ad, B:63:0x01b3, B:65:0x01b9, B:67:0x01c1, B:69:0x01c9, B:71:0x01d1, B:73:0x01db, B:75:0x01e5, B:77:0x01ef, B:79:0x01f9, B:81:0x0203, B:83:0x020d, B:85:0x0217, B:102:0x0289, B:107:0x029e, B:111:0x02bb, B:115:0x02ce, B:119:0x02e1, B:123:0x02f0, B:125:0x02f6, B:139:0x0328, B:141:0x032e, B:154:0x035b, B:156:0x0361, B:158:0x0367, B:160:0x036d, B:182:0x03bb, B:183:0x03c4, B:185:0x03ca, B:187:0x03d2, B:193:0x03e8, B:197:0x03f4, B:202:0x0403, B:206:0x0417, B:201:0x03fe, B:196:0x03f0, B:164:0x037b, B:168:0x0387, B:172:0x0393, B:176:0x039f, B:181:0x03b4, B:180:0x03ab, B:175:0x039b, B:171:0x038f, B:167:0x0383, B:145:0x0338, B:149:0x0348, B:153:0x0354, B:152:0x0350, B:148:0x0340, B:129:0x0302, B:133:0x0312, B:138:0x0321, B:137:0x031c, B:132:0x030a, B:122:0x02ea, B:118:0x02d7, B:114:0x02c4, B:110:0x02b1, B:106:0x0295, B:51:0x0187, B:55:0x0193, B:60:0x01a6, B:59:0x019d, B:54:0x018f, B:42:0x0162, B:38:0x0153, B:30:0x013b, B:34:0x0144, B:27:0x012e, B:23:0x0117, B:18:0x0107, B:14:0x00f8, B:10:0x00e9), top: B:224:0x0019 }] */
            /* JADX WARN: Code duplicated, block: B:121:0x02e7  */
            /* JADX WARN: Code duplicated, block: B:122:0x02ea A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:4:0x0019, B:5:0x00da, B:7:0x00e0, B:11:0x00ef, B:15:0x00fe, B:19:0x010d, B:24:0x011c, B:35:0x014a, B:39:0x0159, B:43:0x016c, B:45:0x0176, B:61:0x01ad, B:63:0x01b3, B:65:0x01b9, B:67:0x01c1, B:69:0x01c9, B:71:0x01d1, B:73:0x01db, B:75:0x01e5, B:77:0x01ef, B:79:0x01f9, B:81:0x0203, B:83:0x020d, B:85:0x0217, B:102:0x0289, B:107:0x029e, B:111:0x02bb, B:115:0x02ce, B:119:0x02e1, B:123:0x02f0, B:125:0x02f6, B:139:0x0328, B:141:0x032e, B:154:0x035b, B:156:0x0361, B:158:0x0367, B:160:0x036d, B:182:0x03bb, B:183:0x03c4, B:185:0x03ca, B:187:0x03d2, B:193:0x03e8, B:197:0x03f4, B:202:0x0403, B:206:0x0417, B:201:0x03fe, B:196:0x03f0, B:164:0x037b, B:168:0x0387, B:172:0x0393, B:176:0x039f, B:181:0x03b4, B:180:0x03ab, B:175:0x039b, B:171:0x038f, B:167:0x0383, B:145:0x0338, B:149:0x0348, B:153:0x0354, B:152:0x0350, B:148:0x0340, B:129:0x0302, B:133:0x0312, B:138:0x0321, B:137:0x031c, B:132:0x030a, B:122:0x02ea, B:118:0x02d7, B:114:0x02c4, B:110:0x02b1, B:106:0x0295, B:51:0x0187, B:55:0x0193, B:60:0x01a6, B:59:0x019d, B:54:0x018f, B:42:0x0162, B:38:0x0153, B:30:0x013b, B:34:0x0144, B:27:0x012e, B:23:0x0117, B:18:0x0107, B:14:0x00f8, B:10:0x00e9), top: B:224:0x0019 }] */
            /* JADX WARN: Code duplicated, block: B:125:0x02f6 A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:4:0x0019, B:5:0x00da, B:7:0x00e0, B:11:0x00ef, B:15:0x00fe, B:19:0x010d, B:24:0x011c, B:35:0x014a, B:39:0x0159, B:43:0x016c, B:45:0x0176, B:61:0x01ad, B:63:0x01b3, B:65:0x01b9, B:67:0x01c1, B:69:0x01c9, B:71:0x01d1, B:73:0x01db, B:75:0x01e5, B:77:0x01ef, B:79:0x01f9, B:81:0x0203, B:83:0x020d, B:85:0x0217, B:102:0x0289, B:107:0x029e, B:111:0x02bb, B:115:0x02ce, B:119:0x02e1, B:123:0x02f0, B:125:0x02f6, B:139:0x0328, B:141:0x032e, B:154:0x035b, B:156:0x0361, B:158:0x0367, B:160:0x036d, B:182:0x03bb, B:183:0x03c4, B:185:0x03ca, B:187:0x03d2, B:193:0x03e8, B:197:0x03f4, B:202:0x0403, B:206:0x0417, B:201:0x03fe, B:196:0x03f0, B:164:0x037b, B:168:0x0387, B:172:0x0393, B:176:0x039f, B:181:0x03b4, B:180:0x03ab, B:175:0x039b, B:171:0x038f, B:167:0x0383, B:145:0x0338, B:149:0x0348, B:153:0x0354, B:152:0x0350, B:148:0x0340, B:129:0x0302, B:133:0x0312, B:138:0x0321, B:137:0x031c, B:132:0x030a, B:122:0x02ea, B:118:0x02d7, B:114:0x02c4, B:110:0x02b1, B:106:0x0295, B:51:0x0187, B:55:0x0193, B:60:0x01a6, B:59:0x019d, B:54:0x018f, B:42:0x0162, B:38:0x0153, B:30:0x013b, B:34:0x0144, B:27:0x012e, B:23:0x0117, B:18:0x0107, B:14:0x00f8, B:10:0x00e9), top: B:224:0x0019 }] */
            /* JADX WARN: Code duplicated, block: B:129:0x0302 A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:4:0x0019, B:5:0x00da, B:7:0x00e0, B:11:0x00ef, B:15:0x00fe, B:19:0x010d, B:24:0x011c, B:35:0x014a, B:39:0x0159, B:43:0x016c, B:45:0x0176, B:61:0x01ad, B:63:0x01b3, B:65:0x01b9, B:67:0x01c1, B:69:0x01c9, B:71:0x01d1, B:73:0x01db, B:75:0x01e5, B:77:0x01ef, B:79:0x01f9, B:81:0x0203, B:83:0x020d, B:85:0x0217, B:102:0x0289, B:107:0x029e, B:111:0x02bb, B:115:0x02ce, B:119:0x02e1, B:123:0x02f0, B:125:0x02f6, B:139:0x0328, B:141:0x032e, B:154:0x035b, B:156:0x0361, B:158:0x0367, B:160:0x036d, B:182:0x03bb, B:183:0x03c4, B:185:0x03ca, B:187:0x03d2, B:193:0x03e8, B:197:0x03f4, B:202:0x0403, B:206:0x0417, B:201:0x03fe, B:196:0x03f0, B:164:0x037b, B:168:0x0387, B:172:0x0393, B:176:0x039f, B:181:0x03b4, B:180:0x03ab, B:175:0x039b, B:171:0x038f, B:167:0x0383, B:145:0x0338, B:149:0x0348, B:153:0x0354, B:152:0x0350, B:148:0x0340, B:129:0x0302, B:133:0x0312, B:138:0x0321, B:137:0x031c, B:132:0x030a, B:122:0x02ea, B:118:0x02d7, B:114:0x02c4, B:110:0x02b1, B:106:0x0295, B:51:0x0187, B:55:0x0193, B:60:0x01a6, B:59:0x019d, B:54:0x018f, B:42:0x0162, B:38:0x0153, B:30:0x013b, B:34:0x0144, B:27:0x012e, B:23:0x0117, B:18:0x0107, B:14:0x00f8, B:10:0x00e9), top: B:224:0x0019 }] */
            /* JADX WARN: Code duplicated, block: B:131:0x0308  */
            /* JADX WARN: Code duplicated, block: B:132:0x030a A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:4:0x0019, B:5:0x00da, B:7:0x00e0, B:11:0x00ef, B:15:0x00fe, B:19:0x010d, B:24:0x011c, B:35:0x014a, B:39:0x0159, B:43:0x016c, B:45:0x0176, B:61:0x01ad, B:63:0x01b3, B:65:0x01b9, B:67:0x01c1, B:69:0x01c9, B:71:0x01d1, B:73:0x01db, B:75:0x01e5, B:77:0x01ef, B:79:0x01f9, B:81:0x0203, B:83:0x020d, B:85:0x0217, B:102:0x0289, B:107:0x029e, B:111:0x02bb, B:115:0x02ce, B:119:0x02e1, B:123:0x02f0, B:125:0x02f6, B:139:0x0328, B:141:0x032e, B:154:0x035b, B:156:0x0361, B:158:0x0367, B:160:0x036d, B:182:0x03bb, B:183:0x03c4, B:185:0x03ca, B:187:0x03d2, B:193:0x03e8, B:197:0x03f4, B:202:0x0403, B:206:0x0417, B:201:0x03fe, B:196:0x03f0, B:164:0x037b, B:168:0x0387, B:172:0x0393, B:176:0x039f, B:181:0x03b4, B:180:0x03ab, B:175:0x039b, B:171:0x038f, B:167:0x0383, B:145:0x0338, B:149:0x0348, B:153:0x0354, B:152:0x0350, B:148:0x0340, B:129:0x0302, B:133:0x0312, B:138:0x0321, B:137:0x031c, B:132:0x030a, B:122:0x02ea, B:118:0x02d7, B:114:0x02c4, B:110:0x02b1, B:106:0x0295, B:51:0x0187, B:55:0x0193, B:60:0x01a6, B:59:0x019d, B:54:0x018f, B:42:0x0162, B:38:0x0153, B:30:0x013b, B:34:0x0144, B:27:0x012e, B:23:0x0117, B:18:0x0107, B:14:0x00f8, B:10:0x00e9), top: B:224:0x0019 }] */
            /* JADX WARN: Code duplicated, block: B:135:0x0318  */
            /* JADX WARN: Code duplicated, block: B:137:0x031c A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:4:0x0019, B:5:0x00da, B:7:0x00e0, B:11:0x00ef, B:15:0x00fe, B:19:0x010d, B:24:0x011c, B:35:0x014a, B:39:0x0159, B:43:0x016c, B:45:0x0176, B:61:0x01ad, B:63:0x01b3, B:65:0x01b9, B:67:0x01c1, B:69:0x01c9, B:71:0x01d1, B:73:0x01db, B:75:0x01e5, B:77:0x01ef, B:79:0x01f9, B:81:0x0203, B:83:0x020d, B:85:0x0217, B:102:0x0289, B:107:0x029e, B:111:0x02bb, B:115:0x02ce, B:119:0x02e1, B:123:0x02f0, B:125:0x02f6, B:139:0x0328, B:141:0x032e, B:154:0x035b, B:156:0x0361, B:158:0x0367, B:160:0x036d, B:182:0x03bb, B:183:0x03c4, B:185:0x03ca, B:187:0x03d2, B:193:0x03e8, B:197:0x03f4, B:202:0x0403, B:206:0x0417, B:201:0x03fe, B:196:0x03f0, B:164:0x037b, B:168:0x0387, B:172:0x0393, B:176:0x039f, B:181:0x03b4, B:180:0x03ab, B:175:0x039b, B:171:0x038f, B:167:0x0383, B:145:0x0338, B:149:0x0348, B:153:0x0354, B:152:0x0350, B:148:0x0340, B:129:0x0302, B:133:0x0312, B:138:0x0321, B:137:0x031c, B:132:0x030a, B:122:0x02ea, B:118:0x02d7, B:114:0x02c4, B:110:0x02b1, B:106:0x0295, B:51:0x0187, B:55:0x0193, B:60:0x01a6, B:59:0x019d, B:54:0x018f, B:42:0x0162, B:38:0x0153, B:30:0x013b, B:34:0x0144, B:27:0x012e, B:23:0x0117, B:18:0x0107, B:14:0x00f8, B:10:0x00e9), top: B:224:0x0019 }] */
            /* JADX WARN: Code duplicated, block: B:141:0x032e A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:4:0x0019, B:5:0x00da, B:7:0x00e0, B:11:0x00ef, B:15:0x00fe, B:19:0x010d, B:24:0x011c, B:35:0x014a, B:39:0x0159, B:43:0x016c, B:45:0x0176, B:61:0x01ad, B:63:0x01b3, B:65:0x01b9, B:67:0x01c1, B:69:0x01c9, B:71:0x01d1, B:73:0x01db, B:75:0x01e5, B:77:0x01ef, B:79:0x01f9, B:81:0x0203, B:83:0x020d, B:85:0x0217, B:102:0x0289, B:107:0x029e, B:111:0x02bb, B:115:0x02ce, B:119:0x02e1, B:123:0x02f0, B:125:0x02f6, B:139:0x0328, B:141:0x032e, B:154:0x035b, B:156:0x0361, B:158:0x0367, B:160:0x036d, B:182:0x03bb, B:183:0x03c4, B:185:0x03ca, B:187:0x03d2, B:193:0x03e8, B:197:0x03f4, B:202:0x0403, B:206:0x0417, B:201:0x03fe, B:196:0x03f0, B:164:0x037b, B:168:0x0387, B:172:0x0393, B:176:0x039f, B:181:0x03b4, B:180:0x03ab, B:175:0x039b, B:171:0x038f, B:167:0x0383, B:145:0x0338, B:149:0x0348, B:153:0x0354, B:152:0x0350, B:148:0x0340, B:129:0x0302, B:133:0x0312, B:138:0x0321, B:137:0x031c, B:132:0x030a, B:122:0x02ea, B:118:0x02d7, B:114:0x02c4, B:110:0x02b1, B:106:0x0295, B:51:0x0187, B:55:0x0193, B:60:0x01a6, B:59:0x019d, B:54:0x018f, B:42:0x0162, B:38:0x0153, B:30:0x013b, B:34:0x0144, B:27:0x012e, B:23:0x0117, B:18:0x0107, B:14:0x00f8, B:10:0x00e9), top: B:224:0x0019 }] */
            /* JADX WARN: Code duplicated, block: B:145:0x0338 A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:4:0x0019, B:5:0x00da, B:7:0x00e0, B:11:0x00ef, B:15:0x00fe, B:19:0x010d, B:24:0x011c, B:35:0x014a, B:39:0x0159, B:43:0x016c, B:45:0x0176, B:61:0x01ad, B:63:0x01b3, B:65:0x01b9, B:67:0x01c1, B:69:0x01c9, B:71:0x01d1, B:73:0x01db, B:75:0x01e5, B:77:0x01ef, B:79:0x01f9, B:81:0x0203, B:83:0x020d, B:85:0x0217, B:102:0x0289, B:107:0x029e, B:111:0x02bb, B:115:0x02ce, B:119:0x02e1, B:123:0x02f0, B:125:0x02f6, B:139:0x0328, B:141:0x032e, B:154:0x035b, B:156:0x0361, B:158:0x0367, B:160:0x036d, B:182:0x03bb, B:183:0x03c4, B:185:0x03ca, B:187:0x03d2, B:193:0x03e8, B:197:0x03f4, B:202:0x0403, B:206:0x0417, B:201:0x03fe, B:196:0x03f0, B:164:0x037b, B:168:0x0387, B:172:0x0393, B:176:0x039f, B:181:0x03b4, B:180:0x03ab, B:175:0x039b, B:171:0x038f, B:167:0x0383, B:145:0x0338, B:149:0x0348, B:153:0x0354, B:152:0x0350, B:148:0x0340, B:129:0x0302, B:133:0x0312, B:138:0x0321, B:137:0x031c, B:132:0x030a, B:122:0x02ea, B:118:0x02d7, B:114:0x02c4, B:110:0x02b1, B:106:0x0295, B:51:0x0187, B:55:0x0193, B:60:0x01a6, B:59:0x019d, B:54:0x018f, B:42:0x0162, B:38:0x0153, B:30:0x013b, B:34:0x0144, B:27:0x012e, B:23:0x0117, B:18:0x0107, B:14:0x00f8, B:10:0x00e9), top: B:224:0x0019 }] */
            /* JADX WARN: Code duplicated, block: B:147:0x033e  */
            /* JADX WARN: Code duplicated, block: B:148:0x0340 A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:4:0x0019, B:5:0x00da, B:7:0x00e0, B:11:0x00ef, B:15:0x00fe, B:19:0x010d, B:24:0x011c, B:35:0x014a, B:39:0x0159, B:43:0x016c, B:45:0x0176, B:61:0x01ad, B:63:0x01b3, B:65:0x01b9, B:67:0x01c1, B:69:0x01c9, B:71:0x01d1, B:73:0x01db, B:75:0x01e5, B:77:0x01ef, B:79:0x01f9, B:81:0x0203, B:83:0x020d, B:85:0x0217, B:102:0x0289, B:107:0x029e, B:111:0x02bb, B:115:0x02ce, B:119:0x02e1, B:123:0x02f0, B:125:0x02f6, B:139:0x0328, B:141:0x032e, B:154:0x035b, B:156:0x0361, B:158:0x0367, B:160:0x036d, B:182:0x03bb, B:183:0x03c4, B:185:0x03ca, B:187:0x03d2, B:193:0x03e8, B:197:0x03f4, B:202:0x0403, B:206:0x0417, B:201:0x03fe, B:196:0x03f0, B:164:0x037b, B:168:0x0387, B:172:0x0393, B:176:0x039f, B:181:0x03b4, B:180:0x03ab, B:175:0x039b, B:171:0x038f, B:167:0x0383, B:145:0x0338, B:149:0x0348, B:153:0x0354, B:152:0x0350, B:148:0x0340, B:129:0x0302, B:133:0x0312, B:138:0x0321, B:137:0x031c, B:132:0x030a, B:122:0x02ea, B:118:0x02d7, B:114:0x02c4, B:110:0x02b1, B:106:0x0295, B:51:0x0187, B:55:0x0193, B:60:0x01a6, B:59:0x019d, B:54:0x018f, B:42:0x0162, B:38:0x0153, B:30:0x013b, B:34:0x0144, B:27:0x012e, B:23:0x0117, B:18:0x0107, B:14:0x00f8, B:10:0x00e9), top: B:224:0x0019 }] */
            /* JADX WARN: Code duplicated, block: B:151:0x034e  */
            /* JADX WARN: Code duplicated, block: B:152:0x0350 A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:4:0x0019, B:5:0x00da, B:7:0x00e0, B:11:0x00ef, B:15:0x00fe, B:19:0x010d, B:24:0x011c, B:35:0x014a, B:39:0x0159, B:43:0x016c, B:45:0x0176, B:61:0x01ad, B:63:0x01b3, B:65:0x01b9, B:67:0x01c1, B:69:0x01c9, B:71:0x01d1, B:73:0x01db, B:75:0x01e5, B:77:0x01ef, B:79:0x01f9, B:81:0x0203, B:83:0x020d, B:85:0x0217, B:102:0x0289, B:107:0x029e, B:111:0x02bb, B:115:0x02ce, B:119:0x02e1, B:123:0x02f0, B:125:0x02f6, B:139:0x0328, B:141:0x032e, B:154:0x035b, B:156:0x0361, B:158:0x0367, B:160:0x036d, B:182:0x03bb, B:183:0x03c4, B:185:0x03ca, B:187:0x03d2, B:193:0x03e8, B:197:0x03f4, B:202:0x0403, B:206:0x0417, B:201:0x03fe, B:196:0x03f0, B:164:0x037b, B:168:0x0387, B:172:0x0393, B:176:0x039f, B:181:0x03b4, B:180:0x03ab, B:175:0x039b, B:171:0x038f, B:167:0x0383, B:145:0x0338, B:149:0x0348, B:153:0x0354, B:152:0x0350, B:148:0x0340, B:129:0x0302, B:133:0x0312, B:138:0x0321, B:137:0x031c, B:132:0x030a, B:122:0x02ea, B:118:0x02d7, B:114:0x02c4, B:110:0x02b1, B:106:0x0295, B:51:0x0187, B:55:0x0193, B:60:0x01a6, B:59:0x019d, B:54:0x018f, B:42:0x0162, B:38:0x0153, B:30:0x013b, B:34:0x0144, B:27:0x012e, B:23:0x0117, B:18:0x0107, B:14:0x00f8, B:10:0x00e9), top: B:224:0x0019 }] */
            /* JADX WARN: Code duplicated, block: B:156:0x0361 A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:4:0x0019, B:5:0x00da, B:7:0x00e0, B:11:0x00ef, B:15:0x00fe, B:19:0x010d, B:24:0x011c, B:35:0x014a, B:39:0x0159, B:43:0x016c, B:45:0x0176, B:61:0x01ad, B:63:0x01b3, B:65:0x01b9, B:67:0x01c1, B:69:0x01c9, B:71:0x01d1, B:73:0x01db, B:75:0x01e5, B:77:0x01ef, B:79:0x01f9, B:81:0x0203, B:83:0x020d, B:85:0x0217, B:102:0x0289, B:107:0x029e, B:111:0x02bb, B:115:0x02ce, B:119:0x02e1, B:123:0x02f0, B:125:0x02f6, B:139:0x0328, B:141:0x032e, B:154:0x035b, B:156:0x0361, B:158:0x0367, B:160:0x036d, B:182:0x03bb, B:183:0x03c4, B:185:0x03ca, B:187:0x03d2, B:193:0x03e8, B:197:0x03f4, B:202:0x0403, B:206:0x0417, B:201:0x03fe, B:196:0x03f0, B:164:0x037b, B:168:0x0387, B:172:0x0393, B:176:0x039f, B:181:0x03b4, B:180:0x03ab, B:175:0x039b, B:171:0x038f, B:167:0x0383, B:145:0x0338, B:149:0x0348, B:153:0x0354, B:152:0x0350, B:148:0x0340, B:129:0x0302, B:133:0x0312, B:138:0x0321, B:137:0x031c, B:132:0x030a, B:122:0x02ea, B:118:0x02d7, B:114:0x02c4, B:110:0x02b1, B:106:0x0295, B:51:0x0187, B:55:0x0193, B:60:0x01a6, B:59:0x019d, B:54:0x018f, B:42:0x0162, B:38:0x0153, B:30:0x013b, B:34:0x0144, B:27:0x012e, B:23:0x0117, B:18:0x0107, B:14:0x00f8, B:10:0x00e9), top: B:224:0x0019 }] */
            /* JADX WARN: Code duplicated, block: B:164:0x037b A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:4:0x0019, B:5:0x00da, B:7:0x00e0, B:11:0x00ef, B:15:0x00fe, B:19:0x010d, B:24:0x011c, B:35:0x014a, B:39:0x0159, B:43:0x016c, B:45:0x0176, B:61:0x01ad, B:63:0x01b3, B:65:0x01b9, B:67:0x01c1, B:69:0x01c9, B:71:0x01d1, B:73:0x01db, B:75:0x01e5, B:77:0x01ef, B:79:0x01f9, B:81:0x0203, B:83:0x020d, B:85:0x0217, B:102:0x0289, B:107:0x029e, B:111:0x02bb, B:115:0x02ce, B:119:0x02e1, B:123:0x02f0, B:125:0x02f6, B:139:0x0328, B:141:0x032e, B:154:0x035b, B:156:0x0361, B:158:0x0367, B:160:0x036d, B:182:0x03bb, B:183:0x03c4, B:185:0x03ca, B:187:0x03d2, B:193:0x03e8, B:197:0x03f4, B:202:0x0403, B:206:0x0417, B:201:0x03fe, B:196:0x03f0, B:164:0x037b, B:168:0x0387, B:172:0x0393, B:176:0x039f, B:181:0x03b4, B:180:0x03ab, B:175:0x039b, B:171:0x038f, B:167:0x0383, B:145:0x0338, B:149:0x0348, B:153:0x0354, B:152:0x0350, B:148:0x0340, B:129:0x0302, B:133:0x0312, B:138:0x0321, B:137:0x031c, B:132:0x030a, B:122:0x02ea, B:118:0x02d7, B:114:0x02c4, B:110:0x02b1, B:106:0x0295, B:51:0x0187, B:55:0x0193, B:60:0x01a6, B:59:0x019d, B:54:0x018f, B:42:0x0162, B:38:0x0153, B:30:0x013b, B:34:0x0144, B:27:0x012e, B:23:0x0117, B:18:0x0107, B:14:0x00f8, B:10:0x00e9), top: B:224:0x0019 }] */
            /* JADX WARN: Code duplicated, block: B:166:0x0381  */
            /* JADX WARN: Code duplicated, block: B:167:0x0383 A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:4:0x0019, B:5:0x00da, B:7:0x00e0, B:11:0x00ef, B:15:0x00fe, B:19:0x010d, B:24:0x011c, B:35:0x014a, B:39:0x0159, B:43:0x016c, B:45:0x0176, B:61:0x01ad, B:63:0x01b3, B:65:0x01b9, B:67:0x01c1, B:69:0x01c9, B:71:0x01d1, B:73:0x01db, B:75:0x01e5, B:77:0x01ef, B:79:0x01f9, B:81:0x0203, B:83:0x020d, B:85:0x0217, B:102:0x0289, B:107:0x029e, B:111:0x02bb, B:115:0x02ce, B:119:0x02e1, B:123:0x02f0, B:125:0x02f6, B:139:0x0328, B:141:0x032e, B:154:0x035b, B:156:0x0361, B:158:0x0367, B:160:0x036d, B:182:0x03bb, B:183:0x03c4, B:185:0x03ca, B:187:0x03d2, B:193:0x03e8, B:197:0x03f4, B:202:0x0403, B:206:0x0417, B:201:0x03fe, B:196:0x03f0, B:164:0x037b, B:168:0x0387, B:172:0x0393, B:176:0x039f, B:181:0x03b4, B:180:0x03ab, B:175:0x039b, B:171:0x038f, B:167:0x0383, B:145:0x0338, B:149:0x0348, B:153:0x0354, B:152:0x0350, B:148:0x0340, B:129:0x0302, B:133:0x0312, B:138:0x0321, B:137:0x031c, B:132:0x030a, B:122:0x02ea, B:118:0x02d7, B:114:0x02c4, B:110:0x02b1, B:106:0x0295, B:51:0x0187, B:55:0x0193, B:60:0x01a6, B:59:0x019d, B:54:0x018f, B:42:0x0162, B:38:0x0153, B:30:0x013b, B:34:0x0144, B:27:0x012e, B:23:0x0117, B:18:0x0107, B:14:0x00f8, B:10:0x00e9), top: B:224:0x0019 }] */
            /* JADX WARN: Code duplicated, block: B:170:0x038d  */
            /* JADX WARN: Code duplicated, block: B:171:0x038f A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:4:0x0019, B:5:0x00da, B:7:0x00e0, B:11:0x00ef, B:15:0x00fe, B:19:0x010d, B:24:0x011c, B:35:0x014a, B:39:0x0159, B:43:0x016c, B:45:0x0176, B:61:0x01ad, B:63:0x01b3, B:65:0x01b9, B:67:0x01c1, B:69:0x01c9, B:71:0x01d1, B:73:0x01db, B:75:0x01e5, B:77:0x01ef, B:79:0x01f9, B:81:0x0203, B:83:0x020d, B:85:0x0217, B:102:0x0289, B:107:0x029e, B:111:0x02bb, B:115:0x02ce, B:119:0x02e1, B:123:0x02f0, B:125:0x02f6, B:139:0x0328, B:141:0x032e, B:154:0x035b, B:156:0x0361, B:158:0x0367, B:160:0x036d, B:182:0x03bb, B:183:0x03c4, B:185:0x03ca, B:187:0x03d2, B:193:0x03e8, B:197:0x03f4, B:202:0x0403, B:206:0x0417, B:201:0x03fe, B:196:0x03f0, B:164:0x037b, B:168:0x0387, B:172:0x0393, B:176:0x039f, B:181:0x03b4, B:180:0x03ab, B:175:0x039b, B:171:0x038f, B:167:0x0383, B:145:0x0338, B:149:0x0348, B:153:0x0354, B:152:0x0350, B:148:0x0340, B:129:0x0302, B:133:0x0312, B:138:0x0321, B:137:0x031c, B:132:0x030a, B:122:0x02ea, B:118:0x02d7, B:114:0x02c4, B:110:0x02b1, B:106:0x0295, B:51:0x0187, B:55:0x0193, B:60:0x01a6, B:59:0x019d, B:54:0x018f, B:42:0x0162, B:38:0x0153, B:30:0x013b, B:34:0x0144, B:27:0x012e, B:23:0x0117, B:18:0x0107, B:14:0x00f8, B:10:0x00e9), top: B:224:0x0019 }] */
            /* JADX WARN: Code duplicated, block: B:174:0x0399  */
            /* JADX WARN: Code duplicated, block: B:175:0x039b A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:4:0x0019, B:5:0x00da, B:7:0x00e0, B:11:0x00ef, B:15:0x00fe, B:19:0x010d, B:24:0x011c, B:35:0x014a, B:39:0x0159, B:43:0x016c, B:45:0x0176, B:61:0x01ad, B:63:0x01b3, B:65:0x01b9, B:67:0x01c1, B:69:0x01c9, B:71:0x01d1, B:73:0x01db, B:75:0x01e5, B:77:0x01ef, B:79:0x01f9, B:81:0x0203, B:83:0x020d, B:85:0x0217, B:102:0x0289, B:107:0x029e, B:111:0x02bb, B:115:0x02ce, B:119:0x02e1, B:123:0x02f0, B:125:0x02f6, B:139:0x0328, B:141:0x032e, B:154:0x035b, B:156:0x0361, B:158:0x0367, B:160:0x036d, B:182:0x03bb, B:183:0x03c4, B:185:0x03ca, B:187:0x03d2, B:193:0x03e8, B:197:0x03f4, B:202:0x0403, B:206:0x0417, B:201:0x03fe, B:196:0x03f0, B:164:0x037b, B:168:0x0387, B:172:0x0393, B:176:0x039f, B:181:0x03b4, B:180:0x03ab, B:175:0x039b, B:171:0x038f, B:167:0x0383, B:145:0x0338, B:149:0x0348, B:153:0x0354, B:152:0x0350, B:148:0x0340, B:129:0x0302, B:133:0x0312, B:138:0x0321, B:137:0x031c, B:132:0x030a, B:122:0x02ea, B:118:0x02d7, B:114:0x02c4, B:110:0x02b1, B:106:0x0295, B:51:0x0187, B:55:0x0193, B:60:0x01a6, B:59:0x019d, B:54:0x018f, B:42:0x0162, B:38:0x0153, B:30:0x013b, B:34:0x0144, B:27:0x012e, B:23:0x0117, B:18:0x0107, B:14:0x00f8, B:10:0x00e9), top: B:224:0x0019 }] */
            /* JADX WARN: Code duplicated, block: B:178:0x03a5  */
            /* JADX WARN: Code duplicated, block: B:180:0x03ab A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:4:0x0019, B:5:0x00da, B:7:0x00e0, B:11:0x00ef, B:15:0x00fe, B:19:0x010d, B:24:0x011c, B:35:0x014a, B:39:0x0159, B:43:0x016c, B:45:0x0176, B:61:0x01ad, B:63:0x01b3, B:65:0x01b9, B:67:0x01c1, B:69:0x01c9, B:71:0x01d1, B:73:0x01db, B:75:0x01e5, B:77:0x01ef, B:79:0x01f9, B:81:0x0203, B:83:0x020d, B:85:0x0217, B:102:0x0289, B:107:0x029e, B:111:0x02bb, B:115:0x02ce, B:119:0x02e1, B:123:0x02f0, B:125:0x02f6, B:139:0x0328, B:141:0x032e, B:154:0x035b, B:156:0x0361, B:158:0x0367, B:160:0x036d, B:182:0x03bb, B:183:0x03c4, B:185:0x03ca, B:187:0x03d2, B:193:0x03e8, B:197:0x03f4, B:202:0x0403, B:206:0x0417, B:201:0x03fe, B:196:0x03f0, B:164:0x037b, B:168:0x0387, B:172:0x0393, B:176:0x039f, B:181:0x03b4, B:180:0x03ab, B:175:0x039b, B:171:0x038f, B:167:0x0383, B:145:0x0338, B:149:0x0348, B:153:0x0354, B:152:0x0350, B:148:0x0340, B:129:0x0302, B:133:0x0312, B:138:0x0321, B:137:0x031c, B:132:0x030a, B:122:0x02ea, B:118:0x02d7, B:114:0x02c4, B:110:0x02b1, B:106:0x0295, B:51:0x0187, B:55:0x0193, B:60:0x01a6, B:59:0x019d, B:54:0x018f, B:42:0x0162, B:38:0x0153, B:30:0x013b, B:34:0x0144, B:27:0x012e, B:23:0x0117, B:18:0x0107, B:14:0x00f8, B:10:0x00e9), top: B:224:0x0019 }] */
            /* JADX WARN: Code duplicated, block: B:185:0x03ca A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:4:0x0019, B:5:0x00da, B:7:0x00e0, B:11:0x00ef, B:15:0x00fe, B:19:0x010d, B:24:0x011c, B:35:0x014a, B:39:0x0159, B:43:0x016c, B:45:0x0176, B:61:0x01ad, B:63:0x01b3, B:65:0x01b9, B:67:0x01c1, B:69:0x01c9, B:71:0x01d1, B:73:0x01db, B:75:0x01e5, B:77:0x01ef, B:79:0x01f9, B:81:0x0203, B:83:0x020d, B:85:0x0217, B:102:0x0289, B:107:0x029e, B:111:0x02bb, B:115:0x02ce, B:119:0x02e1, B:123:0x02f0, B:125:0x02f6, B:139:0x0328, B:141:0x032e, B:154:0x035b, B:156:0x0361, B:158:0x0367, B:160:0x036d, B:182:0x03bb, B:183:0x03c4, B:185:0x03ca, B:187:0x03d2, B:193:0x03e8, B:197:0x03f4, B:202:0x0403, B:206:0x0417, B:201:0x03fe, B:196:0x03f0, B:164:0x037b, B:168:0x0387, B:172:0x0393, B:176:0x039f, B:181:0x03b4, B:180:0x03ab, B:175:0x039b, B:171:0x038f, B:167:0x0383, B:145:0x0338, B:149:0x0348, B:153:0x0354, B:152:0x0350, B:148:0x0340, B:129:0x0302, B:133:0x0312, B:138:0x0321, B:137:0x031c, B:132:0x030a, B:122:0x02ea, B:118:0x02d7, B:114:0x02c4, B:110:0x02b1, B:106:0x0295, B:51:0x0187, B:55:0x0193, B:60:0x01a6, B:59:0x019d, B:54:0x018f, B:42:0x0162, B:38:0x0153, B:30:0x013b, B:34:0x0144, B:27:0x012e, B:23:0x0117, B:18:0x0107, B:14:0x00f8, B:10:0x00e9), top: B:224:0x0019 }] */
            /* JADX WARN: Code duplicated, block: B:187:0x03d2 A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:4:0x0019, B:5:0x00da, B:7:0x00e0, B:11:0x00ef, B:15:0x00fe, B:19:0x010d, B:24:0x011c, B:35:0x014a, B:39:0x0159, B:43:0x016c, B:45:0x0176, B:61:0x01ad, B:63:0x01b3, B:65:0x01b9, B:67:0x01c1, B:69:0x01c9, B:71:0x01d1, B:73:0x01db, B:75:0x01e5, B:77:0x01ef, B:79:0x01f9, B:81:0x0203, B:83:0x020d, B:85:0x0217, B:102:0x0289, B:107:0x029e, B:111:0x02bb, B:115:0x02ce, B:119:0x02e1, B:123:0x02f0, B:125:0x02f6, B:139:0x0328, B:141:0x032e, B:154:0x035b, B:156:0x0361, B:158:0x0367, B:160:0x036d, B:182:0x03bb, B:183:0x03c4, B:185:0x03ca, B:187:0x03d2, B:193:0x03e8, B:197:0x03f4, B:202:0x0403, B:206:0x0417, B:201:0x03fe, B:196:0x03f0, B:164:0x037b, B:168:0x0387, B:172:0x0393, B:176:0x039f, B:181:0x03b4, B:180:0x03ab, B:175:0x039b, B:171:0x038f, B:167:0x0383, B:145:0x0338, B:149:0x0348, B:153:0x0354, B:152:0x0350, B:148:0x0340, B:129:0x0302, B:133:0x0312, B:138:0x0321, B:137:0x031c, B:132:0x030a, B:122:0x02ea, B:118:0x02d7, B:114:0x02c4, B:110:0x02b1, B:106:0x0295, B:51:0x0187, B:55:0x0193, B:60:0x01a6, B:59:0x019d, B:54:0x018f, B:42:0x0162, B:38:0x0153, B:30:0x013b, B:34:0x0144, B:27:0x012e, B:23:0x0117, B:18:0x0107, B:14:0x00f8, B:10:0x00e9), top: B:224:0x0019 }] */
            /* JADX WARN: Code duplicated, block: B:189:0x03da  */
            /* JADX WARN: Code duplicated, block: B:190:0x03db  */
            /* JADX WARN: Code duplicated, block: B:192:0x03e5  */
            /* JADX WARN: Code duplicated, block: B:195:0x03ee  */
            /* JADX WARN: Code duplicated, block: B:196:0x03f0 A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:4:0x0019, B:5:0x00da, B:7:0x00e0, B:11:0x00ef, B:15:0x00fe, B:19:0x010d, B:24:0x011c, B:35:0x014a, B:39:0x0159, B:43:0x016c, B:45:0x0176, B:61:0x01ad, B:63:0x01b3, B:65:0x01b9, B:67:0x01c1, B:69:0x01c9, B:71:0x01d1, B:73:0x01db, B:75:0x01e5, B:77:0x01ef, B:79:0x01f9, B:81:0x0203, B:83:0x020d, B:85:0x0217, B:102:0x0289, B:107:0x029e, B:111:0x02bb, B:115:0x02ce, B:119:0x02e1, B:123:0x02f0, B:125:0x02f6, B:139:0x0328, B:141:0x032e, B:154:0x035b, B:156:0x0361, B:158:0x0367, B:160:0x036d, B:182:0x03bb, B:183:0x03c4, B:185:0x03ca, B:187:0x03d2, B:193:0x03e8, B:197:0x03f4, B:202:0x0403, B:206:0x0417, B:201:0x03fe, B:196:0x03f0, B:164:0x037b, B:168:0x0387, B:172:0x0393, B:176:0x039f, B:181:0x03b4, B:180:0x03ab, B:175:0x039b, B:171:0x038f, B:167:0x0383, B:145:0x0338, B:149:0x0348, B:153:0x0354, B:152:0x0350, B:148:0x0340, B:129:0x0302, B:133:0x0312, B:138:0x0321, B:137:0x031c, B:132:0x030a, B:122:0x02ea, B:118:0x02d7, B:114:0x02c4, B:110:0x02b1, B:106:0x0295, B:51:0x0187, B:55:0x0193, B:60:0x01a6, B:59:0x019d, B:54:0x018f, B:42:0x0162, B:38:0x0153, B:30:0x013b, B:34:0x0144, B:27:0x012e, B:23:0x0117, B:18:0x0107, B:14:0x00f8, B:10:0x00e9), top: B:224:0x0019 }] */
            /* JADX WARN: Code duplicated, block: B:199:0x03fa  */
            /* JADX WARN: Code duplicated, block: B:201:0x03fe A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:4:0x0019, B:5:0x00da, B:7:0x00e0, B:11:0x00ef, B:15:0x00fe, B:19:0x010d, B:24:0x011c, B:35:0x014a, B:39:0x0159, B:43:0x016c, B:45:0x0176, B:61:0x01ad, B:63:0x01b3, B:65:0x01b9, B:67:0x01c1, B:69:0x01c9, B:71:0x01d1, B:73:0x01db, B:75:0x01e5, B:77:0x01ef, B:79:0x01f9, B:81:0x0203, B:83:0x020d, B:85:0x0217, B:102:0x0289, B:107:0x029e, B:111:0x02bb, B:115:0x02ce, B:119:0x02e1, B:123:0x02f0, B:125:0x02f6, B:139:0x0328, B:141:0x032e, B:154:0x035b, B:156:0x0361, B:158:0x0367, B:160:0x036d, B:182:0x03bb, B:183:0x03c4, B:185:0x03ca, B:187:0x03d2, B:193:0x03e8, B:197:0x03f4, B:202:0x0403, B:206:0x0417, B:201:0x03fe, B:196:0x03f0, B:164:0x037b, B:168:0x0387, B:172:0x0393, B:176:0x039f, B:181:0x03b4, B:180:0x03ab, B:175:0x039b, B:171:0x038f, B:167:0x0383, B:145:0x0338, B:149:0x0348, B:153:0x0354, B:152:0x0350, B:148:0x0340, B:129:0x0302, B:133:0x0312, B:138:0x0321, B:137:0x031c, B:132:0x030a, B:122:0x02ea, B:118:0x02d7, B:114:0x02c4, B:110:0x02b1, B:106:0x0295, B:51:0x0187, B:55:0x0193, B:60:0x01a6, B:59:0x019d, B:54:0x018f, B:42:0x0162, B:38:0x0153, B:30:0x013b, B:34:0x0144, B:27:0x012e, B:23:0x0117, B:18:0x0107, B:14:0x00f8, B:10:0x00e9), top: B:224:0x0019 }] */
            /* JADX WARN: Code duplicated, block: B:204:0x0413  */
            /* JADX WARN: Code duplicated, block: B:206:0x0417 A[Catch: all -> 0x0182, TRY_LEAVE, TryCatch #1 {all -> 0x0182, blocks: (B:4:0x0019, B:5:0x00da, B:7:0x00e0, B:11:0x00ef, B:15:0x00fe, B:19:0x010d, B:24:0x011c, B:35:0x014a, B:39:0x0159, B:43:0x016c, B:45:0x0176, B:61:0x01ad, B:63:0x01b3, B:65:0x01b9, B:67:0x01c1, B:69:0x01c9, B:71:0x01d1, B:73:0x01db, B:75:0x01e5, B:77:0x01ef, B:79:0x01f9, B:81:0x0203, B:83:0x020d, B:85:0x0217, B:102:0x0289, B:107:0x029e, B:111:0x02bb, B:115:0x02ce, B:119:0x02e1, B:123:0x02f0, B:125:0x02f6, B:139:0x0328, B:141:0x032e, B:154:0x035b, B:156:0x0361, B:158:0x0367, B:160:0x036d, B:182:0x03bb, B:183:0x03c4, B:185:0x03ca, B:187:0x03d2, B:193:0x03e8, B:197:0x03f4, B:202:0x0403, B:206:0x0417, B:201:0x03fe, B:196:0x03f0, B:164:0x037b, B:168:0x0387, B:172:0x0393, B:176:0x039f, B:181:0x03b4, B:180:0x03ab, B:175:0x039b, B:171:0x038f, B:167:0x0383, B:145:0x0338, B:149:0x0348, B:153:0x0354, B:152:0x0350, B:148:0x0340, B:129:0x0302, B:133:0x0312, B:138:0x0321, B:137:0x031c, B:132:0x030a, B:122:0x02ea, B:118:0x02d7, B:114:0x02c4, B:110:0x02b1, B:106:0x0295, B:51:0x0187, B:55:0x0193, B:60:0x01a6, B:59:0x019d, B:54:0x018f, B:42:0x0162, B:38:0x0153, B:30:0x013b, B:34:0x0144, B:27:0x012e, B:23:0x0117, B:18:0x0107, B:14:0x00f8, B:10:0x00e9), top: B:224:0x0019 }] */
            @Override // java.util.concurrent.Callable
            public List<HomeScreenOrder> call() throws Exception {
                Cursor cursor;
                Boolean boolValueOf;
                CrewMember crewMember;
                int i;
                int i2;
                int i3;
                int i4;
                int i5;
                int i6;
                int i7;
                int i8;
                int i9;
                int i10;
                int i11;
                int i12;
                int i13;
                int i14;
                int i15;
                int i16;
                int i17;
                FinancialInfo financialInfo;
                int i18;
                int i19;
                PurchaseDetails purchaseDetails;
                String string;
                String string2;
                Long lValueOf;
                String string3;
                Double dValueOf;
                Double dValueOf2;
                Double dValueOf3;
                String string4;
                Double dValueOf4;
                String string5;
                AdditionalGratuity additionalGratuity;
                Double dValueOf5;
                String string6;
                AutoGratuity autoGratuity;
                String string7;
                String string8;
                String string9;
                String string10;
                MediaData mediaData;
                FolioHomeScreenOrderDao_Impl.this.__db.beginTransaction();
                try {
                    Cursor cursorQuery = DBUtil.query(FolioHomeScreenOrderDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                    try {
                        int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "expireTime");
                        int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "personName");
                        int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cabin");
                        int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ledgerDetails");
                        int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "gratuityEligible");
                        int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "orderId");
                        int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "personId");
                        int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, AnalyticsConstants.EVENT_ID);
                        int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "crewMember_employeeName");
                        int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "crewMember_employeeNo");
                        int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "financialInfo_gratuityOptions");
                        int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "financialInfo_subTotal");
                        int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "financialInfo_tax");
                        int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "financialInfo_totalCharge");
                        int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "financialInfo_type");
                        int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "financialInfo_additionalGratuity_amount");
                        int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "financialInfo_additionalGratuity_name");
                        int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "financialInfo_autoGratuity_amount");
                        int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "financialInfo_autoGratuity_name");
                        int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "financialInfo_gratuityHeaderMedia_title");
                        int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "financialInfo_gratuityHeaderMedia_type");
                        int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "financialInfo_gratuityHeaderMedia_url");
                        int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "financialInfo_gratuityHeaderMedia_alt");
                        int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "purchaseDetails_description");
                        int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "purchaseDetails_itemDetails");
                        int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "purchaseDetails_serviceTime");
                        int i20 = columnIndexOrThrow13;
                        ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                        while (cursorQuery.moveToNext()) {
                            String string11 = cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow);
                            String string12 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                            String string13 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                            int i21 = columnIndexOrThrow;
                            List<LedgerDetails> listFromLedgerDetailsString = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromLedgerDetailsString(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                            Integer numValueOf = cursorQuery.isNull(columnIndexOrThrow5) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow5));
                            if (numValueOf == null) {
                                boolValueOf = null;
                            } else {
                                boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                            }
                            String string14 = cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6);
                            Long lValueOf2 = cursorQuery.isNull(columnIndexOrThrow7) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow7));
                            int i22 = cursorQuery.getInt(columnIndexOrThrow8);
                            if (cursorQuery.isNull(columnIndexOrThrow9) && cursorQuery.isNull(columnIndexOrThrow10)) {
                                crewMember = null;
                            } else {
                                crewMember = new CrewMember(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9), cursorQuery.isNull(columnIndexOrThrow10) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow10)));
                            }
                            try {
                                if (cursorQuery.isNull(columnIndexOrThrow11) && cursorQuery.isNull(columnIndexOrThrow12)) {
                                    i20 = i20;
                                    if (cursorQuery.isNull(i20)) {
                                        i = columnIndexOrThrow14;
                                        if (cursorQuery.isNull(i)) {
                                            i2 = columnIndexOrThrow15;
                                            if (cursorQuery.isNull(i2)) {
                                                i3 = columnIndexOrThrow3;
                                                i5 = columnIndexOrThrow16;
                                                if (cursorQuery.isNull(i5)) {
                                                    i4 = columnIndexOrThrow4;
                                                    i6 = columnIndexOrThrow17;
                                                    if (cursorQuery.isNull(i6)) {
                                                        i7 = columnIndexOrThrow5;
                                                        i9 = columnIndexOrThrow18;
                                                        if (cursorQuery.isNull(i9)) {
                                                            i8 = columnIndexOrThrow6;
                                                            i10 = columnIndexOrThrow19;
                                                            if (cursorQuery.isNull(i10)) {
                                                                i11 = columnIndexOrThrow7;
                                                                i13 = columnIndexOrThrow20;
                                                                if (cursorQuery.isNull(i13)) {
                                                                    i12 = columnIndexOrThrow8;
                                                                    i14 = columnIndexOrThrow21;
                                                                    if (cursorQuery.isNull(i14)) {
                                                                        i15 = columnIndexOrThrow9;
                                                                        i16 = columnIndexOrThrow22;
                                                                        if (cursorQuery.isNull(i16)) {
                                                                            columnIndexOrThrow10 = columnIndexOrThrow10;
                                                                            i17 = columnIndexOrThrow23;
                                                                            if (cursorQuery.isNull(i17)) {
                                                                                i20 = i20;
                                                                                i = i;
                                                                                i2 = i2;
                                                                                columnIndexOrThrow11 = columnIndexOrThrow11;
                                                                                financialInfo = null;
                                                                            } else {
                                                                                if (cursorQuery.isNull(columnIndexOrThrow11)) {
                                                                                    string3 = null;
                                                                                } else {
                                                                                    string3 = cursorQuery.getString(columnIndexOrThrow11);
                                                                                }
                                                                                List<GratuityOption> listFromGratuityOptionString = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromGratuityOptionString(string3);
                                                                                if (cursorQuery.isNull(columnIndexOrThrow12)) {
                                                                                    dValueOf = null;
                                                                                } else {
                                                                                    dValueOf = Double.valueOf(cursorQuery.getDouble(columnIndexOrThrow12));
                                                                                }
                                                                                if (cursorQuery.isNull(i20)) {
                                                                                    dValueOf2 = null;
                                                                                } else {
                                                                                    dValueOf2 = Double.valueOf(cursorQuery.getDouble(i20));
                                                                                }
                                                                                if (cursorQuery.isNull(i)) {
                                                                                    dValueOf3 = null;
                                                                                } else {
                                                                                    dValueOf3 = Double.valueOf(cursorQuery.getDouble(i));
                                                                                }
                                                                                if (cursorQuery.isNull(i2)) {
                                                                                    string4 = null;
                                                                                } else {
                                                                                    string4 = cursorQuery.getString(i2);
                                                                                }
                                                                                if (cursorQuery.isNull(i5) || !cursorQuery.isNull(i6)) {
                                                                                    if (cursorQuery.isNull(i5)) {
                                                                                        dValueOf4 = null;
                                                                                    } else {
                                                                                        dValueOf4 = Double.valueOf(cursorQuery.getDouble(i5));
                                                                                    }
                                                                                    if (cursorQuery.isNull(i6)) {
                                                                                        string5 = null;
                                                                                    } else {
                                                                                        string5 = cursorQuery.getString(i6);
                                                                                    }
                                                                                    additionalGratuity = new AdditionalGratuity(dValueOf4, string5);
                                                                                } else {
                                                                                    additionalGratuity = null;
                                                                                }
                                                                                if (cursorQuery.isNull(i9) || !cursorQuery.isNull(i10)) {
                                                                                    if (cursorQuery.isNull(i9)) {
                                                                                        dValueOf5 = null;
                                                                                    } else {
                                                                                        dValueOf5 = Double.valueOf(cursorQuery.getDouble(i9));
                                                                                    }
                                                                                    if (cursorQuery.isNull(i10)) {
                                                                                        string6 = null;
                                                                                    } else {
                                                                                        string6 = cursorQuery.getString(i10);
                                                                                    }
                                                                                    autoGratuity = new AutoGratuity(dValueOf5, string6);
                                                                                } else {
                                                                                    autoGratuity = null;
                                                                                }
                                                                                if (!cursorQuery.isNull(i13) && cursorQuery.isNull(i14) && cursorQuery.isNull(i16) && cursorQuery.isNull(i17)) {
                                                                                    i = i;
                                                                                    mediaData = null;
                                                                                } else {
                                                                                    if (cursorQuery.isNull(i13)) {
                                                                                        string7 = null;
                                                                                    } else {
                                                                                        string7 = cursorQuery.getString(i13);
                                                                                    }
                                                                                    if (cursorQuery.isNull(i14)) {
                                                                                        string8 = null;
                                                                                    } else {
                                                                                        string8 = cursorQuery.getString(i14);
                                                                                    }
                                                                                    if (cursorQuery.isNull(i16)) {
                                                                                        string9 = null;
                                                                                    } else {
                                                                                        string9 = cursorQuery.getString(i16);
                                                                                    }
                                                                                    if (cursorQuery.isNull(i17)) {
                                                                                        string10 = null;
                                                                                    } else {
                                                                                        string10 = cursorQuery.getString(i17);
                                                                                    }
                                                                                    mediaData = new MediaData(string7, string8, string9, string10);
                                                                                }
                                                                                financialInfo = new FinancialInfo(additionalGratuity, autoGratuity, mediaData, listFromGratuityOptionString, dValueOf, dValueOf2, dValueOf3, string4);
                                                                            }
                                                                        }
                                                                    }
                                                                    columnIndexOrThrow24 = columnIndexOrThrow24;
                                                                    if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                                                        i18 = columnIndexOrThrow25;
                                                                        if (cursorQuery.isNull(i18)) {
                                                                            i19 = columnIndexOrThrow26;
                                                                            if (cursorQuery.isNull(i19)) {
                                                                                cursor = cursorQuery;
                                                                                purchaseDetails = null;
                                                                            }
                                                                            ArrayList arrayList2 = arrayList;
                                                                            arrayList2.add(new HomeScreenOrder(crewMember, string11, string12, string13, financialInfo, listFromLedgerDetailsString, boolValueOf, string14, purchaseDetails, lValueOf2, i22));
                                                                            columnIndexOrThrow26 = i19;
                                                                            columnIndexOrThrow22 = i16;
                                                                            columnIndexOrThrow9 = i15;
                                                                            columnIndexOrThrow11 = columnIndexOrThrow11;
                                                                            columnIndexOrThrow = i21;
                                                                            columnIndexOrThrow2 = columnIndexOrThrow2;
                                                                            arrayList = arrayList2;
                                                                            columnIndexOrThrow20 = i13;
                                                                            columnIndexOrThrow23 = i17;
                                                                            columnIndexOrThrow7 = i11;
                                                                            columnIndexOrThrow10 = columnIndexOrThrow10;
                                                                            cursorQuery = cursor;
                                                                            columnIndexOrThrow25 = i18;
                                                                            columnIndexOrThrow18 = i9;
                                                                            columnIndexOrThrow21 = i14;
                                                                            columnIndexOrThrow5 = i7;
                                                                            columnIndexOrThrow8 = i12;
                                                                            columnIndexOrThrow16 = i5;
                                                                            columnIndexOrThrow19 = i10;
                                                                            columnIndexOrThrow3 = i3;
                                                                            columnIndexOrThrow6 = i8;
                                                                            columnIndexOrThrow14 = i;
                                                                            columnIndexOrThrow17 = i6;
                                                                            columnIndexOrThrow4 = i4;
                                                                            columnIndexOrThrow15 = i2;
                                                                        }
                                                                        if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                                                            string = null;
                                                                        } else {
                                                                            string = cursorQuery.getString(columnIndexOrThrow24);
                                                                        }
                                                                        if (cursorQuery.isNull(i18)) {
                                                                            string2 = null;
                                                                        } else {
                                                                            string2 = cursorQuery.getString(i18);
                                                                        }
                                                                        List<ItemDetail> listFromItemDetailString = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromItemDetailString(string2);
                                                                        if (cursorQuery.isNull(i19)) {
                                                                            lValueOf = null;
                                                                        } else {
                                                                            lValueOf = Long.valueOf(cursorQuery.getLong(i19));
                                                                        }
                                                                        cursor = cursorQuery;
                                                                        purchaseDetails = new PurchaseDetails(string, listFromItemDetailString, FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromTimestamp(lValueOf));
                                                                        ArrayList arrayList3 = arrayList;
                                                                        arrayList3.add(new HomeScreenOrder(crewMember, string11, string12, string13, financialInfo, listFromLedgerDetailsString, boolValueOf, string14, purchaseDetails, lValueOf2, i22));
                                                                        columnIndexOrThrow26 = i19;
                                                                        columnIndexOrThrow22 = i16;
                                                                        columnIndexOrThrow9 = i15;
                                                                        columnIndexOrThrow11 = columnIndexOrThrow11;
                                                                        columnIndexOrThrow = i21;
                                                                        columnIndexOrThrow2 = columnIndexOrThrow2;
                                                                        arrayList = arrayList3;
                                                                        columnIndexOrThrow20 = i13;
                                                                        columnIndexOrThrow23 = i17;
                                                                        columnIndexOrThrow7 = i11;
                                                                        columnIndexOrThrow10 = columnIndexOrThrow10;
                                                                        cursorQuery = cursor;
                                                                        columnIndexOrThrow25 = i18;
                                                                        columnIndexOrThrow18 = i9;
                                                                        columnIndexOrThrow21 = i14;
                                                                        columnIndexOrThrow5 = i7;
                                                                        columnIndexOrThrow8 = i12;
                                                                        columnIndexOrThrow16 = i5;
                                                                        columnIndexOrThrow19 = i10;
                                                                        columnIndexOrThrow3 = i3;
                                                                        columnIndexOrThrow6 = i8;
                                                                        columnIndexOrThrow14 = i;
                                                                        columnIndexOrThrow17 = i6;
                                                                        columnIndexOrThrow4 = i4;
                                                                        columnIndexOrThrow15 = i2;
                                                                    } else {
                                                                        i18 = columnIndexOrThrow25;
                                                                    }
                                                                    i19 = columnIndexOrThrow26;
                                                                    if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                                                        string = null;
                                                                    } else {
                                                                        string = cursorQuery.getString(columnIndexOrThrow24);
                                                                    }
                                                                    if (cursorQuery.isNull(i18)) {
                                                                        string2 = null;
                                                                    } else {
                                                                        string2 = cursorQuery.getString(i18);
                                                                    }
                                                                    List<ItemDetail> listFromItemDetailString2 = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromItemDetailString(string2);
                                                                    if (cursorQuery.isNull(i19)) {
                                                                        lValueOf = null;
                                                                    } else {
                                                                        lValueOf = Long.valueOf(cursorQuery.getLong(i19));
                                                                    }
                                                                    cursor = cursorQuery;
                                                                    purchaseDetails = new PurchaseDetails(string, listFromItemDetailString2, FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromTimestamp(lValueOf));
                                                                    ArrayList arrayList4 = arrayList;
                                                                    arrayList4.add(new HomeScreenOrder(crewMember, string11, string12, string13, financialInfo, listFromLedgerDetailsString, boolValueOf, string14, purchaseDetails, lValueOf2, i22));
                                                                    columnIndexOrThrow26 = i19;
                                                                    columnIndexOrThrow22 = i16;
                                                                    columnIndexOrThrow9 = i15;
                                                                    columnIndexOrThrow11 = columnIndexOrThrow11;
                                                                    columnIndexOrThrow = i21;
                                                                    columnIndexOrThrow2 = columnIndexOrThrow2;
                                                                    arrayList = arrayList4;
                                                                    columnIndexOrThrow20 = i13;
                                                                    columnIndexOrThrow23 = i17;
                                                                    columnIndexOrThrow7 = i11;
                                                                    columnIndexOrThrow10 = columnIndexOrThrow10;
                                                                    cursorQuery = cursor;
                                                                    columnIndexOrThrow25 = i18;
                                                                    columnIndexOrThrow18 = i9;
                                                                    columnIndexOrThrow21 = i14;
                                                                    columnIndexOrThrow5 = i7;
                                                                    columnIndexOrThrow8 = i12;
                                                                    columnIndexOrThrow16 = i5;
                                                                    columnIndexOrThrow19 = i10;
                                                                    columnIndexOrThrow3 = i3;
                                                                    columnIndexOrThrow6 = i8;
                                                                    columnIndexOrThrow14 = i;
                                                                    columnIndexOrThrow17 = i6;
                                                                    columnIndexOrThrow4 = i4;
                                                                    columnIndexOrThrow15 = i2;
                                                                }
                                                                i17 = columnIndexOrThrow23;
                                                                if (cursorQuery.isNull(columnIndexOrThrow11)) {
                                                                    string3 = null;
                                                                } else {
                                                                    string3 = cursorQuery.getString(columnIndexOrThrow11);
                                                                }
                                                                List<GratuityOption> listFromGratuityOptionString2 = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromGratuityOptionString(string3);
                                                                if (cursorQuery.isNull(columnIndexOrThrow12)) {
                                                                    dValueOf = null;
                                                                } else {
                                                                    dValueOf = Double.valueOf(cursorQuery.getDouble(columnIndexOrThrow12));
                                                                }
                                                                if (cursorQuery.isNull(i20)) {
                                                                    dValueOf2 = null;
                                                                } else {
                                                                    dValueOf2 = Double.valueOf(cursorQuery.getDouble(i20));
                                                                }
                                                                if (cursorQuery.isNull(i)) {
                                                                    dValueOf3 = null;
                                                                } else {
                                                                    dValueOf3 = Double.valueOf(cursorQuery.getDouble(i));
                                                                }
                                                                if (cursorQuery.isNull(i2)) {
                                                                    string4 = null;
                                                                } else {
                                                                    string4 = cursorQuery.getString(i2);
                                                                }
                                                                if (cursorQuery.isNull(i5)) {
                                                                    if (cursorQuery.isNull(i5)) {
                                                                        dValueOf4 = null;
                                                                    } else {
                                                                        dValueOf4 = Double.valueOf(cursorQuery.getDouble(i5));
                                                                    }
                                                                    if (cursorQuery.isNull(i6)) {
                                                                        string5 = null;
                                                                    } else {
                                                                        string5 = cursorQuery.getString(i6);
                                                                    }
                                                                    additionalGratuity = new AdditionalGratuity(dValueOf4, string5);
                                                                } else {
                                                                    if (cursorQuery.isNull(i5)) {
                                                                        dValueOf4 = null;
                                                                    } else {
                                                                        dValueOf4 = Double.valueOf(cursorQuery.getDouble(i5));
                                                                    }
                                                                    if (cursorQuery.isNull(i6)) {
                                                                        string5 = null;
                                                                    } else {
                                                                        string5 = cursorQuery.getString(i6);
                                                                    }
                                                                    additionalGratuity = new AdditionalGratuity(dValueOf4, string5);
                                                                }
                                                                if (cursorQuery.isNull(i9)) {
                                                                    if (cursorQuery.isNull(i9)) {
                                                                        dValueOf5 = null;
                                                                    } else {
                                                                        dValueOf5 = Double.valueOf(cursorQuery.getDouble(i9));
                                                                    }
                                                                    if (cursorQuery.isNull(i10)) {
                                                                        string6 = null;
                                                                    } else {
                                                                        string6 = cursorQuery.getString(i10);
                                                                    }
                                                                    autoGratuity = new AutoGratuity(dValueOf5, string6);
                                                                } else {
                                                                    if (cursorQuery.isNull(i9)) {
                                                                        dValueOf5 = null;
                                                                    } else {
                                                                        dValueOf5 = Double.valueOf(cursorQuery.getDouble(i9));
                                                                    }
                                                                    if (cursorQuery.isNull(i10)) {
                                                                        string6 = null;
                                                                    } else {
                                                                        string6 = cursorQuery.getString(i10);
                                                                    }
                                                                    autoGratuity = new AutoGratuity(dValueOf5, string6);
                                                                }
                                                                if (!cursorQuery.isNull(i13)) {
                                                                    if (cursorQuery.isNull(i13)) {
                                                                        string7 = null;
                                                                    } else {
                                                                        string7 = cursorQuery.getString(i13);
                                                                    }
                                                                    if (cursorQuery.isNull(i14)) {
                                                                        string8 = null;
                                                                    } else {
                                                                        string8 = cursorQuery.getString(i14);
                                                                    }
                                                                    if (cursorQuery.isNull(i16)) {
                                                                        string9 = null;
                                                                    } else {
                                                                        string9 = cursorQuery.getString(i16);
                                                                    }
                                                                    if (cursorQuery.isNull(i17)) {
                                                                        string10 = null;
                                                                    } else {
                                                                        string10 = cursorQuery.getString(i17);
                                                                    }
                                                                    mediaData = new MediaData(string7, string8, string9, string10);
                                                                } else {
                                                                    if (cursorQuery.isNull(i13)) {
                                                                        string7 = null;
                                                                    } else {
                                                                        string7 = cursorQuery.getString(i13);
                                                                    }
                                                                    if (cursorQuery.isNull(i14)) {
                                                                        string8 = null;
                                                                    } else {
                                                                        string8 = cursorQuery.getString(i14);
                                                                    }
                                                                    if (cursorQuery.isNull(i16)) {
                                                                        string9 = null;
                                                                    } else {
                                                                        string9 = cursorQuery.getString(i16);
                                                                    }
                                                                    if (cursorQuery.isNull(i17)) {
                                                                        string10 = null;
                                                                    } else {
                                                                        string10 = cursorQuery.getString(i17);
                                                                    }
                                                                    mediaData = new MediaData(string7, string8, string9, string10);
                                                                }
                                                                financialInfo = new FinancialInfo(additionalGratuity, autoGratuity, mediaData, listFromGratuityOptionString2, dValueOf, dValueOf2, dValueOf3, string4);
                                                                columnIndexOrThrow24 = columnIndexOrThrow24;
                                                                if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                                                    i18 = columnIndexOrThrow25;
                                                                    if (cursorQuery.isNull(i18)) {
                                                                        i19 = columnIndexOrThrow26;
                                                                        if (cursorQuery.isNull(i19)) {
                                                                            cursor = cursorQuery;
                                                                            purchaseDetails = null;
                                                                        }
                                                                        ArrayList arrayList5 = arrayList;
                                                                        arrayList5.add(new HomeScreenOrder(crewMember, string11, string12, string13, financialInfo, listFromLedgerDetailsString, boolValueOf, string14, purchaseDetails, lValueOf2, i22));
                                                                        columnIndexOrThrow26 = i19;
                                                                        columnIndexOrThrow22 = i16;
                                                                        columnIndexOrThrow9 = i15;
                                                                        columnIndexOrThrow11 = columnIndexOrThrow11;
                                                                        columnIndexOrThrow = i21;
                                                                        columnIndexOrThrow2 = columnIndexOrThrow2;
                                                                        arrayList = arrayList5;
                                                                        columnIndexOrThrow20 = i13;
                                                                        columnIndexOrThrow23 = i17;
                                                                        columnIndexOrThrow7 = i11;
                                                                        columnIndexOrThrow10 = columnIndexOrThrow10;
                                                                        cursorQuery = cursor;
                                                                        columnIndexOrThrow25 = i18;
                                                                        columnIndexOrThrow18 = i9;
                                                                        columnIndexOrThrow21 = i14;
                                                                        columnIndexOrThrow5 = i7;
                                                                        columnIndexOrThrow8 = i12;
                                                                        columnIndexOrThrow16 = i5;
                                                                        columnIndexOrThrow19 = i10;
                                                                        columnIndexOrThrow3 = i3;
                                                                        columnIndexOrThrow6 = i8;
                                                                        columnIndexOrThrow14 = i;
                                                                        columnIndexOrThrow17 = i6;
                                                                        columnIndexOrThrow4 = i4;
                                                                        columnIndexOrThrow15 = i2;
                                                                    }
                                                                    if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                                                        string = null;
                                                                    } else {
                                                                        string = cursorQuery.getString(columnIndexOrThrow24);
                                                                    }
                                                                    if (cursorQuery.isNull(i18)) {
                                                                        string2 = null;
                                                                    } else {
                                                                        string2 = cursorQuery.getString(i18);
                                                                    }
                                                                    List<ItemDetail> listFromItemDetailString3 = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromItemDetailString(string2);
                                                                    if (cursorQuery.isNull(i19)) {
                                                                        lValueOf = null;
                                                                    } else {
                                                                        lValueOf = Long.valueOf(cursorQuery.getLong(i19));
                                                                    }
                                                                    cursor = cursorQuery;
                                                                    purchaseDetails = new PurchaseDetails(string, listFromItemDetailString3, FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromTimestamp(lValueOf));
                                                                    ArrayList arrayList6 = arrayList;
                                                                    arrayList6.add(new HomeScreenOrder(crewMember, string11, string12, string13, financialInfo, listFromLedgerDetailsString, boolValueOf, string14, purchaseDetails, lValueOf2, i22));
                                                                    columnIndexOrThrow26 = i19;
                                                                    columnIndexOrThrow22 = i16;
                                                                    columnIndexOrThrow9 = i15;
                                                                    columnIndexOrThrow11 = columnIndexOrThrow11;
                                                                    columnIndexOrThrow = i21;
                                                                    columnIndexOrThrow2 = columnIndexOrThrow2;
                                                                    arrayList = arrayList6;
                                                                    columnIndexOrThrow20 = i13;
                                                                    columnIndexOrThrow23 = i17;
                                                                    columnIndexOrThrow7 = i11;
                                                                    columnIndexOrThrow10 = columnIndexOrThrow10;
                                                                    cursorQuery = cursor;
                                                                    columnIndexOrThrow25 = i18;
                                                                    columnIndexOrThrow18 = i9;
                                                                    columnIndexOrThrow21 = i14;
                                                                    columnIndexOrThrow5 = i7;
                                                                    columnIndexOrThrow8 = i12;
                                                                    columnIndexOrThrow16 = i5;
                                                                    columnIndexOrThrow19 = i10;
                                                                    columnIndexOrThrow3 = i3;
                                                                    columnIndexOrThrow6 = i8;
                                                                    columnIndexOrThrow14 = i;
                                                                    columnIndexOrThrow17 = i6;
                                                                    columnIndexOrThrow4 = i4;
                                                                    columnIndexOrThrow15 = i2;
                                                                } else {
                                                                    i18 = columnIndexOrThrow25;
                                                                }
                                                                i19 = columnIndexOrThrow26;
                                                                if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                                                    string = null;
                                                                } else {
                                                                    string = cursorQuery.getString(columnIndexOrThrow24);
                                                                }
                                                                if (cursorQuery.isNull(i18)) {
                                                                    string2 = null;
                                                                } else {
                                                                    string2 = cursorQuery.getString(i18);
                                                                }
                                                                List<ItemDetail> listFromItemDetailString4 = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromItemDetailString(string2);
                                                                if (cursorQuery.isNull(i19)) {
                                                                    lValueOf = null;
                                                                } else {
                                                                    lValueOf = Long.valueOf(cursorQuery.getLong(i19));
                                                                }
                                                                cursor = cursorQuery;
                                                                purchaseDetails = new PurchaseDetails(string, listFromItemDetailString4, FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromTimestamp(lValueOf));
                                                                ArrayList arrayList7 = arrayList;
                                                                arrayList7.add(new HomeScreenOrder(crewMember, string11, string12, string13, financialInfo, listFromLedgerDetailsString, boolValueOf, string14, purchaseDetails, lValueOf2, i22));
                                                                columnIndexOrThrow26 = i19;
                                                                columnIndexOrThrow22 = i16;
                                                                columnIndexOrThrow9 = i15;
                                                                columnIndexOrThrow11 = columnIndexOrThrow11;
                                                                columnIndexOrThrow = i21;
                                                                columnIndexOrThrow2 = columnIndexOrThrow2;
                                                                arrayList = arrayList7;
                                                                columnIndexOrThrow20 = i13;
                                                                columnIndexOrThrow23 = i17;
                                                                columnIndexOrThrow7 = i11;
                                                                columnIndexOrThrow10 = columnIndexOrThrow10;
                                                                cursorQuery = cursor;
                                                                columnIndexOrThrow25 = i18;
                                                                columnIndexOrThrow18 = i9;
                                                                columnIndexOrThrow21 = i14;
                                                                columnIndexOrThrow5 = i7;
                                                                columnIndexOrThrow8 = i12;
                                                                columnIndexOrThrow16 = i5;
                                                                columnIndexOrThrow19 = i10;
                                                                columnIndexOrThrow3 = i3;
                                                                columnIndexOrThrow6 = i8;
                                                                columnIndexOrThrow14 = i;
                                                                columnIndexOrThrow17 = i6;
                                                                columnIndexOrThrow4 = i4;
                                                                columnIndexOrThrow15 = i2;
                                                            }
                                                            i15 = columnIndexOrThrow9;
                                                            i16 = columnIndexOrThrow22;
                                                            i17 = columnIndexOrThrow23;
                                                            if (cursorQuery.isNull(columnIndexOrThrow11)) {
                                                                string3 = null;
                                                            } else {
                                                                string3 = cursorQuery.getString(columnIndexOrThrow11);
                                                            }
                                                            List<GratuityOption> listFromGratuityOptionString3 = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromGratuityOptionString(string3);
                                                            if (cursorQuery.isNull(columnIndexOrThrow12)) {
                                                                dValueOf = null;
                                                            } else {
                                                                dValueOf = Double.valueOf(cursorQuery.getDouble(columnIndexOrThrow12));
                                                            }
                                                            if (cursorQuery.isNull(i20)) {
                                                                dValueOf2 = null;
                                                            } else {
                                                                dValueOf2 = Double.valueOf(cursorQuery.getDouble(i20));
                                                            }
                                                            if (cursorQuery.isNull(i)) {
                                                                dValueOf3 = null;
                                                            } else {
                                                                dValueOf3 = Double.valueOf(cursorQuery.getDouble(i));
                                                            }
                                                            if (cursorQuery.isNull(i2)) {
                                                                string4 = null;
                                                            } else {
                                                                string4 = cursorQuery.getString(i2);
                                                            }
                                                            if (cursorQuery.isNull(i5)) {
                                                                if (cursorQuery.isNull(i5)) {
                                                                    dValueOf4 = null;
                                                                } else {
                                                                    dValueOf4 = Double.valueOf(cursorQuery.getDouble(i5));
                                                                }
                                                                if (cursorQuery.isNull(i6)) {
                                                                    string5 = null;
                                                                } else {
                                                                    string5 = cursorQuery.getString(i6);
                                                                }
                                                                additionalGratuity = new AdditionalGratuity(dValueOf4, string5);
                                                            } else {
                                                                if (cursorQuery.isNull(i5)) {
                                                                    dValueOf4 = null;
                                                                } else {
                                                                    dValueOf4 = Double.valueOf(cursorQuery.getDouble(i5));
                                                                }
                                                                if (cursorQuery.isNull(i6)) {
                                                                    string5 = null;
                                                                } else {
                                                                    string5 = cursorQuery.getString(i6);
                                                                }
                                                                additionalGratuity = new AdditionalGratuity(dValueOf4, string5);
                                                            }
                                                            if (cursorQuery.isNull(i9)) {
                                                                if (cursorQuery.isNull(i9)) {
                                                                    dValueOf5 = null;
                                                                } else {
                                                                    dValueOf5 = Double.valueOf(cursorQuery.getDouble(i9));
                                                                }
                                                                if (cursorQuery.isNull(i10)) {
                                                                    string6 = null;
                                                                } else {
                                                                    string6 = cursorQuery.getString(i10);
                                                                }
                                                                autoGratuity = new AutoGratuity(dValueOf5, string6);
                                                            } else {
                                                                if (cursorQuery.isNull(i9)) {
                                                                    dValueOf5 = null;
                                                                } else {
                                                                    dValueOf5 = Double.valueOf(cursorQuery.getDouble(i9));
                                                                }
                                                                if (cursorQuery.isNull(i10)) {
                                                                    string6 = null;
                                                                } else {
                                                                    string6 = cursorQuery.getString(i10);
                                                                }
                                                                autoGratuity = new AutoGratuity(dValueOf5, string6);
                                                            }
                                                            if (!cursorQuery.isNull(i13)) {
                                                                if (cursorQuery.isNull(i13)) {
                                                                    string7 = null;
                                                                } else {
                                                                    string7 = cursorQuery.getString(i13);
                                                                }
                                                                if (cursorQuery.isNull(i14)) {
                                                                    string8 = null;
                                                                } else {
                                                                    string8 = cursorQuery.getString(i14);
                                                                }
                                                                if (cursorQuery.isNull(i16)) {
                                                                    string9 = null;
                                                                } else {
                                                                    string9 = cursorQuery.getString(i16);
                                                                }
                                                                if (cursorQuery.isNull(i17)) {
                                                                    string10 = null;
                                                                } else {
                                                                    string10 = cursorQuery.getString(i17);
                                                                }
                                                                mediaData = new MediaData(string7, string8, string9, string10);
                                                            } else {
                                                                if (cursorQuery.isNull(i13)) {
                                                                    string7 = null;
                                                                } else {
                                                                    string7 = cursorQuery.getString(i13);
                                                                }
                                                                if (cursorQuery.isNull(i14)) {
                                                                    string8 = null;
                                                                } else {
                                                                    string8 = cursorQuery.getString(i14);
                                                                }
                                                                if (cursorQuery.isNull(i16)) {
                                                                    string9 = null;
                                                                } else {
                                                                    string9 = cursorQuery.getString(i16);
                                                                }
                                                                if (cursorQuery.isNull(i17)) {
                                                                    string10 = null;
                                                                } else {
                                                                    string10 = cursorQuery.getString(i17);
                                                                }
                                                                mediaData = new MediaData(string7, string8, string9, string10);
                                                            }
                                                            financialInfo = new FinancialInfo(additionalGratuity, autoGratuity, mediaData, listFromGratuityOptionString3, dValueOf, dValueOf2, dValueOf3, string4);
                                                            columnIndexOrThrow24 = columnIndexOrThrow24;
                                                            if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                                                i18 = columnIndexOrThrow25;
                                                                if (cursorQuery.isNull(i18)) {
                                                                    i19 = columnIndexOrThrow26;
                                                                    if (cursorQuery.isNull(i19)) {
                                                                        cursor = cursorQuery;
                                                                        purchaseDetails = null;
                                                                    }
                                                                    ArrayList arrayList8 = arrayList;
                                                                    arrayList8.add(new HomeScreenOrder(crewMember, string11, string12, string13, financialInfo, listFromLedgerDetailsString, boolValueOf, string14, purchaseDetails, lValueOf2, i22));
                                                                    columnIndexOrThrow26 = i19;
                                                                    columnIndexOrThrow22 = i16;
                                                                    columnIndexOrThrow9 = i15;
                                                                    columnIndexOrThrow11 = columnIndexOrThrow11;
                                                                    columnIndexOrThrow = i21;
                                                                    columnIndexOrThrow2 = columnIndexOrThrow2;
                                                                    arrayList = arrayList8;
                                                                    columnIndexOrThrow20 = i13;
                                                                    columnIndexOrThrow23 = i17;
                                                                    columnIndexOrThrow7 = i11;
                                                                    columnIndexOrThrow10 = columnIndexOrThrow10;
                                                                    cursorQuery = cursor;
                                                                    columnIndexOrThrow25 = i18;
                                                                    columnIndexOrThrow18 = i9;
                                                                    columnIndexOrThrow21 = i14;
                                                                    columnIndexOrThrow5 = i7;
                                                                    columnIndexOrThrow8 = i12;
                                                                    columnIndexOrThrow16 = i5;
                                                                    columnIndexOrThrow19 = i10;
                                                                    columnIndexOrThrow3 = i3;
                                                                    columnIndexOrThrow6 = i8;
                                                                    columnIndexOrThrow14 = i;
                                                                    columnIndexOrThrow17 = i6;
                                                                    columnIndexOrThrow4 = i4;
                                                                    columnIndexOrThrow15 = i2;
                                                                }
                                                                if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                                                    string = null;
                                                                } else {
                                                                    string = cursorQuery.getString(columnIndexOrThrow24);
                                                                }
                                                                if (cursorQuery.isNull(i18)) {
                                                                    string2 = null;
                                                                } else {
                                                                    string2 = cursorQuery.getString(i18);
                                                                }
                                                                List<ItemDetail> listFromItemDetailString5 = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromItemDetailString(string2);
                                                                if (cursorQuery.isNull(i19)) {
                                                                    lValueOf = null;
                                                                } else {
                                                                    lValueOf = Long.valueOf(cursorQuery.getLong(i19));
                                                                }
                                                                cursor = cursorQuery;
                                                                purchaseDetails = new PurchaseDetails(string, listFromItemDetailString5, FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromTimestamp(lValueOf));
                                                                ArrayList arrayList9 = arrayList;
                                                                arrayList9.add(new HomeScreenOrder(crewMember, string11, string12, string13, financialInfo, listFromLedgerDetailsString, boolValueOf, string14, purchaseDetails, lValueOf2, i22));
                                                                columnIndexOrThrow26 = i19;
                                                                columnIndexOrThrow22 = i16;
                                                                columnIndexOrThrow9 = i15;
                                                                columnIndexOrThrow11 = columnIndexOrThrow11;
                                                                columnIndexOrThrow = i21;
                                                                columnIndexOrThrow2 = columnIndexOrThrow2;
                                                                arrayList = arrayList9;
                                                                columnIndexOrThrow20 = i13;
                                                                columnIndexOrThrow23 = i17;
                                                                columnIndexOrThrow7 = i11;
                                                                columnIndexOrThrow10 = columnIndexOrThrow10;
                                                                cursorQuery = cursor;
                                                                columnIndexOrThrow25 = i18;
                                                                columnIndexOrThrow18 = i9;
                                                                columnIndexOrThrow21 = i14;
                                                                columnIndexOrThrow5 = i7;
                                                                columnIndexOrThrow8 = i12;
                                                                columnIndexOrThrow16 = i5;
                                                                columnIndexOrThrow19 = i10;
                                                                columnIndexOrThrow3 = i3;
                                                                columnIndexOrThrow6 = i8;
                                                                columnIndexOrThrow14 = i;
                                                                columnIndexOrThrow17 = i6;
                                                                columnIndexOrThrow4 = i4;
                                                                columnIndexOrThrow15 = i2;
                                                            } else {
                                                                i18 = columnIndexOrThrow25;
                                                            }
                                                            i19 = columnIndexOrThrow26;
                                                            if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                                                string = null;
                                                            } else {
                                                                string = cursorQuery.getString(columnIndexOrThrow24);
                                                            }
                                                            if (cursorQuery.isNull(i18)) {
                                                                string2 = null;
                                                            } else {
                                                                string2 = cursorQuery.getString(i18);
                                                            }
                                                            List<ItemDetail> listFromItemDetailString6 = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromItemDetailString(string2);
                                                            if (cursorQuery.isNull(i19)) {
                                                                lValueOf = null;
                                                            } else {
                                                                lValueOf = Long.valueOf(cursorQuery.getLong(i19));
                                                            }
                                                            cursor = cursorQuery;
                                                            purchaseDetails = new PurchaseDetails(string, listFromItemDetailString6, FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromTimestamp(lValueOf));
                                                            ArrayList arrayList10 = arrayList;
                                                            arrayList10.add(new HomeScreenOrder(crewMember, string11, string12, string13, financialInfo, listFromLedgerDetailsString, boolValueOf, string14, purchaseDetails, lValueOf2, i22));
                                                            columnIndexOrThrow26 = i19;
                                                            columnIndexOrThrow22 = i16;
                                                            columnIndexOrThrow9 = i15;
                                                            columnIndexOrThrow11 = columnIndexOrThrow11;
                                                            columnIndexOrThrow = i21;
                                                            columnIndexOrThrow2 = columnIndexOrThrow2;
                                                            arrayList = arrayList10;
                                                            columnIndexOrThrow20 = i13;
                                                            columnIndexOrThrow23 = i17;
                                                            columnIndexOrThrow7 = i11;
                                                            columnIndexOrThrow10 = columnIndexOrThrow10;
                                                            cursorQuery = cursor;
                                                            columnIndexOrThrow25 = i18;
                                                            columnIndexOrThrow18 = i9;
                                                            columnIndexOrThrow21 = i14;
                                                            columnIndexOrThrow5 = i7;
                                                            columnIndexOrThrow8 = i12;
                                                            columnIndexOrThrow16 = i5;
                                                            columnIndexOrThrow19 = i10;
                                                            columnIndexOrThrow3 = i3;
                                                            columnIndexOrThrow6 = i8;
                                                            columnIndexOrThrow14 = i;
                                                            columnIndexOrThrow17 = i6;
                                                            columnIndexOrThrow4 = i4;
                                                            columnIndexOrThrow15 = i2;
                                                        }
                                                        i12 = columnIndexOrThrow8;
                                                        i15 = columnIndexOrThrow9;
                                                        i14 = columnIndexOrThrow21;
                                                        i16 = columnIndexOrThrow22;
                                                        i17 = columnIndexOrThrow23;
                                                        if (cursorQuery.isNull(columnIndexOrThrow11)) {
                                                            string3 = null;
                                                        } else {
                                                            string3 = cursorQuery.getString(columnIndexOrThrow11);
                                                        }
                                                        List<GratuityOption> listFromGratuityOptionString4 = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromGratuityOptionString(string3);
                                                        if (cursorQuery.isNull(columnIndexOrThrow12)) {
                                                            dValueOf = null;
                                                        } else {
                                                            dValueOf = Double.valueOf(cursorQuery.getDouble(columnIndexOrThrow12));
                                                        }
                                                        if (cursorQuery.isNull(i20)) {
                                                            dValueOf2 = null;
                                                        } else {
                                                            dValueOf2 = Double.valueOf(cursorQuery.getDouble(i20));
                                                        }
                                                        if (cursorQuery.isNull(i)) {
                                                            dValueOf3 = null;
                                                        } else {
                                                            dValueOf3 = Double.valueOf(cursorQuery.getDouble(i));
                                                        }
                                                        if (cursorQuery.isNull(i2)) {
                                                            string4 = null;
                                                        } else {
                                                            string4 = cursorQuery.getString(i2);
                                                        }
                                                        if (cursorQuery.isNull(i5)) {
                                                            if (cursorQuery.isNull(i5)) {
                                                                dValueOf4 = null;
                                                            } else {
                                                                dValueOf4 = Double.valueOf(cursorQuery.getDouble(i5));
                                                            }
                                                            if (cursorQuery.isNull(i6)) {
                                                                string5 = null;
                                                            } else {
                                                                string5 = cursorQuery.getString(i6);
                                                            }
                                                            additionalGratuity = new AdditionalGratuity(dValueOf4, string5);
                                                        } else {
                                                            if (cursorQuery.isNull(i5)) {
                                                                dValueOf4 = null;
                                                            } else {
                                                                dValueOf4 = Double.valueOf(cursorQuery.getDouble(i5));
                                                            }
                                                            if (cursorQuery.isNull(i6)) {
                                                                string5 = null;
                                                            } else {
                                                                string5 = cursorQuery.getString(i6);
                                                            }
                                                            additionalGratuity = new AdditionalGratuity(dValueOf4, string5);
                                                        }
                                                        if (cursorQuery.isNull(i9)) {
                                                            if (cursorQuery.isNull(i9)) {
                                                                dValueOf5 = null;
                                                            } else {
                                                                dValueOf5 = Double.valueOf(cursorQuery.getDouble(i9));
                                                            }
                                                            if (cursorQuery.isNull(i10)) {
                                                                string6 = null;
                                                            } else {
                                                                string6 = cursorQuery.getString(i10);
                                                            }
                                                            autoGratuity = new AutoGratuity(dValueOf5, string6);
                                                        } else {
                                                            if (cursorQuery.isNull(i9)) {
                                                                dValueOf5 = null;
                                                            } else {
                                                                dValueOf5 = Double.valueOf(cursorQuery.getDouble(i9));
                                                            }
                                                            if (cursorQuery.isNull(i10)) {
                                                                string6 = null;
                                                            } else {
                                                                string6 = cursorQuery.getString(i10);
                                                            }
                                                            autoGratuity = new AutoGratuity(dValueOf5, string6);
                                                        }
                                                        if (!cursorQuery.isNull(i13)) {
                                                            if (cursorQuery.isNull(i13)) {
                                                                string7 = null;
                                                            } else {
                                                                string7 = cursorQuery.getString(i13);
                                                            }
                                                            if (cursorQuery.isNull(i14)) {
                                                                string8 = null;
                                                            } else {
                                                                string8 = cursorQuery.getString(i14);
                                                            }
                                                            if (cursorQuery.isNull(i16)) {
                                                                string9 = null;
                                                            } else {
                                                                string9 = cursorQuery.getString(i16);
                                                            }
                                                            if (cursorQuery.isNull(i17)) {
                                                                string10 = null;
                                                            } else {
                                                                string10 = cursorQuery.getString(i17);
                                                            }
                                                            mediaData = new MediaData(string7, string8, string9, string10);
                                                        } else {
                                                            if (cursorQuery.isNull(i13)) {
                                                                string7 = null;
                                                            } else {
                                                                string7 = cursorQuery.getString(i13);
                                                            }
                                                            if (cursorQuery.isNull(i14)) {
                                                                string8 = null;
                                                            } else {
                                                                string8 = cursorQuery.getString(i14);
                                                            }
                                                            if (cursorQuery.isNull(i16)) {
                                                                string9 = null;
                                                            } else {
                                                                string9 = cursorQuery.getString(i16);
                                                            }
                                                            if (cursorQuery.isNull(i17)) {
                                                                string10 = null;
                                                            } else {
                                                                string10 = cursorQuery.getString(i17);
                                                            }
                                                            mediaData = new MediaData(string7, string8, string9, string10);
                                                        }
                                                        financialInfo = new FinancialInfo(additionalGratuity, autoGratuity, mediaData, listFromGratuityOptionString4, dValueOf, dValueOf2, dValueOf3, string4);
                                                        columnIndexOrThrow24 = columnIndexOrThrow24;
                                                        if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                                            i18 = columnIndexOrThrow25;
                                                            if (cursorQuery.isNull(i18)) {
                                                                i19 = columnIndexOrThrow26;
                                                                if (cursorQuery.isNull(i19)) {
                                                                    cursor = cursorQuery;
                                                                    purchaseDetails = null;
                                                                }
                                                                ArrayList arrayList11 = arrayList;
                                                                arrayList11.add(new HomeScreenOrder(crewMember, string11, string12, string13, financialInfo, listFromLedgerDetailsString, boolValueOf, string14, purchaseDetails, lValueOf2, i22));
                                                                columnIndexOrThrow26 = i19;
                                                                columnIndexOrThrow22 = i16;
                                                                columnIndexOrThrow9 = i15;
                                                                columnIndexOrThrow11 = columnIndexOrThrow11;
                                                                columnIndexOrThrow = i21;
                                                                columnIndexOrThrow2 = columnIndexOrThrow2;
                                                                arrayList = arrayList11;
                                                                columnIndexOrThrow20 = i13;
                                                                columnIndexOrThrow23 = i17;
                                                                columnIndexOrThrow7 = i11;
                                                                columnIndexOrThrow10 = columnIndexOrThrow10;
                                                                cursorQuery = cursor;
                                                                columnIndexOrThrow25 = i18;
                                                                columnIndexOrThrow18 = i9;
                                                                columnIndexOrThrow21 = i14;
                                                                columnIndexOrThrow5 = i7;
                                                                columnIndexOrThrow8 = i12;
                                                                columnIndexOrThrow16 = i5;
                                                                columnIndexOrThrow19 = i10;
                                                                columnIndexOrThrow3 = i3;
                                                                columnIndexOrThrow6 = i8;
                                                                columnIndexOrThrow14 = i;
                                                                columnIndexOrThrow17 = i6;
                                                                columnIndexOrThrow4 = i4;
                                                                columnIndexOrThrow15 = i2;
                                                            }
                                                            if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                                                string = null;
                                                            } else {
                                                                string = cursorQuery.getString(columnIndexOrThrow24);
                                                            }
                                                            if (cursorQuery.isNull(i18)) {
                                                                string2 = null;
                                                            } else {
                                                                string2 = cursorQuery.getString(i18);
                                                            }
                                                            List<ItemDetail> listFromItemDetailString7 = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromItemDetailString(string2);
                                                            if (cursorQuery.isNull(i19)) {
                                                                lValueOf = null;
                                                            } else {
                                                                lValueOf = Long.valueOf(cursorQuery.getLong(i19));
                                                            }
                                                            cursor = cursorQuery;
                                                            purchaseDetails = new PurchaseDetails(string, listFromItemDetailString7, FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromTimestamp(lValueOf));
                                                            ArrayList arrayList12 = arrayList;
                                                            arrayList12.add(new HomeScreenOrder(crewMember, string11, string12, string13, financialInfo, listFromLedgerDetailsString, boolValueOf, string14, purchaseDetails, lValueOf2, i22));
                                                            columnIndexOrThrow26 = i19;
                                                            columnIndexOrThrow22 = i16;
                                                            columnIndexOrThrow9 = i15;
                                                            columnIndexOrThrow11 = columnIndexOrThrow11;
                                                            columnIndexOrThrow = i21;
                                                            columnIndexOrThrow2 = columnIndexOrThrow2;
                                                            arrayList = arrayList12;
                                                            columnIndexOrThrow20 = i13;
                                                            columnIndexOrThrow23 = i17;
                                                            columnIndexOrThrow7 = i11;
                                                            columnIndexOrThrow10 = columnIndexOrThrow10;
                                                            cursorQuery = cursor;
                                                            columnIndexOrThrow25 = i18;
                                                            columnIndexOrThrow18 = i9;
                                                            columnIndexOrThrow21 = i14;
                                                            columnIndexOrThrow5 = i7;
                                                            columnIndexOrThrow8 = i12;
                                                            columnIndexOrThrow16 = i5;
                                                            columnIndexOrThrow19 = i10;
                                                            columnIndexOrThrow3 = i3;
                                                            columnIndexOrThrow6 = i8;
                                                            columnIndexOrThrow14 = i;
                                                            columnIndexOrThrow17 = i6;
                                                            columnIndexOrThrow4 = i4;
                                                            columnIndexOrThrow15 = i2;
                                                        } else {
                                                            i18 = columnIndexOrThrow25;
                                                        }
                                                        i19 = columnIndexOrThrow26;
                                                        if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                                            string = null;
                                                        } else {
                                                            string = cursorQuery.getString(columnIndexOrThrow24);
                                                        }
                                                        if (cursorQuery.isNull(i18)) {
                                                            string2 = null;
                                                        } else {
                                                            string2 = cursorQuery.getString(i18);
                                                        }
                                                        List<ItemDetail> listFromItemDetailString8 = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromItemDetailString(string2);
                                                        if (cursorQuery.isNull(i19)) {
                                                            lValueOf = null;
                                                        } else {
                                                            lValueOf = Long.valueOf(cursorQuery.getLong(i19));
                                                        }
                                                        cursor = cursorQuery;
                                                        purchaseDetails = new PurchaseDetails(string, listFromItemDetailString8, FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromTimestamp(lValueOf));
                                                        ArrayList arrayList13 = arrayList;
                                                        arrayList13.add(new HomeScreenOrder(crewMember, string11, string12, string13, financialInfo, listFromLedgerDetailsString, boolValueOf, string14, purchaseDetails, lValueOf2, i22));
                                                        columnIndexOrThrow26 = i19;
                                                        columnIndexOrThrow22 = i16;
                                                        columnIndexOrThrow9 = i15;
                                                        columnIndexOrThrow11 = columnIndexOrThrow11;
                                                        columnIndexOrThrow = i21;
                                                        columnIndexOrThrow2 = columnIndexOrThrow2;
                                                        arrayList = arrayList13;
                                                        columnIndexOrThrow20 = i13;
                                                        columnIndexOrThrow23 = i17;
                                                        columnIndexOrThrow7 = i11;
                                                        columnIndexOrThrow10 = columnIndexOrThrow10;
                                                        cursorQuery = cursor;
                                                        columnIndexOrThrow25 = i18;
                                                        columnIndexOrThrow18 = i9;
                                                        columnIndexOrThrow21 = i14;
                                                        columnIndexOrThrow5 = i7;
                                                        columnIndexOrThrow8 = i12;
                                                        columnIndexOrThrow16 = i5;
                                                        columnIndexOrThrow19 = i10;
                                                        columnIndexOrThrow3 = i3;
                                                        columnIndexOrThrow6 = i8;
                                                        columnIndexOrThrow14 = i;
                                                        columnIndexOrThrow17 = i6;
                                                        columnIndexOrThrow4 = i4;
                                                        columnIndexOrThrow15 = i2;
                                                    }
                                                    i11 = columnIndexOrThrow7;
                                                    i12 = columnIndexOrThrow8;
                                                    i13 = columnIndexOrThrow20;
                                                    i14 = columnIndexOrThrow21;
                                                    i15 = columnIndexOrThrow9;
                                                    i16 = columnIndexOrThrow22;
                                                    i17 = columnIndexOrThrow23;
                                                    if (cursorQuery.isNull(columnIndexOrThrow11)) {
                                                        string3 = null;
                                                    } else {
                                                        string3 = cursorQuery.getString(columnIndexOrThrow11);
                                                    }
                                                    List<GratuityOption> listFromGratuityOptionString5 = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromGratuityOptionString(string3);
                                                    if (cursorQuery.isNull(columnIndexOrThrow12)) {
                                                        dValueOf = null;
                                                    } else {
                                                        dValueOf = Double.valueOf(cursorQuery.getDouble(columnIndexOrThrow12));
                                                    }
                                                    if (cursorQuery.isNull(i20)) {
                                                        dValueOf2 = null;
                                                    } else {
                                                        dValueOf2 = Double.valueOf(cursorQuery.getDouble(i20));
                                                    }
                                                    if (cursorQuery.isNull(i)) {
                                                        dValueOf3 = null;
                                                    } else {
                                                        dValueOf3 = Double.valueOf(cursorQuery.getDouble(i));
                                                    }
                                                    if (cursorQuery.isNull(i2)) {
                                                        string4 = null;
                                                    } else {
                                                        string4 = cursorQuery.getString(i2);
                                                    }
                                                    if (cursorQuery.isNull(i5)) {
                                                        if (cursorQuery.isNull(i5)) {
                                                            dValueOf4 = null;
                                                        } else {
                                                            dValueOf4 = Double.valueOf(cursorQuery.getDouble(i5));
                                                        }
                                                        if (cursorQuery.isNull(i6)) {
                                                            string5 = null;
                                                        } else {
                                                            string5 = cursorQuery.getString(i6);
                                                        }
                                                        additionalGratuity = new AdditionalGratuity(dValueOf4, string5);
                                                    } else {
                                                        if (cursorQuery.isNull(i5)) {
                                                            dValueOf4 = null;
                                                        } else {
                                                            dValueOf4 = Double.valueOf(cursorQuery.getDouble(i5));
                                                        }
                                                        if (cursorQuery.isNull(i6)) {
                                                            string5 = null;
                                                        } else {
                                                            string5 = cursorQuery.getString(i6);
                                                        }
                                                        additionalGratuity = new AdditionalGratuity(dValueOf4, string5);
                                                    }
                                                    if (cursorQuery.isNull(i9)) {
                                                        if (cursorQuery.isNull(i9)) {
                                                            dValueOf5 = null;
                                                        } else {
                                                            dValueOf5 = Double.valueOf(cursorQuery.getDouble(i9));
                                                        }
                                                        if (cursorQuery.isNull(i10)) {
                                                            string6 = null;
                                                        } else {
                                                            string6 = cursorQuery.getString(i10);
                                                        }
                                                        autoGratuity = new AutoGratuity(dValueOf5, string6);
                                                    } else {
                                                        if (cursorQuery.isNull(i9)) {
                                                            dValueOf5 = null;
                                                        } else {
                                                            dValueOf5 = Double.valueOf(cursorQuery.getDouble(i9));
                                                        }
                                                        if (cursorQuery.isNull(i10)) {
                                                            string6 = null;
                                                        } else {
                                                            string6 = cursorQuery.getString(i10);
                                                        }
                                                        autoGratuity = new AutoGratuity(dValueOf5, string6);
                                                    }
                                                    if (!cursorQuery.isNull(i13)) {
                                                        if (cursorQuery.isNull(i13)) {
                                                            string7 = null;
                                                        } else {
                                                            string7 = cursorQuery.getString(i13);
                                                        }
                                                        if (cursorQuery.isNull(i14)) {
                                                            string8 = null;
                                                        } else {
                                                            string8 = cursorQuery.getString(i14);
                                                        }
                                                        if (cursorQuery.isNull(i16)) {
                                                            string9 = null;
                                                        } else {
                                                            string9 = cursorQuery.getString(i16);
                                                        }
                                                        if (cursorQuery.isNull(i17)) {
                                                            string10 = null;
                                                        } else {
                                                            string10 = cursorQuery.getString(i17);
                                                        }
                                                        mediaData = new MediaData(string7, string8, string9, string10);
                                                    } else {
                                                        if (cursorQuery.isNull(i13)) {
                                                            string7 = null;
                                                        } else {
                                                            string7 = cursorQuery.getString(i13);
                                                        }
                                                        if (cursorQuery.isNull(i14)) {
                                                            string8 = null;
                                                        } else {
                                                            string8 = cursorQuery.getString(i14);
                                                        }
                                                        if (cursorQuery.isNull(i16)) {
                                                            string9 = null;
                                                        } else {
                                                            string9 = cursorQuery.getString(i16);
                                                        }
                                                        if (cursorQuery.isNull(i17)) {
                                                            string10 = null;
                                                        } else {
                                                            string10 = cursorQuery.getString(i17);
                                                        }
                                                        mediaData = new MediaData(string7, string8, string9, string10);
                                                    }
                                                    financialInfo = new FinancialInfo(additionalGratuity, autoGratuity, mediaData, listFromGratuityOptionString5, dValueOf, dValueOf2, dValueOf3, string4);
                                                    columnIndexOrThrow24 = columnIndexOrThrow24;
                                                    if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                                        i18 = columnIndexOrThrow25;
                                                        if (cursorQuery.isNull(i18)) {
                                                            i19 = columnIndexOrThrow26;
                                                            if (cursorQuery.isNull(i19)) {
                                                                cursor = cursorQuery;
                                                                purchaseDetails = null;
                                                            }
                                                            ArrayList arrayList14 = arrayList;
                                                            arrayList14.add(new HomeScreenOrder(crewMember, string11, string12, string13, financialInfo, listFromLedgerDetailsString, boolValueOf, string14, purchaseDetails, lValueOf2, i22));
                                                            columnIndexOrThrow26 = i19;
                                                            columnIndexOrThrow22 = i16;
                                                            columnIndexOrThrow9 = i15;
                                                            columnIndexOrThrow11 = columnIndexOrThrow11;
                                                            columnIndexOrThrow = i21;
                                                            columnIndexOrThrow2 = columnIndexOrThrow2;
                                                            arrayList = arrayList14;
                                                            columnIndexOrThrow20 = i13;
                                                            columnIndexOrThrow23 = i17;
                                                            columnIndexOrThrow7 = i11;
                                                            columnIndexOrThrow10 = columnIndexOrThrow10;
                                                            cursorQuery = cursor;
                                                            columnIndexOrThrow25 = i18;
                                                            columnIndexOrThrow18 = i9;
                                                            columnIndexOrThrow21 = i14;
                                                            columnIndexOrThrow5 = i7;
                                                            columnIndexOrThrow8 = i12;
                                                            columnIndexOrThrow16 = i5;
                                                            columnIndexOrThrow19 = i10;
                                                            columnIndexOrThrow3 = i3;
                                                            columnIndexOrThrow6 = i8;
                                                            columnIndexOrThrow14 = i;
                                                            columnIndexOrThrow17 = i6;
                                                            columnIndexOrThrow4 = i4;
                                                            columnIndexOrThrow15 = i2;
                                                        }
                                                        if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                                            string = null;
                                                        } else {
                                                            string = cursorQuery.getString(columnIndexOrThrow24);
                                                        }
                                                        if (cursorQuery.isNull(i18)) {
                                                            string2 = null;
                                                        } else {
                                                            string2 = cursorQuery.getString(i18);
                                                        }
                                                        List<ItemDetail> listFromItemDetailString9 = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromItemDetailString(string2);
                                                        if (cursorQuery.isNull(i19)) {
                                                            lValueOf = null;
                                                        } else {
                                                            lValueOf = Long.valueOf(cursorQuery.getLong(i19));
                                                        }
                                                        cursor = cursorQuery;
                                                        purchaseDetails = new PurchaseDetails(string, listFromItemDetailString9, FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromTimestamp(lValueOf));
                                                        ArrayList arrayList15 = arrayList;
                                                        arrayList15.add(new HomeScreenOrder(crewMember, string11, string12, string13, financialInfo, listFromLedgerDetailsString, boolValueOf, string14, purchaseDetails, lValueOf2, i22));
                                                        columnIndexOrThrow26 = i19;
                                                        columnIndexOrThrow22 = i16;
                                                        columnIndexOrThrow9 = i15;
                                                        columnIndexOrThrow11 = columnIndexOrThrow11;
                                                        columnIndexOrThrow = i21;
                                                        columnIndexOrThrow2 = columnIndexOrThrow2;
                                                        arrayList = arrayList15;
                                                        columnIndexOrThrow20 = i13;
                                                        columnIndexOrThrow23 = i17;
                                                        columnIndexOrThrow7 = i11;
                                                        columnIndexOrThrow10 = columnIndexOrThrow10;
                                                        cursorQuery = cursor;
                                                        columnIndexOrThrow25 = i18;
                                                        columnIndexOrThrow18 = i9;
                                                        columnIndexOrThrow21 = i14;
                                                        columnIndexOrThrow5 = i7;
                                                        columnIndexOrThrow8 = i12;
                                                        columnIndexOrThrow16 = i5;
                                                        columnIndexOrThrow19 = i10;
                                                        columnIndexOrThrow3 = i3;
                                                        columnIndexOrThrow6 = i8;
                                                        columnIndexOrThrow14 = i;
                                                        columnIndexOrThrow17 = i6;
                                                        columnIndexOrThrow4 = i4;
                                                        columnIndexOrThrow15 = i2;
                                                    } else {
                                                        i18 = columnIndexOrThrow25;
                                                    }
                                                    i19 = columnIndexOrThrow26;
                                                    if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                                        string = null;
                                                    } else {
                                                        string = cursorQuery.getString(columnIndexOrThrow24);
                                                    }
                                                    if (cursorQuery.isNull(i18)) {
                                                        string2 = null;
                                                    } else {
                                                        string2 = cursorQuery.getString(i18);
                                                    }
                                                    List<ItemDetail> listFromItemDetailString10 = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromItemDetailString(string2);
                                                    if (cursorQuery.isNull(i19)) {
                                                        lValueOf = null;
                                                    } else {
                                                        lValueOf = Long.valueOf(cursorQuery.getLong(i19));
                                                    }
                                                    cursor = cursorQuery;
                                                    purchaseDetails = new PurchaseDetails(string, listFromItemDetailString10, FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromTimestamp(lValueOf));
                                                    ArrayList arrayList16 = arrayList;
                                                    arrayList16.add(new HomeScreenOrder(crewMember, string11, string12, string13, financialInfo, listFromLedgerDetailsString, boolValueOf, string14, purchaseDetails, lValueOf2, i22));
                                                    columnIndexOrThrow26 = i19;
                                                    columnIndexOrThrow22 = i16;
                                                    columnIndexOrThrow9 = i15;
                                                    columnIndexOrThrow11 = columnIndexOrThrow11;
                                                    columnIndexOrThrow = i21;
                                                    columnIndexOrThrow2 = columnIndexOrThrow2;
                                                    arrayList = arrayList16;
                                                    columnIndexOrThrow20 = i13;
                                                    columnIndexOrThrow23 = i17;
                                                    columnIndexOrThrow7 = i11;
                                                    columnIndexOrThrow10 = columnIndexOrThrow10;
                                                    cursorQuery = cursor;
                                                    columnIndexOrThrow25 = i18;
                                                    columnIndexOrThrow18 = i9;
                                                    columnIndexOrThrow21 = i14;
                                                    columnIndexOrThrow5 = i7;
                                                    columnIndexOrThrow8 = i12;
                                                    columnIndexOrThrow16 = i5;
                                                    columnIndexOrThrow19 = i10;
                                                    columnIndexOrThrow3 = i3;
                                                    columnIndexOrThrow6 = i8;
                                                    columnIndexOrThrow14 = i;
                                                    columnIndexOrThrow17 = i6;
                                                    columnIndexOrThrow4 = i4;
                                                    columnIndexOrThrow15 = i2;
                                                }
                                                i8 = columnIndexOrThrow6;
                                                i11 = columnIndexOrThrow7;
                                                i10 = columnIndexOrThrow19;
                                                i13 = columnIndexOrThrow20;
                                                i12 = columnIndexOrThrow8;
                                                i15 = columnIndexOrThrow9;
                                                i14 = columnIndexOrThrow21;
                                                i16 = columnIndexOrThrow22;
                                                i17 = columnIndexOrThrow23;
                                                if (cursorQuery.isNull(columnIndexOrThrow11)) {
                                                    string3 = null;
                                                } else {
                                                    string3 = cursorQuery.getString(columnIndexOrThrow11);
                                                }
                                                List<GratuityOption> listFromGratuityOptionString6 = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromGratuityOptionString(string3);
                                                if (cursorQuery.isNull(columnIndexOrThrow12)) {
                                                    dValueOf = null;
                                                } else {
                                                    dValueOf = Double.valueOf(cursorQuery.getDouble(columnIndexOrThrow12));
                                                }
                                                if (cursorQuery.isNull(i20)) {
                                                    dValueOf2 = null;
                                                } else {
                                                    dValueOf2 = Double.valueOf(cursorQuery.getDouble(i20));
                                                }
                                                if (cursorQuery.isNull(i)) {
                                                    dValueOf3 = null;
                                                } else {
                                                    dValueOf3 = Double.valueOf(cursorQuery.getDouble(i));
                                                }
                                                if (cursorQuery.isNull(i2)) {
                                                    string4 = null;
                                                } else {
                                                    string4 = cursorQuery.getString(i2);
                                                }
                                                if (cursorQuery.isNull(i5)) {
                                                    if (cursorQuery.isNull(i5)) {
                                                        dValueOf4 = null;
                                                    } else {
                                                        dValueOf4 = Double.valueOf(cursorQuery.getDouble(i5));
                                                    }
                                                    if (cursorQuery.isNull(i6)) {
                                                        string5 = null;
                                                    } else {
                                                        string5 = cursorQuery.getString(i6);
                                                    }
                                                    additionalGratuity = new AdditionalGratuity(dValueOf4, string5);
                                                } else {
                                                    if (cursorQuery.isNull(i5)) {
                                                        dValueOf4 = null;
                                                    } else {
                                                        dValueOf4 = Double.valueOf(cursorQuery.getDouble(i5));
                                                    }
                                                    if (cursorQuery.isNull(i6)) {
                                                        string5 = null;
                                                    } else {
                                                        string5 = cursorQuery.getString(i6);
                                                    }
                                                    additionalGratuity = new AdditionalGratuity(dValueOf4, string5);
                                                }
                                                if (cursorQuery.isNull(i9)) {
                                                    if (cursorQuery.isNull(i9)) {
                                                        dValueOf5 = null;
                                                    } else {
                                                        dValueOf5 = Double.valueOf(cursorQuery.getDouble(i9));
                                                    }
                                                    if (cursorQuery.isNull(i10)) {
                                                        string6 = null;
                                                    } else {
                                                        string6 = cursorQuery.getString(i10);
                                                    }
                                                    autoGratuity = new AutoGratuity(dValueOf5, string6);
                                                } else {
                                                    if (cursorQuery.isNull(i9)) {
                                                        dValueOf5 = null;
                                                    } else {
                                                        dValueOf5 = Double.valueOf(cursorQuery.getDouble(i9));
                                                    }
                                                    if (cursorQuery.isNull(i10)) {
                                                        string6 = null;
                                                    } else {
                                                        string6 = cursorQuery.getString(i10);
                                                    }
                                                    autoGratuity = new AutoGratuity(dValueOf5, string6);
                                                }
                                                if (!cursorQuery.isNull(i13)) {
                                                    if (cursorQuery.isNull(i13)) {
                                                        string7 = null;
                                                    } else {
                                                        string7 = cursorQuery.getString(i13);
                                                    }
                                                    if (cursorQuery.isNull(i14)) {
                                                        string8 = null;
                                                    } else {
                                                        string8 = cursorQuery.getString(i14);
                                                    }
                                                    if (cursorQuery.isNull(i16)) {
                                                        string9 = null;
                                                    } else {
                                                        string9 = cursorQuery.getString(i16);
                                                    }
                                                    if (cursorQuery.isNull(i17)) {
                                                        string10 = null;
                                                    } else {
                                                        string10 = cursorQuery.getString(i17);
                                                    }
                                                    mediaData = new MediaData(string7, string8, string9, string10);
                                                } else {
                                                    if (cursorQuery.isNull(i13)) {
                                                        string7 = null;
                                                    } else {
                                                        string7 = cursorQuery.getString(i13);
                                                    }
                                                    if (cursorQuery.isNull(i14)) {
                                                        string8 = null;
                                                    } else {
                                                        string8 = cursorQuery.getString(i14);
                                                    }
                                                    if (cursorQuery.isNull(i16)) {
                                                        string9 = null;
                                                    } else {
                                                        string9 = cursorQuery.getString(i16);
                                                    }
                                                    if (cursorQuery.isNull(i17)) {
                                                        string10 = null;
                                                    } else {
                                                        string10 = cursorQuery.getString(i17);
                                                    }
                                                    mediaData = new MediaData(string7, string8, string9, string10);
                                                }
                                                financialInfo = new FinancialInfo(additionalGratuity, autoGratuity, mediaData, listFromGratuityOptionString6, dValueOf, dValueOf2, dValueOf3, string4);
                                                columnIndexOrThrow24 = columnIndexOrThrow24;
                                                if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                                    i18 = columnIndexOrThrow25;
                                                    if (cursorQuery.isNull(i18)) {
                                                        i19 = columnIndexOrThrow26;
                                                        if (cursorQuery.isNull(i19)) {
                                                            cursor = cursorQuery;
                                                            purchaseDetails = null;
                                                        }
                                                        ArrayList arrayList17 = arrayList;
                                                        arrayList17.add(new HomeScreenOrder(crewMember, string11, string12, string13, financialInfo, listFromLedgerDetailsString, boolValueOf, string14, purchaseDetails, lValueOf2, i22));
                                                        columnIndexOrThrow26 = i19;
                                                        columnIndexOrThrow22 = i16;
                                                        columnIndexOrThrow9 = i15;
                                                        columnIndexOrThrow11 = columnIndexOrThrow11;
                                                        columnIndexOrThrow = i21;
                                                        columnIndexOrThrow2 = columnIndexOrThrow2;
                                                        arrayList = arrayList17;
                                                        columnIndexOrThrow20 = i13;
                                                        columnIndexOrThrow23 = i17;
                                                        columnIndexOrThrow7 = i11;
                                                        columnIndexOrThrow10 = columnIndexOrThrow10;
                                                        cursorQuery = cursor;
                                                        columnIndexOrThrow25 = i18;
                                                        columnIndexOrThrow18 = i9;
                                                        columnIndexOrThrow21 = i14;
                                                        columnIndexOrThrow5 = i7;
                                                        columnIndexOrThrow8 = i12;
                                                        columnIndexOrThrow16 = i5;
                                                        columnIndexOrThrow19 = i10;
                                                        columnIndexOrThrow3 = i3;
                                                        columnIndexOrThrow6 = i8;
                                                        columnIndexOrThrow14 = i;
                                                        columnIndexOrThrow17 = i6;
                                                        columnIndexOrThrow4 = i4;
                                                        columnIndexOrThrow15 = i2;
                                                    }
                                                    if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                                        string = null;
                                                    } else {
                                                        string = cursorQuery.getString(columnIndexOrThrow24);
                                                    }
                                                    if (cursorQuery.isNull(i18)) {
                                                        string2 = null;
                                                    } else {
                                                        string2 = cursorQuery.getString(i18);
                                                    }
                                                    List<ItemDetail> listFromItemDetailString11 = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromItemDetailString(string2);
                                                    if (cursorQuery.isNull(i19)) {
                                                        lValueOf = null;
                                                    } else {
                                                        lValueOf = Long.valueOf(cursorQuery.getLong(i19));
                                                    }
                                                    cursor = cursorQuery;
                                                    purchaseDetails = new PurchaseDetails(string, listFromItemDetailString11, FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromTimestamp(lValueOf));
                                                    ArrayList arrayList18 = arrayList;
                                                    arrayList18.add(new HomeScreenOrder(crewMember, string11, string12, string13, financialInfo, listFromLedgerDetailsString, boolValueOf, string14, purchaseDetails, lValueOf2, i22));
                                                    columnIndexOrThrow26 = i19;
                                                    columnIndexOrThrow22 = i16;
                                                    columnIndexOrThrow9 = i15;
                                                    columnIndexOrThrow11 = columnIndexOrThrow11;
                                                    columnIndexOrThrow = i21;
                                                    columnIndexOrThrow2 = columnIndexOrThrow2;
                                                    arrayList = arrayList18;
                                                    columnIndexOrThrow20 = i13;
                                                    columnIndexOrThrow23 = i17;
                                                    columnIndexOrThrow7 = i11;
                                                    columnIndexOrThrow10 = columnIndexOrThrow10;
                                                    cursorQuery = cursor;
                                                    columnIndexOrThrow25 = i18;
                                                    columnIndexOrThrow18 = i9;
                                                    columnIndexOrThrow21 = i14;
                                                    columnIndexOrThrow5 = i7;
                                                    columnIndexOrThrow8 = i12;
                                                    columnIndexOrThrow16 = i5;
                                                    columnIndexOrThrow19 = i10;
                                                    columnIndexOrThrow3 = i3;
                                                    columnIndexOrThrow6 = i8;
                                                    columnIndexOrThrow14 = i;
                                                    columnIndexOrThrow17 = i6;
                                                    columnIndexOrThrow4 = i4;
                                                    columnIndexOrThrow15 = i2;
                                                } else {
                                                    i18 = columnIndexOrThrow25;
                                                }
                                                i19 = columnIndexOrThrow26;
                                                if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                                    string = null;
                                                } else {
                                                    string = cursorQuery.getString(columnIndexOrThrow24);
                                                }
                                                if (cursorQuery.isNull(i18)) {
                                                    string2 = null;
                                                } else {
                                                    string2 = cursorQuery.getString(i18);
                                                }
                                                List<ItemDetail> listFromItemDetailString12 = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromItemDetailString(string2);
                                                if (cursorQuery.isNull(i19)) {
                                                    lValueOf = null;
                                                } else {
                                                    lValueOf = Long.valueOf(cursorQuery.getLong(i19));
                                                }
                                                cursor = cursorQuery;
                                                purchaseDetails = new PurchaseDetails(string, listFromItemDetailString12, FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromTimestamp(lValueOf));
                                                ArrayList arrayList19 = arrayList;
                                                arrayList19.add(new HomeScreenOrder(crewMember, string11, string12, string13, financialInfo, listFromLedgerDetailsString, boolValueOf, string14, purchaseDetails, lValueOf2, i22));
                                                columnIndexOrThrow26 = i19;
                                                columnIndexOrThrow22 = i16;
                                                columnIndexOrThrow9 = i15;
                                                columnIndexOrThrow11 = columnIndexOrThrow11;
                                                columnIndexOrThrow = i21;
                                                columnIndexOrThrow2 = columnIndexOrThrow2;
                                                arrayList = arrayList19;
                                                columnIndexOrThrow20 = i13;
                                                columnIndexOrThrow23 = i17;
                                                columnIndexOrThrow7 = i11;
                                                columnIndexOrThrow10 = columnIndexOrThrow10;
                                                cursorQuery = cursor;
                                                columnIndexOrThrow25 = i18;
                                                columnIndexOrThrow18 = i9;
                                                columnIndexOrThrow21 = i14;
                                                columnIndexOrThrow5 = i7;
                                                columnIndexOrThrow8 = i12;
                                                columnIndexOrThrow16 = i5;
                                                columnIndexOrThrow19 = i10;
                                                columnIndexOrThrow3 = i3;
                                                columnIndexOrThrow6 = i8;
                                                columnIndexOrThrow14 = i;
                                                columnIndexOrThrow17 = i6;
                                                columnIndexOrThrow4 = i4;
                                                columnIndexOrThrow15 = i2;
                                            }
                                            i7 = columnIndexOrThrow5;
                                            i8 = columnIndexOrThrow6;
                                            i9 = columnIndexOrThrow18;
                                            i10 = columnIndexOrThrow19;
                                            i11 = columnIndexOrThrow7;
                                            i12 = columnIndexOrThrow8;
                                            i13 = columnIndexOrThrow20;
                                            i14 = columnIndexOrThrow21;
                                            i15 = columnIndexOrThrow9;
                                            i16 = columnIndexOrThrow22;
                                            i17 = columnIndexOrThrow23;
                                            if (cursorQuery.isNull(columnIndexOrThrow11)) {
                                                string3 = null;
                                            } else {
                                                string3 = cursorQuery.getString(columnIndexOrThrow11);
                                            }
                                            List<GratuityOption> listFromGratuityOptionString7 = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromGratuityOptionString(string3);
                                            if (cursorQuery.isNull(columnIndexOrThrow12)) {
                                                dValueOf = null;
                                            } else {
                                                dValueOf = Double.valueOf(cursorQuery.getDouble(columnIndexOrThrow12));
                                            }
                                            if (cursorQuery.isNull(i20)) {
                                                dValueOf2 = null;
                                            } else {
                                                dValueOf2 = Double.valueOf(cursorQuery.getDouble(i20));
                                            }
                                            if (cursorQuery.isNull(i)) {
                                                dValueOf3 = null;
                                            } else {
                                                dValueOf3 = Double.valueOf(cursorQuery.getDouble(i));
                                            }
                                            if (cursorQuery.isNull(i2)) {
                                                string4 = null;
                                            } else {
                                                string4 = cursorQuery.getString(i2);
                                            }
                                            if (cursorQuery.isNull(i5)) {
                                                if (cursorQuery.isNull(i5)) {
                                                    dValueOf4 = null;
                                                } else {
                                                    dValueOf4 = Double.valueOf(cursorQuery.getDouble(i5));
                                                }
                                                if (cursorQuery.isNull(i6)) {
                                                    string5 = null;
                                                } else {
                                                    string5 = cursorQuery.getString(i6);
                                                }
                                                additionalGratuity = new AdditionalGratuity(dValueOf4, string5);
                                            } else {
                                                if (cursorQuery.isNull(i5)) {
                                                    dValueOf4 = null;
                                                } else {
                                                    dValueOf4 = Double.valueOf(cursorQuery.getDouble(i5));
                                                }
                                                if (cursorQuery.isNull(i6)) {
                                                    string5 = null;
                                                } else {
                                                    string5 = cursorQuery.getString(i6);
                                                }
                                                additionalGratuity = new AdditionalGratuity(dValueOf4, string5);
                                            }
                                            if (cursorQuery.isNull(i9)) {
                                                if (cursorQuery.isNull(i9)) {
                                                    dValueOf5 = null;
                                                } else {
                                                    dValueOf5 = Double.valueOf(cursorQuery.getDouble(i9));
                                                }
                                                if (cursorQuery.isNull(i10)) {
                                                    string6 = null;
                                                } else {
                                                    string6 = cursorQuery.getString(i10);
                                                }
                                                autoGratuity = new AutoGratuity(dValueOf5, string6);
                                            } else {
                                                if (cursorQuery.isNull(i9)) {
                                                    dValueOf5 = null;
                                                } else {
                                                    dValueOf5 = Double.valueOf(cursorQuery.getDouble(i9));
                                                }
                                                if (cursorQuery.isNull(i10)) {
                                                    string6 = null;
                                                } else {
                                                    string6 = cursorQuery.getString(i10);
                                                }
                                                autoGratuity = new AutoGratuity(dValueOf5, string6);
                                            }
                                            if (!cursorQuery.isNull(i13)) {
                                                if (cursorQuery.isNull(i13)) {
                                                    string7 = null;
                                                } else {
                                                    string7 = cursorQuery.getString(i13);
                                                }
                                                if (cursorQuery.isNull(i14)) {
                                                    string8 = null;
                                                } else {
                                                    string8 = cursorQuery.getString(i14);
                                                }
                                                if (cursorQuery.isNull(i16)) {
                                                    string9 = null;
                                                } else {
                                                    string9 = cursorQuery.getString(i16);
                                                }
                                                if (cursorQuery.isNull(i17)) {
                                                    string10 = null;
                                                } else {
                                                    string10 = cursorQuery.getString(i17);
                                                }
                                                mediaData = new MediaData(string7, string8, string9, string10);
                                            } else {
                                                if (cursorQuery.isNull(i13)) {
                                                    string7 = null;
                                                } else {
                                                    string7 = cursorQuery.getString(i13);
                                                }
                                                if (cursorQuery.isNull(i14)) {
                                                    string8 = null;
                                                } else {
                                                    string8 = cursorQuery.getString(i14);
                                                }
                                                if (cursorQuery.isNull(i16)) {
                                                    string9 = null;
                                                } else {
                                                    string9 = cursorQuery.getString(i16);
                                                }
                                                if (cursorQuery.isNull(i17)) {
                                                    string10 = null;
                                                } else {
                                                    string10 = cursorQuery.getString(i17);
                                                }
                                                mediaData = new MediaData(string7, string8, string9, string10);
                                            }
                                            financialInfo = new FinancialInfo(additionalGratuity, autoGratuity, mediaData, listFromGratuityOptionString7, dValueOf, dValueOf2, dValueOf3, string4);
                                            columnIndexOrThrow24 = columnIndexOrThrow24;
                                            if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                                i18 = columnIndexOrThrow25;
                                                if (cursorQuery.isNull(i18)) {
                                                    i19 = columnIndexOrThrow26;
                                                    if (cursorQuery.isNull(i19)) {
                                                        cursor = cursorQuery;
                                                        purchaseDetails = null;
                                                    }
                                                    ArrayList arrayList110 = arrayList;
                                                    arrayList110.add(new HomeScreenOrder(crewMember, string11, string12, string13, financialInfo, listFromLedgerDetailsString, boolValueOf, string14, purchaseDetails, lValueOf2, i22));
                                                    columnIndexOrThrow26 = i19;
                                                    columnIndexOrThrow22 = i16;
                                                    columnIndexOrThrow9 = i15;
                                                    columnIndexOrThrow11 = columnIndexOrThrow11;
                                                    columnIndexOrThrow = i21;
                                                    columnIndexOrThrow2 = columnIndexOrThrow2;
                                                    arrayList = arrayList110;
                                                    columnIndexOrThrow20 = i13;
                                                    columnIndexOrThrow23 = i17;
                                                    columnIndexOrThrow7 = i11;
                                                    columnIndexOrThrow10 = columnIndexOrThrow10;
                                                    cursorQuery = cursor;
                                                    columnIndexOrThrow25 = i18;
                                                    columnIndexOrThrow18 = i9;
                                                    columnIndexOrThrow21 = i14;
                                                    columnIndexOrThrow5 = i7;
                                                    columnIndexOrThrow8 = i12;
                                                    columnIndexOrThrow16 = i5;
                                                    columnIndexOrThrow19 = i10;
                                                    columnIndexOrThrow3 = i3;
                                                    columnIndexOrThrow6 = i8;
                                                    columnIndexOrThrow14 = i;
                                                    columnIndexOrThrow17 = i6;
                                                    columnIndexOrThrow4 = i4;
                                                    columnIndexOrThrow15 = i2;
                                                }
                                                if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                                    string = null;
                                                } else {
                                                    string = cursorQuery.getString(columnIndexOrThrow24);
                                                }
                                                if (cursorQuery.isNull(i18)) {
                                                    string2 = null;
                                                } else {
                                                    string2 = cursorQuery.getString(i18);
                                                }
                                                List<ItemDetail> listFromItemDetailString13 = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromItemDetailString(string2);
                                                if (cursorQuery.isNull(i19)) {
                                                    lValueOf = null;
                                                } else {
                                                    lValueOf = Long.valueOf(cursorQuery.getLong(i19));
                                                }
                                                cursor = cursorQuery;
                                                purchaseDetails = new PurchaseDetails(string, listFromItemDetailString13, FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromTimestamp(lValueOf));
                                                ArrayList arrayList111 = arrayList;
                                                arrayList111.add(new HomeScreenOrder(crewMember, string11, string12, string13, financialInfo, listFromLedgerDetailsString, boolValueOf, string14, purchaseDetails, lValueOf2, i22));
                                                columnIndexOrThrow26 = i19;
                                                columnIndexOrThrow22 = i16;
                                                columnIndexOrThrow9 = i15;
                                                columnIndexOrThrow11 = columnIndexOrThrow11;
                                                columnIndexOrThrow = i21;
                                                columnIndexOrThrow2 = columnIndexOrThrow2;
                                                arrayList = arrayList111;
                                                columnIndexOrThrow20 = i13;
                                                columnIndexOrThrow23 = i17;
                                                columnIndexOrThrow7 = i11;
                                                columnIndexOrThrow10 = columnIndexOrThrow10;
                                                cursorQuery = cursor;
                                                columnIndexOrThrow25 = i18;
                                                columnIndexOrThrow18 = i9;
                                                columnIndexOrThrow21 = i14;
                                                columnIndexOrThrow5 = i7;
                                                columnIndexOrThrow8 = i12;
                                                columnIndexOrThrow16 = i5;
                                                columnIndexOrThrow19 = i10;
                                                columnIndexOrThrow3 = i3;
                                                columnIndexOrThrow6 = i8;
                                                columnIndexOrThrow14 = i;
                                                columnIndexOrThrow17 = i6;
                                                columnIndexOrThrow4 = i4;
                                                columnIndexOrThrow15 = i2;
                                            } else {
                                                i18 = columnIndexOrThrow25;
                                            }
                                            i19 = columnIndexOrThrow26;
                                            if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                                string = null;
                                            } else {
                                                string = cursorQuery.getString(columnIndexOrThrow24);
                                            }
                                            if (cursorQuery.isNull(i18)) {
                                                string2 = null;
                                            } else {
                                                string2 = cursorQuery.getString(i18);
                                            }
                                            List<ItemDetail> listFromItemDetailString14 = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromItemDetailString(string2);
                                            if (cursorQuery.isNull(i19)) {
                                                lValueOf = null;
                                            } else {
                                                lValueOf = Long.valueOf(cursorQuery.getLong(i19));
                                            }
                                            cursor = cursorQuery;
                                            purchaseDetails = new PurchaseDetails(string, listFromItemDetailString14, FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromTimestamp(lValueOf));
                                            ArrayList arrayList112 = arrayList;
                                            arrayList112.add(new HomeScreenOrder(crewMember, string11, string12, string13, financialInfo, listFromLedgerDetailsString, boolValueOf, string14, purchaseDetails, lValueOf2, i22));
                                            columnIndexOrThrow26 = i19;
                                            columnIndexOrThrow22 = i16;
                                            columnIndexOrThrow9 = i15;
                                            columnIndexOrThrow11 = columnIndexOrThrow11;
                                            columnIndexOrThrow = i21;
                                            columnIndexOrThrow2 = columnIndexOrThrow2;
                                            arrayList = arrayList112;
                                            columnIndexOrThrow20 = i13;
                                            columnIndexOrThrow23 = i17;
                                            columnIndexOrThrow7 = i11;
                                            columnIndexOrThrow10 = columnIndexOrThrow10;
                                            cursorQuery = cursor;
                                            columnIndexOrThrow25 = i18;
                                            columnIndexOrThrow18 = i9;
                                            columnIndexOrThrow21 = i14;
                                            columnIndexOrThrow5 = i7;
                                            columnIndexOrThrow8 = i12;
                                            columnIndexOrThrow16 = i5;
                                            columnIndexOrThrow19 = i10;
                                            columnIndexOrThrow3 = i3;
                                            columnIndexOrThrow6 = i8;
                                            columnIndexOrThrow14 = i;
                                            columnIndexOrThrow17 = i6;
                                            columnIndexOrThrow4 = i4;
                                            columnIndexOrThrow15 = i2;
                                        } else {
                                            i3 = columnIndexOrThrow3;
                                            i2 = columnIndexOrThrow15;
                                            i5 = columnIndexOrThrow16;
                                        }
                                        i4 = columnIndexOrThrow4;
                                        i7 = columnIndexOrThrow5;
                                        i6 = columnIndexOrThrow17;
                                        i9 = columnIndexOrThrow18;
                                        i8 = columnIndexOrThrow6;
                                        i11 = columnIndexOrThrow7;
                                        i10 = columnIndexOrThrow19;
                                        i13 = columnIndexOrThrow20;
                                        i12 = columnIndexOrThrow8;
                                        i15 = columnIndexOrThrow9;
                                        i14 = columnIndexOrThrow21;
                                        i16 = columnIndexOrThrow22;
                                        i17 = columnIndexOrThrow23;
                                        if (cursorQuery.isNull(columnIndexOrThrow11)) {
                                            string3 = null;
                                        } else {
                                            string3 = cursorQuery.getString(columnIndexOrThrow11);
                                        }
                                        List<GratuityOption> listFromGratuityOptionString8 = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromGratuityOptionString(string3);
                                        if (cursorQuery.isNull(columnIndexOrThrow12)) {
                                            dValueOf = null;
                                        } else {
                                            dValueOf = Double.valueOf(cursorQuery.getDouble(columnIndexOrThrow12));
                                        }
                                        if (cursorQuery.isNull(i20)) {
                                            dValueOf2 = null;
                                        } else {
                                            dValueOf2 = Double.valueOf(cursorQuery.getDouble(i20));
                                        }
                                        if (cursorQuery.isNull(i)) {
                                            dValueOf3 = null;
                                        } else {
                                            dValueOf3 = Double.valueOf(cursorQuery.getDouble(i));
                                        }
                                        if (cursorQuery.isNull(i2)) {
                                            string4 = null;
                                        } else {
                                            string4 = cursorQuery.getString(i2);
                                        }
                                        if (cursorQuery.isNull(i5)) {
                                            if (cursorQuery.isNull(i5)) {
                                                dValueOf4 = null;
                                            } else {
                                                dValueOf4 = Double.valueOf(cursorQuery.getDouble(i5));
                                            }
                                            if (cursorQuery.isNull(i6)) {
                                                string5 = null;
                                            } else {
                                                string5 = cursorQuery.getString(i6);
                                            }
                                            additionalGratuity = new AdditionalGratuity(dValueOf4, string5);
                                        } else {
                                            if (cursorQuery.isNull(i5)) {
                                                dValueOf4 = null;
                                            } else {
                                                dValueOf4 = Double.valueOf(cursorQuery.getDouble(i5));
                                            }
                                            if (cursorQuery.isNull(i6)) {
                                                string5 = null;
                                            } else {
                                                string5 = cursorQuery.getString(i6);
                                            }
                                            additionalGratuity = new AdditionalGratuity(dValueOf4, string5);
                                        }
                                        if (cursorQuery.isNull(i9)) {
                                            if (cursorQuery.isNull(i9)) {
                                                dValueOf5 = null;
                                            } else {
                                                dValueOf5 = Double.valueOf(cursorQuery.getDouble(i9));
                                            }
                                            if (cursorQuery.isNull(i10)) {
                                                string6 = null;
                                            } else {
                                                string6 = cursorQuery.getString(i10);
                                            }
                                            autoGratuity = new AutoGratuity(dValueOf5, string6);
                                        } else {
                                            if (cursorQuery.isNull(i9)) {
                                                dValueOf5 = null;
                                            } else {
                                                dValueOf5 = Double.valueOf(cursorQuery.getDouble(i9));
                                            }
                                            if (cursorQuery.isNull(i10)) {
                                                string6 = null;
                                            } else {
                                                string6 = cursorQuery.getString(i10);
                                            }
                                            autoGratuity = new AutoGratuity(dValueOf5, string6);
                                        }
                                        if (!cursorQuery.isNull(i13)) {
                                            if (cursorQuery.isNull(i13)) {
                                                string7 = null;
                                            } else {
                                                string7 = cursorQuery.getString(i13);
                                            }
                                            if (cursorQuery.isNull(i14)) {
                                                string8 = null;
                                            } else {
                                                string8 = cursorQuery.getString(i14);
                                            }
                                            if (cursorQuery.isNull(i16)) {
                                                string9 = null;
                                            } else {
                                                string9 = cursorQuery.getString(i16);
                                            }
                                            if (cursorQuery.isNull(i17)) {
                                                string10 = null;
                                            } else {
                                                string10 = cursorQuery.getString(i17);
                                            }
                                            mediaData = new MediaData(string7, string8, string9, string10);
                                        } else {
                                            if (cursorQuery.isNull(i13)) {
                                                string7 = null;
                                            } else {
                                                string7 = cursorQuery.getString(i13);
                                            }
                                            if (cursorQuery.isNull(i14)) {
                                                string8 = null;
                                            } else {
                                                string8 = cursorQuery.getString(i14);
                                            }
                                            if (cursorQuery.isNull(i16)) {
                                                string9 = null;
                                            } else {
                                                string9 = cursorQuery.getString(i16);
                                            }
                                            if (cursorQuery.isNull(i17)) {
                                                string10 = null;
                                            } else {
                                                string10 = cursorQuery.getString(i17);
                                            }
                                            mediaData = new MediaData(string7, string8, string9, string10);
                                        }
                                        financialInfo = new FinancialInfo(additionalGratuity, autoGratuity, mediaData, listFromGratuityOptionString8, dValueOf, dValueOf2, dValueOf3, string4);
                                        columnIndexOrThrow24 = columnIndexOrThrow24;
                                        if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                            i18 = columnIndexOrThrow25;
                                            if (cursorQuery.isNull(i18)) {
                                                i19 = columnIndexOrThrow26;
                                                if (cursorQuery.isNull(i19)) {
                                                    cursor = cursorQuery;
                                                    purchaseDetails = null;
                                                }
                                                ArrayList arrayList113 = arrayList;
                                                arrayList113.add(new HomeScreenOrder(crewMember, string11, string12, string13, financialInfo, listFromLedgerDetailsString, boolValueOf, string14, purchaseDetails, lValueOf2, i22));
                                                columnIndexOrThrow26 = i19;
                                                columnIndexOrThrow22 = i16;
                                                columnIndexOrThrow9 = i15;
                                                columnIndexOrThrow11 = columnIndexOrThrow11;
                                                columnIndexOrThrow = i21;
                                                columnIndexOrThrow2 = columnIndexOrThrow2;
                                                arrayList = arrayList113;
                                                columnIndexOrThrow20 = i13;
                                                columnIndexOrThrow23 = i17;
                                                columnIndexOrThrow7 = i11;
                                                columnIndexOrThrow10 = columnIndexOrThrow10;
                                                cursorQuery = cursor;
                                                columnIndexOrThrow25 = i18;
                                                columnIndexOrThrow18 = i9;
                                                columnIndexOrThrow21 = i14;
                                                columnIndexOrThrow5 = i7;
                                                columnIndexOrThrow8 = i12;
                                                columnIndexOrThrow16 = i5;
                                                columnIndexOrThrow19 = i10;
                                                columnIndexOrThrow3 = i3;
                                                columnIndexOrThrow6 = i8;
                                                columnIndexOrThrow14 = i;
                                                columnIndexOrThrow17 = i6;
                                                columnIndexOrThrow4 = i4;
                                                columnIndexOrThrow15 = i2;
                                            }
                                            if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                                string = null;
                                            } else {
                                                string = cursorQuery.getString(columnIndexOrThrow24);
                                            }
                                            if (cursorQuery.isNull(i18)) {
                                                string2 = null;
                                            } else {
                                                string2 = cursorQuery.getString(i18);
                                            }
                                            List<ItemDetail> listFromItemDetailString15 = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromItemDetailString(string2);
                                            if (cursorQuery.isNull(i19)) {
                                                lValueOf = null;
                                            } else {
                                                lValueOf = Long.valueOf(cursorQuery.getLong(i19));
                                            }
                                            cursor = cursorQuery;
                                            purchaseDetails = new PurchaseDetails(string, listFromItemDetailString15, FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromTimestamp(lValueOf));
                                            ArrayList arrayList114 = arrayList;
                                            arrayList114.add(new HomeScreenOrder(crewMember, string11, string12, string13, financialInfo, listFromLedgerDetailsString, boolValueOf, string14, purchaseDetails, lValueOf2, i22));
                                            columnIndexOrThrow26 = i19;
                                            columnIndexOrThrow22 = i16;
                                            columnIndexOrThrow9 = i15;
                                            columnIndexOrThrow11 = columnIndexOrThrow11;
                                            columnIndexOrThrow = i21;
                                            columnIndexOrThrow2 = columnIndexOrThrow2;
                                            arrayList = arrayList114;
                                            columnIndexOrThrow20 = i13;
                                            columnIndexOrThrow23 = i17;
                                            columnIndexOrThrow7 = i11;
                                            columnIndexOrThrow10 = columnIndexOrThrow10;
                                            cursorQuery = cursor;
                                            columnIndexOrThrow25 = i18;
                                            columnIndexOrThrow18 = i9;
                                            columnIndexOrThrow21 = i14;
                                            columnIndexOrThrow5 = i7;
                                            columnIndexOrThrow8 = i12;
                                            columnIndexOrThrow16 = i5;
                                            columnIndexOrThrow19 = i10;
                                            columnIndexOrThrow3 = i3;
                                            columnIndexOrThrow6 = i8;
                                            columnIndexOrThrow14 = i;
                                            columnIndexOrThrow17 = i6;
                                            columnIndexOrThrow4 = i4;
                                            columnIndexOrThrow15 = i2;
                                        } else {
                                            i18 = columnIndexOrThrow25;
                                        }
                                        i19 = columnIndexOrThrow26;
                                        if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                            string = null;
                                        } else {
                                            string = cursorQuery.getString(columnIndexOrThrow24);
                                        }
                                        if (cursorQuery.isNull(i18)) {
                                            string2 = null;
                                        } else {
                                            string2 = cursorQuery.getString(i18);
                                        }
                                        List<ItemDetail> listFromItemDetailString16 = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromItemDetailString(string2);
                                        if (cursorQuery.isNull(i19)) {
                                            lValueOf = null;
                                        } else {
                                            lValueOf = Long.valueOf(cursorQuery.getLong(i19));
                                        }
                                        cursor = cursorQuery;
                                        purchaseDetails = new PurchaseDetails(string, listFromItemDetailString16, FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromTimestamp(lValueOf));
                                        ArrayList arrayList115 = arrayList;
                                        arrayList115.add(new HomeScreenOrder(crewMember, string11, string12, string13, financialInfo, listFromLedgerDetailsString, boolValueOf, string14, purchaseDetails, lValueOf2, i22));
                                        columnIndexOrThrow26 = i19;
                                        columnIndexOrThrow22 = i16;
                                        columnIndexOrThrow9 = i15;
                                        columnIndexOrThrow11 = columnIndexOrThrow11;
                                        columnIndexOrThrow = i21;
                                        columnIndexOrThrow2 = columnIndexOrThrow2;
                                        arrayList = arrayList115;
                                        columnIndexOrThrow20 = i13;
                                        columnIndexOrThrow23 = i17;
                                        columnIndexOrThrow7 = i11;
                                        columnIndexOrThrow10 = columnIndexOrThrow10;
                                        cursorQuery = cursor;
                                        columnIndexOrThrow25 = i18;
                                        columnIndexOrThrow18 = i9;
                                        columnIndexOrThrow21 = i14;
                                        columnIndexOrThrow5 = i7;
                                        columnIndexOrThrow8 = i12;
                                        columnIndexOrThrow16 = i5;
                                        columnIndexOrThrow19 = i10;
                                        columnIndexOrThrow3 = i3;
                                        columnIndexOrThrow6 = i8;
                                        columnIndexOrThrow14 = i;
                                        columnIndexOrThrow17 = i6;
                                        columnIndexOrThrow4 = i4;
                                        columnIndexOrThrow15 = i2;
                                    } else {
                                        i = columnIndexOrThrow14;
                                        i2 = columnIndexOrThrow15;
                                    }
                                } else {
                                    i = columnIndexOrThrow14;
                                    i2 = columnIndexOrThrow15;
                                    i20 = i20;
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                    i18 = columnIndexOrThrow25;
                                    if (cursorQuery.isNull(i18)) {
                                        i19 = columnIndexOrThrow26;
                                        if (cursorQuery.isNull(i19)) {
                                            cursor = cursorQuery;
                                            purchaseDetails = null;
                                        }
                                        ArrayList arrayList116 = arrayList;
                                        arrayList116.add(new HomeScreenOrder(crewMember, string11, string12, string13, financialInfo, listFromLedgerDetailsString, boolValueOf, string14, purchaseDetails, lValueOf2, i22));
                                        columnIndexOrThrow26 = i19;
                                        columnIndexOrThrow22 = i16;
                                        columnIndexOrThrow9 = i15;
                                        columnIndexOrThrow11 = columnIndexOrThrow11;
                                        columnIndexOrThrow = i21;
                                        columnIndexOrThrow2 = columnIndexOrThrow2;
                                        arrayList = arrayList116;
                                        columnIndexOrThrow20 = i13;
                                        columnIndexOrThrow23 = i17;
                                        columnIndexOrThrow7 = i11;
                                        columnIndexOrThrow10 = columnIndexOrThrow10;
                                        cursorQuery = cursor;
                                        columnIndexOrThrow25 = i18;
                                        columnIndexOrThrow18 = i9;
                                        columnIndexOrThrow21 = i14;
                                        columnIndexOrThrow5 = i7;
                                        columnIndexOrThrow8 = i12;
                                        columnIndexOrThrow16 = i5;
                                        columnIndexOrThrow19 = i10;
                                        columnIndexOrThrow3 = i3;
                                        columnIndexOrThrow6 = i8;
                                        columnIndexOrThrow14 = i;
                                        columnIndexOrThrow17 = i6;
                                        columnIndexOrThrow4 = i4;
                                        columnIndexOrThrow15 = i2;
                                    }
                                    if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                        string = null;
                                    } else {
                                        string = cursorQuery.getString(columnIndexOrThrow24);
                                    }
                                    if (cursorQuery.isNull(i18)) {
                                        string2 = null;
                                    } else {
                                        string2 = cursorQuery.getString(i18);
                                    }
                                    List<ItemDetail> listFromItemDetailString17 = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromItemDetailString(string2);
                                    if (cursorQuery.isNull(i19)) {
                                        lValueOf = null;
                                    } else {
                                        lValueOf = Long.valueOf(cursorQuery.getLong(i19));
                                    }
                                    cursor = cursorQuery;
                                    purchaseDetails = new PurchaseDetails(string, listFromItemDetailString17, FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromTimestamp(lValueOf));
                                    ArrayList arrayList117 = arrayList;
                                    arrayList117.add(new HomeScreenOrder(crewMember, string11, string12, string13, financialInfo, listFromLedgerDetailsString, boolValueOf, string14, purchaseDetails, lValueOf2, i22));
                                    columnIndexOrThrow26 = i19;
                                    columnIndexOrThrow22 = i16;
                                    columnIndexOrThrow9 = i15;
                                    columnIndexOrThrow11 = columnIndexOrThrow11;
                                    columnIndexOrThrow = i21;
                                    columnIndexOrThrow2 = columnIndexOrThrow2;
                                    arrayList = arrayList117;
                                    columnIndexOrThrow20 = i13;
                                    columnIndexOrThrow23 = i17;
                                    columnIndexOrThrow7 = i11;
                                    columnIndexOrThrow10 = columnIndexOrThrow10;
                                    cursorQuery = cursor;
                                    columnIndexOrThrow25 = i18;
                                    columnIndexOrThrow18 = i9;
                                    columnIndexOrThrow21 = i14;
                                    columnIndexOrThrow5 = i7;
                                    columnIndexOrThrow8 = i12;
                                    columnIndexOrThrow16 = i5;
                                    columnIndexOrThrow19 = i10;
                                    columnIndexOrThrow3 = i3;
                                    columnIndexOrThrow6 = i8;
                                    columnIndexOrThrow14 = i;
                                    columnIndexOrThrow17 = i6;
                                    columnIndexOrThrow4 = i4;
                                    columnIndexOrThrow15 = i2;
                                } else {
                                    i18 = columnIndexOrThrow25;
                                }
                                purchaseDetails = new PurchaseDetails(string, listFromItemDetailString17, FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromTimestamp(lValueOf));
                                ArrayList arrayList118 = arrayList;
                                arrayList118.add(new HomeScreenOrder(crewMember, string11, string12, string13, financialInfo, listFromLedgerDetailsString, boolValueOf, string14, purchaseDetails, lValueOf2, i22));
                                columnIndexOrThrow26 = i19;
                                columnIndexOrThrow22 = i16;
                                columnIndexOrThrow9 = i15;
                                columnIndexOrThrow11 = columnIndexOrThrow11;
                                columnIndexOrThrow = i21;
                                columnIndexOrThrow2 = columnIndexOrThrow2;
                                arrayList = arrayList118;
                                columnIndexOrThrow20 = i13;
                                columnIndexOrThrow23 = i17;
                                columnIndexOrThrow7 = i11;
                                columnIndexOrThrow10 = columnIndexOrThrow10;
                                cursorQuery = cursor;
                                columnIndexOrThrow25 = i18;
                                columnIndexOrThrow18 = i9;
                                columnIndexOrThrow21 = i14;
                                columnIndexOrThrow5 = i7;
                                columnIndexOrThrow8 = i12;
                                columnIndexOrThrow16 = i5;
                                columnIndexOrThrow19 = i10;
                                columnIndexOrThrow3 = i3;
                                columnIndexOrThrow6 = i8;
                                columnIndexOrThrow14 = i;
                                columnIndexOrThrow17 = i6;
                                columnIndexOrThrow4 = i4;
                                columnIndexOrThrow15 = i2;
                            } catch (Throwable th) {
                                th = th;
                                cursor.close();
                                throw th;
                            }
                            i3 = columnIndexOrThrow3;
                            i4 = columnIndexOrThrow4;
                            i5 = columnIndexOrThrow16;
                            i6 = columnIndexOrThrow17;
                            i7 = columnIndexOrThrow5;
                            i8 = columnIndexOrThrow6;
                            i9 = columnIndexOrThrow18;
                            i10 = columnIndexOrThrow19;
                            i11 = columnIndexOrThrow7;
                            i12 = columnIndexOrThrow8;
                            i13 = columnIndexOrThrow20;
                            i14 = columnIndexOrThrow21;
                            i15 = columnIndexOrThrow9;
                            i16 = columnIndexOrThrow22;
                            i17 = columnIndexOrThrow23;
                            if (cursorQuery.isNull(columnIndexOrThrow11)) {
                                string3 = null;
                            } else {
                                string3 = cursorQuery.getString(columnIndexOrThrow11);
                            }
                            List<GratuityOption> listFromGratuityOptionString9 = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromGratuityOptionString(string3);
                            if (cursorQuery.isNull(columnIndexOrThrow12)) {
                                dValueOf = null;
                            } else {
                                dValueOf = Double.valueOf(cursorQuery.getDouble(columnIndexOrThrow12));
                            }
                            if (cursorQuery.isNull(i20)) {
                                dValueOf2 = null;
                            } else {
                                dValueOf2 = Double.valueOf(cursorQuery.getDouble(i20));
                            }
                            if (cursorQuery.isNull(i)) {
                                dValueOf3 = null;
                            } else {
                                dValueOf3 = Double.valueOf(cursorQuery.getDouble(i));
                            }
                            if (cursorQuery.isNull(i2)) {
                                string4 = null;
                            } else {
                                string4 = cursorQuery.getString(i2);
                            }
                            if (cursorQuery.isNull(i5)) {
                                if (cursorQuery.isNull(i5)) {
                                    dValueOf4 = null;
                                } else {
                                    dValueOf4 = Double.valueOf(cursorQuery.getDouble(i5));
                                }
                                if (cursorQuery.isNull(i6)) {
                                    string5 = null;
                                } else {
                                    string5 = cursorQuery.getString(i6);
                                }
                                additionalGratuity = new AdditionalGratuity(dValueOf4, string5);
                            } else {
                                if (cursorQuery.isNull(i5)) {
                                    dValueOf4 = null;
                                } else {
                                    dValueOf4 = Double.valueOf(cursorQuery.getDouble(i5));
                                }
                                if (cursorQuery.isNull(i6)) {
                                    string5 = null;
                                } else {
                                    string5 = cursorQuery.getString(i6);
                                }
                                additionalGratuity = new AdditionalGratuity(dValueOf4, string5);
                            }
                            if (cursorQuery.isNull(i9)) {
                                if (cursorQuery.isNull(i9)) {
                                    dValueOf5 = null;
                                } else {
                                    dValueOf5 = Double.valueOf(cursorQuery.getDouble(i9));
                                }
                                if (cursorQuery.isNull(i10)) {
                                    string6 = null;
                                } else {
                                    string6 = cursorQuery.getString(i10);
                                }
                                autoGratuity = new AutoGratuity(dValueOf5, string6);
                            } else {
                                if (cursorQuery.isNull(i9)) {
                                    dValueOf5 = null;
                                } else {
                                    dValueOf5 = Double.valueOf(cursorQuery.getDouble(i9));
                                }
                                if (cursorQuery.isNull(i10)) {
                                    string6 = null;
                                } else {
                                    string6 = cursorQuery.getString(i10);
                                }
                                autoGratuity = new AutoGratuity(dValueOf5, string6);
                            }
                            if (!cursorQuery.isNull(i13)) {
                                if (cursorQuery.isNull(i13)) {
                                    string7 = null;
                                } else {
                                    string7 = cursorQuery.getString(i13);
                                }
                                if (cursorQuery.isNull(i14)) {
                                    string8 = null;
                                } else {
                                    string8 = cursorQuery.getString(i14);
                                }
                                if (cursorQuery.isNull(i16)) {
                                    string9 = null;
                                } else {
                                    string9 = cursorQuery.getString(i16);
                                }
                                if (cursorQuery.isNull(i17)) {
                                    string10 = null;
                                } else {
                                    string10 = cursorQuery.getString(i17);
                                }
                                mediaData = new MediaData(string7, string8, string9, string10);
                            } else {
                                if (cursorQuery.isNull(i13)) {
                                    string7 = null;
                                } else {
                                    string7 = cursorQuery.getString(i13);
                                }
                                if (cursorQuery.isNull(i14)) {
                                    string8 = null;
                                } else {
                                    string8 = cursorQuery.getString(i14);
                                }
                                if (cursorQuery.isNull(i16)) {
                                    string9 = null;
                                } else {
                                    string9 = cursorQuery.getString(i16);
                                }
                                if (cursorQuery.isNull(i17)) {
                                    string10 = null;
                                } else {
                                    string10 = cursorQuery.getString(i17);
                                }
                                mediaData = new MediaData(string7, string8, string9, string10);
                            }
                            financialInfo = new FinancialInfo(additionalGratuity, autoGratuity, mediaData, listFromGratuityOptionString9, dValueOf, dValueOf2, dValueOf3, string4);
                            columnIndexOrThrow24 = columnIndexOrThrow24;
                            i19 = columnIndexOrThrow26;
                            if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                string = null;
                            } else {
                                string = cursorQuery.getString(columnIndexOrThrow24);
                            }
                            if (cursorQuery.isNull(i18)) {
                                string2 = null;
                            } else {
                                string2 = cursorQuery.getString(i18);
                            }
                            List<ItemDetail> listFromItemDetailString18 = FolioHomeScreenOrderDao_Impl.this.__folioConverters.fromItemDetailString(string2);
                            if (cursorQuery.isNull(i19)) {
                                lValueOf = null;
                            } else {
                                lValueOf = Long.valueOf(cursorQuery.getLong(i19));
                            }
                            cursor = cursorQuery;
                        }
                        cursor = cursorQuery;
                        ArrayList arrayList20 = arrayList;
                        FolioHomeScreenOrderDao_Impl.this.__db.setTransactionSuccessful();
                        cursor.close();
                        FolioHomeScreenOrderDao_Impl.this.__db.endTransaction();
                        return arrayList20;
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursorQuery;
                    }
                } catch (Throwable th3) {
                    FolioHomeScreenOrderDao_Impl.this.__db.endTransaction();
                    throw th3;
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
