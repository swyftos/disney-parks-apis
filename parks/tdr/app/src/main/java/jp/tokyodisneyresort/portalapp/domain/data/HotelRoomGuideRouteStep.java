package jp.tokyodisneyresort.portalapp.domain.data;

import O7.EnumC0730w;
import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1628x2;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: HotelRoomGuideRouteStep.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u0019R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\r\"\u0004\b\u001c\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\r\"\u0004\b\u001f\u0010\u0019R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\r\"\u0004\b\"\u0010\u0019R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\t\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u000f\"\u0004\b,\u0010-R(\u00104\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u00010.8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00065"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoomGuideRouteStep;", "Lio/realm/c0;", "", "hotelGuideSignValue", "description", "imageUrl", "thumbnailImageUrl", "", "floor", "weight", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "cn", "setHotelGuideSignValue", "(Ljava/lang/String;)V", "b", "Zm", "setDescription", "c", "dn", "setImageUrl", "d", "en", "setThumbnailImageUrl", "e", "Ljava/lang/Integer;", "an", "()Ljava/lang/Integer;", "setFloor", "(Ljava/lang/Integer;)V", "f", "I", "fn", "setWeight", "(I)V", "LO7/w;", "value", "bn", "()LO7/w;", "setGuideSign", "(LO7/w;)V", "guideSign", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class HotelRoomGuideRouteStep extends AbstractC1490c0 implements InterfaceC1628x2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("guideSign")
    private String hotelGuideSignValue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("description")
    private String description;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("imageUrl")
    private String imageUrl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("thumbnailImageUrl")
    private String thumbnailImageUrl;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("floor")
    private Integer floor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("weight")
    private int weight;

    /* JADX WARN: Multi-variable type inference failed */
    public HotelRoomGuideRouteStep() {
        this(null, null, null, null, null, 0, 63, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: A0, reason: from getter */
    public String getImageUrl() {
        return this.imageUrl;
    }

    public void J7(String str) {
        this.hotelGuideSignValue = str;
    }

    public void K0(String str) {
        this.imageUrl = str;
    }

    public void M3(String str) {
        this.description = str;
    }

    /* JADX INFO: renamed from: Nf, reason: from getter */
    public String getHotelGuideSignValue() {
        return this.hotelGuideSignValue;
    }

    public void Uh(Integer num) {
        this.floor = num;
    }

    /* JADX INFO: renamed from: W3, reason: from getter */
    public String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: X6, reason: from getter */
    public String getThumbnailImageUrl() {
        return this.thumbnailImageUrl;
    }

    public String Zm() {
        return getDescription();
    }

    public Integer an() {
        return getFloor();
    }

    public EnumC0730w bn() {
        for (EnumC0730w enumC0730w : EnumC0730w.values()) {
            if (t.a(enumC0730w.getValue(), cn())) {
                return enumC0730w;
            }
        }
        return null;
    }

    public String cn() {
        return getHotelGuideSignValue();
    }

    public String dn() {
        return getImageUrl();
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public int getWeight() {
        return this.weight;
    }

    public String en() {
        return getThumbnailImageUrl();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HotelRoomGuideRouteStep)) {
            return false;
        }
        HotelRoomGuideRouteStep hotelRoomGuideRouteStep = (HotelRoomGuideRouteStep) other;
        return t.a(cn(), hotelRoomGuideRouteStep.cn()) && t.a(Zm(), hotelRoomGuideRouteStep.Zm()) && t.a(dn(), hotelRoomGuideRouteStep.dn()) && t.a(en(), hotelRoomGuideRouteStep.en()) && t.a(an(), hotelRoomGuideRouteStep.an()) && fn() == hotelRoomGuideRouteStep.fn();
    }

    public int fn() {
        return getWeight();
    }

    public int hashCode() {
        return ((((((((((cn() == null ? 0 : cn().hashCode()) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + (en() == null ? 0 : en().hashCode())) * 31) + (an() != null ? an().hashCode() : 0)) * 31) + Integer.hashCode(fn());
    }

    /* JADX INFO: renamed from: rh, reason: from getter */
    public Integer getFloor() {
        return this.floor;
    }

    public void s1(int i) {
        this.weight = i;
    }

    public String toString() {
        return "HotelRoomGuideRouteStep(hotelGuideSignValue=" + cn() + ", description=" + Zm() + ", imageUrl=" + dn() + ", thumbnailImageUrl=" + en() + ", floor=" + an() + ", weight=" + fn() + ")";
    }

    public void xl(String str) {
        this.thumbnailImageUrl = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ HotelRoomGuideRouteStep(String str, String str2, String str3, String str4, Integer num, int i, int i2, k kVar) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : num, (i2 & 32) != 0 ? 0 : i);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HotelRoomGuideRouteStep(String str, String str2, String str3, String str4, Integer num, int i) {
        if (this instanceof o) {
            ((o) this).Ki();
        }
        J7(str);
        M3(str2);
        K0(str3);
        xl(str4);
        Uh(num);
        s1(i);
    }
}
