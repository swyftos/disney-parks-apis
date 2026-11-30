package com.disney.wdpro.ma.detail.ui.errors;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/errors/MADetailErrorModule;", "", "<init>", "()V", "provideErrorBannersContentRepository", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrorMessageContentRepository;", "errorMessageContent", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrorMessageContentRepositoryImpl;", "provideErrorBannersContentRepository$ma_detail_ui_release", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MADetailErrorModule {
    @NotNull
    public final MADetailsErrorMessageContentRepository provideErrorBannersContentRepository$ma_detail_ui_release(@NotNull MADetailsErrorMessageContentRepositoryImpl errorMessageContent) {
        Intrinsics.checkNotNullParameter(errorMessageContent, "errorMessageContent");
        return errorMessageContent;
    }
}
