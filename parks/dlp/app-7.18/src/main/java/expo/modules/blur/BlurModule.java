package expo.modules.blur;

import android.view.View;
import androidx.tracing.Trace;
import expo.modules.blur.enums.BlurMethod;
import expo.modules.blur.enums.TintStyle;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lexpo/modules/blur/BlurModule;", "Lexpo/modules/kotlin/modules/Module;", "<init>", "()V", "definition", "Lexpo/modules/kotlin/modules/ModuleDefinitionData;", "expo-blur_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBlurModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlurModule.kt\nexpo/modules/blur/BlurModule\n+ 2 Module.kt\nexpo/modules/kotlin/modules/ModuleKt\n+ 3 ExpoTrace.kt\nexpo/modules/kotlin/tracing/ExpoTraceKt\n+ 4 Trace.kt\nandroidx/tracing/TraceKt\n+ 5 ModuleDefinitionBuilder.kt\nexpo/modules/kotlin/modules/InternalModuleDefinitionBuilder\n+ 6 ViewDefinitionBuilder.kt\nexpo/modules/kotlin/views/ViewDefinitionBuilder\n+ 7 AnyType.kt\nexpo/modules/kotlin/types/AnyTypeKt\n+ 8 AnyType.kt\nexpo/modules/kotlin/types/AnyTypeProvider\n*L\n1#1,35:1\n61#2:36\n14#3:37\n25#3:38\n27#4,3:39\n31#4:129\n94#5,9:42\n103#5,2:127\n127#6,3:51\n130#6,3:66\n127#6,3:69\n130#6,3:84\n127#6,3:87\n130#6,3:102\n127#6,3:105\n130#6,3:120\n107#6,4:123\n167#7,2:54\n158#7,8:58\n167#7,2:72\n158#7,8:76\n167#7,2:90\n158#7,8:94\n167#7,2:108\n158#7,8:112\n143#8,2:56\n143#8,2:74\n143#8,2:92\n143#8,2:110\n*S KotlinDebug\n*F\n+ 1 BlurModule.kt\nexpo/modules/blur/BlurModule\n*L\n9#1:36\n9#1:37\n9#1:38\n9#1:39,3\n9#1:129\n12#1:42,9\n12#1:127,2\n13#1:51,3\n13#1:66,3\n17#1:69,3\n17#1:84,3\n21#1:87,3\n21#1:102,3\n25#1:105,3\n25#1:120,3\n29#1:123,4\n13#1:54,2\n13#1:58,8\n17#1:72,2\n17#1:76,8\n21#1:90,2\n21#1:94,8\n25#1:108,2\n25#1:112,8\n13#1:56,2\n17#1:74,2\n21#1:92,2\n25#1:110,2\n*E\n"})
public final class BlurModule extends Module {
    @Override // expo.modules.kotlin.modules.Module
    @NotNull
    public ModuleDefinitionData definition() {
        Trace.beginSection("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            ModuleDefinitionBuilder moduleDefinitionBuilder = new ModuleDefinitionBuilder(this);
            moduleDefinitionBuilder.Name("ExpoBlurView");
            ViewDefinitionBuilder viewDefinitionBuilder = new ViewDefinitionBuilder(Reflection.getOrCreateKotlinClass(ExpoBlurView.class), new LazyKType(Reflection.getOrCreateKotlinClass(ExpoBlurView.class), false, new Function0<KType>() { // from class: expo.modules.blur.BlurModule$definition$lambda$2$$inlined$View$1
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(ExpoBlurView.class);
                }
            }, 2, null), moduleDefinitionBuilder.getConverters());
            CSSPropsKt.UseCSSProps(viewDefinitionBuilder);
            BlurModule$definition$1$1$1 blurModule$definition$1$1$1 = new Function2() { // from class: expo.modules.blur.BlurModule$definition$1$1$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((ExpoBlurView) obj, ((Number) obj2).floatValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ExpoBlurView view, float f) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    view.setBlurRadius(f);
                }
            };
            Map<String, AnyViewProp> props = viewDefinitionBuilder.getProps();
            AnyTypeProvider anyTypeProvider = AnyTypeProvider.INSTANCE;
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Float.class);
            Boolean bool = Boolean.FALSE;
            AnyType anyType = anyTypeProvider.getTypesMap().get(new Pair(orCreateKotlinClass, bool));
            if (anyType == null) {
                anyType = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(Float.class), false, new Function0<KType>() { // from class: expo.modules.blur.BlurModule$definition$lambda$2$lambda$1$$inlined$Prop$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(Float.TYPE);
                    }
                }), null);
            }
            props.put("intensity", new ConcreteViewProp("intensity", anyType, blurModule$definition$1$1$1));
            BlurModule$definition$1$1$2 blurModule$definition$1$1$2 = new Function2() { // from class: expo.modules.blur.BlurModule$definition$1$1$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((ExpoBlurView) obj, (TintStyle) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(ExpoBlurView view, TintStyle tint) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(tint, "tint");
                    view.setTint$expo_blur_release(tint);
                }
            };
            Map<String, AnyViewProp> props2 = viewDefinitionBuilder.getProps();
            AnyType anyType2 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(TintStyle.class), bool));
            if (anyType2 == null) {
                anyType2 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(TintStyle.class), false, new Function0<KType>() { // from class: expo.modules.blur.BlurModule$definition$lambda$2$lambda$1$$inlined$Prop$2
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(TintStyle.class);
                    }
                }), null);
            }
            props2.put("tint", new ConcreteViewProp("tint", anyType2, blurModule$definition$1$1$2));
            BlurModule$definition$1$1$3 blurModule$definition$1$1$3 = new Function2() { // from class: expo.modules.blur.BlurModule$definition$1$1$3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((ExpoBlurView) obj, ((Number) obj2).floatValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ExpoBlurView view, float f) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    view.applyBlurReduction(f);
                }
            };
            Map<String, AnyViewProp> props3 = viewDefinitionBuilder.getProps();
            AnyType anyType3 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Float.class), bool));
            if (anyType3 == null) {
                anyType3 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(Float.class), false, new Function0<KType>() { // from class: expo.modules.blur.BlurModule$definition$lambda$2$lambda$1$$inlined$Prop$3
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(Float.TYPE);
                    }
                }), null);
            }
            props3.put("blurReductionFactor", new ConcreteViewProp("blurReductionFactor", anyType3, blurModule$definition$1$1$3));
            BlurModule$definition$1$1$4 blurModule$definition$1$1$4 = new Function2() { // from class: expo.modules.blur.BlurModule$definition$1$1$4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((ExpoBlurView) obj, (BlurMethod) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(ExpoBlurView view, BlurMethod experimentalBlurMethod) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(experimentalBlurMethod, "experimentalBlurMethod");
                    view.setBlurMethod(experimentalBlurMethod);
                }
            };
            Map<String, AnyViewProp> props4 = viewDefinitionBuilder.getProps();
            AnyType anyType4 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(BlurMethod.class), bool));
            if (anyType4 == null) {
                anyType4 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(BlurMethod.class), false, new Function0<KType>() { // from class: expo.modules.blur.BlurModule$definition$lambda$2$lambda$1$$inlined$Prop$4
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(BlurMethod.class);
                    }
                }), null);
            }
            props4.put("experimentalBlurMethod", new ConcreteViewProp("experimentalBlurMethod", anyType4, blurModule$definition$1$1$4));
            viewDefinitionBuilder.setOnViewDidUpdateProps(new Function1<View, Unit>() { // from class: expo.modules.blur.BlurModule$definition$lambda$2$lambda$1$$inlined$OnViewDidUpdateProps$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(View it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    ((ExpoBlurView) it).applyTint();
                }
            });
            moduleDefinitionBuilder.registerViewDefinition(viewDefinitionBuilder.build());
            return moduleDefinitionBuilder.buildModule();
        } finally {
            Trace.endSection();
        }
    }
}
