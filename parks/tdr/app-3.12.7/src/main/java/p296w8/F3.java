package p296w8;

import Ca.e;
import Da.b;
import java.io.IOException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoGetKeyResponse;
import jp.tokyodisneyresort.portalapp.domain.onlinephoto.OnlinePhotoLogic;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p283v8.ActionCreate;
import p335z8.Q;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: PhotoKeyScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lw8/F3;", "", "Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;", "photoLogic", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;)V", "Lv8/b;", "b", "()Lv8/b;", "a", "Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class F3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final OnlinePhotoLogic photoLogic;

    /* JADX INFO: compiled from: PhotoKeyScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoKeyScreenActionCreator$initialize$1", f = "PhotoKeyScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class a extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58102j;

        a(e<? super a> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return F3.this.new a(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws IOException {
            String strFn;
            b.f();
            if (this.f58102j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            PhotoGetKeyResponse photoGetKeyResponseL = F3.this.photoLogic.l();
            if (photoGetKeyResponseL == null || (strFn = photoGetKeyResponseL.Fn()) == null) {
                strFn = "";
            }
            return new Q.Initialized(strFn);
        }
    }

    public F3(OnlinePhotoLogic photoLogic) {
        C4448t.f(photoLogic, "photoLogic");
        this.photoLogic = photoLogic;
    }

    public final ActionCreate b() {
        return new ActionCreate(new a(null));
    }
}
