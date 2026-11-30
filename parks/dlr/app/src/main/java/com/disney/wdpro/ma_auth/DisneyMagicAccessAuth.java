package com.disney.wdpro.ma_auth;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuth;", "Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuthProvider;", "magicAccessAuthProvider", "swidSanitizer", "Lcom/disney/wdpro/ma_auth/SwidSanitizer;", "<init>", "(Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuthProvider;Lcom/disney/wdpro/ma_auth/SwidSanitizer;)V", "getAccessToken", "", "getGuestSwid", "ma-auth_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisneyMagicAccessAuth.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyMagicAccessAuth.kt\ncom/disney/wdpro/ma_auth/DisneyMagicAccessAuth\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,13:1\n1#2:14\n*E\n"})
public final class DisneyMagicAccessAuth implements DisneyMagicAccessAuthProvider {

    @NotNull
    private final DisneyMagicAccessAuthProvider magicAccessAuthProvider;

    @NotNull
    private final SwidSanitizer swidSanitizer;

    public DisneyMagicAccessAuth(@NotNull DisneyMagicAccessAuthProvider disneyMagicAccessAuthProvider, @NotNull SwidSanitizer swidSanitizer) {
        Intrinsics.checkNotNullParameter(disneyMagicAccessAuthProvider, "magicAccessAuthProvider");
        Intrinsics.checkNotNullParameter(swidSanitizer, "swidSanitizer");
        this.magicAccessAuthProvider = disneyMagicAccessAuthProvider;
        this.swidSanitizer = swidSanitizer;
    }

    @Override // com.disney.wdpro.ma_auth.DisneyMagicAccessAuthProvider
    @Nullable
    public String getAccessToken() {
        return this.magicAccessAuthProvider.getAccessToken();
    }

    @Override // com.disney.wdpro.ma_auth.DisneyMagicAccessAuthProvider
    @Nullable
    public String getGuestSwid() {
        String guestSwid = this.magicAccessAuthProvider.getGuestSwid();
        if (guestSwid != null) {
            return this.swidSanitizer.getSwidWithCurlyBraces(guestSwid);
        }
        return null;
    }
}
