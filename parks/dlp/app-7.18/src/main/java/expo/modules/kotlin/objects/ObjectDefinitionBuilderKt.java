package expo.modules.kotlin.objects;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.NativeMap;
import expo.modules.kotlin.ConcatIterator;
import expo.modules.kotlin.functions.AnyFunction;
import expo.modules.kotlin.jni.JavaScriptModuleObject_;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import expo.modules.kotlin.modules.Module;
import expo.modules.kotlin.modules.ModuleDefinitionBuilder;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a)\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0086\bø\u0001\u0000\u001a)\u0010\u0000\u001a\u00020\u0001*\u00020\b2\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"Object", "Lexpo/modules/kotlin/jni/JavaScriptModuleObject;", "Lexpo/modules/kotlin/modules/ModuleDefinitionBuilder;", "block", "Lkotlin/Function1;", "Lexpo/modules/kotlin/objects/ObjectDefinitionBuilder;", "", "Lkotlin/ExtensionFunctionType;", "Lexpo/modules/kotlin/modules/Module;", "expo-modules-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nObjectDefinitionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObjectDefinitionBuilder.kt\nexpo/modules/kotlin/objects/ObjectDefinitionBuilderKt\n+ 2 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,611:1\n581#1,11:612\n592#1,2:624\n595#1,3:627\n598#1,2:631\n601#1,9:634\n32#2:623\n33#2:626\n32#2,2:643\n216#3:630\n217#3:633\n216#3,2:645\n216#3,2:647\n*S KotlinDebug\n*F\n+ 1 ObjectDefinitionBuilder.kt\nexpo/modules/kotlin/objects/ObjectDefinitionBuilderKt\n*L\n577#1:612,11\n577#1:624,2\n577#1:627,3\n577#1:631,2\n577#1:634,9\n577#1:623\n577#1:626\n591#1:643,2\n577#1:630\n577#1:633\n597#1:645,2\n603#1:647,2\n*E\n"})
public final class ObjectDefinitionBuilderKt {
    @NotNull
    public static final JavaScriptModuleObject_ Object(@NotNull ModuleDefinitionBuilder moduleDefinitionBuilder, @NotNull Function1<? super ObjectDefinitionBuilder, Unit> block) {
        Intrinsics.checkNotNullParameter(moduleDefinitionBuilder, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        Module module = moduleDefinitionBuilder.getModule();
        Intrinsics.checkNotNull(module);
        ObjectDefinitionBuilder objectDefinitionBuilder = new ObjectDefinitionBuilder(null, 1, null);
        block.invoke(objectDefinitionBuilder);
        ObjectDefinitionData objectDefinitionDataBuildObject = objectDefinitionBuilder.buildObject();
        NativeMap nativeMapMakeNativeMap = Arguments.makeNativeMap(objectDefinitionDataBuildObject.getLegacyConstantsProvider().invoke());
        JSDecoratorsBridgingObject jSDecoratorsBridgingObject = new JSDecoratorsBridgingObject(module.getRuntimeContext().getJniDeallocator());
        Intrinsics.checkNotNull(nativeMapMakeNativeMap);
        jSDecoratorsBridgingObject.registerConstants(nativeMapMakeNativeMap);
        ConcatIterator<AnyFunction> functions = objectDefinitionDataBuildObject.getFunctions();
        while (functions.hasNext()) {
            functions.next().attachToJSObject(module.getAppContext(), jSDecoratorsBridgingObject, "[Anonymous Object]");
        }
        Iterator<Map.Entry<String, PropertyComponent>> it = objectDefinitionDataBuildObject.getProperties().entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().attachToJSObject(module.getAppContext(), jSDecoratorsBridgingObject);
        }
        Iterator<Map.Entry<String, ConstantComponent>> it2 = objectDefinitionDataBuildObject.getConstants().entrySet().iterator();
        while (it2.hasNext()) {
            it2.next().getValue().attachToJSObject(jSDecoratorsBridgingObject);
        }
        JavaScriptModuleObject_ javaScriptModuleObject_ = new JavaScriptModuleObject_(module.getRuntimeContext().getJniDeallocator(), "[Anonymous Object]");
        javaScriptModuleObject_.decorate(jSDecoratorsBridgingObject);
        return javaScriptModuleObject_;
    }

    @NotNull
    public static final JavaScriptModuleObject_ Object(@NotNull Module module, @NotNull Function1<? super ObjectDefinitionBuilder, Unit> block) {
        Intrinsics.checkNotNullParameter(module, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        ObjectDefinitionBuilder objectDefinitionBuilder = new ObjectDefinitionBuilder(null, 1, null);
        block.invoke(objectDefinitionBuilder);
        ObjectDefinitionData objectDefinitionDataBuildObject = objectDefinitionBuilder.buildObject();
        NativeMap nativeMapMakeNativeMap = Arguments.makeNativeMap(objectDefinitionDataBuildObject.getLegacyConstantsProvider().invoke());
        JSDecoratorsBridgingObject jSDecoratorsBridgingObject = new JSDecoratorsBridgingObject(module.getRuntimeContext().getJniDeallocator());
        Intrinsics.checkNotNull(nativeMapMakeNativeMap);
        jSDecoratorsBridgingObject.registerConstants(nativeMapMakeNativeMap);
        ConcatIterator<AnyFunction> functions = objectDefinitionDataBuildObject.getFunctions();
        while (functions.hasNext()) {
            functions.next().attachToJSObject(module.getAppContext(), jSDecoratorsBridgingObject, "[Anonymous Object]");
        }
        Iterator<Map.Entry<String, PropertyComponent>> it = objectDefinitionDataBuildObject.getProperties().entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().attachToJSObject(module.getAppContext(), jSDecoratorsBridgingObject);
        }
        Iterator<Map.Entry<String, ConstantComponent>> it2 = objectDefinitionDataBuildObject.getConstants().entrySet().iterator();
        while (it2.hasNext()) {
            it2.next().getValue().attachToJSObject(jSDecoratorsBridgingObject);
        }
        JavaScriptModuleObject_ javaScriptModuleObject_ = new JavaScriptModuleObject_(module.getRuntimeContext().getJniDeallocator(), "[Anonymous Object]");
        javaScriptModuleObject_.decorate(jSDecoratorsBridgingObject);
        return javaScriptModuleObject_;
    }
}
