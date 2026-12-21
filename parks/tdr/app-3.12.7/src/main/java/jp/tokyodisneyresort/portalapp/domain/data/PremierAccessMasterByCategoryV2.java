package jp.tokyodisneyresort.portalapp.domain.data;

import L7.EnumC1451l;
import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3571q3;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.apis.form.PremierAccessCheckBeforeRequest;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PremierAccessMasterByCategoryV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u0019R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\f\"\u0004\b\u001c\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\f\"\u0004\b\u001f\u0010\u0019R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\f\"\u0004\b\"\u0010\u0019R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R(\u0010/\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010)8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00060"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterByCategoryV2;", "Lio/realm/c0;", "", "facilityCategoryValue", "title", "caution", "buttonLabel", "Ljp/tokyodisneyresort/portalapp/domain/apis/form/PremierAccessCheckBeforeRequest;", "checkBeforeRequest", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/apis/form/PremierAccessCheckBeforeRequest;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Hn", "setFacilityCategoryValue", "(Ljava/lang/String;)V", "b", "getTitle", "setTitle", "c", "c4", "setCaution", "d", "Fn", "setButtonLabel", "e", "Ljp/tokyodisneyresort/portalapp/domain/apis/form/PremierAccessCheckBeforeRequest;", "Gn", "()Ljp/tokyodisneyresort/portalapp/domain/apis/form/PremierAccessCheckBeforeRequest;", "setCheckBeforeRequest", "(Ljp/tokyodisneyresort/portalapp/domain/apis/form/PremierAccessCheckBeforeRequest;)V", "LL7/l;", "value", "a6", "()LL7/l;", "setFacilityCategory", "(LL7/l;)V", "facilityCategory", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PremierAccessMasterByCategoryV2 extends AbstractC3465c0 implements InterfaceC3571q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("facilityCategory")
    private String facilityCategoryValue;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("title")
    private String title;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("caution")
    private String caution;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("buttonLabel")
    private String buttonLabel;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("checkBeforeRequest")
    private PremierAccessCheckBeforeRequest checkBeforeRequest;

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessMasterByCategoryV2() {
        this(null, null, null, null, null, 31, null);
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

    public PremierAccessCheckBeforeRequest Gn() {
        return getCheckBeforeRequest();
    }

    public String Hn() {
        return getFacilityCategoryValue();
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public String getCaution() {
        return this.caution;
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

    public EnumC1451l a6() {
        for (EnumC1451l enumC1451l : EnumC1451l.values()) {
            if (C4448t.a(enumC1451l.getValue(), Hn())) {
                return enumC1451l;
            }
        }
        return null;
    }

    public String c4() {
        return getCaution();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessMasterByCategoryV2)) {
            return false;
        }
        PremierAccessMasterByCategoryV2 premierAccessMasterByCategoryV2 = (PremierAccessMasterByCategoryV2) other;
        return C4448t.a(Hn(), premierAccessMasterByCategoryV2.Hn()) && C4448t.a(getTitle(), premierAccessMasterByCategoryV2.getTitle()) && C4448t.a(c4(), premierAccessMasterByCategoryV2.c4()) && C4448t.a(Fn(), premierAccessMasterByCategoryV2.Fn()) && C4448t.a(Gn(), premierAccessMasterByCategoryV2.Gn());
    }

    public String getTitle() {
        return getTitle();
    }

    public void h(String str) {
        this.title = str;
    }

    public int hashCode() {
        return (((((((Hn().hashCode() * 31) + (getTitle() == null ? 0 : getTitle().hashCode())) * 31) + (c4() == null ? 0 : c4().hashCode())) * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + (Gn() != null ? Gn().hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    public void tm(PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequest) {
        this.checkBeforeRequest = premierAccessCheckBeforeRequest;
    }

    public String toString() {
        return "PremierAccessMasterByCategoryV2(facilityCategoryValue=" + Hn() + ", title=" + getTitle() + ", caution=" + c4() + ", buttonLabel=" + Fn() + ", checkBeforeRequest=" + Gn() + ")";
    }

    /* JADX INFO: renamed from: xh, reason: from getter */
    public PremierAccessCheckBeforeRequest getCheckBeforeRequest() {
        return this.checkBeforeRequest;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PremierAccessMasterByCategoryV2(String str, String str2, String str3, String str4, PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequest, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "ATTRACTION" : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : premierAccessCheckBeforeRequest);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessMasterByCategoryV2(String facilityCategoryValue, String str, String str2, String str3, PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequest) {
        C4448t.f(facilityCategoryValue, "facilityCategoryValue");
        if (this instanceof o) {
            ((o) this).jj();
        }
        V0(facilityCategoryValue);
        h(str);
        G(str2);
        V2(str3);
        tm(premierAccessCheckBeforeRequest);
    }
}
