package com.disney.wdpro.tangram;

import android.view.View;
import android.view.ViewGroup;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.core.service.ServiceManager;
import com.disney.wdpro.tangram.dataparser.concrete.Card;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.structure.cell.BaseWrapperCell;
import com.disney.wdpro.tangram.support.TrackEventsSupport;
import com.disney.wdpro.tangram.util.coroutines.HelperKt;
import com.disney.wdpro.tangram.vlayout.VirtualLayoutManager;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0016\u0018\u0000 -2\u00020\u0001:\u0001-B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0013\u001a\u00020\u0003J \u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J \u0010\u0019\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J\u0006\u0010\u001a\u001a\u00020\u0015J\u001c\u0010\u001b\u001a\u00020\u001c2\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ \u0010\u001f\u001a\u00020\u00152\u000e\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b2\u0006\u0010 \u001a\u00020\tH\u0007J\u0016\u0010!\u001a\u00020\u00122\u000e\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\bJ\u001c\u0010\"\u001a\u00020\u00152\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010 \u001a\u00020\tH\u0007J\u001c\u0010#\u001a\u00020\u00152\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010 \u001a\u00020\tH\u0007J\u001c\u0010$\u001a\u00020\u00152\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010 \u001a\u00020\tH\u0007J \u0010%\u001a\u00020\u00152\u000e\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b2\u0006\u0010 \u001a\u00020\tH\u0002J\u001c\u0010&\u001a\u00020\u00152\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010 \u001a\u00020\tH\u0002J\u001c\u0010'\u001a\u00020\u00152\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010 \u001a\u00020\tH\u0002J\u001c\u0010(\u001a\u00020\u00152\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010 \u001a\u00020\tH\u0002J\u001c\u0010)\u001a\u00020\u00152\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010 \u001a\u00020\tH\u0002J\u001e\u0010*\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b2\u0006\u0010 \u001a\u00020\tH\u0004J\u001c\u0010+\u001a\u00020\u00152\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010 \u001a\u00020\tH\u0002J\u001c\u0010,\u001a\u00020\u00152\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010 \u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010\u0006\u001a\"\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\t0\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u000b\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\r0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u000e\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\n0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u000f\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\n0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0010\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\n0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0011\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\u00120\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/disney/wdpro/tangram/MVHelper;", "", "mvResolver", "Lcom/disney/wdpro/tangram/MVResolver;", "<init>", "(Lcom/disney/wdpro/tangram/MVResolver;)V", "methodMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/disney/wdpro/tangram/structure/BaseCell;", "Landroid/view/View;", "Ljava/lang/reflect/Method;", "methodCacheMap", "Ljava/lang/Class;", "", "postBindMap", "postUnBindMap", "cellInitedMap", "cellFlareIdMap", "", "getResolver", "parseCell", "", "cell", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/tangram/config/model/BaseData;", "parseCellWrapper", "reset", "isValid", "", "serviceManager", "Lcom/disney/wdpro/tangram/core/service/ServiceManager;", "mountView", "view", "getCellUniqueId", "unMountView", "viewAttachedFromWindow", "viewDetachedFromWindow", "loadMethod", "initView", "renderView", "renderStyle", "renderLayout", "renderBackground", "postMountView", "postUnMountView", "Companion", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class MVHelper {
    private static final String TAG = "Tangram-MVHelper";
    private final ConcurrentHashMap<BaseCell<? extends View>, String> cellFlareIdMap;
    private final ConcurrentHashMap<BaseCell<? extends View>, Method> cellInitedMap;
    private final ConcurrentHashMap<Class<?>, Method[]> methodCacheMap;
    private final ConcurrentHashMap<BaseCell<? extends View>, ConcurrentHashMap<Method, Object>> methodMap;
    private final MVResolver mvResolver;
    private final ConcurrentHashMap<BaseCell<? extends View>, Method> postBindMap;
    private final ConcurrentHashMap<BaseCell<? extends View>, Method> postUnBindMap;

    public MVHelper(MVResolver mvResolver) {
        Intrinsics.checkNotNullParameter(mvResolver, "mvResolver");
        this.mvResolver = mvResolver;
        this.methodMap = new ConcurrentHashMap<>(128);
        this.methodCacheMap = new ConcurrentHashMap<>(128);
        this.postBindMap = new ConcurrentHashMap<>(128);
        this.postUnBindMap = new ConcurrentHashMap<>(128);
        this.cellInitedMap = new ConcurrentHashMap<>(128);
        this.cellFlareIdMap = new ConcurrentHashMap<>(128);
    }

    private final void initView(BaseCell<?> cell, View view) {
        if (this.cellInitedMap.get(cell) != null) {
            try {
                Method method = this.cellInitedMap.get(cell);
                Intrinsics.checkNotNull(method);
                method.invoke(view, cell);
            } catch (Exception e) {
                HelperKt.tangramHandle(e);
            }
        }
    }

    private final void loadMethod(BaseCell<? extends View> cell, View view) {
        Method[] declaredMethods;
        if (this.methodMap.get(cell) != null) {
            return;
        }
        ConcurrentHashMap<Method, Object> concurrentHashMap = new ConcurrentHashMap<>();
        if (this.methodCacheMap.get(view.getClass()) == null) {
            declaredMethods = view.getClass().getDeclaredMethods();
            this.methodCacheMap.put(view.getClass(), declaredMethods);
        } else {
            declaredMethods = this.methodCacheMap.get(view.getClass());
            if (declaredMethods == null) {
                return;
            }
        }
        for (Method method : declaredMethods) {
            if (Intrinsics.areEqual(method.getName(), "postBindView")) {
                this.postBindMap.put(cell, method);
            } else if (Intrinsics.areEqual(method.getName(), "postUnBindView")) {
                this.postUnBindMap.put(cell, method);
            } else if (Intrinsics.areEqual(method.getName(), "cellInited")) {
                this.cellInitedMap.put(cell, method);
            }
        }
        if (concurrentHashMap.isEmpty()) {
            return;
        }
        this.methodMap.put(cell, concurrentHashMap);
    }

    private final void postMountView(BaseCell<?> cell, View view) {
        Object objM3346constructorimpl;
        if (this.postBindMap.get(cell) != null) {
            try {
                Result.Companion companion = Result.Companion;
                Method method = this.postBindMap.get(cell);
                Intrinsics.checkNotNull(method);
                objM3346constructorimpl = Result.m3346constructorimpl(method.invoke(view, cell));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                objM3346constructorimpl = Result.m3346constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM3348exceptionOrNullimpl = Result.m3348exceptionOrNullimpl(objM3346constructorimpl);
            if (thM3348exceptionOrNullimpl != null) {
                HelperKt.tangramHandle(thM3348exceptionOrNullimpl);
            }
        }
        if (this.mvResolver.isCompatibleType(cell.getStringType())) {
            this.mvResolver.getCellClass(cell.getStringType()).cast(cell).postBindView(view);
        }
    }

    private final void postUnMountView(BaseCell<?> cell, View view) {
        Object objM3346constructorimpl;
        if (this.postUnBindMap.get(cell) != null) {
            try {
                Result.Companion companion = Result.Companion;
                Method method = this.postUnBindMap.get(cell);
                objM3346constructorimpl = Result.m3346constructorimpl(method != null ? method.invoke(view, cell) : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                objM3346constructorimpl = Result.m3346constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM3348exceptionOrNullimpl = Result.m3348exceptionOrNullimpl(objM3346constructorimpl);
            if (thM3348exceptionOrNullimpl != null) {
                HelperKt.tangramHandle(thM3348exceptionOrNullimpl);
            }
        }
        if (this.mvResolver.isCompatibleType(cell.getStringType())) {
            this.mvResolver.getCellClass(cell.getStringType()).cast(cell).postUnBindView(view);
        }
    }

    private final void renderLayout(BaseCell<?> cell, View view) {
        Style style = cell.getStyle();
        if (style == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof VirtualLayoutManager.LayoutParams)) {
            layoutParams = layoutParams == null ? new VirtualLayoutManager.LayoutParams(-1, -1) : new VirtualLayoutManager.LayoutParams(layoutParams.width, layoutParams.height);
            view.setLayoutParams(layoutParams);
        }
        if (style.getHeight() >= 0) {
            VirtualLayoutManager.LayoutParams layoutParams2 = (VirtualLayoutManager.LayoutParams) layoutParams;
            layoutParams2.storeOriginHeight();
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = style.getHeight();
        } else {
            ((VirtualLayoutManager.LayoutParams) layoutParams).restoreOriginHeight();
        }
        if (style.getWidth() >= 0) {
            VirtualLayoutManager.LayoutParams layoutParams3 = (VirtualLayoutManager.LayoutParams) layoutParams;
            layoutParams3.storeOriginWidth();
            ((ViewGroup.MarginLayoutParams) layoutParams3).width = style.getWidth();
        } else {
            ((VirtualLayoutManager.LayoutParams) layoutParams).restoreOriginWidth();
        }
        VirtualLayoutManager.LayoutParams layoutParams4 = (VirtualLayoutManager.LayoutParams) layoutParams;
        layoutParams4.mAspectRatio = style.getAspectRatio();
        int zIndex = style.getZIndex();
        layoutParams4.zIndex = zIndex;
        if (zIndex == 0 && cell.getParentCard() != null) {
            Card parentCard = cell.getParentCard();
            Intrinsics.checkNotNull(parentCard);
            if (parentCard.getStyle() != null) {
                Card parentCard2 = cell.getParentCard();
                Intrinsics.checkNotNull(parentCard2);
                Style style2 = parentCard2.getStyle();
                layoutParams4.zIndex = style2 != null ? style2.getZIndex() : 0;
            }
        }
        view.setZ(layoutParams4.zIndex);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = style.getMargin()[1];
        marginLayoutParams.leftMargin = style.getMargin()[0];
        marginLayoutParams.bottomMargin = style.getMargin()[3];
        marginLayoutParams.rightMargin = style.getMargin()[2];
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    private final void renderStyle(BaseCell<?> cell, View view) {
        renderLayout(cell, view);
        renderBackground(cell, view);
    }

    private final void renderView(BaseCell<?> cell, View view) {
        if (this.methodMap.get(cell) == null) {
            return;
        }
        ConcurrentHashMap<Method, Object> concurrentHashMap = this.methodMap.get(cell);
        Intrinsics.checkNotNull(concurrentHashMap);
        for (Method method : concurrentHashMap.keySet()) {
            Intrinsics.checkNotNullExpressionValue(method, "next(...)");
            Method method2 = method;
            try {
                ConcurrentHashMap<Method, Object> concurrentHashMap2 = this.methodMap.get(cell);
                Intrinsics.checkNotNull(concurrentHashMap2);
                method2.invoke(view, concurrentHashMap2.get(method2));
            } catch (Exception e) {
                HelperKt.tangramHandle(e);
            }
        }
    }

    public final String getCellUniqueId(BaseCell<? extends View> cell) {
        String id;
        Intrinsics.checkNotNullParameter(cell, "cell");
        String str = this.cellFlareIdMap.get(cell);
        if (str != null) {
            return str;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        if (cell.getParentCard() == null) {
            id = "null";
        } else {
            Card parentCard = cell.getParentCard();
            Intrinsics.checkNotNull(parentCard);
            id = parentCard.getId();
        }
        String str2 = String.format("%s_%s", Arrays.copyOf(new Object[]{id, Integer.valueOf(cell.getPosotion())}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        this.cellFlareIdMap.put(cell, str2);
        return str2;
    }

    /* JADX INFO: renamed from: getResolver, reason: from getter */
    public final MVResolver getMvResolver() {
        return this.mvResolver;
    }

    public final boolean isValid(BaseCell<?> cell, ServiceManager serviceManager) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        return cell.isValid();
    }

    public final void mountView(BaseCell<? extends View> cell, View view) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            this.mvResolver.register(getCellUniqueId(cell), cell, view);
            loadMethod(cell, view);
            initView(cell, view);
            renderView(cell, view);
            renderStyle(cell, view);
            if (this.mvResolver.isCompatibleType(cell.getStringType())) {
                this.mvResolver.getCellClass(cell.getStringType()).cast(cell).bindView(view);
            }
            postMountView(cell, view);
        } catch (Exception e) {
            HelperKt.tangramHandle(e);
        }
    }

    public final void parseCell(BaseCell<?> cell, BaseData item) {
        if (cell instanceof BaseWrapperCell) {
            parseCellWrapper(cell, item);
        } else {
            this.mvResolver.parseCell(this, cell, item);
        }
    }

    public final void parseCellWrapper(BaseCell<?> cell, BaseData item) {
        this.mvResolver.parseCellNoDataInit(this, cell, item);
    }

    protected final void renderBackground(BaseCell<?> cell, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (cell != null) {
            Style style = cell.getStyle();
            Intrinsics.checkNotNull(style);
            if (style.getBgColor() != 0) {
                Style style2 = cell.getStyle();
                Intrinsics.checkNotNull(style2);
                view.setBackgroundColor(style2.getBgColor());
            }
        }
    }

    public final void reset() {
        this.methodMap.clear();
        this.postBindMap.clear();
        this.postUnBindMap.clear();
        this.cellInitedMap.clear();
        this.cellFlareIdMap.clear();
        this.mvResolver.reset();
    }

    public final void unMountView(BaseCell<?> cell, View view) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        Intrinsics.checkNotNullParameter(view, "view");
        postUnMountView(cell, view);
        if (this.mvResolver.isCompatibleType(cell.getStringType())) {
            this.mvResolver.getCellClass(cell.getStringType()).cast(cell).unbindView(view);
        }
    }

    public final void viewAttachedFromWindow(BaseCell<?> cell, View view) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        Intrinsics.checkNotNullParameter(view, "view");
        ServiceManager serviceManager = cell.getServiceManager();
        Intrinsics.checkNotNull(serviceManager);
        TrackEventsSupport trackEventsSupport = (TrackEventsSupport) serviceManager.getService(TrackEventsSupport.class);
        if (trackEventsSupport != null) {
            trackEventsSupport.onTracking(view, cell.getBaseData(), TrackEventsSupport.TrackType.STATE);
        }
    }

    public final void viewDetachedFromWindow(BaseCell<?> cell, View view) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        Intrinsics.checkNotNullParameter(view, "view");
    }
}
