package p032kotlin.jvm.internal;

import Qa.c;
import Qa.m;

/* JADX INFO: compiled from: PropertyReference.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public abstract class J extends AbstractC1333f implements m {
    private final boolean syntheticJavaProperty;

    public J() {
        this.syntheticJavaProperty = false;
    }

    @Override // p032kotlin.jvm.internal.AbstractC1333f
    public c compute() {
        return this.syntheticJavaProperty ? this : super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof J) {
            J j = (J) obj;
            return getOwner().equals(j.getOwner()) && getName().equals(j.getName()) && getSignature().equals(j.getSignature()) && C1346t.a(getBoundReceiver(), j.getBoundReceiver());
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
    @Override // p032kotlin.jvm.internal.AbstractC1333f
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

    public J(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.syntheticJavaProperty = (i & 2) == 2;
    }
}
