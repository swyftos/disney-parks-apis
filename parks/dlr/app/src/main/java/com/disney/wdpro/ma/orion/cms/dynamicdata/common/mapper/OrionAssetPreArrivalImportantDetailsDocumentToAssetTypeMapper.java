package com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.assets.adapter.di.MADefaultPeptasiaIconSize;
import com.disney.wdpro.ma.assets.adapter.di.MADefaultUrlImagePlaceholder;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.OrionCMSPreArrivalImportantDetailsDocument;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.google.common.base.p;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0001\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionAssetPreArrivalImportantDetailsDocumentToAssetTypeMapper;", "Lcom/disney/wdpro/ma/assets/adapter/MADefaultAssetDocumentToAssetTypeMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/OrionCMSPreArrivalImportantDetailsDocument;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/google/common/base/p;", "", "placeholderImage", "", "defaultPeptasiaIconSize", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "defaultVideoLoopMode", "", "deviceDpi", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;Ljava/lang/String;)V", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionAssetPreArrivalImportantDetailsDocumentToAssetTypeMapper extends MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalImportantDetailsDocument> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionAssetPreArrivalImportantDetailsDocumentToAssetTypeMapper(@NotNull o oVar, @MADefaultUrlImagePlaceholder @NotNull p<Integer> pVar, @MADefaultPeptasiaIconSize @NotNull p<Float> pVar2, @NotNull MAAssetType.MAVideoLoopMode mAVideoLoopMode, @NotNull String str) {
        super(oVar, pVar.d() ? (Integer) pVar.c() : null, pVar2.d() ? (Float) pVar2.c() : null, mAVideoLoopMode, str);
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(pVar, "placeholderImage");
        Intrinsics.checkNotNullParameter(pVar2, "defaultPeptasiaIconSize");
        Intrinsics.checkNotNullParameter(mAVideoLoopMode, "defaultVideoLoopMode");
        Intrinsics.checkNotNullParameter(str, "deviceDpi");
    }
}
