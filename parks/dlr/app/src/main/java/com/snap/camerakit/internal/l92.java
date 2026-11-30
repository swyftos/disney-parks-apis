package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l92 implements hc {
    public final a6 a;
    public final /* synthetic */ tl4 b;

    public l92(tl4 tl4Var, a6 a6Var) {
        this.b = tl4Var;
        this.a = a6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v5, types: [com.snap.camerakit.internal.u92, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.snap.camerakit.internal.hc
    public final Object a() throws Throwable {
        ql2 ql2Var;
        ?? r6;
        Object obj;
        ql2 ql2Var2 = ql2.INTERNAL_ERROR;
        IOException e = null;
        try {
            try {
                if (!this.a.m(true, this)) {
                    throw new IOException("Required SETTINGS preface not received");
                }
                while (this.a.m(false, this)) {
                }
                ql2 ql2Var3 = ql2.NO_ERROR;
                try {
                    ql2Var2 = ql2.CANCEL;
                    this.b.n(ql2Var3, ql2Var2, null);
                    bf3.o(this.a);
                    obj = ql2Var3;
                } catch (IOException e2) {
                    e = e2;
                    ql2Var2 = ql2.PROTOCOL_ERROR;
                    tl4 tl4Var = this.b;
                    tl4Var.n(ql2Var2, ql2Var2, e);
                    bf3.o(this.a);
                    obj = tl4Var;
                }
                this = u92.a;
                return this;
            } catch (Throwable th) {
                ql2Var = obj;
                th = th;
                r6 = this;
                r6.b.n(ql2Var, ql2Var2, e);
                bf3.o(r6.a);
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
        } catch (Throwable th2) {
            th = th2;
            ql2Var = ql2Var2;
            this = this;
            r6.b.n(ql2Var, ql2Var2, e);
            bf3.o(r6.a);
            throw th;
        }
    }
}
