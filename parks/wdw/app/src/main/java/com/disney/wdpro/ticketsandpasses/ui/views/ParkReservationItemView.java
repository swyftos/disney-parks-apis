package com.disney.wdpro.ticketsandpasses.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.support.util.p;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.util.AESDecryptionHandler;
import com.squareup.picasso.Picasso;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B)\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ8\u0010\u0011\u001a\u00020\u000f\"\u0004\b\u0000\u0010\n2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00018\u00002\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0082\b¢\u0006\u0004\b\u0011\u0010\u0012J\u0087\u0001\u0010\"\u001a\u00020\u000f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u001f\u001a\u00020\u00182\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#R\u001c\u0010&\u001a\n %*\u0004\u0018\u00010$0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010-R\u0014\u0010/\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00101\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010-R\u0014\u00102\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010-R\u0014\u00103\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00100R\u0014\u00104\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010-R\u0014\u00105\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010-¨\u00066"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/ui/views/ParkReservationItemView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "T", "Landroid/view/View;", "view", "value", "Lkotlin/Function0;", "", "block", "setVisibilityAndText", "(Landroid/view/View;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)V", "", "imageUrl", "Ljava/util/Date;", "arrivalDate", "description", "", "isUsed", "isMissed", "usedDateString", "usedDateIconString", "missedDateString", "missedDateIconString", "honorDeviceLocale", "Lcom/disney/wdpro/commons/x;", "time", "setData", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/commons/x;)V", "Ljava/util/Locale;", "kotlin.jvm.PlatformType", "usLocale", "Ljava/util/Locale;", "Landroid/widget/ImageView;", "reservationParkIcon", "Landroid/widget/ImageView;", "Landroid/widget/TextView;", "reservationDate", "Landroid/widget/TextView;", "reservationDescription", "usedDateLayout", "Landroid/widget/LinearLayout;", "usedDateIcon", "usedDateLabel", "missedDateLayout", "missedDateIcon", "missedDateLabel", "tickets-and-passes-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
@SourceDebugExtension({"SMAP\nParkReservationItemView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkReservationItemView.kt\ncom/disney/wdpro/ticketsandpasses/ui/views/ParkReservationItemView\n*L\n1#1,118:1\n110#1,7:119\n110#1,7:126\n110#1,7:133\n110#1,7:140\n110#1,7:147\n*S KotlinDebug\n*F\n+ 1 ParkReservationItemView.kt\ncom/disney/wdpro/ticketsandpasses/ui/views/ParkReservationItemView\n*L\n64#1:119,7\n67#1:126,7\n76#1:133,7\n95#1:140,7\n103#1:147,7\n*E\n"})
public final class ParkReservationItemView extends LinearLayout {

    @NotNull
    private final TextView missedDateIcon;

    @NotNull
    private final TextView missedDateLabel;

    @NotNull
    private final LinearLayout missedDateLayout;

    @NotNull
    private final TextView reservationDate;

    @NotNull
    private final TextView reservationDescription;

    @NotNull
    private final ImageView reservationParkIcon;
    private final Locale usLocale;

    @NotNull
    private final TextView usedDateIcon;

    @NotNull
    private final TextView usedDateLabel;

    @NotNull
    private final LinearLayout usedDateLayout;

    @JvmOverloads
    public ParkReservationItemView(@Nullable Context context) {
        this(context, null, 0, 6, null);
    }

