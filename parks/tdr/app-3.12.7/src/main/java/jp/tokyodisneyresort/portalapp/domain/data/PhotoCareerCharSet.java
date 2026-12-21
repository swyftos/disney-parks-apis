package jp.tokyodisneyresort.portalapp.domain.data;

import L7.T;
import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3456a3;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PhotoCareerCharSet.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\b\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\b\"\u0004\b\u0018\u0010\u0015R(\u0010\u001f\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00198V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PhotoCareerCharSet;", "Lio/realm/c0;", "", "photoCareerEnumValue", "charset", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Hn", "setPhotoCareerEnumValue", "(Ljava/lang/String;)V", "b", "Gn", "setCharset", "LL7/T;", "value", "Fn", "()LL7/T;", "setCareer", "(LL7/T;)V", "career", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoCareerCharSet extends AbstractC3465c0 implements InterfaceC3456a3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("career")
    private String photoCareerEnumValue;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("charset")
    private String charset;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoCareerCharSet() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public T Fn() {
        for (T t10 : T.values()) {
            if (C4448t.a(t10.getValue(), Hn())) {
                return t10;
            }
        }
        return null;
    }

    public String Gn() {
        return getCharset();
    }

    public void Hf(String str) {
        this.charset = str;
    }

    public String Hn() {
        return getPhotoCareerEnumValue();
    }

    /* JADX INFO: renamed from: Qj, reason: from getter */
    public String getCharset() {
        return this.charset;
    }

    /* JADX INFO: renamed from: Z7, reason: from getter */
    public String getPhotoCareerEnumValue() {
        return this.photoCareerEnumValue;
    }

    public void ea(String str) {
        this.photoCareerEnumValue = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoCareerCharSet)) {
            return false;
        }
        PhotoCareerCharSet photoCareerCharSet = (PhotoCareerCharSet) other;
        return C4448t.a(Hn(), photoCareerCharSet.Hn()) && C4448t.a(Gn(), photoCareerCharSet.Gn());
    }

    public int hashCode() {
        return (Hn().hashCode() * 31) + Gn().hashCode();
    }

    public String toString() {
        return "PhotoCareerCharSet(photoCareerEnumValue=" + Hn() + ", charset=" + Gn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoCareerCharSet(String str, String str2, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "DOCOMO" : str, (i10 & 2) != 0 ? "" : str2);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoCareerCharSet(String photoCareerEnumValue, String charset) {
        C4448t.f(photoCareerEnumValue, "photoCareerEnumValue");
        C4448t.f(charset, "charset");
        if (this instanceof o) {
            ((o) this).jj();
        }
        ea(photoCareerEnumValue);
        Hf(charset);
    }
}
