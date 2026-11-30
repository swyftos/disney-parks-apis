package com.disney.wdpro.tangram.structure;

import android.util.LruCache;
import android.util.SparseArray;
import android.view.View;
import android.widget.Button;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.tangram.BaseTangramEngine;
import com.disney.wdpro.tangram.MVHelper;
import com.disney.wdpro.tangram.config.model.AccessibilityData;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.BaseDataOwner;
import com.disney.wdpro.tangram.config.model.RouteData;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.core.service.ServiceManager;
import com.disney.wdpro.tangram.dataparser.concrete.Card;
import com.disney.wdpro.tangram.dataparser.concrete.ComponentLifecycle;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.support.CellClickHandle;
import com.disney.wdpro.tangram.support.ClickEventsSupport;
import com.disney.wdpro.tangram.support.TrackEventsSupport;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.meicam.sdk.NvsFxDescription;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u0000 _*\n\b\u0000\u0010\u0001*\u0004\u0018\u00010\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0001_B\u0015\b\u0017\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\b\u00107\u001a\u000202H\u0016J\u0010\u00108\u001a\u0002092\u0006\u0010:\u001a\u000202H\u0016J\u000e\u0010>\u001a\u0002092\u0006\u0010?\u001a\u00020\u0002J\"\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u0001022\u0006\u0010C\u001a\u00020\u001cH\u0016J$\u0010D\u001a\u0002092\u0006\u0010B\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u0001022\b\b\u0002\u0010C\u001a\u00020\u001cH\u0004J$\u0010E\u001a\u0002092\u0006\u0010B\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u0001022\b\b\u0002\u0010C\u001a\u00020\u001cH\u0004J$\u0010F\u001a\u0002092\u0006\u0010B\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u0001022\b\b\u0002\u0010C\u001a\u00020GH\u0004J\u001a\u0010H\u001a\u00020A2\u0006\u0010B\u001a\u00020\u00022\b\u0010:\u001a\u0004\u0018\u000102H\u0004J\u001a\u0010I\u001a\u0002092\u0006\u0010B\u001a\u00020\u00022\b\u0010:\u001a\u0004\u0018\u000102H\u0004J\u0016\u0010J\u001a\u0002092\u0006\u0010K\u001a\u00020\u00022\u0006\u0010C\u001a\u00020\u001cJ\u0013\u0010L\u001a\u0002092\u0006\u0010K\u001a\u00028\u0000¢\u0006\u0002\u0010MJ\u0018\u0010N\u001a\u0002092\u0006\u0010O\u001a\u0002022\u0006\u0010P\u001a\u00020QH\u0017J\u0010\u0010R\u001a\u0002092\u0006\u0010S\u001a\u00020TH\u0017J\b\u0010U\u001a\u00020\u0010H\u0017J\u0015\u0010V\u001a\u0002092\u0006\u0010K\u001a\u00028\u0000H\u0017¢\u0006\u0002\u0010MJ\u0015\u0010W\u001a\u0002092\u0006\u0010K\u001a\u00028\u0000H\u0017¢\u0006\u0002\u0010MJ\u0015\u0010X\u001a\u0002092\u0006\u0010K\u001a\u00028\u0000H\u0017¢\u0006\u0002\u0010MJ\u0015\u0010Y\u001a\u0002092\u0006\u0010K\u001a\u00028\u0000H\u0017¢\u0006\u0002\u0010MJ\u0010\u0010\\\u001a\u0004\u0018\u00010.2\u0006\u0010]\u001a\u00020\u001cJ\b\u0010^\u001a\u00020AH\u0016R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\nR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0013\u0010'\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b(\u0010\rR\u001c\u0010)\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\r\"\u0004\b+\u0010\nR\u0016\u0010,\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c00X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u00103\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u0001048F¢\u0006\u0006\u001a\u0004\b5\u00106R(\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010;\u001a\u0004\u0018\u00010\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b<\u0010\r\"\u0004\b=\u0010\nR\u0014\u0010Z\u001a\u00020A8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[¨\u0006`"}, d2 = {"Lcom/disney/wdpro/tangram/structure/BaseCell;", "V", "Landroid/view/View;", "Lcom/disney/wdpro/tangram/dataparser/concrete/ComponentLifecycle;", "Landroid/view/View$OnClickListener;", "Lcom/disney/wdpro/tangram/config/model/BaseDataOwner;", "Lcom/disney/wdpro/tangram/support/CellClickHandle;", NvsFxDescription.ParamInfoObject.PARAM_STRING_TYPE, "", "<init>", "(Ljava/lang/String;)V", "id", "getId", "()Ljava/lang/String;", "setId", "style", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "getStyle", "()Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "setStyle", "(Lcom/disney/wdpro/tangram/dataparser/concrete/Style;)V", "serviceManager", "Lcom/disney/wdpro/tangram/core/service/ServiceManager;", "getServiceManager", "()Lcom/disney/wdpro/tangram/core/service/ServiceManager;", "setServiceManager", "(Lcom/disney/wdpro/tangram/core/service/ServiceManager;)V", "posotion", "", "getPosotion", "()I", "setPosotion", "(I)V", "parentCard", "Lcom/disney/wdpro/tangram/dataparser/concrete/Card;", "getParentCard", "()Lcom/disney/wdpro/tangram/dataparser/concrete/Card;", "setParentCard", "(Lcom/disney/wdpro/tangram/dataparser/concrete/Card;)V", "parentId", "getParentId", "typeKey", "getTypeKey", "setTypeKey", "mTag", "Landroid/util/SparseArray;", "", "innerClickMap", "Ljava/util/concurrent/ConcurrentHashMap;", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "engine", "Lcom/disney/wdpro/tangram/BaseTangramEngine;", "getEngine", "()Lcom/disney/wdpro/tangram/BaseTangramEngine;", "getData", "setData", "", "data", "type", "getStringType", "setStringType", "onClick", "clickedView", "onClickHandle", "", "targetView", "eventType", "handleClickAndTrackEvents", "handleClickEvents", "handleTrackEvents", "Lcom/disney/wdpro/tangram/support/TrackEventsSupport$TrackType;", "viewAccessibilitySelect", "handleViewForAccessibilityConfig", "setOnClickListener", "view", "clearClickListener", "(Landroid/view/View;)V", "parseWith", MapController.ITEM_LAYER_TAG, "resolver", "Lcom/disney/wdpro/tangram/MVHelper;", "parseStyle", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "getNewStyle", "bindView", "postBindView", "postUnBindView", "unbindView", "isValid", "()Z", "getTag", ConfigurationName.KEY, "parseStyleBySelf", "Companion", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class BaseCell<V extends View> extends ComponentLifecycle implements View.OnClickListener, BaseDataOwner, CellClickHandle {
    public static final int CELL_VIEW_TYPE = -1;
    public static final int MIN_CLICK_DELAY_TIME = 1500;
    public static final int MIN_TRACK_DELAY_TIME = 100;
    private BaseData baseData;
    private String id;
    private final ConcurrentHashMap<Integer, Integer> innerClickMap;
    private SparseArray<Object> mTag;
    private Card parentCard;
    private int posotion;
    private ServiceManager serviceManager;
    private Style style;
    private String typeKey;
    public static final NanBaseCell NaN = new NanBaseCell();

    /* JADX WARN: Multi-variable type inference failed */
    public BaseCell() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public BaseCell(String str) {
        this.posotion = -1;
        this.innerClickMap = new ConcurrentHashMap<>();
        this.baseData = new BaseData();
        setStringType(str);
    }

    public /* synthetic */ BaseCell(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }

    public static /* synthetic */ void handleClickAndTrackEvents$default(BaseCell baseCell, View view, BaseData baseData, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleClickAndTrackEvents");
        }
        if ((i2 & 4) != 0) {
            i = -1;
        }
        baseCell.handleClickAndTrackEvents(view, baseData, i);
    }

    public static /* synthetic */ void handleClickEvents$default(BaseCell baseCell, View view, BaseData baseData, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleClickEvents");
        }
        if ((i2 & 4) != 0) {
            i = -1;
        }
        baseCell.handleClickEvents(view, baseData, i);
    }

    public static /* synthetic */ void handleTrackEvents$default(BaseCell baseCell, View view, BaseData baseData, TrackEventsSupport.TrackType trackType, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleTrackEvents");
        }
        if ((i & 4) != 0) {
            trackType = TrackEventsSupport.TrackType.ACTION;
        }
        baseCell.handleTrackEvents(view, baseData, trackType);
    }

    public void bindView(V view) {
    }

    public final void clearClickListener(V view) {
        if (view == null) {
            return;
        }
        view.setOnClickListener(null);
        this.innerClickMap.remove(Integer.valueOf(view.hashCode()));
    }

    @Override // com.disney.wdpro.tangram.config.model.BaseDataOwner
    /* JADX INFO: renamed from: getData, reason: from getter */
    public BaseData getBaseData() {
        return this.baseData;
    }

    public final BaseTangramEngine<?, ?> getEngine() {
        ServiceManager serviceManager = this.serviceManager;
        if (serviceManager instanceof BaseTangramEngine) {
            return (BaseTangramEngine) serviceManager;
        }
        return null;
    }

    public final String getId() {
        return this.id;
    }

    public Style getNewStyle() {
        return new Style();
    }

    public final Card getParentCard() {
        return this.parentCard;
    }

    public final String getParentId() {
        Card card = this.parentCard;
        if (card != null) {
            return card.getId();
        }
        return null;
    }

    public final int getPosotion() {
        return this.posotion;
    }

    public final ServiceManager getServiceManager() {
        return this.serviceManager;
    }

    public final String getStringType() {
        return getBaseData().getStringType();
    }

    public final Style getStyle() {
        return this.style;
    }

    public final Object getTag(int key) {
        SparseArray<Object> sparseArray = this.mTag;
        if (sparseArray == null) {
            return null;
        }
        Intrinsics.checkNotNull(sparseArray);
        return sparseArray.get(key);
    }

    public final String getTypeKey() {
        return this.typeKey;
    }

    protected final void handleClickAndTrackEvents(View targetView, BaseData baseData, int eventType) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        handleTrackEvents(targetView, baseData, TrackEventsSupport.TrackType.ACTION);
        handleClickEvents(targetView, baseData, eventType);
    }

    protected final void handleClickEvents(View targetView, BaseData baseData, int eventType) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        ServiceManager serviceManager = this.serviceManager;
        if (serviceManager != null) {
            Intrinsics.checkNotNull(serviceManager);
            ClickEventsSupport clickEventsSupport = (ClickEventsSupport) serviceManager.getService(ClickEventsSupport.class);
            if (clickEventsSupport != null) {
                clickEventsSupport.onClicking(targetView, baseData, eventType);
            }
        }
    }

    protected final void handleTrackEvents(View targetView, BaseData baseData, TrackEventsSupport.TrackType eventType) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        ServiceManager serviceManager = this.serviceManager;
        if (serviceManager != null) {
            Intrinsics.checkNotNull(serviceManager);
            TrackEventsSupport trackEventsSupport = (TrackEventsSupport) serviceManager.getService(TrackEventsSupport.class);
            if (trackEventsSupport != null) {
                trackEventsSupport.onTracking(targetView, baseData, eventType);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003c  */
    protected final void handleViewForAccessibilityConfig(View targetView, BaseData data) {
        AccessibilityData accessibilityData;
        String background;
        RouteData router;
        AccessibilityData accessibilityData2;
        AccessibilityData accessibilityData3;
        AccessibilityData accessibilityData4;
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        if (viewAccessibilitySelect(targetView, data)) {
            String background2 = null;
            String image = (data == null || (accessibilityData4 = data.getAccessibilityData()) == null) ? null : accessibilityData4.getImage();
            if (image != null && image.length() != 0) {
                if (data != null && (accessibilityData3 = data.getAccessibilityData()) != null) {
                    background2 = accessibilityData3.getBackground();
                }
                if ((background2 != null && background2.length() != 0) || data == null || (accessibilityData2 = data.getAccessibilityData()) == null || (background = accessibilityData2.getImage()) == null) {
                    background = "";
                }
            } else if (data == null || (accessibilityData = data.getAccessibilityData()) == null || (background = accessibilityData.getBackground()) == null) {
                background = "";
            }
            if (data == null || (router = data.getRouter()) == null || router.getPath() == null) {
                AccessibilityUtil.setAccessibilityDelegate(targetView, background, "");
            } else {
                AccessibilityUtil.setAccessibilityDelegate(targetView, background, Button.class.getName());
            }
        }
    }

    public boolean isValid() {
        return true;
    }

    @Override // android.view.View.OnClickListener
    @SensorsDataInstrumented
    public final void onClick(View clickedView) {
        NBSActionInstrumentation.onClickEventEnter(clickedView);
        Intrinsics.checkNotNullParameter(clickedView, "clickedView");
        String str = "onClickHandle" + clickedView.hashCode();
        LruCache<String, Long> lruCache = TangramUtils.clickLruCache;
        Long l = lruCache.get(str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        lruCache.put(str, Long.valueOf(jCurrentTimeMillis));
        if (l != null && jCurrentTimeMillis - l.longValue() < 1500) {
            SensorsDataAutoTrackHelper.trackViewOnClick(clickedView);
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        Integer num = this.innerClickMap.get(Integer.valueOf(clickedView.hashCode()));
        int iIntValue = num != null ? num.intValue() : -1;
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.disney.wdpro.tangram.structure.BaseCell<out android.view.View>");
        BaseData baseData = getBaseData();
        if (onClickHandle(clickedView, baseData, iIntValue)) {
            SensorsDataAutoTrackHelper.trackViewOnClick(clickedView);
            NBSActionInstrumentation.onClickEventExit();
        } else {
            handleClickEvents(clickedView, baseData, iIntValue);
            SensorsDataAutoTrackHelper.trackViewOnClick(clickedView);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public boolean onClickHandle(View targetView, BaseData baseData, int eventType) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        handleTrackEvents(targetView, baseData, TrackEventsSupport.TrackType.ACTION);
        return false;
    }

    public void parseStyle(SimpleStyle simpleStyle) {
        Intrinsics.checkNotNullParameter(simpleStyle, "simpleStyle");
        Style newStyle = getNewStyle();
        this.style = newStyle;
        Intrinsics.checkNotNull(newStyle);
        newStyle.parseWith(simpleStyle);
    }

    public boolean parseStyleBySelf() {
        return true;
    }

    public void parseWith(BaseData item, MVHelper resolver) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
    }

    public void postBindView(V view) {
    }

    public void postUnBindView(V view) {
    }

    @Override // com.disney.wdpro.tangram.config.model.BaseDataOwner
    public void setData(BaseData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.baseData = data;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setOnClickListener(View view, int eventType) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOnClickListener(this);
        this.innerClickMap.put(Integer.valueOf(view.hashCode()), Integer.valueOf(eventType));
    }

    public final void setParentCard(Card card) {
        this.parentCard = card;
    }

    public final void setPosotion(int i) {
        this.posotion = i;
    }

    public final void setServiceManager(ServiceManager serviceManager) {
        this.serviceManager = serviceManager;
    }

    public final void setStringType(String str) {
        getBaseData().setStringType(str);
    }

    public final void setStyle(Style style) {
        this.style = style;
    }

    public final void setTypeKey(String str) {
        this.typeKey = str;
    }

    public void unbindView(V view) {
        clearClickListener(view);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0033  */
    protected final boolean viewAccessibilitySelect(View targetView, BaseData data) {
        boolean z;
        AccessibilityData accessibilityData;
        AccessibilityData accessibilityData2;
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        String background = null;
        String image = (data == null || (accessibilityData2 = data.getAccessibilityData()) == null) ? null : accessibilityData2.getImage();
        if (image == null || StringsKt.isBlank(image)) {
            if (data != null && (accessibilityData = data.getAccessibilityData()) != null) {
                background = accessibilityData.getBackground();
            }
            if (background == null || StringsKt.isBlank(background)) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = true;
        }
        targetView.setImportantForAccessibility(z ? 1 : 2);
        return z;
    }
}
