package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensesComponent;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e22 implements LensesComponent.Repository {
    public final hx a;
    public final nj1 b;

    public e22(hx hxVar, nj1 nj1Var) {
        vc0.j(hxVar, "lensRepositoryProvider");
        this.a = hxVar;
        this.b = nj1Var;
    }

    public static final void b() {
    }

    public static final void c(gc0 gc0Var) {
        vc0.j(gc0Var, "$subscription");
        gc0Var.c();
    }

    public final Closeable a(long j, LensesComponent.Repository.QueryCriteria queryCriteria, Consumer consumer) {
        kw0 tb0Var;
        d70 d70VarG;
        ae2 ae2VarG;
        ae2 ae2VarA;
        if (this.b.b) {
            fu0.a.f("DefaultLensRepository", "Parent has been disposed already, calling back with Result.None", new Object[0]);
            consumer.accept(LensesComponent.Repository.Result.None.INSTANCE);
            return new Closeable() { // from class: com.snap.camerakit.internal.c22
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    e22.b();
                }
            };
        }
        if (queryCriteria instanceof LensesComponent.Repository.QueryCriteria.Available) {
            Set<String> groupIds = ((LensesComponent.Repository.QueryCriteria.Available) queryCriteria).getGroupIds();
            ArrayList arrayList = new ArrayList(t26.e(groupIds, 10));
            Iterator<T> it = groupIds.iterator();
            while (it.hasNext()) {
                b56 b56Var = (b56) this.a.a((String) it.next());
                Object objZ = (b56Var == null || (ae2VarA = b56Var.a(eb5.a)) == null) ? null : ae2VarA.z(y7.a);
                if (objZ == null) {
                    objZ = ae2.G(y7.a);
                }
                arrayList.add(objZ);
            }
            d70VarG = ae2.r(arrayList, new ai1(queryCriteria));
        } else {
            if (!(queryCriteria instanceof LensesComponent.Repository.QueryCriteria.ById)) {
                throw new vh3();
            }
            LensesComponent.Repository.QueryCriteria.ById byId = (LensesComponent.Repository.QueryCriteria.ById) queryCriteria;
            String id = byId.getId();
            if (id == null) {
                tb0Var = sl0.a;
            } else {
                String string = id.toString();
                tb0Var = rn.l(string) ? sl0.a : new tb0(string);
            }
            if (tb0Var instanceof tb0) {
                b56 b56Var2 = (b56) this.a.a(byId.getGroupId());
                if (b56Var2 == null || (ae2VarG = b56Var2.a(new dl5((tb0) tb0Var))) == null) {
                    ae2VarG = ae2.G(y7.a);
                }
                d70VarG = ae2VarG.A(new bs1(queryCriteria)).z(LensesComponent.Repository.Result.None.INSTANCE);
            } else {
                d70VarG = ae2.G(LensesComponent.Repository.Result.None.INSTANCE);
            }
        }
        d70 d70VarG2 = d70VarG;
        if (j < LongCompanionObject.MAX_VALUE) {
            d70VarG2 = d70VarG.g(j);
        }
        final gc0 gc0VarH = d70VarG2.h(new dy0(consumer), new y71(consumer), oi4.c);
        this.b.a(gc0VarH);
        return new Closeable() { // from class: com.snap.camerakit.internal.d22
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                e22.c(gc0VarH);
            }
        };
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Repository
    public final void get(LensesComponent.Repository.QueryCriteria queryCriteria, Consumer consumer) {
        vc0.j(queryCriteria, "queryCriteria");
        vc0.j(consumer, "onResult");
        a(1L, queryCriteria, consumer);
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Repository
    public final Closeable observe(LensesComponent.Repository.QueryCriteria queryCriteria, Consumer consumer) {
        vc0.j(queryCriteria, "queryCriteria");
        vc0.j(consumer, "onResult");
        return a(LongCompanionObject.MAX_VALUE, queryCriteria, consumer);
    }
}
