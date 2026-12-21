package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.key;

import L7.EnumC1461v;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.densowave.qrdecodelib.BuildConfig;
import jp.tokyodisneyresort.portalapp.R$animator;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$drawable;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p311xa.R0;
import p314y0.e;

/* JADX INFO: compiled from: OnlineCheckInUnlockTutorialView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/key/OnlineCheckInUnlockTutorialView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "isLounge", "LL7/v;", "hotelCode", "Lza/G;", "c", "(ZLL7/v;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnlineCheckInUnlockTutorialView extends AppCompatImageView {

    /* JADX INFO: compiled from: OnlineCheckInUnlockTutorialView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45614a;

        static {
            int[] iArr = new int[EnumC1461v.values().length];
            try {
                iArr[EnumC1461v.DAH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1461v.DHM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1461v.TDH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC1461v.TSH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC1461v.DCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC1461v.FSH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f45614a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OnlineCheckInUnlockTutorialView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    public final void c(boolean isLounge, EnumC1461v hotelCode) {
        int i10;
        if (!isLounge) {
            switch (hotelCode == null ? -1 : a.f45614a[hotelCode.ordinal()]) {
                case BuildConfig.VERSION_CODE /* -1 */:
                case 1:
                    i10 = R$color.unlock_tutorial_dah_standard_color;
                    break;
                case 0:
                default:
                    throw new NoWhenBranchMatchedException();
                case 2:
                    i10 = R$color.unlock_tutorial_dhm_standard_color;
                    break;
                case 3:
                    i10 = R$color.unlock_tutorial_tdh_standard_color;
                    break;
                case 4:
                    i10 = R$color.unlock_tutorial_tsh_standard_color;
                    break;
                case 5:
                    i10 = R$color.unlock_tutorial_dch_standard_color;
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    i10 = R$color.unlock_tutorial_fsh_standard_color;
                    break;
            }
        } else {
            i10 = R$color.unlock_tutorial_vip_color;
        }
        Context context = getContext();
        C4448t.e(context, "getContext(...)");
        setColorFilter(R0.a(i10, context), PorterDuff.Mode.SRC_IN);
    }

    public /* synthetic */ OnlineCheckInUnlockTutorialView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnlineCheckInUnlockTutorialView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        setImageResource(R$drawable.oval);
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, R$animator.online_check_in_unlock_tutorial_anim);
        clearAnimation();
        animatorLoadAnimator.setTarget(this);
        animatorLoadAnimator.start();
    }
}
