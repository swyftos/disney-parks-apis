package com.wdpr.ee.ra.rahybrid.contentbundle.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ContentVersionModel {
    private String active;
    private String downloaded;

    protected boolean canEqual(Object obj) {
        return obj instanceof ContentVersionModel;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ContentVersionModel)) {
            return false;
        }
        ContentVersionModel contentVersionModel = (ContentVersionModel) obj;
        if (!contentVersionModel.canEqual(this)) {
            return false;
        }
        String active = getActive();
        String active2 = contentVersionModel.getActive();
        if (active != null ? !active.equals(active2) : active2 != null) {
            return false;
        }
        String downloaded = getDownloaded();
        String downloaded2 = contentVersionModel.getDownloaded();
        return downloaded != null ? downloaded.equals(downloaded2) : downloaded2 == null;
    }

    public int hashCode() {
        String active = getActive();
        int iHashCode = active == null ? 43 : active.hashCode();
        String downloaded = getDownloaded();
        return ((iHashCode + 59) * 59) + (downloaded != null ? downloaded.hashCode() : 43);
    }

    public void setActive(String str) {
        this.active = str;
    }

    public void setDownloaded(String str) {
        this.downloaded = str;
    }

    public String toString() {
        return "ContentVersionModel(active=" + getActive() + ", downloaded=" + getDownloaded() + ")";
    }

    public String getActive() {
        return this.active;
    }

    public String getDownloaded() {
        return this.downloaded;
    }

    public ContentVersionModel(String str, String str2) {
        this.active = str;
        this.downloaded = str2;
    }
}
