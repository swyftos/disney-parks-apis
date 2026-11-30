package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wx extends g80 {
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
        b75 b75VarC = (b75) zz1Var.s(obj, j);
        b75 b75Var = (b75) zz1Var.s(obj2, j);
        int size = b75VarC.size();
        int size2 = b75Var.size();
        if (size > 0 && size2 > 0) {
            if (!((a91) b75VarC).a) {
                b75VarC = b75VarC.c(size2 + size);
            }
            b75VarC.addAll(b75Var);
        }
        if (size > 0) {
            b75Var = b75VarC;
        }
        zz1Var.c(j, obj, b75Var);
    }

    @Override // com.snap.camerakit.internal.g80
    public final void b(Object obj, long j) {
        ((a91) ((b75) ca2.c.s(obj, j))).a = false;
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
    public final List c(Object obj, long j) {
        zz1 zz1Var = ca2.c;
        b75 b75Var = (b75) zz1Var.s(obj, j);
        if (((a91) b75Var).a) {
            return b75Var;
        }
        int size = b75Var.size();
        b75 b75VarC = b75Var.c(size == 0 ? 10 : size * 2);
        zz1Var.c(j, obj, b75VarC);
        return b75VarC;
    }
}
