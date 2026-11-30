package com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.impl;

import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.ErrorResponse;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.MediaProductResponse;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.MagicBandApiClient;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.MagicBandEnvironment;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.x;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B!\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/data/remote/impl/MagicBandApiClientImpl;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/repositories/MagicBandApiClient;", "Lcom/disney/wdpro/httpclient/x;", "client", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/MagicBandEnvironment;", "magicBandPlusEnvironment", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "profileUserInfoManager", "<init>", "(Lcom/disney/wdpro/httpclient/x;Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/MagicBandEnvironment;Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;)V", "", "mediaId", "Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/MediaProductResponse;", "getMagicBandImage", "(Ljava/lang/String;)Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/httpclient/x;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/MagicBandEnvironment;", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class MagicBandApiClientImpl implements MagicBandApiClient {

    @NotNull
    private static final String X_USER_ID = "x-user-id";

    @NotNull
    private final x client;

    @NotNull
    private final MagicBandEnvironment magicBandPlusEnvironment;

    @NotNull
    private final ProfileUserInfoManager profileUserInfoManager;

    @Inject
    public MagicBandApiClientImpl(@NotNull x xVar, @NotNull MagicBandEnvironment magicBandEnvironment, @NotNull ProfileUserInfoManager profileUserInfoManager) {
        Intrinsics.checkNotNullParameter(xVar, "client");
        Intrinsics.checkNotNullParameter(magicBandEnvironment, "magicBandPlusEnvironment");
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        this.client = xVar;
        this.magicBandPlusEnvironment = magicBandEnvironment;
        this.profileUserInfoManager = profileUserInfoManager;
    }

    @Override // com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.MagicBandApiClient
    @NotNull
    public w0<MediaProductResponse> getMagicBandImage(@NotNull String mediaId) {
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        return z.a(x.a.d(this.client.c(this.magicBandPlusEnvironment.getMagicBandPlusUrl(), MediaProductResponse.class), null, 1, null).f(mediaId).t(X_USER_ID, this.profileUserInfoManager.getSwid()).m().d().y(new h.a()).r(ErrorResponse.class).i().c());
    }
}
