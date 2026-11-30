package com.disney.wdpro.eservices_ui.commons.business;

import com.disney.wdpro.eservices_ui.commons.dto.ResortCards;
import java.io.IOException;
import kotlin.Metadata;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/business/ResortCardsApiClient;", "", "Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/eservices_ui/commons/dto/ResortCards;", "fetchResortCards", "()Lkotlinx/coroutines/w0;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ResortCardsApiClient {
    @NotNull
    w0<ResortCards> fetchResortCards() throws IOException;
}
