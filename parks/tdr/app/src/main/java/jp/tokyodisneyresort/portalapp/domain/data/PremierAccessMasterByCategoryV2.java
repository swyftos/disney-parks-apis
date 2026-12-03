package jp.tokyodisneyresort.portalapp.domain.data;

import O7.EnumC0719l;
import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1572m3;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.apis.form.PremierAccessCheckBeforeRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PremierAccessMasterByCategoryV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u0019R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\f\"\u0004\b\u001c\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\f\"\u0004\b\u001f\u0010\u0019R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\f\"\u0004\b\"\u0010\u0019R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R(\u0010/\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010)8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00060"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterByCategoryV2;", "Lio/realm/c0;", "", "facilityCategoryValue", "title", "caution", "buttonLabel", "Ljp/tokyodisneyresort/portalapp/domain/apis/form/PremierAccessCheckBeforeRequest;", "checkBeforeRequest", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/apis/form/PremierAccessCheckBeforeRequest;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "bn", "setFacilityCategoryValue", "(Ljava/lang/String;)V", "b", "getTitle", "setTitle", "c", "c4", "setCaution", "d", "Zm", "setButtonLabel", "e", "Ljp/tokyodisneyresort/portalapp/domain/apis/form/PremierAccessCheckBeforeRequest;", "an", "()Ljp/tokyodisneyresort/portalapp/domain/apis/form/PremierAccessCheckBeforeRequest;", "setCheckBeforeRequest", "(Ljp/tokyodisneyresort/portalapp/domain/apis/form/PremierAccessCheckBeforeRequest;)V", "LO7/l;", "value", "a6", "()LO7/l;", "setFacilityCategory", "(LO7/l;)V", "facilityCategory", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PremierAccessMasterByCategoryV2 extends AbstractC1490c0 implements InterfaceC1572m3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("facilityCategory")
    private String facilityCategoryValue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("title")
    private String title;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("caution")
    private String caution;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("buttonLabel")
    private String buttonLabel;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("checkBeforeRequest")
    private PremierAccessCheckBeforeRequest checkBeforeRequest;

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessMasterByCategoryV2() {
        this(null, null, null, null, null, 31, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: D2, reason: from getter */
    public String getButtonLabel() {
        return this.buttonLabel;
    }

    public void G(String str) {
        this.caution = str;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public String getCaution() {
        return this.caution;
    }

    public void Ql(PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequest) {
        this.checkBeforeRequest = premierAccessCheckBeforeRequest;
    }

    /* JADX INFO: renamed from: U0, reason: from getter */
    public String getFacilityCategoryValue() {
        return this.facilityCategoryValue;
    }

    public void V0(String str) {
        this.facilityCategoryValue = str;
    }

    public void V2(String str) {
        this.buttonLabel = str;
    }

    public String Zm() {
        return getButtonLabel();
    }

    public EnumC0719l a6() {
        for (EnumC0719l enumC0719l : EnumC0719l.values()) {
            if (t.a(enumC0719l.getValue(), bn())) {
                return enumC0719l;
            }
        }
        return null;
    }

    public PremierAccessCheckBeforeRequest an() {
        return getCheckBeforeRequest();
    }

    public String bn() {
        return getFacilityCategoryValue();
    }

    public String c4() {
        return getCaution();
    }

    /* JADX INFO: renamed from: ch, reason: from getter */
    public PremierAccessCheckBeforeRequest getCheckBeforeRequest() {
        return this.checkBeforeRequest;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessMasterByCategoryV2)) {
            return false;
        }
        PremierAccessMasterByCategoryV2 premierAccessMasterByCategoryV2 = (PremierAccessMasterByCategoryV2) other;
        return t.a(bn(), premierAccessMasterByCategoryV2.bn()) && t.a(getTitle(), premierAccessMasterByCategoryV2.getTitle()) && t.a(c4(), premierAccessMasterByCategoryV2.c4()) && t.a(Zm(), premierAccessMasterByCategoryV2.Zm()) && t.a(an(), premierAccessMasterByCategoryV2.an());
    }

    public String getTitle() {
        return getTitle();
    }

    public int hashCode() {
        return (((((((bn().hashCode() * 31) + (getTitle() == null ? 0 : getTitle().hashCode())) * 31) + (c4() == null ? 0 : c4().hashCode())) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + (an() != null ? an().hashCode() : 0);
    }

    public void i(String str) {
        this.title = str;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    public String toString() {
        return "PremierAccessMasterByCategoryV2(facilityCategoryValue=" + bn() + ", title=" + getTitle() + ", caution=" + c4() + ", buttonLabel=" + Zm() + ", checkBeforeRequest=" + an() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PremierAccessMasterByCategoryV2(String str, String str2, String str3, String str4, PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequest, int i, k kVar) {
        this((i & 1) != 0 ? "ATTRACTION" : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : premierAccessCheckBeforeRequest);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessMasterByCategoryV2(String str, String str2, String str3, String str4, PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequest) {
        t.f(str, "facilityCategoryValue");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        V0(str);
        i(str2);
        G(str3);
        V2(str4);
        Ql(premierAccessCheckBeforeRequest);
    }
}
