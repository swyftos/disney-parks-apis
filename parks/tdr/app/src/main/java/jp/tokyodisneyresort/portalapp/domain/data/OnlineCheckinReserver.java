package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.O2;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: OnlineCheckinReserver.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001b\b\u0096\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u0019R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\r\"\u0004\b\u001c\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\r\"\u0004\b\u001f\u0010\u0019R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\r\"\u0004\b\"\u0010\u0019R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0016\u001a\u0004\b$\u0010\r\"\u0004\b%\u0010\u0019R\"\u0010\t\u001a\u00020\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006,"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinReserver;", "Lio/realm/c0;", "", "lastName", "firstName", "pronunciationName", "avatarImage", "countryCode", "", "keyDownloaded", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "dn", "setLastName", "(Ljava/lang/String;)V", "b", "bn", "setFirstName", "c", "en", "setPronunciationName", "d", "Zm", "setAvatarImage", "e", "an", "setCountryCode", "f", "Z", "cn", "()Z", "setKeyDownloaded", "(Z)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class OnlineCheckinReserver extends AbstractC1490c0 implements O2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("lastName")
    private String lastName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("firstName")
    private String firstName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("pronunciationName")
    private String pronunciationName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("avatarImage")
    private String avatarImage;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("countryCode")
    private String countryCode;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("keyDownloaded")
    private boolean keyDownloaded;

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCheckinReserver() {
        this(null, null, null, null, null, false, 63, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void D1(String str) {
        this.countryCode = str;
    }

    /* JADX INFO: renamed from: E1, reason: from getter */
    public String getPronunciationName() {
        return this.pronunciationName;
    }

    /* JADX INFO: renamed from: Ee, reason: from getter */
    public boolean getKeyDownloaded() {
        return this.keyDownloaded;
    }

    public void Oc(boolean z) {
        this.keyDownloaded = z;
    }

    /* JADX INFO: renamed from: V, reason: from getter */
    public String getFirstName() {
        return this.firstName;
    }

    public void Y(String str) {
        this.firstName = str;
    }

    public String Zm() {
        return getAvatarImage();
    }

    public String an() {
        return getCountryCode();
    }

    public String bn() {
        return getFirstName();
    }

    public boolean cn() {
        return getKeyDownloaded();
    }

    public String dn() {
        return getLastName();
    }

    public String en() {
        return getPronunciationName();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnlineCheckinReserver)) {
            return false;
        }
        OnlineCheckinReserver onlineCheckinReserver = (OnlineCheckinReserver) other;
        return t.a(dn(), onlineCheckinReserver.dn()) && t.a(bn(), onlineCheckinReserver.bn()) && t.a(en(), onlineCheckinReserver.en()) && t.a(Zm(), onlineCheckinReserver.Zm()) && t.a(an(), onlineCheckinReserver.an()) && cn() == onlineCheckinReserver.cn();
    }

    public int hashCode() {
        return ((((((((((dn() == null ? 0 : dn().hashCode()) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + (en() == null ? 0 : en().hashCode())) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + (an() != null ? an().hashCode() : 0)) * 31) + Boolean.hashCode(cn());
    }

    public void j0(String str) {
        this.lastName = str;
    }

    /* JADX INFO: renamed from: p0, reason: from getter */
    public String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: r1, reason: from getter */
    public String getAvatarImage() {
        return this.avatarImage;
    }

    public void t1(String str) {
        this.avatarImage = str;
    }

    public String toString() {
        return "OnlineCheckinReserver(lastName=" + dn() + ", firstName=" + bn() + ", pronunciationName=" + en() + ", avatarImage=" + Zm() + ", countryCode=" + an() + ", keyDownloaded=" + cn() + ")";
    }

    public void u1(String str) {
        this.pronunciationName = str;
    }

    /* JADX INFO: renamed from: x1, reason: from getter */
    public String getCountryCode() {
        return this.countryCode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ OnlineCheckinReserver(String str, String str2, String str3, String str4, String str5, boolean z, int i, k kVar) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? false : z);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCheckinReserver(String str, String str2, String str3, String str4, String str5, boolean z) {
        if (this instanceof o) {
            ((o) this).Ki();
        }
        j0(str);
        Y(str2);
        u1(str3);
        t1(str4);
        D1(str5);
        Oc(z);
    }
}
