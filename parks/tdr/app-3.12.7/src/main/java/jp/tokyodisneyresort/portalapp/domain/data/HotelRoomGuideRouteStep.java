package jp.tokyodisneyresort.portalapp.domain.data;

import L7.EnumC1462w;
import io.realm.A2;
import io.realm.AbstractC3465c0;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: HotelRoomGuideRouteStep.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u0019R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\r\"\u0004\b\u001c\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\r\"\u0004\b\u001f\u0010\u0019R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\r\"\u0004\b\"\u0010\u0019R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\t\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u000f\"\u0004\b,\u0010-R(\u00104\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u00010.8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00065"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoomGuideRouteStep;", "Lio/realm/c0;", "", "hotelGuideSignValue", "description", "imageUrl", "thumbnailImageUrl", "", "floor", "weight", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "In", "setHotelGuideSignValue", "(Ljava/lang/String;)V", "b", "Fn", "setDescription", "c", "Jn", "setImageUrl", "d", "Kn", "setThumbnailImageUrl", "e", "Ljava/lang/Integer;", "Gn", "()Ljava/lang/Integer;", "setFloor", "(Ljava/lang/Integer;)V", "f", "I", "Ln", "setWeight", "(I)V", "LL7/w;", "value", "Hn", "()LL7/w;", "setGuideSign", "(LL7/w;)V", "guideSign", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class HotelRoomGuideRouteStep extends AbstractC3465c0 implements A2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("guideSign")
    private String hotelGuideSignValue;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("description")
    private String description;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("imageUrl")
    private String imageUrl;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("thumbnailImageUrl")
    private String thumbnailImageUrl;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("floor")
    private Integer floor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("weight")
    private int weight;

    /* JADX WARN: Multi-variable type inference failed */
    public HotelRoomGuideRouteStep() {
        this(null, null, null, null, null, 0, 63, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: A0, reason: from getter */
    public String getImageUrl() {
        return this.imageUrl;
    }

    public String Fn() {
        return getDescription();
    }

    public Integer Gn() {
        return getFloor();
    }

    public EnumC1462w Hn() {
        for (EnumC1462w enumC1462w : EnumC1462w.values()) {
            if (C4448t.a(enumC1462w.getValue(), In())) {
                return enumC1462w;
            }
        }
        return null;
    }

    public String In() {
        return getHotelGuideSignValue();
    }

    public String Jn() {
        return getImageUrl();
    }

    public void K0(String str) {
        this.imageUrl = str;
    }

    public String Kn() {
        return getThumbnailImageUrl();
    }

    public void L7(String str) {
        this.hotelGuideSignValue = str;
    }

    public int Ln() {
        return getWeight();
    }

    public void M3(String str) {
        this.description = str;
    }

    /* JADX INFO: renamed from: Mh, reason: from getter */
    public Integer getFloor() {
        return this.floor;
    }

    /* JADX INFO: renamed from: W3, reason: from getter */
    public String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: X6, reason: from getter */
    public String getThumbnailImageUrl() {
        return this.thumbnailImageUrl;
    }

    public void am(String str) {
        this.thumbnailImageUrl = str;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public int getWeight() {
        return this.weight;
    }

    /* JADX INFO: renamed from: eg, reason: from getter */
    public String getHotelGuideSignValue() {
        return this.hotelGuideSignValue;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HotelRoomGuideRouteStep)) {
            return false;
        }
        HotelRoomGuideRouteStep hotelRoomGuideRouteStep = (HotelRoomGuideRouteStep) other;
        return C4448t.a(In(), hotelRoomGuideRouteStep.In()) && C4448t.a(Fn(), hotelRoomGuideRouteStep.Fn()) && C4448t.a(Jn(), hotelRoomGuideRouteStep.Jn()) && C4448t.a(Kn(), hotelRoomGuideRouteStep.Kn()) && C4448t.a(Gn(), hotelRoomGuideRouteStep.Gn()) && Ln() == hotelRoomGuideRouteStep.Ln();
    }

    public int hashCode() {
        return ((((((((((In() == null ? 0 : In().hashCode()) * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + (Kn() == null ? 0 : Kn().hashCode())) * 31) + (Gn() != null ? Gn().hashCode() : 0)) * 31) + Integer.hashCode(Ln());
    }

    public void qi(Integer num) {
        this.floor = num;
    }

    public void s1(int i10) {
        this.weight = i10;
    }

    public String toString() {
        return "HotelRoomGuideRouteStep(hotelGuideSignValue=" + In() + ", description=" + Fn() + ", imageUrl=" + Jn() + ", thumbnailImageUrl=" + Kn() + ", floor=" + Gn() + ", weight=" + Ln() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ HotelRoomGuideRouteStep(String str, String str2, String str3, String str4, Integer num, int i10, int i11, C4440k c4440k) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : num, (i11 & 32) != 0 ? 0 : i10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HotelRoomGuideRouteStep(String str, String str2, String str3, String str4, Integer num, int i10) {
        if (this instanceof o) {
            ((o) this).jj();
        }
        L7(str);
        M3(str2);
        K0(str3);
        am(str4);
        qi(num);
        s1(i10);
    }
}
