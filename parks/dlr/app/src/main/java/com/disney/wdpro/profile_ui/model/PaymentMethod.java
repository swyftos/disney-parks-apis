package com.disney.wdpro.profile_ui.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Deprecated(message = "This class should no longer be used, since payment method functionality has moved to Wallet UI.")
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001a\u001bB\u0011\b\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0012\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0015H\u0016R\"\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\n¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/PaymentMethod;", "Landroid/os/Parcelable;", "builder", "Lcom/disney/wdpro/profile_ui/model/PaymentMethod$Builder;", "<init>", "(Lcom/disney/wdpro/profile_ui/model/PaymentMethod$Builder;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "value", "", "id", "getId", "()Ljava/lang/String;", "paymentMethodType", "getPaymentMethodType", AnalyticsConstants.PAYMENT_METHOD, "getPaymentMethod$annotations", "()V", "getPaymentMethod", "describeContents", "", "writeToParcel", "", "dest", "flags", "Builder", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PaymentMethod implements Parcelable {

    @Nullable
    private String id;

    @Nullable
    private final String paymentMethod;

    @Nullable
    private final String paymentMethodType;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<PaymentMethod> CREATOR = new Parcelable.Creator<PaymentMethod>() { // from class: com.disney.wdpro.profile_ui.model.PaymentMethod$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PaymentMethod createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PaymentMethod(parcel, (DefaultConstructorMarker) null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PaymentMethod[] newArray(int size) {
            return new PaymentMethod[size];
        }
    };

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\r\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003J\u0006\u0010\u000e\u001a\u00020\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\"\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/PaymentMethod$Builder;", "", "paymentMethodType", "", AnalyticsConstants.PAYMENT_METHOD, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPaymentMethodType", "()Ljava/lang/String;", "getPaymentMethod", "value", "paymentMethodId", "getPaymentMethodId", "setPaymentMethodId", "build", "Lcom/disney/wdpro/profile_ui/model/PaymentMethod;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Deprecated(message = "This class should no longer be used, since payment method functionality has moved to Wallet UI.")
    @SourceDebugExtension({"SMAP\nPaymentMethod.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentMethod.kt\ncom/disney/wdpro/profile_ui/model/PaymentMethod$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n1#2:60\n*E\n"})
    public static final class Builder {

        @NotNull
        private final String paymentMethod;

        @Nullable
        private String paymentMethodId;

        @NotNull
        private final String paymentMethodType;

        public Builder(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "paymentMethodType");
            Intrinsics.checkNotNullParameter(str2, AnalyticsConstants.PAYMENT_METHOD);
            this.paymentMethodType = str;
            this.paymentMethod = str2;
        }

        @NotNull
        public final PaymentMethod build() {
            return new PaymentMethod(this, (DefaultConstructorMarker) null);
        }

        @NotNull
        public final String getPaymentMethod() {
            return this.paymentMethod;
        }

        @Nullable
        public final String getPaymentMethodId() {
            return this.paymentMethodId;
        }

        @NotNull
        public final String getPaymentMethodType() {
            return this.paymentMethodType;
        }

        @NotNull
        public final Builder setPaymentMethodId(@Nullable String paymentMethodId) {
            this.paymentMethodId = paymentMethodId;
            return this;
        }
    }

    public /* synthetic */ PaymentMethod(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    public static /* synthetic */ void getPaymentMethod$annotations() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getPaymentMethod() {
        return this.paymentMethod;
    }

    @Nullable
    public final String getPaymentMethodType() {
        return this.paymentMethodType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.paymentMethodType);
        dest.writeString(this.paymentMethod);
    }

    public /* synthetic */ PaymentMethod(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    private PaymentMethod(Builder builder) {
        this.id = builder.getPaymentMethodId();
        this.paymentMethod = builder.getPaymentMethod();
        this.paymentMethodType = builder.getPaymentMethodType();
    }

    private PaymentMethod(Parcel parcel) {
        this.id = parcel.readString();
        this.paymentMethodType = parcel.readString();
        this.paymentMethod = parcel.readString();
    }
}
