package expo.modules;

import android.content.Context;
import com.facebook.react.JSEngineResolutionAlgorithm;
import com.facebook.react.ReactHost;
import com.facebook.react.ReactInstanceEventListener;
import com.facebook.react.ReactNativeHost;
import com.facebook.react.ReactPackageTurboModuleManagerDelegate;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.defaults.DefaultComponentsRegistry;
import com.facebook.react.defaults.DefaultTurboModuleManagerDelegate;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.runtime.BindingsInstaller;
import com.facebook.react.runtime.JSCInstance;
import com.facebook.react.runtime.JSRuntimeFactory;
import com.facebook.react.runtime.ReactHostDelegate;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.hermes.HermesInstance;
import expo.modules.core.interfaces.ReactNativeHostHandler;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lexpo/modules/ExpoReactHostFactory;", "", "<init>", "()V", "reactHost", "Lcom/facebook/react/ReactHost;", "createFromReactNativeHost", "context", "Landroid/content/Context;", "reactNativeHost", "Lcom/facebook/react/ReactNativeHost;", "ExpoReactHostDelegate", "expo_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExpoReactHostFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExpoReactHostFactory.kt\nexpo/modules/ExpoReactHostFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,127:1\n1863#2,2:128\n1863#2,2:130\n*S KotlinDebug\n*F\n+ 1 ExpoReactHostFactory.kt\nexpo/modules/ExpoReactHostFactory\n*L\n97#1:128,2\n110#1:130,2\n*E\n"})
public final class ExpoReactHostFactory {

    @NotNull
    public static final ExpoReactHostFactory INSTANCE = new ExpoReactHostFactory();
    private static ReactHost reactHost;

    private ExpoReactHostFactory() {
    }

    private static final class ExpoReactHostDelegate implements ReactHostDelegate {
        private JSBundleLoader _jsBundleLoader;
        private final BindingsInstaller bindingsInstaller;
        private final ReactNativeHostWrapper reactNativeHostWrapper;
        private final ReactPackageTurboModuleManagerDelegate.Builder turboModuleManagerDelegateBuilder;
        private final WeakReference weakContext;

        public ExpoReactHostDelegate(WeakReference weakContext, ReactNativeHostWrapper reactNativeHostWrapper, BindingsInstaller bindingsInstaller, ReactPackageTurboModuleManagerDelegate.Builder turboModuleManagerDelegateBuilder) {
            Intrinsics.checkNotNullParameter(weakContext, "weakContext");
            Intrinsics.checkNotNullParameter(reactNativeHostWrapper, "reactNativeHostWrapper");
            Intrinsics.checkNotNullParameter(turboModuleManagerDelegateBuilder, "turboModuleManagerDelegateBuilder");
            this.weakContext = weakContext;
            this.reactNativeHostWrapper = reactNativeHostWrapper;
            this.bindingsInstaller = bindingsInstaller;
            this.turboModuleManagerDelegateBuilder = turboModuleManagerDelegateBuilder;
        }

        public BindingsInstaller getBindingsInstaller() {
            return this.bindingsInstaller;
        }

        public ReactPackageTurboModuleManagerDelegate.Builder getTurboModuleManagerDelegateBuilder() {
            return this.turboModuleManagerDelegateBuilder;
        }

        public /* synthetic */ ExpoReactHostDelegate(WeakReference weakReference, ReactNativeHostWrapper reactNativeHostWrapper, BindingsInstaller bindingsInstaller, ReactPackageTurboModuleManagerDelegate.Builder builder, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(weakReference, reactNativeHostWrapper, (i & 4) != 0 ? null : bindingsInstaller, (i & 8) != 0 ? new DefaultTurboModuleManagerDelegate.Builder() : builder);
        }

        public JSBundleLoader getJsBundleLoader() {
            JSBundleLoader jSBundleLoader = this._jsBundleLoader;
            if (jSBundleLoader != null) {
                return jSBundleLoader;
            }
            Context context = (Context) this.weakContext.get();
            if (context == null) {
                throw new IllegalStateException("Unable to get concrete Context");
            }
            String jSBundleFile = this.reactNativeHostWrapper.getJSBundleFile();
            if (jSBundleFile != null) {
                if (StringsKt.startsWith$default(jSBundleFile, "assets://", false, 2, (Object) null)) {
                    JSBundleLoader jSBundleLoaderCreateAssetLoader = JSBundleLoader.createAssetLoader(context, jSBundleFile, true);
                    Intrinsics.checkNotNullExpressionValue(jSBundleLoaderCreateAssetLoader, "createAssetLoader(...)");
                    return jSBundleLoaderCreateAssetLoader;
                }
                JSBundleLoader jSBundleLoaderCreateFileLoader = JSBundleLoader.createFileLoader(jSBundleFile);
                Intrinsics.checkNotNullExpressionValue(jSBundleLoaderCreateFileLoader, "createFileLoader(...)");
                return jSBundleLoaderCreateFileLoader;
            }
            JSBundleLoader jSBundleLoaderCreateAssetLoader2 = JSBundleLoader.createAssetLoader(context, "assets://" + this.reactNativeHostWrapper.getBundleAssetName(), true);
            Intrinsics.checkNotNullExpressionValue(jSBundleLoaderCreateAssetLoader2, "createAssetLoader(...)");
            return jSBundleLoaderCreateAssetLoader2;
        }

