package com.disney.wdpro.mstemplate.bean;

import android.text.TextUtils;
import com.disney.wdpro.facilityui.fragments.MenuListFragment;
import com.disney.wdpro.mstemplate.adapter.TimelineDataParserAdapter;
import com.disney.wdpro.mstemplate.common.NvsConstants;
import com.disney.wdpro.mstemplate.engine.util.ColorUtil;
import com.disney.wdpro.mstemplate.utils.GsonExt;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.google.gson.annotations.SerializedName;
import com.meicam.sdk.NvsArbitraryData;
import com.meicam.sdk.NvsColor;
import com.meicam.sdk.NvsMaskRegionInfo;
import com.meicam.sdk.NvsPosition2D;
import com.meicam.sdk.NvsVideoFx;
import java.io.Serializable;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MeicamVideoFx extends NvsObject<NvsVideoFx> implements Serializable, TimelineDataParserAdapter {
    protected String classType;
    protected String desc;
    private long inPoint;
    private long inPointInClip;
    protected int index;
    protected float intensity;
    private boolean isRegional;

    @SerializedName("fxParams")
    protected Map<String, MeicamFxParam<?>> mMeicamFxParam;

    @SerializedName("maskRegionInfoData")
    public MaskRegionInfoData maskRegionInfoData;

    @SerializedName("meicamMaskInfo")
    private MeicamMaskInfo meicamMaskInfo;
    private long outPoint;
    private long outPointInClip;
    private MeicamMaskRegionInfo regionInfo;
    protected String subType;
    private Set<String> timelineFxTagSet;
    protected String type;

    public class SubType {
    }

    MeicamVideoFx(NvsVideoFx nvsVideoFx, String str, String str2, String str3) {
        super(nvsVideoFx);
        this.classType = "videoFx";
        this.intensity = 1.0f;
        this.mMeicamFxParam = new TreeMap();
        this.isRegional = false;
        if (nvsVideoFx != null) {
            this.index = nvsVideoFx.getIndex();
            this.inPointInClip = nvsVideoFx.getInPoint();
            this.outPointInClip = nvsVideoFx.getOutPoint();
        }
        this.type = str;
        this.subType = str2;
        this.desc = str3;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001f  */
    private void setBooleanValue(String str) {
        boolean zBooleanValue;
        MeicamFxParam<?> meicamFxParam = this.mMeicamFxParam.get(str);
        if (meicamFxParam == null || meicamFxParam.getValue() == null) {
            zBooleanValue = false;
        } else {
            Object value = meicamFxParam.getValue();
            if (value instanceof Boolean) {
                zBooleanValue = ((Boolean) value).booleanValue();
            } else {
                zBooleanValue = false;
            }
        }
        ((NvsVideoFx) getObject()).setBooleanVal(str, zBooleanValue);
    }

    private void setFloatValue(String str) {
        MeicamFxParam<?> meicamFxParam = this.mMeicamFxParam.get(str);
        if (meicamFxParam == null || meicamFxParam.getValue() == null) {
            return;
        }
        Object value = meicamFxParam.getValue();
        ((NvsVideoFx) getObject()).setFloatVal(str, value instanceof Float ? ((Float) value).floatValue() : Float.parseFloat(value.toString()));
    }

    private boolean setNvsColor(String str, NvsColor nvsColor) {
        NvsVideoFx nvsVideoFx = (NvsVideoFx) getObject();
        if (nvsVideoFx == null) {
            return false;
        }
        nvsVideoFx.setColorVal(str, nvsColor);
        return true;
    }

    private void setStringValue(String str) {
        MeicamFxParam<?> meicamFxParam = this.mMeicamFxParam.get(str);
        if (meicamFxParam == null || meicamFxParam.getValue() == null) {
            return;
        }
        Object value = meicamFxParam.getValue();
        if (value instanceof String) {
            ((NvsVideoFx) getObject()).setStringVal(str, (String) value);
        }
    }

    private void setValue(NvsVideoFx nvsVideoFx, Map map) {
        for (String str : map.keySet()) {
            MeicamFxParam meicamFxParam = (MeicamFxParam) map.get(str);
            if (meicamFxParam != null) {
                if ("string".equals(meicamFxParam.getType())) {
                    if (NvsConstants.AMPLITUDE.equals(meicamFxParam.getKey())) {
                        Object value = meicamFxParam.getValue();
                        if (value != null) {
                            try {
                                nvsVideoFx.setExprVar(str, Double.parseDouble((String) value));
                            } catch (Exception unused) {
                            }
                        }
                    } else {
                        nvsVideoFx.setStringVal(str, (String) meicamFxParam.getValue());
                    }
                } else if (MenuListFragment.MENU.equals(meicamFxParam.getType())) {
                    nvsVideoFx.setMenuVal(str, (String) meicamFxParam.getValue());
                } else if ("int".equals(meicamFxParam.getType())) {
                    Object value2 = meicamFxParam.getValue();
                    if (value2 instanceof Integer) {
                        setIntVal(meicamFxParam.getKey(), ((Integer) value2).intValue());
                    } else if (value2 instanceof Double) {
                        setIntVal(meicamFxParam.getKey(), (int) ((Double) value2).doubleValue());
                    }
                } else if ("boolean".equals(meicamFxParam.getType())) {
                    nvsVideoFx.setBooleanVal(str, ((Boolean) meicamFxParam.getValue()).booleanValue());
                } else if ("float".equals(meicamFxParam.getType())) {
                    Object value3 = meicamFxParam.getValue();
                    if (value3 instanceof Float) {
                        nvsVideoFx.setFloatVal(str, ((Float) value3).floatValue());
                    } else if (value3 instanceof Double) {
                        nvsVideoFx.setFloatVal(str, ((Double) value3).doubleValue());
                    }
                } else if ("Position2D".equals(meicamFxParam.getType())) {
                    Object value4 = meicamFxParam.getValue();
                    if (value4 instanceof MeicamPosition2D) {
                        MeicamPosition2D meicamPosition2D = (MeicamPosition2D) value4;
                        nvsVideoFx.setPosition2DVal(str, new NvsPosition2D(meicamPosition2D.x, meicamPosition2D.y));
                    }
                } else if ("Object".equals(meicamFxParam.getType())) {
                    Object value5 = meicamFxParam.getValue();
                    if (value5 instanceof NvsArbitraryData) {
                        nvsVideoFx.setArbDataVal(str, (NvsArbitraryData) value5);
                    } else if ("Region Info".equals(str) || NvsConstants.KEY_PROPERTY_MASK_REGION_INFO.equals(str)) {
                        try {
                            MeicamMaskRegionInfo meicamMaskRegionInfo = (MeicamMaskRegionInfo) GsonExt.INSTANCE.fromJson(GsonExt.toJson(value5), MeicamMaskRegionInfo.class);
                            if (meicamMaskRegionInfo == null || meicamMaskRegionInfo.getMaskRegionInfo() == null) {
                                return;
                            }
                            nvsVideoFx.setArbDataVal(str, meicamMaskRegionInfo.getMaskRegionInfo());
                            return;
                        } catch (Exception e) {
                            ExceptionHandler.normal(e);
                            try {
                                NvsMaskRegionInfo nvsMaskRegionInfo = (NvsMaskRegionInfo) GsonExt.INSTANCE.fromJson(GsonExt.toJson(value5), NvsMaskRegionInfo.class);
                                if (nvsMaskRegionInfo != null) {
                                    nvsVideoFx.setArbDataVal(str, nvsMaskRegionInfo);
                                }
                            } catch (Exception e2) {
                                ExceptionHandler.normal(e2);
                            }
                        }
                    }
                } else if ("color".equals(meicamFxParam.getType())) {
                    setColor(meicamFxParam.getKey(), (String) meicamFxParam.getValue());
                }
            }
        }
    }

    public void addTimelineFxTag(String str) {
        if (this.timelineFxTagSet == null) {
            this.timelineFxTagSet = new HashSet();
        }
        this.timelineFxTagSet.add(str);
    }

    void bindToTimeline() {
        NvsVideoFx nvsVideoFx = (NvsVideoFx) getObject();
        if (nvsVideoFx != null) {
            long j = this.outPointInClip;
            if (j - this.inPointInClip > 0) {
                nvsVideoFx.changeOutPoint(j);
                nvsVideoFx.changeInPoint(this.inPointInClip);
            }
            setValue(nvsVideoFx, this.mMeicamFxParam);
            nvsVideoFx.setFilterIntensity(getIntensity());
            MeicamMaskInfo meicamMaskInfo = getMeicamMaskInfo();
            if (meicamMaskInfo != null) {
                nvsVideoFx.setBooleanVal(NvsConstants.KEY_MASK_KEEP_RGB, true);
                nvsVideoFx.setBooleanVal(NvsConstants.KEY_MASK_INVERSE_REGION, meicamMaskInfo.isRevert());
                nvsVideoFx.setFloatVal(NvsConstants.KEY_MASK_FEATHER_WIDTH, meicamMaskInfo.getFeatherWidth());
                setObjectVal("Region Info", meicamMaskInfo.getMaskRegionInfo());
            }
        }
    }

    NvsArbitraryData getArbDataValFromNvs(String str) {
        NvsVideoFx nvsVideoFx = (NvsVideoFx) getObject();
        if (nvsVideoFx != null) {
            return nvsVideoFx.getArbDataVal(str);
        }
        return null;
    }

    public String getDesc() {
        return this.desc;
    }

    public float getFloatVal(String str) {
        MeicamFxParam<?> meicamFxParam = this.mMeicamFxParam.get(str);
        if (meicamFxParam != null && "float".equals(meicamFxParam.getType())) {
            Object value = meicamFxParam.getValue();
            if (value instanceof Float) {
                return ((Float) value).floatValue();
            }
            if (value instanceof Double) {
                return (float) ((Double) value).doubleValue();
            }
        }
        return -10000.0f;
    }

    public int getIndex() {
        return this.index;
    }

    public float getIntensity() {
        return this.intensity;
    }

    public MeicamMaskInfo getMeicamMaskInfo() {
        return this.meicamMaskInfo;
    }

    public String getSubType() {
        return this.subType;
    }

    public String getType() {
        return this.type;
    }

    void loadData() {
        NvsColor colorVal;
        NvsVideoFx nvsVideoFx = (NvsVideoFx) getObject();
        if (nvsVideoFx != null) {
            this.index = nvsVideoFx.getIndex();
            this.intensity = nvsVideoFx.getFilterIntensity();
            this.isRegional = nvsVideoFx.getRegional();
            String builtinVideoFxName = nvsVideoFx.getBuiltinVideoFxName();
            if (TextUtils.isEmpty(builtinVideoFxName)) {
                this.desc = nvsVideoFx.getVideoFxPackageId();
            } else {
                List<String[]> fxParams = NvsConstants.INSTANCE.getFxParams(builtinVideoFxName);
                if (!fxParams.isEmpty()) {
                    for (String[] strArr : fxParams) {
                        String str = strArr[0];
                        String str2 = strArr[1];
                        if ("float".equals(str)) {
                            setFloatVal(str2, (float) nvsVideoFx.getFloatVal(str2));
                        } else if ("boolean".equals(str)) {
                            setBooleanVal(str2, nvsVideoFx.getBooleanVal(str2));
                        } else if ("string".equals(str)) {
                            if (NvsConstants.AMPLITUDE.equals(str2)) {
                                setExprVar(str2, nvsVideoFx.getExprVar(str2));
                            } else if (NvsConstants.KEY_BACKGROUND_MODE.equals(str2)) {
                                setMenuVal(str2, nvsVideoFx.getMenuVal(str2));
                            } else {
                                setStringVal(str2, nvsVideoFx.getStringVal(str2));
                            }
                        } else if ("Object".equals(str)) {
                            if ("Region Info".equals(str2)) {
                                MeicamMaskRegionInfo meicamMaskRegionInfo = new MeicamMaskRegionInfo();
                                meicamMaskRegionInfo.setRegionInfo((NvsMaskRegionInfo) getArbDataValFromNvs("Region Info"));
                                setObjectVal("Region Info", meicamMaskRegionInfo);
                            } else if (NvsConstants.KEY_PROPERTY_MASK_REGION_INFO.equals(str2)) {
                                MeicamMaskRegionInfo meicamMaskRegionInfo2 = new MeicamMaskRegionInfo();
                                meicamMaskRegionInfo2.setRegionInfo((NvsMaskRegionInfo) getArbDataValFromNvs(NvsConstants.KEY_PROPERTY_MASK_REGION_INFO));
                                setObjectVal(NvsConstants.KEY_PROPERTY_MASK_REGION_INFO, meicamMaskRegionInfo2);
                            } else if ("Keyer Mode".equals(str2)) {
                                setMenuVal(str2, nvsVideoFx.getMenuVal(str2));
                            } else if ("Key Color".equals(str2) && (colorVal = nvsVideoFx.getColorVal(str2)) != null) {
                                setColor(str2, ColorUtil.nvsColorToHexString(colorVal));
                            }
                        }
                    }
                }
            }
            NvsMaskRegionInfo regionInfo = nvsVideoFx.getRegionInfo();
            if (regionInfo != null) {
                MeicamMaskRegionInfo meicamMaskRegionInfo3 = new MeicamMaskRegionInfo();
                meicamMaskRegionInfo3.setRegionInfo(regionInfo);
                setRegionInfo(meicamMaskRegionInfo3);
            }
        }
    }

    public void recoverFromTimelineData(com.meicam.sdk.NvsObject nvsObject) {
        if (nvsObject instanceof NvsVideoFx) {
            setObject((NvsVideoFx) nvsObject);
            loadData();
        }
    }

    public void setAttachment() {
        setAttachment("subType", getSubType());
    }

    public void setBackground() {
        Float fValueOf = Float.valueOf(0.0f);
        NvsVideoFx nvsVideoFx = (NvsVideoFx) getObject();
        if (nvsVideoFx != null) {
            MeicamFxParam<?> meicamFxParam = this.mMeicamFxParam.get(NvsConstants.KEY_BACKGROUND_MODE);
            if (meicamFxParam != null && meicamFxParam.getValue().equals(NvsConstants.VALUE_COLOR_BACKGROUND_MODE)) {
                nvsVideoFx.setMenuVal(NvsConstants.KEY_BACKGROUND_MODE, NvsConstants.VALUE_COLOR_BACKGROUND_MODE);
                MeicamFxParam<?> meicamFxParam2 = this.mMeicamFxParam.get(NvsConstants.KEY_BACKGROUND_COLOR);
                if (meicamFxParam2 != null && meicamFxParam2.getValue() != null) {
                    nvsVideoFx.setColorVal(NvsConstants.KEY_BACKGROUND_COLOR, ColorUtil.colorToNvsColor((String) meicamFxParam2.getValue()));
                }
            } else if (meicamFxParam == null || !meicamFxParam.getValue().equals(NvsConstants.VALUE_IMAGE_BACKGROUND_MODE)) {
                nvsVideoFx.setMenuVal(NvsConstants.KEY_BACKGROUND_MODE, NvsConstants.VALUE_BLUR_BACKGROUND_MODE);
                setFloatValue(NvsConstants.KEY_BACKGROUND_BLUR_RADIUS);
            } else {
                nvsVideoFx.setMenuVal(NvsConstants.KEY_BACKGROUND_MODE, NvsConstants.VALUE_IMAGE_BACKGROUND_MODE);
                setStringValue(NvsConstants.KEY_BACKGROUND_IMAGE_PATH);
            }
            setFloatValue("Scale X");
            setFloatValue("Scale Y");
            setFloatValue("Trans X");
            setFloatValue("Trans Y");
            setFloatValue("Rotation");
            if (this.mMeicamFxParam.get(NvsConstants.POST_PACKAGE_ID) == null && this.mMeicamFxParam.get(NvsConstants.PACKAGE_ID) == null) {
                MeicamFxParam<?> meicamFxParam3 = new MeicamFxParam<>("String", NvsConstants.POST_PACKAGE_ID, "");
                MeicamFxParam<?> meicamFxParam4 = new MeicamFxParam<>("boolean", NvsConstants.IS_POST_STORY_BOARD_3D, Boolean.FALSE);
                MeicamFxParam<?> meicamFxParam5 = new MeicamFxParam<>("float", NvsConstants.PACKAGE_EFFECT_IN, fValueOf);
                MeicamFxParam<?> meicamFxParam6 = new MeicamFxParam<>("float", NvsConstants.PACKAGE_EFFECT_OUT, fValueOf);
                MeicamFxParam<?> meicamFxParam7 = new MeicamFxParam<>("String", NvsConstants.PACKAGE_ID, "");
                this.mMeicamFxParam.put(NvsConstants.POST_PACKAGE_ID, meicamFxParam3);
                this.mMeicamFxParam.put(NvsConstants.IS_POST_STORY_BOARD_3D, meicamFxParam4);
                this.mMeicamFxParam.put(NvsConstants.PACKAGE_EFFECT_IN, meicamFxParam5);
                this.mMeicamFxParam.put(NvsConstants.PACKAGE_EFFECT_OUT, meicamFxParam6);
                this.mMeicamFxParam.put(NvsConstants.PACKAGE_ID, meicamFxParam7);
            }
            setStringValue(NvsConstants.POST_PACKAGE_ID);
            setStringValue(NvsConstants.PACKAGE_ID);
            setBooleanValue(NvsConstants.IS_POST_STORY_BOARD_3D);
            setFloatValue(NvsConstants.PACKAGE_EFFECT_IN);
            setFloatValue(NvsConstants.PACKAGE_EFFECT_OUT);
        }
    }

    public void setBooleanVal(String str, boolean z) {
        NvsVideoFx nvsVideoFx = (NvsVideoFx) getObject();
        if (nvsVideoFx != null) {
            nvsVideoFx.setBooleanVal(str, z);
        }
        MeicamFxParam<?> meicamFxParam = new MeicamFxParam<>("boolean", str, Boolean.valueOf(z));
        this.mMeicamFxParam.put(meicamFxParam.getKey(), meicamFxParam);
    }

    public void setColor(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        setNvsColor(str, ColorUtil.colorToNvsColor(str2));
        MeicamFxParam<?> meicamFxParam = new MeicamFxParam<>("color", str, str2);
        this.mMeicamFxParam.put(meicamFxParam.getKey(), meicamFxParam);
    }

    public void setDefaultBackground() {
        setMenuVal(NvsConstants.KEY_BACKGROUND_MODE, NvsConstants.VALUE_COLOR_BACKGROUND_MODE);
        setColor(NvsConstants.KEY_BACKGROUND_COLOR, NvsConstants.BACKGROUND_DEFAULT_COLOR);
        setFloatVal("Scale X", 1.0f);
        setFloatVal("Scale Y", 1.0f);
        setFloatVal("Trans X", 0.0f);
        setFloatVal("Trans Y", 0.0f);
        setFloatVal("Rotation", 0.0f);
        setFloatVal(NvsConstants.KEY_BACKGROUND_BLUR_RADIUS, -1.0f);
        setStringVal(NvsConstants.KEY_BACKGROUND_IMAGE_PATH, "");
        setStringVal(NvsConstants.POST_PACKAGE_ID, "");
        setStringVal(NvsConstants.PACKAGE_ID, "");
        setBooleanVal(NvsConstants.IS_POST_STORY_BOARD_3D, false);
        setFloatVal(NvsConstants.PACKAGE_EFFECT_IN, 0.0f);
        setFloatVal(NvsConstants.PACKAGE_EFFECT_OUT, 0.0f);
    }

    public void setExprVar(String str, double d) {
        NvsVideoFx nvsVideoFx = (NvsVideoFx) getObject();
        if (nvsVideoFx != null) {
            nvsVideoFx.setExprVar(str, d);
        }
        MeicamFxParam<?> meicamFxParam = new MeicamFxParam<>("string", str, String.valueOf(d));
        this.mMeicamFxParam.put(meicamFxParam.getKey(), meicamFxParam);
    }

    public void setFloatVal(String str, float f) {
        if (Float.isNaN(f) || Float.isInfinite(f)) {
            return;
        }
        NvsVideoFx nvsVideoFx = (NvsVideoFx) getObject();
        if (nvsVideoFx != null) {
            nvsVideoFx.setFloatVal(str, f);
        }
        MeicamFxParam<?> meicamFxParam = new MeicamFxParam<>("float", str, Float.valueOf(f));
        this.mMeicamFxParam.put(meicamFxParam.getKey(), meicamFxParam);
    }

    public void setInPoint(long j) {
        this.inPoint = j;
    }

    void setIndex(int i) {
        this.index = i;
    }

    public void setIntVal(String str, int i) {
        if (Float.isNaN(i)) {
            i = 0;
        }
        NvsVideoFx nvsVideoFx = (NvsVideoFx) getObject();
        if (nvsVideoFx != null) {
            nvsVideoFx.setIntVal(str, i);
        }
        MeicamFxParam<?> meicamFxParam = new MeicamFxParam<>("int", str, Integer.valueOf(i));
        this.mMeicamFxParam.put(meicamFxParam.getKey(), meicamFxParam);
    }

    public void setMenuVal(String str, String str2) {
        NvsVideoFx nvsVideoFx = (NvsVideoFx) getObject();
        if (nvsVideoFx != null) {
            nvsVideoFx.setMenuVal(str, str2);
        }
        MeicamFxParam<?> meicamFxParam = new MeicamFxParam<>(MenuListFragment.MENU, str, str2);
        this.mMeicamFxParam.put(meicamFxParam.getKey(), meicamFxParam);
    }

    public void setObjectVal(String str, Object obj) {
        NvsVideoFx nvsVideoFx = (NvsVideoFx) getObject();
        if (nvsVideoFx == null) {
            return;
        }
        if (obj == null) {
            nvsVideoFx.setArbDataVal(str, (NvsArbitraryData) null);
            this.mMeicamFxParam.remove(str);
        } else if (obj instanceof MeicamMaskRegionInfo) {
            nvsVideoFx.setArbDataVal(str, ((MeicamMaskRegionInfo) obj).getMaskRegionInfo());
            MeicamFxParam<?> meicamFxParam = new MeicamFxParam<>("Object", str, obj);
            this.mMeicamFxParam.put(meicamFxParam.getKey(), meicamFxParam);
        }
    }

    public void setOutPoint(long j) {
        this.outPoint = j;
    }

    public void setRegionInfo(MeicamMaskRegionInfo meicamMaskRegionInfo) {
        NvsVideoFx nvsVideoFx;
        if (meicamMaskRegionInfo == null || (nvsVideoFx = (NvsVideoFx) getObject()) == null) {
            return;
        }
        nvsVideoFx.setRegionInfo(meicamMaskRegionInfo.getMaskRegionInfo());
        this.regionInfo = meicamMaskRegionInfo;
    }

    public void setStringVal(String str, String str2) {
        NvsVideoFx nvsVideoFx = (NvsVideoFx) getObject();
        if (nvsVideoFx != null) {
            nvsVideoFx.setStringVal(str, str2);
        }
        MeicamFxParam<?> meicamFxParam = new MeicamFxParam<>("string", str, str2);
        this.mMeicamFxParam.put(meicamFxParam.getKey(), meicamFxParam);
    }

    public void setSubType(String str) {
        this.subType = str;
    }
}
