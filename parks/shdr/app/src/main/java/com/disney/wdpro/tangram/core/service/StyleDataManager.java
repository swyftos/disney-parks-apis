package com.disney.wdpro.tangram.core.service;

import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.config.model.StyleScheme;
import com.disney.wdpro.tangram.dataparser.concrete.Card;
import com.disney.wdpro.tangram.structure.BaseCell;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u000e\u0010\u0007\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\bJ\u0014\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH&J$\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\nH&J(\u0010\f\u001a\u00020\u00032\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\nH&J\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\nH&¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/tangram/core/service/StyleDataManager;", "Lcom/disney/wdpro/tangram/core/service/BaseDataManager;", "addNewData", "", "newData", "", "Lcom/disney/wdpro/tangram/config/model/StyleScheme;", "loadFromCache", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStyleType", "", "styleId", "initStyle", "card", "Lcom/disney/wdpro/tangram/dataparser/concrete/Card;", "themeId", "cell", "Lcom/disney/wdpro/tangram/structure/BaseCell;", "getStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StyleDataManager extends BaseDataManager {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        public static CoroutineScope getWorkerScope(StyleDataManager styleDataManager) {
            return BaseDataManager.DefaultImpls.getWorkerScope(styleDataManager);
        }
    }

    void addNewData(List<StyleScheme> newData);

    SimpleStyle getStyle(String styleId, String themeId);

    String getStyleType(String styleId);

    void initStyle(Card card, String styleId, String themeId);

    void initStyle(BaseCell<?> cell, String styleId, String themeId);

    Object loadFromCache(Continuation continuation);
}
