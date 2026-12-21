package jp.tokyodisneyresort.portalapp.ui.common;

import M3.h;
import M7.a;
import N3.i;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.f;
import com.bumptech.glide.load.engine.GlideException;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.ui.main.map.card.CircleScaleImageView;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC5120z1;
import p311xa.C5750w;
import p311xa.K;
import p311xa.f1;

/* JADX INFO: compiled from: FacilityDetailTopView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001:\u0001;B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R.\u0010!\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R.\u0010%\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R.\u0010)\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010\u001e\"\u0004\b(\u0010 R.\u00101\u001a\u0004\u0018\u00010*2\b\u0010\u001a\u001a\u0004\u0018\u00010*8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R.\u00105\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\u001c\u001a\u0004\b3\u0010\u001e\"\u0004\b4\u0010 R.\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010\u000e¨\u0006<"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/FacilityDetailTopView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LM7/a;", "facility", "Lza/G;", "setFacilityData", "(LM7/a;)V", "Ljp/tokyodisneyresort/portalapp/ui/main/map/card/CircleScaleImageView;", "targetView", "LM3/h;", "Landroid/graphics/drawable/Drawable;", "H", "(Ljp/tokyodisneyresort/portalapp/ui/main/map/card/CircleScaleImageView;)LM3/h;", "Lt7/z1;", "y", "Lt7/z1;", "binding", "", "value", "z", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "name", "A", "getLocationArea", "setLocationArea", "locationArea", "B", "getSponsor", "setSponsor", "sponsor", "Ljp/tokyodisneyresort/portalapp/ui/common/FacilityDetailTopView$a;", "C", "Ljp/tokyodisneyresort/portalapp/ui/common/FacilityDetailTopView$a;", "getImageData", "()Ljp/tokyodisneyresort/portalapp/ui/common/FacilityDetailTopView$a;", "setImageData", "(Ljp/tokyodisneyresort/portalapp/ui/common/FacilityDetailTopView$a;)V", "imageData", "D", "getThumbnail", "setThumbnail", "thumbnail", "E", "LM7/a;", "getFacility", "()LM7/a;", "setFacility", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FacilityDetailTopView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private String locationArea;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private String sponsor;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private FacilityDetailTopImageData imageData;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private String thumbnail;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private a facility;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final AbstractC5120z1 binding;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private String name;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView$a, reason: from toString */
    /* JADX INFO: compiled from: FacilityDetailTopView.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/FacilityDetailTopView$a;", "", "", "imageUrl", "", "noImageRes", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FacilityDetailTopImageData {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String imageUrl;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final Integer noImageRes;

        public FacilityDetailTopImageData(String str, Integer num) {
            this.imageUrl = str;
            this.noImageRes = num;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Integer getNoImageRes() {
            return this.noImageRes;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FacilityDetailTopImageData)) {
                return false;
            }
            FacilityDetailTopImageData facilityDetailTopImageData = (FacilityDetailTopImageData) other;
            return C4448t.a(this.imageUrl, facilityDetailTopImageData.imageUrl) && C4448t.a(this.noImageRes, facilityDetailTopImageData.noImageRes);
        }

        public int hashCode() {
            String str = this.imageUrl;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Integer num = this.noImageRes;
            return iHashCode + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            return "FacilityDetailTopImageData(imageUrl=" + this.imageUrl + ", noImageRes=" + this.noImageRes + ")";
        }
    }

    /* JADX INFO: compiled from: FacilityDetailTopView.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/common/FacilityDetailTopView$b", "LM3/h;", "Landroid/graphics/drawable/Drawable;", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "LN3/i;", "target", "", "isFirstResource", "d", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;LN3/i;Z)Z", "resource", "Lw3/a;", "dataSource", "a", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;LN3/i;Lw3/a;Z)Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements h<Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CircleScaleImageView f43285a;

        b(CircleScaleImageView circleScaleImageView) {
            this.f43285a = circleScaleImageView;
        }

        @Override // M3.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean b(Drawable resource, Object model, i<Drawable> target, p291w3.a dataSource, boolean isFirstResource) {
            C4448t.f(resource, "resource");
            C4448t.f(model, "model");
            C4448t.f(target, "target");
            C4448t.f(dataSource, "dataSource");
            this.f43285a.setScaleType(ImageView.ScaleType.CENTER_CROP);
            return false;
        }

        @Override // M3.h
        public boolean d(GlideException e10, Object model, i<Drawable> target, boolean isFirstResource) {
            C4448t.f(target, "target");
            this.f43285a.setScaleType(ImageView.ScaleType.CENTER);
            return false;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FacilityDetailTopView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    private final h<Drawable> H(CircleScaleImageView targetView) {
        return new b(targetView);
    }

    private final void setFacilityData(a facility) {
        AbstractC5120z1 abstractC5120z1 = this.binding;
        TextView textName = abstractC5120z1.f54418z;
        C4448t.e(textName, "textName");
        f1.j(textName, facility.getName());
        TextView textSponsor = abstractC5120z1.f54413A;
        C4448t.e(textSponsor, "textSponsor");
        f1.i(textSponsor, C5750w.j(facility), facility.Cd());
        TextView textLocationArea = abstractC5120z1.f54417y;
        C4448t.e(textLocationArea, "textLocationArea");
        Context context = getContext();
        C4448t.e(context, "getContext(...)");
        f1.j(textLocationArea, C5750w.h(facility, context));
        CircleScaleImageView image = abstractC5120z1.f54415w;
        C4448t.e(image, "image");
        String strG = C5750w.g(facility);
        int iF = C5750w.f(facility);
        CircleScaleImageView image2 = abstractC5120z1.f54415w;
        C4448t.e(image2, "image");
        K.i(image, strG, iF, H(image2), null, false, 24, null);
        CircleScaleImageView thumbnail = abstractC5120z1.f54414B;
        C4448t.e(thumbnail, "thumbnail");
        String strHh = facility.Hh();
        CircleScaleImageView thumbnail2 = abstractC5120z1.f54414B;
        C4448t.e(thumbnail2, "thumbnail");
        K.i(thumbnail, strHh, 0, H(thumbnail2), null, false, 24, null);
    }

    public final a getFacility() {
        return this.facility;
    }

    public final FacilityDetailTopImageData getImageData() {
        return this.imageData;
    }

    public final String getLocationArea() {
        return this.locationArea;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSponsor() {
        return this.sponsor;
    }

    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final void setFacility(a aVar) {
        this.facility = aVar;
        if (aVar != null) {
            setFacilityData(aVar);
        }
    }

    public final void setImageData(FacilityDetailTopImageData facilityDetailTopImageData) {
        this.imageData = facilityDetailTopImageData;
        if (facilityDetailTopImageData != null) {
            CircleScaleImageView image = this.binding.f54415w;
            C4448t.e(image, "image");
            String imageUrl = facilityDetailTopImageData.getImageUrl();
            Integer noImageRes = facilityDetailTopImageData.getNoImageRes();
            int iIntValue = noImageRes != null ? noImageRes.intValue() : 0;
            CircleScaleImageView image2 = this.binding.f54415w;
            C4448t.e(image2, "image");
            K.i(image, imageUrl, iIntValue, H(image2), null, false, 24, null);
        }
    }

    public final void setLocationArea(String str) {
        this.locationArea = str;
        TextView textLocationArea = this.binding.f54417y;
        C4448t.e(textLocationArea, "textLocationArea");
        f1.j(textLocationArea, this.locationArea);
    }

    public final void setName(String str) {
        this.name = str;
        TextView textName = this.binding.f54418z;
        C4448t.e(textName, "textName");
        f1.j(textName, this.name);
    }

    public final void setSponsor(String str) {
        this.sponsor = str;
        a aVar = this.facility;
        int iJ = aVar != null ? C5750w.j(aVar) : R$string.label_sponsor_presented_by;
        TextView textSponsor = this.binding.f54413A;
        C4448t.e(textSponsor, "textSponsor");
        f1.i(textSponsor, iJ, this.sponsor);
    }

    public final void setThumbnail(String str) {
        this.thumbnail = str;
        CircleScaleImageView thumbnail = this.binding.f54414B;
        C4448t.e(thumbnail, "thumbnail");
        String str2 = this.thumbnail;
        CircleScaleImageView thumbnail2 = this.binding.f54414B;
        C4448t.e(thumbnail2, "thumbnail");
        K.i(thumbnail, str2, 0, H(thumbnail2), null, false, 24, null);
    }

    public /* synthetic */ FacilityDetailTopView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacilityDetailTopView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.binding = (AbstractC5120z1) f.e(LayoutInflater.from(context), R$layout.custom_facility_detail_top, this, true);
    }
}
