package h50;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: h50.d, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0017J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0004¨\u0006\u001a"}, d2 = {"Lh50/d;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "Lh50/e;", "linkedAccounts", "Ljava/util/List;", "b", "()Ljava/util/List;", "Lh50/f;", "vaultError", "Lh50/f;", "getVaultError", "()Lh50/f;", "a", "associateSwid", "Companion", "profile-qr-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLinkAccountByQRCodeResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkAccountByQRCodeResponse.kt\ncom/disney/wdpro/qr_core/scan/data/LinkAccountByQRCodeResponse\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,39:1\n1869#2,2:40\n*S KotlinDebug\n*F\n+ 1 LinkAccountByQRCodeResponse.kt\ncom/disney/wdpro/qr_core/scan/data/LinkAccountByQRCodeResponse\n*L\n18#1:40,2\n*E\n"})
public final /* data */ class LinkAccountByQRCodeResponse {

    @NotNull
    public static final String ASSOCIATE_SWID = "associate-swid";

    @NotNull
    private final List<LinkedAccount> linkedAccounts;

    @Nullable
    private final VaultError vaultError;

    @Nullable
    public final String a() {
        for (LinkedAccount linkedAccount : this.linkedAccounts) {
            if (linkedAccount.getType().equals(ASSOCIATE_SWID)) {
                return linkedAccount.getValue();
            }
        }
        return null;
    }

    @NotNull
    public final List<LinkedAccount> b() {
        return this.linkedAccounts;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinkAccountByQRCodeResponse)) {
            return false;
        }
        LinkAccountByQRCodeResponse linkAccountByQRCodeResponse = (LinkAccountByQRCodeResponse) other;
        return Intrinsics.areEqual(this.linkedAccounts, linkAccountByQRCodeResponse.linkedAccounts) && Intrinsics.areEqual(this.vaultError, linkAccountByQRCodeResponse.vaultError);
    }

    public int hashCode() {
        int iHashCode = this.linkedAccounts.hashCode() * 31;
        VaultError vaultError = this.vaultError;
        return iHashCode + (vaultError == null ? 0 : vaultError.hashCode());
    }

    @NotNull
    public String toString() {
        return "LinkAccountByQRCodeResponse(linkedAccounts=" + this.linkedAccounts + ", vaultError=" + this.vaultError + ")";
    }
}
