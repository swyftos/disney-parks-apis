package hh0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lhh0/h;", "Li9/b;", "<init>", "()V", "Lq9/b;", "connection", "", "migrate", "(Lq9/b;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class h extends i9.b {
    public h() {
        super(16, 17);
    }

    public void migrate(@NotNull q9.b connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        q9.a.a(connection, "DROP VIEW DatabaseActiveParticipant");
        q9.a.a(connection, "DROP VIEW DatabaseChoicesResponse");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseCitation` (`parentEntryId` TEXT NOT NULL, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, FOREIGN KEY(`parentEntryId`) REFERENCES `DatabaseMessage`(`entryId`) ON UPDATE CASCADE ON DELETE CASCADE )");
        q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseCitation_parentEntryId` ON `DatabaseCitation` (`parentEntryId`)");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseCitedReference` (`parentId` INTEGER NOT NULL, `citedReferenceType` TEXT NOT NULL, `url` TEXT NOT NULL, `recordId` TEXT, `label` TEXT, PRIMARY KEY(`parentId`), FOREIGN KEY(`parentId`) REFERENCES `DatabaseCitation`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseCitedDetails` (`parentId` INTEGER NOT NULL, `citedDetailsType` TEXT NOT NULL, PRIMARY KEY(`parentId`), FOREIGN KEY(`parentId`) REFERENCES `DatabaseCitation`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseCitedInlineMetadata` (`citedLocationOffset` INTEGER NOT NULL, `parentId` INTEGER NOT NULL, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `claimStartOffset` INTEGER, `claimEndOffset` INTEGER, FOREIGN KEY(`parentId`) REFERENCES `DatabaseCitedDetails`(`parentId`) ON UPDATE CASCADE ON DELETE CASCADE )");
        q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseCitedInlineMetadata_parentId` ON `DatabaseCitedInlineMetadata` (`parentId`)");
        q9.a.a(connection, "CREATE VIEW `DatabaseActiveParticipant` AS SELECT conversationId, subject, operation, entryId, MAX(transcriptedTimestamp) as transcriptedTimestamp FROM DatabaseEntriesParticipantCrossRef\n\n        INNER JOIN(SELECT unitId as parentUnitId, operation, entryId FROM DatabaseEntries)\n            ON unitId = parentUnitId\n\n            INNER JOIN(SELECT conversationId, entryId as parentEntryId, transcriptedTimestamp, entryType FROM DatabaseConversationEntry)\n            ON entryId = parentEntryId AND entryType = 'ParticipantChanged'\n\n        GROUP BY conversationId, subject\n        HAVING operation = 'Add'\n        ORDER BY transcriptedTimestamp ASC");
        q9.a.a(connection, "CREATE VIEW `DatabaseChoicesResponse` AS SELECT DatabaseOptionItemCrossRef.entryId as entryId, DatabaseOptionItemCrossRef.optionId as optionId, originalEntryId FROM DatabaseOptionItemCrossRef\n        INNER JOIN(SELECT entryId as parentEntryId FROM DatabaseConversationEntry) ON entryId = parentEntryId\n            INNER JOIN(SELECT entryId as messageEntryId, inReplyToMessageId FROM DatabaseMessage) ON parentEntryId = messageEntryId\n\n                INNER JOIN(SELECT entryId as originalEntryId, identifier FROM DatabaseConversationEntry) ON inReplyToMessageId = identifier");
        q9.a.a(connection, "CREATE VIEW `DatabaseUnreadMessageConversationEntries` AS SELECT ce.conversationId, ce.entryId FROM DatabaseConversationEntry as ce\n            INNER JOIN DatabaseConversationEntryParticipantCrossRef as cep ON cep.entryId = ce.entryId\n            INNER JOIN DatabaseParticipant as p ON p.subject = cep.subject AND p.isLocal = 0 AND p.role != \"System\"\n            INNER JOIN DatabaseConversation as c ON c.identifier =  ce.conversationId\n\n        WHERE ce.entryType = \"Message\" AND ce.transcriptedTimestamp > COALESCE(\n            (SELECT transcriptedTimestamp FROM DatabaseConversationEntry as cew WHERE cew.identifier = c.inboundHighWatermarkEntryId),-1)");
    }
}
