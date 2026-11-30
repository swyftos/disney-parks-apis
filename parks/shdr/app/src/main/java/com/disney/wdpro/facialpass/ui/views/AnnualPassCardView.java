package com.disney.wdpro.facialpass.ui.views;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.databinding.RealNameActivationCardLayoutBinding;
import com.disney.wdpro.facialpass.service.models.AnnualPass;
import com.disney.wdpro.facialpass.service.models.BaseProfileData;
import com.disney.wdpro.facialpass.service.models.PassActivateResult;
import com.disney.wdpro.support.myplanservice.AnnualPassType;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J.\u0010\u0011\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0010J\u0010\u0010\u0011\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\b\u0010\u0019\u001a\u00020\rH\u0002J,\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00102\u0006\u0010 \u001a\u00020!H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/disney/wdpro/facialpass/ui/views/AnnualPassCardView;", "Landroidx/cardview/widget/CardView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "viewBinding", "Lcom/disney/wdpro/facialpass/databinding/RealNameActivationCardLayoutBinding;", "GUEST_END_NUMBER_LENGTH", "", "initLayout", "", "changeUserName", "userName", "", "setCardInfo", "annualPass", "Lcom/disney/wdpro/facialpass/service/models/AnnualPass;", "cardHeadBgUrl", "cardFootBgUrl", "contentColor", "result", "Lcom/disney/wdpro/facialpass/service/models/PassActivateResult;", "resetPassDetailMargin", "showCardBackGround", "isHeadType", "", "annualPassType", "Lcom/disney/wdpro/support/myplanservice/AnnualPassType;", "url", "imageView", "Landroid/widget/ImageView;", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AnnualPassCardView extends CardView {
    private final int GUEST_END_NUMBER_LENGTH;
    private RealNameActivationCardLayoutBinding viewBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnualPassCardView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.GUEST_END_NUMBER_LENGTH = 4;
        initLayout();
    }

    private final void initLayout() {
        this.viewBinding = RealNameActivationCardLayoutBinding.inflate(LayoutInflater.from(getContext()), this, true);
    }

    private final void resetPassDetailMargin() {
        RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding = this.viewBinding;
        RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding2 = null;
        if (realNameActivationCardLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            realNameActivationCardLayoutBinding = null;
        }
        ViewGroup.LayoutParams layoutParams = realNameActivationCardLayoutBinding.passDetailTextView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(0, 0, 0, 0);
        RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding3 = this.viewBinding;
        if (realNameActivationCardLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            realNameActivationCardLayoutBinding2 = realNameActivationCardLayoutBinding3;
        }
        realNameActivationCardLayoutBinding2.passDetailTextView.setLayoutParams(marginLayoutParams);
    }

    private final void showCardBackGround(boolean isHeadType, AnnualPassType annualPassType, String url, ImageView imageView) {
        if (!TextUtils.isEmpty(url)) {
            Intrinsics.checkNotNull(Glide.with(getContext()).load(url).apply((BaseRequestOptions<?>) RequestOptions.placeholderOf(isHeadType ? R.drawable.pass_default_bg : R.drawable.pass_default_bottom_bg)).apply((BaseRequestOptions<?>) RequestOptions.errorOf(isHeadType ? R.drawable.pass_default_bg : R.drawable.pass_default_bottom_bg)).into(imageView));
        } else if (annualPassType != null) {
            imageView.setImageResource(annualPassType.getDefaultBackgroundRes());
        }
    }

    public final void changeUserName(String userName) {
        RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding = this.viewBinding;
        if (realNameActivationCardLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            realNameActivationCardLayoutBinding = null;
        }
        realNameActivationCardLayoutBinding.passUserNameTextView.setText(userName);
    }

    public final void setCardInfo(AnnualPass annualPass, String cardHeadBgUrl, String cardFootBgUrl, String contentColor) {
        RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding = null;
        if (annualPass != null) {
            RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding2 = this.viewBinding;
            if (realNameActivationCardLayoutBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                realNameActivationCardLayoutBinding2 = null;
            }
            realNameActivationCardLayoutBinding2.passDetailTextView.setText(annualPass.getPassName() + " - " + annualPass.getAgeGroupName());
            RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding3 = this.viewBinding;
            if (realNameActivationCardLayoutBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                realNameActivationCardLayoutBinding3 = null;
            }
            TextView textView = realNameActivationCardLayoutBinding3.confirmationIdTextView;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = getContext().getString(R.string.facial_confirmation_id);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{annualPass.getVisualId()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
            RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding4 = this.viewBinding;
            if (realNameActivationCardLayoutBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                realNameActivationCardLayoutBinding4 = null;
            }
            realNameActivationCardLayoutBinding4.passDateTextView.setText(annualPass.getValidDate());
            RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding5 = this.viewBinding;
            if (realNameActivationCardLayoutBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                realNameActivationCardLayoutBinding5 = null;
            }
            realNameActivationCardLayoutBinding5.passUserNameTextView.setText(annualPass.getMaskedUserName());
            RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding6 = this.viewBinding;
            if (realNameActivationCardLayoutBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                realNameActivationCardLayoutBinding6 = null;
            }
            realNameActivationCardLayoutBinding6.passIdCardTextView.setText(annualPass.getMaskedIdNumber());
            AnnualPassType.Companion companion = AnnualPassType.INSTANCE;
            String productId = annualPass.getProductId();
            Intrinsics.checkNotNullExpressionValue(productId, "getProductId(...)");
            AnnualPassType annualPassTypeValueForFacialPass = companion.valueForFacialPass(productId);
            RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding7 = this.viewBinding;
            if (realNameActivationCardLayoutBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                realNameActivationCardLayoutBinding7 = null;
            }
            ImageView cardHeadImageView = realNameActivationCardLayoutBinding7.cardHeadImageView;
            Intrinsics.checkNotNullExpressionValue(cardHeadImageView, "cardHeadImageView");
            showCardBackGround(true, annualPassTypeValueForFacialPass, cardHeadBgUrl, cardHeadImageView);
            RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding8 = this.viewBinding;
            if (realNameActivationCardLayoutBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                realNameActivationCardLayoutBinding8 = null;
            }
            ImageView cardFootImageView = realNameActivationCardLayoutBinding8.cardFootImageView;
            Intrinsics.checkNotNullExpressionValue(cardFootImageView, "cardFootImageView");
            showCardBackGround(false, annualPassTypeValueForFacialPass, cardFootBgUrl, cardFootImageView);
        }
        if (contentColor != null) {
            RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding9 = this.viewBinding;
            if (realNameActivationCardLayoutBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                realNameActivationCardLayoutBinding9 = null;
            }
            realNameActivationCardLayoutBinding9.passDetailTextView.setTextColor(Color.parseColor(contentColor));
            RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding10 = this.viewBinding;
            if (realNameActivationCardLayoutBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                realNameActivationCardLayoutBinding = realNameActivationCardLayoutBinding10;
            }
            realNameActivationCardLayoutBinding.confirmationIdTextView.setTextColor(Color.parseColor(contentColor));
        }
    }

    public final void setCardInfo(PassActivateResult result) {
        resetPassDetailMargin();
        if (result != null) {
            AnnualPass annualPass = result.getAnnualPass();
            RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding = null;
            if (annualPass != null) {
                RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding2 = this.viewBinding;
                if (realNameActivationCardLayoutBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    realNameActivationCardLayoutBinding2 = null;
                }
                realNameActivationCardLayoutBinding2.cardTitleTextView.setText(annualPass.getPassName() + " - " + annualPass.getAgeGroupName());
                RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding3 = this.viewBinding;
                if (realNameActivationCardLayoutBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    realNameActivationCardLayoutBinding3 = null;
                }
                TextView textView = realNameActivationCardLayoutBinding3.passDetailTextView;
                BaseProfileData profileData = result.getProfileData();
                textView.setText(profileData != null ? profileData.getName() : null);
                String string = getResources().getString(R.string.id_ending_in);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding4 = this.viewBinding;
                if (realNameActivationCardLayoutBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    realNameActivationCardLayoutBinding4 = null;
                }
                realNameActivationCardLayoutBinding4.confirmationIdTextView.setText(string + ": " + result.getGuestEndNumber(this.GUEST_END_NUMBER_LENGTH));
                RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding5 = this.viewBinding;
                if (realNameActivationCardLayoutBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    realNameActivationCardLayoutBinding5 = null;
                }
                realNameActivationCardLayoutBinding5.passDateTextView.setText(annualPass.getValidDate());
                RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding6 = this.viewBinding;
                if (realNameActivationCardLayoutBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    realNameActivationCardLayoutBinding6 = null;
                }
                realNameActivationCardLayoutBinding6.passUserSecondTitle.setText(getResources().getText(R.string.comfirmation_id));
                RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding7 = this.viewBinding;
                if (realNameActivationCardLayoutBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    realNameActivationCardLayoutBinding7 = null;
                }
                realNameActivationCardLayoutBinding7.passUserNameTextView.setText(annualPass.getVisualId());
                RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding8 = this.viewBinding;
                if (realNameActivationCardLayoutBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    realNameActivationCardLayoutBinding8 = null;
                }
                realNameActivationCardLayoutBinding8.passThirdTitleTextView.setText(getResources().getString(R.string.more_info_label));
                RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding9 = this.viewBinding;
                if (realNameActivationCardLayoutBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    realNameActivationCardLayoutBinding9 = null;
                }
                realNameActivationCardLayoutBinding9.passIdCardTextView.setText(getResources().getString(R.string.active_pass_more_info));
                RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding10 = this.viewBinding;
                if (realNameActivationCardLayoutBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    realNameActivationCardLayoutBinding10 = null;
                }
                realNameActivationCardLayoutBinding10.passIdCardTextView.setTextAppearance(com.disney.wdpro.support.R.style.TextAppearance_Mulan_Button);
                RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding11 = this.viewBinding;
                if (realNameActivationCardLayoutBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    realNameActivationCardLayoutBinding11 = null;
                }
                realNameActivationCardLayoutBinding11.passIdCardTextView.setTextSize(0, getContext().getResources().getDimension(com.disney.wdpro.support.R.dimen.font_size_12));
                AnnualPassType.Companion companion = AnnualPassType.INSTANCE;
                String productId = annualPass.getProductId();
                Intrinsics.checkNotNullExpressionValue(productId, "getProductId(...)");
                AnnualPassType annualPassTypeValueForFacialPass = companion.valueForFacialPass(productId);
                String cardHeadBgUrl = result.getCardHeadBgUrl();
                RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding12 = this.viewBinding;
                if (realNameActivationCardLayoutBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    realNameActivationCardLayoutBinding12 = null;
                }
                ImageView cardHeadImageView = realNameActivationCardLayoutBinding12.cardHeadImageView;
                Intrinsics.checkNotNullExpressionValue(cardHeadImageView, "cardHeadImageView");
                showCardBackGround(true, annualPassTypeValueForFacialPass, cardHeadBgUrl, cardHeadImageView);
                String cardFootBgUrl = result.getCardFootBgUrl();
                RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding13 = this.viewBinding;
                if (realNameActivationCardLayoutBinding13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    realNameActivationCardLayoutBinding13 = null;
                }
                ImageView cardFootImageView = realNameActivationCardLayoutBinding13.cardFootImageView;
                Intrinsics.checkNotNullExpressionValue(cardFootImageView, "cardFootImageView");
                showCardBackGround(false, annualPassTypeValueForFacialPass, cardFootBgUrl, cardFootImageView);
            }
            String contentColor = result.getContentColor();
            if (contentColor != null) {
                RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding14 = this.viewBinding;
                if (realNameActivationCardLayoutBinding14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    realNameActivationCardLayoutBinding14 = null;
                }
                realNameActivationCardLayoutBinding14.cardTitleTextView.setTextColor(Color.parseColor(contentColor));
                RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding15 = this.viewBinding;
                if (realNameActivationCardLayoutBinding15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    realNameActivationCardLayoutBinding15 = null;
                }
                realNameActivationCardLayoutBinding15.passDetailTextView.setTextColor(Color.parseColor(contentColor));
                RealNameActivationCardLayoutBinding realNameActivationCardLayoutBinding16 = this.viewBinding;
                if (realNameActivationCardLayoutBinding16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                } else {
                    realNameActivationCardLayoutBinding = realNameActivationCardLayoutBinding16;
                }
                realNameActivationCardLayoutBinding.confirmationIdTextView.setTextColor(Color.parseColor(contentColor));
            }
        }
    }
}
