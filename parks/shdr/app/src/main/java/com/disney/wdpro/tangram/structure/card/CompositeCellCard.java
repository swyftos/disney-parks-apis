package com.disney.wdpro.tangram.structure.card;

import android.view.View;
import com.disney.wdpro.tangram.MVHelper;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.core.service.PageOwner;
import com.disney.wdpro.tangram.core.service.ServiceManager;
import com.disney.wdpro.tangram.core.service.StyleDataManager;
import com.disney.wdpro.tangram.dataparser.concrete.Card;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.structure.cell.BaseCompositeCell;
import com.disney.wdpro.tangram.util.coroutines.HelperKt;
import com.disney.wdpro.tangram.vlayout.LayoutHelper;
import com.disney.wdpro.tangram.vlayout.layout.GridLayoutHelper;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 !2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001a\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007J\b\u0010\u0010\u001a\u00020\bH\u0016J\u000e\u0010\u0011\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J$\u0010\u0014\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0012\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0012\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016R\u0016\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/disney/wdpro/tangram/structure/card/CompositeCellCard;", "Lcom/disney/wdpro/tangram/structure/card/BaseNestedCard;", "<init>", "()V", "compositeCell", "Lcom/disney/wdpro/tangram/structure/cell/BaseCompositeCell;", "Landroid/view/View;", "parseWith", "", "segmentBean", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "resolver", "Lcom/disney/wdpro/tangram/MVHelper;", "setNewData", "fillData", "", "noticeSourceDataChanged", "noticeSourceDataChangedAsync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onlyParseData", "initStyleData", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "themeId", "", "styleDataManager", "Lcom/disney/wdpro/tangram/core/service/StyleDataManager;", "parseStyle", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "convertLayoutHelper", "Lcom/disney/wdpro/tangram/vlayout/LayoutHelper;", "oldHelper", "Companion", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class CompositeCellCard extends BaseNestedCard {
    private static final String LOG_TAG = "CompositeCellCard";
    private BaseCompositeCell<? extends View> compositeCell;

    /* JADX INFO: renamed from: com.disney.wdpro.tangram.structure.card.CompositeCellCard$noticeSourceDataChangedAsync$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.tangram.structure.card.CompositeCellCard$noticeSourceDataChangedAsync$2", f = "CompositeCellCard.kt", l = {66}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.tangram.structure.card.CompositeCellCard$noticeSourceDataChangedAsync$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.tangram.structure.card.CompositeCellCard$noticeSourceDataChangedAsync$2$1", f = "CompositeCellCard.kt", l = {}, m = "invokeSuspend")
        static final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ CompositeCellCard this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CompositeCellCard compositeCellCard, Continuation continuation) {
                super(2, continuation);
                this.this$0 = compositeCellCard;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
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
                this.this$0.notifyDataChange();
                return Unit.INSTANCE;
            }
        }

        AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CompositeCellCard.this.new AnonymousClass2(continuation);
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
                CompositeCellCard compositeCellCard = CompositeCellCard.this;
                BaseData baseData = compositeCellCard.getBaseData();
                Intrinsics.checkNotNull(baseData, "null cannot be cast to non-null type com.disney.wdpro.tangram.config.model.SegmentBean");
                compositeCellCard.onlyParseData((SegmentBean) baseData);
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(CompositeCellCard.this, null);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private final void initStyleData(BaseData baseData, String themeId, StyleDataManager styleDataManager) {
        List list;
        if (baseData == null) {
            return;
        }
        List<BaseData> subItems = baseData.getSubItems();
        if (subItems != null && (list = CollectionsKt.toList(subItems)) != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                initStyleData((BaseData) it.next(), themeId, styleDataManager);
            }
        }
        SimpleStyle style = styleDataManager.getStyle(baseData.getStyleId(), themeId);
        if (style == null) {
            style = new SimpleStyle(null, null, null, null, null, null, 63, null);
        }
        baseData.setSimpleStyle(style);
    }

    static /* synthetic */ Object noticeSourceDataChangedAsync$suspendImpl(CompositeCellCard compositeCellCard, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), compositeCellCard.new AnonymousClass2(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onlyParseData(SegmentBean segmentBean) {
        List list;
        StyleDataManager styleDataManagerAndInitData = getStyleDataManagerAndInitData(segmentBean);
        ServiceManager serviceManager = getServiceManager();
        Intrinsics.checkNotNull(serviceManager);
        PageOwner pageOwner = (PageOwner) serviceManager.getService(PageOwner.class);
        if (pageOwner == null) {
            throw new RuntimeException("Must register PageDataManager into ServiceManager first");
        }
        List<BaseData> items = segmentBean.getItems();
        if (items == null || (list = CollectionsKt.toList(items)) == null) {
            return;
        }
        int iCoerceAtMost = RangesKt.coerceAtMost(list.size(), getMaxChildren());
        for (int i = 0; i < iCoerceAtMost; i++) {
            BaseData baseData = (BaseData) list.get(i);
            baseData.setStringType(styleDataManagerAndInitData.getStyleType(baseData.getStyleId()));
            initStyleData(baseData, pageOwner.getThemeId(), styleDataManagerAndInitData);
        }
    }

    public static /* synthetic */ void setNewData$default(CompositeCellCard compositeCellCard, SegmentBean segmentBean, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setNewData");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        compositeCellCard.setNewData(segmentBean, z);
    }

    @Override // com.disney.wdpro.tangram.dataparser.concrete.Card
    public LayoutHelper convertLayoutHelper(LayoutHelper oldHelper) {
        GridLayoutHelper gridLayoutHelper = new GridLayoutHelper(1);
        gridLayoutHelper.setItemCount(getMCells().size());
        if (getStyle() != null) {
            Style style = getStyle();
            Intrinsics.checkNotNull(style);
            if (!Float.isNaN(style.getAspectRatio())) {
                Style style2 = getStyle();
                Intrinsics.checkNotNull(style2);
                gridLayoutHelper.setAspectRatio(style2.getAspectRatio());
            }
        }
        return gridLayoutHelper;
    }

    @Override // com.disney.wdpro.tangram.dataparser.concrete.Card
    public void noticeSourceDataChanged() {
        BaseData baseData = getBaseData();
        Intrinsics.checkNotNull(baseData, "null cannot be cast to non-null type com.disney.wdpro.tangram.config.model.SegmentBean");
        onlyParseData((SegmentBean) baseData);
        notifyDataChange();
    }

    @Override // com.disney.wdpro.tangram.dataparser.concrete.Card
    public Object noticeSourceDataChangedAsync(Continuation continuation) {
        return noticeSourceDataChangedAsync$suspendImpl(this, continuation);
    }

    @Override // com.disney.wdpro.tangram.dataparser.concrete.Card
    public void parseStyle(SimpleStyle simpleStyle) {
        BaseCompositeCell<? extends View> baseCompositeCell = this.compositeCell;
        BaseCompositeCell<? extends View> baseCompositeCell2 = null;
        if (baseCompositeCell == null) {
            Intrinsics.throwUninitializedPropertyAccessException("compositeCell");
            baseCompositeCell = null;
        }
        Style cardStyle = baseCompositeCell.getCardStyle();
        cardStyle.parseWith(simpleStyle);
        setStyle(cardStyle);
        BaseCompositeCell<? extends View> baseCompositeCell3 = this.compositeCell;
        if (baseCompositeCell3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("compositeCell");
        } else {
            baseCompositeCell2 = baseCompositeCell3;
        }
        baseCompositeCell2.setStyle(baseCompositeCell2.getNewStyle());
    }

    @Override // com.disney.wdpro.tangram.dataparser.concrete.Card
    public void parseWith(SegmentBean segmentBean, MVHelper resolver) {
        Intrinsics.checkNotNullParameter(segmentBean, "segmentBean");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        BaseData baseDataInitByDate = segmentBean.initByDate(segmentBean);
        baseDataInitByDate.setStringType(getStringType() + BaseCompositeCell.SUFFIX_KEY);
        BaseCell<?> baseCellCreateWrapperCell = Card.INSTANCE.createWrapperCell(this, resolver, baseDataInitByDate, getServiceManager());
        Intrinsics.checkNotNull(baseCellCreateWrapperCell, "null cannot be cast to non-null type com.disney.wdpro.tangram.structure.cell.BaseCompositeCell<*>");
        this.compositeCell = (BaseCompositeCell) baseCellCreateWrapperCell;
        onlyParseData(segmentBean);
        try {
            BaseCompositeCell<? extends View> baseCompositeCell = this.compositeCell;
            if (baseCompositeCell == null) {
                Intrinsics.throwUninitializedPropertyAccessException("compositeCell");
                baseCompositeCell = null;
            }
            resolver.parseCellWrapper(baseCompositeCell, new BaseData());
            BaseCompositeCell<? extends View> baseCompositeCell2 = this.compositeCell;
            if (baseCompositeCell2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("compositeCell");
                baseCompositeCell2 = null;
            }
            baseCompositeCell2.initCompositeCell(segmentBean);
            BaseCompositeCell<? extends View> baseCompositeCell3 = this.compositeCell;
            if (baseCompositeCell3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("compositeCell");
                baseCompositeCell3 = null;
            }
            super.setCells(CollectionsKt.listOf(baseCompositeCell3));
        } catch (Exception e) {
            HelperKt.tangramHandle(e);
            super.setCells(null);
        }
        SimpleStyle simpleStyle = segmentBean.getSimpleStyle();
        if (simpleStyle == null) {
            simpleStyle = new SimpleStyle(null, null, null, null, null, null, 63, null);
        }
        parseStyle(simpleStyle);
    }

    public final void setNewData(SegmentBean segmentBean) {
        Intrinsics.checkNotNullParameter(segmentBean, "segmentBean");
        setNewData$default(this, segmentBean, false, 2, null);
    }

    public final void setNewData(SegmentBean segmentBean, boolean fillData) {
        Intrinsics.checkNotNullParameter(segmentBean, "segmentBean");
        if (fillData) {
            onlyParseData(segmentBean);
        }
        BaseCompositeCell<? extends View> baseCompositeCell = this.compositeCell;
        if (baseCompositeCell == null) {
            Intrinsics.throwUninitializedPropertyAccessException("compositeCell");
            baseCompositeCell = null;
        }
        baseCompositeCell.initCompositeCell(segmentBean);
        notifyDataChange();
    }
}
