package ya;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.view.TextureRegistry;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000  2\u00020\u00012\u00020\u0002:\u0001\u0013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u001f\u0010\u0010\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R \u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lya/a;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "<init>", "()V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "flutterPluginBinding", ResidentOffersDataFactory.EMPTY_STRING, "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "binding", "onDetachedFromEngine", "Lio/flutter/plugin/common/MethodCall;", "call", "Lio/flutter/plugin/common/MethodChannel$Result;", "result", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "Lio/flutter/plugin/common/MethodChannel;", "a", "Lio/flutter/plugin/common/MethodChannel;", "channel", "Lio/flutter/view/TextureRegistry;", "b", "Lio/flutter/view/TextureRegistry;", "textureRegistry", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "Lya/b;", "c", "Ljava/util/Map;", "renderTextures", "d", "rive_native_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nRiveNativePlugin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RiveNativePlugin.kt\napp/rive/rive_native/RiveNativePlugin\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,178:1\n1869#2,2:179\n*S KotlinDebug\n*F\n+ 1 RiveNativePlugin.kt\napp/rive/rive_native/RiveNativePlugin\n*L\n42#1:179,2\n*E\n"})
public final class a implements FlutterPlugin, MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private MethodChannel channel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private TextureRegistry textureRegistry;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final Map<Long, b> renderTextures = new LinkedHashMap();

    static {
        System.loadLibrary("rive_native");
    }

    public void onAttachedToEngine(@NotNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.checkNotNullParameter(flutterPluginBinding, "flutterPluginBinding");
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "rive_native");
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(this);
        TextureRegistry textureRegistry = flutterPluginBinding.getTextureRegistry();
        Intrinsics.checkNotNullExpressionValue(textureRegistry, "getTextureRegistry(...)");
        this.textureRegistry = textureRegistry;
    }

    public void onDetachedFromEngine(@NotNull FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Iterator<T> it = this.renderTextures.values().iterator();
        while (it.hasNext()) {
            ((b) it.next()).c();
        }
        this.renderTextures.clear();
        MethodChannel methodChannel = this.channel;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
    }

    public void onMethodCall(@NotNull MethodCall call, @NotNull MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        String str = call.method;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1057393789) {
                TextureRegistry textureRegistry = null;
                if (iHashCode != -222324745) {
                    if (iHashCode == 828700799 && str.equals("createTexture")) {
                        Integer num = (Integer) call.argument("width");
                        Integer num2 = (Integer) call.argument("height");
                        if (num == null || num2 == null) {
                            result.error("CreateTexture Error", "Width and height are required", (Object) null);
                            return;
                        }
                        TextureRegistry textureRegistry2 = this.textureRegistry;
                        if (textureRegistry2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textureRegistry");
                        } else {
                            textureRegistry = textureRegistry2;
                        }
                        TextureRegistry.SurfaceProducer surfaceProducerCreateSurfaceProducer = textureRegistry.createSurfaceProducer();
                        Intrinsics.checkNotNullExpressionValue(surfaceProducerCreateSurfaceProducer, "createSurfaceProducer(...)");
                        b bVar = new b(surfaceProducerCreateSurfaceProducer, num.intValue(), num2.intValue());
                        this.renderTextures.put(Long.valueOf(surfaceProducerCreateSurfaceProducer.id()), bVar);
                        Pair pair = TuplesKt.to("textureId", Long.valueOf(surfaceProducerCreateSurfaceProducer.id()));
                        String string = Long.toString(bVar.getRiveRenderer(), CharsKt.checkRadix(16));
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        result.success(MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("renderer", string)}));
                        return;
                    }
                } else if (str.equals("removeTexture")) {
                    Integer num3 = (Integer) call.argument("id");
                    Long lValueOf = num3 != null ? Long.valueOf(num3.intValue()) : null;
                    if (lValueOf == null) {
                        result.error("removeTexture Error", "Texture ID is required", (Object) null);
                        return;
                    }
                    b bVar2 = this.renderTextures.get(lValueOf);
                    if (bVar2 != null) {
                        bVar2.c();
                        this.renderTextures.remove(lValueOf);
                        result.success((Object) null);
                        return;
                    } else {
                        LogInstrumentation.e("RiveNativePlugin", "removeTexture: texture " + lValueOf + " not found");
                        result.error("removeTexture Error", "Texture not found", (Object) null);
                        return;
                    }
                }
            } else if (str.equals("getRenderContext")) {
                result.success(MapsKt.mapOf(TuplesKt.to("rendererContext", "android")));
                return;
            }
        }
        result.notImplemented();
    }
}
