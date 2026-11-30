package com.disney.wdpro.ma.support.couchbase_styles;

import com.disney.wdpro.ma.support.couchbase_styles.model.MATextStyle;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase_styles/MATextStylesContentRepository;", "", "get", "Lkotlin/Result;", "Lcom/disney/wdpro/ma/support/couchbase_styles/model/MATextStyle;", "styleId", "", "get-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ma-couchbase-styles_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MATextStylesContentRepository {
    @Nullable
    /* JADX INFO: renamed from: get-gIAlu-s */
    Object mo2getgIAlus(@NotNull String str, @NotNull Continuation<? super Result<MATextStyle>> continuation);
}
