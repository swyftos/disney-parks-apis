package com.disney.wdpro.mstemplate.engine.interf;

import com.disney.wdpro.mstemplate.bean.MeicamTimeline;
import com.disney.wdpro.mstemplate.bean.MeicamVideoClip;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface EditOperater {
    MeicamTimeline getCurrentTimeline();

    long getCurrentTimelinePosition();

    MeicamVideoClip getEditVideoClip(long j, int i);

    void setCurrentTimeline(MeicamTimeline meicamTimeline);
}
