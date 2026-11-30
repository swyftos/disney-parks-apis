package com.disney.wdpro.dinecheckin.confirmation;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.squareup.picasso.v;
import gq.m;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import op.d;
import op.e;
import op.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001eB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationSummaryView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "e", "()V", "Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationSummaryView$SummaryModel;", "model", "f", "(Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationSummaryView$SummaryModel;)V", "Landroid/content/res/TypedArray;", "styledAttributes", "Landroid/content/res/TypedArray;", "Landroid/widget/ImageView;", "iconImageView", "Landroid/widget/ImageView;", "Landroid/widget/TextView;", "titleTextView", "Landroid/widget/TextView;", "subtitleTextView", "serviceChargeTextView", "", "icon", "Ljava/lang/Integer;", "SummaryModel", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckInConfirmationSummaryView extends ConstraintLayout {
    private Integer icon;
    private final ImageView iconImageView;
    private final TextView serviceChargeTextView;
    private final TypedArray styledAttributes;
    private final TextView subtitleTextView;
    private final TextView titleTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CheckInConfirmationSummaryView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        LayoutInflater.from(getContext()).inflate(e.dine_check_in_summary_recycler_item, (ViewGroup) this, true);
        View viewFindViewById = findViewById(d.summaryIconImageView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.iconImageView = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(d.summaryTitleTextView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.titleTextView = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(d.summarySubTitleTextView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.subtitleTextView = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(d.gratuityWarningTextView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.serviceChargeTextView = (TextView) viewFindViewById4;
        this.styledAttributes = null;
    }

    private final void e() {
        TypedArray typedArray = this.styledAttributes;
        if (typedArray != null) {
            try {
                this.icon = Integer.valueOf(typedArray.getResourceId(i.CheckInConfirmationSummaryView_icon, op.c.dine_check_in_party_size_complete));
            } finally {
                typedArray.recycle();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(SummaryModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Integer num = this.icon;
        if (num != null) {
            this.iconImageView.setImageResource(num.intValue());
        } else {
            String iconUrl = model.getIconUrl();
            if (iconUrl == null || iconUrl.length() == 0) {
                this.iconImageView.setImageDrawable(androidx.core.content.a.getDrawable(getContext(), op.c.questionnaire_dynamic_fallback_icon));
            } else {
                v.h().l(model.getIconUrl()).d(op.c.questionnaire_dynamic_fallback_icon).i(this.iconImageView);
            }
        }
        this.titleTextView.setText(model.getSummaryTitle());
        this.subtitleTextView.setText(model.getSummarySubTitle());
        this.serviceChargeTextView.setText(model.getSummaryGratuityWarning());
        m.s(this.serviceChargeTextView, model.getShowServiceCharge());
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001dB9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationSummaryView$SummaryModel;", "Landroid/os/Parcelable;", "", "summaryTitle", "summarySubTitle", "summaryGratuityWarning", "", "showServiceCharge", "iconUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "d", "c", "Z", "b", "()Z", "a", "CREATOR", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SummaryModel implements Parcelable {

        /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String iconUrl;
        private final boolean showServiceCharge;
        private final String summaryGratuityWarning;
        private final String summarySubTitle;
        private final String summaryTitle;

        /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.confirmation.CheckInConfirmationSummaryView$SummaryModel$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationSummaryView$SummaryModel$a;", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationSummaryView$SummaryModel;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "a", "(Landroid/os/Parcel;)Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationSummaryView$SummaryModel;", "", "size", "", "b", "(I)[Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationSummaryView$SummaryModel;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion implements Parcelable.Creator<SummaryModel> {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SummaryModel createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new SummaryModel(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SummaryModel[] newArray(int size) {
                return new SummaryModel[size];
            }

            private Companion() {
            }
        }

        public SummaryModel(String str, String str2, String str3, boolean z, String str4) {
            Intrinsics.checkNotNullParameter(str, "summaryTitle");
            Intrinsics.checkNotNullParameter(str2, "summarySubTitle");
            Intrinsics.checkNotNullParameter(str3, "summaryGratuityWarning");
            this.summaryTitle = str;
            this.summarySubTitle = str2;
            this.summaryGratuityWarning = str3;
            this.showServiceCharge = z;
            this.iconUrl = str4;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getIconUrl() {
            return this.iconUrl;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getShowServiceCharge() {
            return this.showServiceCharge;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getSummaryGratuityWarning() {
            return this.summaryGratuityWarning;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getSummarySubTitle() {
            return this.summarySubTitle;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getSummaryTitle() {
            return this.summaryTitle;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.writeString(this.summaryTitle);
            parcel.writeString(this.summarySubTitle);
            parcel.writeString(this.summaryGratuityWarning);
            parcel.writeInt(this.showServiceCharge ? 1 : 0);
            parcel.writeString(this.iconUrl);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public SummaryModel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String str = string == null ? "" : string;
            String string2 = parcel.readString();
            String str2 = string2 == null ? "" : string2;
            String string3 = parcel.readString();
            String str3 = string3 == null ? "" : string3;
            boolean z = parcel.readInt() == 1;
            String string4 = parcel.readString();
            this(str, str2, str3, z, string4 == null ? "" : string4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CheckInConfirmationSummaryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        LayoutInflater.from(getContext()).inflate(e.dine_check_in_summary_recycler_item, (ViewGroup) this, true);
        View viewFindViewById = findViewById(d.summaryIconImageView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.iconImageView = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(d.summaryTitleTextView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.titleTextView = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(d.summarySubTitleTextView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.subtitleTextView = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(d.gratuityWarningTextView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.serviceChargeTextView = (TextView) viewFindViewById4;
        this.styledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, i.CheckInConfirmationSummaryView, 0, 0);
        e();
    }
}
