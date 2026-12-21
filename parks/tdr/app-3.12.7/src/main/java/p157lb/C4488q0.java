package p157lb;

import java.lang.annotation.Annotation;
import java.util.List;
import p130jb.f;
import p130jb.m;
import p130jb.n;
import p144kotlin.KotlinNothingValueException;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: lb.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NothingSerialDescriptor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010%\u001a\u00020 8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010(\u001a\u00020\t8\u0016X\u0096D¢\u0006\f\n\u0004\b\r\u0010&\u001a\u0004\b'\u0010\u0019R\u0014\u0010*\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u001f¨\u0006+"}, d2 = {"Llb/q0;", "Ljb/f;", "<init>", "()V", "", "a", "()Ljava/lang/Void;", "", "index", "", "e", "(I)Ljava/lang/String;", "name", "c", "(Ljava/lang/String;)I", "", "i", "(I)Z", "g", "(I)Ljb/f;", "", "", "f", "(I)Ljava/util/List;", "toString", "()Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Ljb/m;", "b", "Ljb/m;", "getKind", "()Ljb/m;", "kind", "Ljava/lang/String;", "h", "serialName", "d", "elementsCount", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C4488q0 implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4488q0 f47627a = new C4488q0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final m kind = n.d.f37706a;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final String serialName = "kotlin.Nothing";

    private C4488q0() {
    }

    private final Void a() {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // p130jb.f
    public int c(String name) {
        C4448t.f(name, "name");
        a();
        throw new KotlinNothingValueException();
    }

    @Override // p130jb.f
    /* JADX INFO: renamed from: d */
    public int getElementsCount() {
        return 0;
    }

    @Override // p130jb.f
    public String e(int index) {
        a();
        throw new KotlinNothingValueException();
    }

    public boolean equals(Object other) {
        return this == other;
    }

    @Override // p130jb.f
    public List<Annotation> f(int index) {
        a();
        throw new KotlinNothingValueException();
    }

    @Override // p130jb.f
    public f g(int index) {
        a();
        throw new KotlinNothingValueException();
    }

    @Override // p130jb.f
    public m getKind() {
        return kind;
    }

    @Override // p130jb.f
    /* JADX INFO: renamed from: h */
    public String getSerialName() {
        return serialName;
    }

    public int hashCode() {
        return getSerialName().hashCode() + (getKind().hashCode() * 31);
    }

    @Override // p130jb.f
    public boolean i(int index) {
        a();
        throw new KotlinNothingValueException();
    }

    public String toString() {
        return "NothingSerialDescriptor";
    }
}
