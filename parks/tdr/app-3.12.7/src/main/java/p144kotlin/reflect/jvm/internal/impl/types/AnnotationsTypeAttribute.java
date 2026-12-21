package p144kotlin.reflect.jvm.internal.impl.types;

import Qa.d;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.O;
import p144kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import p144kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationsKt;

/* JADX INFO: compiled from: AnnotationsTypeAttribute.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class AnnotationsTypeAttribute extends TypeAttribute<AnnotationsTypeAttribute> {
    private final Annotations annotations;

    public AnnotationsTypeAttribute(Annotations annotations) {
        C4448t.f(annotations, "annotations");
        this.annotations = annotations;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AnnotationsTypeAttribute) {
            return C4448t.a(((AnnotationsTypeAttribute) obj).annotations, this.annotations);
        }
        return false;
    }

    public final Annotations getAnnotations() {
        return this.annotations;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.types.TypeAttribute
    public d<? extends AnnotationsTypeAttribute> getKey() {
        return O.b(AnnotationsTypeAttribute.class);
    }

    public int hashCode() {
        return this.annotations.hashCode();
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.types.TypeAttribute
    public AnnotationsTypeAttribute add(AnnotationsTypeAttribute annotationsTypeAttribute) {
        return annotationsTypeAttribute == null ? this : new AnnotationsTypeAttribute(AnnotationsKt.composeAnnotations(this.annotations, annotationsTypeAttribute.annotations));
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.types.TypeAttribute
    public AnnotationsTypeAttribute intersect(AnnotationsTypeAttribute annotationsTypeAttribute) {
        if (C4448t.a(annotationsTypeAttribute, this)) {
            return this;
        }
        return null;
    }
}
