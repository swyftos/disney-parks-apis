package hh0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lhh0/s;", "Li9/b;", "<init>", "()V", "Lq9/b;", "connection", "", "migrate", "(Lq9/b;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class s extends i9.b {
    public s() {
        super(8, 9);
    }

    public void migrate(@NotNull q9.b connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        q9.a.a(connection, "ALTER TABLE `DatabaseParticipant` ADD COLUMN `displayName` TEXT NOT NULL DEFAULT 'User'");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseClientMenu` (`subject` TEXT NOT NULL, PRIMARY KEY(`subject`), FOREIGN KEY(`subject`) REFERENCES `DatabaseParticipant`(`subject`) ON UPDATE CASCADE ON DELETE CASCADE )");
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `DatabaseClientMenuOptionItemCrossRef` (`subject` TEXT NOT NULL, `optionId` TEXT NOT NULL, PRIMARY KEY(`subject`, `optionId`), FOREIGN KEY(`subject`) REFERENCES `DatabaseClientMenu`(`subject`) ON UPDATE CASCADE ON DELETE CASCADE )");
        q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_DatabaseClientMenuOptionItemCrossRef_optionId` ON `DatabaseClientMenuOptionItemCrossRef` (`optionId`)");
        q9.a.a(connection, "CREATE VIEW `DatabaseActiveParticipant` AS SELECT conversationId, subject, operation, entryId, MAX(transcriptedTimestamp) as transcriptedTimestamp FROM DatabaseEntriesParticipantCrossRef\n       \n        INNER JOIN(SELECT unitId as parentUnitId, operation, entryId FROM DatabaseEntries)\n            ON unitId = parentUnitId\n            \n            INNER JOIN(SELECT conversationId, entryId as parentEntryId, transcriptedTimestamp, entryType FROM DatabaseConversationEntry)\n            ON entryId = parentEntryId AND entryType = \"ParticipantChanged\"\n\n        GROUP BY conversationId, subject\n        HAVING operation = \"Add\"\n        ORDER BY transcriptedTimestamp ASC");
    }
}
