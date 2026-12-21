package p296w8;

import Ca.e;
import Da.b;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p205p8.C;
import p283v8.ActionCreate;
import p335z8.AbstractC5817v;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: FunderfulQRScanScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lw8/I0;", "", "Lp8/C;", "ticketLogic", "<init>", "(Lp8/C;)V", "Lv8/b;", "b", "()Lv8/b;", "a", "Lp8/C;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C ticketLogic;

    /* JADX INFO: compiled from: FunderfulQRScanScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.FunderfulQRScanScreenActionCreator$requestQPlatformLicense$1", f = "FunderfulQRScanScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class a extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58335j;

        a(e<? super a> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return I0.this.new a(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.f58335j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC5817v.QPlatformLicenseRequested(I0.this.ticketLogic.p0());
        }
    }

    @p139k7.a
    public I0(C ticketLogic) {
        C4448t.f(ticketLogic, "ticketLogic");
        this.ticketLogic = ticketLogic;
    }

    public final ActionCreate b() {
        return new ActionCreate(new a(null));
    }
}
