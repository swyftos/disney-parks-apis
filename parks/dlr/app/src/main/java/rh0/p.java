package rh0;

import com.salesforce.android.smi.network.data.domain.participant.Participant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006*\b\u0012\u0004\u0012\u00020\u00000\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/participant/Participant;", "", "displayNameOverride", "Lrh0/o;", "b", "(Lcom/salesforce/android/smi/network/data/domain/participant/Participant;Ljava/lang/String;)Lrh0/o;", "", "a", "(Ljava/util/List;)Ljava/util/List;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatabaseParticipant.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseParticipant.kt\ncom/salesforce/android/smi/database/room/model/DatabaseParticipantKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n51#1,11:75\n41#1,21:89\n51#1,11:119\n1563#2:71\n1634#2,3:72\n1563#2:86\n1634#2,2:87\n1636#2:110\n1563#2:111\n1634#2,3:112\n1573#2:115\n1604#2,3:116\n1607#2:130\n1573#2:131\n1604#2,4:132\n*S KotlinDebug\n*F\n+ 1 DatabaseParticipant.kt\ncom/salesforce/android/smi/database/room/model/DatabaseParticipantKt\n*L\n41#1:75,11\n45#1:89,21\n68#1:119,11\n38#1:71\n38#1:72,3\n45#1:86\n45#1:87,2\n45#1:110\n45#1:111\n45#1:112,3\n67#1:115\n67#1:116,3\n67#1:130\n67#1:131\n67#1:132,4\n*E\n"})
public final class p {
    @NotNull
    public static final List<DatabaseParticipant> a(@NotNull List<? extends Participant> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<? extends Participant> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(c((Participant) it.next(), null, 1, null));
        }
        return arrayList;
    }

    @NotNull
    public static final DatabaseParticipant b(@NotNull Participant participant, @NotNull String str) {
        Intrinsics.checkNotNullParameter(participant, "<this>");
        Intrinsics.checkNotNullParameter(str, "displayNameOverride");
        return new DatabaseParticipant(participant.getSubject(), participant.isLocal(), participant.getApp(), participant.getRoleType().name(), participant.getContext(), str);
    }

    public static /* synthetic */ DatabaseParticipant c(Participant participant, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = participant.getDisplayName();
        }
        return b(participant, str);
    }
}
