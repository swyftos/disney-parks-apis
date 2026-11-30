package com.disney.wdpro.mstemplate.bean;

import android.text.TextUtils;
import com.disney.wdpro.facilityui.fragments.MenuListFragment;
import com.disney.wdpro.mstemplate.adapter.TimelineDataParserAdapter;
import com.disney.wdpro.mstemplate.common.NvsConstants;
import com.disney.wdpro.mstemplate.engine.util.ColorUtil;
import com.google.gson.annotations.SerializedName;
import com.meicam.sdk.NvsArbitraryData;
import com.meicam.sdk.NvsColor;
import com.meicam.sdk.NvsMaskRegionInfo;
import com.meicam.sdk.NvsPosition2D;
import com.meicam.sdk.NvsTimelineVideoFx;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MeicamTimelineVideoFxClip extends ClipInfo<NvsTimelineVideoFx> implements Serializable, TimelineDataParserAdapter {
    private String clipType;
    private String desc;
    private String displayName;
    private String displayNamezhCN;
    private String indicate;
    private float intensity;
    private boolean isIgnoreBackground;
    private boolean isInverseRegion;
    private boolean isRegional;

    @SerializedName("fxParams")
    protected Map<String, MeicamFxParam<?>> mMeicamFxParam;
    private float[] regionData;
    private MeicamMaskRegionInfo regionInfo;
    private float regionalFeatherWidth;
    private String subType;

    public class ClipFxType {
    }

    MeicamTimelineVideoFxClip(NvsTimelineVideoFx nvsTimelineVideoFx, String str, long j, long j2, String str2) {
        super(nvsTimelineVideoFx, "timelineVideoFx");
        this.isRegional = false;
        this.isIgnoreBackground = false;
        this.isInverseRegion = false;
        this.regionalFeatherWidth = 0.0f;
        this.mMeicamFxParam = new TreeMap();
        this.clipType = str;
        this.desc = str2;
        this.outPoint = j2 + j;
        this.inPoint = j;
    }

    private boolean setColor(String str, NvsColor nvsColor) {
        NvsTimelineVideoFx nvsTimelineVideoFx = (NvsTimelineVideoFx) getObject();
        if (nvsTimelineVideoFx == null) {
            return false;
        }
        nvsTimelineVideoFx.setColorVal(str, nvsColor);
        return true;
    }

    private void setValue(MeicamFxParam meicamFxParam) {
        if ("string".equals(meicamFxParam.getType())) {
            setStringVal(meicamFxParam.getKey(), (String) meicamFxParam.getValue());
            return;
        }
        if ("Position2D".equals(meicamFxParam.getType())) {
            setPosition2DVal(meicamFxParam.getKey(), (MeicamPosition2D) meicamFxParam.getValue());
            return;
        }
        if ("boolean".equals(meicamFxParam.getType())) {
            setBooleanVal(meicamFxParam.getKey(), ((Boolean) meicamFxParam.getValue()).booleanValue());
            return;
        }
        if ("float".equals(meicamFxParam.getType())) {
            Object value = meicamFxParam.getValue();
            if (value instanceof Float) {
                setFloatVal(meicamFxParam.getKey(), ((Float) value).floatValue());
                return;
            } else {
                if (value instanceof Double) {
                    setFloatVal(meicamFxParam.getKey(), new Float(((Double) value).doubleValue()).floatValue());
                    return;
                }
                return;
            }
        }
        if ("Object".equals(meicamFxParam.getType())) {
            setObjectVal(meicamFxParam.getKey(), meicamFxParam.getValue());
            return;
        }
        if (MenuListFragment.MENU.equals(meicamFxParam.getType())) {
            setMenuVal(meicamFxParam.getKey(), (String) meicamFxParam.getValue());
            return;
        }
        if (!"int".equals(meicamFxParam.getType())) {
            if ("color".equals(meicamFxParam.getType())) {
                setColor(meicamFxParam.getKey(), (String) meicamFxParam.getValue());
                return;
            }
            return;
        }
        Object value2 = meicamFxParam.getValue();
        if (value2 instanceof Double) {
            setIntVal(meicamFxParam.getKey(), (int) ((Double) value2).doubleValue());
        } else if (value2 instanceof Integer) {
            setIntVal(meicamFxParam.getKey(), ((Integer) value2).intValue());
        } else if (value2 instanceof Float) {
            setIntVal(meicamFxParam.getKey(), (int) ((Float) value2).floatValue());
        }
    }

    public void copyData(MeicamTimelineVideoFxClip meicamTimelineVideoFxClip) {
        setDisplayName(meicamTimelineVideoFxClip.getDisplayName());
        setSubType(meicamTimelineVideoFxClip.getSubType());
        setIntensity(meicamTimelineVideoFxClip.getIntensity());
        setDisplayNamezhCN(meicamTimelineVideoFxClip.getDisplayNamezhCN());
        setRegionData(meicamTimelineVideoFxClip.getRegionData());
        setIndicate(meicamTimelineVideoFxClip.getIndicate());
        setCreateTag(meicamTimelineVideoFxClip.getCreateTag());
        Set<String> setKeySet = meicamTimelineVideoFxClip.mMeicamFxParam.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        Iterator<String> it = setKeySet.iterator();
        while (it.hasNext()) {
            MeicamFxParam<?> meicamFxParam = meicamTimelineVideoFxClip.mMeicamFxParam.get(it.next());
            if (meicamFxParam != null) {
                setValue(meicamFxParam);
            }
        }
    }

    public String getClipType() {
        return this.clipType;
    }

    public String getDesc() {
        return this.desc;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getDisplayNamezhCN() {
        return this.displayNamezhCN;
    }

    public String getExtraTag() {
        return getTrackIndex() + "|" + getIndex() + "|" + getDesc() + "|" + getSubType();
    }

    public String getIndicate() {
        return this.indicate;
    }

    public float getIntensity() {
        return this.intensity;
    }

    public float[] getRegionData() {
        return this.regionData;
    }

    public String getSubType() {
        return this.subType;
    }

    @Override // com.disney.wdpro.mstemplate.bean.ClipInfo
    public float getZValue() {
        NvsTimelineVideoFx nvsTimelineVideoFx = (NvsTimelineVideoFx) getObject();
        return nvsTimelineVideoFx != null ? nvsTimelineVideoFx.getZValue() : super.getZValue();
    }

    public boolean isBuildFx() {
        return NvsConstants.TYPE_BUILD_IN.equals(this.clipType);
    }

    void loadData() {
        NvsTimelineVideoFx nvsTimelineVideoFx = (NvsTimelineVideoFx) getObject();
        this.zValue = nvsTimelineVideoFx.getZValue();
        this.desc = nvsTimelineVideoFx.getTimelineVideoFxType() == 0 ? nvsTimelineVideoFx.getBuiltinTimelineVideoFxName() : nvsTimelineVideoFx.getTimelineVideoFxPackageId();
        this.indicate = nvsTimelineVideoFx.getTemplateAttachment(NvsConstants.TEMPLATE_KEY_FOOTAGE_FX_GROUP);
        this.intensity = nvsTimelineVideoFx.getFilterIntensity();
        this.isRegional = nvsTimelineVideoFx.getRegional();
        this.regionData = nvsTimelineVideoFx.getRegion();
        this.clipType = nvsTimelineVideoFx.getTimelineVideoFxType() == 0 ? NvsConstants.TYPE_BUILD_IN : "package";
        this.isIgnoreBackground = nvsTimelineVideoFx.getIgnoreBackground();
        this.isInverseRegion = nvsTimelineVideoFx.getInverseRegion();
        this.regionalFeatherWidth = nvsTimelineVideoFx.getRegionalFeatherWidth();
        setInPoint(nvsTimelineVideoFx.getInPoint());
        setOutPoint(nvsTimelineVideoFx.getOutPoint());
        for (String[] strArr : NvsConstants.INSTANCE.getFxParams(nvsTimelineVideoFx.getBuiltinTimelineVideoFxName())) {
            String str = strArr[0];
            String str2 = strArr[1];
            if ("float".equals(str)) {
                setFloatVal(str2, (float) nvsTimelineVideoFx.getFloatVal(str2));
            } else if ("boolean".equals(str)) {
                setBooleanVal(str2, nvsTimelineVideoFx.getBooleanVal(str2));
            } else if ("string".equals(str)) {
                setStringVal(str2, nvsTimelineVideoFx.getStringVal(str2));
            } else if ("Object".equals(str)) {
                if ("Region Info".equals(str2)) {
                    MeicamMaskRegionInfo meicamMaskRegionInfo = new MeicamMaskRegionInfo();
                    meicamMaskRegionInfo.setRegionInfo((NvsMaskRegionInfo) nvsTimelineVideoFx.getArbDataVal(str2));
                    setObjectVal(str2, meicamMaskRegionInfo);
                } else if ("region".equals(str2)) {
                    setObjectVal(str2, nvsTimelineVideoFx.getArbDataVal(str2));
                }
            }
        }
        NvsMaskRegionInfo regionInfo = nvsTimelineVideoFx.getRegionInfo();
        if (regionInfo != null) {
            MeicamMaskRegionInfo meicamMaskRegionInfo2 = new MeicamMaskRegionInfo();
            meicamMaskRegionInfo2.setRegionInfo(regionInfo);
            setRegionInfo(meicamMaskRegionInfo2);
        }
    }

    public void recoverFromTimelineData(com.meicam.sdk.NvsObject nvsObject) {
        if (nvsObject instanceof NvsTimelineVideoFx) {
            setObject((NvsTimelineVideoFx) nvsObject);
            loadData();
        }
    }

    public void setBooleanVal(String str, boolean z) {
        MeicamFxParam<?> meicamFxParam = new MeicamFxParam<>("boolean", str, Boolean.valueOf(z));
        this.mMeicamFxParam.put(meicamFxParam.getKey(), meicamFxParam);
        NvsTimelineVideoFx nvsTimelineVideoFx = (NvsTimelineVideoFx) getObject();
        if (nvsTimelineVideoFx != null) {
            nvsTimelineVideoFx.setBooleanVal(str, z);
        }
    }

    public void setColor(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        setColor(str, ColorUtil.colorToNvsColor(str2));
        MeicamFxParam<?> meicamFxParam = new MeicamFxParam<>("color", str, str2);
        this.mMeicamFxParam.put(meicamFxParam.getKey(), meicamFxParam);
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setDisplayNamezhCN(String str) {
        this.displayNamezhCN = str;
    }

    public void setFloatVal(String str, float f) {
        if (Float.isNaN(f)) {
            f = 0.0f;
        }
        MeicamFxParam<?> meicamFxParam = new MeicamFxParam<>("float", str, Float.valueOf(f));
        this.mMeicamFxParam.put(meicamFxParam.getKey(), meicamFxParam);
        NvsTimelineVideoFx nvsTimelineVideoFx = (NvsTimelineVideoFx) getObject();
        if (nvsTimelineVideoFx != null) {
            nvsTimelineVideoFx.setFloatVal(str, f);
        }
    }

    @Override // com.disney.wdpro.mstemplate.bean.ClipInfo
    public void setInPoint(long j) {
        NvsTimelineVideoFx nvsTimelineVideoFx = (NvsTimelineVideoFx) getObject();
        if (nvsTimelineVideoFx != null) {
            nvsTimelineVideoFx.changeInPoint(j);
            super.setInPoint(j);
        }
    }

    public void setIndicate(String str) {
        this.indicate = str;
        NvsTimelineVideoFx nvsTimelineVideoFx = (NvsTimelineVideoFx) getObject();
        if (nvsTimelineVideoFx != null) {
            nvsTimelineVideoFx.setTemplateAttachment(NvsConstants.TEMPLATE_KEY_FOOTAGE_FX_GROUP, str);
        }
    }

    public void setIntVal(String str, int i) {
        if (Float.isNaN(i)) {
            i = 0;
        }
        MeicamFxParam<?> meicamFxParam = new MeicamFxParam<>("int", str, Integer.valueOf(i));
        this.mMeicamFxParam.put(meicamFxParam.getKey(), meicamFxParam);
        NvsTimelineVideoFx nvsTimelineVideoFx = (NvsTimelineVideoFx) getObject();
        if (nvsTimelineVideoFx != null) {
            nvsTimelineVideoFx.setIntVal(str, i);
        }
    }

    public void setIntensity(float f) {
        NvsTimelineVideoFx nvsTimelineVideoFx;
        if (Float.isNaN(f) || (nvsTimelineVideoFx = (NvsTimelineVideoFx) getObject()) == null) {
            return;
        }
        nvsTimelineVideoFx.setFilterIntensity(f);
        this.intensity = f;
    }

    public void setMenuVal(String str, String str2) {
        MeicamFxParam<?> meicamFxParam = new MeicamFxParam<>(MenuListFragment.MENU, str, str2);
        this.mMeicamFxParam.put(meicamFxParam.getKey(), meicamFxParam);
        NvsTimelineVideoFx nvsTimelineVideoFx = (NvsTimelineVideoFx) getObject();
        if (nvsTimelineVideoFx != null) {
            nvsTimelineVideoFx.setMenuVal(str, str2);
        }
    }

    public void setObjectVal(String str, Object obj) {
        MeicamFxParam<?> meicamFxParam = new MeicamFxParam<>("Object", str, obj);
        this.mMeicamFxParam.put(meicamFxParam.getKey(), meicamFxParam);
        NvsTimelineVideoFx nvsTimelineVideoFx = (NvsTimelineVideoFx) getObject();
        if (nvsTimelineVideoFx == null || !(obj instanceof NvsMaskRegionInfo)) {
            return;
        }
        nvsTimelineVideoFx.setArbDataVal(str, (NvsArbitraryData) obj);
    }

    @Override // com.disney.wdpro.mstemplate.bean.ClipInfo
    public void setOutPoint(long j) {
        NvsTimelineVideoFx nvsTimelineVideoFx = (NvsTimelineVideoFx) getObject();
        if (nvsTimelineVideoFx != null) {
            nvsTimelineVideoFx.changeOutPoint(j);
            super.setOutPoint(j);
        }
    }

    public void setPosition2DVal(String str, MeicamPosition2D meicamPosition2D) {
        NvsTimelineVideoFx nvsTimelineVideoFx = (NvsTimelineVideoFx) getObject();
        if (nvsTimelineVideoFx != null) {
            nvsTimelineVideoFx.setPosition2DVal(str, new NvsPosition2D(meicamPosition2D.x, meicamPosition2D.y));
        }
        MeicamFxParam<?> meicamFxParam = new MeicamFxParam<>("Position2D", str, meicamPosition2D);
        this.mMeicamFxParam.put(meicamFxParam.getKey(), meicamFxParam);
    }

    public void setRegionData(float[] fArr) {
        NvsTimelineVideoFx nvsTimelineVideoFx;
        if (fArr == null || (nvsTimelineVideoFx = (NvsTimelineVideoFx) getObject()) == null) {
            return;
        }
        nvsTimelineVideoFx.setRegion(fArr);
        this.regionData = fArr;
        setRegional(true);
    }

    public void setRegionInfo(MeicamMaskRegionInfo meicamMaskRegionInfo) {
        NvsTimelineVideoFx nvsTimelineVideoFx = (NvsTimelineVideoFx) getObject();
        if (nvsTimelineVideoFx != null) {
            nvsTimelineVideoFx.setRegionInfo(meicamMaskRegionInfo.getMaskRegionInfo());
            this.regionInfo = meicamMaskRegionInfo;
        }
    }

    public void setRegional(boolean z) {
        NvsTimelineVideoFx nvsTimelineVideoFx = (NvsTimelineVideoFx) getObject();
        if (nvsTimelineVideoFx != null) {
            nvsTimelineVideoFx.setRegional(z);
            this.isRegional = z;
        }
    }

    public void setStringVal(String str, String str2) {
        MeicamFxParam<?> meicamFxParam = new MeicamFxParam<>("string", str, str2);
        this.mMeicamFxParam.put(meicamFxParam.getKey(), meicamFxParam);
        NvsTimelineVideoFx nvsTimelineVideoFx = (NvsTimelineVideoFx) getObject();
        if (nvsTimelineVideoFx != null) {
            nvsTimelineVideoFx.setStringVal(str, str2);
        }
    }

    public void setSubType(String str) {
        this.subType = str;
    }

    @Override // com.disney.wdpro.mstemplate.bean.ClipInfo
    public void setZValue(float f) {
        NvsTimelineVideoFx nvsTimelineVideoFx = (NvsTimelineVideoFx) getObject();
        if (nvsTimelineVideoFx != null) {
            nvsTimelineVideoFx.setZValue(f);
            super.setZValue(f);
        }
    }
}
