package p144kotlin.jvm.internal;

import Ja.b;
import Qa.c;
import Qa.f;
import Qa.l;
import Qa.q;
import Qa.r;
import Qa.u;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: kotlin.jvm.internal.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CallableReference.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public abstract class AbstractC4435f implements c, Serializable {
    public static final Object NO_RECEIVER = a.f47281a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient c reflected;
    private final String signature;

    /* JADX INFO: renamed from: kotlin.jvm.internal.f$a */
    /* JADX INFO: compiled from: CallableReference.java */
    private static class a implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f47281a = new a();

        private a() {
        }
    }

    public AbstractC4435f() {
        this(NO_RECEIVER);
    }

    @Override // Qa.c
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // Qa.c
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public c compute() {
        c cVar = this.reflected;
        if (cVar != null) {
            return cVar;
        }
        c cVarComputeReflected = computeReflected();
        this.reflected = cVarComputeReflected;
        return cVarComputeReflected;
    }

    protected abstract c computeReflected();

    @Override // Qa.b
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // Qa.c
    public String getName() {
        return this.name;
    }

    public f getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? O.c(cls) : O.b(cls);
    }

    @Override // Qa.c
    public List<l> getParameters() {
        return getReflected().getParameters();
    }

    protected c getReflected() {
        c cVarCompute = compute();
        if (cVarCompute != this) {
            return cVarCompute;
        }
        throw new b();
    }

    @Override // Qa.c
    public q getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // Qa.c
    public List<r> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // Qa.c
    public u getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // Qa.c
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // Qa.c
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // Qa.c
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // Qa.c
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    protected AbstractC4435f(Object obj) {
        this(obj, null, null, null, false);
    }

    protected AbstractC4435f(Object obj, Class cls, String str, String str2, boolean z10) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z10;
    }
}
