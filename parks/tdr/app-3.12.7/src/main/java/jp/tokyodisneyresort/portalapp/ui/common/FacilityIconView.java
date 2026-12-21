package jp.tokyodisneyresort.portalapp.ui.common;

import L7.EnumC1456p;
import L7.N;
import M3.h;
import N3.i;
import R7.FastPassNonStandardInfoV2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.load.engine.GlideException;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import p128j9.f;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p311xa.K;
import p314y0.e;
import p337za.k;

/* JADX INFO: compiled from: FacilityIconView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0011\u001a\u00020\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0001\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001f\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u001b\u0010\"\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\u001bR\u001b\u0010%\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010\u001bR\u001b\u0010*\u001a\u00020&8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u0019\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/FacilityIconView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lj9/f;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "url", "LL7/N;", "parkType", "noImageRes", "Lza/G;", "K", "(Ljava/lang/String;LL7/N;I)V", "LR7/o;", "fastPassInfo", "setIconForFastPass", "(LR7/o;)V", "Landroid/widget/ImageView;", "y", "Lza/k;", "getFrameView", "()Landroid/widget/ImageView;", "frameView", "z", "getBackgroundView", "backgroundView", "A", "getSymbolView", "symbolView", "B", "getIconView", "iconView", "Landroid/widget/FrameLayout;", "C", "getIconContainer", "()Landroid/widget/FrameLayout;", "iconContainer", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FacilityIconView extends ConstraintLayout implements f {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final k symbolView;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private final k iconView;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private final k iconContainer;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final k frameView;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final k backgroundView;

    /* JADX INFO: compiled from: FacilityIconView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43291a;

        static {
            int[] iArr = new int[EnumC1456p.values().length];
            try {
                iArr[EnumC1456p.TODAY_FASTPASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1456p.TODAY_PREMIER_ACCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1456p.TODAY_PREMIER_ACCESS_AND_REFUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC1456p.FUTURE_FASTPASS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC1456p.FUTURE_PREMIER_ACCESS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC1456p.FUTURE_PREMIER_ACCESS_AND_REFUND.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC1456p.REFUND.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC1456p.REFUND_ENTERTAINMENT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC1456p.REFUND_OR_MULTIEXP_UNDECIDED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC1456p.MULTIEXP_USE_DECIDED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC1456p.REFUND_DECIDED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            f43291a = iArr;
        }
    }

    /* JADX INFO: compiled from: FacilityIconView.kt */
    @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J=\u0010\f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ9\u0010\u0010\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/common/FacilityIconView$b", "LM3/h;", "Landroid/graphics/drawable/Drawable;", "resource", "", "model", "LN3/i;", "target", "Lw3/a;", "dataSource", "", "isFirstResource", "a", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;LN3/i;Lw3/a;Z)Z", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "d", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;LN3/i;Z)Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements h<Drawable> {
        b() {
        }

        @Override // M3.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean b(Drawable resource, Object model, i<Drawable> target, p291w3.a dataSource, boolean isFirstResource) {
            C4448t.f(resource, "resource");
            C4448t.f(model, "model");
            C4448t.f(target, "target");
            C4448t.f(dataSource, "dataSource");
            FacilityIconView.this.getIconView().setVisibility(0);
            return false;
        }

        @Override // M3.h
        public boolean d(GlideException e10, Object model, i<Drawable> target, boolean isFirstResource) {
            C4448t.f(target, "target");
            FacilityIconView.this.getIconView().setVisibility(8);
            return true;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FacilityIconView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    private final ImageView getBackgroundView() {
        return (ImageView) this.backgroundView.getValue();
    }

    private final ImageView getFrameView() {
        return (ImageView) this.frameView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageView getIconView() {
        return (ImageView) this.iconView.getValue();
    }

    private final ImageView getSymbolView() {
        return (ImageView) this.symbolView.getValue();
    }

    public int I(N n10) {
        return f.a.a(this, n10);
    }

    public int J(N n10) {
        return f.a.b(this, n10);
    }

    public void K(String url, N parkType, int noImageRes) {
        getFrameView().setImageResource(I(parkType));
        getBackgroundView().setImageResource(J(parkType));
        getSymbolView().setImageResource(noImageRes);
        K.b(getIconView(), url, 0, new b(), false, 10, null);
    }

    public final FrameLayout getIconContainer() {
        return (FrameLayout) this.iconContainer.getValue();
    }

    public final void setIconForFastPass(FastPassNonStandardInfoV2 fastPassInfo) {
        int i10;
        int i11;
        C4448t.f(fastPassInfo, "fastPassInfo");
        EnumC1456p fastPassNonStandardType = fastPassInfo.getFastPassNonStandardType();
        switch (fastPassNonStandardType == null ? -1 : a.f43291a[fastPassNonStandardType.ordinal()]) {
            case 1:
                i10 = R$drawable.image_outside_todays;
                break;
            case 2:
            case 3:
                i10 = R$drawable.image_outside_todays_dpa;
                break;
            case 4:
                i10 = R$drawable.image_outside_laters;
                break;
            case 5:
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                i10 = R$drawable.image_outside_laters_dpa;
                break;
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
            case e.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
            case 10:
            case 11:
                i10 = R$drawable.image_outside_todays_refund_dpa;
                break;
            default:
                i10 = R$drawable.image_outside_todays;
                break;
        }
        EnumC1456p fastPassNonStandardType2 = fastPassInfo.getFastPassNonStandardType();
        switch (fastPassNonStandardType2 != null ? a.f43291a[fastPassNonStandardType2.ordinal()] : -1) {
            case 1:
                i11 = R$drawable.image_inside_todays;
                break;
            case 2:
            case 3:
                i11 = R$drawable.image_inside_todays_dpa;
                break;
            case 4:
                i11 = R$drawable.image_inside_laters;
                break;
            case 5:
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                i11 = R$drawable.image_inside_laters_dpa;
                break;
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
            case e.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
            case 10:
            case 11:
                i11 = R$drawable.image_inside_todays_refund_dpa;
                break;
            default:
                i11 = R$drawable.image_inside_todays;
                break;
        }
        getFrameView().setImageResource(i10);
        getIconView().setImageDrawable(null);
        getSymbolView().setImageResource(i11);
        getBackgroundView().setImageDrawable(null);
    }

    public /* synthetic */ FacilityIconView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacilityIconView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.frameView = C4382l.e(this, R$id.image_frame);
        this.backgroundView = C4382l.e(this, R$id.image_background);
        this.symbolView = C4382l.e(this, R$id.image_symbol);
        this.iconView = C4382l.e(this, R$id.image_icon);
        this.iconContainer = C4382l.e(this, R$id.icon_container);
        View.inflate(context, R$layout.custom_facility_icon, this);
    }
}
