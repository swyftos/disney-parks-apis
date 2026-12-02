package jp.tokyodisneyresort.portalapp.domain.data;

import O7.T;
import io.realm.AbstractC1490c0;
import io.realm.W2;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PhotoCareerCharSet.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\b\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\b\"\u0004\b\u0018\u0010\u0015R(\u0010\u001f\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00198V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PhotoCareerCharSet;", "Lio/realm/c0;", "", "photoCareerEnumValue", "charset", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "bn", "setPhotoCareerEnumValue", "(Ljava/lang/String;)V", "b", "an", "setCharset", "LO7/T;", "value", "Zm", "()LO7/T;", "setCareer", "(LO7/T;)V", "career", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoCareerCharSet extends AbstractC1490c0 implements W2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("career")
    private String photoCareerEnumValue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("charset")
    private String charset;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public PhotoCareerCharSet() {
        String str = null;
        this(str, str, 3, str);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: W7, reason: from getter */
    public String getPhotoCareerEnumValue() {
        return this.photoCareerEnumValue;
    }

    public void X9(String str) {
        this.photoCareerEnumValue = str;
    }

    public T Zm() {
        for (T t : T.values()) {
            if (t.a(t.getValue(), bn())) {
                return t;
            }
        }
        return null;
    }

    public String an() {
        return getCharset();
    }

    public String bn() {
        return getPhotoCareerEnumValue();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoCareerCharSet)) {
            return false;
        }
        PhotoCareerCharSet photoCareerCharSet = (PhotoCareerCharSet) other;
        return t.a(bn(), photoCareerCharSet.bn()) && t.a(an(), photoCareerCharSet.an());
    }

    public int hashCode() {
        return (bn().hashCode() * 31) + an().hashCode();
    }

    /* JADX INFO: renamed from: qj, reason: from getter */
    public String getCharset() {
        return this.charset;
    }

    public void rf(String str) {
        this.charset = str;
    }

    public String toString() {
        return "PhotoCareerCharSet(photoCareerEnumValue=" + bn() + ", charset=" + an() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoCareerCharSet(String str, String str2, int i, k kVar) {
        this((i & 1) != 0 ? "DOCOMO" : str, (i & 2) != 0 ? "" : str2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoCareerCharSet(String str, String str2) {
        t.f(str, "photoCareerEnumValue");
        t.f(str2, "charset");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        X9(str);
        rf(str2);
    }
}
