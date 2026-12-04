package p070x8;

import A8.F;
import Ca.e;
import d8.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.realm.PushNotificationNewsRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.coroutines.jvm.internal.l;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p079za.G;
import p079za.s;
import t8.f;

/* JADX INFO: compiled from: MessageListScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, d2 = {"Lx8/L1;", "", "Ld8/b;", "brazeNewsLogic", "Lt8/f;", "userInformationLogic", "<init>", "(Ld8/b;Lt8/f;)V", "Lw8/b;", "c", "()Lw8/b;", "a", "Ld8/b;", "()Ld8/b;", "b", "Lt8/f;", "()Lt8/f;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class L1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final b brazeNewsLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final f userInformationLogic;

    /* JADX INFO: compiled from: MessageListScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.MessageListScreenActionCreator$loadNews$1", f = "MessageListScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class a extends l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        a(e<? super a> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return L1.this.new a(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            List listK;
            String strEn;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            UserInfoRealmObject userInfoRealmObjectM = L1.this.getUserInformationLogic().m();
            if (userInfoRealmObjectM == null || (strEn = userInfoRealmObjectM.en()) == null) {
                listK = C1321q.k();
            } else {
                List listC = L1.this.getBrazeNewsLogic().c(strEn);
                listK = new ArrayList(C1321q.v(listC, 10));
                Iterator it = listC.iterator();
                while (it.hasNext()) {
                    listK.add(new jp.tokyodisneyresort.portalapp.ui.news.a.BrazeNewsEntry((PushNotificationNewsRealmObject) it.next()));
                }
            }
            return new F.MessageLoaded(listK);
        }
    }

    @o7.a
    public L1(b brazeNewsLogic, f userInformationLogic) {
        C1346t.f(brazeNewsLogic, "brazeNewsLogic");
        C1346t.f(userInformationLogic, "userInformationLogic");
        this.brazeNewsLogic = brazeNewsLogic;
        this.userInformationLogic = userInformationLogic;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final b getBrazeNewsLogic() {
        return this.brazeNewsLogic;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final f getUserInformationLogic() {
        return this.userInformationLogic;
    }

    public final ActionCreate c() {
        return new ActionCreate(new a(null));
    }
}
