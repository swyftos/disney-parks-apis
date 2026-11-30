package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_media;

import com.disney.wdpro.ma.assets.adapter.MAAssetDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_media.AssetsRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_media.ConfirmRawData;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR!\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_media/OrionCMSPremierMediaDocument;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "confirm", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_media/ConfirmRawData;", "paymentCardAssets", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_media/AssetsRawData;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_media/ConfirmRawData;Ljava/util/Map;)V", "getConfirm", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_media/ConfirmRawData;", "getPaymentCardAssets", "()Ljava/util/Map;", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionCMSPremierMediaDocument extends MAAssetDocument implements MagicAccessDocumentValidation {

    @Nullable
    private final ConfirmRawData confirm;

    @Nullable
    private final Map<String, AssetsRawData> paymentCardAssets;

    public OrionCMSPremierMediaDocument(@Nullable ConfirmRawData confirmRawData, @Nullable Map<String, AssetsRawData> map) {
        super((Map) null, (Map) null, 2, (DefaultConstructorMarker) null);
        this.confirm = confirmRawData;
        this.paymentCardAssets = map;
    }

    @Nullable
    public final ConfirmRawData getConfirm() {
        return this.confirm;
    }

    @Nullable
    public final Map<String, AssetsRawData> getPaymentCardAssets() {
        return this.paymentCardAssets;
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        return MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }
}
