package p261u;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import p146l0.h;
import p300x.InterfaceC5677z;
import p300x.U;

/* JADX INFO: renamed from: u.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraSelector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C5144p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C5144p f54765c = new a().b(0).a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C5144p f54766d = new a().b(1).a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashSet<InterfaceC5141m> f54767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f54768b;

    /* JADX INFO: renamed from: u.p$a */
    /* JADX INFO: compiled from: CameraSelector.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final LinkedHashSet<InterfaceC5141m> f54769a = new LinkedHashSet<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f54770b;

        public C5144p a() {
            return new C5144p(this.f54769a, this.f54770b);
        }

        public a b(int i10) {
            h.j(i10 != -1, "The specified lens facing is invalid.");
            this.f54769a.add(new U(i10));
            return this;
        }
    }

    C5144p(LinkedHashSet<InterfaceC5141m> linkedHashSet, String str) {
        this.f54767a = linkedHashSet;
        this.f54768b = str;
    }

    public LinkedHashSet<InterfaceC5677z> a(LinkedHashSet<InterfaceC5677z> linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC5677z> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().b());
        }
        List<InterfaceC5142n> listB = b(arrayList);
        LinkedHashSet<InterfaceC5677z> linkedHashSet2 = new LinkedHashSet<>();
        for (InterfaceC5677z interfaceC5677z : linkedHashSet) {
            if (listB.contains(interfaceC5677z.b())) {
                linkedHashSet2.add(interfaceC5677z);
            }
        }
        return linkedHashSet2;
    }

    public List<InterfaceC5142n> b(List<InterfaceC5142n> list) {
        List<InterfaceC5142n> arrayList = new ArrayList<>(list);
        Iterator<InterfaceC5141m> it = this.f54767a.iterator();
        while (it.hasNext()) {
            arrayList = it.next().b(Collections.unmodifiableList(arrayList));
        }
        arrayList.retainAll(list);
        return arrayList;
    }

    public LinkedHashSet<InterfaceC5141m> c() {
        return this.f54767a;
    }

    public Integer d() {
        Integer num = null;
        for (InterfaceC5141m interfaceC5141m : this.f54767a) {
            if (interfaceC5141m instanceof U) {
                Integer numValueOf = Integer.valueOf(((U) interfaceC5141m).c());
                if (num == null) {
                    num = numValueOf;
                } else if (!num.equals(numValueOf)) {
                    throw new IllegalStateException("Multiple conflicting lens facing requirements exist.");
                }
            }
        }
        return num;
    }

    public InterfaceC5677z e(LinkedHashSet<InterfaceC5677z> linkedHashSet) {
        Iterator<InterfaceC5677z> it = a(linkedHashSet).iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new IllegalArgumentException("No available camera can be found");
    }
}
