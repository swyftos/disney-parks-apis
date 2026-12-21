package expo.modules.lineargradient;

import androidx.tracing.Trace;
import expo.modules.kotlin.modules.Module;
import expo.modules.kotlin.modules.ModuleDefinitionBuilder;
import expo.modules.kotlin.modules.ModuleDefinitionData;
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeProvider;
import expo.modules.kotlin.types.LazyKType;
import expo.modules.kotlin.views.AnyViewProp;
import expo.modules.kotlin.views.ConcreteViewProp;
import expo.modules.kotlin.views.ViewDefinitionBuilder;
import expo.modules.kotlin.views.decorators.CSSPropsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lexpo/modules/lineargradient/LinearGradientModule;", "Lexpo/modules/kotlin/modules/Module;", "<init>", "()V", "definition", "Lexpo/modules/kotlin/modules/ModuleDefinitionData;", "expo-linear-gradient_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLinearGradientModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinearGradientModule.kt\nexpo/modules/lineargradient/LinearGradientModule\n+ 2 Module.kt\nexpo/modules/kotlin/modules/ModuleKt\n+ 3 ExpoTrace.kt\nexpo/modules/kotlin/tracing/ExpoTraceKt\n+ 4 Trace.kt\nandroidx/tracing/TraceKt\n+ 5 ModuleDefinitionBuilder.kt\nexpo/modules/kotlin/modules/InternalModuleDefinitionBuilder\n+ 6 ViewDefinitionBuilder.kt\nexpo/modules/kotlin/views/ViewDefinitionBuilder\n+ 7 AnyType.kt\nexpo/modules/kotlin/types/AnyTypeKt\n+ 8 AnyType.kt\nexpo/modules/kotlin/types/AnyTypeProvider\n*L\n1#1,39:1\n61#2:40\n14#3:41\n25#3:42\n27#4,3:43\n31#4:165\n94#5,9:46\n103#5,2:163\n127#6,3:55\n130#6,3:70\n127#6,3:73\n130#6,3:88\n127#6,3:91\n130#6,3:106\n127#6,3:109\n130#6,3:124\n127#6,3:127\n130#6,3:142\n127#6,3:145\n130#6,3:160\n167#7,2:58\n158#7,8:62\n167#7,2:76\n158#7,8:80\n167#7,2:94\n158#7,8:98\n167#7,2:112\n158#7,8:116\n167#7,2:130\n158#7,8:134\n167#7,2:148\n158#7,8:152\n143#8,2:60\n143#8,2:78\n143#8,2:96\n143#8,2:114\n143#8,2:132\n143#8,2:150\n*S KotlinDebug\n*F\n+ 1 LinearGradientModule.kt\nexpo/modules/lineargradient/LinearGradientModule\n*L\n7#1:40\n7#1:41\n7#1:42\n7#1:43,3\n7#1:165\n10#1:46,9\n10#1:163,2\n11#1:55,3\n11#1:70,3\n15#1:73,3\n15#1:88,3\n21#1:91,3\n21#1:106,3\n25#1:109,3\n25#1:124,3\n29#1:127,3\n29#1:142,3\n33#1:145,3\n33#1:160,3\n11#1:58,2\n11#1:62,8\n15#1:76,2\n15#1:80,8\n21#1:94,2\n21#1:98,8\n25#1:112,2\n25#1:116,8\n29#1:130,2\n29#1:134,8\n33#1:148,2\n33#1:152,8\n11#1:60,2\n15#1:78,2\n21#1:96,2\n25#1:114,2\n29#1:132,2\n33#1:150,2\n*E\n"})
public final class LinearGradientModule extends Module {
    @Override // expo.modules.kotlin.modules.Module
    @NotNull
    public ModuleDefinitionData definition() {
        Trace.beginSection("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            ModuleDefinitionBuilder moduleDefinitionBuilder = new ModuleDefinitionBuilder(this);
            moduleDefinitionBuilder.Name("ExpoLinearGradient");
            ViewDefinitionBuilder viewDefinitionBuilder = new ViewDefinitionBuilder(Reflection.getOrCreateKotlinClass(LinearGradientView.class), new LazyKType(Reflection.getOrCreateKotlinClass(LinearGradientView.class), false, new Function0<KType>() { // from class: expo.modules.lineargradient.LinearGradientModule$definition$lambda$1$$inlined$View$1
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(LinearGradientView.class);
                }
            }, 2, null), moduleDefinitionBuilder.getConverters());
            CSSPropsKt.UseCSSProps(viewDefinitionBuilder);
            LinearGradientModule$definition$1$1$1 linearGradientModule$definition$1$1$1 = new Function2() { // from class: expo.modules.lineargradient.LinearGradientModule$definition$1$1$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((LinearGradientView) obj, (int[]) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(LinearGradientView view, int[] colors) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(colors, "colors");
                    view.setColors(colors);
                }
            };
            Map<String, AnyViewProp> props = viewDefinitionBuilder.getProps();
            AnyTypeProvider anyTypeProvider = AnyTypeProvider.INSTANCE;
            AnyType anyType = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(int[].class), Boolean.FALSE));
            if (anyType == null) {
                anyType = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(int[].class), false, new Function0<KType>() { // from class: expo.modules.lineargradient.LinearGradientModule$definition$lambda$1$lambda$0$$inlined$Prop$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(int[].class);
                    }
                }), null);
            }
            props.put("colors", new ConcreteViewProp("colors", anyType, linearGradientModule$definition$1$1$1));
            LinearGradientModule$definition$1$1$2 linearGradientModule$definition$1$1$2 = new Function2() { // from class: expo.modules.lineargradient.LinearGradientModule$definition$1$1$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((LinearGradientView) obj, (float[]) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(LinearGradientView view, float[] fArr) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (fArr != null) {
                        view.setLocations(fArr);
                    }
                }
            };
            Map<String, AnyViewProp> props2 = viewDefinitionBuilder.getProps();
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(float[].class);
            Boolean bool = Boolean.TRUE;
            AnyType anyType2 = anyTypeProvider.getTypesMap().get(new Pair(orCreateKotlinClass, bool));
            if (anyType2 == null) {
                anyType2 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(float[].class), true, new Function0<KType>() { // from class: expo.modules.lineargradient.LinearGradientModule$definition$lambda$1$lambda$0$$inlined$Prop$2
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.nullableTypeOf(float[].class);
                    }
                }), null);
            }
            props2.put("locations", new ConcreteViewProp("locations", anyType2, linearGradientModule$definition$1$1$2));
            LinearGradientModule$definition$1$1$3 linearGradientModule$definition$1$1$3 = new Function2() { // from class: expo.modules.lineargradient.LinearGradientModule$definition$1$1$3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((LinearGradientView) obj, (Pair) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(LinearGradientView view, Pair pair) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    view.setStartPosition(pair != null ? ((Number) pair.getFirst()).floatValue() : 0.5f, pair != null ? ((Number) pair.getSecond()).floatValue() : 0.0f);
                }
            };
            Map<String, AnyViewProp> props3 = viewDefinitionBuilder.getProps();
            AnyType anyType3 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Pair.class), bool));
            if (anyType3 == null) {
                anyType3 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(Pair.class), true, new Function0<KType>() { // from class: expo.modules.lineargradient.LinearGradientModule$definition$lambda$1$lambda$0$$inlined$Prop$3
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        KTypeProjection.Companion companion = KTypeProjection.Companion;
                        Class cls = Float.TYPE;
                        return Reflection.nullableTypeOf(Pair.class, companion.invariant(Reflection.typeOf(cls)), companion.invariant(Reflection.typeOf(cls)));
                    }
                }), null);
            }
            props3.put("startPoint", new ConcreteViewProp("startPoint", anyType3, linearGradientModule$definition$1$1$3));
            LinearGradientModule$definition$1$1$4 linearGradientModule$definition$1$1$4 = new Function2() { // from class: expo.modules.lineargradient.LinearGradientModule$definition$1$1$4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((LinearGradientView) obj, (Pair) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(LinearGradientView view, Pair pair) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    view.setEndPosition(pair != null ? ((Number) pair.getFirst()).floatValue() : 0.5f, pair != null ? ((Number) pair.getSecond()).floatValue() : 1.0f);
                }
            };
            Map<String, AnyViewProp> props4 = viewDefinitionBuilder.getProps();
            AnyType anyType4 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Pair.class), bool));
            if (anyType4 == null) {
                anyType4 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(Pair.class), true, new Function0<KType>() { // from class: expo.modules.lineargradient.LinearGradientModule$definition$lambda$1$lambda$0$$inlined$Prop$4
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        KTypeProjection.Companion companion = KTypeProjection.Companion;
                        Class cls = Float.TYPE;
                        return Reflection.nullableTypeOf(Pair.class, companion.invariant(Reflection.typeOf(cls)), companion.invariant(Reflection.typeOf(cls)));
                    }
                }), null);
            }
            props4.put("endPoint", new ConcreteViewProp("endPoint", anyType4, linearGradientModule$definition$1$1$4));
            LinearGradientModule$definition$1$1$5 linearGradientModule$definition$1$1$5 = new Function2() { // from class: expo.modules.lineargradient.LinearGradientModule$definition$1$1$5
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((LinearGradientView) obj, (float[]) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(LinearGradientView view, float[] fArr) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (fArr == null) {
                        fArr = new float[8];
                        for (int i = 0; i < 8; i++) {
                            fArr[i] = 0.0f;
                        }
                    }
                    view.setBorderRadii(fArr);
                }
            };
            Map<String, AnyViewProp> props5 = viewDefinitionBuilder.getProps();
            AnyType anyType5 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(float[].class), bool));
            if (anyType5 == null) {
                anyType5 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(float[].class), true, new Function0<KType>() { // from class: expo.modules.lineargradient.LinearGradientModule$definition$lambda$1$lambda$0$$inlined$Prop$5
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.nullableTypeOf(float[].class);
                    }
                }), null);
            }
            props5.put("borderRadii", new ConcreteViewProp("borderRadii", anyType5, linearGradientModule$definition$1$1$5));
            LinearGradientModule$definition$1$1$6 linearGradientModule$definition$1$1$6 = new Function2() { // from class: expo.modules.lineargradient.LinearGradientModule$definition$1$1$6
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((LinearGradientView) obj, (Boolean) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(LinearGradientView view, Boolean bool2) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    view.setDither(bool2 != null ? bool2.booleanValue() : true);
                }
            };
            Map<String, AnyViewProp> props6 = viewDefinitionBuilder.getProps();
            AnyType anyType6 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Boolean.class), bool));
            if (anyType6 == null) {
                anyType6 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(Boolean.class), true, new Function0<KType>() { // from class: expo.modules.lineargradient.LinearGradientModule$definition$lambda$1$lambda$0$$inlined$Prop$6
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.nullableTypeOf(Boolean.class);
                    }
                }), null);
            }
            props6.put("dither", new ConcreteViewProp("dither", anyType6, linearGradientModule$definition$1$1$6));
            moduleDefinitionBuilder.registerViewDefinition(viewDefinitionBuilder.build());
            return moduleDefinitionBuilder.buildModule();
        } finally {
            Trace.endSection();
        }
    }
}
