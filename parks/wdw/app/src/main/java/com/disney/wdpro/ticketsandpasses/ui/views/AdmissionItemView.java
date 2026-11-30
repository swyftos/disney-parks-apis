package com.disney.wdpro.ticketsandpasses.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.support.util.p;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.databinding.AdmissionItemViewBinding;
import com.disney.wdpro.ticketsandpasses.utils.ViewExtensionsKt;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.util.AESDecryptionHandler;
import com.squareup.picasso.Picasso;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0081\u0001\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/ui/views/AdmissionItemView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "imageUrl", "Ljava/util/Date;", "arrivalDate", "description", "", "isRedeemed", "isMissed", "usedDateString", "usedDateIconString", "missedDateString", "missedDateIcon", "Lcom/disney/wdpro/commons/x;", "time", "", "setData", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/ticketsandpasses/ui/databinding/AdmissionItemViewBinding;", "binding", "Lcom/disney/wdpro/ticketsandpasses/ui/databinding/AdmissionItemViewBinding;", "tickets-and-passes-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
@SourceDebugExtension({"SMAP\nAdmissionItemView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdmissionItemView.kt\ncom/disney/wdpro/ticketsandpasses/ui/views/AdmissionItemView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,107:1\n1#2:108\n*E\n"})
public final class AdmissionItemView extends LinearLayout {

