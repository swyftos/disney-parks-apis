package com.disney.wdpro.photopasslib.repository;

import com.disney.wdpro.photopass.services.apiclient.LexVASApiClient;
import com.disney.wdpro.photopass.services.model.LexVASTicket;
import com.disney.wdpro.photopasscommons.ext.m;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/photopasslib/repository/LexVASManagerImpl;", "Lcom/disney/wdpro/photopasslib/repository/LexVASManager;", "Lcom/disney/wdpro/photopass/services/apiclient/LexVASApiClient;", "lexVASApiClient", "<init>", "(Lcom/disney/wdpro/photopass/services/apiclient/LexVASApiClient;)V", "Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopass/services/model/LexVASTicket;", "fetchLexVASTicket", "()Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopass/services/apiclient/LexVASApiClient;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LexVASManagerImpl implements LexVASManager {
    public static final int $stable = 8;

    @NotNull
    private final LexVASApiClient lexVASApiClient;

    @Inject
    public LexVASManagerImpl(@NotNull LexVASApiClient lexVASApiClient) {
        Intrinsics.checkNotNullParameter(lexVASApiClient, "lexVASApiClient");
        this.lexVASApiClient = lexVASApiClient;
    }

    @Override // com.disney.wdpro.photopasslib.repository.LexVASManager
    @NotNull
    public m<LexVASTicket> fetchLexVASTicket() {
        try {
            LexVASTicket lexVASTicketFetchLexVASTickets = this.lexVASApiClient.fetchLexVASTickets();
            return lexVASTicketFetchLexVASTickets != null ? new m.c(lexVASTicketFetchLexVASTickets) : new m.a((Object) null, new Throwable("Invalid lex vas ticket"), 1, (DefaultConstructorMarker) null);
        } catch (Throwable th) {
            th.getMessage();
            return new m.a((Object) null, th, 1, (DefaultConstructorMarker) null);
        }
    }
}
