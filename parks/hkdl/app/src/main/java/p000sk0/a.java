package p000sk0;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lsk0/a;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "ConversationStart", "SessionStart", "SubmissionReceipt", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum a {
    ConversationStart,
    SessionStart,
    SubmissionReceipt;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: sk0.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lsk0/a$a;", "", "<init>", "()V", "", "value", "Lsk0/a;", "a", "(Ljava/lang/String;)Lsk0/a;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPreChatMode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreChatMode.kt\ncom/salesforce/android/smi/ui/navigation/PreChatMode$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,12:1\n295#2,2:13\n*S KotlinDebug\n*F\n+ 1 PreChatMode.kt\ncom/salesforce/android/smi/ui/navigation/PreChatMode$Companion\n*L\n9#1:13,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a(String value) {
            Object next;
            Iterator it = a.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((a) next).name(), value));
            a aVar = (a) next;
            return aVar == null ? a.SubmissionReceipt : aVar;
        }

        private Companion() {
        }
    }

    public static EnumEntries<a> getEntries() {
        return $ENTRIES;
    }
}
