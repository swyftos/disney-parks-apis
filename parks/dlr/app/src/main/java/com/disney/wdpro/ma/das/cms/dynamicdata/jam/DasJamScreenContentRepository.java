package com.disney.wdpro.ma.das.cms.dynamicdata.jam;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.JamDocument;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B3\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00020\rj\b\u0012\u0004\u0012\u00020\u0002`\u000eH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContentRepository;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContent;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasCMSDocument;", "dynamicDataDao", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/JamDocument;", "mapper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getScreenContent", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/analytics/o;", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasJamScreenContentRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasJamScreenContentRepository.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContentRepository\n+ 2 DasPrimarySelectionScreenContentRepository.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/primary_selection/DasPrimarySelectionScreenContentRepositoryKt\n*L\n1#1,60:1\n59#2,5:61\n*S KotlinDebug\n*F\n+ 1 DasJamScreenContentRepository.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContentRepository\n*L\n28#1:61,5\n*E\n"})
public final class DasJamScreenContentRepository implements MAScreenContentSuspendRepository<DasJamScreenContent> {

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MagicAccessDynamicData<DasCMSDocument> dynamicDataDao;

    @NotNull
    private final ModelMapper<JamDocument, DasJamScreenContent> mapper;

    @Inject
    public DasJamScreenContentRepository(@NotNull MagicAccessDynamicData<DasCMSDocument> magicAccessDynamicData, @NotNull ModelMapper<JamDocument, DasJamScreenContent> modelMapper, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicDataDao");
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.dynamicDataDao = magicAccessDynamicData;
        this.mapper = modelMapper;
        this.crashHelper = oVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public Object getScreenContent(@NotNull Continuation<? super Result<DasJamScreenContent>> continuation) throws NoWhenBranchMatchedException {
        o oVar = this.crashHelper;
        try {
            DasCMSDocument dasCMSDocument = (DasCMSDocument) this.dynamicDataDao.getDocument();
            if (dasCMSDocument == null) {
                return new Result.Failure(new MagicAccessDocumentNotFoundException(this.dynamicDataDao.getDocumentId(), (String) null, 2, (DefaultConstructorMarker) null));
            }
            JamDocument jam = dasCMSDocument.getJam();
            if (jam == null) {
                return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "jam", (String) null, 4, (DefaultConstructorMarker) null));
            }
            MagicAccessDocumentValidation.ValidationResult.Failed failedIsValid = jam.isValid();
            if (!Intrinsics.areEqual(failedIsValid, MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE)) {
                if (!(failedIsValid instanceof MagicAccessDocumentValidation.ValidationResult.Failed)) {
                    throw new NoWhenBranchMatchedException();
                }
                this.crashHelper.recordHandledException(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), failedIsValid.getMissingFields().toString(), (String) null, 4, (DefaultConstructorMarker) null));
            }
            return new Result.Success(this.mapper.map(jam));
        } catch (Exception e) {
            oVar.recordHandledException(e);
            return new Result.Failure(e);
        }
    }
}
