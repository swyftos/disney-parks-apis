package com.disney.wdpro.mmdp.data.repositories.content.manage;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentCommon;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentManagePassesScreen;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/content/manage/MmdpManagePassesDynamicContent;", "", "commonDocument", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentCommon;", "managePassesDocument", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentManagePassesScreen;", "<init>", "(Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentCommon;Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentManagePassesScreen;)V", "getCommonDocument", "()Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentCommon;", "getManagePassesDocument", "()Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentManagePassesScreen;", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpManagePassesDynamicContent {

    @NotNull
    private final MmdpDocumentCommon commonDocument;

    @NotNull
    private final MmdpDocumentManagePassesScreen managePassesDocument;

    public MmdpManagePassesDynamicContent(@NotNull MmdpDocumentCommon mmdpDocumentCommon, @NotNull MmdpDocumentManagePassesScreen mmdpDocumentManagePassesScreen) {
        Intrinsics.checkNotNullParameter(mmdpDocumentCommon, "commonDocument");
        Intrinsics.checkNotNullParameter(mmdpDocumentManagePassesScreen, "managePassesDocument");
        this.commonDocument = mmdpDocumentCommon;
        this.managePassesDocument = mmdpDocumentManagePassesScreen;
    }

    public static /* synthetic */ MmdpManagePassesDynamicContent copy$default(MmdpManagePassesDynamicContent mmdpManagePassesDynamicContent, MmdpDocumentCommon mmdpDocumentCommon, MmdpDocumentManagePassesScreen mmdpDocumentManagePassesScreen, int i, Object obj) {
        if ((i & 1) != 0) {
            mmdpDocumentCommon = mmdpManagePassesDynamicContent.commonDocument;
        }
        if ((i & 2) != 0) {
            mmdpDocumentManagePassesScreen = mmdpManagePassesDynamicContent.managePassesDocument;
        }
        return mmdpManagePassesDynamicContent.copy(mmdpDocumentCommon, mmdpDocumentManagePassesScreen);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MmdpDocumentCommon getCommonDocument() {
        return this.commonDocument;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MmdpDocumentManagePassesScreen getManagePassesDocument() {
        return this.managePassesDocument;
    }

    @NotNull
    public final MmdpManagePassesDynamicContent copy(@NotNull MmdpDocumentCommon commonDocument, @NotNull MmdpDocumentManagePassesScreen managePassesDocument) {
        Intrinsics.checkNotNullParameter(commonDocument, "commonDocument");
        Intrinsics.checkNotNullParameter(managePassesDocument, "managePassesDocument");
        return new MmdpManagePassesDynamicContent(commonDocument, managePassesDocument);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpManagePassesDynamicContent)) {
            return false;
        }
        MmdpManagePassesDynamicContent mmdpManagePassesDynamicContent = (MmdpManagePassesDynamicContent) other;
        return Intrinsics.areEqual(this.commonDocument, mmdpManagePassesDynamicContent.commonDocument) && Intrinsics.areEqual(this.managePassesDocument, mmdpManagePassesDynamicContent.managePassesDocument);
    }

    @NotNull
    public final MmdpDocumentCommon getCommonDocument() {
        return this.commonDocument;
    }

    @NotNull
    public final MmdpDocumentManagePassesScreen getManagePassesDocument() {
        return this.managePassesDocument;
    }

    public int hashCode() {
        return (this.commonDocument.hashCode() * 31) + this.managePassesDocument.hashCode();
    }

    @NotNull
    public String toString() {
        return "MmdpManagePassesDynamicContent(commonDocument=" + this.commonDocument + ", managePassesDocument=" + this.managePassesDocument + ")";
    }
}
