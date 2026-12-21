package com.go.disney.disneycruise.onboard.folio.data.local;

import android.database.sqlite.SQLiteDatabase;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public final class OnboardFolioDataBase_Impl extends OnboardFolioDataBase {
    private volatile FolioConfigDao _folioConfigDao;
    private volatile FolioContentDao _folioContentDao;
    private volatile FolioDao _folioDao;
    private volatile FolioHomeScreenDataDao _folioHomeScreenDataDao;
    private volatile FolioHomeScreenOrderDao _folioHomeScreenOrderDao;
    private volatile FolioOrderDao _folioOrderDao;
    private volatile FolioPaymentListDao _folioPaymentListDao;
    private volatile FolioPersonDetailDao _folioPersonDetailDao;

    protected SupportSQLiteOpenHelper createOpenHelper(final DatabaseConfiguration config) {
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new RoomOpenHelper.Delegate(8) { // from class: com.go.disney.disneycruise.onboard.folio.data.local.OnboardFolioDataBase_Impl.1
            public void onPostMigrate(final SupportSQLiteDatabase db) {
            }

            public void createAllTables(final SupportSQLiteDatabase db) {
                boolean z = db instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `Order` (`expireTime` TEXT, `personName` TEXT, `cabin` TEXT, `ledgerDetails` TEXT, `gratuityEligible` INTEGER, `orderId` TEXT, `personId` INTEGER, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `crewMember_employeeName` TEXT, `crewMember_employeeNo` INTEGER, `financialInfo_gratuityOptions` TEXT, `financialInfo_subTotal` REAL, `financialInfo_tax` REAL, `financialInfo_totalCharge` REAL, `financialInfo_type` TEXT, `financialInfo_additionalGratuity_amount` REAL, `financialInfo_additionalGratuity_name` TEXT, `financialInfo_autoGratuity_amount` REAL, `financialInfo_autoGratuity_name` TEXT, `financialInfo_gratuityHeaderMedia_title` TEXT, `financialInfo_gratuityHeaderMedia_type` TEXT, `financialInfo_gratuityHeaderMedia_url` TEXT, `financialInfo_gratuityHeaderMedia_alt` TEXT, `purchaseDetails_description` TEXT, `purchaseDetails_itemDetails` TEXT, `purchaseDetails_serviceTime` INTEGER)");
                } else {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `Order` (`expireTime` TEXT, `personName` TEXT, `cabin` TEXT, `ledgerDetails` TEXT, `gratuityEligible` INTEGER, `orderId` TEXT, `personId` INTEGER, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `crewMember_employeeName` TEXT, `crewMember_employeeNo` INTEGER, `financialInfo_gratuityOptions` TEXT, `financialInfo_subTotal` REAL, `financialInfo_tax` REAL, `financialInfo_totalCharge` REAL, `financialInfo_type` TEXT, `financialInfo_additionalGratuity_amount` REAL, `financialInfo_additionalGratuity_name` TEXT, `financialInfo_autoGratuity_amount` REAL, `financialInfo_autoGratuity_name` TEXT, `financialInfo_gratuityHeaderMedia_title` TEXT, `financialInfo_gratuityHeaderMedia_type` TEXT, `financialInfo_gratuityHeaderMedia_url` TEXT, `financialInfo_gratuityHeaderMedia_alt` TEXT, `purchaseDetails_description` TEXT, `purchaseDetails_itemDetails` TEXT, `purchaseDetails_serviceTime` INTEGER)");
                }
                if (!z) {
                    db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_Order_orderId` ON `Order` (`orderId`)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE UNIQUE INDEX IF NOT EXISTS `index_Order_orderId` ON `Order` (`orderId`)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `HomeScreenOrder` (`expireTime` TEXT, `personName` TEXT, `cabin` TEXT, `ledgerDetails` TEXT, `gratuityEligible` INTEGER, `orderId` TEXT, `personId` INTEGER, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `crewMember_employeeName` TEXT, `crewMember_employeeNo` INTEGER, `financialInfo_gratuityOptions` TEXT, `financialInfo_subTotal` REAL, `financialInfo_tax` REAL, `financialInfo_totalCharge` REAL, `financialInfo_type` TEXT, `financialInfo_additionalGratuity_amount` REAL, `financialInfo_additionalGratuity_name` TEXT, `financialInfo_autoGratuity_amount` REAL, `financialInfo_autoGratuity_name` TEXT, `financialInfo_gratuityHeaderMedia_title` TEXT, `financialInfo_gratuityHeaderMedia_type` TEXT, `financialInfo_gratuityHeaderMedia_url` TEXT, `financialInfo_gratuityHeaderMedia_alt` TEXT, `purchaseDetails_description` TEXT, `purchaseDetails_itemDetails` TEXT, `purchaseDetails_serviceTime` INTEGER)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `HomeScreenOrder` (`expireTime` TEXT, `personName` TEXT, `cabin` TEXT, `ledgerDetails` TEXT, `gratuityEligible` INTEGER, `orderId` TEXT, `personId` INTEGER, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `crewMember_employeeName` TEXT, `crewMember_employeeNo` INTEGER, `financialInfo_gratuityOptions` TEXT, `financialInfo_subTotal` REAL, `financialInfo_tax` REAL, `financialInfo_totalCharge` REAL, `financialInfo_type` TEXT, `financialInfo_additionalGratuity_amount` REAL, `financialInfo_additionalGratuity_name` TEXT, `financialInfo_autoGratuity_amount` REAL, `financialInfo_autoGratuity_name` TEXT, `financialInfo_gratuityHeaderMedia_title` TEXT, `financialInfo_gratuityHeaderMedia_type` TEXT, `financialInfo_gratuityHeaderMedia_url` TEXT, `financialInfo_gratuityHeaderMedia_alt` TEXT, `purchaseDetails_description` TEXT, `purchaseDetails_itemDetails` TEXT, `purchaseDetails_serviceTime` INTEGER)");
                }
                if (!z) {
                    db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_HomeScreenOrder_orderId` ON `HomeScreenOrder` (`orderId`)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE UNIQUE INDEX IF NOT EXISTS `index_HomeScreenOrder_orderId` ON `HomeScreenOrder` (`orderId`)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `PersonDetail` (`balanceAmount` REAL, `loggedInPerson` INTEGER, `personId` INTEGER NOT NULL, `sequence` INTEGER NOT NULL, `guest_firstName` TEXT, `guest_lastName` TEXT, `guest_personId` INTEGER, PRIMARY KEY(`personId`))");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `PersonDetail` (`balanceAmount` REAL, `loggedInPerson` INTEGER, `personId` INTEGER NOT NULL, `sequence` INTEGER NOT NULL, `guest_firstName` TEXT, `guest_lastName` TEXT, `guest_personId` INTEGER, PRIMARY KEY(`personId`))");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `folio` (`totalBalance` REAL, `totalCharges` REAL, `totalPayments` REAL, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `folio` (`totalBalance` REAL, `totalCharges` REAL, `totalPayments` REAL, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `content` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `details_buttonLabelAddTip` TEXT, `details_buttonLabelAdjustTip` TEXT, `details_detailsHeader` TEXT, `details_labelExpire` TEXT, `details_labelTotalCharge` TEXT, `details_overviewHeader` TEXT, `details_paymentSuccessIcon` TEXT, `details_paymentSuccessMessage` TEXT, `details_confirmationMedia_title` TEXT, `details_confirmationMedia_type` TEXT, `details_confirmationMedia_url` TEXT, `details_confirmationMedia_alt` TEXT, `details_detailsButtons_ctaAddTipButton_id` TEXT, `details_detailsButtons_ctaAddTipButton_label` TEXT, `details_detailsButtons_ctaAddTipButton_alt` TEXT, `details_detailsButtons_ctaAddTipButton_action` TEXT, `details_detailsButtons_ctaAddTipButton_type` TEXT, `details_detailsButtons_ctaAddTipButton_mobileAnalytics_value` TEXT, `details_detailsButtons_ctaAddTipButton_mobileAnalytics_type` TEXT, `details_detailsButtons_ctaAddTipButton_mobileAnalytics_data_key` TEXT, `details_detailsButtons_ctaAdjustTipButton_id` TEXT, `details_detailsButtons_ctaAdjustTipButton_label` TEXT, `details_detailsButtons_ctaAdjustTipButton_alt` TEXT, `details_detailsButtons_ctaAdjustTipButton_action` TEXT, `details_detailsButtons_ctaAdjustTipButton_type` TEXT, `details_detailsButtons_ctaAdjustTipButton_mobileAnalytics_value` TEXT, `details_detailsButtons_ctaAdjustTipButton_mobileAnalytics_type` TEXT, `details_detailsButtons_ctaAdjustTipButton_mobileAnalytics_data_key` TEXT, `details_detailsButtons_ctaConfirmButton_id` TEXT, `details_detailsButtons_ctaConfirmButton_label` TEXT, `details_detailsButtons_ctaConfirmButton_alt` TEXT, `details_detailsButtons_ctaConfirmButton_action` TEXT, `details_detailsButtons_ctaConfirmButton_type` TEXT, `details_detailsButtons_ctaConfirmButton_mobileAnalytics_value` TEXT, `details_detailsButtons_ctaConfirmButton_mobileAnalytics_type` TEXT, `details_detailsButtons_ctaConfirmButton_mobileAnalytics_data_key` TEXT, `details_stateAnalytics_value` TEXT, `details_stateAnalytics_type` TEXT, `details_stateAnalytics_data_entityType` TEXT, `details_stateAnalytics_data_pageVariant` TEXT, `details_dismissAnalytics_value` TEXT, `details_dismissAnalytics_type` TEXT, `details_dismissAnalytics_data_linkCategory` TEXT, `details_dismissAnalytics_data_pageVariant` TEXT, `modals_errorPin_title` TEXT, `modals_errorPin_message` TEXT, `modals_guestService_title` TEXT, `modals_guestService_message` TEXT, `modals_makeAppointment_title` TEXT, `modals_makeAppointment_message` TEXT, `overview_description` TEXT, `overview_disclaimer` TEXT, `overview_emptyStateMessage` TEXT, `overview_labelCtaAddTip` TEXT, `overview_ctaButton_id` TEXT, `overview_ctaButton_label` TEXT, `overview_ctaButton_alt` TEXT, `overview_ctaButton_action` TEXT, `overview_ctaButton_type` TEXT, `overview_ctaButton_mobileAnalytics_value` TEXT, `overview_ctaButton_mobileAnalytics_type` TEXT, `overview_ctaButton_mobileAnalytics_data_key` TEXT, `overview_link_id` TEXT, `overview_link_label` TEXT, `overview_link_alt` TEXT, `overview_link_action` TEXT, `overview_link_type` TEXT, `overview_link_mobileAnalytics_value` TEXT, `overview_link_mobileAnalytics_type` TEXT, `overview_link_mobileAnalytics_data_key` TEXT, `recent_header` TEXT, `recent_footer_description` TEXT, `recent_footer_title` TEXT, `recent_footer_ctaButton_id` TEXT, `recent_footer_ctaButton_label` TEXT, `recent_footer_ctaButton_alt` TEXT, `recent_footer_ctaButton_action` TEXT, `recent_footer_ctaButton_type` TEXT, `recent_footer_ctaButton_mobileAnalytics_value` TEXT, `recent_footer_ctaButton_mobileAnalytics_type` TEXT, `recent_footer_ctaButton_mobileAnalytics_data_key` TEXT, `recent_stateAnalytics_value` TEXT, `recent_stateAnalytics_type` TEXT, `recent_stateAnalytics_data_entityType` TEXT, `recent_stateAnalytics_data_pageVariant` TEXT, `recent_dismissAnalytics_value` TEXT, `recent_dismissAnalytics_type` TEXT, `recent_dismissAnalytics_data_linkCategory` TEXT, `recent_dismissAnalytics_data_pageVariant` TEXT, `recentAccessibility_header` TEXT, `recentAccessibility_footer_description` TEXT, `recentAccessibility_footer_title` TEXT, `recentAccessibility_footer_ctaButton_id` TEXT, `recentAccessibility_footer_ctaButton_label` TEXT, `recentAccessibility_footer_ctaButton_alt` TEXT, `recentAccessibility_footer_ctaButton_action` TEXT, `recentAccessibility_footer_ctaButton_type` TEXT, `recentAccessibility_footer_ctaButton_mobileAnalytics_value` TEXT, `recentAccessibility_footer_ctaButton_mobileAnalytics_type` TEXT, `recentAccessibility_footer_ctaButton_mobileAnalytics_data_key` TEXT, `detailsAccessibility_overviewHeader` TEXT, `detailsAccessibility_detailsHeader` TEXT, `detailsAccessibility_labelExpire` TEXT, `detailsAccessibility_labelTotalCharge` TEXT, `overviewAccessibility_description` TEXT, `overviewAccessibility_emptyStateMessage` TEXT, `overviewAccessibility_disclaimer` TEXT, `pinScreen_label_title` TEXT, `pinScreen_label_description` TEXT, `pinScreen_label_total` TEXT, `pinScreen_label_pinPlaceholder` TEXT, `pinScreen_pinScreenButtons_ctaHelpButton_id` TEXT, `pinScreen_pinScreenButtons_ctaHelpButton_label` TEXT, `pinScreen_pinScreenButtons_ctaHelpButton_alt` TEXT, `pinScreen_pinScreenButtons_ctaHelpButton_action` TEXT, `pinScreen_pinScreenButtons_ctaHelpButton_type` TEXT, `pinScreen_pinScreenButtons_ctaHelpButton_mobileAnalytics_value` TEXT, `pinScreen_pinScreenButtons_ctaHelpButton_mobileAnalytics_type` TEXT, `pinScreen_pinScreenButtons_ctaHelpButton_mobileAnalytics_data_key` TEXT, `pinScreen_pinScreenButtons_ctaCancelButton_id` TEXT, `pinScreen_pinScreenButtons_ctaCancelButton_label` TEXT, `pinScreen_pinScreenButtons_ctaCancelButton_alt` TEXT, `pinScreen_pinScreenButtons_ctaCancelButton_action` TEXT, `pinScreen_pinScreenButtons_ctaCancelButton_type` TEXT, `pinScreen_pinScreenButtons_ctaCancelButton_mobileAnalytics_value` TEXT, `pinScreen_pinScreenButtons_ctaCancelButton_mobileAnalytics_type` TEXT, `pinScreen_pinScreenButtons_ctaCancelButton_mobileAnalytics_data_key` TEXT, `pinScreen_pinScreenButtons_ctaConfirmButton_id` TEXT, `pinScreen_pinScreenButtons_ctaConfirmButton_label` TEXT, `pinScreen_pinScreenButtons_ctaConfirmButton_alt` TEXT, `pinScreen_pinScreenButtons_ctaConfirmButton_action` TEXT, `pinScreen_pinScreenButtons_ctaConfirmButton_type` TEXT, `pinScreen_pinScreenButtons_ctaConfirmButton_mobileAnalytics_value` TEXT, `pinScreen_pinScreenButtons_ctaConfirmButton_mobileAnalytics_type` TEXT, `pinScreen_pinScreenButtons_ctaConfirmButton_mobileAnalytics_data_key` TEXT, `pinScreen_stateAnalytics_value` TEXT, `pinScreen_stateAnalytics_type` TEXT, `pinScreen_stateAnalytics_data_entityType` TEXT, `pinScreen_stateAnalytics_data_pageVariant` TEXT, `pinScreen_dismissAnalytics_value` TEXT, `pinScreen_dismissAnalytics_type` TEXT, `pinScreen_dismissAnalytics_data_linkCategory` TEXT, `pinScreen_dismissAnalytics_data_pageVariant` TEXT, `pinScreenAccessibility_label_title` TEXT, `pinScreenAccessibility_label_description` TEXT, `pinScreenAccessibility_label_total` TEXT, `pinScreenAccessibility_label_pinPlaceholder` TEXT, `modalsAccessibility_errorPin_title` TEXT, `modalsAccessibility_errorPin_message` TEXT, `modalsAccessibility_guestService_title` TEXT, `modalsAccessibility_guestService_message` TEXT, `modalsAccessibility_makeAppointment_title` TEXT, `modalsAccessibility_makeAppointment_message` TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `content` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `details_buttonLabelAddTip` TEXT, `details_buttonLabelAdjustTip` TEXT, `details_detailsHeader` TEXT, `details_labelExpire` TEXT, `details_labelTotalCharge` TEXT, `details_overviewHeader` TEXT, `details_paymentSuccessIcon` TEXT, `details_paymentSuccessMessage` TEXT, `details_confirmationMedia_title` TEXT, `details_confirmationMedia_type` TEXT, `details_confirmationMedia_url` TEXT, `details_confirmationMedia_alt` TEXT, `details_detailsButtons_ctaAddTipButton_id` TEXT, `details_detailsButtons_ctaAddTipButton_label` TEXT, `details_detailsButtons_ctaAddTipButton_alt` TEXT, `details_detailsButtons_ctaAddTipButton_action` TEXT, `details_detailsButtons_ctaAddTipButton_type` TEXT, `details_detailsButtons_ctaAddTipButton_mobileAnalytics_value` TEXT, `details_detailsButtons_ctaAddTipButton_mobileAnalytics_type` TEXT, `details_detailsButtons_ctaAddTipButton_mobileAnalytics_data_key` TEXT, `details_detailsButtons_ctaAdjustTipButton_id` TEXT, `details_detailsButtons_ctaAdjustTipButton_label` TEXT, `details_detailsButtons_ctaAdjustTipButton_alt` TEXT, `details_detailsButtons_ctaAdjustTipButton_action` TEXT, `details_detailsButtons_ctaAdjustTipButton_type` TEXT, `details_detailsButtons_ctaAdjustTipButton_mobileAnalytics_value` TEXT, `details_detailsButtons_ctaAdjustTipButton_mobileAnalytics_type` TEXT, `details_detailsButtons_ctaAdjustTipButton_mobileAnalytics_data_key` TEXT, `details_detailsButtons_ctaConfirmButton_id` TEXT, `details_detailsButtons_ctaConfirmButton_label` TEXT, `details_detailsButtons_ctaConfirmButton_alt` TEXT, `details_detailsButtons_ctaConfirmButton_action` TEXT, `details_detailsButtons_ctaConfirmButton_type` TEXT, `details_detailsButtons_ctaConfirmButton_mobileAnalytics_value` TEXT, `details_detailsButtons_ctaConfirmButton_mobileAnalytics_type` TEXT, `details_detailsButtons_ctaConfirmButton_mobileAnalytics_data_key` TEXT, `details_stateAnalytics_value` TEXT, `details_stateAnalytics_type` TEXT, `details_stateAnalytics_data_entityType` TEXT, `details_stateAnalytics_data_pageVariant` TEXT, `details_dismissAnalytics_value` TEXT, `details_dismissAnalytics_type` TEXT, `details_dismissAnalytics_data_linkCategory` TEXT, `details_dismissAnalytics_data_pageVariant` TEXT, `modals_errorPin_title` TEXT, `modals_errorPin_message` TEXT, `modals_guestService_title` TEXT, `modals_guestService_message` TEXT, `modals_makeAppointment_title` TEXT, `modals_makeAppointment_message` TEXT, `overview_description` TEXT, `overview_disclaimer` TEXT, `overview_emptyStateMessage` TEXT, `overview_labelCtaAddTip` TEXT, `overview_ctaButton_id` TEXT, `overview_ctaButton_label` TEXT, `overview_ctaButton_alt` TEXT, `overview_ctaButton_action` TEXT, `overview_ctaButton_type` TEXT, `overview_ctaButton_mobileAnalytics_value` TEXT, `overview_ctaButton_mobileAnalytics_type` TEXT, `overview_ctaButton_mobileAnalytics_data_key` TEXT, `overview_link_id` TEXT, `overview_link_label` TEXT, `overview_link_alt` TEXT, `overview_link_action` TEXT, `overview_link_type` TEXT, `overview_link_mobileAnalytics_value` TEXT, `overview_link_mobileAnalytics_type` TEXT, `overview_link_mobileAnalytics_data_key` TEXT, `recent_header` TEXT, `recent_footer_description` TEXT, `recent_footer_title` TEXT, `recent_footer_ctaButton_id` TEXT, `recent_footer_ctaButton_label` TEXT, `recent_footer_ctaButton_alt` TEXT, `recent_footer_ctaButton_action` TEXT, `recent_footer_ctaButton_type` TEXT, `recent_footer_ctaButton_mobileAnalytics_value` TEXT, `recent_footer_ctaButton_mobileAnalytics_type` TEXT, `recent_footer_ctaButton_mobileAnalytics_data_key` TEXT, `recent_stateAnalytics_value` TEXT, `recent_stateAnalytics_type` TEXT, `recent_stateAnalytics_data_entityType` TEXT, `recent_stateAnalytics_data_pageVariant` TEXT, `recent_dismissAnalytics_value` TEXT, `recent_dismissAnalytics_type` TEXT, `recent_dismissAnalytics_data_linkCategory` TEXT, `recent_dismissAnalytics_data_pageVariant` TEXT, `recentAccessibility_header` TEXT, `recentAccessibility_footer_description` TEXT, `recentAccessibility_footer_title` TEXT, `recentAccessibility_footer_ctaButton_id` TEXT, `recentAccessibility_footer_ctaButton_label` TEXT, `recentAccessibility_footer_ctaButton_alt` TEXT, `recentAccessibility_footer_ctaButton_action` TEXT, `recentAccessibility_footer_ctaButton_type` TEXT, `recentAccessibility_footer_ctaButton_mobileAnalytics_value` TEXT, `recentAccessibility_footer_ctaButton_mobileAnalytics_type` TEXT, `recentAccessibility_footer_ctaButton_mobileAnalytics_data_key` TEXT, `detailsAccessibility_overviewHeader` TEXT, `detailsAccessibility_detailsHeader` TEXT, `detailsAccessibility_labelExpire` TEXT, `detailsAccessibility_labelTotalCharge` TEXT, `overviewAccessibility_description` TEXT, `overviewAccessibility_emptyStateMessage` TEXT, `overviewAccessibility_disclaimer` TEXT, `pinScreen_label_title` TEXT, `pinScreen_label_description` TEXT, `pinScreen_label_total` TEXT, `pinScreen_label_pinPlaceholder` TEXT, `pinScreen_pinScreenButtons_ctaHelpButton_id` TEXT, `pinScreen_pinScreenButtons_ctaHelpButton_label` TEXT, `pinScreen_pinScreenButtons_ctaHelpButton_alt` TEXT, `pinScreen_pinScreenButtons_ctaHelpButton_action` TEXT, `pinScreen_pinScreenButtons_ctaHelpButton_type` TEXT, `pinScreen_pinScreenButtons_ctaHelpButton_mobileAnalytics_value` TEXT, `pinScreen_pinScreenButtons_ctaHelpButton_mobileAnalytics_type` TEXT, `pinScreen_pinScreenButtons_ctaHelpButton_mobileAnalytics_data_key` TEXT, `pinScreen_pinScreenButtons_ctaCancelButton_id` TEXT, `pinScreen_pinScreenButtons_ctaCancelButton_label` TEXT, `pinScreen_pinScreenButtons_ctaCancelButton_alt` TEXT, `pinScreen_pinScreenButtons_ctaCancelButton_action` TEXT, `pinScreen_pinScreenButtons_ctaCancelButton_type` TEXT, `pinScreen_pinScreenButtons_ctaCancelButton_mobileAnalytics_value` TEXT, `pinScreen_pinScreenButtons_ctaCancelButton_mobileAnalytics_type` TEXT, `pinScreen_pinScreenButtons_ctaCancelButton_mobileAnalytics_data_key` TEXT, `pinScreen_pinScreenButtons_ctaConfirmButton_id` TEXT, `pinScreen_pinScreenButtons_ctaConfirmButton_label` TEXT, `pinScreen_pinScreenButtons_ctaConfirmButton_alt` TEXT, `pinScreen_pinScreenButtons_ctaConfirmButton_action` TEXT, `pinScreen_pinScreenButtons_ctaConfirmButton_type` TEXT, `pinScreen_pinScreenButtons_ctaConfirmButton_mobileAnalytics_value` TEXT, `pinScreen_pinScreenButtons_ctaConfirmButton_mobileAnalytics_type` TEXT, `pinScreen_pinScreenButtons_ctaConfirmButton_mobileAnalytics_data_key` TEXT, `pinScreen_stateAnalytics_value` TEXT, `pinScreen_stateAnalytics_type` TEXT, `pinScreen_stateAnalytics_data_entityType` TEXT, `pinScreen_stateAnalytics_data_pageVariant` TEXT, `pinScreen_dismissAnalytics_value` TEXT, `pinScreen_dismissAnalytics_type` TEXT, `pinScreen_dismissAnalytics_data_linkCategory` TEXT, `pinScreen_dismissAnalytics_data_pageVariant` TEXT, `pinScreenAccessibility_label_title` TEXT, `pinScreenAccessibility_label_description` TEXT, `pinScreenAccessibility_label_total` TEXT, `pinScreenAccessibility_label_pinPlaceholder` TEXT, `modalsAccessibility_errorPin_title` TEXT, `modalsAccessibility_errorPin_message` TEXT, `modalsAccessibility_guestService_title` TEXT, `modalsAccessibility_guestService_message` TEXT, `modalsAccessibility_makeAppointment_title` TEXT, `modalsAccessibility_makeAppointment_message` TEXT)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `config` (`orderMgmtSystemDisplayOpenOrders` INTEGER, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `config` (`orderMgmtSystemDisplayOpenOrders` INTEGER, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `FolioHomeScreenData` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `content_title` TEXT, `content_subTitle` TEXT, `contentAccessibility_title` TEXT, `contentAccessibility_subTitle` TEXT, `ctaButton_id` TEXT, `ctaButton_label` TEXT, `ctaButton_alt` TEXT, `ctaButton_action` TEXT, `ctaButton_type` TEXT, `ctaButton_mobileAnalytics_value` TEXT, `ctaButton_mobileAnalytics_type` TEXT, `ctaButton_mobileAnalytics_data_key` TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `FolioHomeScreenData` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `content_title` TEXT, `content_subTitle` TEXT, `contentAccessibility_title` TEXT, `contentAccessibility_subTitle` TEXT, `ctaButton_id` TEXT, `ctaButton_label` TEXT, `ctaButton_alt` TEXT, `ctaButton_action` TEXT, `ctaButton_type` TEXT, `ctaButton_mobileAnalytics_value` TEXT, `ctaButton_mobileAnalytics_type` TEXT, `ctaButton_mobileAnalytics_data_key` TEXT)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `PaymentList` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `paymentId` TEXT, `description` TEXT, `type` TEXT, `amount` REAL, `date` INTEGER)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `PaymentList` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `paymentId` TEXT, `description` TEXT, `type` TEXT, `amount` REAL, `date` INTEGER)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                }
                if (!z) {
                    db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '51fdc49cf507c90d1b7357a960fcd27d')");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '51fdc49cf507c90d1b7357a960fcd27d')");
                }
            }

            public void dropAllTables(final SupportSQLiteDatabase db) {
                boolean z = db instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `Order`");
                } else {
                    db.execSQL("DROP TABLE IF EXISTS `Order`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `HomeScreenOrder`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `HomeScreenOrder`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `PersonDetail`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `PersonDetail`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `folio`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `folio`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `content`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `content`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `config`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `config`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `FolioHomeScreenData`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `FolioHomeScreenData`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `PaymentList`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `PaymentList`");
                }
                List list = ((RoomDatabase) OnboardFolioDataBase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onDestructiveMigration(db);
                    }
                }
            }

            public void onCreate(final SupportSQLiteDatabase db) {
                List list = ((RoomDatabase) OnboardFolioDataBase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onCreate(db);
                    }
                }
            }

            public void onOpen(final SupportSQLiteDatabase db) {
                ((RoomDatabase) OnboardFolioDataBase_Impl.this).mDatabase = db;
                OnboardFolioDataBase_Impl.this.internalInitInvalidationTracker(db);
                List list = ((RoomDatabase) OnboardFolioDataBase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onOpen(db);
                    }
                }
            }

            public void onPreMigrate(final SupportSQLiteDatabase db) {
                DBUtil.dropFtsSyncTriggers(db);
            }

            public RoomOpenHelper.ValidationResult onValidateSchema(final SupportSQLiteDatabase db) {
                HashMap map = new HashMap(26);
                map.put("expireTime", new TableInfo.Column("expireTime", "TEXT", false, 0, (String) null, 1));
                map.put("personName", new TableInfo.Column("personName", "TEXT", false, 0, (String) null, 1));
                map.put("cabin", new TableInfo.Column("cabin", "TEXT", false, 0, (String) null, 1));
                map.put("ledgerDetails", new TableInfo.Column("ledgerDetails", "TEXT", false, 0, (String) null, 1));
                map.put("gratuityEligible", new TableInfo.Column("gratuityEligible", "INTEGER", false, 0, (String) null, 1));
                map.put("orderId", new TableInfo.Column("orderId", "TEXT", false, 0, (String) null, 1));
                map.put("personId", new TableInfo.Column("personId", "INTEGER", false, 0, (String) null, 1));
                map.put(AnalyticsConstants.EVENT_ID, new TableInfo.Column(AnalyticsConstants.EVENT_ID, "INTEGER", true, 1, (String) null, 1));
                map.put("crewMember_employeeName", new TableInfo.Column("crewMember_employeeName", "TEXT", false, 0, (String) null, 1));
                map.put("crewMember_employeeNo", new TableInfo.Column("crewMember_employeeNo", "INTEGER", false, 0, (String) null, 1));
                map.put("financialInfo_gratuityOptions", new TableInfo.Column("financialInfo_gratuityOptions", "TEXT", false, 0, (String) null, 1));
                map.put("financialInfo_subTotal", new TableInfo.Column("financialInfo_subTotal", "REAL", false, 0, (String) null, 1));
                map.put("financialInfo_tax", new TableInfo.Column("financialInfo_tax", "REAL", false, 0, (String) null, 1));
                map.put("financialInfo_totalCharge", new TableInfo.Column("financialInfo_totalCharge", "REAL", false, 0, (String) null, 1));
                map.put("financialInfo_type", new TableInfo.Column("financialInfo_type", "TEXT", false, 0, (String) null, 1));
                map.put("financialInfo_additionalGratuity_amount", new TableInfo.Column("financialInfo_additionalGratuity_amount", "REAL", false, 0, (String) null, 1));
                map.put("financialInfo_additionalGratuity_name", new TableInfo.Column("financialInfo_additionalGratuity_name", "TEXT", false, 0, (String) null, 1));
                map.put("financialInfo_autoGratuity_amount", new TableInfo.Column("financialInfo_autoGratuity_amount", "REAL", false, 0, (String) null, 1));
                map.put("financialInfo_autoGratuity_name", new TableInfo.Column("financialInfo_autoGratuity_name", "TEXT", false, 0, (String) null, 1));
                map.put("financialInfo_gratuityHeaderMedia_title", new TableInfo.Column("financialInfo_gratuityHeaderMedia_title", "TEXT", false, 0, (String) null, 1));
                map.put("financialInfo_gratuityHeaderMedia_type", new TableInfo.Column("financialInfo_gratuityHeaderMedia_type", "TEXT", false, 0, (String) null, 1));
                map.put("financialInfo_gratuityHeaderMedia_url", new TableInfo.Column("financialInfo_gratuityHeaderMedia_url", "TEXT", false, 0, (String) null, 1));
                map.put("financialInfo_gratuityHeaderMedia_alt", new TableInfo.Column("financialInfo_gratuityHeaderMedia_alt", "TEXT", false, 0, (String) null, 1));
                map.put("purchaseDetails_description", new TableInfo.Column("purchaseDetails_description", "TEXT", false, 0, (String) null, 1));
                map.put("purchaseDetails_itemDetails", new TableInfo.Column("purchaseDetails_itemDetails", "TEXT", false, 0, (String) null, 1));
                map.put("purchaseDetails_serviceTime", new TableInfo.Column("purchaseDetails_serviceTime", "INTEGER", false, 0, (String) null, 1));
                HashSet hashSet = new HashSet(0);
                HashSet hashSet2 = new HashSet(1);
                hashSet2.add(new TableInfo.Index("index_Order_orderId", true, Arrays.asList("orderId"), Arrays.asList("ASC")));
                TableInfo tableInfo = new TableInfo("Order", map, hashSet, hashSet2);
                TableInfo tableInfo2 = TableInfo.read(db, "Order");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenHelper.ValidationResult(false, "Order(com.go.disney.disneycruise.onboard.model.folio.Order).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                HashMap map2 = new HashMap(26);
                map2.put("expireTime", new TableInfo.Column("expireTime", "TEXT", false, 0, (String) null, 1));
                map2.put("personName", new TableInfo.Column("personName", "TEXT", false, 0, (String) null, 1));
                map2.put("cabin", new TableInfo.Column("cabin", "TEXT", false, 0, (String) null, 1));
                map2.put("ledgerDetails", new TableInfo.Column("ledgerDetails", "TEXT", false, 0, (String) null, 1));
                map2.put("gratuityEligible", new TableInfo.Column("gratuityEligible", "INTEGER", false, 0, (String) null, 1));
                map2.put("orderId", new TableInfo.Column("orderId", "TEXT", false, 0, (String) null, 1));
                map2.put("personId", new TableInfo.Column("personId", "INTEGER", false, 0, (String) null, 1));
                map2.put(AnalyticsConstants.EVENT_ID, new TableInfo.Column(AnalyticsConstants.EVENT_ID, "INTEGER", true, 1, (String) null, 1));
                map2.put("crewMember_employeeName", new TableInfo.Column("crewMember_employeeName", "TEXT", false, 0, (String) null, 1));
                map2.put("crewMember_employeeNo", new TableInfo.Column("crewMember_employeeNo", "INTEGER", false, 0, (String) null, 1));
                map2.put("financialInfo_gratuityOptions", new TableInfo.Column("financialInfo_gratuityOptions", "TEXT", false, 0, (String) null, 1));
                map2.put("financialInfo_subTotal", new TableInfo.Column("financialInfo_subTotal", "REAL", false, 0, (String) null, 1));
                map2.put("financialInfo_tax", new TableInfo.Column("financialInfo_tax", "REAL", false, 0, (String) null, 1));
                map2.put("financialInfo_totalCharge", new TableInfo.Column("financialInfo_totalCharge", "REAL", false, 0, (String) null, 1));
                map2.put("financialInfo_type", new TableInfo.Column("financialInfo_type", "TEXT", false, 0, (String) null, 1));
                map2.put("financialInfo_additionalGratuity_amount", new TableInfo.Column("financialInfo_additionalGratuity_amount", "REAL", false, 0, (String) null, 1));
                map2.put("financialInfo_additionalGratuity_name", new TableInfo.Column("financialInfo_additionalGratuity_name", "TEXT", false, 0, (String) null, 1));
                map2.put("financialInfo_autoGratuity_amount", new TableInfo.Column("financialInfo_autoGratuity_amount", "REAL", false, 0, (String) null, 1));
                map2.put("financialInfo_autoGratuity_name", new TableInfo.Column("financialInfo_autoGratuity_name", "TEXT", false, 0, (String) null, 1));
                map2.put("financialInfo_gratuityHeaderMedia_title", new TableInfo.Column("financialInfo_gratuityHeaderMedia_title", "TEXT", false, 0, (String) null, 1));
                map2.put("financialInfo_gratuityHeaderMedia_type", new TableInfo.Column("financialInfo_gratuityHeaderMedia_type", "TEXT", false, 0, (String) null, 1));
                map2.put("financialInfo_gratuityHeaderMedia_url", new TableInfo.Column("financialInfo_gratuityHeaderMedia_url", "TEXT", false, 0, (String) null, 1));
                map2.put("financialInfo_gratuityHeaderMedia_alt", new TableInfo.Column("financialInfo_gratuityHeaderMedia_alt", "TEXT", false, 0, (String) null, 1));
                map2.put("purchaseDetails_description", new TableInfo.Column("purchaseDetails_description", "TEXT", false, 0, (String) null, 1));
                map2.put("purchaseDetails_itemDetails", new TableInfo.Column("purchaseDetails_itemDetails", "TEXT", false, 0, (String) null, 1));
                map2.put("purchaseDetails_serviceTime", new TableInfo.Column("purchaseDetails_serviceTime", "INTEGER", false, 0, (String) null, 1));
                HashSet hashSet3 = new HashSet(0);
                HashSet hashSet4 = new HashSet(1);
                hashSet4.add(new TableInfo.Index("index_HomeScreenOrder_orderId", true, Arrays.asList("orderId"), Arrays.asList("ASC")));
                TableInfo tableInfo3 = new TableInfo("HomeScreenOrder", map2, hashSet3, hashSet4);
                TableInfo tableInfo4 = TableInfo.read(db, "HomeScreenOrder");
                if (!tableInfo3.equals(tableInfo4)) {
                    return new RoomOpenHelper.ValidationResult(false, "HomeScreenOrder(com.go.disney.disneycruise.onboard.model.folio.HomeScreenOrder).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
                }
                HashMap map3 = new HashMap(7);
                map3.put("balanceAmount", new TableInfo.Column("balanceAmount", "REAL", false, 0, (String) null, 1));
                map3.put("loggedInPerson", new TableInfo.Column("loggedInPerson", "INTEGER", false, 0, (String) null, 1));
                map3.put("personId", new TableInfo.Column("personId", "INTEGER", true, 1, (String) null, 1));
                map3.put("sequence", new TableInfo.Column("sequence", "INTEGER", true, 0, (String) null, 1));
                map3.put("guest_firstName", new TableInfo.Column("guest_firstName", "TEXT", false, 0, (String) null, 1));
                map3.put("guest_lastName", new TableInfo.Column("guest_lastName", "TEXT", false, 0, (String) null, 1));
                map3.put("guest_personId", new TableInfo.Column("guest_personId", "INTEGER", false, 0, (String) null, 1));
                TableInfo tableInfo5 = new TableInfo("PersonDetail", map3, new HashSet(0), new HashSet(0));
                TableInfo tableInfo6 = TableInfo.read(db, "PersonDetail");
                if (!tableInfo5.equals(tableInfo6)) {
                    return new RoomOpenHelper.ValidationResult(false, "PersonDetail(com.go.disney.disneycruise.onboard.model.folio.PersonDetail).\n Expected:\n" + tableInfo5 + "\n Found:\n" + tableInfo6);
                }
                HashMap map4 = new HashMap(4);
                map4.put("totalBalance", new TableInfo.Column("totalBalance", "REAL", false, 0, (String) null, 1));
                map4.put("totalCharges", new TableInfo.Column("totalCharges", "REAL", false, 0, (String) null, 1));
                map4.put("totalPayments", new TableInfo.Column("totalPayments", "REAL", false, 0, (String) null, 1));
                map4.put(AnalyticsConstants.EVENT_ID, new TableInfo.Column(AnalyticsConstants.EVENT_ID, "INTEGER", true, 1, (String) null, 1));
                TableInfo tableInfo7 = new TableInfo(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.FOLIO_PRESENCE, map4, new HashSet(0), new HashSet(0));
                TableInfo tableInfo8 = TableInfo.read(db, com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.FOLIO_PRESENCE);
                if (!tableInfo7.equals(tableInfo8)) {
                    return new RoomOpenHelper.ValidationResult(false, "folio(com.go.disney.disneycruise.onboard.model.folio.Folio).\n Expected:\n" + tableInfo7 + "\n Found:\n" + tableInfo8);
                }
                HashMap map5 = new HashMap(154);
                map5.put(AnalyticsConstants.EVENT_ID, new TableInfo.Column(AnalyticsConstants.EVENT_ID, "INTEGER", true, 1, (String) null, 1));
                map5.put("details_buttonLabelAddTip", new TableInfo.Column("details_buttonLabelAddTip", "TEXT", false, 0, (String) null, 1));
                map5.put("details_buttonLabelAdjustTip", new TableInfo.Column("details_buttonLabelAdjustTip", "TEXT", false, 0, (String) null, 1));
                map5.put("details_detailsHeader", new TableInfo.Column("details_detailsHeader", "TEXT", false, 0, (String) null, 1));
                map5.put("details_labelExpire", new TableInfo.Column("details_labelExpire", "TEXT", false, 0, (String) null, 1));
                map5.put("details_labelTotalCharge", new TableInfo.Column("details_labelTotalCharge", "TEXT", false, 0, (String) null, 1));
                map5.put("details_overviewHeader", new TableInfo.Column("details_overviewHeader", "TEXT", false, 0, (String) null, 1));
                map5.put("details_paymentSuccessIcon", new TableInfo.Column("details_paymentSuccessIcon", "TEXT", false, 0, (String) null, 1));
                map5.put("details_paymentSuccessMessage", new TableInfo.Column("details_paymentSuccessMessage", "TEXT", false, 0, (String) null, 1));
                map5.put("details_confirmationMedia_title", new TableInfo.Column("details_confirmationMedia_title", "TEXT", false, 0, (String) null, 1));
                map5.put("details_confirmationMedia_type", new TableInfo.Column("details_confirmationMedia_type", "TEXT", false, 0, (String) null, 1));
                map5.put("details_confirmationMedia_url", new TableInfo.Column("details_confirmationMedia_url", "TEXT", false, 0, (String) null, 1));
                map5.put("details_confirmationMedia_alt", new TableInfo.Column("details_confirmationMedia_alt", "TEXT", false, 0, (String) null, 1));
                map5.put("details_detailsButtons_ctaAddTipButton_id", new TableInfo.Column("details_detailsButtons_ctaAddTipButton_id", "TEXT", false, 0, (String) null, 1));
                map5.put("details_detailsButtons_ctaAddTipButton_label", new TableInfo.Column("details_detailsButtons_ctaAddTipButton_label", "TEXT", false, 0, (String) null, 1));
                map5.put("details_detailsButtons_ctaAddTipButton_alt", new TableInfo.Column("details_detailsButtons_ctaAddTipButton_alt", "TEXT", false, 0, (String) null, 1));
                map5.put("details_detailsButtons_ctaAddTipButton_action", new TableInfo.Column("details_detailsButtons_ctaAddTipButton_action", "TEXT", false, 0, (String) null, 1));
                map5.put("details_detailsButtons_ctaAddTipButton_type", new TableInfo.Column("details_detailsButtons_ctaAddTipButton_type", "TEXT", false, 0, (String) null, 1));
                map5.put("details_detailsButtons_ctaAddTipButton_mobileAnalytics_value", new TableInfo.Column("details_detailsButtons_ctaAddTipButton_mobileAnalytics_value", "TEXT", false, 0, (String) null, 1));
                map5.put("details_detailsButtons_ctaAddTipButton_mobileAnalytics_type", new TableInfo.Column("details_detailsButtons_ctaAddTipButton_mobileAnalytics_type", "TEXT", false, 0, (String) null, 1));
                map5.put("details_detailsButtons_ctaAddTipButton_mobileAnalytics_data_key", new TableInfo.Column("details_detailsButtons_ctaAddTipButton_mobileAnalytics_data_key", "TEXT", false, 0, (String) null, 1));
                map5.put("details_detailsButtons_ctaAdjustTipButton_id", new TableInfo.Column("details_detailsButtons_ctaAdjustTipButton_id", "TEXT", false, 0, (String) null, 1));
                map5.put("details_detailsButtons_ctaAdjustTipButton_label", new TableInfo.Column("details_detailsButtons_ctaAdjustTipButton_label", "TEXT", false, 0, (String) null, 1));
                map5.put("details_detailsButtons_ctaAdjustTipButton_alt", new TableInfo.Column("details_detailsButtons_ctaAdjustTipButton_alt", "TEXT", false, 0, (String) null, 1));
                map5.put("details_detailsButtons_ctaAdjustTipButton_action", new TableInfo.Column("details_detailsButtons_ctaAdjustTipButton_action", "TEXT", false, 0, (String) null, 1));
                map5.put("details_detailsButtons_ctaAdjustTipButton_type", new TableInfo.Column("details_detailsButtons_ctaAdjustTipButton_type", "TEXT", false, 0, (String) null, 1));
                map5.put("details_detailsButtons_ctaAdjustTipButton_mobileAnalytics_value", new TableInfo.Column("details_detailsButtons_ctaAdjustTipButton_mobileAnalytics_value", "TEXT", false, 0, (String) null, 1));
                map5.put("details_detailsButtons_ctaAdjustTipButton_mobileAnalytics_type", new TableInfo.Column("details_detailsButtons_ctaAdjustTipButton_mobileAnalytics_type", "TEXT", false, 0, (String) null, 1));
                map5.put("details_detailsButtons_ctaAdjustTipButton_mobileAnalytics_data_key", new TableInfo.Column("details_detailsButtons_ctaAdjustTipButton_mobileAnalytics_data_key", "TEXT", false, 0, (String) null, 1));
                map5.put("details_detailsButtons_ctaConfirmButton_id", new TableInfo.Column("details_detailsButtons_ctaConfirmButton_id", "TEXT", false, 0, (String) null, 1));
                map5.put("details_detailsButtons_ctaConfirmButton_label", new TableInfo.Column("details_detailsButtons_ctaConfirmButton_label", "TEXT", false, 0, (String) null, 1));
                map5.put("details_detailsButtons_ctaConfirmButton_alt", new TableInfo.Column("details_detailsButtons_ctaConfirmButton_alt", "TEXT", false, 0, (String) null, 1));
                map5.put("details_detailsButtons_ctaConfirmButton_action", new TableInfo.Column("details_detailsButtons_ctaConfirmButton_action", "TEXT", false, 0, (String) null, 1));
                map5.put("details_detailsButtons_ctaConfirmButton_type", new TableInfo.Column("details_detailsButtons_ctaConfirmButton_type", "TEXT", false, 0, (String) null, 1));
                map5.put("details_detailsButtons_ctaConfirmButton_mobileAnalytics_value", new TableInfo.Column("details_detailsButtons_ctaConfirmButton_mobileAnalytics_value", "TEXT", false, 0, (String) null, 1));
                map5.put("details_detailsButtons_ctaConfirmButton_mobileAnalytics_type", new TableInfo.Column("details_detailsButtons_ctaConfirmButton_mobileAnalytics_type", "TEXT", false, 0, (String) null, 1));
                map5.put("details_detailsButtons_ctaConfirmButton_mobileAnalytics_data_key", new TableInfo.Column("details_detailsButtons_ctaConfirmButton_mobileAnalytics_data_key", "TEXT", false, 0, (String) null, 1));
                map5.put("details_stateAnalytics_value", new TableInfo.Column("details_stateAnalytics_value", "TEXT", false, 0, (String) null, 1));
                map5.put("details_stateAnalytics_type", new TableInfo.Column("details_stateAnalytics_type", "TEXT", false, 0, (String) null, 1));
                map5.put("details_stateAnalytics_data_entityType", new TableInfo.Column("details_stateAnalytics_data_entityType", "TEXT", false, 0, (String) null, 1));
                map5.put("details_stateAnalytics_data_pageVariant", new TableInfo.Column("details_stateAnalytics_data_pageVariant", "TEXT", false, 0, (String) null, 1));
                map5.put("details_dismissAnalytics_value", new TableInfo.Column("details_dismissAnalytics_value", "TEXT", false, 0, (String) null, 1));
                map5.put("details_dismissAnalytics_type", new TableInfo.Column("details_dismissAnalytics_type", "TEXT", false, 0, (String) null, 1));
                map5.put("details_dismissAnalytics_data_linkCategory", new TableInfo.Column("details_dismissAnalytics_data_linkCategory", "TEXT", false, 0, (String) null, 1));
                map5.put("details_dismissAnalytics_data_pageVariant", new TableInfo.Column("details_dismissAnalytics_data_pageVariant", "TEXT", false, 0, (String) null, 1));
                map5.put("modals_errorPin_title", new TableInfo.Column("modals_errorPin_title", "TEXT", false, 0, (String) null, 1));
                map5.put("modals_errorPin_message", new TableInfo.Column("modals_errorPin_message", "TEXT", false, 0, (String) null, 1));
                map5.put("modals_guestService_title", new TableInfo.Column("modals_guestService_title", "TEXT", false, 0, (String) null, 1));
                map5.put("modals_guestService_message", new TableInfo.Column("modals_guestService_message", "TEXT", false, 0, (String) null, 1));
                map5.put("modals_makeAppointment_title", new TableInfo.Column("modals_makeAppointment_title", "TEXT", false, 0, (String) null, 1));
                map5.put("modals_makeAppointment_message", new TableInfo.Column("modals_makeAppointment_message", "TEXT", false, 0, (String) null, 1));
                map5.put("overview_description", new TableInfo.Column("overview_description", "TEXT", false, 0, (String) null, 1));
                map5.put("overview_disclaimer", new TableInfo.Column("overview_disclaimer", "TEXT", false, 0, (String) null, 1));
                map5.put("overview_emptyStateMessage", new TableInfo.Column("overview_emptyStateMessage", "TEXT", false, 0, (String) null, 1));
                map5.put("overview_labelCtaAddTip", new TableInfo.Column("overview_labelCtaAddTip", "TEXT", false, 0, (String) null, 1));
                map5.put("overview_ctaButton_id", new TableInfo.Column("overview_ctaButton_id", "TEXT", false, 0, (String) null, 1));
                map5.put("overview_ctaButton_label", new TableInfo.Column("overview_ctaButton_label", "TEXT", false, 0, (String) null, 1));
                map5.put("overview_ctaButton_alt", new TableInfo.Column("overview_ctaButton_alt", "TEXT", false, 0, (String) null, 1));
                map5.put("overview_ctaButton_action", new TableInfo.Column("overview_ctaButton_action", "TEXT", false, 0, (String) null, 1));
                map5.put("overview_ctaButton_type", new TableInfo.Column("overview_ctaButton_type", "TEXT", false, 0, (String) null, 1));
                map5.put("overview_ctaButton_mobileAnalytics_value", new TableInfo.Column("overview_ctaButton_mobileAnalytics_value", "TEXT", false, 0, (String) null, 1));
                map5.put("overview_ctaButton_mobileAnalytics_type", new TableInfo.Column("overview_ctaButton_mobileAnalytics_type", "TEXT", false, 0, (String) null, 1));
                map5.put("overview_ctaButton_mobileAnalytics_data_key", new TableInfo.Column("overview_ctaButton_mobileAnalytics_data_key", "TEXT", false, 0, (String) null, 1));
                map5.put("overview_link_id", new TableInfo.Column("overview_link_id", "TEXT", false, 0, (String) null, 1));
                map5.put("overview_link_label", new TableInfo.Column("overview_link_label", "TEXT", false, 0, (String) null, 1));
                map5.put("overview_link_alt", new TableInfo.Column("overview_link_alt", "TEXT", false, 0, (String) null, 1));
                map5.put("overview_link_action", new TableInfo.Column("overview_link_action", "TEXT", false, 0, (String) null, 1));
                map5.put("overview_link_type", new TableInfo.Column("overview_link_type", "TEXT", false, 0, (String) null, 1));
                map5.put("overview_link_mobileAnalytics_value", new TableInfo.Column("overview_link_mobileAnalytics_value", "TEXT", false, 0, (String) null, 1));
                map5.put("overview_link_mobileAnalytics_type", new TableInfo.Column("overview_link_mobileAnalytics_type", "TEXT", false, 0, (String) null, 1));
                map5.put("overview_link_mobileAnalytics_data_key", new TableInfo.Column("overview_link_mobileAnalytics_data_key", "TEXT", false, 0, (String) null, 1));
                map5.put("recent_header", new TableInfo.Column("recent_header", "TEXT", false, 0, (String) null, 1));
                map5.put("recent_footer_description", new TableInfo.Column("recent_footer_description", "TEXT", false, 0, (String) null, 1));
                map5.put("recent_footer_title", new TableInfo.Column("recent_footer_title", "TEXT", false, 0, (String) null, 1));
                map5.put("recent_footer_ctaButton_id", new TableInfo.Column("recent_footer_ctaButton_id", "TEXT", false, 0, (String) null, 1));
                map5.put("recent_footer_ctaButton_label", new TableInfo.Column("recent_footer_ctaButton_label", "TEXT", false, 0, (String) null, 1));
                map5.put("recent_footer_ctaButton_alt", new TableInfo.Column("recent_footer_ctaButton_alt", "TEXT", false, 0, (String) null, 1));
                map5.put("recent_footer_ctaButton_action", new TableInfo.Column("recent_footer_ctaButton_action", "TEXT", false, 0, (String) null, 1));
                map5.put("recent_footer_ctaButton_type", new TableInfo.Column("recent_footer_ctaButton_type", "TEXT", false, 0, (String) null, 1));
                map5.put("recent_footer_ctaButton_mobileAnalytics_value", new TableInfo.Column("recent_footer_ctaButton_mobileAnalytics_value", "TEXT", false, 0, (String) null, 1));
                map5.put("recent_footer_ctaButton_mobileAnalytics_type", new TableInfo.Column("recent_footer_ctaButton_mobileAnalytics_type", "TEXT", false, 0, (String) null, 1));
                map5.put("recent_footer_ctaButton_mobileAnalytics_data_key", new TableInfo.Column("recent_footer_ctaButton_mobileAnalytics_data_key", "TEXT", false, 0, (String) null, 1));
                map5.put("recent_stateAnalytics_value", new TableInfo.Column("recent_stateAnalytics_value", "TEXT", false, 0, (String) null, 1));
                map5.put("recent_stateAnalytics_type", new TableInfo.Column("recent_stateAnalytics_type", "TEXT", false, 0, (String) null, 1));
                map5.put("recent_stateAnalytics_data_entityType", new TableInfo.Column("recent_stateAnalytics_data_entityType", "TEXT", false, 0, (String) null, 1));
                map5.put("recent_stateAnalytics_data_pageVariant", new TableInfo.Column("recent_stateAnalytics_data_pageVariant", "TEXT", false, 0, (String) null, 1));
                map5.put("recent_dismissAnalytics_value", new TableInfo.Column("recent_dismissAnalytics_value", "TEXT", false, 0, (String) null, 1));
                map5.put("recent_dismissAnalytics_type", new TableInfo.Column("recent_dismissAnalytics_type", "TEXT", false, 0, (String) null, 1));
                map5.put("recent_dismissAnalytics_data_linkCategory", new TableInfo.Column("recent_dismissAnalytics_data_linkCategory", "TEXT", false, 0, (String) null, 1));
                map5.put("recent_dismissAnalytics_data_pageVariant", new TableInfo.Column("recent_dismissAnalytics_data_pageVariant", "TEXT", false, 0, (String) null, 1));
                map5.put("recentAccessibility_header", new TableInfo.Column("recentAccessibility_header", "TEXT", false, 0, (String) null, 1));
                map5.put("recentAccessibility_footer_description", new TableInfo.Column("recentAccessibility_footer_description", "TEXT", false, 0, (String) null, 1));
                map5.put("recentAccessibility_footer_title", new TableInfo.Column("recentAccessibility_footer_title", "TEXT", false, 0, (String) null, 1));
                map5.put("recentAccessibility_footer_ctaButton_id", new TableInfo.Column("recentAccessibility_footer_ctaButton_id", "TEXT", false, 0, (String) null, 1));
                map5.put("recentAccessibility_footer_ctaButton_label", new TableInfo.Column("recentAccessibility_footer_ctaButton_label", "TEXT", false, 0, (String) null, 1));
                map5.put("recentAccessibility_footer_ctaButton_alt", new TableInfo.Column("recentAccessibility_footer_ctaButton_alt", "TEXT", false, 0, (String) null, 1));
                map5.put("recentAccessibility_footer_ctaButton_action", new TableInfo.Column("recentAccessibility_footer_ctaButton_action", "TEXT", false, 0, (String) null, 1));
                map5.put("recentAccessibility_footer_ctaButton_type", new TableInfo.Column("recentAccessibility_footer_ctaButton_type", "TEXT", false, 0, (String) null, 1));
                map5.put("recentAccessibility_footer_ctaButton_mobileAnalytics_value", new TableInfo.Column("recentAccessibility_footer_ctaButton_mobileAnalytics_value", "TEXT", false, 0, (String) null, 1));
                map5.put("recentAccessibility_footer_ctaButton_mobileAnalytics_type", new TableInfo.Column("recentAccessibility_footer_ctaButton_mobileAnalytics_type", "TEXT", false, 0, (String) null, 1));
                map5.put("recentAccessibility_footer_ctaButton_mobileAnalytics_data_key", new TableInfo.Column("recentAccessibility_footer_ctaButton_mobileAnalytics_data_key", "TEXT", false, 0, (String) null, 1));
                map5.put("detailsAccessibility_overviewHeader", new TableInfo.Column("detailsAccessibility_overviewHeader", "TEXT", false, 0, (String) null, 1));
                map5.put("detailsAccessibility_detailsHeader", new TableInfo.Column("detailsAccessibility_detailsHeader", "TEXT", false, 0, (String) null, 1));
                map5.put("detailsAccessibility_labelExpire", new TableInfo.Column("detailsAccessibility_labelExpire", "TEXT", false, 0, (String) null, 1));
                map5.put("detailsAccessibility_labelTotalCharge", new TableInfo.Column("detailsAccessibility_labelTotalCharge", "TEXT", false, 0, (String) null, 1));
                map5.put("overviewAccessibility_description", new TableInfo.Column("overviewAccessibility_description", "TEXT", false, 0, (String) null, 1));
                map5.put("overviewAccessibility_emptyStateMessage", new TableInfo.Column("overviewAccessibility_emptyStateMessage", "TEXT", false, 0, (String) null, 1));
                map5.put("overviewAccessibility_disclaimer", new TableInfo.Column("overviewAccessibility_disclaimer", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_label_title", new TableInfo.Column("pinScreen_label_title", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_label_description", new TableInfo.Column("pinScreen_label_description", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_label_total", new TableInfo.Column("pinScreen_label_total", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_label_pinPlaceholder", new TableInfo.Column("pinScreen_label_pinPlaceholder", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_pinScreenButtons_ctaHelpButton_id", new TableInfo.Column("pinScreen_pinScreenButtons_ctaHelpButton_id", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_pinScreenButtons_ctaHelpButton_label", new TableInfo.Column("pinScreen_pinScreenButtons_ctaHelpButton_label", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_pinScreenButtons_ctaHelpButton_alt", new TableInfo.Column("pinScreen_pinScreenButtons_ctaHelpButton_alt", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_pinScreenButtons_ctaHelpButton_action", new TableInfo.Column("pinScreen_pinScreenButtons_ctaHelpButton_action", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_pinScreenButtons_ctaHelpButton_type", new TableInfo.Column("pinScreen_pinScreenButtons_ctaHelpButton_type", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_pinScreenButtons_ctaHelpButton_mobileAnalytics_value", new TableInfo.Column("pinScreen_pinScreenButtons_ctaHelpButton_mobileAnalytics_value", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_pinScreenButtons_ctaHelpButton_mobileAnalytics_type", new TableInfo.Column("pinScreen_pinScreenButtons_ctaHelpButton_mobileAnalytics_type", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_pinScreenButtons_ctaHelpButton_mobileAnalytics_data_key", new TableInfo.Column("pinScreen_pinScreenButtons_ctaHelpButton_mobileAnalytics_data_key", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_pinScreenButtons_ctaCancelButton_id", new TableInfo.Column("pinScreen_pinScreenButtons_ctaCancelButton_id", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_pinScreenButtons_ctaCancelButton_label", new TableInfo.Column("pinScreen_pinScreenButtons_ctaCancelButton_label", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_pinScreenButtons_ctaCancelButton_alt", new TableInfo.Column("pinScreen_pinScreenButtons_ctaCancelButton_alt", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_pinScreenButtons_ctaCancelButton_action", new TableInfo.Column("pinScreen_pinScreenButtons_ctaCancelButton_action", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_pinScreenButtons_ctaCancelButton_type", new TableInfo.Column("pinScreen_pinScreenButtons_ctaCancelButton_type", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_pinScreenButtons_ctaCancelButton_mobileAnalytics_value", new TableInfo.Column("pinScreen_pinScreenButtons_ctaCancelButton_mobileAnalytics_value", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_pinScreenButtons_ctaCancelButton_mobileAnalytics_type", new TableInfo.Column("pinScreen_pinScreenButtons_ctaCancelButton_mobileAnalytics_type", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_pinScreenButtons_ctaCancelButton_mobileAnalytics_data_key", new TableInfo.Column("pinScreen_pinScreenButtons_ctaCancelButton_mobileAnalytics_data_key", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_pinScreenButtons_ctaConfirmButton_id", new TableInfo.Column("pinScreen_pinScreenButtons_ctaConfirmButton_id", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_pinScreenButtons_ctaConfirmButton_label", new TableInfo.Column("pinScreen_pinScreenButtons_ctaConfirmButton_label", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_pinScreenButtons_ctaConfirmButton_alt", new TableInfo.Column("pinScreen_pinScreenButtons_ctaConfirmButton_alt", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_pinScreenButtons_ctaConfirmButton_action", new TableInfo.Column("pinScreen_pinScreenButtons_ctaConfirmButton_action", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_pinScreenButtons_ctaConfirmButton_type", new TableInfo.Column("pinScreen_pinScreenButtons_ctaConfirmButton_type", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_pinScreenButtons_ctaConfirmButton_mobileAnalytics_value", new TableInfo.Column("pinScreen_pinScreenButtons_ctaConfirmButton_mobileAnalytics_value", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_pinScreenButtons_ctaConfirmButton_mobileAnalytics_type", new TableInfo.Column("pinScreen_pinScreenButtons_ctaConfirmButton_mobileAnalytics_type", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_pinScreenButtons_ctaConfirmButton_mobileAnalytics_data_key", new TableInfo.Column("pinScreen_pinScreenButtons_ctaConfirmButton_mobileAnalytics_data_key", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_stateAnalytics_value", new TableInfo.Column("pinScreen_stateAnalytics_value", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_stateAnalytics_type", new TableInfo.Column("pinScreen_stateAnalytics_type", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_stateAnalytics_data_entityType", new TableInfo.Column("pinScreen_stateAnalytics_data_entityType", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_stateAnalytics_data_pageVariant", new TableInfo.Column("pinScreen_stateAnalytics_data_pageVariant", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_dismissAnalytics_value", new TableInfo.Column("pinScreen_dismissAnalytics_value", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_dismissAnalytics_type", new TableInfo.Column("pinScreen_dismissAnalytics_type", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_dismissAnalytics_data_linkCategory", new TableInfo.Column("pinScreen_dismissAnalytics_data_linkCategory", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreen_dismissAnalytics_data_pageVariant", new TableInfo.Column("pinScreen_dismissAnalytics_data_pageVariant", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreenAccessibility_label_title", new TableInfo.Column("pinScreenAccessibility_label_title", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreenAccessibility_label_description", new TableInfo.Column("pinScreenAccessibility_label_description", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreenAccessibility_label_total", new TableInfo.Column("pinScreenAccessibility_label_total", "TEXT", false, 0, (String) null, 1));
                map5.put("pinScreenAccessibility_label_pinPlaceholder", new TableInfo.Column("pinScreenAccessibility_label_pinPlaceholder", "TEXT", false, 0, (String) null, 1));
                map5.put("modalsAccessibility_errorPin_title", new TableInfo.Column("modalsAccessibility_errorPin_title", "TEXT", false, 0, (String) null, 1));
                map5.put("modalsAccessibility_errorPin_message", new TableInfo.Column("modalsAccessibility_errorPin_message", "TEXT", false, 0, (String) null, 1));
                map5.put("modalsAccessibility_guestService_title", new TableInfo.Column("modalsAccessibility_guestService_title", "TEXT", false, 0, (String) null, 1));
                map5.put("modalsAccessibility_guestService_message", new TableInfo.Column("modalsAccessibility_guestService_message", "TEXT", false, 0, (String) null, 1));
                map5.put("modalsAccessibility_makeAppointment_title", new TableInfo.Column("modalsAccessibility_makeAppointment_title", "TEXT", false, 0, (String) null, 1));
                map5.put("modalsAccessibility_makeAppointment_message", new TableInfo.Column("modalsAccessibility_makeAppointment_message", "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo9 = new TableInfo("content", map5, new HashSet(0), new HashSet(0));
                TableInfo tableInfo10 = TableInfo.read(db, "content");
                if (!tableInfo9.equals(tableInfo10)) {
                    return new RoomOpenHelper.ValidationResult(false, "content(com.go.disney.disneycruise.onboard.model.folio.FolioContent).\n Expected:\n" + tableInfo9 + "\n Found:\n" + tableInfo10);
                }
                HashMap map6 = new HashMap(2);
                map6.put("orderMgmtSystemDisplayOpenOrders", new TableInfo.Column("orderMgmtSystemDisplayOpenOrders", "INTEGER", false, 0, (String) null, 1));
                map6.put(AnalyticsConstants.EVENT_ID, new TableInfo.Column(AnalyticsConstants.EVENT_ID, "INTEGER", true, 1, (String) null, 1));
                TableInfo tableInfo11 = new TableInfo("config", map6, new HashSet(0), new HashSet(0));
                TableInfo tableInfo12 = TableInfo.read(db, "config");
                if (!tableInfo11.equals(tableInfo12)) {
                    return new RoomOpenHelper.ValidationResult(false, "config(com.go.disney.disneycruise.onboard.model.folio.FolioConfig).\n Expected:\n" + tableInfo11 + "\n Found:\n" + tableInfo12);
                }
                HashMap map7 = new HashMap(13);
                map7.put(AnalyticsConstants.EVENT_ID, new TableInfo.Column(AnalyticsConstants.EVENT_ID, "INTEGER", true, 1, (String) null, 1));
                map7.put("content_title", new TableInfo.Column("content_title", "TEXT", false, 0, (String) null, 1));
                map7.put("content_subTitle", new TableInfo.Column("content_subTitle", "TEXT", false, 0, (String) null, 1));
                map7.put("contentAccessibility_title", new TableInfo.Column("contentAccessibility_title", "TEXT", false, 0, (String) null, 1));
                map7.put("contentAccessibility_subTitle", new TableInfo.Column("contentAccessibility_subTitle", "TEXT", false, 0, (String) null, 1));
                map7.put("ctaButton_id", new TableInfo.Column("ctaButton_id", "TEXT", false, 0, (String) null, 1));
                map7.put("ctaButton_label", new TableInfo.Column("ctaButton_label", "TEXT", false, 0, (String) null, 1));
                map7.put("ctaButton_alt", new TableInfo.Column("ctaButton_alt", "TEXT", false, 0, (String) null, 1));
                map7.put("ctaButton_action", new TableInfo.Column("ctaButton_action", "TEXT", false, 0, (String) null, 1));
                map7.put("ctaButton_type", new TableInfo.Column("ctaButton_type", "TEXT", false, 0, (String) null, 1));
                map7.put("ctaButton_mobileAnalytics_value", new TableInfo.Column("ctaButton_mobileAnalytics_value", "TEXT", false, 0, (String) null, 1));
                map7.put("ctaButton_mobileAnalytics_type", new TableInfo.Column("ctaButton_mobileAnalytics_type", "TEXT", false, 0, (String) null, 1));
                map7.put("ctaButton_mobileAnalytics_data_key", new TableInfo.Column("ctaButton_mobileAnalytics_data_key", "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo13 = new TableInfo("FolioHomeScreenData", map7, new HashSet(0), new HashSet(0));
                TableInfo tableInfo14 = TableInfo.read(db, "FolioHomeScreenData");
                if (!tableInfo13.equals(tableInfo14)) {
                    return new RoomOpenHelper.ValidationResult(false, "FolioHomeScreenData(com.go.disney.disneycruise.onboard.folio.data.model.FolioHomeScreenData).\n Expected:\n" + tableInfo13 + "\n Found:\n" + tableInfo14);
                }
                HashMap map8 = new HashMap(6);
                map8.put(AnalyticsConstants.EVENT_ID, new TableInfo.Column(AnalyticsConstants.EVENT_ID, "INTEGER", true, 1, (String) null, 1));
                map8.put("paymentId", new TableInfo.Column("paymentId", "TEXT", false, 0, (String) null, 1));
                map8.put("description", new TableInfo.Column("description", "TEXT", false, 0, (String) null, 1));
                map8.put("type", new TableInfo.Column("type", "TEXT", false, 0, (String) null, 1));
                map8.put("amount", new TableInfo.Column("amount", "REAL", false, 0, (String) null, 1));
                map8.put(WebConstants.DATE, new TableInfo.Column(WebConstants.DATE, "INTEGER", false, 0, (String) null, 1));
                TableInfo tableInfo15 = new TableInfo("PaymentList", map8, new HashSet(0), new HashSet(0));
                TableInfo tableInfo16 = TableInfo.read(db, "PaymentList");
                if (!tableInfo15.equals(tableInfo16)) {
                    return new RoomOpenHelper.ValidationResult(false, "PaymentList(com.go.disney.disneycruise.onboard.model.folio.FolioPayment).\n Expected:\n" + tableInfo15 + "\n Found:\n" + tableInfo16);
                }
                return new RoomOpenHelper.ValidationResult(true, (String) null);
            }
        }, "51fdc49cf507c90d1b7357a960fcd27d", "575519831c417d891e9f68dd1dbcc5c0")).build());
    }

    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), new String[]{"Order", "HomeScreenOrder", "PersonDetail", com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.FOLIO_PRESENCE, "content", "config", "FolioHomeScreenData", "PaymentList"});
    }

    public void clearAllTables() {
        boolean zInTransaction;
        super.assertNotMainThread();
        SQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `Order`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `Order`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `HomeScreenOrder`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `HomeScreenOrder`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `PersonDetail`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `PersonDetail`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `folio`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `folio`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `content`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `content`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `config`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `config`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `FolioHomeScreenData`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `FolioHomeScreenData`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `PaymentList`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `PaymentList`");
            }
            super.setTransactionSuccessful();
            if (zInTransaction) {
                return;
            }
        } finally {
            super.endTransaction();
            writableDatabase.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.inTransaction()) {
                if (!(writableDatabase instanceof SQLiteDatabase)) {
                    writableDatabase.execSQL("VACUUM");
                } else {
                    SQLiteInstrumentation.execSQL(writableDatabase, "VACUUM");
                }
            }
        }
    }

    protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(FolioDao.class, FolioDao_Impl.getRequiredConverters());
        map.put(FolioContentDao.class, FolioContentDao_Impl.getRequiredConverters());
        map.put(FolioConfigDao.class, FolioConfigDao_Impl.getRequiredConverters());
        map.put(FolioOrderDao.class, FolioOrderDao_Impl.getRequiredConverters());
        map.put(FolioHomeScreenOrderDao.class, FolioHomeScreenOrderDao_Impl.getRequiredConverters());
        map.put(FolioPersonDetailDao.class, FolioPersonDetailDao_Impl.getRequiredConverters());
        map.put(FolioHomeScreenDataDao.class, FolioHomeScreenDataDao_Impl.getRequiredConverters());
        map.put(FolioPaymentListDao.class, FolioPaymentListDao_Impl.getRequiredConverters());
        return map;
    }

    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    public List<Migration> getAutoMigrations(final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
        return new ArrayList();
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.OnboardFolioDataBase
    public FolioDao folioDao() {
        FolioDao folioDao;
        if (this._folioDao != null) {
            return this._folioDao;
        }
        synchronized (this) {
            try {
                if (this._folioDao == null) {
                    this._folioDao = new FolioDao_Impl(this);
                }
                folioDao = this._folioDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return folioDao;
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.OnboardFolioDataBase
    public FolioContentDao folioContentDao() {
        FolioContentDao folioContentDao;
        if (this._folioContentDao != null) {
            return this._folioContentDao;
        }
        synchronized (this) {
            try {
                if (this._folioContentDao == null) {
                    this._folioContentDao = new FolioContentDao_Impl(this);
                }
                folioContentDao = this._folioContentDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return folioContentDao;
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.OnboardFolioDataBase
    public FolioConfigDao folioConfigDao() {
        FolioConfigDao folioConfigDao;
        if (this._folioConfigDao != null) {
            return this._folioConfigDao;
        }
        synchronized (this) {
            try {
                if (this._folioConfigDao == null) {
                    this._folioConfigDao = new FolioConfigDao_Impl(this);
                }
                folioConfigDao = this._folioConfigDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return folioConfigDao;
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.OnboardFolioDataBase
    public FolioOrderDao folioOrderDao() {
        FolioOrderDao folioOrderDao;
        if (this._folioOrderDao != null) {
            return this._folioOrderDao;
        }
        synchronized (this) {
            try {
                if (this._folioOrderDao == null) {
                    this._folioOrderDao = new FolioOrderDao_Impl(this);
                }
                folioOrderDao = this._folioOrderDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return folioOrderDao;
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.OnboardFolioDataBase
    public FolioHomeScreenOrderDao folioHomeScreenOrderDao() {
        FolioHomeScreenOrderDao folioHomeScreenOrderDao;
        if (this._folioHomeScreenOrderDao != null) {
            return this._folioHomeScreenOrderDao;
        }
        synchronized (this) {
            try {
                if (this._folioHomeScreenOrderDao == null) {
                    this._folioHomeScreenOrderDao = new FolioHomeScreenOrderDao_Impl(this);
                }
                folioHomeScreenOrderDao = this._folioHomeScreenOrderDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return folioHomeScreenOrderDao;
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.OnboardFolioDataBase
    public FolioPersonDetailDao folioPersonDetailDao() {
        FolioPersonDetailDao folioPersonDetailDao;
        if (this._folioPersonDetailDao != null) {
            return this._folioPersonDetailDao;
        }
        synchronized (this) {
            try {
                if (this._folioPersonDetailDao == null) {
                    this._folioPersonDetailDao = new FolioPersonDetailDao_Impl(this);
                }
                folioPersonDetailDao = this._folioPersonDetailDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return folioPersonDetailDao;
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.OnboardFolioDataBase
    public FolioHomeScreenDataDao folioHomeScreenDataDao() {
        FolioHomeScreenDataDao folioHomeScreenDataDao;
        if (this._folioHomeScreenDataDao != null) {
            return this._folioHomeScreenDataDao;
        }
        synchronized (this) {
            try {
                if (this._folioHomeScreenDataDao == null) {
                    this._folioHomeScreenDataDao = new FolioHomeScreenDataDao_Impl(this);
                }
                folioHomeScreenDataDao = this._folioHomeScreenDataDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return folioHomeScreenDataDao;
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.OnboardFolioDataBase
    public FolioPaymentListDao folioPaymentListDao() {
        FolioPaymentListDao folioPaymentListDao;
        if (this._folioPaymentListDao != null) {
            return this._folioPaymentListDao;
        }
        synchronized (this) {
            try {
                if (this._folioPaymentListDao == null) {
                    this._folioPaymentListDao = new FolioPaymentListDao_Impl(this);
                }
                folioPaymentListDao = this._folioPaymentListDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return folioPaymentListDao;
    }
}
