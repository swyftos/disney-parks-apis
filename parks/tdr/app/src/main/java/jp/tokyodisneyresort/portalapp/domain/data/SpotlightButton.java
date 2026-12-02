package jp.tokyodisneyresort.portalapp.domain.data;

import O7.A0;
import O7.EnumC0719l;
import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1488b4;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: SpotlightButton.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\n\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\u0017R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\n\"\u0004\b\u001d\u0010\u0017R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\n\"\u0004\b \u0010\u0017R(\u0010'\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R(\u0010-\u001a\u0004\u0018\u00010(2\b\u0010\"\u001a\u0004\u0018\u00010(8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/SpotlightButton;", "Lio/realm/c0;", "", "spotlightButtonActionValue", "label", "facilityCode", "facilityCategoryValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "cn", "setSpotlightButtonActionValue", "(Ljava/lang/String;)V", "b", "bn", "setLabel", "c", "a4", "setFacilityCode", "d", "an", "setFacilityCategoryValue", "LO7/A0;", "value", "Zm", "()LO7/A0;", "setActionDiv", "(LO7/A0;)V", "actionDiv", "LO7/l;", "a6", "()LO7/l;", "setFacilityCategory", "(LO7/l;)V", "facilityCategory", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class SpotlightButton extends AbstractC1490c0 implements InterfaceC1488b4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("actionDiv")
    private String spotlightButtonActionValue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("label")
    private String label;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("facilityCategory")
    private String facilityCategoryValue;

    /* JADX WARN: Multi-variable type inference failed */
    public SpotlightButton() {
        this(null, null, null, null, 15, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: Hk, reason: from getter */
    public String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: Ni, reason: from getter */
    public String getSpotlightButtonActionValue() {
        return this.spotlightButtonActionValue;
    }

    /* JADX INFO: renamed from: U0, reason: from getter */
    public String getFacilityCategoryValue() {
        return this.facilityCategoryValue;
    }

    public void Uc(String str) {
        this.spotlightButtonActionValue = str;
    }

    public void V0(String str) {
        this.facilityCategoryValue = str;
    }

    public A0 Zm() {
        for (A0 a0 : A0.values()) {
            if (t.a(a0.getValue(), cn())) {
                return a0;
            }
        }
        return null;
    }

    public String a4() {
        return getFacilityCode();
    }

    public EnumC0719l a6() {
        for (EnumC0719l enumC0719l : EnumC0719l.values()) {
            if (t.a(enumC0719l.getValue(), an())) {
                return enumC0719l;
            }
        }
        return null;
    }

    public String an() {
        return getFacilityCategoryValue();
    }

    public String bn() {
        return getLabel();
    }

    public String cn() {
        return getSpotlightButtonActionValue();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpotlightButton)) {
            return false;
        }
        SpotlightButton spotlightButton = (SpotlightButton) other;
        return t.a(cn(), spotlightButton.cn()) && t.a(bn(), spotlightButton.bn()) && t.a(a4(), spotlightButton.a4()) && t.a(an(), spotlightButton.an());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    public void g(String str) {
        this.facilityCode = str;
    }

    public int hashCode() {
        return (((((cn().hashCode() * 31) + bn().hashCode()) * 31) + (a4() == null ? 0 : a4().hashCode())) * 31) + (an() != null ? an().hashCode() : 0);
    }

    public void nm(String str) {
        this.label = str;
    }

    public String toString() {
        return "SpotlightButton(spotlightButtonActionValue=" + cn() + ", label=" + bn() + ", facilityCode=" + a4() + ", facilityCategoryValue=" + an() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ SpotlightButton(String str, String str2, String str3, String str4, int i, k kVar) {
        this((i & 1) != 0 ? "ENTRY_REQUEST" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SpotlightButton(String str, String str2, String str3, String str4) {
        t.f(str, "spotlightButtonActionValue");
        t.f(str2, "label");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        Uc(str);
        nm(str2);
        g(str3);
        V0(str4);
    }
}
