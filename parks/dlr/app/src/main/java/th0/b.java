package th0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.conversation.ConversationUpdateOperation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.conversation.ConversationUpdateType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006*\b\u0012\u0004\u0012\u00020\u00000\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/conversation/ConversationUpdateOperation;", "", "parentId", "Lth0/a;", "b", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/conversation/ConversationUpdateOperation;Ljava/lang/String;)Lth0/a;", "", "a", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatabaseConversationUpdateOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseConversationUpdateOperation.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/event/DatabaseConversationUpdateOperationKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,52:1\n32#1,3:56\n1563#2:53\n1634#2,2:54\n1636#2:59\n1563#2:60\n1634#2,3:61\n*S KotlinDebug\n*F\n+ 1 DatabaseConversationUpdateOperation.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/event/DatabaseConversationUpdateOperationKt\n*L\n37#1:56,3\n36#1:53\n36#1:54,2\n36#1:59\n49#1:60\n49#1:61,3\n*E\n"})
public final class b {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ConversationUpdateType.values().length];
            try {
                iArr[ConversationUpdateType.ModalityUpdate.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    @NotNull
    public static final List<DatabaseConversationUpdateOperation> a(@NotNull List<? extends ConversationUpdateOperation> list, @NotNull String str) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(str, "parentId");
        List<? extends ConversationUpdateOperation> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(b((ConversationUpdateOperation) it.next(), str));
        }
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final DatabaseConversationUpdateOperation b(@NotNull ConversationUpdateOperation conversationUpdateOperation, @NotNull String str) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(conversationUpdateOperation, "<this>");
        Intrinsics.checkNotNullParameter(str, "parentId");
        if (!(conversationUpdateOperation instanceof ConversationUpdateOperation.ModalityUpdate)) {
            throw new NoWhenBranchMatchedException();
        }
        ConversationUpdateOperation.ModalityUpdate modalityUpdate = (ConversationUpdateOperation.ModalityUpdate) conversationUpdateOperation;
        return new DatabaseConversationUpdateOperation(modalityUpdate.getActiveModalities(), modalityUpdate.getTransitionType(), modalityUpdate.getUpdateType(), str, 0L, 16, null);
    }
}
