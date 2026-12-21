package I7;

import A7.AvatarFormV2;
import D7.C0773b;
import io.realm.C3483f0;
import io.realm.M;
import io.realm.Z;
import java.io.IOException;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.AvatarService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenAvatarService;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.data.Avatar;
import jp.tokyodisneyresort.portalapp.utils.B0;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: AvatarLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001b¨\u0006\u001c"}, d2 = {"LI7/b;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/AvatarService;", "avatarService", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenAvatarService;", "ctokenAvatarService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/AvatarService;Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenAvatarService;)V", "LD7/b;", "d", "()LD7/b;", "", "id", "Lza/G;", "e", "(J)V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Avatar;", "c", "()Ljava/util/List;", "b", "(J)Ljp/tokyodisneyresort/portalapp/domain/data/Avatar;", "avatarResponse", "f", "(LD7/b;)V", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/AvatarService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenAvatarService;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AvatarService avatarService;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final CtokenAvatarService ctokenAvatarService;

    @p139k7.a
    public b(AvatarService avatarService, CtokenAvatarService ctokenAvatarService) {
        C4448t.f(avatarService, "avatarService");
        C4448t.f(ctokenAvatarService, "ctokenAvatarService");
        this.avatarService = avatarService;
        this.ctokenAvatarService = ctokenAvatarService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(M m10, C0773b c0773b, M m11) {
        m10.x1(Avatar.class).w().a();
        m10.u1(c0773b);
    }

    public final Avatar b(long id) throws IOException {
        Z zN0;
        M mC = B0.f46809a.c();
        try {
            Avatar avatar = (Avatar) mC.x1(Avatar.class).s("id", Long.valueOf(id)).x();
            if (avatar != null) {
                zN0 = mC.N0(avatar);
                G g10 = G.f62060a;
            } else {
                zN0 = null;
            }
            Ia.b.a(mC, null);
            return (Avatar) zN0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<Avatar> c() throws IOException {
        List<Avatar> listK;
        M mC = B0.f46809a.c();
        try {
            C3483f0 c3483f0W = mC.x1(Avatar.class).w();
            if (c3483f0W == null || (listK = mC.W0(c3483f0W)) == null) {
                listK = C4423q.k();
            }
            Ia.b.a(mC, null);
            return listK;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final C0773b d() throws ServerErrorException {
        C0773b c0773bBody = this.avatarService.requestAvatars().execute().body();
        if (c0773bBody != null) {
            return c0773bBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final void e(long id) throws IOException {
        this.ctokenAvatarService.setAvatar(new AvatarFormV2(Long.valueOf(id))).execute();
    }

    public final void f(final C0773b avatarResponse) throws IOException {
        C4448t.f(avatarResponse, "avatarResponse");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: I7.a
                @Override // io.realm.M.a
                public final void a(M m10) {
                    b.g(mC, avatarResponse, m10);
                }
            });
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }
}
