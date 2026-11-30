package com.disney.wdpro.mstemplate.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MediaData implements Parcelable {
    public static final Parcelable.Creator<MediaData> CREATOR = new Parcelable.Creator<MediaData>() { // from class: com.disney.wdpro.mstemplate.bean.MediaData.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MediaData createFromParcel(Parcel parcel) {
            return new MediaData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MediaData[] newArray(int i) {
            return new MediaData[i];
        }
    };
    private long date;
    private String displayName;
    private long duration;
    private int id;
    private int isGif;
    private String mimeType;
    private String path;
    private int position;
    private int selectClipCount;
    private String thumbPath;
    private int type;

    public MediaData() {
        this.path = "";
        this.thumbPath = "";
        this.displayName = "";
        this.position = -1;
        this.isGif = 0;
        this.selectClipCount = 0;
    }

    protected MediaData(Parcel parcel) {
        this.path = "";
        this.thumbPath = "";
        this.displayName = "";
        this.position = -1;
        this.isGif = 0;
        this.selectClipCount = 0;
        this.id = parcel.readInt();
        this.type = parcel.readInt();
        this.mimeType = parcel.readString();
        this.path = parcel.readString();
        this.thumbPath = parcel.readString();
        this.duration = parcel.readLong();
        this.date = parcel.readLong();
        this.displayName = parcel.readString();
        this.position = parcel.readInt();
        this.isGif = parcel.readInt();
        this.selectClipCount = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getDate() {
        return this.date;
    }

    public long getDuration() {
        return this.duration;
    }

    public int getId() {
        return this.id;
    }

    public boolean getIsGif() {
        return this.isGif == 1;
    }

    public String getPath() {
        return this.path;
    }

    public int getPosition() {
        return this.position;
    }

    public int getSelectClipCount() {
        return this.selectClipCount;
    }

    public String getThumbPath() {
        return TextUtils.isEmpty(this.thumbPath) ? this.path : this.thumbPath;
    }

    public int getType() {
        return this.type;
    }

    public MediaData setDate(long j) {
        this.date = j;
        return this;
    }

    public MediaData setDisplayName(String str) {
        this.displayName = str;
        return this;
    }

    public MediaData setDuration(long j) {
        this.duration = j;
        return this;
    }

    public MediaData setId(int i) {
        this.id = i;
        return this;
    }

    public MediaData setIsGif(boolean z) {
        this.isGif = z ? 1 : 0;
        return this;
    }

    public MediaData setMimeType(String str) {
        this.mimeType = str;
        return this;
    }

    public MediaData setPath(String str) {
        this.path = str;
        return this;
    }

    public MediaData setPosition(int i) {
        this.position = i;
        return this;
    }

    public MediaData setSelectClipCount(int i) {
        this.selectClipCount = i;
        return this;
    }

    public MediaData setThumbPath(String str) {
        this.thumbPath = str;
        return this;
    }

    public MediaData setType(int i) {
        this.type = i;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.id);
        parcel.writeInt(this.type);
        parcel.writeString(this.mimeType);
        parcel.writeString(this.path);
        parcel.writeString(this.thumbPath);
        parcel.writeLong(this.duration);
        parcel.writeLong(this.date);
        parcel.writeString(this.displayName);
        parcel.writeInt(this.position);
        parcel.writeInt(this.isGif);
        parcel.writeInt(this.selectClipCount);
    }
}
