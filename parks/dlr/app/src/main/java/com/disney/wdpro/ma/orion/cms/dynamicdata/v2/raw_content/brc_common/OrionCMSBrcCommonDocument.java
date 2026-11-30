package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.brc_common;

import com.disney.wdpro.ma.assets.adapter.MAAssetDocument;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/brc_common/OrionCMSBrcCommonDocument;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "version", "", "productSegmentations", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/brc_common/OrionBrcCommonRawContent;", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getVersion", "()Ljava/lang/String;", "getProductSegmentations", "()Ljava/util/Map;", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionCMSBrcCommonDocument extends MAAssetDocument implements MagicAccessDocumentValidation {

    @Nullable
    private final Map<String, OrionBrcCommonRawContent> productSegmentations;

    @NotNull
    private final String version;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrionCMSBrcCommonDocument(@NotNull String str, @Nullable Map<String, OrionBrcCommonRawContent> map) {
        super((Map) null, (Map) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(str, "version");
        this.version = str;
        this.productSegmentations = map;
    }

    @Nullable
    public final Map<String, OrionBrcCommonRawContent> getProductSegmentations() {
        return this.productSegmentations;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        return this.productSegmentations == null ? new MagicAccessDocumentValidation.ValidationResult.Failed("productSegmentations") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }
}
