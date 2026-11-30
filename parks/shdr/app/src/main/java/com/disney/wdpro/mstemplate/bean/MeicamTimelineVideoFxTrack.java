package com.disney.wdpro.mstemplate.bean;

import android.text.TextUtils;
import com.disney.wdpro.mstemplate.adapter.TimelineDataParserAdapter;
import com.disney.wdpro.mstemplate.common.NvsConstants;
import com.disney.wdpro.mstemplate.manager.AppConfigManager;
import com.disney.wdpro.mstemplate.utils.ExtendedKt;
import com.meicam.sdk.NvsTimeline;
import com.meicam.sdk.NvsTimelineVideoFx;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MeicamTimelineVideoFxTrack extends TrackInfo<NvsTimeline> implements Serializable, TimelineDataParserAdapter {
    protected List<MeicamTimelineVideoFxClip> clipInfos;
    protected List<MeicamTimelineFilterAdjustClip> filterAndAdjustClips;

    public MeicamTimelineVideoFxTrack(NvsTimeline nvsTimeline, int i, String str) {
        super(nvsTimeline, str, i);
        this.clipInfos = new ArrayList();
        this.filterAndAdjustClips = new ArrayList();
    }

    private void addEffectToCollection(MeicamTimelineFilterAdjustClip meicamTimelineFilterAdjustClip) {
        if (this.filterAndAdjustClips == null) {
            this.filterAndAdjustClips = new ArrayList();
        }
        this.filterAndAdjustClips.add(meicamTimelineFilterAdjustClip);
        if (!this.filterAndAdjustClips.isEmpty()) {
            float f = getzValue();
            Iterator<MeicamTimelineFilterAdjustClip> it = this.filterAndAdjustClips.iterator();
            while (it.hasNext()) {
                it.next().setZValue(f);
            }
        }
        Collections.sort(this.filterAndAdjustClips);
        for (int i = 0; i < this.filterAndAdjustClips.size(); i++) {
            this.filterAndAdjustClips.get(i).setIndex(i);
        }
    }

    private void addFilterOrAdjustFx(NvsTimelineVideoFx nvsTimelineVideoFx, String str) {
        String str2;
        MeicamTimelineVideoFxTrack meicamTimelineVideoFxTrack;
        long inPoint = nvsTimelineVideoFx.getInPoint();
        MeicamTimelineFilterAdjustClip filterAndAdjustClip = getFilterAndAdjustClip(inPoint);
        if (filterAndAdjustClip == null) {
            str2 = str;
            meicamTimelineVideoFxTrack = this;
            filterAndAdjustClip = addFilterAndAdjustClip(str2, inPoint, nvsTimelineVideoFx.getOutPoint() - inPoint);
        } else {
            str2 = str;
            meicamTimelineVideoFxTrack = this;
        }
        if (filterAndAdjustClip != null) {
            String timelineVideoFxPackageId = nvsTimelineVideoFx.getTimelineVideoFxPackageId();
            boolean zEquals = "timelineAdjust".equals(str2);
            if (zEquals) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < meicamTimelineVideoFxTrack.filterAndAdjustClips.size(); i++) {
                    MeicamTimelineFilterAdjustClip meicamTimelineFilterAdjustClip = meicamTimelineVideoFxTrack.filterAndAdjustClips.get(i);
                    if ("timelineAdjust".equals(meicamTimelineFilterAdjustClip.getType())) {
                        arrayList.add(meicamTimelineFilterAdjustClip);
                    }
                }
                int i2 = 1;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (((MeicamTimelineFilterAdjustClip) arrayList.get(i3)).getInPoint() == filterAndAdjustClip.getInPoint()) {
                        i2 = i3 + 1;
                    }
                }
                if (AppConfigManager.INSTANCE.isZh()) {
                    filterAndAdjustClip.setDisplayText("调节" + i2);
                } else {
                    filterAndAdjustClip.setDisplayText("Adjust" + i2);
                }
            }
            if (zEquals) {
                timelineVideoFxPackageId = nvsTimelineVideoFx.getBuiltinTimelineVideoFxName();
            }
            filterAndAdjustClip.addAdjustTimelineFx(nvsTimelineVideoFx, zEquals ? NvsConstants.TYPE_BUILD_IN : "package", str2, timelineVideoFxPackageId);
        }
    }

    private NvsTimelineVideoFx addNvsTimelineVideoFx(String str, long j, long j2, String str2) {
        NvsTimelineVideoFx nvsTimelineVideoFxAddBuiltinTimelineVideoFx = NvsConstants.TYPE_BUILD_IN.equals(str) ? ((NvsTimeline) getObject()).addBuiltinTimelineVideoFx(j, j2, str2) : ((NvsTimeline) getObject()).addPackagedTimelineVideoFx(j, j2, str2);
        if (nvsTimelineVideoFxAddBuiltinTimelineVideoFx != null) {
            nvsTimelineVideoFxAddBuiltinTimelineVideoFx.setZValue(getIndex());
        }
        return nvsTimelineVideoFxAddBuiltinTimelineVideoFx;
    }

    public MeicamTimelineFilterAdjustClip addFilterAndAdjustClip(MeicamTimelineFilterAdjustClip meicamTimelineFilterAdjustClip) {
        if (getObject() == null || meicamTimelineFilterAdjustClip == null) {
            return null;
        }
        MeicamTimelineFilterAdjustClip meicamTimelineFilterAdjustClip2 = new MeicamTimelineFilterAdjustClip((NvsTimeline) getObject(), meicamTimelineFilterAdjustClip.getType(), meicamTimelineFilterAdjustClip.getInPoint(), meicamTimelineFilterAdjustClip.getOutPoint() - meicamTimelineFilterAdjustClip.getInPoint());
        meicamTimelineFilterAdjustClip2.setTrackIndex(getIndex());
        meicamTimelineFilterAdjustClip2.setDisplayText(meicamTimelineFilterAdjustClip.getText());
        for (Map.Entry entry : meicamTimelineFilterAdjustClip.getFilterAndAdjustClipInfos().entrySet()) {
            MeicamTimelineVideoFxClip meicamTimelineVideoFxClipAddAdjustTimelineFx = meicamTimelineFilterAdjustClip2.addAdjustTimelineFx((MeicamTimelineVideoFxClip) entry.getValue(), meicamTimelineFilterAdjustClip2.getType());
            MeicamTimelineVideoFxClip meicamTimelineVideoFxClip = (MeicamTimelineVideoFxClip) entry.getValue();
            if (meicamTimelineVideoFxClipAddAdjustTimelineFx != null) {
                meicamTimelineVideoFxClipAddAdjustTimelineFx.copyData(meicamTimelineVideoFxClip);
            }
        }
        addEffectToCollection(meicamTimelineFilterAdjustClip2);
        return meicamTimelineFilterAdjustClip2;
    }

    public MeicamTimelineFilterAdjustClip addFilterAndAdjustClip(String str, long j, long j2) {
        if (getObject() == null) {
            return null;
        }
        MeicamTimelineFilterAdjustClip meicamTimelineFilterAdjustClip = new MeicamTimelineFilterAdjustClip((NvsTimeline) getObject(), str, j, j2);
        meicamTimelineFilterAdjustClip.setTrackIndex(getIndex());
        addEffectToCollection(meicamTimelineFilterAdjustClip);
        return meicamTimelineFilterAdjustClip;
    }

    public MeicamTimelineVideoFxClip addFxClip(MeicamTimelineVideoFxClip meicamTimelineVideoFxClip, long j, long j2, String str) {
        return addFxClip(meicamTimelineVideoFxClip, j, j2, str, false);
    }

    public MeicamTimelineVideoFxClip addFxClip(MeicamTimelineVideoFxClip meicamTimelineVideoFxClip, long j, long j2, String str, boolean z) {
        if (getObject() == null || meicamTimelineVideoFxClip == null) {
            return null;
        }
        MeicamTimelineVideoFxClip meicamTimelineVideoFxClipAddFxClip = addFxClip(meicamTimelineVideoFxClip.getClipType(), j, j2, str);
        if (meicamTimelineVideoFxClipAddFxClip != null) {
            meicamTimelineVideoFxClipAddFxClip.copyData(meicamTimelineVideoFxClip);
            if (z) {
                meicamTimelineVideoFxClipAddFxClip.generateCreateTag();
            }
        }
        return meicamTimelineVideoFxClipAddFxClip;
    }

    public MeicamTimelineVideoFxClip addFxClip(String str, long j, long j2, String str2) {
        if (getObject() == null || TextUtils.isEmpty(str) || j2 <= 0) {
            return null;
        }
        return addMeicamFxClip(addNvsTimelineVideoFx(str, j, j2, str2));
    }

    MeicamTimelineVideoFxClip addMeicamFxClip(NvsTimelineVideoFx nvsTimelineVideoFx) {
        if (nvsTimelineVideoFx == null) {
            return null;
        }
        MeicamTimelineVideoFxClip meicamTimelineVideoFxClip = new MeicamTimelineVideoFxClip(nvsTimelineVideoFx, nvsTimelineVideoFx.getTimelineVideoFxType() == 1 ? "package" : NvsConstants.TYPE_BUILD_IN, nvsTimelineVideoFx.getInPoint(), nvsTimelineVideoFx.getOutPoint() - nvsTimelineVideoFx.getInPoint(), nvsTimelineVideoFx.getTimelineVideoFxType() == 1 ? nvsTimelineVideoFx.getTimelineVideoFxPackageId() : nvsTimelineVideoFx.getBuiltinTimelineVideoFxName());
        meicamTimelineVideoFxClip.setIntensity(1.0f);
        meicamTimelineVideoFxClip.setTrackIndex(getIndex());
        meicamTimelineVideoFxClip.setIndex(this.clipInfos.size());
        meicamTimelineVideoFxClip.setSubType("timelineFx");
        this.clipInfos.add(meicamTimelineVideoFxClip);
        if (!this.clipInfos.isEmpty()) {
            float f = getzValue();
            Iterator<MeicamTimelineVideoFxClip> it = this.clipInfos.iterator();
            while (it.hasNext()) {
                it.next().setZValue(f);
            }
        }
        Collections.sort(this.clipInfos);
        for (int i = 0; i < this.clipInfos.size(); i++) {
            this.clipInfos.get(i).setIndex(i);
        }
        return meicamTimelineVideoFxClip;
    }

    public void clearClip() {
        for (int size = this.clipInfos.size() - 1; size >= 0; size--) {
            removeClip(this.clipInfos.get(size));
        }
        for (int size2 = this.filterAndAdjustClips.size() - 1; size2 >= 0; size2--) {
            removeFilterAndAdjustClip(this.filterAndAdjustClips.get(size2));
        }
    }

    public MeicamTimelineVideoFxClip getClip(int i) {
        if (ExtendedKt.isIndexAvailable(this.clipInfos, i)) {
            return this.clipInfos.get(i);
        }
        return null;
    }

    public int getClipCount() {
        List<MeicamTimelineVideoFxClip> list = this.clipInfos;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public MeicamTimelineFilterAdjustClip getFilterAndAdjustClip(int i) {
        if (ExtendedKt.isIndexAvailable(this.filterAndAdjustClips, i)) {
            return this.filterAndAdjustClips.get(i);
        }
        return null;
    }

    public MeicamTimelineFilterAdjustClip getFilterAndAdjustClip(long j) {
        for (MeicamTimelineFilterAdjustClip meicamTimelineFilterAdjustClip : this.filterAndAdjustClips) {
            if (meicamTimelineFilterAdjustClip.getInPoint() == j) {
                return meicamTimelineFilterAdjustClip;
            }
        }
        return null;
    }

    public int getFilterAndAdjustCount() {
        List<MeicamTimelineFilterAdjustClip> list = this.filterAndAdjustClips;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void recoverFromTimelineData(com.meicam.sdk.NvsObject nvsObject) {
        if (nvsObject instanceof NvsTimelineVideoFx) {
            NvsTimelineVideoFx nvsTimelineVideoFx = (NvsTimelineVideoFx) nvsObject;
            if (!TextUtils.isEmpty(nvsTimelineVideoFx.getTimelineVideoFxPackageId())) {
                MeicamTimelineVideoFxClip meicamTimelineVideoFxClipAddMeicamFxClip = addMeicamFxClip(nvsTimelineVideoFx);
                if (meicamTimelineVideoFxClipAddMeicamFxClip != null) {
                    meicamTimelineVideoFxClipAddMeicamFxClip.recoverFromTimelineData(nvsTimelineVideoFx);
                    return;
                }
                return;
            }
            String builtinTimelineVideoFxName = nvsTimelineVideoFx.getBuiltinTimelineVideoFxName();
            if (builtinTimelineVideoFxName.equals(NvsConstants.MOSAICNAME) || builtinTimelineVideoFxName.equals(NvsConstants.BLURNAME) || NvsConstants.FX_SHARPEN.equals(builtinTimelineVideoFxName) || NvsConstants.FX_VIGNETTE.equals(builtinTimelineVideoFxName) || NvsConstants.ADJUST_TYPE_BASIC_IMAGE_ADJUST.equals(builtinTimelineVideoFxName) || NvsConstants.ADJUST_TINT.equals(builtinTimelineVideoFxName)) {
                addFilterOrAdjustFx(nvsTimelineVideoFx, "timelineAdjust");
                return;
            }
            MeicamTimelineVideoFxClip meicamTimelineVideoFxClipAddMeicamFxClip2 = addMeicamFxClip(nvsTimelineVideoFx);
            if (meicamTimelineVideoFxClipAddMeicamFxClip2 != null) {
                meicamTimelineVideoFxClipAddMeicamFxClip2.recoverFromTimelineData(nvsTimelineVideoFx);
            }
        }
    }

    public boolean removeClip(MeicamTimelineVideoFxClip meicamTimelineVideoFxClip) {
        if (meicamTimelineVideoFxClip == null) {
            return false;
        }
        int index = meicamTimelineVideoFxClip.getIndex();
        if (!ExtendedKt.isIndexAvailable(this.clipInfos, index)) {
            return false;
        }
        MeicamTimelineVideoFxClip meicamTimelineVideoFxClipRemove = this.clipInfos.remove(index);
        if (meicamTimelineVideoFxClipRemove != null) {
            ((NvsTimeline) getObject()).removeTimelineVideoFx((NvsTimelineVideoFx) meicamTimelineVideoFxClipRemove.getObject());
        }
        while (index < this.clipInfos.size()) {
            this.clipInfos.get(index).setIndex(index);
            index++;
        }
        return true;
    }

    public boolean removeFilterAndAdjustClip(MeicamTimelineFilterAdjustClip meicamTimelineFilterAdjustClip) {
        int index = meicamTimelineFilterAdjustClip.getIndex();
        boolean zRemoveFilterAndAdjustClipFx = false;
        if (ExtendedKt.isIndexAvailable(this.filterAndAdjustClips, index)) {
            MeicamTimelineFilterAdjustClip meicamTimelineFilterAdjustClipRemove = this.filterAndAdjustClips.remove(index);
            if (meicamTimelineFilterAdjustClipRemove != null) {
                zRemoveFilterAndAdjustClipFx = meicamTimelineFilterAdjustClipRemove.removeFilterAndAdjustClipFx();
            }
        } else {
            for (int i = 0; i < this.filterAndAdjustClips.size(); i++) {
                this.filterAndAdjustClips.get(i);
            }
        }
        while (index < this.filterAndAdjustClips.size()) {
            this.filterAndAdjustClips.get(index).setIndex(index);
            index++;
        }
        return zRemoveFilterAndAdjustClipFx;
    }
}
