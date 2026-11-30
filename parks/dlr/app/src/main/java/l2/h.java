package l2;

import com.salesforce.android.smi.network.data.domain.conversation.Conversation;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatField;
import com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions.TermsAndConditions;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0006\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003\"\u0018\u0010\b\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0003¨\u0006\t"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "", "b", "(Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;)Z", "hasVisiblePreChat", "a", "hasCompletedFields", "c", "isTermsAndConditionsEnabled", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConversationExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/ConversationExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,13:1\n1761#2,3:14\n1761#2,3:17\n*S KotlinDebug\n*F\n+ 1 ConversationExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/ConversationExtKt\n*L\n6#1:14,3\n9#1:17,3\n*E\n"})
public final class h {
    public static final boolean a(@NotNull Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        List preChatFields = conversation.getPreChatFields();
        if (preChatFields != null) {
            List list = preChatFields;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((PreChatField) it.next()).getUserInput().length() > 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean b(@NotNull Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        List preChatFields = conversation.getPreChatFields();
        if (preChatFields != null) {
            List list = preChatFields;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (!((PreChatField) it.next()).isHidden()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean c(@NotNull Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        TermsAndConditions termsAndConditions = conversation.getTermsAndConditions();
        return termsAndConditions != null && termsAndConditions.isTermsAndConditionsEnabled();
    }
}
