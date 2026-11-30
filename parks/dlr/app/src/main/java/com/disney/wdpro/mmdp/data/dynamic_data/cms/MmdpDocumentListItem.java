package com.disney.wdpro.mmdp.data.dynamic_data.cms;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\n\u001a\u00020\u000bH\u0016J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentListItem;", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation;", "text", "", "textAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getTextAccessibility", "isValid", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation$ValidationResult;", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpDocumentListItem implements MmdpDocumentValidation {

    @Nullable
    private final String text;

    @Nullable
    private final String textAccessibility;

    public MmdpDocumentListItem(@Nullable String str, @Nullable String str2) {
        this.text = str;
        this.textAccessibility = str2;
    }

    public static /* synthetic */ MmdpDocumentListItem copy$default(MmdpDocumentListItem mmdpDocumentListItem, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mmdpDocumentListItem.text;
        }
        if ((i & 2) != 0) {
            str2 = mmdpDocumentListItem.textAccessibility;
        }
        return mmdpDocumentListItem.copy(str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTextAccessibility() {
        return this.textAccessibility;
    }

    @NotNull
    public final MmdpDocumentListItem copy(@Nullable String text, @Nullable String textAccessibility) {
        return new MmdpDocumentListItem(text, textAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpDocumentListItem)) {
            return false;
        }
        MmdpDocumentListItem mmdpDocumentListItem = (MmdpDocumentListItem) other;
        return Intrinsics.areEqual(this.text, mmdpDocumentListItem.text) && Intrinsics.areEqual(this.textAccessibility, mmdpDocumentListItem.textAccessibility);
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final String getTextAccessibility() {
        return this.textAccessibility;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.textAccessibility;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation
    @NotNull
    public MmdpDocumentValidation.ValidationResult isValid() {
        String str = this.text;
        return (str == null || str.length() == 0) ? new MmdpDocumentValidation.ValidationResult.Failed("text") : MmdpDocumentValidation.ValidationResult.Successful.INSTANCE;
    }

    @NotNull
    public String toString() {
        return "MmdpDocumentListItem(text=" + this.text + ", textAccessibility=" + this.textAccessibility + ")";
    }
}
