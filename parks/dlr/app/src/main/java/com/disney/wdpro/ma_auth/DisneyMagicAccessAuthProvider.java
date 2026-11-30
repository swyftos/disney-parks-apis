package com.disney.wdpro.ma_auth;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuthProvider;", "", "getGuestSwid", "", "getAccessToken", "ma-auth_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DisneyMagicAccessAuthProvider {
    @Nullable
    String getAccessToken();

    @Nullable
    String getGuestSwid();
}
