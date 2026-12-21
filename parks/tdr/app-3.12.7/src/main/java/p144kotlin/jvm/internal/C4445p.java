package p144kotlin.jvm.internal;

import Qa.c;
import Qa.g;

/* JADX INFO: renamed from: kotlin.jvm.internal.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FunctionReference.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class C4445p extends AbstractC4435f implements InterfaceC4444o, g {
    private final int arity;
    private final int flags;

    public C4445p(int i10) {
        this(i10, AbstractC4435f.NO_RECEIVER, null, null, null, 0);
    }

    @Override // p144kotlin.jvm.internal.AbstractC4435f
    protected c computeReflected() {
        return O.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C4445p) {
            C4445p c4445p = (C4445p) obj;
            return getName().equals(c4445p.getName()) && getSignature().equals(c4445p.getSignature()) && this.flags == c4445p.flags && this.arity == c4445p.arity && C4448t.a(getBoundReceiver(), c4445p.getBoundReceiver()) && C4448t.a(getOwner(), c4445p.getOwner());
        }
        if (obj instanceof g) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // p144kotlin.jvm.internal.InterfaceC4444o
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

    @Override // p144kotlin.jvm.internal.AbstractC4435f, Qa.c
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

    public C4445p(int i10, Object obj) {
        this(i10, obj, null, null, null, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p144kotlin.jvm.internal.AbstractC4435f
    public g getReflected() {
        return (g) super.getReflected();
    }

    public C4445p(int i10, Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, (i11 & 1) == 1);
        this.arity = i10;
        this.flags = i11 >> 1;
    }
}
