package nx;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\f¨\u0006\r"}, d2 = {"Lnx/a;", "Lnx/b;", "magicAccessAuthProvider", "Lnx/c;", "swidSanitizer", "<init>", "(Lnx/b;Lnx/c;)V", "", "getAccessToken", "()Ljava/lang/String;", "getGuestSwid", "Lnx/b;", "Lnx/c;", "ma-auth_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisneyMagicAccessAuth.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyMagicAccessAuth.kt\ncom/disney/wdpro/ma_auth/DisneyMagicAccessAuth\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,13:1\n1#2:14\n*E\n"})
public final class a implements b {
    private final b magicAccessAuthProvider;
    private final c swidSanitizer;

    public a(b bVar, c cVar) {
        Intrinsics.checkNotNullParameter(bVar, "magicAccessAuthProvider");
        Intrinsics.checkNotNullParameter(cVar, "swidSanitizer");
        this.magicAccessAuthProvider = bVar;
        this.swidSanitizer = cVar;
    }

    @Override // nx.b
    public String getAccessToken() {
        return this.magicAccessAuthProvider.getAccessToken();
    }

    @Override // nx.b
    public String getGuestSwid() {
        String guestSwid = this.magicAccessAuthProvider.getGuestSwid();
        if (guestSwid != null) {
            return this.swidSanitizer.a(guestSwid);
        }
        return null;
    }
}
