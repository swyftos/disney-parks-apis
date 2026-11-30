package com.disney.wdpro.mstemplate.bean;

import com.disney.wdpro.mstemplate.adapter.TimelineDataParserAdapter;
import com.disney.wdpro.mstemplate.common.NvsConstants;
import com.meicam.sdk.NvsVideoTransition;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MeicamTransition extends NvsObject<NvsVideoTransition> implements Serializable, TimelineDataParserAdapter {
    private String desc;
    private String displayNamezhCN;
    private long duration;
    private int index;
    private int trackIndex;
    private String type;

    MeicamTransition(NvsVideoTransition nvsVideoTransition, int i, String str, String str2) {
        super(nvsVideoTransition);
        this.duration = 1000000L;
        this.index = i;
        this.type = str;
        this.desc = str2;
    }

    void bindToTimeline() {
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return "";
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MeicamTransition) {
            return getIndex() == ((MeicamTransition) obj).getIndex();
        }
        return super.equals(obj);
    }

    public String getDesc() {
        return this.desc;
    }

    public long getDuration() {
        return this.duration;
    }

    public int getIndex() {
        return this.index;
    }

    public String getType() {
        return this.type;
    }

    void loadData() {
        NvsVideoTransition nvsVideoTransition = (NvsVideoTransition) getObject();
        if (nvsVideoTransition != null) {
            if (nvsVideoTransition.getVideoTransitionType() == 0) {
                this.type = NvsConstants.TYPE_BUILD_IN;
                this.desc = nvsVideoTransition.getBuiltinVideoTransitionName();
            } else {
                this.type = "package";
                this.desc = nvsVideoTransition.getVideoTransitionPackageId();
            }
            this.duration = nvsVideoTransition.getVideoTransitionDuration();
        }
    }

    public void recoverFromTimelineData(com.meicam.sdk.NvsObject nvsObject) {
        if (nvsObject instanceof NvsVideoTransition) {
            setObject((NvsVideoTransition) nvsObject);
            loadData();
        }
    }

    public void setDuration(long j) {
        NvsVideoTransition nvsVideoTransition = (NvsVideoTransition) getObject();
        if (nvsVideoTransition != null) {
            nvsVideoTransition.setVideoTransitionDuration(j, 1);
            this.duration = j;
        }
    }

    void setIndex(int i) {
        this.index = i;
    }

    public void setTrackIndex(int i) {
        this.trackIndex = i;
    }

    public String toString() {
        return "Transition{index=" + this.index + ",des=" + this.desc + ",name=" + this.displayNamezhCN + ",type=" + this.type + "}";
    }
}
