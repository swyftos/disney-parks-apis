package com.disney.wdpro.ma.support.couchbase_styles;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.couchbase_styles.model.MATextStyle;
import com.disney.wdpro.ma.support.couchbase_styles.model.raw.MARawStylesContent;
import com.disney.wdpro.ma.support.couchbase_styles.model.raw.MARawTextStyle;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\r\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase_styles/MADynamicDataTextStylesContentRepository;", "Lcom/disney/wdpro/ma/support/couchbase_styles/MATextStylesContentRepository;", "stylesDynamicDataDAO", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/support/couchbase_styles/model/raw/MARawStylesContent;", "mapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/support/couchbase_styles/model/raw/MARawTextStyle;", "Lcom/disney/wdpro/ma/support/couchbase_styles/model/MATextStyle;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "get", "Lkotlin/Result;", "styleId", "", "get-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ma-couchbase-styles_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MADynamicDataTextStylesContentRepository implements MATextStylesContentRepository {

    @NotNull
    private final ModelMapper<MARawTextStyle, MATextStyle> mapper;

    @NotNull
    private final MagicAccessDynamicData<MARawStylesContent> stylesDynamicDataDAO;

    public MADynamicDataTextStylesContentRepository(@NotNull MagicAccessDynamicData<MARawStylesContent> magicAccessDynamicData, @NotNull ModelMapper<MARawTextStyle, MATextStyle> modelMapper) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "stylesDynamicDataDAO");
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        this.stylesDynamicDataDAO = magicAccessDynamicData;
        this.mapper = modelMapper;
    }

    @Override // com.disney.wdpro.ma.support.couchbase_styles.MATextStylesContentRepository
    @Nullable
    /* JADX INFO: renamed from: get-gIAlu-s, reason: not valid java name */
    public Object mo2getgIAlus(@NotNull String str, @NotNull Continuation<? super Result<MATextStyle>> continuation) {
        try {
            Result.Companion companion = Result.Companion;
            MARawStylesContent document = this.stylesDynamicDataDAO.getDocument();
            if (document == null) {
                throw new MagicAccessDocumentNotFoundException(this.stylesDynamicDataDAO.getDocumentId(), null, 2, null);
            }
            Map<String, MARawTextStyle> textStyling = document.getTextStyling();
            if (textStyling == null) {
                throw new MagicAccessDocumentFieldsNotFoundException(this.stylesDynamicDataDAO.getDocumentId(), "textStyling", null, 4, null);
            }
            MARawTextStyle mARawTextStyle = textStyling.get(str);
            if (mARawTextStyle != null) {
                return Result.constructor-impl((MATextStyle) this.mapper.map(mARawTextStyle));
            }
            throw new MATextStyleNotFoundException(str, this.stylesDynamicDataDAO.getDocumentId());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
