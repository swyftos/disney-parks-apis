package com.disney.wdpro.tangram.dataparser.concrete;

import android.text.TextUtils;
import com.disney.wdpro.tangram.MVHelper;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.RemoteDataSourceBean;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.core.service.ServiceManager;
import com.disney.wdpro.tangram.core.service.SourceDataManager;
import com.disney.wdpro.tangram.core.service.StyleDataManager;
import com.disney.wdpro.tangram.dataparser.DataParser;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.util.LogUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00102\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00030\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/tangram/dataparser/concrete/PojoDataParser;", "Lcom/disney/wdpro/tangram/dataparser/DataParser;", "Lcom/disney/wdpro/tangram/dataparser/concrete/Card;", "Lcom/disney/wdpro/tangram/structure/BaseCell;", "<init>", "()V", "parseGroup", "", "segmentList", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "serviceManager", "Lcom/disney/wdpro/tangram/core/service/ServiceManager;", "parseSingleGroup", "segmentBean", "removeNaNItems", "", "Companion", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PojoDataParser implements DataParser<Card, BaseCell<?>> {
    private static final String TAG = "PojoDataParser";

    private final void removeNaNItems(final SegmentBean segmentBean, ServiceManager serviceManager) {
        final SourceDataManager sourceDataManager = (SourceDataManager) serviceManager.getService(SourceDataManager.class);
        List<BaseData> items = segmentBean.getItems();
        if (items != null) {
            final Function1 function1 = new Function1() { // from class: com.disney.wdpro.tangram.dataparser.concrete.PojoDataParser$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(PojoDataParser.removeNaNItems$lambda$0(segmentBean, sourceDataManager, (BaseData) obj));
                }
            };
            items.removeIf(new Predicate() { // from class: com.disney.wdpro.tangram.dataparser.concrete.PojoDataParser$$ExternalSyntheticLambda1
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return PojoDataParser.removeNaNItems$lambda$1(function1, obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeNaNItems$lambda$0(SegmentBean segmentBean, SourceDataManager sourceDataManager, BaseData it) {
        RemoteDataSourceBean data;
        List<BaseData> itemsList;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getNeedDataSource()) {
            return TextUtils.isEmpty(segmentBean.getSourceCode()) || !(sourceDataManager == null || (data = sourceDataManager.getData(segmentBean.getSourceCode())) == null || (itemsList = data.getItemsList()) == null || !itemsList.isEmpty());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeNaNItems$lambda$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    @Override // com.disney.wdpro.tangram.dataparser.DataParser
    public List<Card> parseGroup(List<SegmentBean> segmentList, ServiceManager serviceManager) {
        Intrinsics.checkNotNullParameter(segmentList, "segmentList");
        Intrinsics.checkNotNullParameter(serviceManager, "serviceManager");
        int size = segmentList.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            Card singleGroup = parseSingleGroup(segmentList.get(i), serviceManager);
            if (singleGroup.isValid()) {
                arrayList.add(singleGroup);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.tangram.dataparser.DataParser
    public Card parseSingleGroup(SegmentBean segmentBean, ServiceManager serviceManager) {
        String styleType;
        Intrinsics.checkNotNullParameter(segmentBean, "segmentBean");
        Intrinsics.checkNotNullParameter(serviceManager, "serviceManager");
        CardResolver cardResolver = (CardResolver) serviceManager.getService(CardResolver.class);
        MVHelper mVHelper = (MVHelper) serviceManager.getService(MVHelper.class);
        StyleDataManager styleDataManager = (StyleDataManager) serviceManager.getService(StyleDataManager.class);
        if (cardResolver == null || mVHelper == null || styleDataManager == null) {
            Card.Companion companion = Card.INSTANCE;
        }
        removeNaNItems(segmentBean, serviceManager);
        if (styleDataManager == null || (styleType = styleDataManager.getStyleType(segmentBean.getStyleId())) == null) {
            styleType = "";
        }
        if (TextUtils.isEmpty(styleType)) {
            LogUtils.w(TAG, "Invalid card type when parse JSON data");
        } else {
            Card cardCreate = cardResolver != null ? cardResolver.create(styleType) : null;
            if (cardCreate != null) {
                cardCreate.setId(segmentBean.getId());
                cardCreate.setServiceManager(serviceManager);
                cardCreate.setData(segmentBean);
                cardCreate.setStringType(styleType);
                Intrinsics.checkNotNull(mVHelper);
                cardCreate.parseWith(segmentBean, mVHelper);
                if (cardCreate.isValid() && cardCreate.isShow()) {
                    return cardCreate;
                }
            } else {
                LogUtils.w(TAG, "Invalid card type not register");
            }
        }
        return Card.NaN;
    }
}
