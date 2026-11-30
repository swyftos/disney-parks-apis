package xj0;

import com.salesforce.android.smi.network.data.domain.prechat.InternalPreChatField;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatErrorType;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatField;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatFieldType;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatLabels;
import com.salesforce.android.smi.network.data.domain.prechat.choicelist.ChoiceList;
import com.salesforce.android.smi.network.data.domain.prechat.choicelist.ChoiceListField;
import com.salesforce.android.smi.network.data.domain.prechat.choicelist.InternalChoiceListField;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006*\b\u0012\u0004\u0012\u00020\u00000\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u0006*\b\u0012\u0004\u0012\u00020\t0\u0006H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\f\u001a\u00020\u0000*\u00020\tH\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "Ljava/util/UUID;", "conversationId", "Lxj0/a;", "b", "(Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;Ljava/util/UUID;)Lxj0/a;", "", "a", "(Ljava/util/List;Ljava/util/UUID;)Ljava/util/List;", "Lxj0/c;", "c", "(Ljava/util/List;)Ljava/util/List;", "d", "(Lxj0/c;)Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatabasePreChatField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabasePreChatField.kt\ncom/salesforce/android/smi/database/room/model/prechat/DatabasePreChatFieldKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,97:1\n1563#2:98\n1634#2,3:99\n1563#2:102\n1634#2,3:103\n*S KotlinDebug\n*F\n+ 1 DatabasePreChatField.kt\ncom/salesforce/android/smi/database/room/model/prechat/DatabasePreChatFieldKt\n*L\n69#1:98\n69#1:99,3\n73#1:102\n73#1:103,3\n*E\n"})
public final class b {
    @NotNull
    public static final List<DatabasePreChatField> a(@NotNull List<? extends PreChatField> list, @NotNull UUID uuid) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(uuid, "conversationId");
        List<? extends PreChatField> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(b((PreChatField) it.next(), uuid));
        }
        return arrayList;
    }

    @NotNull
    public static final DatabasePreChatField b(@NotNull PreChatField preChatField, @NotNull UUID uuid) {
        Intrinsics.checkNotNullParameter(preChatField, "<this>");
        Intrinsics.checkNotNullParameter(uuid, "conversationId");
        String name = preChatField.getName();
        int order = preChatField.getOrder();
        PreChatLabels labels = preChatField.getLabels();
        PreChatFieldType type = preChatField.getType();
        boolean required = preChatField.getRequired();
        int maxLength = preChatField.getMaxLength();
        String userInput = preChatField.getUserInput();
        PreChatErrorType errorType = preChatField.getErrorType();
        boolean isHidden = preChatField.getIsHidden();
        ChoiceListField choiceListField = preChatField instanceof ChoiceListField ? (ChoiceListField) preChatField : null;
        return new DatabasePreChatField(name, order, labels, type, required, maxLength, userInput, errorType, isHidden, uuid, choiceListField != null ? choiceListField.getChoiceListId() : null);
    }

    @NotNull
    public static final List<PreChatField> c(@NotNull List<DatabasePreChatFieldWithRelated> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<DatabasePreChatFieldWithRelated> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(d((DatabasePreChatFieldWithRelated) it.next()));
        }
        return arrayList;
    }

    @JvmName(name = "toRelated")
    @NotNull
    public static final PreChatField d(@NotNull DatabasePreChatFieldWithRelated databasePreChatFieldWithRelated) {
        Intrinsics.checkNotNullParameter(databasePreChatFieldWithRelated, "<this>");
        DatabasePreChatField databasePreChatField = databasePreChatFieldWithRelated.getDatabasePreChatField();
        InternalPreChatField internalPreChatField = new InternalPreChatField(databasePreChatField.getName(), databasePreChatField.getOrder(), databasePreChatField.getLabels(), databasePreChatField.getType(), databasePreChatField.getRequired(), databasePreChatField.getMaxLength(), databasePreChatField.getUserInput(), databasePreChatField.getErrorType(), databasePreChatField.getIsHidden(), false, 512, null);
        String choiceListId = databasePreChatField.getChoiceListId();
        return choiceListId != null ? new InternalChoiceListField(internalPreChatField, choiceListId, new ChoiceList(choiceListId, yj0.b.d(databasePreChatFieldWithRelated.a()))) : internalPreChatField;
    }
}
