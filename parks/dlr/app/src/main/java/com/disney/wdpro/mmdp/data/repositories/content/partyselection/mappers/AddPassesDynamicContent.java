package com.disney.wdpro.mmdp.data.repositories.content.partyselection.mappers;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentAddPassesScreen;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/mappers/AddPassesDynamicContent;", "", "addPassesContent", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAddPassesScreen;", "commonDocument", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentCommon;", "<init>", "(Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAddPassesScreen;Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentCommon;)V", "getAddPassesContent", "()Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAddPassesScreen;", "getCommonDocument", "()Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentCommon;", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AddPassesDynamicContent {

    @NotNull
    private final MmdpDocumentAddPassesScreen addPassesContent;

    @NotNull
    private final MmdpDocumentCommon commonDocument;

    public AddPassesDynamicContent(@NotNull MmdpDocumentAddPassesScreen mmdpDocumentAddPassesScreen, @NotNull MmdpDocumentCommon mmdpDocumentCommon) {
        Intrinsics.checkNotNullParameter(mmdpDocumentAddPassesScreen, "addPassesContent");
        Intrinsics.checkNotNullParameter(mmdpDocumentCommon, "commonDocument");
        this.addPassesContent = mmdpDocumentAddPassesScreen;
        this.commonDocument = mmdpDocumentCommon;
    }

    public static /* synthetic */ AddPassesDynamicContent copy$default(AddPassesDynamicContent addPassesDynamicContent, MmdpDocumentAddPassesScreen mmdpDocumentAddPassesScreen, MmdpDocumentCommon mmdpDocumentCommon, int i, Object obj) {
        if ((i & 1) != 0) {
            mmdpDocumentAddPassesScreen = addPassesDynamicContent.addPassesContent;
        }
        if ((i & 2) != 0) {
            mmdpDocumentCommon = addPassesDynamicContent.commonDocument;
        }
        return addPassesDynamicContent.copy(mmdpDocumentAddPassesScreen, mmdpDocumentCommon);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MmdpDocumentAddPassesScreen getAddPassesContent() {
        return this.addPassesContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MmdpDocumentCommon getCommonDocument() {
        return this.commonDocument;
    }

    @NotNull
    public final AddPassesDynamicContent copy(@NotNull MmdpDocumentAddPassesScreen addPassesContent, @NotNull MmdpDocumentCommon commonDocument) {
        Intrinsics.checkNotNullParameter(addPassesContent, "addPassesContent");
        Intrinsics.checkNotNullParameter(commonDocument, "commonDocument");
        return new AddPassesDynamicContent(addPassesContent, commonDocument);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddPassesDynamicContent)) {
            return false;
        }
        AddPassesDynamicContent addPassesDynamicContent = (AddPassesDynamicContent) other;
        return Intrinsics.areEqual(this.addPassesContent, addPassesDynamicContent.addPassesContent) && Intrinsics.areEqual(this.commonDocument, addPassesDynamicContent.commonDocument);
    }

    @NotNull
    public final MmdpDocumentAddPassesScreen getAddPassesContent() {
        return this.addPassesContent;
    }

    @NotNull
    public final MmdpDocumentCommon getCommonDocument() {
        return this.commonDocument;
    }

    public int hashCode() {
        return (this.addPassesContent.hashCode() * 31) + this.commonDocument.hashCode();
    }

    @NotNull
    public String toString() {
        return "AddPassesDynamicContent(addPassesContent=" + this.addPassesContent + ", commonDocument=" + this.commonDocument + ")";
    }
}
