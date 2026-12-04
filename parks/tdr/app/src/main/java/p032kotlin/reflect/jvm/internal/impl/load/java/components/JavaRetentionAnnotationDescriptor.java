package p032kotlin.reflect.jvm.internal.impl.load.java.components;

import Ka.a;
import Qa.m;
import java.util.Map;
import p032kotlin.collections.M;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.H;
import p032kotlin.jvm.internal.O;
import p032kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import p032kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import p032kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import p032kotlin.reflect.jvm.internal.impl.name.Name;
import p032kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import p032kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import p032kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import p079za.w;

/* JADX INFO: compiled from: JavaAnnotationMapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class JavaRetentionAnnotationDescriptor extends JavaAnnotationDescriptor {
    static final /* synthetic */ m<Object>[] $$delegatedProperties = {O.g(new H(JavaRetentionAnnotationDescriptor.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0))};
    private final NotNullLazyValue allValueArguments$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaRetentionAnnotationDescriptor(JavaAnnotation annotation, LazyJavaResolverContext c) {
        super(c, annotation, StandardNames.FqNames.retention);
        C1346t.f(annotation, "annotation");
        C1346t.f(c, "c");
        this.allValueArguments$delegate = c.getStorageManager().createLazyValue(new a(this) { // from class: kotlin.reflect.jvm.internal.impl.load.java.components.JavaRetentionAnnotationDescriptor$$Lambda$0
            private final JavaRetentionAnnotationDescriptor arg$0;

            {
                this.arg$0 = this;
            }

            @Override // Ka.a
            public Object invoke() {
                return JavaRetentionAnnotationDescriptor.allValueArguments_delegate$lambda$1(this.arg$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map allValueArguments_delegate$lambda$1(JavaRetentionAnnotationDescriptor javaRetentionAnnotationDescriptor) {
        ConstantValue<?> constantValueMapJavaRetentionArgument$descriptors_jvm = JavaAnnotationTargetMapper.INSTANCE.mapJavaRetentionArgument$descriptors_jvm(javaRetentionAnnotationDescriptor.getFirstArgument());
        Map mapE = constantValueMapJavaRetentionArgument$descriptors_jvm != null ? M.e(w.a(JavaAnnotationMapper.INSTANCE.getRETENTION_ANNOTATION_VALUE$descriptors_jvm(), constantValueMapJavaRetentionArgument$descriptors_jvm)) : null;
        return mapE == null ? M.h() : mapE;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationDescriptor, p032kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    public Map<Name, ConstantValue<?>> getAllValueArguments() {
        return (Map) StorageKt.getValue(this.allValueArguments$delegate, this, (m<?>) $$delegatedProperties[0]);
    }
}
