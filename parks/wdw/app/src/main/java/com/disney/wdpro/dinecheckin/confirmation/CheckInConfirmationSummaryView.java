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
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import com.squareup.picasso.Picasso;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001bB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u0016\u001a\u00020\u0017H\u0002J\u000e\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001aR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0004\n\u0002\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationSummaryView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "attributeSetId", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "styledAttributes", "Landroid/content/res/TypedArray;", "iconImageView", "Landroid/widget/ImageView;", "titleTextView", "Landroid/widget/TextView;", "subtitleTextView", "serviceChargeTextView", ResortConfigurationModel.MB_ICON, "Ljava/lang/Integer;", "initIcon", "", "initialize", "model", "Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationSummaryView$SummaryModel;", "SummaryModel", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckInConfirmationSummaryView extends ConstraintLayout {
    public static final int $stable = 8;

    @Nullable
    private Integer icon;

    @NotNull
    private final ImageView iconImageView;

    @NotNull
    private final TextView serviceChargeTextView;

    @Nullable
    private final TypedArray styledAttributes;

    @NotNull
    private final TextView subtitleTextView;

    @NotNull
    private final TextView titleTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CheckInConfirmationSummaryView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(getContext()).inflate(R.layout.dine_check_in_summary_recycler_item, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.summaryIconImageView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.iconImageView = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.summaryTitleTextView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.titleTextView = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.summarySubTitleTextView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.subtitleTextView = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.gratuityWarningTextView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.serviceChargeTextView = (TextView) viewFindViewById4;
        this.styledAttributes = null;
    }

    private final void initIcon() {
        TypedArray typedArray = this.styledAttributes;
        if (typedArray != null) {
            try {
                this.icon = Integer.valueOf(typedArray.getResourceId(R.styleable.CheckInConfirmationSummaryView_icon, R.drawable.dine_check_in_party_size_complete));
            } finally {
                typedArray.recycle();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void initialize(@NotNull SummaryModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Integer num = this.icon;
        if (num != null) {
            this.iconImageView.setImageResource(num.intValue());
        } else {
            String iconUrl = model.getIconUrl();
            if (iconUrl == null || iconUrl.length() == 0) {
                this.iconImageView.setImageDrawable(androidx.core.content.a.getDrawable(getContext(), R.drawable.questionnaire_dynamic_fallback_icon));
            } else {
                Picasso.get().load(model.getIconUrl()).error(R.drawable.questionnaire_dynamic_fallback_icon).into(this.iconImageView);
            }
        }
        this.titleTextView.setText(model.getSummaryTitle());
        this.subtitleTextView.setText(model.getSummarySubTitle());
        this.serviceChargeTextView.setText(model.getSummaryGratuityWarning());
        ViewExtKt.setAsVisibleOrGone(this.serviceChargeTextView, model.getShowServiceCharge());
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\t\u0010\rJ\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationSummaryView$SummaryModel;", "Landroid/os/Parcelable;", "summaryTitle", "", "summarySubTitle", "summaryGratuityWarning", "showServiceCharge", "", "iconUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getSummaryTitle", "()Ljava/lang/String;", "getSummarySubTitle", "getSummaryGratuityWarning", "getShowServiceCharge", "()Z", "getIconUrl", "writeToParcel", "", "flags", "", "describeContents", "CREATOR", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SummaryModel implements Parcelable {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @Nullable
        private final String iconUrl;
        private final boolean showServiceCharge;

        @NotNull
        private final String summaryGratuityWarning;

        @NotNull
        private final String summarySubTitle;

        @NotNull
        private final String summaryTitle;

        /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.confirmation.CheckInConfirmationSummaryView$SummaryModel$CREATOR, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationSummaryView$SummaryModel$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationSummaryView$SummaryModel;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationSummaryView$SummaryModel;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion implements Parcelable.Creator<SummaryModel> {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public SummaryModel createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new SummaryModel(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public SummaryModel[] newArray(int size) {
                return new SummaryModel[size];
            }
        }

        public SummaryModel(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, @Nullable String str4) {
            Intrinsics.checkNotNullParameter(str, "summaryTitle");
            Intrinsics.checkNotNullParameter(str2, "summarySubTitle");
            Intrinsics.checkNotNullParameter(str3, "summaryGratuityWarning");
            this.summaryTitle = str;
            this.summarySubTitle = str2;
            this.summaryGratuityWarning = str3;
            this.showServiceCharge = z;
            this.iconUrl = str4;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Nullable
        public final String getIconUrl() {
            return this.iconUrl;
        }

        public final boolean getShowServiceCharge() {
            return this.showServiceCharge;
        }

        @NotNull
        public final String getSummaryGratuityWarning() {
            return this.summaryGratuityWarning;
        }

        @NotNull
        public final String getSummarySubTitle() {
            return this.summarySubTitle;
        }

        @NotNull
        public final String getSummaryTitle() {
            return this.summaryTitle;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.writeString(this.summaryTitle);
            parcel.writeString(this.summarySubTitle);
            parcel.writeString(this.summaryGratuityWarning);
            parcel.writeInt(this.showServiceCharge ? 1 : 0);
            parcel.writeString(this.iconUrl);
        }

        public /* synthetic */ SummaryModel(String str, String str2, String str3, boolean z, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? false : z, (i & 16) != 0 ? null : str4);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public SummaryModel(@NotNull Parcel parcel) {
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
    public CheckInConfirmationSummaryView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(getContext()).inflate(R.layout.dine_check_in_summary_recycler_item, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.summaryIconImageView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.iconImageView = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.summaryTitleTextView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.titleTextView = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.summarySubTitleTextView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.subtitleTextView = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.gratuityWarningTextView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.serviceChargeTextView = (TextView) viewFindViewById4;
        this.styledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.CheckInConfirmationSummaryView, 0, 0);
        initIcon();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CheckInConfirmationSummaryView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(getContext()).inflate(R.layout.dine_check_in_summary_recycler_item, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.summaryIconImageView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.iconImageView = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.summaryTitleTextView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.titleTextView = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.summarySubTitleTextView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.subtitleTextView = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.gratuityWarningTextView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.serviceChargeTextView = (TextView) viewFindViewById4;
        this.styledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.CheckInConfirmationSummaryView, 0, 0);
        initIcon();
    }
}
