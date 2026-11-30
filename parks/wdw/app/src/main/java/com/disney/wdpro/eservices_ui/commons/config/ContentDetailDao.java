package com.disney.wdpro.eservices_ui.commons.config;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.eservices_ui.commons.dto.ContentDetailEntity;
import com.disney.wdpro.eservices_ui.commons.dto.ContentDetailWithCtaLabels;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H§@¢\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\bH§@¢\u0006\u0002\u0010\rJ\u001c\u0010\u000e\u001a\u00020\u000b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H§@¢\u0006\u0002\u0010\tJ\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u000bH§@¢\u0006\u0002\u0010\u0012J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H'J\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\bH'¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/config/ContentDetailDao;", "", "<init>", "()V", "insertContentDetails", "", "", "contentDetails", "Lcom/disney/wdpro/eservices_ui/commons/dto/ContentDetailEntity;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteContentDetail", "", "contentDetailEntity", "(Lcom/disney/wdpro/eservices_ui/commons/dto/ContentDetailEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteContentDetails", "getResortCardsWithCtaLabels", "Lcom/disney/wdpro/eservices_ui/commons/dto/ContentDetailWithCtaLabels;", CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID, "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getContentDetails", "insertContentDetail", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ContentDetailDao {
    @Nullable
    public abstract Object deleteContentDetail(@NotNull ContentDetailEntity contentDetailEntity, @NotNull Continuation<? super Integer> continuation);

    @Nullable
    public abstract Object deleteContentDetails(@NotNull List<ContentDetailEntity> list, @NotNull Continuation<? super Integer> continuation);

    @NotNull
    public abstract List<ContentDetailEntity> getContentDetails();

    @Nullable
    public abstract Object getResortCardsWithCtaLabels(int i, @NotNull Continuation<? super ContentDetailWithCtaLabels> continuation);

    public abstract long insertContentDetail(@NotNull ContentDetailEntity contentDetailEntity);

    @Nullable
    public abstract Object insertContentDetails(@NotNull List<ContentDetailEntity> list, @NotNull Continuation<? super List<Long>> continuation) throws Exception;
}