        public String getJsMainModulePath() {
            return this.reactNativeHostWrapper.getJSMainModuleName();
        }

        public JSRuntimeFactory getJsRuntimeFactory() {
            if (this.reactNativeHostWrapper.getJSEngineResolutionAlgorithm() == JSEngineResolutionAlgorithm.HERMES) {
                return new HermesInstance();
            }
            return new JSCInstance();
        }

        public List getReactPackages() {
            return this.reactNativeHostWrapper.getPackages();
        }

        public void handleInstanceException(Exception error) throws Exception {
            Intrinsics.checkNotNullParameter(error, "error");
            List<ReactNativeHostHandler> reactNativeHostHandlers = this.reactNativeHostWrapper.getReactNativeHostHandlers();
            if (reactNativeHostHandlers.isEmpty()) {
                throw error;
            }
            boolean useDeveloperSupport = this.reactNativeHostWrapper.getUseDeveloperSupport();
            Iterator<T> it = reactNativeHostHandlers.iterator();
            while (it.hasNext()) {
                ((ReactNativeHostHandler) it.next()).onReactInstanceException(useDeveloperSupport, error);
            }
        }
    }

    @JvmStatic
    @NotNull
    public static final ReactHost createFromReactNativeHost(@NotNull Context context, @NotNull final ReactNativeHost reactNativeHost) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(reactNativeHost, "reactNativeHost");
        if (!(reactNativeHost instanceof ReactNativeHostWrapper)) {
            throw new IllegalArgumentException("You can call createFromReactNativeHost only with instances of ReactNativeHostWrapper");
        }
        if (reactHost == null) {
            ReactNativeHostWrapper reactNativeHostWrapper = (ReactNativeHostWrapper) reactNativeHost;
            final boolean useDeveloperSupport = reactNativeHostWrapper.getUseDeveloperSupport();
            ExpoReactHostDelegate expoReactHostDelegate = new ExpoReactHostDelegate(new WeakReference(context), reactNativeHostWrapper, null, null, 12, null);
            ComponentFactory componentFactory = new ComponentFactory();
            DefaultComponentsRegistry.register(componentFactory);
            Iterator<T> it = reactNativeHostWrapper.getReactNativeHostHandlers().iterator();
            while (it.hasNext()) {
                ((ReactNativeHostHandler) it.next()).onWillCreateReactInstance(useDeveloperSupport);
            }
            ReactHostImpl reactHostImpl = new ReactHostImpl(context, expoReactHostDelegate, componentFactory, true, useDeveloperSupport);
            Iterator<T> it2 = reactNativeHostWrapper.getReactNativeHostHandlers().iterator();
            while (it2.hasNext()) {
                ((ReactNativeHostHandler) it2.next()).onDidCreateDevSupportManager(reactHostImpl.getDevSupportManager());
            }
            reactHostImpl.addReactInstanceEventListener(new ReactInstanceEventListener() { // from class: expo.modules.ExpoReactHostFactory.createFromReactNativeHost.4
                public void onReactContextInitialized(ReactContext context2) {
                    Intrinsics.checkNotNullParameter(context2, "context");
                    List<ReactNativeHostHandler> reactNativeHostHandlers = reactNativeHost.getReactNativeHostHandlers();
                    boolean z = useDeveloperSupport;
                    Iterator<T> it3 = reactNativeHostHandlers.iterator();
                    while (it3.hasNext()) {
                        ((ReactNativeHostHandler) it3.next()).onDidCreateReactInstance(z, context2);
                    }
                }
            });
            reactHost = reactHostImpl;
        }
        ReactHost reactHost2 = reactHost;
        Intrinsics.checkNotNull(reactHost2, "null cannot be cast to non-null type com.facebook.react.ReactHost");
        return reactHost2;
    }
}
