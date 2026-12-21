package p144kotlin.jvm.internal;

import Qa.c;
import Qa.m;

/* JADX INFO: compiled from: PropertyReference.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public abstract class J extends AbstractC4435f implements m {
    private final boolean syntheticJavaProperty;

    public J() {
        this.syntheticJavaProperty = false;
    }

    @Override // p144kotlin.jvm.internal.AbstractC4435f
    public c compute() {
        return this.syntheticJavaProperty ? this : super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof J) {
            J j10 = (J) obj;
            return getOwner().equals(j10.getOwner()) && getName().equals(j10.getName()) && getSignature().equals(j10.getSignature()) && C4448t.a(getBoundReceiver(), j10.getBoundReceiver());
        }
        if (obj instanceof m) {
            return obj.equals(compute());
        }
        return false;
    }

    public int hashCode() {
        return (((getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // Qa.m
    public boolean isConst() {
        return getReflected().isConst();
    }

    @Override // Qa.m
    public boolean isLateinit() {
        return getReflected().isLateinit();
    }

    public String toString() {
        c cVarCompute = compute();
        if (cVarCompute != this) {
            return cVarCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p144kotlin.jvm.internal.AbstractC4435f
    public m getReflected() {
        if (this.syntheticJavaProperty) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        return (m) super.getReflected();
    }

    public J(Object obj) {
        super(obj);
        this.syntheticJavaProperty = false;
    }

    public J(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, (i10 & 1) == 1);
        this.syntheticJavaProperty = (i10 & 2) == 2;
    }
}
