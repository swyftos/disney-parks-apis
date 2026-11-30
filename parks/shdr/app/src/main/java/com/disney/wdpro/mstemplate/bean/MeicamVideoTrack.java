package com.disney.wdpro.mstemplate.bean;

import com.disney.wdpro.mstemplate.adapter.TimelineDataParserAdapter;
import com.disney.wdpro.mstemplate.common.NvsConstants;
import com.disney.wdpro.mstemplate.utils.ExtendedKt;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.meicam.sdk.NvsTimeline;
import com.meicam.sdk.NvsVideoClip;
import com.meicam.sdk.NvsVideoTrack;
import com.meicam.sdk.NvsVideoTransition;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MeicamVideoTrack extends TrackInfo<NvsVideoTrack> implements Serializable, TimelineDataParserAdapter {
    private boolean mIsMute;
    private List<MeicamTransition> mTransitionInfoList;
    private List<MeicamVideoClip> mVideoClipList;

    MeicamVideoTrack(NvsVideoTrack nvsVideoTrack, int i) {
        super(nvsVideoTrack, "videoTrack", i);
        this.mTransitionInfoList = new ArrayList();
        this.mVideoClipList = new ArrayList();
        this.mIsMute = false;
    }

    private void addTransition(MeicamTransition meicamTransition, boolean z) {
        if (z) {
            for (MeicamTransition meicamTransition2 : this.mTransitionInfoList) {
                if (meicamTransition2.getIndex() == meicamTransition.getIndex()) {
                    this.mTransitionInfoList.remove(meicamTransition2);
                    break;
                }
            }
        }
        this.mTransitionInfoList.add(meicamTransition);
    }

    private boolean addVideoClip(MeicamVideoClip meicamVideoClip, int i) {
        if (i > this.mVideoClipList.size() || i < 0) {
            return false;
        }
        meicamVideoClip.setIndex(i);
        meicamVideoClip.setTrackIndex(getIndex());
        this.mVideoClipList.add(i, meicamVideoClip);
        while (true) {
            i++;
            if (i >= this.mVideoClipList.size()) {
                return true;
            }
            MeicamVideoClip meicamVideoClip2 = this.mVideoClipList.get(i);
            if (meicamVideoClip2.getObject() != null) {
                meicamVideoClip2.setIndex(((NvsVideoClip) meicamVideoClip2.getObject()).getIndex());
                meicamVideoClip2.updateInAndOutPoint();
                if (meicamVideoClip.getInPoint() < meicamVideoClip2.getInPoint() || meicamVideoClip.getOutPoint() < meicamVideoClip2.getOutPoint()) {
                }
            }
            this.mVideoClipList.remove(i);
            i--;
        }
    }

    private NvsVideoTransition buildNvsTransition(int i, String str, String str2) {
        NvsVideoTrack nvsVideoTrack = (NvsVideoTrack) getObject();
        if (nvsVideoTrack != null) {
            if (NvsConstants.TYPE_BUILD_IN.equals(str)) {
                nvsVideoTrack.setPackagedTransition(i, "");
                return nvsVideoTrack.setBuiltinTransition(i, str2);
            }
            if ("package".equals(str)) {
                nvsVideoTrack.setBuiltinTransition(i, "");
                return nvsVideoTrack.setPackagedTransition(i, str2);
            }
        }
        return null;
    }

    private MeicamTransition buildTransition(NvsVideoTransition nvsVideoTransition, int i, String str, String str2) {
        if (nvsVideoTransition == null) {
            return null;
        }
        MeicamTransition meicamTransition = new MeicamTransition(nvsVideoTransition, i, str, str2);
        meicamTransition.setObject(nvsVideoTransition);
        meicamTransition.setDuration(meicamTransition.getDuration());
        meicamTransition.setTrackIndex(getIndex());
        addTransition(meicamTransition, true);
        return meicamTransition;
    }

    private void checkTransition() {
        NvsVideoTrack nvsVideoTrack = (NvsVideoTrack) getObject();
        if (nvsVideoTrack != null) {
            for (int i = 0; i < getClipCount(); i++) {
                MeicamTransition transition = getTransition(i);
                if (transition != null) {
                    NvsVideoTransition nvsVideoTransitionBuildNvsTransition = buildNvsTransition(i, transition.getType(), transition.getDesc());
                    if (nvsVideoTransitionBuildNvsTransition != null) {
                        transition.setObject(nvsVideoTransitionBuildNvsTransition);
                        transition.setDuration(transition.getDuration());
                    } else {
                        removeTransition(i);
                    }
                } else {
                    nvsVideoTrack.setBuiltinTransition(i, "");
                }
            }
        }
    }

    private MeicamVideoClip createVideoClip(NvsVideoClip nvsVideoClip) {
        String str;
        if ("assets:/black.png".equals(nvsVideoClip.getFilePath()) || "assets:/9d388abb-ab09-4b9f-953e-daba77e9037a.png".equals(nvsVideoClip.getFilePath())) {
            str = "holder";
        } else {
            str = nvsVideoClip.getVideoType() == 1 ? "image" : "video";
        }
        MeicamVideoClip meicamVideoClip = new MeicamVideoClip(nvsVideoClip, str);
        meicamVideoClip.outPoint = nvsVideoClip.getOutPoint();
        if ("image".equals(meicamVideoClip.getVideoType())) {
            meicamVideoClip.setOrgDuration(Long.MAX_VALUE);
        }
        return meicamVideoClip;
    }

    private MeicamVideoClip doCommonOperation(NvsVideoClip nvsVideoClip, MeicamVideoClip meicamVideoClip, boolean z, boolean z2) {
        meicamVideoClip.setObject(nvsVideoClip);
        if (!addVideoClip(meicamVideoClip, nvsVideoClip.getIndex())) {
            NvsVideoTrack nvsVideoTrack = (NvsVideoTrack) getObject();
            if (nvsVideoTrack == null) {
                return null;
            }
            nvsVideoTrack.removeClip(nvsVideoClip.getIndex(), true);
            return null;
        }
        if (z && meicamVideoClip.getTrackIndex() == 0) {
            meicamVideoClip.setDefaultBackground();
        }
        if (!z2) {
            checkTransition();
            return meicamVideoClip;
        }
        if (nvsVideoClip.getIndex() > 0) {
            MeicamTransition transition = getTransition(nvsVideoClip.getIndex() - 1);
            if (transition != null) {
                NvsVideoTransition nvsVideoTransitionBuildNvsTransition = buildNvsTransition(transition.getIndex(), transition.getType(), transition.getDesc());
                if (nvsVideoTransitionBuildNvsTransition != null) {
                    transition.setObject(nvsVideoTransitionBuildNvsTransition);
                } else {
                    removeTransition(nvsVideoClip.getIndex() - 1);
                }
            } else {
                ((NvsVideoTrack) getObject()).setBuiltinTransition(nvsVideoClip.getIndex() - 1, "");
            }
        }
        ((NvsVideoTrack) getObject()).setBuiltinTransition(nvsVideoClip.getIndex(), "");
        moveTransition(nvsVideoClip.getIndex(), 1);
        return meicamVideoClip;
    }

    private void moveTransition(int i, int i2) {
        if (((NvsVideoTrack) getObject()) != null) {
            int clipCount = "holder".equals(getVideoClip(getClipCount() + (-1)).getVideoType()) ? getClipCount() - 2 : getClipCount() - 1;
            int i3 = 0;
            while (i3 < this.mTransitionInfoList.size()) {
                MeicamTransition meicamTransition = this.mTransitionInfoList.get(i3);
                if (meicamTransition.getIndex() >= i) {
                    buildNvsTransition(meicamTransition.getIndex(), meicamTransition.getType(), "");
                    meicamTransition.setIndex(meicamTransition.getIndex() + i2);
                    if (meicamTransition.getIndex() >= clipCount) {
                        this.mTransitionInfoList.remove(i3);
                        i3--;
                    }
                }
                i3++;
            }
            for (MeicamTransition meicamTransition2 : this.mTransitionInfoList) {
                if (meicamTransition2.getIndex() >= i) {
                    meicamTransition2.setObject(buildNvsTransition(meicamTransition2.getIndex(), meicamTransition2.getType(), meicamTransition2.getDesc()));
                    meicamTransition2.setDuration(meicamTransition2.getDuration());
                }
            }
        }
    }

    private void setClipMute(boolean z) {
        Iterator<MeicamVideoClip> it = this.mVideoClipList.iterator();
        while (it.hasNext()) {
            it.next().setVolume(z ? 0.0f : 1.0f);
        }
    }

    private void updateAllInAndOutPoint() {
        if (this.mVideoClipList.isEmpty()) {
            return;
        }
        Iterator<MeicamVideoClip> it = this.mVideoClipList.iterator();
        while (it.hasNext()) {
            it.next().updateInAndOutPoint();
        }
    }

    public MeicamVideoClip addTimelineClip(MeicamTimeline meicamTimeline, long j, long j2) {
        NvsVideoClip nvsVideoClipAppendTimelineClip;
        NvsVideoTrack nvsVideoTrack = (NvsVideoTrack) getObject();
        if (nvsVideoTrack == null || (nvsVideoClipAppendTimelineClip = nvsVideoTrack.appendTimelineClip((NvsTimeline) meicamTimeline.getObject(), j, j2)) == null) {
            return null;
        }
        return doCommonOperation(nvsVideoClipAppendTimelineClip, createVideoClip(nvsVideoClipAppendTimelineClip), false, false);
    }

    public MeicamVideoClip addVideoClip(MeicamVideoClip meicamVideoClip, long j, long j2, long j3) {
        NvsVideoTrack nvsVideoTrack = (NvsVideoTrack) getObject();
        if (nvsVideoTrack == null || meicamVideoClip == null) {
            return null;
        }
        NvsVideoClip nvsVideoClipAddClip = nvsVideoTrack.addClip(meicamVideoClip.getVideoReverse() ? meicamVideoClip.getReverseFilePath() : meicamVideoClip.getFilePath(), j, j2, j3);
        if (nvsVideoClipAddClip == null) {
            return null;
        }
        meicamVideoClip.inPoint = nvsVideoClipAddClip.getInPoint();
        meicamVideoClip.outPoint = nvsVideoClipAddClip.getOutPoint();
        meicamVideoClip.trimIn = nvsVideoClipAddClip.getTrimIn();
        meicamVideoClip.trimOut = nvsVideoClipAddClip.getTrimOut();
        doCommonOperation(nvsVideoClipAddClip, meicamVideoClip, false, true);
        meicamVideoClip.bindToTimeline();
        if (meicamVideoClip.getSpeed() > TangramUtils.DEFAULT_ZERO_MARGIN && meicamVideoClip.getSpeed() != 1.0d) {
            updateAllInAndOutPoint();
        }
        return meicamVideoClip;
    }

    public MeicamVideoClip addVideoClip(String str, int i, long j, long j2) {
        NvsVideoClip nvsVideoClipInsertClip;
        NvsVideoTrack nvsVideoTrack = (NvsVideoTrack) getObject();
        if (nvsVideoTrack == null || (nvsVideoClipInsertClip = nvsVideoTrack.insertClip(str, j, j2, i)) == null) {
            return null;
        }
        return doCommonOperation(nvsVideoClipInsertClip, createVideoClip(nvsVideoClipInsertClip), true, true);
    }

    public MeicamVideoClip addVideoClip(String str, long j, long j2, long j3) {
        NvsVideoClip nvsVideoClipAddClip;
        NvsVideoTrack nvsVideoTrack = (NvsVideoTrack) getObject();
        if (nvsVideoTrack == null || (nvsVideoClipAddClip = nvsVideoTrack.addClip(str, j, j2, j3)) == null) {
            return null;
        }
        return doCommonOperation(nvsVideoClipAddClip, createVideoClip(nvsVideoClipAddClip), true, false);
    }

    public MeicamTransition buildTransition(MeicamTransition meicamTransition, int i) {
        NvsVideoTransition nvsVideoTransitionBuildNvsTransition;
        if (meicamTransition == null || (nvsVideoTransitionBuildNvsTransition = buildNvsTransition(i, meicamTransition.getType(), meicamTransition.getDesc())) == null) {
            return null;
        }
        meicamTransition.setObject(nvsVideoTransitionBuildNvsTransition);
        meicamTransition.bindToTimeline();
        meicamTransition.setDuration(meicamTransition.getDuration());
        addTransition(meicamTransition, true);
        return meicamTransition;
    }

    public MeicamVideoClip getClipByTimelinePosition(long j) {
        for (MeicamVideoClip meicamVideoClip : this.mVideoClipList) {
            if (j >= meicamVideoClip.getInPoint() && j < meicamVideoClip.getOutPoint()) {
                return meicamVideoClip;
            }
        }
        return null;
    }

    public int getClipCount() {
        return this.mVideoClipList.size();
    }

    public MeicamTransition getTransition(int i) {
        if (i < 0) {
            return null;
        }
        for (MeicamTransition meicamTransition : this.mTransitionInfoList) {
            if (i == meicamTransition.getIndex()) {
                return meicamTransition;
            }
        }
        return null;
    }

    List getTransitionInfoList() {
        return this.mTransitionInfoList;
    }

    public MeicamVideoClip getVideoClip(int i) {
        if (ExtendedKt.isIndexAvailable(this.mVideoClipList, i)) {
            return this.mVideoClipList.get(i);
        }
        return null;
    }

    List getVideoClipList() {
        return this.mVideoClipList;
    }

    public boolean isMute() {
        return this.mIsMute;
    }

    void loadData() {
        NvsVideoTrack nvsVideoTrack = (NvsVideoTrack) getObject();
        if (nvsVideoTrack != null) {
            this.mIsMute = nvsVideoTrack.getVolumeGain().leftVolume == 0.0f;
            setVolume(nvsVideoTrack.getVolumeGain().leftVolume);
            int clipCount = nvsVideoTrack.getClipCount();
            for (int i = 0; i < clipCount; i++) {
                NvsVideoClip clipByIndex = nvsVideoTrack.getClipByIndex(i);
                MeicamVideoClip meicamVideoClipCreateVideoClip = createVideoClip(clipByIndex);
                meicamVideoClipCreateVideoClip.recoverFromTimelineData(clipByIndex);
                addVideoClip(meicamVideoClipCreateVideoClip, clipByIndex.getIndex());
                NvsVideoTransition transitionBySourceClipIndex = nvsVideoTrack.getTransitionBySourceClipIndex(i);
                if (transitionBySourceClipIndex != null) {
                    boolean z = transitionBySourceClipIndex.getVideoTransitionType() == 0;
                    MeicamTransition meicamTransitionBuildTransition = buildTransition(transitionBySourceClipIndex, i, z ? NvsConstants.TYPE_BUILD_IN : "package", z ? transitionBySourceClipIndex.getBuiltinVideoTransitionName() : transitionBySourceClipIndex.getVideoTransitionPackageId());
                    if (meicamTransitionBuildTransition != null) {
                        meicamTransitionBuildTransition.recoverFromTimelineData(transitionBySourceClipIndex);
                    }
                }
            }
        }
    }

    public void recoverFromTimelineData(com.meicam.sdk.NvsObject nvsObject) {
        if (nvsObject instanceof NvsVideoTrack) {
            setObject((NvsVideoTrack) nvsObject);
            loadData();
        }
    }

    public MeicamTransition removeTransition(int i) {
        NvsVideoTrack nvsVideoTrack = (NvsVideoTrack) getObject();
        if (nvsVideoTrack == null) {
            return null;
        }
        for (MeicamTransition meicamTransition : this.mTransitionInfoList) {
            if (i == meicamTransition.getIndex()) {
                nvsVideoTrack.setPackagedTransition(i, "");
                nvsVideoTrack.setBuiltinTransition(i, "");
                this.mTransitionInfoList.remove(meicamTransition);
                return meicamTransition;
            }
        }
        return null;
    }

    public boolean setIsMute(boolean z) {
        NvsVideoTrack nvsVideoTrack = (NvsVideoTrack) getObject();
        if (nvsVideoTrack == null) {
            return false;
        }
        if (z) {
            nvsVideoTrack.setVolumeGain(0.0f, 0.0f);
        } else {
            nvsVideoTrack.setVolumeGain(1.0f, 1.0f);
        }
        this.mIsMute = z;
        return true;
    }

    public boolean setIsMute(boolean z, boolean z2) {
        boolean isMute = setIsMute(z);
        if (isMute && z2) {
            setClipMute(z);
        }
        return isMute;
    }
}
