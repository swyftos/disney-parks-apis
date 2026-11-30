package com.disney.wdpro.mstemplate.bean;

import android.text.TextUtils;
import com.disney.wdpro.mstemplate.adapter.TimelineDataParserAdapter;
import com.disney.wdpro.mstemplate.common.NvsConstants;
import com.meicam.sdk.NvsTimeline;
import com.meicam.sdk.NvsTimelineVideoFx;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MeicamTimelineFilterAdjustClip extends ClipInfo<NvsTimeline> implements Serializable, TimelineDataParserAdapter {
    protected Map<String, MeicamTimelineVideoFxClip> filterAndAdjustClipInfos;
    private final String indicate;
    private String text;

    MeicamTimelineFilterAdjustClip(NvsTimeline nvsTimeline, String str, long j, long j2) {
        super(nvsTimeline, str);
        this.filterAndAdjustClipInfos = new HashMap();
        this.outPoint = j2 + j;
        this.inPoint = j;
        this.indicate = "regulate-" + UUID.randomUUID();
    }

    private NvsTimelineVideoFx addNvsTimelineVideoFx(String str, long j, long j2, String str2) {
        NvsTimelineVideoFx nvsTimelineVideoFxAddBuiltinTimelineVideoFx = NvsConstants.TYPE_BUILD_IN.equals(str) ? ((NvsTimeline) getObject()).addBuiltinTimelineVideoFx(j, j2, str2) : ((NvsTimeline) getObject()).addPackagedTimelineVideoFx(j, j2, str2);
        if (nvsTimelineVideoFxAddBuiltinTimelineVideoFx != null) {
            nvsTimelineVideoFxAddBuiltinTimelineVideoFx.setZValue(getTrackIndex());
        }
        return nvsTimelineVideoFxAddBuiltinTimelineVideoFx;
    }

    private MeicamTimelineVideoFxClip buildMeicamTimelineFx(NvsTimelineVideoFx nvsTimelineVideoFx, String str, String str2) {
        long j = this.inPoint;
        MeicamTimelineVideoFxClip meicamTimelineVideoFxClip = new MeicamTimelineVideoFxClip(nvsTimelineVideoFx, str, j, this.outPoint - j, str2);
        meicamTimelineVideoFxClip.setIntensity(1.0f);
        meicamTimelineVideoFxClip.setTrackIndex(getTrackIndex());
        meicamTimelineVideoFxClip.setIndex(getIndex());
        return meicamTimelineVideoFxClip;
    }

    public MeicamTimelineVideoFxClip addAdjustTimelineFx(MeicamTimelineVideoFxClip meicamTimelineVideoFxClip, String str) {
        NvsTimelineVideoFx nvsTimelineVideoFxAddNvsTimelineVideoFx;
        if (meicamTimelineVideoFxClip == null || (nvsTimelineVideoFxAddNvsTimelineVideoFx = addNvsTimelineVideoFx(meicamTimelineVideoFxClip.getClipType(), meicamTimelineVideoFxClip.getInPoint(), meicamTimelineVideoFxClip.getOutPoint() - meicamTimelineVideoFxClip.getInPoint(), meicamTimelineVideoFxClip.getDesc())) == null) {
            return null;
        }
        MeicamTimelineVideoFxClip meicamTimelineVideoFxClip2 = new MeicamTimelineVideoFxClip(nvsTimelineVideoFxAddNvsTimelineVideoFx, meicamTimelineVideoFxClip.getClipType(), meicamTimelineVideoFxClip.getInPoint(), meicamTimelineVideoFxClip.getOutPoint() - meicamTimelineVideoFxClip.getInPoint(), meicamTimelineVideoFxClip.getDesc());
        meicamTimelineVideoFxClip2.copyData(meicamTimelineVideoFxClip);
        this.filterAndAdjustClipInfos.put("timelineAdjust".equals(str) ? meicamTimelineVideoFxClip.getDesc() : "timelineFilter", meicamTimelineVideoFxClip2);
        return meicamTimelineVideoFxClip2;
    }

    void addAdjustTimelineFx(NvsTimelineVideoFx nvsTimelineVideoFx, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        boolean zEquals = "timelineAdjust".equals(str2);
        Map<String, MeicamTimelineVideoFxClip> map = this.filterAndAdjustClipInfos;
        if ((zEquals ? map.get(str3) : map.get(str2)) == null && !TextUtils.isEmpty(str)) {
            nvsTimelineVideoFx.setBooleanVal(NvsConstants.KEY_VIDEO_MODE, true);
            MeicamTimelineVideoFxClip meicamTimelineVideoFxClipBuildMeicamTimelineFx = buildMeicamTimelineFx(nvsTimelineVideoFx, str, str3);
            if (zEquals) {
                meicamTimelineVideoFxClipBuildMeicamTimelineFx.setIndicate(this.indicate);
            }
            meicamTimelineVideoFxClipBuildMeicamTimelineFx.setSubType(zEquals ? "timelineAdjust" : "timelineFilter");
            Map<String, MeicamTimelineVideoFxClip> map2 = this.filterAndAdjustClipInfos;
            if (zEquals) {
                str2 = str3;
            }
            map2.put(str2, meicamTimelineVideoFxClipBuildMeicamTimelineFx);
            meicamTimelineVideoFxClipBuildMeicamTimelineFx.recoverFromTimelineData(nvsTimelineVideoFx);
        }
    }

    Map getFilterAndAdjustClipInfos() {
        return this.filterAndAdjustClipInfos;
    }

    public String getText() {
        return this.text;
    }

    public boolean removeFilterAndAdjustClipFx() {
        Iterator<Map.Entry<String, MeicamTimelineVideoFxClip>> it = this.filterAndAdjustClipInfos.entrySet().iterator();
        while (it.hasNext()) {
            NvsTimelineVideoFx nvsTimelineVideoFx = (NvsTimelineVideoFx) it.next().getValue().getObject();
            if (nvsTimelineVideoFx != null) {
                ((NvsTimeline) getObject()).removeTimelineVideoFx(nvsTimelineVideoFx);
            }
        }
        return true;
    }

    public void setDisplayText(String str) {
        this.text = str;
    }

    @Override // com.disney.wdpro.mstemplate.bean.ClipInfo
    public void setZValue(float f) {
        super.setZValue(f);
        if (this.filterAndAdjustClipInfos.isEmpty()) {
            return;
        }
        Iterator<Map.Entry<String, MeicamTimelineVideoFxClip>> it = this.filterAndAdjustClipInfos.entrySet().iterator();
        while (it.hasNext()) {
            MeicamTimelineVideoFxClip value = it.next().getValue();
            if (value != null) {
                value.setZValue(f);
            }
        }
    }
}
