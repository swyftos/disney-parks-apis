package xr;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ms.HawkeyeRawAdmissionTabBarContent;
import ms.HawkeyeTabBarProductTypesContent;
import ms.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u000bj\b\u0012\u0004\u0012\u00020\u0002`\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0010¨\u0006\u0011"}, d2 = {"Lxr/b;", "Lhr/b;", "Lks/b;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lms/l;", "dynamicData", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lms/g;", "modelMapper", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getContent", "()Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements hr.b<ks.b> {

    @NotNull
    private final MagicAccessDynamicData<l> dynamicData;

    @NotNull
    private final ModelMapper<HawkeyeRawAdmissionTabBarContent, ks.b> modelMapper;

    public b(@NotNull MagicAccessDynamicData<l> magicAccessDynamicData, @NotNull ModelMapper<HawkeyeRawAdmissionTabBarContent, ks.b> modelMapper) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicData");
        Intrinsics.checkNotNullParameter(modelMapper, "modelMapper");
        this.dynamicData = magicAccessDynamicData;
        this.modelMapper = modelMapper;
    }

    @Override // hr.b
    @NotNull
    public Result<ks.b> getContent() {
        l lVar = (l) this.dynamicData.getDocument();
        if (lVar == null) {
            return new Result.Failure(new hr.a());
        }
        MagicAccessDocumentValidation.ValidationResult.Failed failedIsValid = lVar.isValid();
        if (failedIsValid instanceof MagicAccessDocumentValidation.ValidationResult.Failed) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicData.getDocumentId(), failedIsValid.getMissingFields().toString(), (String) null, 4, (DefaultConstructorMarker) null));
        }
        HawkeyeTabBarProductTypesContent productTypes = lVar.getProductTypes();
        if (productTypes == null) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicData.getDocumentId(), "productTypes", (String) null, 4, (DefaultConstructorMarker) null));
        }
        HawkeyeRawAdmissionTabBarContent admissionCard = productTypes.getAdmissionCard();
        return admissionCard != null ? new Result.Success(this.modelMapper.map(admissionCard)) : new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicData.getDocumentId(), "admissionCard", (String) null, 4, (DefaultConstructorMarker) null));
    }
}
