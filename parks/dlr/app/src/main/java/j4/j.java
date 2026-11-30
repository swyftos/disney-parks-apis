package j4;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class j extends o<Float> implements p.a {
    j(n.a... aVarArr) {
        super(aVarArr);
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
    @Override // j4.p.a
    public float D(float f6) {
        float fN;
        float fN2;
        float f7;
        if (f6 <= 0.0f) {
            n.a aVar = (n.a) this.f17167e.get(0);
            n.a aVar2 = (n.a) this.f17167e.get(1);
            fN = aVar.n();
            fN2 = aVar2.n();
            float fB = aVar.b();
            float fB2 = aVar2.b();
            m mVarC = aVar2.c();
            if (mVarC != null) {
                f6 = mVarC.getInterpolation(f6);
            }
            f7 = (f6 - fB) / (fB2 - fB);
            v<T> vVar = this.f17168f;
            if (vVar != 0) {
                return ((Float) vVar.evaluate(f7, Float.valueOf(fN), Float.valueOf(fN2))).floatValue();
            }
        } else if (f6 >= 1.0f) {
            n.a aVar3 = (n.a) this.f17167e.get(this.f17163a - 2);
            n.a aVar4 = (n.a) this.f17167e.get(this.f17163a - 1);
            fN = aVar3.n();
            fN2 = aVar4.n();
            float fB3 = aVar3.b();
            float fB4 = aVar4.b();
            m mVarC2 = aVar4.c();
            if (mVarC2 != null) {
                f6 = mVarC2.getInterpolation(f6);
            }
            f7 = (f6 - fB3) / (fB4 - fB3);
            v<T> vVar2 = this.f17168f;
            if (vVar2 != 0) {
                return ((Float) vVar2.evaluate(f7, Float.valueOf(fN), Float.valueOf(fN2))).floatValue();
            }
        } else {
            n.a aVar5 = (n.a) this.f17167e.get(0);
            int i6 = 1;
            while (true) {
                int i7 = this.f17163a;
                if (i6 >= i7) {
                    return ((Float) ((n) this.f17167e.get(i7 - 1)).d()).floatValue();
                }
                n.a aVar6 = (n.a) this.f17167e.get(i6);
                if (f6 < aVar6.b()) {
                    m mVarC3 = aVar6.c();
                    float fB5 = (f6 - aVar5.b()) / (aVar6.b() - aVar5.b());
                    float fN3 = aVar5.n();
                    float fN4 = aVar6.n();
                    if (mVarC3 != null) {
                        fB5 = mVarC3.getInterpolation(fB5);
                    }
                    v<T> vVar3 = this.f17168f;
                    return vVar3 == 0 ? fN3 + (fB5 * (fN4 - fN3)) : ((Float) vVar3.evaluate(fB5, Float.valueOf(fN3), Float.valueOf(fN4))).floatValue();
                }
                i6++;
                aVar5 = aVar6;
            }
        }
        return fN + (f7 * (fN2 - fN));
    }

    @Override // j4.p
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public j m67clone() {
        List<n<T>> list = this.f17167e;
        int size = list.size();
        n.a[] aVarArr = new n.a[size];
        for (int i6 = 0; i6 < size; i6++) {
            aVarArr[i6] = (n.a) ((n) list.get(i6)).clone();
        }
        return new j(aVarArr);
    }

    @Override // j4.p
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Float H(float f6) {
        return Float.valueOf(D(f6));
    }
}
