package R9;

import android.content.Context;
import android.graphics.ColorFilter;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$dimen;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcCheckBox;
import jp.tokyodisneyresort.portalapp.utils.C4369e0;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: PhotoThumbnailView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0017\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010 R\u001b\u0010$\u001a\u00020\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0014\u001a\u0004\b#\u0010 ¨\u0006%"}, d2 = {"LR9/V0;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "y", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "id", "Landroid/widget/ImageView;", "z", "Lza/k;", "getThumbnail", "()Landroid/widget/ImageView;", "thumbnail", "Ljp/tokyodisneyresort/portalapp/ui/common/OlcCheckBox;", "A", "getCheckBox", "()Ljp/tokyodisneyresort/portalapp/ui/common/OlcCheckBox;", "checkBox", "Landroid/widget/TextView;", "B", "getPurchasedText", "()Landroid/widget/TextView;", "purchasedText", "C", "getDiscardedPhotoText", "discardedPhotoText", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class V0 extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final p337za.k checkBox;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private final p337za.k purchasedText;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private final p337za.k discardedPhotoText;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public String id;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final p337za.k thumbnail;

    public /* synthetic */ V0(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G I(V0 v10, Context context, boolean z10) {
        if (z10) {
            v10.getThumbnail().setColorFilter(p311xa.R0.a(R$color.black_alpha30, context));
        } else {
            v10.getThumbnail().setColorFilter((ColorFilter) null);
        }
        return p337za.G.f62060a;
    }

    public final OlcCheckBox getCheckBox() {
        return (OlcCheckBox) this.checkBox.getValue();
    }

    public final TextView getDiscardedPhotoText() {
        return (TextView) this.discardedPhotoText.getValue();
    }

    @Override // android.view.View
    public final String getId() {
        String str = this.id;
        if (str != null) {
            return str;
        }
        C4448t.w("id");
        return null;
    }

    public final TextView getPurchasedText() {
        return (TextView) this.purchasedText.getValue();
    }

    public final ImageView getThumbnail() {
        return (ImageView) this.thumbnail.getValue();
    }

    public final void setId(String str) {
        C4448t.f(str, "<set-?>");
        this.id = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V0(final Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.thumbnail = C4382l.e(this, R$id.thumbnail);
        this.checkBox = C4382l.e(this, R$id.check_box);
        this.purchasedText = C4382l.e(this, R$id.purchased_text);
        this.discardedPhotoText = C4382l.e(this, R$id.discarded_photo_text);
        View.inflate(context, R$layout.view_photo_thumbnail, this);
        getCheckBox().setOnCheckedChanged(new Ka.l() { // from class: R9.U0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return V0.I(this.f10856a, context, ((Boolean) obj).booleanValue());
            }
        });
        if (C4369e0.f46862a.c()) {
            getPurchasedText().setWidth(p311xa.R0.c(R$dimen.size_60_dp, context));
        } else {
            getPurchasedText().setWidth(p311xa.R0.c(R$dimen.size_86_dp, context));
        }
    }
}
