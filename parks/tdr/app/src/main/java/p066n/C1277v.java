package p066n;

import android.content.Context;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p070o.q;
import p098u.C1395p;
import p098u.O;
import p103v.a;
import p112x.E;
import p112x.F;
import p112x.InterfaceC1462x;
import p112x.InterfaceC1464z;

/* JADX INFO: renamed from: n.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2CameraFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1277v implements InterfaceC1462x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f18879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f18880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final F f18881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final E f18882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q f18883e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<String> f18884f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C1235g1 f18885g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f18886h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<String, S> f18887i = new HashMap();

    public C1277v(Context context, F f5, C1395p c1395p, long j5) throws InitializationException {
        this.f18879a = context;
        this.f18881c = f5;
        q qVarB = q.b(context, f5.c());
        this.f18883e = qVarB;
        this.f18885g = C1235g1.c(context);
        this.f18884f = e(O0.b(this, c1395p));
        p089s.a aVar = new p089s.a(qVarB);
        this.f18880b = aVar;
        E e5 = new E(aVar, 1);
        this.f18882d = e5;
        aVar.c(e5);
        this.f18886h = j5;
    }

    private List<String> e(List<String> list) throws InitializationException {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str.equals("0") || str.equals("1")) {
                arrayList.add(str);
            } else if (N0.a(this.f18883e, str)) {
                arrayList.add(str);
            } else {
                O.a("Camera2CameraFactory", "Camera " + str + " is filtered out because its capabilities do not contain REQUEST_AVAILABLE_CAPABILITIES_BACKWARD_COMPATIBLE.");
            }
        }
        return arrayList;
    }

    @Override // p112x.InterfaceC1462x
    public InterfaceC1464z a(String str) throws CameraUnavailableException {
        if (this.f18884f.contains(str)) {
            return new L(this.f18879a, this.f18883e, str, f(str), this.f18880b, this.f18882d, this.f18881c.b(), this.f18881c.c(), this.f18885g, this.f18886h);
        }
        throw new IllegalArgumentException("The given camera id is not on the available camera id list.");
    }

    @Override // p112x.InterfaceC1462x
    public Set<String> b() {
        return new LinkedHashSet(this.f18884f);
    }

    @Override // p112x.InterfaceC1462x
    public a d() {
        return this.f18880b;
    }

    S f(String str) throws CameraUnavailableException {
        try {
            S s5 = this.f18887i.get(str);
            if (s5 != null) {
                return s5;
            }
            S s6 = new S(str, this.f18883e);
            this.f18887i.put(str, s6);
            return s6;
        } catch (CameraAccessExceptionCompat e5) {
            throw Q0.a(e5);
        }
    }

    @Override // p112x.InterfaceC1462x
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public q c() {
        return this.f18883e;
    }
}
