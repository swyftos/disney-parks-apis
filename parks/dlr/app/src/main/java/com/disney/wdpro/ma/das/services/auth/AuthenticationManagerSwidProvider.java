package com.disney.wdpro.ma.das.services.auth;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuthProvider;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/das/services/auth/AuthenticationManagerSwidProvider;", "Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuthProvider;", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/f;)V", "", "getGuestSwid", "()Ljava/lang/String;", "getAccessToken", "Lcom/disney/wdpro/httpclient/authentication/f;", "ma-das-services_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class AuthenticationManagerSwidProvider implements DisneyMagicAccessAuthProvider {

    @NotNull
    private final f authenticationManager;

    @Inject
    public AuthenticationManagerSwidProvider(@NotNull f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        this.authenticationManager = fVar;
    }

    @Nullable
    public String getAccessToken() {
        return null;
    }

    @Nullable
    public String getGuestSwid() {
        return this.authenticationManager.getUserSwid();
    }
}
