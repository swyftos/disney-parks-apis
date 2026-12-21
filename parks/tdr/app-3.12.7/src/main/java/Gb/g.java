package Gb;

import androidx.p013lifecycle.I;
import androidx.p013lifecycle.t;
import java.util.Collection;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.AbstractC4450v;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: RegionViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR'\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\t¨\u0006\u0010"}, d2 = {"LGb/g;", "Landroidx/lifecycle/I;", "<init>", "()V", "Landroidx/lifecycle/t;", "", "d", "Lza/k;", "x", "()Landroidx/lifecycle/t;", "regionState", "", "Lorg/altbeacon/beacon/c;", "e", "w", "rangedBeacons", "android-beacon-library_release"}, k = 1, mv = {1, 4, 2})
public final class g extends I {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final k regionState = l.a(b.f2393a);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final k rangedBeacons = l.a(a.f2392a);

    /* JADX INFO: compiled from: RegionViewModel.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/t;", "", "Lorg/altbeacon/beacon/c;", "a", "()Landroidx/lifecycle/t;"}, k = 3, mv = {1, 4, 2})
    static final class a extends AbstractC4450v implements Ka.a<t<Collection<? extends org.altbeacon.beacon.c>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f2392a = new a();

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
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/lifecycle/t;", "", "a", "()Landroidx/lifecycle/t;"}, k = 3, mv = {1, 4, 2})
    static final class b extends AbstractC4450v implements Ka.a<t<Integer>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f2393a = new b();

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
