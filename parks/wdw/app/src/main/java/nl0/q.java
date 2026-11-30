package nl0;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lnl0/q;", "", "", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "ConversationStart", "SessionStart", "SubmissionReceipt", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum q {
    ConversationStart(0),
    SessionStart(1),
    SubmissionReceipt(2);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int value;

    q(int i) {
        this.value = i;
    }

    @NotNull
    public static EnumEntries<q> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
