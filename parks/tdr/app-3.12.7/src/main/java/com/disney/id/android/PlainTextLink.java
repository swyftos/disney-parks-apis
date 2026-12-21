package com.disney.id.android;

import androidx.annotation.Keep;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: OneIDData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/disney/id/android/PlainTextLink;", "", "start", "", "text", "", "href", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getHref", "()Ljava/lang/String;", "getStart", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getText", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/id/android/PlainTextLink;", "equals", "", "other", "hashCode", "toString", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final /* data */ class PlainTextLink {
    private final String href;
    private final Integer start;
    private final String text;

    public PlainTextLink(Integer num, String str, String str2) {
        this.start = num;
        this.text = str;
        this.href = str2;
    }

    public static /* synthetic */ PlainTextLink copy$default(PlainTextLink plainTextLink, Integer num, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = plainTextLink.start;
        }
        if ((i10 & 2) != 0) {
            str = plainTextLink.text;
        }
        if ((i10 & 4) != 0) {
            str2 = plainTextLink.href;
        }
        return plainTextLink.copy(num, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getStart() {
        return this.start;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHref() {
        return this.href;
    }

    public final PlainTextLink copy(Integer start, String text, String href) {
        return new PlainTextLink(start, text, href);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlainTextLink)) {
            return false;
        }
        PlainTextLink plainTextLink = (PlainTextLink) other;
        return C4448t.a(this.start, plainTextLink.start) && C4448t.a(this.text, plainTextLink.text) && C4448t.a(this.href, plainTextLink.href);
    }

    public final String getHref() {
        return this.href;
    }

    public final Integer getStart() {
        return this.start;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        Integer num = this.start;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.text;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.href;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PlainTextLink(start=" + this.start + ", text=" + this.text + ", href=" + this.href + ")";
    }
}
