package nr;

import as.HawkeyeRawThemesDocument;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B/\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ+\u0010\r\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u000bj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002`\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR&\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0010¨\u0006\u0011"}, d2 = {"Lnr/e;", "Ltq/b;", StringUtils.EMPTY, "Lnr/b;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Las/a;", "dynamicData", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "modelMapper", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getContent", "()Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e implements tq.b<List<? extends HawkeyeLightUpThemeCategory>> {

    @NotNull
    private final MagicAccessDynamicData<HawkeyeRawThemesDocument> dynamicData;

    @NotNull
    private final ModelMapper<HawkeyeRawThemesDocument, List<HawkeyeLightUpThemeCategory>> modelMapper;

    public e(@NotNull MagicAccessDynamicData<HawkeyeRawThemesDocument> magicAccessDynamicData, @NotNull ModelMapper<HawkeyeRawThemesDocument, List<HawkeyeLightUpThemeCategory>> modelMapper) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicData");
        Intrinsics.checkNotNullParameter(modelMapper, "modelMapper");
        this.dynamicData = magicAccessDynamicData;
        this.modelMapper = modelMapper;
    }

    @Override // tq.b
    @NotNull
    public Result<List<? extends HawkeyeLightUpThemeCategory>> getContent() {
        HawkeyeRawThemesDocument hawkeyeRawThemesDocument = (HawkeyeRawThemesDocument) this.dynamicData.getDocument();
        if (hawkeyeRawThemesDocument == null) {
            return new Result.Failure(new tq.a());
        }
        MagicAccessDocumentValidation.ValidationResult.Failed failedIsValid = hawkeyeRawThemesDocument.isValid();
        return failedIsValid instanceof MagicAccessDocumentValidation.ValidationResult.Failed ? new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicData.getDocumentId(), failedIsValid.getMissingFields().toString(), (String) null, 4, (DefaultConstructorMarker) null)) : new Result.Success(this.modelMapper.map(hawkeyeRawThemesDocument));
    }
}
