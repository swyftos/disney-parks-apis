package com.disney.wdpro.ma.orion.cms.dynamicdata;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\r\u001a\u00020\u000eH\u0016J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PamAddPaymentRaw;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "forwardAccessibility", "", "cardIcons", "", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getForwardAccessibility", "()Ljava/lang/String;", "getCardIcons", "()Ljava/util/List;", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PamAddPaymentRaw implements MagicAccessDocumentValidation {

    @Nullable
    private final List<MAAssetType> cardIcons;

    @Nullable
    private final String forwardAccessibility;

    public PamAddPaymentRaw(@Nullable String str, @Nullable List<? extends MAAssetType> list) {
        this.forwardAccessibility = str;
        this.cardIcons = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PamAddPaymentRaw copy$default(PamAddPaymentRaw pamAddPaymentRaw, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pamAddPaymentRaw.forwardAccessibility;
        }
        if ((i & 2) != 0) {
            list = pamAddPaymentRaw.cardIcons;
        }
        return pamAddPaymentRaw.copy(str, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getForwardAccessibility() {
        return this.forwardAccessibility;
    }

    @Nullable
    public final List<MAAssetType> component2() {
        return this.cardIcons;
    }

    @NotNull
    public final PamAddPaymentRaw copy(@Nullable String forwardAccessibility, @Nullable List<? extends MAAssetType> cardIcons) {
        return new PamAddPaymentRaw(forwardAccessibility, cardIcons);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PamAddPaymentRaw)) {
            return false;
        }
        PamAddPaymentRaw pamAddPaymentRaw = (PamAddPaymentRaw) other;
        return Intrinsics.areEqual(this.forwardAccessibility, pamAddPaymentRaw.forwardAccessibility) && Intrinsics.areEqual(this.cardIcons, pamAddPaymentRaw.cardIcons);
    }

    @Nullable
    public final List<MAAssetType> getCardIcons() {
        return this.cardIcons;
    }

    @Nullable
    public final String getForwardAccessibility() {
        return this.forwardAccessibility;
    }

    public int hashCode() {
        String str = this.forwardAccessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<MAAssetType> list = this.cardIcons;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        String str = this.forwardAccessibility;
        if (str == null || str.length() == 0) {
            return new MagicAccessDocumentValidation.ValidationResult.Failed("forwardAccessibility");
        }
        List<MAAssetType> list = this.cardIcons;
        return (list == null || list.isEmpty()) ? new MagicAccessDocumentValidation.ValidationResult.Failed("cardIcons") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }

    @NotNull
    public String toString() {
        return "PamAddPaymentRaw(forwardAccessibility=" + this.forwardAccessibility + ", cardIcons=" + this.cardIcons + ")";
    }
}
