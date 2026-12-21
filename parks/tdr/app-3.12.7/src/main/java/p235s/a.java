package p235s;

import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.InitializationException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p171n.N0;
import p183o.q;
import p248t.h;
import p261u.InterfaceC5142n;
import p261u.O;

/* JADX INFO: compiled from: Camera2CameraCoordinator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a implements p274v.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f51275a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f51280f = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, List<String>> f51277c = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Set<Set<String>> f51279e = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<p274v.a.InterfaceC0529a> f51276b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<InterfaceC5142n> f51278d = new ArrayList();

    public a(q qVar) {
        this.f51275a = qVar;
        e();
    }

    private void e() {
        Set<Set<String>> hashSet = new HashSet<>();
        try {
            hashSet = this.f51275a.e();
        } catch (CameraAccessExceptionCompat unused) {
            O.c("Camera2CameraCoordinator", "Failed to get concurrent camera ids");
        }
        Iterator<Set<String>> it = hashSet.iterator();
        while (it.hasNext()) {
            ArrayList arrayList = new ArrayList(it.next());
            if (arrayList.size() >= 2) {
                String str = (String) arrayList.get(0);
                String str2 = (String) arrayList.get(1);
                try {
                    if (N0.a(this.f51275a, str) && N0.a(this.f51275a, str2)) {
                        this.f51279e.add(new HashSet(Arrays.asList(str, str2)));
                        if (!this.f51277c.containsKey(str)) {
                            this.f51277c.put(str, new ArrayList());
                        }
                        if (!this.f51277c.containsKey(str2)) {
                            this.f51277c.put(str2, new ArrayList());
                        }
                        this.f51277c.get(str).add((String) arrayList.get(1));
                        this.f51277c.get(str2).add((String) arrayList.get(0));
                    }
                } catch (InitializationException unused2) {
                    O.a("Camera2CameraCoordinator", "Concurrent camera id pair: (" + str + ", " + str2 + ") is not backward compatible");
                }
            }
        }
    }

    @Override // p274v.a
    public String a(String str) {
        if (!this.f51277c.containsKey(str)) {
            return null;
        }
        for (String str2 : this.f51277c.get(str)) {
            Iterator<InterfaceC5142n> it = this.f51278d.iterator();
            while (it.hasNext()) {
                if (str2.equals(h.a(it.next()).b())) {
                    return str2;
                }
            }
        }
        return null;
    }

    @Override // p274v.a
    public int b() {
        return this.f51280f;
    }

    @Override // p274v.a
    public void c(p274v.a.InterfaceC0529a interfaceC0529a) {
        this.f51276b.add(interfaceC0529a);
    }

    @Override // p274v.a
    public void d(int i10) {
        if (i10 != this.f51280f) {
            Iterator<p274v.a.InterfaceC0529a> it = this.f51276b.iterator();
            while (it.hasNext()) {
                it.next().a(this.f51280f, i10);
            }
        }
        if (this.f51280f == 2 && i10 != 2) {
            this.f51278d.clear();
        }
        this.f51280f = i10;
    }
}
