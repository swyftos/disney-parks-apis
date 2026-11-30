package com.disney.wdpro.ma.detail.cms.dynamicdata;

import com.disney.wdpro.ma.assets.adapter.MAAssetDocument;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002By\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u001f\u001a\u00020 H\u0016R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDocument;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "version", "", "name", "assets", "", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset;", "experienceTypes", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSLabelInfo;", "common", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSCommon;", "redemption", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSRedemption;", MADetailCMSLabelInfo.RHB, "details", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSCommon;Ljava/util/Map;Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSCommon;Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDetails;)V", "getVersion", "()Ljava/lang/String;", "getName", "getExperienceTypes", "()Ljava/util/Map;", "getCommon", "()Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSCommon;", "getRedemption", "getRhb", "getDetails", "()Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDetails;", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "ma-detail-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MADetailCMSDocument extends MAAssetDocument implements MagicAccessDocumentValidation {
    private final MADetailCMSCommon common;
    private final MADetailCMSDetails details;
    private final Map<String, MADetailCMSLabelInfo> experienceTypes;
    private final String name;
    private final Map<String, MADetailCMSRedemption> redemption;
    private final MADetailCMSCommon rhb;
    private final String version;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MADetailCMSDocument(String str, String str2, Map<String, ? extends MAAssetDocument.MACouchbaseAsset> map, Map<String, MADetailCMSLabelInfo> map2, MADetailCMSCommon mADetailCMSCommon, Map<String, MADetailCMSRedemption> map3, MADetailCMSCommon mADetailCMSCommon2, MADetailCMSDetails mADetailCMSDetails) {
        super(map, (Map) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(mADetailCMSCommon, "common");
        this.version = str;
        this.name = str2;
        this.experienceTypes = map2;
        this.common = mADetailCMSCommon;
        this.redemption = map3;
        this.rhb = mADetailCMSCommon2;
        this.details = mADetailCMSDetails;
    }

    public final MADetailCMSCommon getCommon() {
        return this.common;
    }

    public final MADetailCMSDetails getDetails() {
        return this.details;
    }

    public final Map<String, MADetailCMSLabelInfo> getExperienceTypes() {
        return this.experienceTypes;
    }

    public final String getName() {
        return this.name;
    }

    public final Map<String, MADetailCMSRedemption> getRedemption() {
        return this.redemption;
    }

    public final MADetailCMSCommon getRhb() {
        return this.rhb;
    }

    public final String getVersion() {
        return this.version;
    }

    public MagicAccessDocumentValidation.ValidationResult isValid() {
        return MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }
}
