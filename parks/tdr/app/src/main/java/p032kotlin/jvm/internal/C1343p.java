package p032kotlin.jvm.internal;

import Qa.c;
import Qa.g;

/* JADX INFO: renamed from: kotlin.jvm.internal.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FunctionReference.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class C1343p extends AbstractC1333f implements InterfaceC1342o, g {
    private final int arity;
    private final int flags;

    public C1343p(int i) {
        this(i, AbstractC1333f.NO_RECEIVER, null, null, null, 0);
    }

    @Override // p032kotlin.jvm.internal.AbstractC1333f
    protected c computeReflected() {
        return O.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1343p) {
            C1343p c1343p = (C1343p) obj;
            return getName().equals(c1343p.getName()) && getSignature().equals(c1343p.getSignature()) && this.flags == c1343p.flags && this.arity == c1343p.arity && C1346t.a(getBoundReceiver(), c1343p.getBoundReceiver()) && C1346t.a(getOwner(), c1343p.getOwner());
        }
        if (obj instanceof g) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // p032kotlin.jvm.internal.InterfaceC1342o
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return (((getOwner() == null ? 0 : getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // Qa.g
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // Qa.g
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // Qa.g
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // Qa.g
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // p032kotlin.jvm.internal.AbstractC1333f, Qa.c
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        c cVarCompute = compute();
        if (cVarCompute != this) {
            return cVarCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    public C1343p(int i, Object obj) {
        this(i, obj, null, null, null, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p032kotlin.jvm.internal.AbstractC1333f
    public g getReflected() {
        return (g) super.getReflected();
    }

    public C1343p(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = i2 >> 1;
    }
}
