package com.disney.wdpro.tangram;

import android.view.View;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.core.service.PageOwner;
import com.disney.wdpro.tangram.core.service.ServiceManager;
import com.disney.wdpro.tangram.core.service.StyleDataManager;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.util.Preconditions;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class MVResolver {
    private ServiceManager mServiceManager;
    private ConcurrentHashMap<String, Class<? extends View>> typeViewMap = new ConcurrentHashMap<>(64);
    private ConcurrentHashMap<String, Class<? extends BaseCell>> typeCellMap = new ConcurrentHashMap<>(64);
    private ConcurrentHashMap<String, View> idViewMap = new ConcurrentHashMap<>(128);
    private ConcurrentHashMap<BaseCell, View> mvMap = new ConcurrentHashMap<>(128);
    private ConcurrentHashMap<View, BaseCell> vmMap = new ConcurrentHashMap<>(128);

    public BaseCell getCell(View view) {
        return this.vmMap.get(view);
    }

    public Class<? extends BaseCell> getCellClass(String str) {
        return this.typeCellMap.get(str);
    }

    public View getView(BaseCell baseCell) {
        return this.mvMap.get(baseCell);
    }

    @Deprecated
    public View getView(String str) {
        return this.idViewMap.get(str);
    }

    public Class<? extends View> getViewClass(String str) {
        return this.typeViewMap.get(str);
    }

    public boolean isCompatibleType(String str) {
        return this.typeCellMap.get(str) != null;
    }

    protected void parseCell(MVHelper mVHelper, BaseCell baseCell, BaseData baseData) {
        if (baseData == null) {
            return;
        }
        StyleDataManager styleDataManager = (StyleDataManager) this.mServiceManager.getService(StyleDataManager.class);
        Preconditions.checkState(styleDataManager != null, "Must register StyleDataManager into ServiceManager first");
        PageOwner pageOwner = (PageOwner) this.mServiceManager.getService(PageOwner.class);
        Preconditions.checkState(pageOwner != null, "Must register PageOwner into ServiceManager first");
        styleDataManager.initStyle((BaseCell<?>) baseCell, baseData.getStyleId(), pageOwner.getThemeId());
        parseCellNoDataInit(mVHelper, baseCell, baseData);
    }

    protected void parseCellNoDataInit(MVHelper mVHelper, BaseCell baseCell, BaseData baseData) {
        if (baseData == null) {
            return;
        }
        baseCell.parseWith(baseData, mVHelper);
        parseStyle(baseCell, baseCell.getBaseData().getSimpleStyle());
    }

    protected void parseStyle(BaseCell baseCell, SimpleStyle simpleStyle) {
        if (baseCell.parseStyleBySelf()) {
            if (simpleStyle == null) {
                baseCell.setStyle(new Style());
            } else {
                baseCell.parseStyle(simpleStyle);
            }
        }
    }

    @Deprecated
    protected void parseStyle(BaseCell baseCell, JSONObject jSONObject) {
    }

    public void register(String str, BaseCell baseCell, View view) {
        this.mvMap.put(baseCell, view);
        this.vmMap.put(view, baseCell);
        this.idViewMap.put(str, view);
    }

    public void register(String str, Class<? extends View> cls) {
        this.typeViewMap.put(str, cls);
    }

    public void registerCompatible(String str, Class<? extends BaseCell> cls) {
        this.typeCellMap.put(str, cls);
    }

    public void reset() {
        this.mvMap.clear();
        this.vmMap.clear();
        this.idViewMap.clear();
    }

    public void setServiceManager(ServiceManager serviceManager) {
        this.mServiceManager = serviceManager;
    }
}
