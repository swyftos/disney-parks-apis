package com.disney.wdpro.wayfinding.model;

import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.wayfinding.googlemaps.model.i;
import com.disney.wdpro.wayfinding.googlemaps.model.j;
import com.disney.wdpro.wayfinding.googlemaps.model.k;
import com.google.common.collect.q1;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes30.dex */
public class d implements Serializable {
    private j mArrivalTime;
    private com.disney.wdpro.wayfinding.googlemaps.model.b mBounds;
    private String mCopyrights;
    private j mDepartureTime;
    private com.disney.wdpro.wayfinding.googlemaps.model.d mDistance;
    private long mDurationInMinutes;
    private String mEndAddress;
    private b mEndLocation;
    private int mNumberOfSteps;
    private String mOverviewPolyline;
    private String mStartAddress;
    private b mStartLocation;
    private List<e> mSteps;
    private String mSummary;
    private String routeType;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$wayfinding$model$TransportType;

        static {
            int[] iArr = new int[f.values().length];
            $SwitchMap$com$disney$wdpro$wayfinding$model$TransportType = iArr;
            try {
                iArr[f.SKYLINER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$wayfinding$model$TransportType[f.MONORAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$wayfinding$model$TransportType[f.FERRY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$wayfinding$model$TransportType[f.BUS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public d(i iVar) {
        this.mBounds = iVar.a();
        this.mCopyrights = iVar.b();
        this.mOverviewPolyline = iVar.d();
        this.mSummary = iVar.e();
        com.disney.wdpro.wayfinding.googlemaps.model.g gVar = iVar.c().get(0);
        this.mDistance = gVar.c();
        this.mDurationInMinutes = l(gVar.h());
        this.mArrivalTime = gVar.a();
        this.mDepartureTime = gVar.b();
        this.mEndAddress = gVar.d();
        this.mEndLocation = gVar.e();
        this.mStartAddress = gVar.f();
        this.mStartLocation = gVar.g();
        this.mSteps = new ArrayList();
        List<k> listH = gVar.h();
        for (int i = 0; i < listH.size(); i++) {
            this.mSteps.addAll(b(listH.get(i)));
        }
        this.mNumberOfSteps = this.mSteps.size();
        this.routeType = q();
    }

    public static /* synthetic */ void a(Set set, e eVar) {
        if (eVar.l() != null) {
            set.addAll(eVar.l());
        }
    }

    private List<e> b(k kVar) {
        ArrayList arrayListI = q1.i();
        if (kVar.h() == null || kVar.h().size() <= 0) {
            arrayListI.add(new e(kVar));
            return arrayListI;
        }
        for (k kVar2 : kVar.h()) {
            if (kVar2.d() != null) {
                arrayListI.addAll(b(kVar2));
            }
        }
        return arrayListI;
    }

    private String q() {
        f fVar = f.DEFAULT;
        boolean z = false;
        for (e eVar : this.mSteps) {
            if (eVar.n() == f.WALKING) {
                z = true;
            } else {
                int i = a.$SwitchMap$com$disney$wdpro$wayfinding$model$TransportType[eVar.n().ordinal()];
                if (i == 1) {
                    fVar = f.SKYLINER;
                } else if (i == 2) {
                    fVar = f.MONORAIL;
                } else if (i != 3) {
                    if (i == 4 && fVar != f.MONORAIL && fVar != f.FERRY) {
                        fVar = f.BUS;
                    }
                } else if (fVar != f.MONORAIL) {
                    fVar = f.FERRY;
                }
            }
        }
        return (fVar == f.DEFAULT && z) ? f.WALKING.toString() : fVar.toString();
    }

    public List<String> c() {
        final HashSet hashSet = new HashSet();
        List<e> list = this.mSteps;
        if (list != null) {
            list.forEach(new Consumer() { // from class: com.disney.wdpro.wayfinding.model.c
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    d.a(hashSet, (e) obj);
                }
            });
        }
        return Arrays.asList((String[]) hashSet.toArray(new String[0]));
    }

    public com.disney.wdpro.wayfinding.googlemaps.model.b d() {
        return this.mBounds;
    }

    int e(String str) {
        try {
            return Integer.parseInt(str.trim().split(VirtualQueueConstants.SPACE)[0]);
        } catch (Exception unused) {
            return 0;
        }
    }

    public long f() {
        return this.mDurationInMinutes;
    }

    public b g() {
        return this.mEndLocation;
    }

    public e h() {
        if (this.mSteps.size() > 0) {
            return this.mSteps.get(0);
        }
        return null;
    }

    public e i() {
        if (this.mSteps.size() <= 0) {
            return null;
        }
        List<e> list = this.mSteps;
        return list.get(list.size() - 1);
    }

    public int j() {
        return this.mNumberOfSteps;
    }

    public String k() {
        return this.mOverviewPolyline;
    }

    int l(List<k> list) {
        Iterator<k> it = list.iterator();
        int iE = 0;
        while (it.hasNext()) {
            iE += e(it.next().b().a());
        }
        return iE;
    }

    public String m() {
        return this.routeType;
    }

    public e n(int i) {
        return this.mSteps.get(i);
    }

    public List<e> o() {
        return this.mSteps;
    }

    public String p() {
        return this.mSummary;
    }
}
