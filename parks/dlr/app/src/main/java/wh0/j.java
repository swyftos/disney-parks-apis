package wh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitationLink;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitedReference;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitedReferenceType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedReference;", "", "parentId", "Lwh0/i;", "a", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedReference;J)Lwh0/i;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedReference$LinkCitedReference;", "b", "(Lwh0/i;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedReference$LinkCitedReference;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class j {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[CitedReferenceType.values().length];
            try {
                iArr[CitedReferenceType.Link.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final DatabaseCitedReference a(@NotNull CitedReference citedReference, long j) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(citedReference, "<this>");
        if (!(citedReference instanceof CitedReference.LinkCitedReference)) {
            throw new NoWhenBranchMatchedException();
        }
        CitedReference.LinkCitedReference linkCitedReference = (CitedReference.LinkCitedReference) citedReference;
        return new DatabaseCitedReference(j, linkCitedReference.getCitedReferenceType(), linkCitedReference.getLink().getUrl(), linkCitedReference.getRecordId(), linkCitedReference.getLabel());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final CitedReference.LinkCitedReference b(@NotNull DatabaseCitedReference databaseCitedReference) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(databaseCitedReference, "<this>");
        if (a.a[databaseCitedReference.getCitedReferenceType().ordinal()] == 1) {
            return new CitedReference.LinkCitedReference(new CitationLink(databaseCitedReference.getUrl()), databaseCitedReference.getRecordId(), databaseCitedReference.getLabel());
        }
        throw new NoWhenBranchMatchedException();
    }
}
