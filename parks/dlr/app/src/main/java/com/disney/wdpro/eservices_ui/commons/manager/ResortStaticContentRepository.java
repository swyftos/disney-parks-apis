package com.disney.wdpro.eservices_ui.commons.manager;

import com.disney.wdpro.eservices_ui.commons.dto.ContentDetailWithCtaLabels;
import com.disney.wdpro.eservices_ui.commons.dto.DatabaseInfoEntity;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\nJ\u0018\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH¦@¢\u0006\u0002\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/manager/ResortStaticContentRepository;", "", "fetchResortCard", "Lkotlin/Pair;", "Lcom/disney/wdpro/eservices_ui/commons/dto/ContentDetailWithCtaLabels;", "Ljava/util/Date;", "facilityId", "", "state", "", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateResortCard", "", "databaseInfo", "Lcom/disney/wdpro/eservices_ui/commons/dto/DatabaseInfoEntity;", "(Lcom/disney/wdpro/eservices_ui/commons/dto/DatabaseInfoEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ResortStaticContentRepository {
    @Nullable
    Object fetchResortCard(long j, @NotNull String str, @NotNull Continuation<? super Pair<ContentDetailWithCtaLabels, ? extends Date>> continuation);

    @Nullable
    Object updateResortCard(@Nullable DatabaseInfoEntity databaseInfoEntity, @NotNull Continuation<? super Unit> continuation);
}
