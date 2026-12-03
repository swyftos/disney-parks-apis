package p098u;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import p062m0.h;
import p112x.InterfaceC1464z;
import p112x.U;

/* JADX INFO: renamed from: u.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraSelector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1395p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1395p f20084c = new a().b(0).a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C1395p f20085d = new a().b(1).a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashSet<InterfaceC1392m> f20086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f20087b;

    /* JADX INFO: renamed from: u.p$a */
    /* JADX INFO: compiled from: CameraSelector.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final LinkedHashSet<InterfaceC1392m> f20088a = new LinkedHashSet<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f20089b;

        public C1395p a() {
            return new C1395p(this.f20088a, this.f20089b);
        }

        public a b(int i5) {
            h.j(i5 != -1, "The specified lens facing is invalid.");
            this.f20088a.add(new U(i5));
            return this;
        }
    }

    C1395p(LinkedHashSet<InterfaceC1392m> linkedHashSet, String str) {
        this.f20086a = linkedHashSet;
        this.f20087b = str;
    }

    public LinkedHashSet<InterfaceC1464z> a(LinkedHashSet<InterfaceC1464z> linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC1464z> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().b());
        }
        List<InterfaceC1393n> listB = b(arrayList);
        LinkedHashSet<InterfaceC1464z> linkedHashSet2 = new LinkedHashSet<>();
        for (InterfaceC1464z interfaceC1464z : linkedHashSet) {
            if (listB.contains(interfaceC1464z.b())) {
                linkedHashSet2.add(interfaceC1464z);
            }
        }
        return linkedHashSet2;
    }

    public List<InterfaceC1393n> b(List<InterfaceC1393n> list) {
        List<InterfaceC1393n> arrayList = new ArrayList<>(list);
        Iterator<InterfaceC1392m> it = this.f20086a.iterator();
        while (it.hasNext()) {
            arrayList = it.next().b(Collections.unmodifiableList(arrayList));
        }
        arrayList.retainAll(list);
        return arrayList;
    }

    public LinkedHashSet<InterfaceC1392m> c() {
        return this.f20086a;
    }

    public Integer d() {
        Integer num = null;
        for (InterfaceC1392m interfaceC1392m : this.f20086a) {
            if (interfaceC1392m instanceof U) {
                Integer numValueOf = Integer.valueOf(((U) interfaceC1392m).c());
                if (num == null) {
                    num = numValueOf;
                } else if (!num.equals(numValueOf)) {
                    throw new IllegalStateException("Multiple conflicting lens facing requirements exist.");
                }
            }
        }
        return num;
    }

    public InterfaceC1464z e(LinkedHashSet<InterfaceC1464z> linkedHashSet) {
        Iterator<InterfaceC1464z> it = a(linkedHashSet).iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new IllegalArgumentException("No available camera can be found");
    }
}
