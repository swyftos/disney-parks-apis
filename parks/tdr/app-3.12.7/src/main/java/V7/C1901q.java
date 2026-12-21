package V7;

import A7.RegistDeviceTokenForm;
import Y7.LoginSession;
import java.io.IOException;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferPreparationResponse;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: V7.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OptionalInformationPreparationLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0016B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001c¨\u0006\u001e"}, d2 = {"LV7/q;", "", "LY7/e;", "loginLogic", "LS7/a;", "deviceTokenLogic", "LO7/e;", "entryRequestLogic", "LW7/a;", "backgroundTaskLauncher", "<init>", "(LY7/e;LS7/a;LO7/e;LW7/a;)V", "LY7/g;", "loginSession", "", "needsUserRelatedRequest", "shouldRefreshToken", "shouldRegisterDeviceToken", "shouldUnprepareEntryRequest", "Lza/G;", "d", "(LY7/g;ZZZZ)V", "a", "LY7/e;", "b", "LS7/a;", "c", "LO7/e;", "LW7/a;", "e", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1901q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f12157e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Y7.e loginLogic;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final S7.a deviceTokenLogic;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final O7.e entryRequestLogic;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final W7.a backgroundTaskLauncher;

    /* JADX INFO: renamed from: V7.q$a */
    /* JADX INFO: compiled from: OptionalInformationPreparationLogic.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LV7/q$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(C4440k c4440k) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: V7.q$b */
    /* JADX INFO: compiled from: OptionalInformationPreparationLogic.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.domain.loading.OptionalInformationPreparationLogic$prepareBeforeOptionalInformation$2", f = "OptionalInformationPreparationLogic.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "<anonymous>", "()V"}, k = 3, mv = {2, 1, 0})
    static final class b extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p337za.G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12162j;

        b(Ca.e<? super b> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return C1901q.this.new b(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p337za.G> eVar) {
            return ((b) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f12162j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            String strJ = p230r7.g.f51057a.j();
            if (strJ != null) {
                C1901q.this.deviceTokenLogic.getDeviceTokenService().postDeviceToken(new RegistDeviceTokenForm(strJ)).execute().body();
            }
            return p337za.G.f62060a;
        }
    }

    /* JADX INFO: renamed from: V7.q$c */
    /* JADX INFO: compiled from: OptionalInformationPreparationLogic.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.domain.loading.OptionalInformationPreparationLogic$prepareBeforeOptionalInformation$3", f = "OptionalInformationPreparationLogic.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "<anonymous>", "()V"}, k = 3, mv = {2, 1, 0})
    static final class c extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p337za.G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12164j;

        c(Ca.e<? super c> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Ca.e<?> eVar) {
            return C1901q.this.new c(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p337za.G> eVar) {
            return ((c) create(eVar)).invokeSuspend(p337za.G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws IOException {
            Da.b.f();
            if (this.f12164j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            List<EntryRequestOfferPreparationResponse> listH = C1901q.this.entryRequestLogic.h();
            C1901q c1901q = C1901q.this;
            for (EntryRequestOfferPreparationResponse entryRequestOfferPreparationResponse : listH) {
                c1901q.entryRequestLogic.getShowEntryUnprepareService().delete(entryRequestOfferPreparationResponse.Fn());
                c1901q.entryRequestLogic.d(entryRequestOfferPreparationResponse);
            }
            return p337za.G.f62060a;
        }
    }

    @p139k7.a
    public C1901q(Y7.e loginLogic, S7.a deviceTokenLogic, O7.e entryRequestLogic, W7.a backgroundTaskLauncher) {
        C4448t.f(loginLogic, "loginLogic");
        C4448t.f(deviceTokenLogic, "deviceTokenLogic");
        C4448t.f(entryRequestLogic, "entryRequestLogic");
        C4448t.f(backgroundTaskLauncher, "backgroundTaskLauncher");
        this.loginLogic = loginLogic;
        this.deviceTokenLogic = deviceTokenLogic;
        this.entryRequestLogic = entryRequestLogic;
        this.backgroundTaskLauncher = backgroundTaskLauncher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G e(C1901q c1901q, LoginSession loginSession) throws ServerErrorException, IOException {
        c1901q.loginLogic.r(c1901q.loginLogic.f(loginSession.getToken(), loginSession.getRefreshToken()));
        return p337za.G.f62060a;
    }

    public final void d(final LoginSession loginSession, boolean needsUserRelatedRequest, boolean shouldRefreshToken, boolean shouldRegisterDeviceToken, boolean shouldUnprepareEntryRequest) {
        C4448t.f(loginSession, "loginSession");
        if (shouldRefreshToken) {
            jp.tokyodisneyresort.portalapp.utils.Q.h("OptionalInformationPreparationLogic", new Ka.a() { // from class: V7.p
                @Override // Ka.a
                public final Object invoke() {
                    return C1901q.e(this.f12155a, loginSession);
                }
            });
        }
        if (shouldRegisterDeviceToken) {
            this.backgroundTaskLauncher.a("OptionalInformationPreparationLogic", new b(null));
        }
        if (needsUserRelatedRequest && shouldUnprepareEntryRequest) {
            this.backgroundTaskLauncher.a("OptionalInformationPreparationLogic", new c(null));
        }
    }
}
