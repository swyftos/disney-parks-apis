package yh0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lyh0/r;", "Lb9/b;", "<init>", "()V", "Lj9/b;", "connection", "", "migrate", "(Lj9/b;)V", "Lb9/a;", "a", "Lb9/a;", "callback", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class r extends b9.b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final b9.a callback;

    public r() {
        super(6, 7);
        this.callback = new hi0.b();
    }

    public void migrate(j9.b connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        j9.a.a(connection, "ALTER TABLE `DatabaseDevice` RENAME TO `DatabaseNotificationToken`");
        j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseConversation` (`identifier` BLOB NOT NULL, `developerName` TEXT NOT NULL, `inboundHighWatermarkEntryId` TEXT, `outboundHighWatermarkEntryId` TEXT, PRIMARY KEY(`identifier`), FOREIGN KEY(`developerName`) REFERENCES `DatabaseDeployment`(`developerName`) ON UPDATE CASCADE ON DELETE CASCADE )");
        j9.a.a(connection, "INSERT INTO `_new_DatabaseConversation` (`identifier`,`developerName`,`inboundHighWatermarkEntryId`,`outboundHighWatermarkEntryId`) SELECT `identifier`,`developerName`,`inboundHighWatermarkEntryId`,`outboundHighWatermarkEntryId` FROM `DatabaseConversation`");
        j9.a.a(connection, "DROP TABLE `DatabaseConversation`");
        j9.a.a(connection, "ALTER TABLE `_new_DatabaseConversation` RENAME TO `DatabaseConversation`");
        j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseConversation_developerName` ON `DatabaseConversation` (`developerName`)");
        j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseConversationParticipantCrossRef` (`identifier` BLOB NOT NULL, `subject` TEXT NOT NULL, PRIMARY KEY(`identifier`, `subject`))");
        j9.a.a(connection, "INSERT INTO `_new_DatabaseConversationParticipantCrossRef` (`identifier`,`subject`) SELECT `identifier`,`subject` FROM `DatabaseConversationParticipantCrossRef`");
        j9.a.a(connection, "DROP TABLE `DatabaseConversationParticipantCrossRef`");
        j9.a.a(connection, "ALTER TABLE `_new_DatabaseConversationParticipantCrossRef` RENAME TO `DatabaseConversationParticipantCrossRef`");
        j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseConversationParticipantCrossRef_subject` ON `DatabaseConversationParticipantCrossRef` (`subject`)");
        j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseConversationParticipantCrossRef_identifier` ON `DatabaseConversationParticipantCrossRef` (`identifier`)");
        j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseConversationEntryParticipantCrossRef` (`entryId` TEXT NOT NULL, `subject` TEXT NOT NULL, PRIMARY KEY(`entryId`, `subject`))");
        j9.a.a(connection, "INSERT INTO `_new_DatabaseConversationEntryParticipantCrossRef` (`entryId`,`subject`) SELECT `entryId`,`subject` FROM `DatabaseConversationEntryParticipantCrossRef`");
        j9.a.a(connection, "DROP TABLE `DatabaseConversationEntryParticipantCrossRef`");
        j9.a.a(connection, "ALTER TABLE `_new_DatabaseConversationEntryParticipantCrossRef` RENAME TO `DatabaseConversationEntryParticipantCrossRef`");
        j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseConversationEntryParticipantCrossRef_subject` ON `DatabaseConversationEntryParticipantCrossRef` (`subject`)");
        j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseConversationEntryParticipantCrossRef_entryId` ON `DatabaseConversationEntryParticipantCrossRef` (`entryId`)");
        j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseEntriesParticipantCrossRef` (`unitId` INTEGER NOT NULL, `subject` TEXT NOT NULL, PRIMARY KEY(`unitId`, `subject`))");
        j9.a.a(connection, "INSERT INTO `_new_DatabaseEntriesParticipantCrossRef` (`unitId`,`subject`) SELECT `unitId`,`subject` FROM `DatabaseEntriesCrossRef`");
        j9.a.a(connection, "DROP TABLE `DatabaseEntriesCrossRef`");
        j9.a.a(connection, "ALTER TABLE `_new_DatabaseEntriesParticipantCrossRef` RENAME TO `DatabaseEntriesParticipantCrossRef`");
        j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseEntriesParticipantCrossRef_subject` ON `DatabaseEntriesParticipantCrossRef` (`subject`)");
        j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseAuthorizationToken` (`jwt` TEXT NOT NULL, `refreshToken` TEXT NOT NULL, `lastEventId` TEXT NOT NULL DEFAULT '0', `isAuthenticated` INTEGER NOT NULL DEFAULT false, PRIMARY KEY(`isAuthenticated`))");
        j9.a.a(connection, "INSERT INTO `_new_DatabaseAuthorizationToken` (`jwt`,`refreshToken`) SELECT `jwt`,`refreshToken` FROM `DatabaseAuth`");
        j9.a.a(connection, "DROP TABLE `DatabaseAuth`");
        j9.a.a(connection, "ALTER TABLE `_new_DatabaseAuthorizationToken` RENAME TO `DatabaseAuthorizationToken`");
        j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseConversationEntry` (`senderDisplayName` TEXT NOT NULL, `conversationId` BLOB NOT NULL, `identifier` TEXT NOT NULL, `entryType` TEXT NOT NULL, `transcriptedTimestamp` INTEGER, `timestamp` INTEGER NOT NULL, `status` INTEGER NOT NULL, `entryId` TEXT NOT NULL, `isDirty` INTEGER NOT NULL DEFAULT true, `errorMessage` TEXT, `errorCode` INTEGER, PRIMARY KEY(`entryId`), FOREIGN KEY(`conversationId`) REFERENCES `DatabaseConversation`(`identifier`) ON UPDATE CASCADE ON DELETE CASCADE )");
        j9.a.a(connection, "INSERT INTO `_new_DatabaseConversationEntry` (`senderDisplayName`,`conversationId`,`identifier`,`entryType`,`transcriptedTimestamp`,`timestamp`,`status`,`entryId`,`isDirty`,`errorMessage`,`errorCode`) SELECT `senderDisplayName`,`conversationId`,`identifier`,`entryType`,`transcriptedTimestamp`,`timestamp`,`status`,`entryId`,`isDirty`,`errorMessage`,`errorCode` FROM `DatabaseConversationEntry`");
        j9.a.a(connection, "DROP TABLE `DatabaseConversationEntry`");
        j9.a.a(connection, "ALTER TABLE `_new_DatabaseConversationEntry` RENAME TO `DatabaseConversationEntry`");
        j9.a.a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_DatabaseConversationEntry_conversationId_transcriptedTimestamp` ON `DatabaseConversationEntry` (`conversationId`, `transcriptedTimestamp`)");
        j9.a.a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_DatabaseConversationEntry_conversationId_identifier` ON `DatabaseConversationEntry` (`conversationId`, `identifier`)");
        j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseMessage` (`entryId` TEXT NOT NULL, `messageType` TEXT NOT NULL, `formatType` TEXT NOT NULL, `text` TEXT, `inReplyToMessageId` TEXT, `messageReason` TEXT, PRIMARY KEY(`entryId`), FOREIGN KEY(`entryId`) REFERENCES `DatabaseConversationEntry`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
        j9.a.a(connection, "INSERT INTO `_new_DatabaseMessage` (`entryId`,`messageType`,`formatType`,`text`,`inReplyToMessageId`,`messageReason`) SELECT `entryId`,`messageType`,`formatType`,`text`,`inReplyToMessageId`,`messageReason` FROM `DatabaseMessage`");
        j9.a.a(connection, "DROP TABLE `DatabaseMessage`");
        j9.a.a(connection, "ALTER TABLE `_new_DatabaseMessage` RENAME TO `DatabaseMessage`");
        j9.a.a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_DatabaseMessage_entryId_inReplyToMessageId` ON `DatabaseMessage` (`entryId`, `inReplyToMessageId`)");
        j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseEntries` (`entryId` TEXT NOT NULL, `operation` TEXT NOT NULL, `displayName` TEXT NOT NULL, `unitId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, FOREIGN KEY(`entryId`) REFERENCES `DatabaseConversationEntry`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
        j9.a.a(connection, "INSERT INTO `_new_DatabaseEntries` (`entryId`,`operation`,`displayName`,`unitId`) SELECT `entryId`,`operation`,`displayName`,`unitId` FROM `DatabaseEntries`");
        j9.a.a(connection, "DROP TABLE `DatabaseEntries`");
        j9.a.a(connection, "ALTER TABLE `_new_DatabaseEntries` RENAME TO `DatabaseEntries`");
        j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseEntries_entryId` ON `DatabaseEntries` (`entryId`)");
        j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseRoutingResult` (`id` TEXT NOT NULL, `recordId` TEXT NOT NULL, `failureType` TEXT NOT NULL, `routingType` TEXT NOT NULL, `failureReason` TEXT NOT NULL DEFAULT '', `parentEntryId` TEXT NOT NULL, `isEWTRequested` INTEGER, `estimatedWaitTimeInSeconds` INTEGER, PRIMARY KEY(`id`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseConversationEntry`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
        j9.a.a(connection, "INSERT INTO `_new_DatabaseRoutingResult` (`id`,`recordId`,`failureType`,`routingType`,`failureReason`,`parentEntryId`,`isEWTRequested`,`estimatedWaitTimeInSeconds`) SELECT `id`,`recordId`,`failureType`,`routingType`,`failureReason`,`parentEntryId`,`isEWTRequested`,`estimatedWaitTimeInSeconds` FROM `DatabaseRoutingResult`");
        j9.a.a(connection, "DROP TABLE `DatabaseRoutingResult`");
        j9.a.a(connection, "ALTER TABLE `_new_DatabaseRoutingResult` RENAME TO `DatabaseRoutingResult`");
        j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseRoutingResult_parentEntryId` ON `DatabaseRoutingResult` (`parentEntryId`)");
        j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseRoutingWorkResult` (`id` TEXT NOT NULL, `workType` TEXT NOT NULL, `parentEntryId` TEXT NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseConversationEntry`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
        j9.a.a(connection, "INSERT INTO `_new_DatabaseRoutingWorkResult` (`id`,`workType`,`parentEntryId`) SELECT `id`,`workType`,`parentEntryId` FROM `DatabaseRoutingWorkResult`");
        j9.a.a(connection, "DROP TABLE `DatabaseRoutingWorkResult`");
        j9.a.a(connection, "ALTER TABLE `_new_DatabaseRoutingWorkResult` RENAME TO `DatabaseRoutingWorkResult`");
        j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseRoutingWorkResult_parentEntryId` ON `DatabaseRoutingWorkResult` (`parentEntryId`)");
        j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseAttachment` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `mimeType` TEXT NOT NULL, `url` TEXT, `parentEntryId` TEXT NOT NULL, PRIMARY KEY(`id`, `parentEntryId`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseMessage`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
        j9.a.a(connection, "INSERT INTO `_new_DatabaseAttachment` (`id`,`name`,`mimeType`,`url`,`parentEntryId`) SELECT `id`,`name`,`mimeType`,`url`,`parentEntryId` FROM `DatabaseAttachment`");
        j9.a.a(connection, "DROP TABLE `DatabaseAttachment`");
        j9.a.a(connection, "ALTER TABLE `_new_DatabaseAttachment` RENAME TO `DatabaseAttachment`");
        j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseAttachment_parentEntryId` ON `DatabaseAttachment` (`parentEntryId`)");
        j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseRichLink` (`imageId` TEXT NOT NULL, `title` TEXT NOT NULL, `url` TEXT NOT NULL, `assetUrl` TEXT NOT NULL, `mimeType` TEXT NOT NULL, `description` TEXT, `name` TEXT NOT NULL, `parentEntryId` TEXT NOT NULL, PRIMARY KEY(`imageId`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseMessage`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
        j9.a.a(connection, "INSERT INTO `_new_DatabaseRichLink` (`imageId`,`title`,`url`,`assetUrl`,`mimeType`,`description`,`name`,`parentEntryId`) SELECT `imageId`,`title`,`url`,`assetUrl`,`mimeType`,`description`,`name`,`parentEntryId` FROM `DatabaseRichLink`");
        j9.a.a(connection, "DROP TABLE `DatabaseRichLink`");
        j9.a.a(connection, "ALTER TABLE `_new_DatabaseRichLink` RENAME TO `DatabaseRichLink`");
        j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseRichLink_parentEntryId` ON `DatabaseRichLink` (`parentEntryId`)");
        j9.a.a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_DatabaseRichLink_parentEntryId_imageId` ON `DatabaseRichLink` (`parentEntryId`, `imageId`)");
        j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseWebView` (`id` TEXT NOT NULL, `title` TEXT NOT NULL, `url` TEXT NOT NULL, `queryParams` TEXT NOT NULL, `pathParams` TEXT NOT NULL, `parentEntryId` TEXT NOT NULL, `formattedUrl` TEXT, PRIMARY KEY(`id`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseMessage`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
        j9.a.a(connection, "INSERT INTO `_new_DatabaseWebView` (`id`,`title`,`url`,`queryParams`,`pathParams`,`parentEntryId`,`formattedUrl`) SELECT `id`,`title`,`url`,`queryParams`,`pathParams`,`parentEntryId`,`formattedUrl` FROM `DatabaseWebView`");
        j9.a.a(connection, "DROP TABLE `DatabaseWebView`");
        j9.a.a(connection, "ALTER TABLE `_new_DatabaseWebView` RENAME TO `DatabaseWebView`");
        j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseWebView_parentEntryId` ON `DatabaseWebView` (`parentEntryId`)");
        j9.a.a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_DatabaseWebView_parentEntryId_id` ON `DatabaseWebView` (`parentEntryId`, `id`)");
        j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabasePreChatField` (`name` TEXT NOT NULL, `order` INTEGER NOT NULL, `type` TEXT NOT NULL, `required` INTEGER NOT NULL, `maxLength` INTEGER NOT NULL, `userInput` TEXT NOT NULL, `errorType` TEXT NOT NULL, `isHidden` INTEGER NOT NULL DEFAULT false, `conversationId` BLOB NOT NULL, `display` TEXT NOT NULL, PRIMARY KEY(`name`, `conversationId`))");
        j9.a.a(connection, "INSERT INTO `_new_DatabasePreChatField` (`name`,`order`,`type`,`required`,`maxLength`,`userInput`,`errorType`,`isHidden`,`conversationId`,`display`) SELECT `name`,`order`,`type`,`required`,`maxLength`,`userInput`,`errorType`,`isHidden`,`conversationId`,`display` FROM `DatabasePreChatField`");
        j9.a.a(connection, "DROP TABLE `DatabasePreChatField`");
        j9.a.a(connection, "ALTER TABLE `_new_DatabasePreChatField` RENAME TO `DatabasePreChatField`");
        j9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabasePreChatField_conversationId` ON `DatabasePreChatField` (`conversationId`)");
        j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseDeployment` (`developerName` TEXT NOT NULL, `organizationId` TEXT NOT NULL, PRIMARY KEY(`developerName`))");
        j9.a.a(connection, "INSERT INTO `_new_DatabaseDeployment` (`developerName`,`organizationId`) SELECT `developerName`,`organizationId` FROM `DatabaseDeployment`");
        j9.a.a(connection, "DROP TABLE `DatabaseDeployment`");
        j9.a.a(connection, "ALTER TABLE `_new_DatabaseDeployment` RENAME TO `DatabaseDeployment`");
        f9.c.c(connection, "DatabaseConversation");
        f9.c.c(connection, "DatabaseConversationEntry");
        f9.c.c(connection, "DatabaseMessage");
        f9.c.c(connection, "DatabaseEntries");
        f9.c.c(connection, "DatabaseRoutingResult");
        f9.c.c(connection, "DatabaseRoutingWorkResult");
        f9.c.c(connection, "DatabaseAttachment");
        f9.c.c(connection, "DatabaseRichLink");
        f9.c.c(connection, "DatabaseWebView");
        this.callback.onPostMigrate(connection);
    }
}
