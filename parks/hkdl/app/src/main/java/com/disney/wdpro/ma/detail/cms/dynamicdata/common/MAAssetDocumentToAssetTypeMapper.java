package com.disney.wdpro.ma.detail.cms.dynamicdata.common;

import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.assets.adapter.di.MADefaultPeptasiaIconSize;
import com.disney.wdpro.ma.assets.adapter.di.MADefaultUrlImagePlaceholder;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.detail.cms.dynamicdata.di.MADetailDynamicDataScope;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.google.common.base.m;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BC\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0001\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/detail/cms/dynamicdata/common/MAAssetDocumentToAssetTypeMapper;", "Lcom/disney/wdpro/ma/assets/adapter/MADefaultAssetDocumentToAssetTypeMapper;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDocument;", "Lqm/n;", "crashHelper", "Lcom/google/common/base/m;", "", "placeholderImage", "", "defaultPeptasiaIconSize", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "defaultVideoLoopMode", "", "deviceDpi", "<init>", "(Lqm/n;Lcom/google/common/base/m;Lcom/google/common/base/m;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;Ljava/lang/String;)V", "ma-detail-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAAssetDocumentToAssetTypeMapper extends MADefaultAssetDocumentToAssetTypeMapper<MADetailCMSDocument> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MAAssetDocumentToAssetTypeMapper(n nVar, @MADefaultUrlImagePlaceholder m<Integer> mVar, @MADefaultPeptasiaIconSize m<Float> mVar2, @MADetailDynamicDataScope MAAssetType.MAVideoLoopMode mAVideoLoopMode, String str) {
        super(nVar, mVar.d() ? (Integer) mVar.c() : null, mVar2.d() ? (Float) mVar2.c() : null, mAVideoLoopMode, str);
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        Intrinsics.checkNotNullParameter(mVar, "placeholderImage");
        Intrinsics.checkNotNullParameter(mVar2, "defaultPeptasiaIconSize");
        Intrinsics.checkNotNullParameter(mAVideoLoopMode, "defaultVideoLoopMode");
        Intrinsics.checkNotNullParameter(str, "deviceDpi");
    }
}
