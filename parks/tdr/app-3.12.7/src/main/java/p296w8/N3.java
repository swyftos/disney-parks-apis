package p296w8;

import C8.PortalFirebaseMessagingScreen;
import Ka.a;
import R7.l;
import java.io.IOException;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p283v8.i;
import p335z8.V;

/* JADX INFO: compiled from: PortalFirebaseMessagingActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lw8/N3;", "", "LR7/l;", "fastPassLogic", "<init>", "(LR7/l;)V", "Lkotlin/Function0;", "Lv8/i;", "LC8/J;", "b", "()LKa/a;", "a", "LR7/l;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class N3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final l fastPassLogic;

    public N3(l fastPassLogic) {
        C4448t.f(fastPassLogic, "fastPassLogic");
        this.fastPassLogic = fastPassLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final i c(N3 n10) throws ServerErrorException, IOException {
        n10.fastPassLogic.P(n10.fastPassLogic.A());
        return new i(new PortalFirebaseMessagingScreen(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0), V.SYNC_ENTITLEMENTS);
    }

    public final a<i<PortalFirebaseMessagingScreen>> b() {
        return new a() { // from class: w8.M3
            @Override // Ka.a
            public final Object invoke() {
                return N3.c(this.f58412a);
            }
        };
    }
}
