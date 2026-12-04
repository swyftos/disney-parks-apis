package p032kotlin.reflect.jvm.internal.impl.types;

import Qa.d;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.O;
import p032kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import p032kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationsKt;

/* JADX INFO: compiled from: AnnotationsTypeAttribute.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class AnnotationsTypeAttribute extends TypeAttribute<AnnotationsTypeAttribute> {
    private final Annotations annotations;

    public AnnotationsTypeAttribute(Annotations annotations) {
        C1346t.f(annotations, "annotations");
        this.annotations = annotations;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AnnotationsTypeAttribute) {
            return C1346t.a(((AnnotationsTypeAttribute) obj).annotations, this.annotations);
        }
        return false;
    }

    public final Annotations getAnnotations() {
        return this.annotations;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.types.TypeAttribute
    public d<? extends AnnotationsTypeAttribute> getKey() {
        return O.b(AnnotationsTypeAttribute.class);
    }

    public int hashCode() {
        return this.annotations.hashCode();
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.types.TypeAttribute
    public AnnotationsTypeAttribute add(AnnotationsTypeAttribute annotationsTypeAttribute) {
        return annotationsTypeAttribute == null ? this : new AnnotationsTypeAttribute(AnnotationsKt.composeAnnotations(this.annotations, annotationsTypeAttribute.annotations));
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.types.TypeAttribute
    public AnnotationsTypeAttribute intersect(AnnotationsTypeAttribute annotationsTypeAttribute) {
        if (C1346t.a(annotationsTypeAttribute, this)) {
            return this;
        }
        return null;
    }
}
