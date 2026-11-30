package vi0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lvi0/a;", "Lui0/a$a;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "entry", "<init>", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;)V", "a", "b", "c", "Lvi0/a$a;", "Lvi0/a$b;", "Lvi0/a$c;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class a extends ui0.a.C0085a {

    /* JADX INFO: renamed from: vi0.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lvi0/a$a;", "Lvi0/a;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "entry", "<init>", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0092a extends a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0092a(@NotNull ConversationEntry conversationEntry) {
            super(conversationEntry, null);
            Intrinsics.checkNotNullParameter(conversationEntry, "entry");
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lvi0/a$b;", "Lvi0/a;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "entry", "<init>", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull ConversationEntry conversationEntry) {
            super(conversationEntry, null);
            Intrinsics.checkNotNullParameter(conversationEntry, "entry");
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lvi0/a$c;", "Lvi0/a;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "entry", "<init>", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull ConversationEntry conversationEntry) {
            super(conversationEntry, null);
            Intrinsics.checkNotNullParameter(conversationEntry, "entry");
        }
    }

    public /* synthetic */ a(ConversationEntry conversationEntry, DefaultConstructorMarker defaultConstructorMarker) {
        this(conversationEntry);
    }

    private a(ConversationEntry conversationEntry) {
        super(conversationEntry);
    }
}
