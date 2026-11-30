package com.disney.wdpro.ma.detail.cms.dynamicdata;

import com.disney.wdpro.ma.assets.adapter.MAAssetDocument;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002By\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u001f\u001a\u00020 H\u0016R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDocument;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "version", "", "name", "assets", "", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset;", "experienceTypes", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSLabelInfo;", "common", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSCommon;", "redemption", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSRedemption;", MADetailCMSLabelInfo.RHB, "details", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSCommon;Ljava/util/Map;Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSCommon;Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDetails;)V", "getVersion", "()Ljava/lang/String;", "getName", "getExperienceTypes", "()Ljava/util/Map;", "getCommon", "()Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSCommon;", "getRedemption", "getRhb", "getDetails", "()Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDetails;", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "ma-detail-cms_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MADetailCMSDocument extends MAAssetDocument implements MagicAccessDocumentValidation {

    @NotNull
    private final MADetailCMSCommon common;

    @Nullable
    private final MADetailCMSDetails details;

    @Nullable
    private final Map<String, MADetailCMSLabelInfo> experienceTypes;

    @Nullable
    private final String name;

    @Nullable
    private final Map<String, MADetailCMSRedemption> redemption;

    @Nullable
    private final MADetailCMSCommon rhb;

    @Nullable
    private final String version;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MADetailCMSDocument(@Nullable String str, @Nullable String str2, @Nullable Map<String, ? extends MAAssetDocument.MACouchbaseAsset> map, @Nullable Map<String, MADetailCMSLabelInfo> map2, @NotNull MADetailCMSCommon mADetailCMSCommon, @Nullable Map<String, MADetailCMSRedemption> map3, @Nullable MADetailCMSCommon mADetailCMSCommon2, @Nullable MADetailCMSDetails mADetailCMSDetails) {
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

    @NotNull
    public final MADetailCMSCommon getCommon() {
        return this.common;
    }

    @Nullable
    public final MADetailCMSDetails getDetails() {
        return this.details;
    }

    @Nullable
    public final Map<String, MADetailCMSLabelInfo> getExperienceTypes() {
        return this.experienceTypes;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Map<String, MADetailCMSRedemption> getRedemption() {
        return this.redemption;
    }

    @Nullable
    public final MADetailCMSCommon getRhb() {
        return this.rhb;
    }

    @Nullable
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        return MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }
}
