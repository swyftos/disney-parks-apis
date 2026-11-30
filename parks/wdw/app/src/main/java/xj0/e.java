package xj0;

import com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions.TermsAndConditions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0000*\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;", "Lxj0/d;", "a", "(Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;)Lxj0/d;", "b", "(Lxj0/d;)Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatabaseTermsAndConditions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseTermsAndConditions.kt\ncom/salesforce/android/smi/database/room/model/prechat/DatabaseTermsAndConditionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,35:1\n1563#2:36\n1634#2,3:37\n1563#2:40\n1634#2,3:41\n*S KotlinDebug\n*F\n+ 1 DatabaseTermsAndConditions.kt\ncom/salesforce/android/smi/database/room/model/prechat/DatabaseTermsAndConditionsKt\n*L\n23#1:36\n23#1:37,3\n34#1:40\n34#1:41,3\n*E\n"})
public final class e {
    @NotNull
    public static final DatabaseTermsAndConditions a(@NotNull TermsAndConditions termsAndConditions) {
        Intrinsics.checkNotNullParameter(termsAndConditions, "<this>");
        return new DatabaseTermsAndConditions(termsAndConditions.isTermsAndConditionsEnabled(), termsAndConditions.isTermsAndConditionsRequired(), termsAndConditions.getLabel(), termsAndConditions.isChecked(), termsAndConditions.getErrorType());
    }

    @NotNull
    public static final TermsAndConditions b(@NotNull DatabaseTermsAndConditions databaseTermsAndConditions) {
        Intrinsics.checkNotNullParameter(databaseTermsAndConditions, "<this>");
        TermsAndConditions termsAndConditions = new TermsAndConditions(databaseTermsAndConditions.getIsTermsAndConditionsEnabled(), databaseTermsAndConditions.getIsTermsAndConditionsRequired(), databaseTermsAndConditions.getLabel());
        termsAndConditions.setChecked(databaseTermsAndConditions.getIsChecked());
        return termsAndConditions;
    }
}
