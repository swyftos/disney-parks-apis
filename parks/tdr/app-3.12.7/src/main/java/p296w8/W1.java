package p296w8;

import Ca.e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.realm.PushNotificationNewsRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import p036c8.b;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p257t8.f;
import p283v8.ActionCreate;
import p335z8.F;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: MessageListScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, d2 = {"Lw8/W1;", "", "Lc8/b;", "brazeNewsLogic", "Lt8/f;", "userInformationLogic", "<init>", "(Lc8/b;Lt8/f;)V", "Lv8/b;", "c", "()Lv8/b;", "a", "Lc8/b;", "()Lc8/b;", "b", "Lt8/f;", "()Lt8/f;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class W1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final b brazeNewsLogic;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f userInformationLogic;

    /* JADX INFO: compiled from: MessageListScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.MessageListScreenActionCreator$loadNews$1", f = "MessageListScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class a extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58987j;

        a(e<? super a> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return W1.this.new a(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws IOException {
            List listK;
            String strKn;
            Da.b.f();
            if (this.f58987j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            UserInfoRealmObject userInfoRealmObjectM = W1.this.getUserInformationLogic().m();
            if (userInfoRealmObjectM == null || (strKn = userInfoRealmObjectM.Kn()) == null) {
                listK = C4423q.k();
            } else {
                List<PushNotificationNewsRealmObject> listC = W1.this.getBrazeNewsLogic().c(strKn);
                listK = new ArrayList(C4423q.v(listC, 10));
                Iterator<T> it = listC.iterator();
                while (it.hasNext()) {
                    listK.add(new jp.tokyodisneyresort.portalapp.ui.news.a.BrazeNewsEntry((PushNotificationNewsRealmObject) it.next()));
                }
            }
            return new F.MessageLoaded(listK);
        }
    }

    @p139k7.a
    public W1(b brazeNewsLogic, f userInformationLogic) {
        C4448t.f(brazeNewsLogic, "brazeNewsLogic");
        C4448t.f(userInformationLogic, "userInformationLogic");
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
