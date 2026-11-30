package com.snap.camerakit.internal;

import java.lang.reflect.Array;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rs0 extends y25 {
    public static final Logger o = Logger.getLogger(rs0.class.getName());
    public final za3 f;
    public dd h;
    public d74 k;
    public bt3 l;
    public bt3 m;
    public final boolean n;
    public final HashMap g = new HashMap();
    public int i = 0;
    public boolean j = true;

    public rs0(za3 za3Var) {
        bt3 bt3Var = bt3.IDLE;
        this.l = bt3Var;
        this.m = bt3Var;
        boolean z = c13.a;
        this.n = hi2.f("GRPC_PF_USE_HAPPY_EYEBALLS", false);
        this.f = za3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    public static SocketAddress g(o31 o31Var) {
        boolean z;
        o31Var.getClass();
        o31Var.j.o.c();
        gt0.f("not started", o31Var.g);
        List list = o31Var.e;
        if (list != null) {
            z = list.size() == 1;
        }
        gt0.h(list, "%s does not have exactly one group", z);
        return (SocketAddress) ((q12) list.get(0)).a.get(0);
    }

    @Override // com.snap.camerakit.internal.y25
    public final lg2 a(u64 u64Var) {
        List list;
        bt3 bt3Var;
        Boolean bool;
        if (this.l == bt3.SHUTDOWN) {
            return lg2.m.e("Already shut down");
        }
        List<q12> list2 = u64Var.a;
        if (list2.isEmpty()) {
            lg2 lg2VarE = lg2.o.e("NameResolver returned no usable address. addrs=" + u64Var.a + ", attrs=" + u64Var.b);
            c(lg2VarE);
            return lg2VarE;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            if (((q12) it.next()) == null) {
                lg2 lg2VarE2 = lg2.o.e("NameResolver returned address list with null endpoint. addrs=" + u64Var.a + ", attrs=" + u64Var.b);
                c(lg2VarE2);
                return lg2VarE2;
            }
        }
        this.j = true;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (q12 q12Var : list2) {
            ArrayList arrayList2 = new ArrayList();
            for (SocketAddress socketAddress : q12Var.a) {
                if (hashSet.add(socketAddress)) {
                    arrayList2.add(socketAddress);
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(new q12(arrayList2, q12Var.b));
            }
        }
        Object obj = u64Var.c;
        if ((obj instanceof jn) && (bool = ((jn) obj).a) != null && bool.booleanValue()) {
            Collections.shuffle(arrayList, new Random());
        }
        mk2 mk2Var = u43.b;
        na2 na2Var = new na2();
        na2Var.c(arrayList);
        if5 if5VarF = na2Var.f();
        dd ddVar = this.h;
        if (ddVar == null) {
            this.h = new dd(if5VarF);
        } else if (this.l == bt3.READY) {
            SocketAddress socketAddressA = ddVar.a();
            dd ddVar2 = this.h;
            if (if5VarF != null) {
                list = if5VarF;
            } else {
                ddVar2.getClass();
                list = Collections.EMPTY_LIST;
            }
            ddVar2.a = list;
            ddVar2.b = 0;
            ddVar2.c = 0;
            dd ddVar3 = this.h;
            for (int i = 0; i < ddVar3.a.size(); i++) {
                int iIndexOf = ((q12) ddVar3.a.get(i)).a.indexOf(socketAddressA);
                if (iIndexOf != -1) {
                    ddVar3.b = i;
                    ddVar3.c = iIndexOf;
                    o31 o31Var = ((hi0) this.g.get(socketAddressA)).a;
                    dd ddVar4 = this.h;
                    SocketAddress socketAddressA2 = ddVar4.a();
                    if (!ddVar4.c()) {
                        throw new IllegalStateException("Index is off the end of the address group list");
                    }
                    o31Var.d(Collections.singletonList(new q12(Collections.singletonList(socketAddressA2), ((q12) ddVar4.a.get(ddVar4.b)).b)));
                    return lg2.e;
                }
            }
            dd ddVar5 = this.h;
            ddVar5.b = 0;
            ddVar5.c = 0;
        } else {
            ddVar.a = if5VarF != null ? if5VarF : Collections.EMPTY_LIST;
            ddVar.b = 0;
            ddVar.c = 0;
        }
        HashSet<SocketAddress> hashSet2 = new HashSet(this.g.keySet());
        HashSet hashSet3 = new HashSet();
        mk2 mk2VarListIterator = if5VarF.listIterator(0);
        while (mk2VarListIterator.hasNext()) {
            hashSet3.addAll(((q12) mk2VarListIterator.next()).a);
        }
        for (SocketAddress socketAddress2 : hashSet2) {
            if (!hashSet3.contains(socketAddress2)) {
                ((hi0) this.g.remove(socketAddress2)).a.b();
            }
        }
        if (hashSet2.size() == 0 || (bt3Var = this.l) == bt3.CONNECTING || bt3Var == bt3.READY) {
            bt3 bt3Var2 = bt3.CONNECTING;
            this.l = bt3Var2;
            j(bt3Var2, new xx(wv3.d));
            d74 d74Var = this.k;
            if (d74Var != null) {
                d74Var.a();
                this.k = null;
            }
            b();
        } else {
            bt3 bt3Var3 = bt3.IDLE;
            if (bt3Var == bt3Var3) {
                j(bt3Var3, new i80(this, this));
            } else if (bt3Var == bt3.TRANSIENT_FAILURE) {
                d74 d74Var2 = this.k;
                if (d74Var2 != null) {
                    d74Var2.a();
                    this.k = null;
                }
                b();
            }
        }
        return lg2.e;
    }

    @Override // com.snap.camerakit.internal.y25
    public final void b() {
        o31 o31VarF;
        dd ddVar = this.h;
        if (ddVar == null || !ddVar.c() || this.l == bt3.SHUTDOWN) {
            return;
        }
        SocketAddress socketAddressA = this.h.a();
        if (this.g.containsKey(socketAddressA)) {
            o31VarF = ((hi0) this.g.get(socketAddressA)).a;
        } else {
            dd ddVar2 = this.h;
            if (!ddVar2.c()) {
                throw new IllegalStateException("Index is off the end of the address group list");
            }
            o31VarF = f(socketAddressA, ((q12) ddVar2.a.get(ddVar2.b)).b);
        }
        int i = tw5.a[((hi0) this.g.get(socketAddressA)).b.ordinal()];
        if (i == 1) {
            o31VarF.j.o.c();
            gt0.f("not started", o31VarF.g);
            x20 x20Var = o31VarF.f;
            if (x20Var.w == null) {
                hj4 hj4Var = x20Var.l;
                hj4Var.b.add((Runnable) gt0.a(new i53(x20Var), "runnable is null"));
                hj4Var.a();
            }
            hi0.a((hi0) this.g.get(socketAddressA), bt3.CONNECTING);
            k();
            return;
        }
        if (i != 2) {
            if (i == 3) {
                o.warning("Requesting a connection even though we have a READY subchannel");
                return;
            } else {
                if (i != 4) {
                    return;
                }
                this.h.b();
                b();
                return;
            }
        }
        if (this.n) {
            k();
            return;
        }
        o31VarF.j.o.c();
        gt0.f("not started", o31VarF.g);
        x20 x20Var2 = o31VarF.f;
        if (x20Var2.w != null) {
            return;
        }
        hj4 hj4Var2 = x20Var2.l;
        hj4Var2.b.add((Runnable) gt0.a(new i53(x20Var2), "runnable is null"));
        hj4Var2.a();
    }

    @Override // com.snap.camerakit.internal.y25
    public final void c(lg2 lg2Var) {
        if (this.l == bt3.SHUTDOWN) {
            return;
        }
        Iterator it = this.g.values().iterator();
        while (it.hasNext()) {
            ((hi0) it.next()).a.b();
        }
        this.g.clear();
        dd ddVar = this.h;
        if (ddVar != null) {
            ddVar.a = Collections.EMPTY_LIST;
            ddVar.b = 0;
            ddVar.c = 0;
        }
        bt3 bt3Var = bt3.TRANSIENT_FAILURE;
        this.l = bt3Var;
        j(bt3Var, new xx(wv3.a(lg2Var)));
    }

    @Override // com.snap.camerakit.internal.y25
    public final void d() {
        o.log(Level.FINE, "Shutting down, currently have {} subchannels created", Integer.valueOf(this.g.size()));
        bt3 bt3Var = bt3.SHUTDOWN;
        this.l = bt3Var;
        this.m = bt3Var;
        d74 d74Var = this.k;
        if (d74Var != null) {
            d74Var.a();
            this.k = null;
        }
        Iterator it = this.g.values().iterator();
        while (it.hasNext()) {
            ((hi0) it.next()).a.b();
        }
        this.g.clear();
    }

    public final o31 f(SocketAddress socketAddress, am1 am1Var) {
        int i;
        e3 e3Var = new e3(this);
        za3 za3Var = this.f;
        v62 v62Var = new v62();
        q12[] q12VarArr = {new q12(Collections.singletonList(socketAddress), am1Var)};
        qr3.a(1, "arraySize");
        long j = ((long) 1) + 5 + ((long) 0);
        if (j > 2147483647L) {
            i = IntCompanionObject.MAX_VALUE;
        } else {
            i = j < -2147483648L ? IntCompanionObject.MIN_VALUE : (int) j;
        }
        ArrayList arrayList = new ArrayList(i);
        Collections.addAll(arrayList, q12VarArr);
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("addrs is empty");
        }
        v62Var.a = Collections.unmodifiableList(new ArrayList(arrayList));
        qg2 qg2Var = y25.c;
        int length = 0;
        while (true) {
            Object[][] objArr = v62Var.c;
            if (length >= objArr.length) {
                length = -1;
                break;
            }
            if (qg2Var.equals(objArr[length][0])) {
                break;
            }
            length++;
        }
        if (length == -1) {
            Object[][] objArr2 = v62Var.c;
            Object[][] objArr3 = (Object[][]) Array.newInstance((Class<?>) Object.class, objArr2.length + 1, 2);
            System.arraycopy(objArr2, 0, objArr3, 0, objArr2.length);
            v62Var.c = objArr3;
            length = objArr3.length - 1;
        }
        Object[][] objArr4 = v62Var.c;
        objArr4[length] = new Object[]{qg2Var, e3Var};
        final o31 o31VarA = za3Var.a(new dr2(v62Var.a, v62Var.b, objArr4));
        if (o31VarA == null) {
            o.warning("Was not able to create subchannel for " + socketAddress);
            throw new IllegalStateException("Can't create subchannel");
        }
        hi0 hi0Var = new hi0(o31VarA, bt3.IDLE, e3Var);
        e3Var.b = hi0Var;
        this.g.put(socketAddress, hi0Var);
        if (o31VarA.a.b.a.get(y25.d) == null) {
            e3Var.a = e44.a(bt3.READY);
        }
        o31VarA.c(new vs4() { // from class: com.snap.camerakit.internal.qs0
            @Override // com.snap.camerakit.internal.vs4
            public final void a(e44 e44Var) {
                this.a.i(o31VarA, e44Var);
            }
        });
        return o31VarA;
    }

    public final void h(hi0 hi0Var) {
        bt3 bt3Var = hi0Var.b;
        bt3 bt3Var2 = bt3.READY;
        if (bt3Var != bt3Var2) {
            return;
        }
        e44 e44Var = hi0Var.c.a;
        bt3 bt3Var3 = e44Var.a;
        if (bt3Var3 == bt3Var2) {
            j(bt3Var2, new b13(new wv3((o31) gt0.a(hi0Var.a, "subchannel"), lg2.e, false)));
            return;
        }
        bt3 bt3Var4 = bt3.TRANSIENT_FAILURE;
        if (bt3Var3 == bt3Var4) {
            j(bt3Var4, new xx(wv3.a(e44Var.b)));
        } else if (this.m != bt3Var4) {
            j(bt3Var3, new xx(wv3.d));
        }
    }

    public final void i(o31 o31Var, e44 e44Var) {
        bt3 bt3Var = e44Var.a;
        hi0 hi0Var = (hi0) this.g.get(g(o31Var));
        if (hi0Var == null || hi0Var.a != o31Var || bt3Var == bt3.SHUTDOWN) {
            return;
        }
        bt3 bt3Var2 = bt3.IDLE;
        if (bt3Var == bt3Var2) {
            this.f.e();
        }
        hi0.a(hi0Var, bt3Var);
        bt3 bt3Var3 = this.l;
        bt3 bt3Var4 = bt3.TRANSIENT_FAILURE;
        if (bt3Var3 == bt3Var4 || this.m == bt3Var4) {
            if (bt3Var == bt3.CONNECTING) {
                return;
            }
            if (bt3Var == bt3Var2) {
                b();
                return;
            }
        }
        int i = tw5.a[bt3Var.ordinal()];
        if (i == 1) {
            dd ddVar = this.h;
            ddVar.b = 0;
            ddVar.c = 0;
            this.l = bt3Var2;
            j(bt3Var2, new i80(this, this));
            return;
        }
        if (i == 2) {
            bt3 bt3Var5 = bt3.CONNECTING;
            this.l = bt3Var5;
            j(bt3Var5, new xx(wv3.d));
            return;
        }
        if (i == 3) {
            d74 d74Var = this.k;
            if (d74Var != null) {
                d74Var.a();
                this.k = null;
            }
            for (hi0 hi0Var2 : this.g.values()) {
                if (!hi0Var2.a.equals(hi0Var.a)) {
                    hi0Var2.a.b();
                }
            }
            this.g.clear();
            bt3 bt3Var6 = bt3.READY;
            hi0.a(hi0Var, bt3Var6);
            this.g.put(g(hi0Var.a), hi0Var);
            dd ddVar2 = this.h;
            SocketAddress socketAddressG = g(o31Var);
            for (int i2 = 0; i2 < ddVar2.a.size(); i2++) {
                int iIndexOf = ((q12) ddVar2.a.get(i2)).a.indexOf(socketAddressG);
                if (iIndexOf != -1) {
                    ddVar2.b = i2;
                    ddVar2.c = iIndexOf;
                    break;
                }
            }
            this.l = bt3Var6;
            h(hi0Var);
            return;
        }
        if (i != 4) {
            throw new IllegalArgumentException("Unsupported state:" + bt3Var);
        }
        if (this.h.c() && ((hi0) this.g.get(this.h.a())).a == o31Var && this.h.b()) {
            d74 d74Var2 = this.k;
            if (d74Var2 != null) {
                d74Var2.a();
                this.k = null;
            }
            b();
        }
        dd ddVar3 = this.h;
        if (ddVar3 == null || ddVar3.c()) {
            return;
        }
        int size = this.g.size();
        List list = this.h.a;
        if (size < (list != null ? list.size() : 0)) {
            return;
        }
        Iterator it = this.g.values().iterator();
        while (it.hasNext()) {
            if (!((hi0) it.next()).d) {
                return;
            }
        }
        bt3 bt3Var7 = bt3.TRANSIENT_FAILURE;
        this.l = bt3Var7;
        j(bt3Var7, new xx(wv3.a(e44Var.b)));
        int i3 = this.i + 1;
        this.i = i3;
        List list2 = this.h.a;
        if (i3 >= (list2 != null ? list2.size() : 0) || this.j) {
            this.j = false;
            this.i = 0;
            this.f.e();
        }
    }

    public final void j(bt3 bt3Var, xi4 xi4Var) {
        if (bt3Var == this.m && (bt3Var == bt3.IDLE || bt3Var == bt3.CONNECTING)) {
            return;
        }
        this.m = bt3Var;
        this.f.c(bt3Var, xi4Var);
    }

    public final void k() {
        if (this.n) {
            d74 d74Var = this.k;
            if (d74Var != null) {
                gw3 gw3Var = d74Var.a;
                if (!gw3Var.c && !gw3Var.b) {
                    return;
                }
            }
            try {
                hj4 hj4VarD = this.f.d();
                n66 n66Var = new n66(this);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                ScheduledExecutorService scheduledExecutorServiceB = this.f.b();
                hj4VarD.getClass();
                gw3 gw3Var2 = new gw3(n66Var);
                this.k = new d74(gw3Var2, scheduledExecutorServiceB.schedule(new hm3(hj4VarD, gw3Var2, n66Var), 250L, timeUnit));
            } catch (NullPointerException unused) {
            }
        }
    }
}
