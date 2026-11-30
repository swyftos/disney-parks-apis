package hh0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lhh0/j;", "Li9/b;", "<init>", "()V", "Lq9/b;", "connection", "", "migrate", "(Lq9/b;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j extends i9.b {
    public j() {
        super(18, 19);
    }

    public void migrate(@NotNull q9.b connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        q9.a.a(connection, "DROP VIEW DatabaseActiveParticipant");
        q9.a.a(connection, "DROP VIEW DatabaseChoicesResponse");
        q9.a.a(connection, "DROP VIEW DatabaseUnreadMessageConversationEntries");
        q9.a.a(connection, "ALTER TABLE `DatabaseConversation` ADD COLUMN `endedAt` INTEGER DEFAULT NULL");
        q9.a.a(connection, "ALTER TABLE `DatabaseOptionItem` ADD COLUMN `experienceTypeValue` TEXT DEFAULT NULL");
        q9.a.a(connection, "ALTER TABLE `DatabaseAttachment` ADD COLUMN `resultType` TEXT DEFAULT NULL");
        q9.a.a(connection, "ALTER TABLE `DatabaseAttachment` ADD COLUMN `referenceId` TEXT DEFAULT NULL");
        q9.a.a(connection, "ALTER TABLE `DatabaseAttachment` ADD COLUMN `errorMessage` TEXT DEFAULT NULL");
        q9.a.a(connection, "ALTER TABLE `DatabaseAttachment` ADD COLUMN `errorType` TEXT DEFAULT NULL");
        q9.a.a(connection, "ALTER TABLE `DatabaseFormInputs` ADD COLUMN `inputs` TEXT DEFAULT NULL");
        q9.a.a(connection, "ALTER TABLE `DatabaseFormInputs` ADD COLUMN `confirmMessage` TEXT DEFAULT NULL");
        q9.a.a(connection, "ALTER TABLE `DatabaseFormInputs` ADD COLUMN `type` TEXT DEFAULT NULL");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseSessionStatusChanged` (`id` TEXT NOT NULL, `sessionId` TEXT NOT NULL, `channelAddressIdentifier` TEXT NOT NULL, `conversationId` BLOB NOT NULL, `sessionStatus` TEXT NOT NULL, `sessionStartTime` INTEGER NOT NULL, `sessionStatusPrev` TEXT, `sessionEndTime` INTEGER, `sessionEndedByRole` TEXT, `parentEntryId` TEXT NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseConversationEntry`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
        q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseSessionStatusChanged_parentEntryId` ON `DatabaseSessionStatusChanged` (`parentEntryId`)");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseExperienceType` (`parentEntryId` TEXT NOT NULL, `message` TEXT NOT NULL, `values` TEXT NOT NULL, PRIMARY KEY(`parentEntryId`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseMessage`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
        q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseExperienceType_parentEntryId` ON `DatabaseExperienceType` (`parentEntryId`)");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseExperienceTypeChoices` (`id` TEXT NOT NULL, `parentEntryId` TEXT NOT NULL, `message` TEXT, `targetType` TEXT NOT NULL, `targetProperty` TEXT, `sourceType` TEXT, `optionType` TEXT NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseMessage`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
        q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseExperienceTypeChoices_parentEntryId` ON `DatabaseExperienceTypeChoices` (`parentEntryId`)");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseExperienceTypeResponse` (`id` TEXT NOT NULL, `parentEntryId` TEXT NOT NULL, `responseType` TEXT NOT NULL, `selectedValues` TEXT NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseMessage`(`entryId`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseExperienceTypeResponse_parentEntryId` ON `DatabaseExperienceTypeResponse` (`parentEntryId`)");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseErrorMessage` (`parentEntryId` TEXT NOT NULL, `title` TEXT NOT NULL, `errorCode` TEXT NOT NULL, PRIMARY KEY(`parentEntryId`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseMessage`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
        q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseErrorMessage_parentEntryId` ON `DatabaseErrorMessage` (`parentEntryId`)");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseErrorDetail` (`parentErrorMessageId` TEXT NOT NULL, `errorMessage` TEXT NOT NULL, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, FOREIGN KEY(`parentErrorMessageId`) REFERENCES `DatabaseErrorMessage`(`parentEntryId`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseErrorDetail_parentErrorMessageId` ON `DatabaseErrorDetail` (`parentErrorMessageId`)");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseCancelAction` (`messageId` TEXT NOT NULL, `inReplyToMessageId` TEXT NOT NULL, `sequenceId` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, PRIMARY KEY(`messageId`), FOREIGN KEY(`messageId`) REFERENCES `DatabaseMessage`(`entryId`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseCancelAction_messageId` ON `DatabaseCancelAction` (`messageId`)");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseFormResponse` (`parentEntryId` TEXT NOT NULL, `resultType` TEXT, `formTitle` TEXT, `inputValues` TEXT, PRIMARY KEY(`parentEntryId`), FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseMessage`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
        q9.a.a(connection, "INSERT INTO `_new_DatabaseFormResponse` (`parentEntryId`,`resultType`,`formTitle`) SELECT `parentEntryId`,`resultType`,`formTitle` FROM `DatabaseFormResponse`");
        q9.a.a(connection, "DROP TABLE `DatabaseFormResponse`");
        q9.a.a(connection, "ALTER TABLE `_new_DatabaseFormResponse` RENAME TO `DatabaseFormResponse`");
        m9.c.c(connection, "DatabaseFormResponse");
        q9.a.a(connection, "CREATE VIEW `DatabaseActiveParticipant` AS SELECT conversationId, subject, operation, entryId, MAX(transcriptedTimestamp) as transcriptedTimestamp FROM DatabaseEntriesParticipantCrossRef\n\n        INNER JOIN(SELECT unitId as parentUnitId, operation, entryId FROM DatabaseEntries)\n            ON unitId = parentUnitId\n\n            INNER JOIN(SELECT conversationId, entryId as parentEntryId, transcriptedTimestamp, entryType FROM DatabaseConversationEntry)\n            ON entryId = parentEntryId AND entryType = 'ParticipantChanged'\n\n        GROUP BY conversationId, subject\n        HAVING operation = 'Add'\n        ORDER BY transcriptedTimestamp ASC");
        q9.a.a(connection, "CREATE VIEW `DatabaseChoicesResponse` AS SELECT DatabaseOptionItemCrossRef.entryId as entryId, DatabaseOptionItemCrossRef.optionId as optionId, originalEntryId FROM DatabaseOptionItemCrossRef\n        INNER JOIN(SELECT entryId as parentEntryId FROM DatabaseConversationEntry) ON entryId = parentEntryId\n            INNER JOIN(SELECT entryId as messageEntryId, inReplyToMessageId FROM DatabaseMessage) ON parentEntryId = messageEntryId\n\n                INNER JOIN(SELECT entryId as originalEntryId, identifier FROM DatabaseConversationEntry) ON inReplyToMessageId = identifier");
        q9.a.a(connection, "CREATE VIEW `DatabaseUnreadMessageConversationEntries` AS SELECT ce.conversationId, ce.entryId FROM DatabaseConversationEntry as ce\n            INNER JOIN DatabaseConversationEntryParticipantCrossRef as cep ON cep.entryId = ce.entryId\n            INNER JOIN DatabaseParticipant as p ON p.subject = cep.subject AND p.isLocal = 0 AND p.role != \"System\"\n            INNER JOIN DatabaseConversation as c ON c.identifier =  ce.conversationId\n\n        WHERE ce.entryType = \"Message\" AND ce.transcriptedTimestamp > COALESCE(\n            (SELECT transcriptedTimestamp FROM DatabaseConversationEntry as cew WHERE cew.identifier = c.inboundHighWatermarkEntryId),-1)");
    }
}
