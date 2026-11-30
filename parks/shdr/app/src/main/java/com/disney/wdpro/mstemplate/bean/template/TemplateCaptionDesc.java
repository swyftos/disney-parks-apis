package com.disney.wdpro.mstemplate.bean.template;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class TemplateCaptionDesc implements Comparable<TemplateCaptionDesc> {
    public int clipIndex;
    private List<Integer> clipIndexInTimelineList;
    private List<Integer> clipTrackIndexInTimelineList;
    private long inPoint;
    public String replaceId;
    public List<TemplateCaptionDesc> subCaptions;
    public int trackIndex;

    public static class TemplateCompoundCaptionItemDesc implements Cloneable {
        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public TemplateCompoundCaptionItemDesc m2392clone() {
            return (TemplateCompoundCaptionItemDesc) super.clone();
        }
    }

    public void addClipIndexInTimeline(int i) {
        this.clipIndexInTimelineList.add(Integer.valueOf(i));
    }

    public void addClipTrackIndexInTimeline(int i) {
        this.clipTrackIndexInTimelineList.add(Integer.valueOf(i));
    }

    @Override // java.lang.Comparable
    public int compareTo(TemplateCaptionDesc templateCaptionDesc) {
        if (templateCaptionDesc == null) {
            return 0;
        }
        return (int) (getInPoint() - templateCaptionDesc.getInPoint());
    }

    public List getClipIndexInTimelineList() {
        return this.clipIndexInTimelineList;
    }

    public List getClipTrackIndexInTimelineList() {
        return this.clipTrackIndexInTimelineList;
    }

    public long getInPoint() {
        return this.inPoint;
    }

    public void setClipIndexInTimelineList(List list) {
        this.clipIndexInTimelineList.addAll(list);
    }

    public void setClipTrackIndexInTimelineList(List list) {
        this.clipTrackIndexInTimelineList.addAll(list);
    }
}
