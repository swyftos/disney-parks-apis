package com.disney.wdpro.tangram.dataparser.concrete;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.tangram.BaseTangramEngine;
import com.disney.wdpro.tangram.Engine;
import com.disney.wdpro.tangram.MVHelper;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.BaseDataOwner;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.core.service.PageOwner;
import com.disney.wdpro.tangram.core.service.ServiceManager;
import com.disney.wdpro.tangram.core.service.SourceDataManager;
import com.disney.wdpro.tangram.core.service.StyleDataManager;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.support.TrackEventsSupport;
import com.disney.wdpro.tangram.util.ImageUtils;
import com.disney.wdpro.tangram.util.LogUtils;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram.util.coroutines.HelperKt;
import com.disney.wdpro.tangram.vlayout.LayoutHelper;
import com.disney.wdpro.tangram.vlayout.Range;
import com.disney.wdpro.tangram.vlayout.layout.BaseLayoutHelper;
import com.disney.wdpro.tangram.vlayout.layout.MarginLayoutHelper;
import com.meicam.sdk.NvsFxDescription;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001d\b&\u0018\u0000 \u008a\u00012\u00020\u00012\u00020\u0002:\b\u0087\u0001\u0088\u0001\u0089\u0001\u008a\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u00101\u001a\u000200H\u0016J\u0010\u00104\u001a\u0002052\u0006\u00106\u001a\u000200H\u0016J\u0018\u0010C\u001a\u0002052\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020GH\u0017J \u0010C\u001a\u0002052\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020IH\u0007J\u0010\u0010J\u001a\u00020K2\u0006\u0010D\u001a\u00020EH\u0004J\b\u0010L\u001a\u000205H\u0017J\u000e\u0010M\u001a\u000205H\u0096@¢\u0006\u0002\u0010NJ\b\u0010O\u001a\u000205H\u0015J.\u0010T\u001a\u0002052\u0006\u0010F\u001a\u00020G2\u0006\u0010U\u001a\u0002002\f\u0010V\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001f2\u0006\u0010W\u001a\u00020IH\u0005J\u0012\u0010X\u001a\u0002052\b\u0010Y\u001a\u0004\u0018\u00010ZH\u0015J\u0014\u0010c\u001a\u0004\u0018\u00010\\2\b\u0010d\u001a\u0004\u0018\u00010\\H\u0016J\b\u0010f\u001a\u000205H\u0016J\u001e\u0010g\u001a\u0002052\u0006\u0010h\u001a\u00020\u00122\u0006\u0010i\u001a\u00020\u00122\u0006\u0010j\u001a\u00020IJ\u0014\u0010k\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001f2\u0006\u0010\u0005\u001a\u00020\u0006J\u0018\u0010l\u001a\u0012\u0012\u000e\u0012\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010n0\u001f0mH\u0016J\"\u0010o\u001a\u0002052\u0018\u0010p\u001a\u0014\u0012\u000e\u0012\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010n0\u001f\u0018\u00010mH\u0016J\u0014\u0010q\u001a\u0002052\f\u0010V\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001fJ\u001c\u0010r\u001a\u0002052\u0014\u0010p\u001a\u0010\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u001f\u0018\u00010mJ,\u0010r\u001a\u0002052\u0006\u0010s\u001a\u00020\u00002\u0006\u0010t\u001a\u00020\u00122\u0014\u0010p\u001a\u0010\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u001f\u0018\u00010mJ\u0006\u0010u\u001a\u000205J\u0014\u0010v\u001a\u00020I2\f\u0010V\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001fJ\u0014\u0010w\u001a\u00020I2\f\u0010V\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001fJ\"\u0010x\u001a\u00020I2\f\u0010y\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001f2\f\u0010z\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001fJ\u001e\u0010{\u001a\u00020I2\f\u0010V\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001f2\u0006\u0010|\u001a\u00020IH\u0002J.\u0010{\u001a\u00020I2\u0006\u0010s\u001a\u00020\u00002\u0006\u0010t\u001a\u00020\u00122\f\u0010V\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001f2\u0006\u0010|\u001a\u00020IH\u0002J\t\u0010\u0080\u0001\u001a\u000205H\u0017J\t\u0010\u0081\u0001\u001a\u000205H\u0014J\t\u0010\u0082\u0001\u001a\u000205H\u0014J\u0011\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0006R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u001d\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001f0\u001eX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R \u0010$\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120&\u0012\u0004\u0012\u00020\u00000%X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010'\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001fX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R \u0010,\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001fX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u00107\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u0001088F¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0014\u0010;\u001a\u00020<8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R$\u0010@\u001a\u00020\u00062\u0006\u0010?\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bA\u0010\b\"\u0004\bB\u0010\nR\u0017\u0010P\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001f8F¢\u0006\u0006\u001a\u0004\bQ\u0010)R\u0017\u0010R\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001f8F¢\u0006\u0006\u001a\u0004\bS\u0010)R\"\u0010]\u001a\u0004\u0018\u00010\\2\b\u0010[\u001a\u0004\u0018\u00010\\@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b^\u0010_R\u000e\u0010`\u001a\u00020IX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010a\u001a\u0004\u0018\u00010\\8F¢\u0006\u0006\u001a\u0004\bb\u0010_R\u000e\u0010e\u001a\u00020IX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010}\u001a\u00020I8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b}\u0010~R\u0014\u0010\u007f\u001a\u00020I8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u007f\u0010~R\u0019\u0010\u0083\u0001\u001a\u0004\u0018\u00010G8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001¨\u0006\u008b\u0001"}, d2 = {"Lcom/disney/wdpro/tangram/dataparser/concrete/Card;", "Lcom/disney/wdpro/tangram/dataparser/concrete/ComponentLifecycle;", "Lcom/disney/wdpro/tangram/config/model/BaseDataOwner;", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "style", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "getStyle", "()Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "setStyle", "(Lcom/disney/wdpro/tangram/dataparser/concrete/Style;)V", "maxChildren", "", "getMaxChildren", "()I", "setMaxChildren", "(I)V", "serviceManager", "Lcom/disney/wdpro/tangram/core/service/ServiceManager;", "getServiceManager", "()Lcom/disney/wdpro/tangram/core/service/ServiceManager;", "setServiceManager", "(Lcom/disney/wdpro/tangram/core/service/ServiceManager;)V", "mCells", "", "Lcom/disney/wdpro/tangram/structure/BaseCell;", "getMCells", "()Ljava/util/List;", "setMCells", "(Ljava/util/List;)V", "childrenCards", "", "Lcom/disney/wdpro/tangram/vlayout/Range;", "mHeader", "getMHeader", "()Lcom/disney/wdpro/tangram/structure/BaseCell;", "setMHeader", "(Lcom/disney/wdpro/tangram/structure/BaseCell;)V", "mFooter", "getMFooter", "setMFooter", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "getData", "noticeChangeJob", "Lkotlinx/coroutines/Job;", "setData", "", "data", "engine", "Lcom/disney/wdpro/tangram/BaseTangramEngine;", "getEngine", "()Lcom/disney/wdpro/tangram/BaseTangramEngine;", "workerDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "getWorkerDispatcher", "()Lkotlinx/coroutines/CoroutineDispatcher;", "type", NvsFxDescription.ParamInfoObject.PARAM_STRING_TYPE, "getStringType", "setStringType", "parseWith", "segmentBean", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "resolver", "Lcom/disney/wdpro/tangram/MVHelper;", "isParseCell", "", "getStyleDataManagerAndInitData", "Lcom/disney/wdpro/tangram/core/service/StyleDataManager;", "noticeSourceDataChanged", "noticeSourceDataChangedAsync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseHeaderAndFooter", "header", "getHeader", "footer", "getFooter", "parseCell", MapController.ITEM_LAYER_TAG, "cell", "appended", "parseStyle", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", UIProperty.action_value, "Lcom/disney/wdpro/tangram/vlayout/LayoutHelper;", "existLayoutHelper", "getExistLayoutHelper", "()Lcom/disney/wdpro/tangram/vlayout/LayoutHelper;", "mRetainLayout", "layoutHelper", "getLayoutHelper", "convertLayoutHelper", "oldHelper", "mIsExposed", "viewAttachedFromWindow", "onBindCell", "offset", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "showFromEnd", "getCellById", "getCells", "", "Landroid/view/View;", "setCells", "cells", "addCell", "addCells", "parent", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "removeAllCells", "removeCell", "removeCellSilently", "replaceCell", "oldCell", "newCell", "addCellInternal", NotificationCompat.GROUP_KEY_SILENT, "isValid", "()Z", "isShow", "notifyDataChange", "onAdded", "onRemoved", "mVHelper", "getMVHelper", "()Lcom/disney/wdpro/tangram/MVHelper;", "findChildCardById", "BindListener", "UnbindListener", "NaNCard", "Companion", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class Card extends ComponentLifecycle implements BaseDataOwner {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Card NaN = new NaNCard();
    private static final String TAG = "Card";
    private BaseData baseData;
    private LayoutHelper existLayoutHelper;
    private String id;
    private BaseCell<?> mFooter;
    private BaseCell<?> mHeader;
    private boolean mIsExposed;
    private ServiceManager serviceManager;
    private Style style;
    private int maxChildren = Integer.MAX_VALUE;
    private List<BaseCell<?>> mCells = new ArrayList();
    private Map<Range<Integer>, ? extends Card> childrenCards = new HashMap();
    private Job noticeChangeJob = JobKt__JobKt.Job$default(null, 1, null);
    private boolean mRetainLayout = true;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/tangram/dataparser/concrete/Card$BindListener;", "Lcom/disney/wdpro/tangram/vlayout/layout/BaseLayoutHelper$LayoutViewBindListener;", "url", "", "<init>", "(Ljava/lang/String;)V", "onBind", "", "layoutView", "Landroid/view/View;", "baseLayoutHelper", "Lcom/disney/wdpro/tangram/vlayout/layout/BaseLayoutHelper;", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static class BindListener implements BaseLayoutHelper.LayoutViewBindListener {
        private final String url;

        public BindListener(String str) {
            this.url = str;
        }

        @Override // com.disney.wdpro.tangram.vlayout.layout.BaseLayoutHelper.LayoutViewBindListener
        public void onBind(View layoutView, BaseLayoutHelper baseLayoutHelper) {
            Intrinsics.checkNotNullParameter(layoutView, "layoutView");
            Intrinsics.checkNotNullParameter(baseLayoutHelper, "baseLayoutHelper");
            if (TextUtils.isEmpty(this.url) || !(layoutView instanceof ImageView)) {
                return;
            }
            ImageUtils.doLoadImageUrl((ImageView) layoutView, this.url);
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\b\u001a\u0006\u0012\u0002\b\u00030\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J:\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0007R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/tangram/dataparser/concrete/Card$Companion;", "", "<init>", "()V", "NaN", "Lcom/disney/wdpro/tangram/dataparser/concrete/Card;", "TAG", "", "createWrapperCell", "Lcom/disney/wdpro/tangram/structure/BaseCell;", "parent", "mvHelper", "Lcom/disney/wdpro/tangram/MVHelper;", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/tangram/config/model/BaseData;", "serviceManager", "Lcom/disney/wdpro/tangram/core/service/ServiceManager;", "createCell", "appended", "", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BaseCell<?> createCell(Card parent, MVHelper mvHelper, BaseData item, ServiceManager serviceManager, boolean appended) {
            String stringType;
            BaseCell<?> baseCell;
            Intrinsics.checkNotNullParameter(mvHelper, "mvHelper");
            if (item != null && (stringType = item.getStringType()) != null && mvHelper.getMvResolver().getViewClass(stringType) != null) {
                if (mvHelper.getMvResolver().isCompatibleType(stringType)) {
                    baseCell = (BaseCell) TangramUtils.INSTANCE.newInstance(mvHelper.getMvResolver().getCellClass(stringType));
                    if (baseCell == null) {
                        return BaseCell.NaN;
                    }
                } else {
                    baseCell = new BaseCell<>(stringType);
                }
                baseCell.setServiceManager(serviceManager);
                baseCell.setData(item);
                if (parent != null) {
                    parent.parseCell(mvHelper, item, baseCell, appended);
                } else {
                    mvHelper.parseCell(baseCell, item);
                }
                baseCell.setStringType(stringType);
                return baseCell;
            }
            return BaseCell.NaN;
        }

        public final BaseCell<?> createWrapperCell(Card parent, MVHelper mvHelper, BaseData item, ServiceManager serviceManager) {
            Intrinsics.checkNotNullParameter(mvHelper, "mvHelper");
            return createCell(parent, mvHelper, item, serviceManager, false);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/tangram/dataparser/concrete/Card$NaNCard;", "Lcom/disney/wdpro/tangram/dataparser/concrete/Card;", "<init>", "()V", "isValid", "", "()Z", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NaNCard extends Card {
        @Override // com.disney.wdpro.tangram.dataparser.concrete.Card
        public boolean isValid() {
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/tangram/dataparser/concrete/Card$UnbindListener;", "Lcom/disney/wdpro/tangram/vlayout/layout/BaseLayoutHelper$LayoutViewUnBindListener;", "<init>", "()V", "onUnbind", "", "layoutView", "Landroid/view/View;", "baseLayoutHelper", "Lcom/disney/wdpro/tangram/vlayout/layout/BaseLayoutHelper;", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static class UnbindListener implements BaseLayoutHelper.LayoutViewUnBindListener {
        @Override // com.disney.wdpro.tangram.vlayout.layout.BaseLayoutHelper.LayoutViewUnBindListener
        public void onUnbind(View layoutView, BaseLayoutHelper baseLayoutHelper) {
            Intrinsics.checkNotNullParameter(layoutView, "layoutView");
            Intrinsics.checkNotNullParameter(baseLayoutHelper, "baseLayoutHelper");
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.tangram.dataparser.concrete.Card$noticeSourceDataChangedAsync$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.tangram.dataparser.concrete.Card$noticeSourceDataChangedAsync$2", f = "Card.kt", l = {156}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ServiceManager $serviceManager;
        final /* synthetic */ SourceDataManager $sourceDataManager;
        int label;
        final /* synthetic */ Card this$0;

        /* JADX INFO: renamed from: com.disney.wdpro.tangram.dataparser.concrete.Card$noticeSourceDataChangedAsync$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.tangram.dataparser.concrete.Card$noticeSourceDataChangedAsync$2$1", f = "Card.kt", l = {}, m = "invokeSuspend")
        static final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ SourceDataManager $sourceDataManager;
            int label;
            final /* synthetic */ Card this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(SourceDataManager sourceDataManager, Card card, Continuation continuation) {
                super(2, continuation);
                this.$sourceDataManager = sourceDataManager;
                this.this$0 = card;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$sourceDataManager, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$sourceDataManager.initData(this.this$0.baseData, this.this$0.getBaseData().getSourceCode());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ServiceManager serviceManager, Card card, SourceDataManager sourceDataManager, Continuation continuation) {
            super(2, continuation);
            this.$serviceManager = serviceManager;
            this.this$0 = card;
            this.$sourceDataManager = sourceDataManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$serviceManager, this.this$0, this.$sourceDataManager, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher workerDispatcher = ((BaseTangramEngine) this.$serviceManager).getWorkerDispatcher();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$sourceDataManager, this.this$0, null);
                this.label = 1;
                if (BuildersKt.withContext(workerDispatcher, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.notifyDataChange();
            return Unit.INSTANCE;
        }
    }

    private final boolean addCellInternal(Card parent, int index, BaseCell<?> cell, boolean silent) {
        if (cell == null) {
            return false;
        }
        cell.setParentCard(parent);
        cell.setServiceManager(this.serviceManager);
        MVHelper mVHelper = getMVHelper();
        if (mVHelper == null || !mVHelper.isValid(cell, this.serviceManager)) {
            return false;
        }
        cell.setPosotion(this.mCells.size());
        if (!silent && this.mIsActivated.get()) {
            cell.added();
        }
        this.mCells.add(index, cell);
        return true;
    }

    private final boolean addCellInternal(BaseCell<?> cell, boolean silent) {
        if (cell == null) {
            return false;
        }
        cell.setParentCard(this);
        cell.setServiceManager(this.serviceManager);
        MVHelper mVHelper = getMVHelper();
        if (mVHelper == null || !mVHelper.isValid(cell, this.serviceManager)) {
            return false;
        }
        cell.setPosotion(this.mCells.size());
        if (!silent && this.mIsActivated.get()) {
            cell.added();
        }
        this.mCells.add(cell);
        return true;
    }

    public static final BaseCell<?> createCell(Card card, MVHelper mVHelper, BaseData baseData, ServiceManager serviceManager, boolean z) {
        return INSTANCE.createCell(card, mVHelper, baseData, serviceManager, z);
    }

    private final MVHelper getMVHelper() {
        ServiceManager serviceManager = this.serviceManager;
        if (serviceManager == null) {
            return null;
        }
        Intrinsics.checkNotNull(serviceManager);
        return (MVHelper) serviceManager.getService(MVHelper.class);
    }

    private final CoroutineDispatcher getWorkerDispatcher() {
        CoroutineDispatcher workerDispatcher;
        BaseTangramEngine<?, ?> engine = getEngine();
        return (engine == null || (workerDispatcher = engine.getWorkerDispatcher()) == null) ? Dispatchers.getDefault() : workerDispatcher;
    }

    static /* synthetic */ Object noticeSourceDataChangedAsync$suspendImpl(Card card, Continuation continuation) {
        LifecycleOwner lifecycleOwner = card.serviceManager;
        Intrinsics.checkNotNull(lifecycleOwner);
        SourceDataManager sourceDataManager = (SourceDataManager) lifecycleOwner.getService(SourceDataManager.class);
        if (sourceDataManager == null) {
            throw new IllegalStateException("Must register SourceDataManager into ServiceManager first");
        }
        if (lifecycleOwner instanceof BaseTangramEngine) {
            card.noticeChangeJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), HelperKt.getDefaultExceptionHandler(), null, new AnonymousClass2(lifecycleOwner, card, sourceDataManager, null), 2, null);
        }
        return Unit.INSTANCE;
    }

    public final void addCell(BaseCell<?> cell) {
        addCellInternal(cell, false);
    }

    public final void addCells(Card parent, int index, List<? extends BaseCell<?>> cells) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (cells != null) {
            Iterator<T> it = cells.iterator();
            int i = 0;
            while (it.hasNext()) {
                addCellInternal(parent, i + index, (BaseCell) it.next(), false);
                i++;
            }
        }
    }

    public final void addCells(List<? extends BaseCell<?>> cells) {
        if (cells != null) {
            Iterator<? extends BaseCell<?>> it = cells.iterator();
            while (it.hasNext()) {
                addCellInternal(it.next(), false);
            }
        }
    }

    public LayoutHelper convertLayoutHelper(LayoutHelper oldHelper) {
        return null;
    }

    public final Card findChildCardById(String id) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = this.childrenCards.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(id, ((Card) ((Map.Entry) next).getValue()).id));
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (Card) entry.getValue();
        }
        return null;
    }

    public final BaseCell<?> getCellById(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        int size = this.mCells.size();
        for (int i = 0; i < size; i++) {
            BaseCell<?> baseCell = this.mCells.get(i);
            if (baseCell.getId() != null && Intrinsics.areEqual(baseCell.getId(), id)) {
                return baseCell;
            }
        }
        return null;
    }

    public List<BaseCell<? extends View>> getCells() {
        List<BaseCell<? extends View>> listUnmodifiableList = Collections.unmodifiableList(this.mCells);
        Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(...)");
        return listUnmodifiableList;
    }

    @Override // com.disney.wdpro.tangram.config.model.BaseDataOwner
    /* JADX INFO: renamed from: getData */
    public BaseData getBaseData() {
        BaseData baseData = this.baseData;
        return baseData == null ? new BaseData() : baseData;
    }

    public final BaseTangramEngine<?, ?> getEngine() {
        ServiceManager serviceManager = this.serviceManager;
        if (serviceManager instanceof BaseTangramEngine) {
            return (BaseTangramEngine) serviceManager;
        }
        return null;
    }

    public final LayoutHelper getExistLayoutHelper() {
        return this.existLayoutHelper;
    }

    public final BaseCell<?> getFooter() {
        BaseCell<?> baseCell = this.mFooter;
        if (baseCell != null) {
            return baseCell;
        }
        if (this.mCells.isEmpty()) {
            return null;
        }
        List<BaseCell<?>> list = this.mCells;
        BaseCell<?> baseCell2 = list.get(list.size() - 1);
        if (!TangramUtils.INSTANCE.isFooterCell(baseCell2.getStringType())) {
            return null;
        }
        this.mFooter = baseCell2;
        return baseCell2;
    }

    public final BaseCell<?> getHeader() {
        BaseCell<?> baseCell = this.mHeader;
        if (baseCell != null) {
            return baseCell;
        }
        if (this.mCells.isEmpty()) {
            return null;
        }
        BaseCell<?> baseCell2 = (BaseCell) CollectionsKt.first((List) this.mCells);
        if (!TangramUtils.INSTANCE.isHeaderCell(baseCell2.getStringType())) {
            return null;
        }
        this.mHeader = baseCell2;
        return baseCell2;
    }

    public final String getId() {
        return this.id;
    }

    public final LayoutHelper getLayoutHelper() {
        LayoutHelper layoutHelperConvertLayoutHelper = convertLayoutHelper(this.existLayoutHelper);
        if (layoutHelperConvertLayoutHelper == null) {
            return null;
        }
        Style style = this.style;
        if (style != null) {
            if (layoutHelperConvertLayoutHelper instanceof BaseLayoutHelper) {
                BaseLayoutHelper baseLayoutHelper = (BaseLayoutHelper) layoutHelperConvertLayoutHelper;
                baseLayoutHelper.setBgColor(style.getBgColor());
                String bgImgUrl = style.getBgImgUrl();
                if (bgImgUrl == null || StringsKt.isBlank(bgImgUrl)) {
                    baseLayoutHelper.setLayoutViewBindListener(null);
                    baseLayoutHelper.setLayoutViewUnBindListener(null);
                } else {
                    baseLayoutHelper.setLayoutViewBindListener(new BindListener(style.getBgImgUrl()));
                    baseLayoutHelper.setLayoutViewUnBindListener(new UnbindListener());
                }
            }
            if (layoutHelperConvertLayoutHelper instanceof MarginLayoutHelper) {
                MarginLayoutHelper marginLayoutHelper = (MarginLayoutHelper) layoutHelperConvertLayoutHelper;
                marginLayoutHelper.setMargin(style.getMargin()[0], style.getMargin()[1], style.getMargin()[2], style.getMargin()[3]);
                marginLayoutHelper.setPadding(style.getPadding()[0], style.getPadding()[1], style.getPadding()[2], style.getPadding()[3]);
            }
            if (this.mRetainLayout) {
                this.existLayoutHelper = layoutHelperConvertLayoutHelper;
            }
        }
        return layoutHelperConvertLayoutHelper;
    }

    protected final List<BaseCell<?>> getMCells() {
        return this.mCells;
    }

    protected final BaseCell<?> getMFooter() {
        return this.mFooter;
    }

    protected final BaseCell<?> getMHeader() {
        return this.mHeader;
    }

    public final int getMaxChildren() {
        return this.maxChildren;
    }

    public final ServiceManager getServiceManager() {
        return this.serviceManager;
    }

    public final String getStringType() {
        String stringType = getBaseData().getStringType();
        return stringType == null ? "" : stringType;
    }

    public final Style getStyle() {
        return this.style;
    }

    protected final StyleDataManager getStyleDataManagerAndInitData(SegmentBean segmentBean) {
        Intrinsics.checkNotNullParameter(segmentBean, "segmentBean");
        ServiceManager serviceManager = this.serviceManager;
        Intrinsics.checkNotNull(serviceManager);
        StyleDataManager styleDataManager = (StyleDataManager) serviceManager.getService(StyleDataManager.class);
        if (styleDataManager == null) {
            throw new IllegalStateException("Must register StyleDataManager into ServiceManager first");
        }
        ServiceManager serviceManager2 = this.serviceManager;
        Intrinsics.checkNotNull(serviceManager2);
        PageOwner pageOwner = (PageOwner) serviceManager2.getService(PageOwner.class);
        if (pageOwner == null) {
            throw new IllegalStateException("Must register PageOwner into ServiceManager first");
        }
        styleDataManager.initStyle(this, segmentBean.getStyleId(), pageOwner.getThemeId());
        ServiceManager serviceManager3 = this.serviceManager;
        Intrinsics.checkNotNull(serviceManager3);
        SourceDataManager sourceDataManager = (SourceDataManager) serviceManager3.getService(SourceDataManager.class);
        if (sourceDataManager == null) {
            throw new IllegalStateException("Must register SourceDataManager into ServiceManager first");
        }
        sourceDataManager.initData(this.baseData, segmentBean.getSourceCode());
        return styleDataManager;
    }

    public boolean isShow() {
        BaseData baseData;
        BaseData baseData2 = this.baseData;
        if (baseData2 == null) {
            return false;
        }
        if (!(baseData2 instanceof SegmentBean)) {
            return true;
        }
        TangramUtils tangramUtils = TangramUtils.INSTANCE;
        if (tangramUtils.isHookType(baseData2.getStyleId())) {
            return true;
        }
        List<BaseData> items = ((SegmentBean) baseData2).getItems();
        if (items == null || (baseData = (BaseData) CollectionsKt.getOrNull(items, items.size() - 1)) == null) {
            return false;
        }
        return !tangramUtils.isHeaderCell(baseData.getStringType());
    }

    public boolean isValid() {
        BaseData baseData = this.baseData;
        return (TextUtils.isEmpty(baseData != null ? baseData.getStringType() : null) || this.serviceManager == null) ? false : true;
    }

    public void noticeSourceDataChanged() {
        if (this.noticeChangeJob.isActive()) {
            Job.DefaultImpls.cancel$default(this.noticeChangeJob, null, 1, null);
        }
        ServiceManager serviceManager = this.serviceManager;
        Intrinsics.checkNotNull(serviceManager);
        SourceDataManager sourceDataManager = (SourceDataManager) serviceManager.getService(SourceDataManager.class);
        if (sourceDataManager == null) {
            throw new IllegalStateException("Must register SourceDataManager into ServiceManager first");
        }
        sourceDataManager.initData(this.baseData, getBaseData().getSourceCode());
        notifyDataChange();
    }

    public Object noticeSourceDataChangedAsync(Continuation continuation) {
        return noticeSourceDataChangedAsync$suspendImpl(this, continuation);
    }

    public void notifyDataChange() {
        ServiceManager serviceManager = this.serviceManager;
        if (serviceManager instanceof Engine) {
            Intrinsics.checkNotNull(serviceManager, "null cannot be cast to non-null type com.disney.wdpro.tangram.Engine");
            ((Engine) serviceManager).refresh();
        }
    }

    @Override // com.disney.wdpro.tangram.dataparser.concrete.ComponentLifecycle
    protected void onAdded() {
        for (BaseCell<?> baseCell : this.mCells) {
            if (!baseCell.mIsActivated.get()) {
                baseCell.added();
            }
        }
    }

    public final void onBindCell(int offset, int position, boolean showFromEnd) {
    }

    @Override // com.disney.wdpro.tangram.dataparser.concrete.ComponentLifecycle
    protected void onRemoved() {
        for (BaseCell<?> baseCell : this.mCells) {
            if (baseCell.mIsActivated.get()) {
                baseCell.removed();
            }
        }
    }

    protected final void parseCell(MVHelper resolver, BaseData item, BaseCell<?> cell, boolean appended) {
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(item, "item");
        resolver.parseCell(cell, item);
        if (!appended || addCellInternal(cell, false)) {
            return;
        }
        LogUtils.w(TAG, "Parse invalid cell with data: " + item);
    }

    protected void parseHeaderAndFooter() {
        this.mHeader = getHeader();
        this.mFooter = getFooter();
    }

    protected void parseStyle(SimpleStyle simpleStyle) {
        Style style = new Style();
        this.style = style;
        Intrinsics.checkNotNull(style);
        style.parseWith(simpleStyle);
    }

    public void parseWith(SegmentBean segmentBean, MVHelper resolver) {
        Intrinsics.checkNotNullParameter(segmentBean, "segmentBean");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        parseWith(segmentBean, resolver, true);
    }

    public final void parseWith(SegmentBean segmentBean, MVHelper resolver, boolean isParseCell) {
        Intrinsics.checkNotNullParameter(segmentBean, "segmentBean");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        if (this.serviceManager == null) {
            throw new IllegalArgumentException("serviceManager is null when parsing card");
        }
        StyleDataManager styleDataManagerAndInitData = getStyleDataManagerAndInitData(segmentBean);
        parseStyle(getBaseData().getSimpleStyle());
        List<BaseData> items = segmentBean.getItems();
        List list = items != null ? CollectionsKt.toList(items) : null;
        if (list != null && isParseCell) {
            int iCoerceAtMost = RangesKt.coerceAtMost(list.size(), this.maxChildren);
            for (int i = 0; i < iCoerceAtMost; i++) {
                BaseData baseData = (BaseData) list.get(i);
                baseData.setStringType(styleDataManagerAndInitData.getStyleType(baseData.getStyleId()));
                INSTANCE.createCell(this, resolver, baseData, this.serviceManager, true);
            }
        }
        parseHeaderAndFooter();
    }

    public final void removeAllCells() {
        int size = this.mCells.size();
        for (int i = 0; i < size; i++) {
            this.mCells.get(i).onRemoved();
        }
        this.mCells.clear();
    }

    public final boolean removeCell(BaseCell<?> cell) {
        if (cell == null) {
            return false;
        }
        boolean zRemove = this.mCells.remove(cell);
        if (zRemove) {
            cell.onRemoved();
        }
        notifyDataChange();
        return zRemove;
    }

    public final boolean removeCellSilently(BaseCell<?> cell) {
        if (cell == null) {
            return false;
        }
        boolean zRemove = this.mCells.remove(cell);
        if (zRemove) {
            cell.onRemoved();
        }
        return zRemove;
    }

    public final boolean replaceCell(BaseCell<?> oldCell, BaseCell<?> newCell) {
        int iIndexOf;
        if (oldCell == null || newCell == null || (iIndexOf = this.mCells.indexOf(oldCell)) < 0) {
            return false;
        }
        this.mCells.set(iIndexOf, newCell);
        newCell.onAdded();
        oldCell.onRemoved();
        return true;
    }

    public void setCells(List<? extends BaseCell<? extends View>> cells) {
        this.mCells.clear();
        if (cells != null) {
            Iterator<? extends BaseCell<? extends View>> it = cells.iterator();
            while (it.hasNext()) {
                addCellInternal(it.next(), true);
            }
        }
    }

    @Override // com.disney.wdpro.tangram.config.model.BaseDataOwner
    public void setData(BaseData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.baseData = data;
    }

    public final void setId(String str) {
        this.id = str;
    }

    protected final void setMCells(List<BaseCell<?>> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mCells = list;
    }

    protected final void setMFooter(BaseCell<?> baseCell) {
        this.mFooter = baseCell;
    }

    protected final void setMHeader(BaseCell<?> baseCell) {
        this.mHeader = baseCell;
    }

    public final void setMaxChildren(int i) {
        this.maxChildren = i;
    }

    public final void setServiceManager(ServiceManager serviceManager) {
        this.serviceManager = serviceManager;
    }

    public final void setStringType(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        getBaseData().setStringType(type);
    }

    public final void setStyle(Style style) {
        this.style = style;
    }

    public void viewAttachedFromWindow() {
        ServiceManager serviceManager = this.serviceManager;
        Intrinsics.checkNotNull(serviceManager);
        TrackEventsSupport trackEventsSupport = (TrackEventsSupport) serviceManager.getService(TrackEventsSupport.class);
        if (trackEventsSupport != null) {
            trackEventsSupport.onTracking(null, getBaseData(), TrackEventsSupport.TrackType.STATE);
        }
    }
}