    public static /* synthetic */ void setData$default(ParkReservationItemView parkReservationItemView, String str, Date date, String str2, boolean z, boolean z2, String str3, String str4, String str5, String str6, boolean z3, x xVar, int i, Object obj) {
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
            z3 = false;
        }
        parkReservationItemView.setData(str, date, str2, z, z2, str3, str4, str5, str6, z3, xVar);
    }

    private final <T> void setVisibilityAndText(View view, T value, Function0<Unit> block) {
        if (value == null || ((value instanceof String) && ((CharSequence) value).length() == 0)) {
            view.setVisibility(8);
        } else {
            view.setVisibility(0);
            block.invoke();
        }
    }

    static /* synthetic */ void setVisibilityAndText$default(ParkReservationItemView parkReservationItemView, View view, Object obj, Function0 function0, int i, Object obj2) {
        if ((i & 4) != 0) {
            function0 = new Function0<Unit>() { // from class: com.disney.wdpro.ticketsandpasses.ui.views.ParkReservationItemView.setVisibilityAndText.1
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m68invoke() {
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m68invoke();
                    return Unit.INSTANCE;
                }
            };
        }
        if (obj == null || ((obj instanceof String) && ((CharSequence) obj).length() == 0)) {
            view.setVisibility(8);
        } else {
            view.setVisibility(0);
            function0.invoke();
        }
    }

    public final void setData(@Nullable String imageUrl, @Nullable Date arrivalDate, @Nullable String description, boolean isUsed, boolean isMissed, @Nullable String usedDateString, @Nullable String usedDateIconString, @Nullable String missedDateString, @Nullable String missedDateIconString, boolean honorDeviceLocale, @NotNull x time) {
        String strH;
        Intrinsics.checkNotNullParameter(time, "time");
        ImageView imageView = this.reservationParkIcon;
        if (imageUrl == null || imageUrl.length() == 0) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
            Picasso.get().load(imageUrl).into(this.reservationParkIcon);
        }
        TextView textView = this.reservationDate;
        if (arrivalDate != null) {
            textView.setVisibility(0);
            if (honorDeviceLocale) {
                Intrinsics.checkNotNull(arrivalDate);
                strH = time.h(arrivalDate, "EEEE, MMMM d, yyyy");
            } else {
                x xVar = new x(time.F(), this.usLocale);
                Intrinsics.checkNotNull(arrivalDate);
                strH = xVar.h(arrivalDate, "EEEE, MMMM d, yyyy");
            }
            this.reservationDate.setText(strH);
        } else {
            textView.setVisibility(8);
        }
        TextView textView2 = this.reservationDescription;
        if (description == null || description.length() == 0) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            this.reservationDescription.setText(description);
        }
        boolean z = (!isMissed || missedDateString == null || missedDateString.length() == 0) ? false : true;
        boolean z2 = (!isUsed || usedDateString == null || usedDateString.length() == 0) ? false : true;
        if (z || z2) {
            this.reservationParkIcon.setAlpha(0.5f);
            this.reservationDate.setTextColor(androidx.core.content.a.getColor(getContext(), R.color.hyperion_cool_gray_700));
            this.reservationDescription.setTextColor(androidx.core.content.a.getColor(getContext(), R.color.hyperion_cool_gray_700));
        } else {
            this.reservationParkIcon.setAlpha(1.0f);
            this.reservationDate.setTextColor(androidx.core.content.a.getColor(getContext(), R.color.hyperion_slate_900));
            this.reservationDescription.setTextColor(androidx.core.content.a.getColor(getContext(), R.color.hyperion_slate_900));
        }
        this.missedDateLayout.setVisibility(z ? 0 : 8);
        if (z) {
            this.missedDateLabel.setText(missedDateString);
            TextView textView3 = this.missedDateIcon;
            if (missedDateIconString == null || missedDateIconString.length() == 0) {
                textView3.setVisibility(8);
            } else {
                textView3.setVisibility(0);
                TextView textView4 = this.missedDateIcon;
                Intrinsics.checkNotNull(missedDateIconString);
                textView4.setText(p.c(missedDateIconString, (String) null, 1, (Object) null));
            }
        }
        this.usedDateLayout.setVisibility(z2 ? 0 : 8);
        if (z2) {
            this.usedDateLabel.setText(usedDateString);
            TextView textView5 = this.usedDateIcon;
            if (usedDateIconString == null || usedDateIconString.length() == 0) {
                textView5.setVisibility(8);
                return;
            }
            textView5.setVisibility(0);
            TextView textView6 = this.usedDateIcon;
            Intrinsics.checkNotNull(usedDateIconString);
            textView6.setText(p.c(usedDateIconString, (String) null, 1, (Object) null));
        }
    }

    @JvmOverloads
    public ParkReservationItemView(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    @JvmOverloads
    public ParkReservationItemView(@Nullable Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.usLocale = new com.disney.wdpro.commons.i18n.a("en", "us").b();
        LayoutInflater.from(context).inflate(R.layout.park_reservation_item_view, this);
        View viewFindViewById = findViewById(R.id.park_reservation_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.reservationParkIcon = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.park_reservation_arrival_date);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.reservationDate = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.park_reservation_description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.reservationDescription = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.park_reservation_used_date_marker);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.usedDateLayout = (LinearLayout) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.park_reservation_used_date_marker_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.usedDateIcon = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.park_reservation_used_date_marker_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.usedDateLabel = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.park_reservation_missed_date_marker);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.missedDateLayout = (LinearLayout) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.park_reservation_missed_date_marker_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.missedDateIcon = (TextView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.park_reservation_missed_date_marker_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.missedDateLabel = (TextView) viewFindViewById9;
    }

    public /* synthetic */ ParkReservationItemView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
