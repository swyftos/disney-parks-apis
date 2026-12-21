package p171n;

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
import p183o.q;
import p261u.C5144p;
import p261u.O;
import p274v.a;
import p300x.E;
import p300x.F;
import p300x.InterfaceC5675x;
import p300x.InterfaceC5677z;

/* JADX INFO: renamed from: n.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2CameraFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C4623v implements InterfaceC5675x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f48627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f48628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final F f48629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final E f48630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q f48631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<String> f48632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C4581g1 f48633g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f48634h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<String, S> f48635i = new HashMap();

    public C4623v(Context context, F f10, C5144p c5144p, long j10) throws InitializationException {
        this.f48627a = context;
        this.f48629c = f10;
        q qVarB = q.b(context, f10.c());
        this.f48631e = qVarB;
        this.f48633g = C4581g1.c(context);
        this.f48632f = e(O0.b(this, c5144p));
        p235s.a aVar = new p235s.a(qVarB);
        this.f48628b = aVar;
        E e10 = new E(aVar, 1);
        this.f48630d = e10;
        aVar.c(e10);
        this.f48634h = j10;
    }

    private List<String> e(List<String> list) throws InitializationException {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str.equals("0") || str.equals("1")) {
                arrayList.add(str);
            } else if (N0.a(this.f48631e, str)) {
                arrayList.add(str);
            } else {
                O.a("Camera2CameraFactory", "Camera " + str + " is filtered out because its capabilities do not contain REQUEST_AVAILABLE_CAPABILITIES_BACKWARD_COMPATIBLE.");
            }
        }
        return arrayList;
    }

    @Override // p300x.InterfaceC5675x
    public InterfaceC5677z a(String str) throws CameraUnavailableException {
        if (this.f48632f.contains(str)) {
            return new L(this.f48627a, this.f48631e, str, f(str), this.f48628b, this.f48630d, this.f48629c.b(), this.f48629c.c(), this.f48633g, this.f48634h);
        }
        throw new IllegalArgumentException("The given camera id is not on the available camera id list.");
    }

    @Override // p300x.InterfaceC5675x
    public Set<String> b() {
        return new LinkedHashSet(this.f48632f);
    }

    @Override // p300x.InterfaceC5675x
    public a d() {
        return this.f48628b;
    }

    S f(String str) throws CameraUnavailableException {
        try {
            S s10 = this.f48635i.get(str);
            if (s10 != null) {
                return s10;
            }
            S s11 = new S(str, this.f48631e);
            this.f48635i.put(str, s11);
            return s11;
        } catch (CameraAccessExceptionCompat e10) {
            throw Q0.a(e10);
        }
    }

    @Override // p300x.InterfaceC5675x
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public q c() {
        return this.f48631e;
    }
}
