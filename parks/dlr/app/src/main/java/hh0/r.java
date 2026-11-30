package hh0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lhh0/r;", "Li9/b;", "<init>", "()V", "Lq9/b;", "connection", "", "migrate", "(Lq9/b;)V", "Li9/a;", "a", "Li9/a;", "callback", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class r extends i9.b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final i9.a callback;

    public r() {
        super(6, 7);
        this.callback = new qh0.b();
    }

    public void migrate(@NotNull q9.b connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        q9.a.a(connection, "ALTER TABLE `DatabaseDevice` RENAME TO `DatabaseNotificationToken`");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseConversation` (`identifier` BLOB NOT NULL, `developerName` TEXT NOT NULL, `inboundHighWatermarkEntryId` TEXT, `outboundHighWatermarkEntryId` TEXT, PRIMARY KEY(`identifier`), FOREIGN KEY(`developerName`) REFERENCES `DatabaseDeployment`(`developerName`) ON UPDATE CASCADE ON DELETE CASCADE )");
        q9.a.a(connection, "INSERT INTO `_new_DatabaseConversation` (`identifier`,`developerName`,`inboundHighWatermarkEntryId`,`outboundHighWatermarkEntryId`) SELECT `identifier`,`developerName`,`inboundHighWatermarkEntryId`,`outboundHighWatermarkEntryId` FROM `DatabaseConversation`");
        q9.a.a(connection, "DROP TABLE `DatabaseConversation`");
        q9.a.a(connection, "ALTER TABLE `_new_DatabaseConversation` RENAME TO `DatabaseConversation`");
        q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseConversation_developerName` ON `DatabaseConversation` (`developerName`)");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseConversationParticipantCrossRef` (`identifier` BLOB NOT NULL, `subject` TEXT NOT NULL, PRIMARY KEY(`identifier`, `subject`))");
        q9.a.a(connection, "INSERT INTO `_new_DatabaseConversationParticipantCrossRef` (`identifier`,`subject`) SELECT `identifier`,`subject` FROM `DatabaseConversationParticipantCrossRef`");
        q9.a.a(connection, "DROP TABLE `DatabaseConversationParticipantCrossRef`");
        q9.a.a(connection, "ALTER TABLE `_new_DatabaseConversationParticipantCrossRef` RENAME TO `DatabaseConversationParticipantCrossRef`");
        q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseConversationParticipantCrossRef_subject` ON `DatabaseConversationParticipantCrossRef` (`subject`)");
        q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseConversationParticipantCrossRef_identifier` ON `DatabaseConversationParticipantCrossRef` (`identifier`)");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseConversationEntryParticipantCrossRef` (`entryId` TEXT NOT NULL, `subject` TEXT NOT NULL, PRIMARY KEY(`entryId`, `subject`))");
        q9.a.a(connection, "INSERT INTO `_new_DatabaseConversationEntryParticipantCrossRef` (`entryId`,`subject`) SELECT `entryId`,`subject` FROM `DatabaseConversationEntryParticipantCrossRef`");
        q9.a.a(connection, "DROP TABLE `DatabaseConversationEntryParticipantCrossRef`");
        q9.a.a(connection, "ALTER TABLE `_new_DatabaseConversationEntryParticipantCrossRef` RENAME TO `DatabaseConversationEntryParticipantCrossRef`");
        q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseConversationEntryParticipantCrossRef_subject` ON `DatabaseConversationEntryParticipantCrossRef` (`subject`)");
        q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseConversationEntryParticipantCrossRef_entryId` ON `DatabaseConversationEntryParticipantCrossRef` (`entryId`)");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseEntriesParticipantCrossRef` (`unitId` INTEGER NOT NULL, `subject` TEXT NOT NULL, PRIMARY KEY(`unitId`, `subject`))");
        q9.a.a(connection, "INSERT INTO `_new_DatabaseEntriesParticipantCrossRef` (`unitId`,`subject`) SELECT `unitId`,`subject` FROM `DatabaseEntriesCrossRef`");
        q9.a.a(connection, "DROP TABLE `DatabaseEntriesCrossRef`");
        q9.a.a(connection, "ALTER TABLE `_new_DatabaseEntriesParticipantCrossRef` RENAME TO `DatabaseEntriesParticipantCrossRef`");
        q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseEntriesParticipantCrossRef_subject` ON `DatabaseEntriesParticipantCrossRef` (`subject`)");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseAuthorizationToken` (`jwt` TEXT NOT NULL, `refreshToken` TEXT NOT NULL, `lastEventId` TEXT NOT NULL DEFAULT '0', `isAuthenticated` INTEGER NOT NULL DEFAULT false, PRIMARY KEY(`isAuthenticated`))");
        q9.a.a(connection, "INSERT INTO `_new_DatabaseAuthorizationToken` (`jwt`,`refreshToken`) SELECT `jwt`,`refreshToken` FROM `DatabaseAuth`");
        q9.a.a(connection, "DROP TABLE `DatabaseAuth`");
        q9.a.a(connection, "ALTER TABLE `_new_DatabaseAuthorizationToken` RENAME TO `DatabaseAuthorizationToken`");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseConversationEntry` (`senderDisplayName` TEXT NOT NULL, `conversationId` BLOB NOT NULL, `identifier` TEXT NOT NULL, `entryType` TEXT NOT NULL, `transcriptedTimestamp` INTEGER, `timestamp` INTEGER NOT NULL, `status` INTEGER NOT NULL, `entryId` TEXT NOT NULL, `isDirty` INTEGER NOT NULL DEFAULT true, `errorMessage` TEXT, `errorCode` INTEGER, PRIMARY KEY(`entryId`), FOREIGN KEY(`conversationId`) REFERENCES `DatabaseConversation`(`identifier`) ON UPDATE CASCADE ON DELETE CASCADE )");
        q9.a.a(connection, "INSERT INTO `_new_DatabaseConversationEntry` (`senderDisplayName`,`conversationId`,`identifier`,`entryType`,`transcriptedTimestamp`,`timestamp`,`status`,`entryId`,`isDirty`,`errorMessage`,`errorCode`) SELECT `senderDisplayName`,`conversationId`,`identifier`,`entryType`,`transcriptedTimestamp`,`timestamp`,`status`,`entryId`,`isDirty`,`errorMessage`,`errorCode` FROM `DatabaseConversationEntry`");
        q9.a.a(connection, "DROP TABLE `DatabaseConversationEntry`");
        q9.a.a(connection, "ALTER TABLE `_new_DatabaseConversationEntry` RENAME TO `DatabaseConversationEntry`");
        q9.a.a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_DatabaseConversationEntry_conversationId_transcriptedTimestamp` ON `DatabaseConversationEntry` (`conversationId`, `transcriptedTimestamp`)");
        q9.a.a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_DatabaseConversationEntry_conversationId_identifier` ON `DatabaseConversationEntry` (`conversationId`, `identifier`)");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseMessage` (`entryId` TEXT NOT NULL, `messageType` TEXT NOT NULL, `formatType` TEXT NOT NULL, `text` TEXT, `inReplyToMessageId` TEXT, `messageReason` TEXT, PRIMARY KEY(`entryId`), FOREIGN KEY(`entryId`) REFERENCES `DatabaseConversationEntry`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
        q9.a.a(connection, "INSERT INTO `_new_DatabaseMessage` (`entryId`,`messageType`,`formatType`,`text`,`inReplyToMessageId`,`messageReason`) SELECT `entryId`,`messageType`,`formatType`,`text`,`inReplyToMessageId`,`messageReason` FROM `DatabaseMessage`");
        q9.a.a(connection, "DROP TABLE `DatabaseMessage`");
        q9.a.a(connection, "ALTER TABLE `_new_DatabaseMessage` RENAME TO `DatabaseMessage`");
        q9.a.a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_DatabaseMessage_entryId_inReplyToMessageId` ON `DatabaseMessage` (`entryId`, `inReplyToMessageId`)");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseEntries` (`entryId` TEXT NOT NULL, `operation` TEXT NOT NULL, `displayName` TEXT NOT NULL, `unitId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, FOREIGN KEY(`entryId`) REFERENCES `DatabaseConversationEntry`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
        q9.a.a(connection, "INSERT INTO `_new_DatabaseEntries` (`entryId`,`operation`,`displayName`,`unitId`) SELECT `entryId`,`operation`,`displayName`,`unitId` FROM `DatabaseEntries`");
        q9.a.a(connection, "DROP TABLE `DatabaseEntries`");
        q9.a.a(connection, "ALTER TABLE `_new_DatabaseEntries` RENAME TO `DatabaseEntries`");
        q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseEntries_entryId` ON `DatabaseEntries` (`entryId`)");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseRoutingResult` (`id` TEXT NOT NULL, `recordId` TEXT NOT NULL, `failureType` TEXT NOT NULL, `routingType` TEXT NOT NULL, `failureReason` TEXT NOT NULL DEFAULT '', `parentEntryId` TEXT NOT NULL, `isEWTRequested` INTEGER, `estimatedWaitTimeInSeconds` INTEGER, PRIMARY KEY(`id`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseConversationEntry`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
        q9.a.a(connection, "INSERT INTO `_new_DatabaseRoutingResult` (`id`,`recordId`,`failureType`,`routingType`,`failureReason`,`parentEntryId`,`isEWTRequested`,`estimatedWaitTimeInSeconds`) SELECT `id`,`recordId`,`failureType`,`routingType`,`failureReason`,`parentEntryId`,`isEWTRequested`,`estimatedWaitTimeInSeconds` FROM `DatabaseRoutingResult`");
        q9.a.a(connection, "DROP TABLE `DatabaseRoutingResult`");
        q9.a.a(connection, "ALTER TABLE `_new_DatabaseRoutingResult` RENAME TO `DatabaseRoutingResult`");
        q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseRoutingResult_parentEntryId` ON `DatabaseRoutingResult` (`parentEntryId`)");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseRoutingWorkResult` (`id` TEXT NOT NULL, `workType` TEXT NOT NULL, `parentEntryId` TEXT NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseConversationEntry`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
        q9.a.a(connection, "INSERT INTO `_new_DatabaseRoutingWorkResult` (`id`,`workType`,`parentEntryId`) SELECT `id`,`workType`,`parentEntryId` FROM `DatabaseRoutingWorkResult`");
        q9.a.a(connection, "DROP TABLE `DatabaseRoutingWorkResult`");
        q9.a.a(connection, "ALTER TABLE `_new_DatabaseRoutingWorkResult` RENAME TO `DatabaseRoutingWorkResult`");
        q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseRoutingWorkResult_parentEntryId` ON `DatabaseRoutingWorkResult` (`parentEntryId`)");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseAttachment` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `mimeType` TEXT NOT NULL, `url` TEXT, `parentEntryId` TEXT NOT NULL, PRIMARY KEY(`id`, `parentEntryId`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseMessage`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
        q9.a.a(connection, "INSERT INTO `_new_DatabaseAttachment` (`id`,`name`,`mimeType`,`url`,`parentEntryId`) SELECT `id`,`name`,`mimeType`,`url`,`parentEntryId` FROM `DatabaseAttachment`");
        q9.a.a(connection, "DROP TABLE `DatabaseAttachment`");
        q9.a.a(connection, "ALTER TABLE `_new_DatabaseAttachment` RENAME TO `DatabaseAttachment`");
        q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseAttachment_parentEntryId` ON `DatabaseAttachment` (`parentEntryId`)");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseRichLink` (`imageId` TEXT NOT NULL, `title` TEXT NOT NULL, `url` TEXT NOT NULL, `assetUrl` TEXT NOT NULL, `mimeType` TEXT NOT NULL, `description` TEXT, `name` TEXT NOT NULL, `parentEntryId` TEXT NOT NULL, PRIMARY KEY(`imageId`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseMessage`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
        q9.a.a(connection, "INSERT INTO `_new_DatabaseRichLink` (`imageId`,`title`,`url`,`assetUrl`,`mimeType`,`description`,`name`,`parentEntryId`) SELECT `imageId`,`title`,`url`,`assetUrl`,`mimeType`,`description`,`name`,`parentEntryId` FROM `DatabaseRichLink`");
        q9.a.a(connection, "DROP TABLE `DatabaseRichLink`");
        q9.a.a(connection, "ALTER TABLE `_new_DatabaseRichLink` RENAME TO `DatabaseRichLink`");
        q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseRichLink_parentEntryId` ON `DatabaseRichLink` (`parentEntryId`)");
        q9.a.a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_DatabaseRichLink_parentEntryId_imageId` ON `DatabaseRichLink` (`parentEntryId`, `imageId`)");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseWebView` (`id` TEXT NOT NULL, `title` TEXT NOT NULL, `url` TEXT NOT NULL, `queryParams` TEXT NOT NULL, `pathParams` TEXT NOT NULL, `parentEntryId` TEXT NOT NULL, `formattedUrl` TEXT, PRIMARY KEY(`id`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseMessage`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
        q9.a.a(connection, "INSERT INTO `_new_DatabaseWebView` (`id`,`title`,`url`,`queryParams`,`pathParams`,`parentEntryId`,`formattedUrl`) SELECT `id`,`title`,`url`,`queryParams`,`pathParams`,`parentEntryId`,`formattedUrl` FROM `DatabaseWebView`");
        q9.a.a(connection, "DROP TABLE `DatabaseWebView`");
        q9.a.a(connection, "ALTER TABLE `_new_DatabaseWebView` RENAME TO `DatabaseWebView`");
        q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseWebView_parentEntryId` ON `DatabaseWebView` (`parentEntryId`)");
        q9.a.a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_DatabaseWebView_parentEntryId_id` ON `DatabaseWebView` (`parentEntryId`, `id`)");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabasePreChatField` (`name` TEXT NOT NULL, `order` INTEGER NOT NULL, `type` TEXT NOT NULL, `required` INTEGER NOT NULL, `maxLength` INTEGER NOT NULL, `userInput` TEXT NOT NULL, `errorType` TEXT NOT NULL, `isHidden` INTEGER NOT NULL DEFAULT false, `conversationId` BLOB NOT NULL, `display` TEXT NOT NULL, PRIMARY KEY(`name`, `conversationId`))");
        q9.a.a(connection, "INSERT INTO `_new_DatabasePreChatField` (`name`,`order`,`type`,`required`,`maxLength`,`userInput`,`errorType`,`isHidden`,`conversationId`,`display`) SELECT `name`,`order`,`type`,`required`,`maxLength`,`userInput`,`errorType`,`isHidden`,`conversationId`,`display` FROM `DatabasePreChatField`");
        q9.a.a(connection, "DROP TABLE `DatabasePreChatField`");
        q9.a.a(connection, "ALTER TABLE `_new_DatabasePreChatField` RENAME TO `DatabasePreChatField`");
        q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabasePreChatField_conversationId` ON `DatabasePreChatField` (`conversationId`)");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseDeployment` (`developerName` TEXT NOT NULL, `organizationId` TEXT NOT NULL, PRIMARY KEY(`developerName`))");
        q9.a.a(connection, "INSERT INTO `_new_DatabaseDeployment` (`developerName`,`organizationId`) SELECT `developerName`,`organizationId` FROM `DatabaseDeployment`");
        q9.a.a(connection, "DROP TABLE `DatabaseDeployment`");
        q9.a.a(connection, "ALTER TABLE `_new_DatabaseDeployment` RENAME TO `DatabaseDeployment`");
        m9.c.c(connection, "DatabaseConversation");
        m9.c.c(connection, "DatabaseConversationEntry");
        m9.c.c(connection, "DatabaseMessage");
        m9.c.c(connection, "DatabaseEntries");
        m9.c.c(connection, "DatabaseRoutingResult");
        m9.c.c(connection, "DatabaseRoutingWorkResult");
        m9.c.c(connection, "DatabaseAttachment");
        m9.c.c(connection, "DatabaseRichLink");
        m9.c.c(connection, "DatabaseWebView");
        this.callback.onPostMigrate(connection);
    }
}
