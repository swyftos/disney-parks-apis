package com.disney.wdpro.mstemplate.bean.template;

import android.graphics.Bitmap;
import com.meicam.sdk.NvsAssetPackageManager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MeicamNvsTemplateFootageCorrespondingClipInfo extends NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo {
    private Bitmap cover;
    private String footageID;
    private long realInpoint;
    private List<Integer> clipTrackIndexInTimelineList = new ArrayList();
    private List<Integer> clipIndexInTimelineList = new ArrayList();
    private int groupIndex = -1;

    public List getClipIndexInTimelineList() {
        return this.clipIndexInTimelineList;
    }

    public List getClipTrackIndexInTimelineList() {
        return this.clipTrackIndexInTimelineList;
    }

    public Bitmap getCover() {
        return this.cover;
    }

    public String getFootageID() {
        return this.footageID;
    }

    public long getRealInpoint() {
        return this.realInpoint;
    }

    public void setClipIndexInTimelineList(List list) {
        this.clipIndexInTimelineList = list;
    }

    public void setClipTrackIndexInTimelineList(List list) {
        this.clipTrackIndexInTimelineList = list;
    }

    public void setFootageID(String str) {
        this.footageID = str;
    }

    public void setGroupIndex(int i) {
        this.groupIndex = i;
    }

    public void setNvsTemplateFootageCorrespondingClipInfo(NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo nvsTemplateFootageCorrespondingClipInfo) {
        ((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) this).inpoint = nvsTemplateFootageCorrespondingClipInfo.inpoint;
        ((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) this).clipIndex = nvsTemplateFootageCorrespondingClipInfo.clipIndex;
        ((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) this).trackIndex = nvsTemplateFootageCorrespondingClipInfo.trackIndex;
        ((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) this).outpoint = nvsTemplateFootageCorrespondingClipInfo.outpoint;
        ((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) this).trimIn = nvsTemplateFootageCorrespondingClipInfo.trimIn;
        ((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) this).trimOut = nvsTemplateFootageCorrespondingClipInfo.trimOut;
        ((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) this).needReverse = nvsTemplateFootageCorrespondingClipInfo.needReverse;
        ((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) this).canReplace = nvsTemplateFootageCorrespondingClipInfo.canReplace;
    }

    public void setRealInpoint(long j) {
        this.realInpoint = j;
    }
}
