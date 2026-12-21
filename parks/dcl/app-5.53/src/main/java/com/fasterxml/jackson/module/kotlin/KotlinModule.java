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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR!\u0010\u000b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/fasterxml/jackson/module/kotlin/KotlinModule;", "Lcom/fasterxml/jackson/databind/module/SimpleModule;", "<init>", "()V", "Lcom/fasterxml/jackson/databind/Module$SetupContext;", "context", "", "setupModule", "(Lcom/fasterxml/jackson/databind/Module$SetupContext;)V", "Ljava/util/HashSet;", "Ljava/lang/Class;", "impliedClasses", "Ljava/util/HashSet;", "getImpliedClasses", "()Ljava/util/HashSet;", "Companion", "jackson-module-kotlin"}, k = 1, mv = {1, 4, 0})
public final class KotlinModule extends SimpleModule {
    private static final long serialVersionUID = 1;
    private final HashSet<Class<?>> impliedClasses;

    public KotlinModule() {
        super(PackageVersion.VERSION);
        this.impliedClasses = new HashSet<>(SetsKt.setOf(new Class[]{Pair.class, Triple.class}));
    }

    public final HashSet<Class<?>> getImpliedClasses() {
        return this.impliedClasses;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.fasterxml.jackson.module.kotlin.KotlinModule$setupModule$1] */
    @Override // com.fasterxml.jackson.databind.module.SimpleModule, com.fasterxml.jackson.databind.Module
    public void setupModule(final Module.SetupContext context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        super.setupModule(context);
        ?? r0 = new Function2<Class<?>, Class<?>, Unit>() { // from class: com.fasterxml.jackson.module.kotlin.KotlinModule.setupModule.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Class<?>) obj, (Class<?>) obj2);
                return Unit.INSTANCE;
            }

            public final void invoke(Class<?> cls, Class<?> cls2) {
                Intrinsics.checkParameterIsNotNull(cls, "clazz");
                Intrinsics.checkParameterIsNotNull(cls2, "mixin");
                KotlinModule.this.getImpliedClasses().add(cls);
                context.setMixInAnnotations(cls, cls2);
            }
        };
        context.appendAnnotationIntrospector(new KotlinNamesAnnotationIntrospector(this));
        r0.invoke(IntRange.class, ClosedRangeMixin.class);
        r0.invoke(CharRange.class, ClosedRangeMixin.class);
        r0.invoke(LongRange.class, ClosedRangeMixin.class);
    }
}
