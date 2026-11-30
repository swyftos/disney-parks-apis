package com.disney.wdpro.photopass.services.apiclient;

import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.photopass.services.model.LexVASTicket;
import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes34.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopass/services/apiclient/LexVASApiClient;", "Lcom/disney/wdpro/midichlorian/CacheContextModifier;", "fetchLexVASTickets", "Lcom/disney/wdpro/photopass/services/model/LexVASTicket;", "photopass-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface LexVASApiClient extends CacheContextModifier<LexVASApiClient> {
    @Nullable
    LexVASTicket fetchLexVASTickets() throws IOException;
}
