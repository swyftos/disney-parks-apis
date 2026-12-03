package p089s;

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
import p066n.N0;
import p070o.q;
import p094t.h;
import p098u.InterfaceC1393n;
import p098u.O;

/* JADX INFO: compiled from: Camera2CameraCoordinator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class a implements p103v.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f19746a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f19751f = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, List<String>> f19748c = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Set<Set<String>> f19750e = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<p103v.a.InterfaceC0215a> f19747b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<InterfaceC1393n> f19749d = new ArrayList();

    public a(q qVar) {
        this.f19746a = qVar;
        e();
    }

    private void e() {
        Set<Set<String>> hashSet = new HashSet<>();
        try {
            hashSet = this.f19746a.e();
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
                    if (N0.a(this.f19746a, str) && N0.a(this.f19746a, str2)) {
                        this.f19750e.add(new HashSet(Arrays.asList(str, str2)));
                        if (!this.f19748c.containsKey(str)) {
                            this.f19748c.put(str, new ArrayList());
                        }
                        if (!this.f19748c.containsKey(str2)) {
                            this.f19748c.put(str2, new ArrayList());
                        }
                        this.f19748c.get(str).add((String) arrayList.get(1));
                        this.f19748c.get(str2).add((String) arrayList.get(0));
                    }
                } catch (InitializationException unused2) {
                    O.a("Camera2CameraCoordinator", "Concurrent camera id pair: (" + str + ", " + str2 + ") is not backward compatible");
                }
            }
        }
    }

    @Override // p103v.a
    public String a(String str) {
        if (!this.f19748c.containsKey(str)) {
            return null;
        }
        for (String str2 : this.f19748c.get(str)) {
            Iterator<InterfaceC1393n> it = this.f19749d.iterator();
            while (it.hasNext()) {
                if (str2.equals(h.a(it.next()).b())) {
                    return str2;
                }
            }
        }
        return null;
    }

    @Override // p103v.a
    public int b() {
        return this.f19751f;
    }

    @Override // p103v.a
    public void c(p103v.a.InterfaceC0215a interfaceC0215a) {
        this.f19747b.add(interfaceC0215a);
    }

    @Override // p103v.a
    public void d(int i5) {
        if (i5 != this.f19751f) {
            Iterator<p103v.a.InterfaceC0215a> it = this.f19747b.iterator();
            while (it.hasNext()) {
                it.next().a(this.f19751f, i5);
            }
        }
        if (this.f19751f == 2 && i5 != 2) {
            this.f19749d.clear();
        }
        this.f19751f = i5;
    }
}
