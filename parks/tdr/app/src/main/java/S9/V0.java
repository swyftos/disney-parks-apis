package S9;

import android.content.Context;
import android.graphics.ColorFilter;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.common.OlcCheckBox;
import jp.tokyodisneyresort.portalapp.utils.C1274c0;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: PhotoThumbnailView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0017\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010 R\u001b\u0010$\u001a\u00020\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0014\u001a\u0004\b#\u0010 ¨\u0006%"}, d2 = {"LS9/V0;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "y", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "id", "Landroid/widget/ImageView;", "z", "Lza/k;", "getThumbnail", "()Landroid/widget/ImageView;", "thumbnail", "Ljp/tokyodisneyresort/portalapp/ui/common/OlcCheckBox;", "A", "getCheckBox", "()Ljp/tokyodisneyresort/portalapp/ui/common/OlcCheckBox;", "checkBox", "Landroid/widget/TextView;", "B", "getPurchasedText", "()Landroid/widget/TextView;", "purchasedText", "C", "getDiscardedPhotoText", "discardedPhotoText", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class V0 extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final p079za.k checkBox;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final p079za.k purchasedText;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final p079za.k discardedPhotoText;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public String id;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final p079za.k thumbnail;

    public /* synthetic */ V0(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G H(V0 v0, Context context, boolean z) {
        if (z) {
            v0.getThumbnail().setColorFilter(U7.P0.a(R.color.black_alpha30, context));
        } else {
            v0.getThumbnail().setColorFilter((ColorFilter) null);
        }
        return p079za.G.a;
    }

    public final OlcCheckBox getCheckBox() {
        return (OlcCheckBox) this.checkBox.getValue();
    }

    public final TextView getDiscardedPhotoText() {
        return (TextView) this.discardedPhotoText.getValue();
    }

    public final String getId() {
        String str = this.id;
        if (str != null) {
            return str;
        }
        C1346t.w("id");
        return null;
    }

    public final TextView getPurchasedText() {
        return (TextView) this.purchasedText.getValue();
    }

    public final ImageView getThumbnail() {
        return (ImageView) this.thumbnail.getValue();
    }

    public final void setId(String str) {
        C1346t.f(str, "<set-?>");
        this.id = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public V0(final Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.thumbnail = C1287j.e(this, R.id.thumbnail);
        this.checkBox = C1287j.e(this, R.id.check_box);
        this.purchasedText = C1287j.e(this, R.id.purchased_text);
        this.discardedPhotoText = C1287j.e(this, R.id.discarded_photo_text);
        View.inflate(context, R.layout.view_photo_thumbnail, this);
        getCheckBox().setOnCheckedChanged(new Ka.l() { // from class: S9.U0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return V0.H(this.a, context, ((Boolean) obj).booleanValue());
            }
        });
        if (C1274c0.a.c()) {
            getPurchasedText().setWidth(U7.P0.c(R.dimen.size_60_dp, context));
        } else {
            getPurchasedText().setWidth(U7.P0.c(R.dimen.size_86_dp, context));
        }
    }
}
