package L8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.Spotlight;
import jp.tokyodisneyresort.portalapp.ui.main.my.q4;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: TakeOverDialog.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0001\nR(\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"LL8/l0;", "", "Lkotlin/Function1;", "LL8/o0;", "Lza/G;", "getOnClickListener", "()LKa/l;", "o", "(LKa/l;)V", "onClickListener", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface l0 {

    /* JADX INFO: compiled from: TakeOverDialog.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR*\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u000f\u0010\u0013¨\u0006\u0015"}, d2 = {"LL8/l0$a;", "", "LL8/o0;", "takeOverType", "<init>", "(LL8/o0;)V", "Lkotlin/Function1;", "Lza/G;", "f", "LL8/l0;", "a", "(LKa/l;)LL8/l0;", "LL8/o0;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Spotlight;", "b", "Ljava/util/List;", "getSpotlightList", "()Ljava/util/List;", "(Ljava/util/List;)V", "spotlightList", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final o0 takeOverType;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private List<? extends Spotlight> spotlightList;

        public a(o0 takeOverType) {
            C1346t.f(takeOverType, "takeOverType");
            this.takeOverType = takeOverType;
        }

        public final l0 a(Ka.l<? super a, p079za.G> f) {
            C1346t.f(f, "f");
            f.invoke(this);
            o0 o0Var = this.takeOverType;
            return o0Var == o0.PALPALOOZA ? q4.INSTANCE.a(this.spotlightList) : n0.INSTANCE.a(o0Var, this.spotlightList);
        }

        public final void b(List<? extends Spotlight> list) {
            this.spotlightList = list;
        }
    }

    void o(Ka.l<? super o0, p079za.G> lVar);
}
