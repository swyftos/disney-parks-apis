package L7;

import D7.AvatarFormV2;
import G7.C0167b;
import io.realm.C1508f0;
import io.realm.M;
import io.realm.Z;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.AvatarService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenAvatarService;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.data.Avatar;
import jp.tokyodisneyresort.portalapp.utils.z0;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.t;
import za.G;

/* JADX INFO: compiled from: AvatarLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001b¨\u0006\u001c"}, d2 = {"LL7/b;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/AvatarService;", "avatarService", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenAvatarService;", "ctokenAvatarService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/AvatarService;Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenAvatarService;)V", "LG7/b;", "d", "()LG7/b;", "", "id", "Lza/G;", "e", "(J)V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Avatar;", "c", "()Ljava/util/List;", "b", "(J)Ljp/tokyodisneyresort/portalapp/domain/data/Avatar;", "avatarResponse", "f", "(LG7/b;)V", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/AvatarService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenAvatarService;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final AvatarService avatarService;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CtokenAvatarService ctokenAvatarService;

    @p042o7.a
    public b(AvatarService avatarService, CtokenAvatarService ctokenAvatarService) {
        t.f(avatarService, "avatarService");
        t.f(ctokenAvatarService, "ctokenAvatarService");
        this.avatarService = avatarService;
        this.ctokenAvatarService = ctokenAvatarService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(M m, C0167b c0167b, M m2) {
        m.x1(Avatar.class).w().a();
        m.u1(c0167b);
    }

    public final Avatar b(long id) {
        Z zU0;
        M mC = z0.a.c();
        try {
            Avatar avatar = (Avatar) mC.x1(Avatar.class).s("id", Long.valueOf(id)).x();
            if (avatar != null) {
                zU0 = mC.U0(avatar);
                G g = G.a;
            } else {
                zU0 = null;
            }
            Ia.b.a(mC, (Throwable) null);
            return (Avatar) zU0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<Avatar> c() {
        List<Avatar> listK;
        M mC = z0.a.c();
        try {
            C1508f0 c1508f0W = mC.x1(Avatar.class).w();
            if (c1508f0W == null || (listK = mC.W0(c1508f0W)) == null) {
                listK = q.k();
            }
            Ia.b.a(mC, (Throwable) null);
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

    public final C0167b d() throws ServerErrorException {
        C0167b c0167b = (C0167b) this.avatarService.requestAvatars().execute().body();
        if (c0167b != null) {
            return c0167b;
        }
        throw new ServerErrorException();
    }

    public final void e(long id) {
        this.ctokenAvatarService.setAvatar(new AvatarFormV2(Long.valueOf(id))).execute();
    }

    public final void f(final C0167b avatarResponse) {
        t.f(avatarResponse, "avatarResponse");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: L7.a
                @Override // io.realm.M.a
                public final void a(M m) {
                    b.g(mC, avatarResponse, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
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
