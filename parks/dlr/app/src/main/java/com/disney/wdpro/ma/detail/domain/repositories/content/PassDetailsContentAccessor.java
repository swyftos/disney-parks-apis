package com.disney.wdpro.ma.detail.domain.repositories.content;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSCommon;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.detail.cms.dynamicdata.di.MADetailDynamicDataScope;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0012\b\u0001\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tR\u0018\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsContentAccessor;", "", "dynamicData", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDocument;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDynamicData;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "getUnknownResortGuestText", "", "getMultipleExperiencesText", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class PassDetailsContentAccessor {

    @NotNull
    private final MagicAccessDynamicData<MADetailCMSDocument> dynamicData;

    @Inject
    public PassDetailsContentAccessor(@MADetailDynamicDataScope @NotNull MagicAccessDynamicData<MADetailCMSDocument> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicData");
        this.dynamicData = magicAccessDynamicData;
    }

    @NotNull
    public final String getMultipleExperiencesText() {
        Map<String, MADetailCMSLabelInfo> experienceTypes;
        MADetailCMSLabelInfo mADetailCMSLabelInfo;
        String experienceTitle;
        MADetailCMSDocument mADetailCMSDocument = (MADetailCMSDocument) this.dynamicData.getDocument();
        return (mADetailCMSDocument == null || (experienceTypes = mADetailCMSDocument.getExperienceTypes()) == null || (mADetailCMSLabelInfo = experienceTypes.get(MADetailCMSLabelInfo.OTHER)) == null || (experienceTitle = mADetailCMSLabelInfo.getExperienceTitle()) == null) ? "Multiple Experiences" : experienceTitle;
    }

    @NotNull
    public final String getUnknownResortGuestText() {
        MADetailCMSCommon common;
        MADetailCMSDocument mADetailCMSDocument = (MADetailCMSDocument) this.dynamicData.getDocument();
        String unknownResortGuest = (mADetailCMSDocument == null || (common = mADetailCMSDocument.getCommon()) == null) ? null : common.getUnknownResortGuest();
        return unknownResortGuest == null ? "" : unknownResortGuest;
    }
}
