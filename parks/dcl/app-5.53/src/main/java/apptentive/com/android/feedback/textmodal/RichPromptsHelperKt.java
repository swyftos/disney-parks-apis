package apptentive.com.android.feedback.textmodal;

import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RichPromptsHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0000\u001a\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0000\u001a\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\nH\u0000\u001a(\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0000\u001a\u0018\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\nH\u0000¨\u0006\u0016"}, d2 = {"getAdjustedDeviceDensity", "", "deviceDensity", "getAdjustedModalHeight", "", "maxModalHeight", "defaultModalHeight", "maxHeightPercentage", "getAlternateTextGravity", "scaleType", "Lapptentive/com/android/feedback/textmodal/LayoutOptions;", "getImageScaleTypeFromConfig", "Landroid/widget/ImageView$ScaleType;", "isWiderImage", "", "getLayoutParamsForTheImagePositioning", "Landroid/view/ViewGroup$LayoutParams;", "currentLayoutParams", "Landroid/widget/LinearLayout$LayoutParams;", "imageHeight", "getPaddingForTheImagePositioning", "paddingFromDimen", "apptentive-notes_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class RichPromptsHelperKt {

    /* JADX INFO: compiled from: RichPromptsHelper.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LayoutOptions.values().length];
            try {
                iArr[LayoutOptions.FULL_WIDTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LayoutOptions.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LayoutOptions.ALIGN_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LayoutOptions.ALIGN_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final float getAdjustedDeviceDensity(float f) {
        if (f <= 1.0f) {
            return 1.0f;
        }
        if (f <= 1.5d) {
            return 1.5f;
        }
        if (f <= 2.0f) {
            return 2.0f;
        }
        return f <= 3.0f ? 3.0f : 4.0f;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final int getAlternateTextGravity(LayoutOptions layoutOptions) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(layoutOptions, "scaleType");
        int i = WhenMappings.$EnumSwitchMapping$0[layoutOptions.ordinal()];
        if (i == 1 || i == 2) {
            return 17;
        }
        if (i == 3) {
            return 8388611;
        }
        if (i == 4) {
            return 8388613;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final int getAdjustedModalHeight(int i, int i2, int i3) {
        int i4 = ((i * i3) / 100) + ((int) (((double) i2) * 0.05d));
        return i2 > i4 ? i4 : i2;
    }

    public static final int getPaddingForTheImagePositioning(float f, LayoutOptions layoutOptions) {
        Intrinsics.checkNotNullParameter(layoutOptions, "scaleType");
        if (layoutOptions == LayoutOptions.FULL_WIDTH) {
            return 0;
        }
        return (int) f;
    }

    public static final ViewGroup.LayoutParams getLayoutParamsForTheImagePositioning(boolean z, LinearLayout.LayoutParams layoutParams, int i, LayoutOptions layoutOptions) {
        Intrinsics.checkNotNullParameter(layoutParams, "currentLayoutParams");
        Intrinsics.checkNotNullParameter(layoutOptions, "scaleType");
        if (layoutOptions == LayoutOptions.FULL_WIDTH || z) {
            layoutParams.width = -1;
            layoutParams.height = i;
            return layoutParams;
        }
        if (layoutOptions == LayoutOptions.CENTER) {
            layoutParams.gravity = 17;
            return layoutParams;
        }
        if (layoutOptions == LayoutOptions.ALIGN_LEFT) {
            layoutParams.gravity = 8388611;
            return layoutParams;
        }
        if (layoutOptions == LayoutOptions.ALIGN_RIGHT) {
            layoutParams.gravity = 8388613;
            return layoutParams;
        }
        layoutParams.gravity = 17;
        return layoutParams;
    }

    public static final ImageView.ScaleType getImageScaleTypeFromConfig(boolean z, LayoutOptions layoutOptions) {
        Intrinsics.checkNotNullParameter(layoutOptions, "scaleType");
        if (layoutOptions == LayoutOptions.FULL_WIDTH || z) {
            return ImageView.ScaleType.FIT_XY;
        }
        if (layoutOptions == LayoutOptions.CENTER) {
            return ImageView.ScaleType.CENTER_INSIDE;
        }
        if (layoutOptions == LayoutOptions.ALIGN_LEFT) {
            return ImageView.ScaleType.FIT_START;
        }
        return layoutOptions == LayoutOptions.ALIGN_RIGHT ? ImageView.ScaleType.FIT_END : ImageView.ScaleType.FIT_CENTER;
    }
}
