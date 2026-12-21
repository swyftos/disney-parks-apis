package com.horcrux.svg;

import androidx.annotation.Nullable;
import com.facebook.react.BaseReactPackage;
import com.facebook.react.ViewManagerOnDemandReactPackage;
import com.facebook.react.bridge.JavaScriptModule;
import com.facebook.react.bridge.ModuleSpec;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.common.MapBuilder;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.module.model.ReactModuleInfoProvider;
import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nonnull;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class SvgPackage extends BaseReactPackage implements ViewManagerOnDemandReactPackage {

    @Nullable
    private Map<String, ModuleSpec> mViewManagers;

    private Map<String, ModuleSpec> getViewManagersMap(ReactApplicationContext reactApplicationContext) {
        if (this.mViewManagers == null) {
            HashMap mapNewHashMap = MapBuilder.newHashMap();
            mapNewHashMap.put(RenderableViewManager.GroupViewManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.1
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m291get() {
                    return new RenderableViewManager.GroupViewManager();
                }
            }));
            mapNewHashMap.put(RenderableViewManager.PathViewManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.2
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m302get() {
                    return new RenderableViewManager.PathViewManager();
                }
            }));
            mapNewHashMap.put(RenderableViewManager.CircleViewManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.3
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m313get() {
                    return new RenderableViewManager.CircleViewManager();
                }
            }));
            mapNewHashMap.put(RenderableViewManager.EllipseViewManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.4
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m314get() {
                    return new RenderableViewManager.EllipseViewManager();
                }
            }));
            mapNewHashMap.put(RenderableViewManager.LineViewManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.5
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m315get() {
                    return new RenderableViewManager.LineViewManager();
                }
            }));
            mapNewHashMap.put(RenderableViewManager.RectViewManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.6
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m316get() {
                    return new RenderableViewManager.RectViewManager();
                }
            }));
            mapNewHashMap.put(RenderableViewManager.TextViewManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.7
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m317get() {
                    return new RenderableViewManager.TextViewManager();
                }
            }));
            mapNewHashMap.put(RenderableViewManager.TSpanViewManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.8
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m318get() {
                    return new RenderableViewManager.TSpanViewManager();
                }
            }));
            mapNewHashMap.put(RenderableViewManager.TextPathViewManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.9
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m319get() {
                    return new RenderableViewManager.TextPathViewManager();
                }
            }));
            mapNewHashMap.put(RenderableViewManager.ImageViewManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.10
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m292get() {
                    return new RenderableViewManager.ImageViewManager();
                }
            }));
            mapNewHashMap.put(RenderableViewManager.ClipPathViewManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.11
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m293get() {
                    return new RenderableViewManager.ClipPathViewManager();
                }
            }));
            mapNewHashMap.put(RenderableViewManager.DefsViewManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.12
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m294get() {
                    return new RenderableViewManager.DefsViewManager();
                }
            }));
            mapNewHashMap.put(RenderableViewManager.UseViewManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.13
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m295get() {
                    return new RenderableViewManager.UseViewManager();
                }
            }));
            mapNewHashMap.put(RenderableViewManager.SymbolManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.14
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m296get() {
                    return new RenderableViewManager.SymbolManager();
                }
            }));
            mapNewHashMap.put(RenderableViewManager.LinearGradientManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.15
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m297get() {
                    return new RenderableViewManager.LinearGradientManager();
                }
            }));
            mapNewHashMap.put(RenderableViewManager.RadialGradientManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.16
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m298get() {
                    return new RenderableViewManager.RadialGradientManager();
                }
            }));
            mapNewHashMap.put(RenderableViewManager.PatternManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.17
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m299get() {
                    return new RenderableViewManager.PatternManager();
                }
            }));
            mapNewHashMap.put(RenderableViewManager.MaskManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.18
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m300get() {
                    return new RenderableViewManager.MaskManager();
                }
            }));
            mapNewHashMap.put(RenderableViewManager.FilterManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.19
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m301get() {
                    return new RenderableViewManager.FilterManager();
                }
            }));
            mapNewHashMap.put(RenderableViewManager.FeBlendManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.20
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m303get() {
                    return new RenderableViewManager.FeBlendManager();
                }
            }));
            mapNewHashMap.put(RenderableViewManager.FeColorMatrixManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.21
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m304get() {
                    return new RenderableViewManager.FeColorMatrixManager();
                }
            }));
            mapNewHashMap.put(RenderableViewManager.FeCompositeManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.22
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m305get() {
                    return new RenderableViewManager.FeCompositeManager();
                }
            }));
            mapNewHashMap.put(RenderableViewManager.FeFloodManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.23
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m306get() {
                    return new RenderableViewManager.FeFloodManager();
                }
            }));
            mapNewHashMap.put(RenderableViewManager.FeGaussianBlurManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.24
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m307get() {
                    return new RenderableViewManager.FeGaussianBlurManager();
                }
            }));
            mapNewHashMap.put(RenderableViewManager.FeMergeManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.25
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m308get() {
                    return new RenderableViewManager.FeMergeManager();
                }
            }));
            mapNewHashMap.put(RenderableViewManager.FeOffsetManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.26
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m309get() {
                    return new RenderableViewManager.FeOffsetManager();
                }
            }));
            mapNewHashMap.put(RenderableViewManager.ForeignObjectManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.27
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m310get() {
                    return new RenderableViewManager.ForeignObjectManager();
                }
            }));
            mapNewHashMap.put(RenderableViewManager.MarkerManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.28
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m311get() {
                    return new RenderableViewManager.MarkerManager();
                }
            }));
            mapNewHashMap.put(SvgViewManager.REACT_CLASS, ModuleSpec.viewManagerSpec(new Provider<NativeModule>() { // from class: com.horcrux.svg.SvgPackage.29
                /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
                public NativeModule m312get() {
                    return new SvgViewManager();
                }
            }));
            this.mViewManagers = mapNewHashMap;
        }
        return this.mViewManagers;
    }

    public List<String> getViewManagerNames(ReactApplicationContext reactApplicationContext) {
        return new ArrayList(getViewManagersMap(reactApplicationContext).keySet());
    }

    protected List<ModuleSpec> getViewManagers(ReactApplicationContext reactApplicationContext) {
        return new ArrayList(getViewManagersMap(reactApplicationContext).values());
    }

    @Nullable
    public ViewManager createViewManager(ReactApplicationContext reactApplicationContext, String str) {
        ModuleSpec moduleSpec = getViewManagersMap(reactApplicationContext).get(str);
        if (moduleSpec != null) {
            return (ViewManager) moduleSpec.getProvider().get();
        }
        return null;
    }

    public NativeModule getModule(String str, @Nonnull ReactApplicationContext reactApplicationContext) {
        str.hashCode();
        if (str.equals("RNSVGRenderableModule")) {
            return new RNSVGRenderableManager(reactApplicationContext);
        }
        if (str.equals("RNSVGSvgViewModule")) {
            return new SvgViewModule(reactApplicationContext);
        }
        return null;
    }

    public ReactModuleInfoProvider getReactModuleInfoProvider() {
        try {
            return (ReactModuleInfoProvider) Class.forName("com.horcrux.svg.SvgPackage$$ReactModuleInfoProvider").newInstance();
        } catch (ClassNotFoundException unused) {
            return new ReactModuleInfoProvider() { // from class: com.horcrux.svg.SvgPackage.30
                public Map<String, ReactModuleInfo> getReactModuleInfos() {
                    HashMap map = new HashMap();
                    Class[] clsArr = {SvgViewModule.class, RNSVGRenderableManager.class};
                    for (int i = 0; i < 2; i++) {
                        Class cls = clsArr[i];
                        ReactModule annotation = cls.getAnnotation(ReactModule.class);
                        map.put(annotation.name(), new ReactModuleInfo(annotation.name(), cls.getName(), annotation.canOverrideExistingModule(), annotation.needsEagerInit(), annotation.isCxxModule(), true));
                    }
                    return map;
                }
            };
        } catch (IllegalAccessException | InstantiationException e) {
            throw new RuntimeException("No ReactModuleInfoProvider for MyPackage$$ReactModuleInfoProvider", e);
        }
    }

    public List<Class<? extends JavaScriptModule>> createJSModules() {
        return Collections.emptyList();
    }
}
