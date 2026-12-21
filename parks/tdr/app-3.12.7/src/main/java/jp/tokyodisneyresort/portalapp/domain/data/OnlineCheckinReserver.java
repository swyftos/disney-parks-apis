package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.S2;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: OnlineCheckinReserver.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001b\b\u0096\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u0019R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\r\"\u0004\b\u001c\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\r\"\u0004\b\u001f\u0010\u0019R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\r\"\u0004\b\"\u0010\u0019R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0016\u001a\u0004\b$\u0010\r\"\u0004\b%\u0010\u0019R\"\u0010\t\u001a\u00020\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006,"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinReserver;", "Lio/realm/c0;", "", "lastName", "firstName", "pronunciationName", "avatarImage", "countryCode", "", "keyDownloaded", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Jn", "setLastName", "(Ljava/lang/String;)V", "b", "Hn", "setFirstName", "c", "Kn", "setPronunciationName", "d", "Fn", "setAvatarImage", "e", "Gn", "setCountryCode", "f", "Z", "In", "()Z", "setKeyDownloaded", "(Z)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class OnlineCheckinReserver extends AbstractC3465c0 implements S2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("lastName")
    private String lastName;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("firstName")
    private String firstName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("pronunciationName")
    private String pronunciationName;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("avatarImage")
    private String avatarImage;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("countryCode")
    private String countryCode;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("keyDownloaded")
    private boolean keyDownloaded;

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCheckinReserver() {
        this(null, null, null, null, null, false, 63, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void E1(String str) {
        this.countryCode = str;
    }

    public String Fn() {
        return getAvatarImage();
    }

    /* JADX INFO: renamed from: G1, reason: from getter */
    public String getPronunciationName() {
        return this.pronunciationName;
    }

    public String Gn() {
        return getCountryCode();
    }

    public String Hn() {
        return getFirstName();
    }

    public boolean In() {
        return getKeyDownloaded();
    }

    public String Jn() {
        return getLastName();
    }

    public String Kn() {
        return getPronunciationName();
    }

    /* JADX INFO: renamed from: Ue, reason: from getter */
    public boolean getKeyDownloaded() {
        return this.keyDownloaded;
    }

    /* JADX INFO: renamed from: V, reason: from getter */
    public String getFirstName() {
        return this.firstName;
    }

    public void Y(String str) {
        this.firstName = str;
    }

    public void bd(boolean z10) {
        this.keyDownloaded = z10;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnlineCheckinReserver)) {
            return false;
        }
        OnlineCheckinReserver onlineCheckinReserver = (OnlineCheckinReserver) other;
        return C4448t.a(Jn(), onlineCheckinReserver.Jn()) && C4448t.a(Hn(), onlineCheckinReserver.Hn()) && C4448t.a(Kn(), onlineCheckinReserver.Kn()) && C4448t.a(Fn(), onlineCheckinReserver.Fn()) && C4448t.a(Gn(), onlineCheckinReserver.Gn()) && In() == onlineCheckinReserver.In();
    }

    public int hashCode() {
        return ((((((((((Jn() == null ? 0 : Jn().hashCode()) * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + (Kn() == null ? 0 : Kn().hashCode())) * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + (Gn() != null ? Gn().hashCode() : 0)) * 31) + Boolean.hashCode(In());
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
        return "OnlineCheckinReserver(lastName=" + Jn() + ", firstName=" + Hn() + ", pronunciationName=" + Kn() + ", avatarImage=" + Fn() + ", countryCode=" + Gn() + ", keyDownloaded=" + In() + ")";
    }

    public void u1(String str) {
        this.pronunciationName = str;
    }

    /* JADX INFO: renamed from: y1, reason: from getter */
    public String getCountryCode() {
        return this.countryCode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ OnlineCheckinReserver(String str, String str2, String str3, String str4, String str5, boolean z10, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? false : z10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCheckinReserver(String str, String str2, String str3, String str4, String str5, boolean z10) {
        if (this instanceof o) {
            ((o) this).jj();
        }
        j0(str);
        Y(str2);
        u1(str3);
        t1(str4);
        E1(str5);
        bd(z10);
    }
}
