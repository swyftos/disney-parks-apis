package jp.tokyodisneyresort.portalapp.ui.common;

import N3.h;
import O3.i;
import P7.a;
import U7.C1952v;
import U7.J;
import U7.d1;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.f;
import com.bumptech.glide.load.engine.GlideException;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.main.map.card.CircleScaleImageView;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import x7.B1;

/* JADX INFO: compiled from: FacilityDetailTopView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001:\u0001;B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R.\u0010!\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R.\u0010%\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R.\u0010)\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010\u001e\"\u0004\b(\u0010 R.\u00101\u001a\u0004\u0018\u00010*2\b\u0010\u001a\u001a\u0004\u0018\u00010*8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R.\u00105\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\u001c\u001a\u0004\b3\u0010\u001e\"\u0004\b4\u0010 R.\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010\u000e¨\u0006<"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/FacilityDetailTopView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LP7/a;", "facility", "Lza/G;", "setFacilityData", "(LP7/a;)V", "Ljp/tokyodisneyresort/portalapp/ui/main/map/card/CircleScaleImageView;", "targetView", "LN3/h;", "Landroid/graphics/drawable/Drawable;", "G", "(Ljp/tokyodisneyresort/portalapp/ui/main/map/card/CircleScaleImageView;)LN3/h;", "Lx7/B1;", "y", "Lx7/B1;", "binding", "", "value", "z", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "name", "A", "getLocationArea", "setLocationArea", "locationArea", "B", "getSponsor", "setSponsor", "sponsor", "Ljp/tokyodisneyresort/portalapp/ui/common/FacilityDetailTopView$a;", "C", "Ljp/tokyodisneyresort/portalapp/ui/common/FacilityDetailTopView$a;", "getImageData", "()Ljp/tokyodisneyresort/portalapp/ui/common/FacilityDetailTopView$a;", "setImageData", "(Ljp/tokyodisneyresort/portalapp/ui/common/FacilityDetailTopView$a;)V", "imageData", "D", "getThumbnail", "setThumbnail", "thumbnail", "E", "LP7/a;", "getFacility", "()LP7/a;", "setFacility", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class FacilityDetailTopView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private String locationArea;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private String sponsor;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private FacilityDetailTopImageData imageData;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private String thumbnail;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private a facility;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final B1 binding;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private String name;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView$a, reason: from toString */
    /* JADX INFO: compiled from: FacilityDetailTopView.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/FacilityDetailTopView$a;", "", "", "imageUrl", "", "noImageRes", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class FacilityDetailTopImageData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String imageUrl;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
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
            return C1346t.a(this.imageUrl, facilityDetailTopImageData.imageUrl) && C1346t.a(this.noImageRes, facilityDetailTopImageData.noImageRes);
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
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/common/FacilityDetailTopView$b", "LN3/h;", "Landroid/graphics/drawable/Drawable;", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "LO3/i;", "target", "", "isFirstResource", "k", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;LO3/i;Z)Z", "resource", "Lx3/a;", "dataSource", "a", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;LO3/i;Lx3/a;Z)Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements h<Drawable> {
        final /* synthetic */ CircleScaleImageView a;

        b(CircleScaleImageView circleScaleImageView) {
            this.a = circleScaleImageView;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean f(Drawable resource, Object model, i<Drawable> target, x3.a dataSource, boolean isFirstResource) {
            C1346t.f(resource, "resource");
            C1346t.f(model, "model");
            C1346t.f(target, "target");
            C1346t.f(dataSource, "dataSource");
            this.a.setScaleType(ImageView.ScaleType.CENTER_CROP);
            return false;
        }

        public boolean k(GlideException e, Object model, i<Drawable> target, boolean isFirstResource) {
            C1346t.f(target, "target");
            this.a.setScaleType(ImageView.ScaleType.CENTER);
            return false;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FacilityDetailTopView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    private final h<Drawable> G(CircleScaleImageView targetView) {
        return new b(targetView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setFacilityData(a facility) {
        B1 b1 = this.binding;
        TextView textName = b1.z;
        C1346t.e(textName, "textName");
        d1.j(textName, facility.getName());
        TextView textSponsor = b1.A;
        C1346t.e(textSponsor, "textSponsor");
        d1.i(textSponsor, C1952v.j(facility), facility.od());
        TextView textLocationArea = b1.y;
        C1346t.e(textLocationArea, "textLocationArea");
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        d1.j(textLocationArea, C1952v.h(facility, context));
        AppCompatImageView image = b1.w;
        C1346t.e(image, "image");
        String strG = C1952v.g(facility);
        int iF = C1952v.f(facility);
        CircleScaleImageView image2 = b1.w;
        C1346t.e(image2, "image");
        J.i(image, strG, iF, G(image2), null, false, 24, null);
        AppCompatImageView thumbnail = b1.B;
        C1346t.e(thumbnail, "thumbnail");
        String strMh = facility.mh();
        CircleScaleImageView thumbnail2 = b1.B;
        C1346t.e(thumbnail2, "thumbnail");
        J.i(thumbnail, strMh, 0, G(thumbnail2), null, false, 24, null);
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
            AppCompatImageView image = this.binding.w;
            C1346t.e(image, "image");
            String imageUrl = facilityDetailTopImageData.getImageUrl();
            Integer noImageRes = facilityDetailTopImageData.getNoImageRes();
            int iIntValue = noImageRes != null ? noImageRes.intValue() : 0;
            CircleScaleImageView image2 = this.binding.w;
            C1346t.e(image2, "image");
            J.i(image, imageUrl, iIntValue, G(image2), null, false, 24, null);
        }
    }

    public final void setLocationArea(String str) {
        this.locationArea = str;
        TextView textLocationArea = this.binding.y;
        C1346t.e(textLocationArea, "textLocationArea");
        d1.j(textLocationArea, this.locationArea);
    }

    public final void setName(String str) {
        this.name = str;
        TextView textName = this.binding.z;
        C1346t.e(textName, "textName");
        d1.j(textName, this.name);
    }

    public final void setSponsor(String str) {
        this.sponsor = str;
        a aVar = this.facility;
        int iJ = aVar != null ? C1952v.j(aVar) : R.string.label_sponsor_presented_by;
        TextView textSponsor = this.binding.A;
        C1346t.e(textSponsor, "textSponsor");
        d1.i(textSponsor, iJ, this.sponsor);
    }

    public final void setThumbnail(String str) {
        this.thumbnail = str;
        AppCompatImageView thumbnail = this.binding.B;
        C1346t.e(thumbnail, "thumbnail");
        String str2 = this.thumbnail;
        CircleScaleImageView thumbnail2 = this.binding.B;
        C1346t.e(thumbnail2, "thumbnail");
        J.i(thumbnail, str2, 0, G(thumbnail2), null, false, 24, null);
    }

    public /* synthetic */ FacilityDetailTopView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FacilityDetailTopView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.binding = f.e(LayoutInflater.from(context), R.layout.custom_facility_detail_top, this, true);
    }
}
