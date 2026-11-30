package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content;

import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContent;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B)\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016R!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionCMSEncryptionDocument;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_PLURAL_SUFFIX_PLURAL, "", "", "sVersion", "<init>", "(Ljava/util/Map;Ljava/lang/String;)V", "getS", "()Ljava/util/Map;", "getSVersion", "()Ljava/lang/String;", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionCMSEncryptionDocument implements MagicAccessDocumentValidation {

    @Nullable
    private final Map<String, String> s;

    @Nullable
    private final String sVersion;

    public OrionCMSEncryptionDocument(@Nullable Map<String, String> map, @Nullable String str) {
        this.s = map;
        this.sVersion = str;
    }

    @Nullable
    public final Map<String, String> getS() {
        return this.s;
    }

    @Nullable
    public final String getSVersion() {
        return this.sVersion;
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        Map<String, String> map = this.s;
        if (map == null || map.isEmpty()) {
            return new MagicAccessDocumentValidation.ValidationResult.Failed("'s' Public Key is missing");
        }
        String str = this.sVersion;
        return (str == null || str.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("sVersion is empty") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }
}
