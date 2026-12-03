package Gb;

import androidx.lifecycle.I;
import androidx.lifecycle.t;
import java.util.Collection;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.AbstractC1348v;
import p079za.k;
import p079za.l;

/* JADX INFO: compiled from: RegionViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR'\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\t¨\u0006\u0010"}, d2 = {"LGb/g;", "Landroidx/lifecycle/I;", "<init>", "()V", "Landroidx/lifecycle/t;", "", "d", "Lza/k;", "x", "()Landroidx/lifecycle/t;", "regionState", "", "Lorg/altbeacon/beacon/c;", "e", "w", "rangedBeacons", "android-beacon-library_release"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 4, WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK})
public final class g extends I {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final k regionState = l.a(b.a);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final k rangedBeacons = l.a(a.a);

    /* JADX INFO: compiled from: RegionViewModel.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/t;", "", "Lorg/altbeacon/beacon/c;", "a", "()Landroidx/lifecycle/t;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 4, WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK})
    static final class a extends AbstractC1348v implements Ka.a<t<Collection<? extends org.altbeacon.beacon.c>>> {
        public static final a a = new a();

        a() {
            super(0);
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final t<Collection<org.altbeacon.beacon.c>> invoke() {
            return new t<>();
        }
    }

    /* JADX INFO: compiled from: RegionViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/lifecycle/t;", "", "a", "()Landroidx/lifecycle/t;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 4, WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK})
    static final class b extends AbstractC1348v implements Ka.a<t<Integer>> {
        public static final b a = new b();

        b() {
            super(0);
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final t<Integer> invoke() {
            return new t<>();
        }
    }

    public final t<Collection<org.altbeacon.beacon.c>> w() {
        return (t) this.rangedBeacons.getValue();
    }

    public final t<Integer> x() {
        return (t) this.regionState.getValue();
    }
}
