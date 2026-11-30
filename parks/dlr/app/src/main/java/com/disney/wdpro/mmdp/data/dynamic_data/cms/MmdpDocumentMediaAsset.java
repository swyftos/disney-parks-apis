package com.disney.wdpro.mmdp.data.dynamic_data.cms;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentMediaAsset;", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation;", "id", "", "urlTemplate", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getUrlTemplate", "getType", "isValid", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation$ValidationResult;", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpDocumentMediaAsset implements MmdpDocumentValidation {

    @Nullable
    private final String id;

    @Nullable
    private final String type;

    @Nullable
    private final String urlTemplate;

    public MmdpDocumentMediaAsset(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.id = str;
        this.urlTemplate = str2;
        this.type = str3;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final String getUrlTemplate() {
        return this.urlTemplate;
    }

    @Override // com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation
    @NotNull
    public MmdpDocumentValidation.ValidationResult isValid() {
        String str = this.id;
        if (str == null || str.length() == 0) {
            return new MmdpDocumentValidation.ValidationResult.Failed("id");
        }
        String str2 = this.urlTemplate;
        if (str2 == null || str2.length() == 0) {
            return new MmdpDocumentValidation.ValidationResult.Failed("urlTemplate");
        }
        String str3 = this.type;
        return (str3 == null || str3.length() == 0) ? new MmdpDocumentValidation.ValidationResult.Failed("type") : MmdpDocumentValidation.ValidationResult.Successful.INSTANCE;
    }
}
