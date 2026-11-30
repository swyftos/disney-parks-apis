package hh0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lhh0/g;", "Li9/b;", "<init>", "()V", "Lq9/b;", "connection", "", "migrate", "(Lq9/b;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class g extends i9.b {
    public g() {
        super(15, 16);
    }

    public void migrate(@NotNull q9.b connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        q9.a.a(connection, "DROP VIEW DatabaseActiveParticipant");
        q9.a.a(connection, "DROP VIEW DatabaseChoicesResponse");
        q9.a.a(connection, "ALTER TABLE `DatabaseMessage` ADD COLUMN `identifier` TEXT NOT NULL DEFAULT '-1'");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseStreamingToken` (`tokenType` TEXT NOT NULL, `sequenceNumber` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, `targetMessageIdentifier` TEXT NOT NULL, `text` TEXT, `valid` INTEGER, `reason` TEXT, PRIMARY KEY(`targetMessageIdentifier`, `sequenceNumber`), FOREIGN KEY(`targetMessageIdentifier`) REFERENCES `DatabaseConversationEntry`(`identifier`) ON UPDATE CASCADE ON DELETE CASCADE )");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_DatabaseConversationEntry` (`senderDisplayName` TEXT NOT NULL, `conversationId` BLOB NOT NULL, `identifier` TEXT NOT NULL, `entryType` TEXT NOT NULL, `transcriptedTimestamp` INTEGER, `timestamp` INTEGER NOT NULL, `status` INTEGER NOT NULL, `entryId` TEXT NOT NULL, `isDirty` INTEGER NOT NULL DEFAULT true, `errorMessage` TEXT, `errorCode` INTEGER, PRIMARY KEY(`entryId`), FOREIGN KEY(`conversationId`) REFERENCES `DatabaseConversation`(`identifier`) ON UPDATE CASCADE ON DELETE CASCADE )");
        q9.a.a(connection, "INSERT INTO `_new_DatabaseConversationEntry` (`senderDisplayName`,`conversationId`,`identifier`,`entryType`,`transcriptedTimestamp`,`timestamp`,`status`,`entryId`,`isDirty`,`errorMessage`,`errorCode`) SELECT `senderDisplayName`,`conversationId`,`identifier`,`entryType`,`transcriptedTimestamp`,`timestamp`,`status`,`entryId`,`isDirty`,`errorMessage`,`errorCode` FROM `DatabaseConversationEntry`");
        q9.a.a(connection, "DROP TABLE `DatabaseConversationEntry`");
        q9.a.a(connection, "ALTER TABLE `_new_DatabaseConversationEntry` RENAME TO `DatabaseConversationEntry`");
        q9.a.a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_DatabaseConversationEntry_conversationId_transcriptedTimestamp` ON `DatabaseConversationEntry` (`conversationId`, `transcriptedTimestamp`)");
        q9.a.a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_DatabaseConversationEntry_conversationId_identifier` ON `DatabaseConversationEntry` (`conversationId`, `identifier`)");
        q9.a.a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_DatabaseConversationEntry_identifier` ON `DatabaseConversationEntry` (`identifier`)");
        m9.c.c(connection, "DatabaseConversationEntry");
        q9.a.a(connection, "CREATE VIEW `DatabaseActiveParticipant` AS SELECT conversationId, subject, operation, entryId, MAX(transcriptedTimestamp) as transcriptedTimestamp FROM DatabaseEntriesParticipantCrossRef\n       \n        INNER JOIN(SELECT unitId as parentUnitId, operation, entryId FROM DatabaseEntries)\n            ON unitId = parentUnitId\n            \n            INNER JOIN(SELECT conversationId, entryId as parentEntryId, transcriptedTimestamp, entryType FROM DatabaseConversationEntry)\n            ON entryId = parentEntryId AND entryType = 'ParticipantChanged'\n\n        GROUP BY conversationId, subject\n        HAVING operation = 'Add'\n        ORDER BY transcriptedTimestamp ASC");
        q9.a.a(connection, "CREATE VIEW `DatabaseChoicesResponse` AS SELECT DatabaseOptionItemCrossRef.entryId as entryId, DatabaseOptionItemCrossRef.optionId as optionId, originalEntryId FROM DatabaseOptionItemCrossRef \n        INNER JOIN(SELECT entryId as parentEntryId FROM DatabaseConversationEntry) ON entryId = parentEntryId\n            INNER JOIN(SELECT entryId as messageEntryId, inReplyToMessageId FROM DatabaseMessage) ON parentEntryId = messageEntryId\n            \n                INNER JOIN(SELECT entryId as originalEntryId, identifier FROM DatabaseConversationEntry) ON inReplyToMessageId = identifier");
    }
}
