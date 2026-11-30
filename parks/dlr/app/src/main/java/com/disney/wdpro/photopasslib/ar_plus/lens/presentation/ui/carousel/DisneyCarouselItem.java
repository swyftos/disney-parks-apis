package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.carousel;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.j;
import com.bumptech.glide.k;
import com.disney.media.ar.plus.model.DisneyLens;
import com.disney.media.ar.plus.model.common.ARPlusText;
import com.disney.wdpro.photopasscommons.ext.r;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.custom.ViewScale;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.extentions.ViewKt;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.snap.camerakit.lenses.LensesComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\u001e\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010 \u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b \u0010\u001fJ\u0015\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$R\u0016\u0010%\u001a\u00020\u00018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010)R\u0016\u0010+\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010)R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u0010.R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u00100¨\u00061"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/carousel/DisneyCarouselItem;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/custom/ViewScale;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "setUpView", "()V", "", "lensLabel", "", "position", "totalCount", "", "isSelected", "accessibilityDescription", "(Ljava/lang/String;IIZ)Ljava/lang/String;", "lensPositionAccessibility", "(II)Ljava/lang/String;", "Landroid/view/View$OnClickListener;", "l", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "Lyk/a;", "disneyCarouselLens", "setLensInfo", "(Lyk/a;)V", "updateContentDescription", "(IIZ)V", "setLensDefault", "", "alpha", "updateAlpha", "(F)V", "viewScale", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/custom/ViewScale;", "Landroid/widget/ImageView;", "lensIcon", "Landroid/widget/ImageView;", "locationIcon", "premiumIcon", "Landroid/view/View;", "defaultView", "Landroid/view/View;", "defaultBorder", "Lyk/a;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DisneyCarouselItem extends ViewScale {
    public static final int $stable = 8;
    private View defaultBorder;
    private View defaultView;
    private yk.a disneyCarouselLens;
    private ImageView lensIcon;
    private ImageView locationIcon;
    private ImageView premiumIcon;
    private ViewScale viewScale;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DisneyCarouselItem(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        addView(LayoutInflater.from(context).inflate(R.layout.item_lens_carousel, (ViewGroup) this, false));
        setUpView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String accessibilityDescription(String lensLabel, int position, int totalCount, boolean isSelected) {
        String str;
        if (isSelected) {
            str = Constants.WHITE_SPACE_STRING + PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getContext().getString(R.string.selected_accessibility));
        } else {
            str = "";
        }
        return lensLabel + str + Constants.WHITE_SPACE_STRING + lensPositionAccessibility(position, totalCount);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String lensPositionAccessibility(int position, int totalCount) {
        String string = getContext().getString(R.string.lenses_position_accessibility, Integer.valueOf(position + 1), Integer.valueOf(totalCount));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setUpView() {
        Object objFindViewById = findViewById(R.id.disney_scale_item);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.viewScale = (ViewScale) objFindViewById;
        View viewFindViewById = findViewById(R.id.disney_lens_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.lensIcon = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.disney_location_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.locationIcon = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.disney_lens_default);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.defaultView = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.disney_lens_default_border);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.defaultBorder = viewFindViewById4;
        ConstraintLayout constraintLayout = this.viewScale;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewScale");
            constraintLayout = null;
        }
        ViewKt.setAccessibilityRoleDescription(constraintLayout, Button.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.view.View, com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.carousel.DisneyCarouselItem] */
    public final void setLensDefault(int position, int totalCount, boolean isSelected) {
        View view;
        ImageView imageView;
        View view2 = this.defaultView;
        ?? r1 = 0;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultView");
            view = null;
        } else {
            view = view2;
        }
        r.g(view, false, 0L, 3, (Object) null);
        ImageView imageView2 = this.locationIcon;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationIcon");
            imageView = null;
        } else {
            imageView = imageView2;
        }
        r.d(imageView, false, 0L, 3, (Object) null);
        ViewScale viewScale = this.viewScale;
        if (viewScale == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewScale");
            viewScale = null;
        }
        viewScale.setScaleBoth(1.0f);
        ImageView imageView3 = this.lensIcon;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lensIcon");
            imageView3 = null;
        }
        imageView3.setImageDrawable(null);
        String strAsPhotoPassGlueText = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getContext().getString(R.string.ar_plus_disney_lenses_default_accessibility));
        ViewScale viewScale2 = this.viewScale;
        if (viewScale2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewScale");
        } else {
            r1 = viewScale2;
        }
        r1.setContentDescription(accessibilityDescription(strAsPhotoPassGlueText, position, totalCount, isSelected));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setLensInfo(@NotNull yk.a disneyCarouselLens) {
        String iconUri;
        Intrinsics.checkNotNullParameter(disneyCarouselLens, "disneyCarouselLens");
        this.disneyCarouselLens = disneyCarouselLens;
        View view = this.defaultView;
        ImageView imageView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultView");
            view = null;
        }
        r.e(view, disneyCarouselLens.a());
        LensesComponent.Lens lensC = disneyCarouselLens.c();
        if (lensC != null && (iconUri = lensC.getIconUri()) != null && iconUri.length() != 0) {
            k kVarU = com.bumptech.glide.b.u(this);
            DisneyLens disneyLensB = disneyCarouselLens.b();
            j jVarI = kVarU.l(disneyLensB != null ? disneyLensB.b() : null).Y(R.drawable.ic_lens_ring).i(R.drawable.ic_lens_ring);
            ImageView imageView2 = this.lensIcon;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lensIcon");
                imageView2 = null;
            }
            jVarI.D0(imageView2);
        }
        ViewScale viewScale = this.viewScale;
        if (viewScale == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewScale");
            viewScale = null;
        }
        viewScale.setScaleBoth(1.0f);
        DisneyLens disneyLensB2 = disneyCarouselLens.b();
        if (disneyLensB2 != null) {
            ImageView imageView3 = this.locationIcon;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationIcon");
            } else {
                imageView = imageView3;
            }
            r.e(imageView, disneyLensB2.e().a());
        }
    }

    public void setOnClickListener(@Nullable View.OnClickListener l) {
        ConstraintLayout constraintLayout = this.viewScale;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewScale");
            constraintLayout = null;
        }
        constraintLayout.setOnClickListener(l);
    }

    public final void updateAlpha(float alpha) {
        yk.a aVar = this.disneyCarouselLens;
        if (aVar != null) {
            View view = null;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselLens");
                aVar = null;
            }
            DisneyLens disneyLensB = aVar.b();
            if (disneyLensB != null && disneyLensB.e().a()) {
                ImageView imageView = this.locationIcon;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("locationIcon");
                    imageView = null;
                }
                imageView.setAlpha(alpha);
            }
            yk.a aVar2 = this.disneyCarouselLens;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselLens");
                aVar2 = null;
            }
            if (aVar2.a()) {
                View view2 = this.defaultBorder;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("defaultBorder");
                } else {
                    view = view2;
                }
                view.setAlpha(alpha);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View] */
    public final void updateContentDescription(int position, int totalCount, boolean isSelected) {
        String strA;
        ARPlusText aRPlusTextG;
        yk.a aVar = this.disneyCarouselLens;
        if (aVar == null) {
            return;
        }
        ?? r1 = 0;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disneyCarouselLens");
            aVar = null;
        }
        DisneyLens disneyLensB = aVar.b();
        if (disneyLensB == null || (aRPlusTextG = disneyLensB.g()) == null || (strA = aRPlusTextG.a()) == null) {
            strA = "";
        }
        ViewScale viewScale = this.viewScale;
        if (viewScale == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewScale");
        } else {
            r1 = viewScale;
        }
        r1.setContentDescription(accessibilityDescription(strA, position, totalCount, isSelected));
    }

    public /* synthetic */ DisneyCarouselItem(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }
}
