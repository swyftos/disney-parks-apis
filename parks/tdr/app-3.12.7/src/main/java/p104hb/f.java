package p104hb;

import Ka.a;
import Qa.d;
import java.lang.annotation.Annotation;
import java.util.List;
import p130jb.b;
import p130jb.m;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.U;
import p157lb.AbstractC4457b;
import p337za.G;
import p337za.k;
import p337za.l;
import p337za.o;

/* JADX INFO: compiled from: PolymorphicSerializer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0019\u001a\u00020\u00148VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lhb/f;", "", "T", "Llb/b;", "LQa/d;", "baseClass", "<init>", "(LQa/d;)V", "", "toString", "()Ljava/lang/String;", "a", "LQa/d;", "f", "()LQa/d;", "", "", "b", "Ljava/util/List;", "_annotations", "Ljb/f;", "c", "Lza/k;", "getDescriptor", "()Ljb/f;", "descriptor", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f<T> extends AbstractC4457b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d<T> baseClass;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<? extends Annotation> _annotations;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final k descriptor;

    public f(d<T> baseClass) {
        C4448t.f(baseClass, "baseClass");
        this.baseClass = baseClass;
        this._annotations = C4423q.k();
        this.descriptor = l.b(o.PUBLICATION, new a() { // from class: hb.d
            @Override // Ka.a
            public final Object invoke() {
                return f.i(this.f34280a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p130jb.f i(final f fVar) {
        return b.c(p130jb.l.d("kotlinx.serialization.Polymorphic", jb.d.a.f37670a, new p130jb.f[0], new Ka.l() { // from class: hb.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return f.j(this.f34281a, (p130jb.a) obj);
            }
        }), fVar.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j(f fVar, p130jb.a buildSerialDescriptor) {
        C4448t.f(buildSerialDescriptor, "$this$buildSerialDescriptor");
        p130jb.a.b(buildSerialDescriptor, "type", p117ib.a.E(U.f47262a).getDescriptor(), null, false, 12, null);
        p130jb.a.b(buildSerialDescriptor, "value", p130jb.l.e("kotlinx.serialization.Polymorphic<" + fVar.f().getSimpleName() + '>', m.a.f37701a, new p130jb.f[0], null, 8, null), null, false, 12, null);
        buildSerialDescriptor.h(fVar._annotations);
        return G.f62060a;
    }

    @Override // p157lb.AbstractC4457b
    public d<T> f() {
        return this.baseClass;
    }

    @Override // p104hb.b, p104hb.j, p104hb.a
    public p130jb.f getDescriptor() {
        return (p130jb.f) this.descriptor.getValue();
    }

    public String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + f() + ')';
    }
}
