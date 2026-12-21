package K8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.Spotlight;
import jp.tokyodisneyresort.portalapp.ui.main.my.q4;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: TakeOverDialog.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0001\nR(\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"LK8/m0;", "", "Lkotlin/Function1;", "LK8/p0;", "Lza/G;", "getOnClickListener", "()LKa/l;", "p", "(LKa/l;)V", "onClickListener", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface m0 {

    /* JADX INFO: compiled from: TakeOverDialog.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR*\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u000f\u0010\u0013¨\u0006\u0015"}, d2 = {"LK8/m0$a;", "", "LK8/p0;", "takeOverType", "<init>", "(LK8/p0;)V", "Lkotlin/Function1;", "Lza/G;", "f", "LK8/m0;", "a", "(LKa/l;)LK8/m0;", "LK8/p0;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Spotlight;", "b", "Ljava/util/List;", "getSpotlightList", "()Ljava/util/List;", "(Ljava/util/List;)V", "spotlightList", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final p0 takeOverType;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private List<? extends Spotlight> spotlightList;

        public a(p0 takeOverType) {
            C4448t.f(takeOverType, "takeOverType");
            this.takeOverType = takeOverType;
        }

        public final m0 a(Ka.l<? super a, p337za.G> f10) {
            C4448t.f(f10, "f");
            f10.invoke(this);
            p0 p0Var = this.takeOverType;
            return p0Var == p0.PALPALOOZA ? q4.INSTANCE.a(this.spotlightList) : o0.INSTANCE.a(p0Var, this.spotlightList);
        }

        public final void b(List<? extends Spotlight> list) {
            this.spotlightList = list;
        }
    }

    void p(Ka.l<? super p0, p337za.G> lVar);
}