    @NotNull
    private AdmissionItemViewBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AdmissionItemView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ void setData$default(AdmissionItemView admissionItemView, String str, Date date, String str2, boolean z, boolean z2, String str3, String str4, String str5, String str6, x xVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            date = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        if ((i & 16) != 0) {
            z2 = false;
        }
        if ((i & 32) != 0) {
            str3 = null;
        }
        if ((i & 64) != 0) {
            str4 = null;
        }
        if ((i & AESDecryptionHandler.AUTHENTICATION_TAG_LENGTH) != 0) {
            str5 = null;
        }
        if ((i & 256) != 0) {
            str6 = null;
        }
        if ((i & 512) != 0) {
            xVar = null;
        }
        admissionItemView.setData(str, date, str2, z, z2, str3, str4, str5, str6, xVar);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0103  */
    public final void setData(@Nullable String imageUrl, @Nullable Date arrivalDate, @Nullable String description, boolean isRedeemed, boolean isMissed, @Nullable String usedDateString, @Nullable String usedDateIconString, @Nullable String missedDateString, @Nullable String missedDateIcon, @Nullable x time) {
        if (isMissed) {
            LinearLayout linearLayout = this.binding.admissionMissedDateMarker;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "admissionMissedDateMarker");
            ViewExtensionsKt.visible(linearLayout);
        }
        if (isRedeemed) {
            LinearLayout linearLayout2 = this.binding.admissionUsedDateMarker;
            Intrinsics.checkNotNullExpressionValue(linearLayout2, "admissionUsedDateMarker");
            ViewExtensionsKt.visible(linearLayout2);
        }
        AdmissionItemViewBinding admissionItemViewBinding = this.binding;
        if (isRedeemed || isMissed) {
            admissionItemViewBinding.admissionIcon.setAlpha(0.5f);
            admissionItemViewBinding.admissionArrivalDate.setTextColor(androidx.core.content.a.getColor(getContext(), R.color.hyperion_cool_gray_700));
            admissionItemViewBinding.admissionDescription.setTextColor(androidx.core.content.a.getColor(getContext(), R.color.hyperion_cool_gray_700));
        } else {
            admissionItemViewBinding.admissionIcon.setAlpha(1.0f);
            admissionItemViewBinding.admissionArrivalDate.setTextColor(androidx.core.content.a.getColor(getContext(), R.color.hyperion_slate_900));
            admissionItemViewBinding.admissionDescription.setTextColor(androidx.core.content.a.getColor(getContext(), R.color.hyperion_slate_900));
        }
        if (usedDateString != null) {
            this.binding.admissionUsedDateLabel.setText(usedDateString);
        } else {
            TextView textView = this.binding.admissionUsedDateLabel;
            Intrinsics.checkNotNullExpressionValue(textView, "admissionUsedDateLabel");
            ViewExtensionsKt.gone(textView);
        }
        if (usedDateIconString != null) {
            TextView textView2 = this.binding.admissionUsedDateIcon;
            textView2.setText(p.c(usedDateIconString, (String) null, 1, (Object) null));
            Intrinsics.checkNotNull(textView2);
            ViewExtensionsKt.visible(textView2);
        } else {
            TextView textView3 = this.binding.admissionUsedDateIcon;
            Intrinsics.checkNotNullExpressionValue(textView3, "admissionUsedDateIcon");
            ViewExtensionsKt.gone(textView3);
            Unit unit = Unit.INSTANCE;
        }
        if (missedDateString != null) {
            this.binding.admissionMissedDateLabel.setText(missedDateString);
        } else {
            TextView textView4 = this.binding.admissionMissedDateLabel;
            Intrinsics.checkNotNullExpressionValue(textView4, "admissionMissedDateLabel");
            ViewExtensionsKt.gone(textView4);
        }
        if (missedDateIcon != null) {
            TextView textView5 = this.binding.admissionMissedDateIcon;
            textView5.setText(p.c(missedDateIcon, (String) null, 1, (Object) null));
            Intrinsics.checkNotNull(textView5);
            ViewExtensionsKt.visible(textView5);
        } else {
            TextView textView6 = this.binding.admissionMissedDateIcon;
            Intrinsics.checkNotNullExpressionValue(textView6, "admissionMissedDateIcon");
            ViewExtensionsKt.gone(textView6);
            Unit unit2 = Unit.INSTANCE;
        }
        if (imageUrl == null) {
            ImageView imageView = this.binding.admissionIcon;
            Intrinsics.checkNotNullExpressionValue(imageView, "admissionIcon");
            ViewExtensionsKt.gone(imageView);
        } else {
            if (StringsKt.isBlank(imageUrl)) {
                imageUrl = null;
            }
            if (imageUrl != null) {
                ImageView imageView2 = this.binding.admissionIcon;
                Intrinsics.checkNotNull(imageView2);
                ViewExtensionsKt.visible(imageView2);
                Picasso.get().load(imageUrl).into(imageView2);
                if (imageView2 == null) {
                    ImageView imageView3 = this.binding.admissionIcon;
                    Intrinsics.checkNotNullExpressionValue(imageView3, "admissionIcon");
                    ViewExtensionsKt.gone(imageView3);
                }
            } else {
                ImageView imageView4 = this.binding.admissionIcon;
                Intrinsics.checkNotNullExpressionValue(imageView4, "admissionIcon");
                ViewExtensionsKt.gone(imageView4);
            }
        }
        if (arrivalDate != null) {
            String strH = time != null ? time.h(arrivalDate, "EEEE, MMMM d, yyyy") : null;
            TextView textView7 = this.binding.admissionArrivalDate;
            Intrinsics.checkNotNull(textView7);
            ViewExtensionsKt.visible(textView7);
            textView7.setText(strH);
        } else {
            TextView textView8 = this.binding.admissionArrivalDate;
            Intrinsics.checkNotNullExpressionValue(textView8, "admissionArrivalDate");
            ViewExtensionsKt.gone(textView8);
            Unit unit3 = Unit.INSTANCE;
        }
        if (description != null) {
            if (StringsKt.isBlank(description)) {
                description = null;
            }
            if (description != null) {
                TextView textView9 = this.binding.admissionDescription;
                Intrinsics.checkNotNull(textView9);
                ViewExtensionsKt.visible(textView9);
                textView9.setText(description);
                return;
            }
        }
        TextView textView10 = this.binding.admissionDescription;
        Intrinsics.checkNotNullExpressionValue(textView10, "admissionDescription");
        ViewExtensionsKt.gone(textView10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AdmissionItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AdmissionItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        AdmissionItemViewBinding admissionItemViewBindingInflate = AdmissionItemViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(admissionItemViewBindingInflate, "inflate(...)");
        this.binding = admissionItemViewBindingInflate;
    }

    public /* synthetic */ AdmissionItemView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
