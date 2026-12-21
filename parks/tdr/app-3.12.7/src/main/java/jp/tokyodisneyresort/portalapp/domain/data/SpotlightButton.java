package jp.tokyodisneyresort.portalapp.domain.data;

import L7.A0;
import L7.EnumC1451l;
import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3487f4;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: SpotlightButton.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\n\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\u0017R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\n\"\u0004\b\u001d\u0010\u0017R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\n\"\u0004\b \u0010\u0017R(\u0010'\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R(\u0010-\u001a\u0004\u0018\u00010(2\b\u0010\"\u001a\u0004\u0018\u00010(8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/SpotlightButton;", "Lio/realm/c0;", "", "spotlightButtonActionValue", "label", "facilityCode", "facilityCategoryValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "In", "setSpotlightButtonActionValue", "(Ljava/lang/String;)V", "b", "Hn", "setLabel", "c", "a4", "setFacilityCode", "d", "Gn", "setFacilityCategoryValue", "LL7/A0;", "value", "Fn", "()LL7/A0;", "setActionDiv", "(LL7/A0;)V", "actionDiv", "LL7/l;", "a6", "()LL7/l;", "setFacilityCategory", "(LL7/l;)V", "facilityCategory", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class SpotlightButton extends AbstractC3465c0 implements InterfaceC3487f4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("actionDiv")
    private String spotlightButtonActionValue;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("label")
    private String label;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("facilityCategory")
    private String facilityCategoryValue;

    /* JADX WARN: Multi-variable type inference failed */
    public SpotlightButton() {
        this(null, null, null, null, 15, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public A0 Fn() {
        for (A0 a10 : A0.values()) {
            if (C4448t.a(a10.getValue(), In())) {
                return a10;
            }
        }
        return null;
    }

    public String Gn() {
        return getFacilityCategoryValue();
    }

    public String Hn() {
        return getLabel();
    }

    public String In() {
        return getSpotlightButtonActionValue();
    }

    public void Rm(String str) {
        this.label = str;
    }

    /* JADX INFO: renamed from: U0, reason: from getter */
    public String getFacilityCategoryValue() {
        return this.facilityCategoryValue;
    }

    public void V0(String str) {
        this.facilityCategoryValue = str;
    }

    public String a4() {
        return getFacilityCode();
    }

    public EnumC1451l a6() {
        for (EnumC1451l enumC1451l : EnumC1451l.values()) {
            if (C4448t.a(enumC1451l.getValue(), Gn())) {
                return enumC1451l;
            }
        }
        return null;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpotlightButton)) {
            return false;
        }
        SpotlightButton spotlightButton = (SpotlightButton) other;
        return C4448t.a(In(), spotlightButton.In()) && C4448t.a(Hn(), spotlightButton.Hn()) && C4448t.a(a4(), spotlightButton.a4()) && C4448t.a(Gn(), spotlightButton.Gn());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    public void g(String str) {
        this.facilityCode = str;
    }

    public int hashCode() {
        return (((((In().hashCode() * 31) + Hn().hashCode()) * 31) + (a4() == null ? 0 : a4().hashCode())) * 31) + (Gn() != null ? Gn().hashCode() : 0);
    }

    public void hd(String str) {
        this.spotlightButtonActionValue = str;
    }

    /* JADX INFO: renamed from: il, reason: from getter */
    public String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: mj, reason: from getter */
    public String getSpotlightButtonActionValue() {
        return this.spotlightButtonActionValue;
    }

    public String toString() {
        return "SpotlightButton(spotlightButtonActionValue=" + In() + ", label=" + Hn() + ", facilityCode=" + a4() + ", facilityCategoryValue=" + Gn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ SpotlightButton(String str, String str2, String str3, String str4, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "ENTRY_REQUEST" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SpotlightButton(String spotlightButtonActionValue, String label, String str, String str2) {
        C4448t.f(spotlightButtonActionValue, "spotlightButtonActionValue");
        C4448t.f(label, "label");
        if (this instanceof o) {
            ((o) this).jj();
        }
        hd(spotlightButtonActionValue);
        Rm(label);
        g(str);
        V0(str2);
    }
}
