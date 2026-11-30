package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.databind.Module;
import com.fasterxml.jackson.databind.module.SimpleModule;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.CharRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;

/* JADX INFO: compiled from: KotlinModule.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR!\u0010\u000b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/fasterxml/jackson/module/kotlin/KotlinModule;", "Lcom/fasterxml/jackson/databind/module/SimpleModule;", "<init>", "()V", "Lcom/fasterxml/jackson/databind/Module$SetupContext;", "context", "", "setupModule", "(Lcom/fasterxml/jackson/databind/Module$SetupContext;)V", "Ljava/util/HashSet;", "Ljava/lang/Class;", "impliedClasses", "Ljava/util/HashSet;", "getImpliedClasses", "()Ljava/util/HashSet;", "Companion", "jackson-module-kotlin"}, k = 1, mv = {1, 4, 0})
public final class KotlinModule extends SimpleModule {
    private static final long serialVersionUID = 1;
    private final HashSet<Class<?>> impliedClasses;

    public KotlinModule() {
        super(PackageVersion.VERSION);
        this.impliedClasses = new HashSet<>(SetsKt.setOf((Object[]) new Class[]{Pair.class, Triple.class}));
    }

    public final HashSet<Class<?>> getImpliedClasses() {
        return this.impliedClasses;
    }

    @Override // com.fasterxml.jackson.databind.module.SimpleModule, com.fasterxml.jackson.databind.Module
    public void setupModule(final Module.SetupContext context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        super.setupModule(context);
        Function2<Class<?>, Class<?>, Unit> function2 = new Function2<Class<?>, Class<?>, Unit>() { // from class: com.fasterxml.jackson.module.kotlin.KotlinModule.setupModule.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Class<?> cls, Class<?> cls2) {
                invoke2(cls, cls2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Class<?> clazz, Class<?> mixin) {
                Intrinsics.checkParameterIsNotNull(clazz, "clazz");
                Intrinsics.checkParameterIsNotNull(mixin, "mixin");
                KotlinModule.this.getImpliedClasses().add(clazz);
                context.setMixInAnnotations(clazz, mixin);
            }
        };
        context.appendAnnotationIntrospector(new KotlinNamesAnnotationIntrospector(this));
        function2.invoke2(IntRange.class, ClosedRangeMixin.class);
        function2.invoke2(CharRange.class, ClosedRangeMixin.class);
        function2.invoke2(LongRange.class, ClosedRangeMixin.class);
    }
}
