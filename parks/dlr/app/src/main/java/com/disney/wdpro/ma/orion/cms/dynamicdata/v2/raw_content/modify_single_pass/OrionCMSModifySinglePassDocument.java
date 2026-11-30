package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.modify_single_pass;

import com.disney.wdpro.ma.assets.adapter.MAAssetDocument;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_single_pass/OrionCMSModifySinglePassDocument;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "beforeWeGetStarted", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_single_pass/BeforeWeGetStarted;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_single_pass/BeforeWeGetStarted;)V", "getBeforeWeGetStarted", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_single_pass/BeforeWeGetStarted;", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionCMSModifySinglePassDocument extends MAAssetDocument implements MagicAccessDocumentValidation {

    @Nullable
    private final BeforeWeGetStarted beforeWeGetStarted;

    public OrionCMSModifySinglePassDocument(@Nullable BeforeWeGetStarted beforeWeGetStarted) {
        super((Map) null, (Map) null, 2, (DefaultConstructorMarker) null);
        this.beforeWeGetStarted = beforeWeGetStarted;
    }

    @Nullable
    public final BeforeWeGetStarted getBeforeWeGetStarted() {
        return this.beforeWeGetStarted;
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        return MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }
}
