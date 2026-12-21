package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.S1;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: EntryRequestMasterV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0096\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\u0017R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u000b\"\u0004\b\u001a\u0010\u0017R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\u0017R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "Lio/realm/c0;", "", "title", "caution", "buttonLabel", "", "characterGreetingDisplayFlg", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getTitle", "setTitle", "(Ljava/lang/String;)V", "b", "c4", "setCaution", "c", "Fn", "setButtonLabel", "d", "Z", "Gn", "()Z", "setCharacterGreetingDisplayFlg", "(Z)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class EntryRequestMasterV2 extends AbstractC3465c0 implements S1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("title")
    private String title;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("caution")
    private String caution;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("buttonLabel")
    private String buttonLabel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("characterGreetingDisplayFlg")
    private boolean characterGreetingDisplayFlg;

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestMasterV2() {
        this(null, null, null, false, 15, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: D2, reason: from getter */
    public String getButtonLabel() {
        return this.buttonLabel;
    }

    public String Fn() {
        return getButtonLabel();
    }

    public void G(String str) {
        this.caution = str;
    }

    /* JADX INFO: renamed from: Ga, reason: from getter */
    public boolean getCharacterGreetingDisplayFlg() {
        return this.characterGreetingDisplayFlg;
    }

    public boolean Gn() {
        return getCharacterGreetingDisplayFlg();
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public String getCaution() {
        return this.caution;
    }

    public void V2(String str) {
        this.buttonLabel = str;
    }

    public void bi(boolean z10) {
        this.characterGreetingDisplayFlg = z10;
    }

    public String c4() {
        return getCaution();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntryRequestMasterV2)) {
            return false;
        }
        EntryRequestMasterV2 entryRequestMasterV2 = (EntryRequestMasterV2) other;
        return C4448t.a(getTitle(), entryRequestMasterV2.getTitle()) && C4448t.a(c4(), entryRequestMasterV2.c4()) && C4448t.a(Fn(), entryRequestMasterV2.Fn()) && Gn() == entryRequestMasterV2.Gn();
    }

    public String getTitle() {
        return getTitle();
    }

    public void h(String str) {
        this.title = str;
    }

    public int hashCode() {
        return ((((((getTitle() == null ? 0 : getTitle().hashCode()) * 31) + (c4() == null ? 0 : c4().hashCode())) * 31) + (Fn() != null ? Fn().hashCode() : 0)) * 31) + Boolean.hashCode(Gn());
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    public String toString() {
        return "EntryRequestMasterV2(title=" + getTitle() + ", caution=" + c4() + ", buttonLabel=" + Fn() + ", characterGreetingDisplayFlg=" + Gn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ EntryRequestMasterV2(String str, String str2, String str3, boolean z10, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? false : z10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestMasterV2(String str, String str2, String str3, boolean z10) {
        if (this instanceof o) {
            ((o) this).jj();
        }
        h(str);
        G(str2);
        V2(str3);
        bi(z10);
    }
}
