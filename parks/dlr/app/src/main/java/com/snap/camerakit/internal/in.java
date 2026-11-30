package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class in extends g80 {
    public static final Class c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static List d(Object obj, long j, int i) {
        List listC;
        zz1 zz1Var = ca2.c;
        List list = (List) zz1Var.s(obj, j);
        if (list.isEmpty()) {
            if (list instanceof ap4) {
                listC = new ad4(i);
            } else {
                listC = ((list instanceof vb3) && (list instanceof b75)) ? ((b75) list).c(i) : new ArrayList(i);
            }
            zz1Var.c(j, obj, listC);
            return listC;
        }
        if (c.isAssignableFrom(list.getClass())) {
            ArrayList arrayList = new ArrayList(list.size() + i);
            arrayList.addAll(list);
            zz1Var.c(j, obj, arrayList);
            return arrayList;
        }
        if (list instanceof x94) {
            ad4 ad4Var = new ad4(list.size() + i);
            ad4Var.addAll((x94) list);
            zz1Var.c(j, obj, ad4Var);
            return ad4Var;
        }
        if ((list instanceof vb3) && (list instanceof b75)) {
            b75 b75Var = (b75) list;
            if (!((a91) b75Var).a) {
                b75 b75VarC = b75Var.c(list.size() + i);
                zz1Var.c(j, obj, b75VarC);
                return b75VarC;
            }
        }
        return list;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.snap.camerakit.internal.g80
    public final void a(long j, Object obj, Object obj2) {
        zz1 zz1Var = ca2.c;
        List list = (List) zz1Var.s(obj2, j);
        List listD = d(obj, j, list.size());
        int size = listD.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listD.addAll(list);
        }
        if (size > 0) {
            list = listD;
        }
        zz1Var.c(j, obj, list);
    }

    @Override // com.snap.camerakit.internal.g80
    public final void b(Object obj, long j) {
        Object objUnmodifiableList;
        zz1 zz1Var = ca2.c;
        List list = (List) zz1Var.s(obj, j);
        if (list instanceof ap4) {
            objUnmodifiableList = ((ap4) list).b();
        } else {
            if (c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof vb3) && (list instanceof b75)) {
                a91 a91Var = (a91) ((b75) list);
                if (a91Var.a) {
                    a91Var.a = false;
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zz1Var.c(j, obj, objUnmodifiableList);
    }

    @Override // com.snap.camerakit.internal.g80
    public final List c(Object obj, long j) {
        return d(obj, j, 10);
    }
}
