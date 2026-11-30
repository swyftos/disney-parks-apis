package com.disney.wdpro.hawkeye.cms.validator;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yr.l;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u000bj\b\u0012\u0004\u0012\u00020\u0002`\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/hawkeye/cms/validator/d;", "Ltq/b;", "Lcom/disney/wdpro/hawkeye/cms/validator/a;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lyr/l;", "dynamicData", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lyr/a;", "mapper", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getContent", "()Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d implements tq.b<HawkeyeValidatorContent> {

    @NotNull
    private final MagicAccessDynamicData<l> dynamicData;

    @NotNull
    private final ModelMapper<yr.a, HawkeyeValidatorContent> mapper;

    @Inject
    public d(@NotNull MagicAccessDynamicData<l> magicAccessDynamicData, @NotNull ModelMapper<yr.a, HawkeyeValidatorContent> modelMapper) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicData");
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        this.dynamicData = magicAccessDynamicData;
        this.mapper = modelMapper;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // tq.b
    @NotNull
    public Result<HawkeyeValidatorContent> getContent() throws NoWhenBranchMatchedException {
        l lVar = (l) this.dynamicData.getDocument();
        if (lVar == null) {
            return new Result.Failure(new MagicAccessDocumentNotFoundException(this.dynamicData.getDocumentId(), (String) null, 2, (DefaultConstructorMarker) null));
        }
        yr.a scanTab = lVar.getScanTab();
        if (scanTab == null) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicData.getDocumentId(), "scanTab", (String) null, 4, (DefaultConstructorMarker) null));
        }
        MagicAccessDocumentValidation.ValidationResult.Failed failedIsValid = scanTab.isValid();
        if (Intrinsics.areEqual(failedIsValid, MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE)) {
            return new Result.Success(this.mapper.map(scanTab));
        }
        if (failedIsValid instanceof MagicAccessDocumentValidation.ValidationResult.Failed) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicData.getDocumentId(), failedIsValid.getMissingFields().toString(), (String) null, 4, (DefaultConstructorMarker) null));
        }
        throw new NoWhenBranchMatchedException();
    }
}
