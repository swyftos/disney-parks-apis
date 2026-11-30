package com.disney.wdpro.mstemplate.bean.template;

import com.meicam.sdk.NvsAssetPackageManager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MeicamNvsTemplateFootageDesc extends NvsAssetPackageManager.NvsTemplateFootageDesc {
    private List<Integer> clipTrackIndexInTimelineList = new ArrayList();
    private List<Integer> clipIndexInTimelineList = new ArrayList();

    public void addClipIndexInTimeline(int i) {
        this.clipIndexInTimelineList.add(Integer.valueOf(i));
    }

    public void addClipTrackIndexInTimeline(int i) {
        this.clipTrackIndexInTimelineList.add(Integer.valueOf(i));
    }

    public List getClipIndexInTimelineList() {
        return this.clipIndexInTimelineList;
    }

    public List getClipTrackIndexInTimelineList() {
        return this.clipTrackIndexInTimelineList;
    }

    public void setClipIndexInTimelineList(List list) {
        this.clipIndexInTimelineList.addAll(list);
    }

    public void setClipTrackIndexInTimelineList(List list) {
        this.clipTrackIndexInTimelineList.addAll(list);
    }

    public void setNvsTemplateFootageDesc(NvsAssetPackageManager.NvsTemplateFootageDesc nvsTemplateFootageDesc) {
        ((NvsAssetPackageManager.NvsTemplateFootageDesc) this).id = nvsTemplateFootageDesc.id;
        ((NvsAssetPackageManager.NvsTemplateFootageDesc) this).type = nvsTemplateFootageDesc.type;
        ((NvsAssetPackageManager.NvsTemplateFootageDesc) this).canReplace = nvsTemplateFootageDesc.canReplace;
        ((NvsAssetPackageManager.NvsTemplateFootageDesc) this).innerAssetFilePath = nvsTemplateFootageDesc.innerAssetFilePath;
        ((NvsAssetPackageManager.NvsTemplateFootageDesc) this).tags = nvsTemplateFootageDesc.tags;
        ((NvsAssetPackageManager.NvsTemplateFootageDesc) this).correspondingClipInfos = nvsTemplateFootageDesc.correspondingClipInfos;
        ((NvsAssetPackageManager.NvsTemplateFootageDesc) this).timelineClipFootages = nvsTemplateFootageDesc.timelineClipFootages;
    }
}
