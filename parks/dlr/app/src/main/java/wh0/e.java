package wh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitedDetails;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitedDetailsType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedDetails;", "", "parentId", "Lwh0/d;", "a", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedDetails;J)Lwh0/d;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatabaseCitedDetails.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseCitedDetails.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/citation/DatabaseCitedDetailsKt\n*L\n1#1,45:1\n42#1,3:46\n*S KotlinDebug\n*F\n+ 1 DatabaseCitedDetails.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/citation/DatabaseCitedDetailsKt\n*L\n39#1:46,3\n*E\n"})
public final class e {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[CitedDetailsType.values().length];
            try {
                iArr[CitedDetailsType.InlineMetadata.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final DatabaseCitedDetails a(@NotNull CitedDetails citedDetails, long j) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(citedDetails, "<this>");
        if (citedDetails instanceof CitedDetails.InlineMetadataCitedDetails) {
            return new DatabaseCitedDetails(j, ((CitedDetails.InlineMetadataCitedDetails) citedDetails).getCitedDetailsType());
        }
        throw new NoWhenBranchMatchedException();
    }
}
