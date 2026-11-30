package com.disney.wdpro.profile_ui.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.service.model.payment.CardPaymentMethod;
import com.disney.wdpro.service.model.payment.PaymentAccount;
import com.google.common.base.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Deprecated(message = "This class should no longer be used, since payment method functionality has moved to Wallet UI.")
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0012\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\t\u0010\rJ\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0014H\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/PaymentAccountInformation;", "Landroid/os/Parcelable;", "chargeAccountId", "", "cards", "", "Lcom/disney/wdpro/profile_ui/model/CardInformation;", "isPinSet", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Z)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getChargeAccountId", "()Ljava/lang/String;", "getCards", "()Ljava/util/List;", "()Z", "describeContents", "", "writeToParcel", "", "flags", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PaymentAccountInformation implements Parcelable {

    @Nullable
    private final List<CardInformation> cards;

    @Nullable
    private final String chargeAccountId;
    private final boolean isPinSet;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    public static final Parcelable.Creator<PaymentAccountInformation> CREATOR = new Parcelable.Creator<PaymentAccountInformation>() { // from class: com.disney.wdpro.profile_ui.model.PaymentAccountInformation$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PaymentAccountInformation createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PaymentAccountInformation(parcel, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PaymentAccountInformation[] newArray(int size) {
            return new PaymentAccountInformation[size];
        }
    };

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\tH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0007¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/PaymentAccountInformation$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/service/model/payment/PaymentAccount;", "paymentAccount", "Lcom/disney/wdpro/profile_ui/model/PaymentAccountInformation;", "transformFromPaymentAccount", "(Lcom/disney/wdpro/service/model/payment/PaymentAccount;)Lcom/disney/wdpro/profile_ui/model/PaymentAccountInformation;", "Lcom/google/common/base/k;", "transformFromPaymentAccountFunction", "()Lcom/google/common/base/k;", "Lcom/google/common/base/t;", "containsCardsPredicate", "()Lcom/google/common/base/t;", "Landroid/os/Parcelable$Creator;", "CREATOR", "Landroid/os/Parcelable$Creator;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPaymentAccountInformation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentAccountInformation.kt\ncom/disney/wdpro/profile_ui/model/PaymentAccountInformation$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,88:1\n774#2:89\n865#2,2:90\n1563#2:92\n1634#2,3:93\n*S KotlinDebug\n*F\n+ 1 PaymentAccountInformation.kt\ncom/disney/wdpro/profile_ui/model/PaymentAccountInformation$Companion\n*L\n60#1:89\n60#1:90,2\n61#1:92\n61#1:93,3\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean containsCardsPredicate$lambda$0(PaymentAccountInformation paymentAccountInformation) {
            List<CardInformation> cards = paymentAccountInformation != null ? paymentAccountInformation.getCards() : null;
            return !(cards == null || cards.isEmpty());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final PaymentAccountInformation transformFromPaymentAccountFunction$lambda$0(PaymentAccount paymentAccount) {
            Companion companion = PaymentAccountInformation.INSTANCE;
            Intrinsics.checkNotNull(paymentAccount);
            return companion.transformFromPaymentAccount(paymentAccount);
        }

        @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
        @JvmStatic
        @NotNull
        public final t<PaymentAccountInformation> containsCardsPredicate() {
            return new t() { // from class: com.disney.wdpro.profile_ui.model.g
                public final boolean apply(Object obj) {
                    return PaymentAccountInformation.Companion.containsCardsPredicate$lambda$0((PaymentAccountInformation) obj);
                }
            };
        }

        @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
        @JvmStatic
        @NotNull
        public final PaymentAccountInformation transformFromPaymentAccount(@NotNull PaymentAccount paymentAccount) {
            Intrinsics.checkNotNullParameter(paymentAccount, "paymentAccount");
            String chargeAccountId = paymentAccount.getChargeAccountId();
            Intrinsics.checkNotNull(chargeAccountId);
            List chargeMethods = paymentAccount.getChargeMethods();
            Function1<CardPaymentMethod, Boolean> function1FilterCardPaymentMethodFunction = CardInformation.INSTANCE.filterCardPaymentMethodFunction();
            ArrayList arrayList = new ArrayList();
            for (Object obj : chargeMethods) {
                if (((Boolean) function1FilterCardPaymentMethodFunction.invoke(obj)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            Function1<CardPaymentMethod, CardInformation> function1TransformFromCardPaymentMethod = CardInformation.INSTANCE.transformFromCardPaymentMethod(chargeAccountId);
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(function1TransformFromCardPaymentMethod.invoke(it.next()));
            }
            return new PaymentAccountInformation(chargeAccountId, arrayList2, paymentAccount.isPinSet());
        }

        @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
        @JvmStatic
        @NotNull
        public final com.google.common.base.k<PaymentAccount, PaymentAccountInformation> transformFromPaymentAccountFunction() {
            return new com.google.common.base.k() { // from class: com.disney.wdpro.profile_ui.model.f
                public final Object apply(Object obj) {
                    return PaymentAccountInformation.Companion.transformFromPaymentAccountFunction$lambda$0((PaymentAccount) obj);
                }
            };
        }

        private Companion() {
        }
    }

    public /* synthetic */ PaymentAccountInformation(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @JvmStatic
    @NotNull
    public static final t<PaymentAccountInformation> containsCardsPredicate() {
        return INSTANCE.containsCardsPredicate();
    }

    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @JvmStatic
    @NotNull
    public static final PaymentAccountInformation transformFromPaymentAccount(@NotNull PaymentAccount paymentAccount) {
        return INSTANCE.transformFromPaymentAccount(paymentAccount);
    }

    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @JvmStatic
    @NotNull
    public static final com.google.common.base.k<PaymentAccount, PaymentAccountInformation> transformFromPaymentAccountFunction() {
        return INSTANCE.transformFromPaymentAccountFunction();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final List<CardInformation> getCards() {
        return this.cards;
    }

    @Nullable
    public final String getChargeAccountId() {
        return this.chargeAccountId;
    }

    /* JADX INFO: renamed from: isPinSet, reason: from getter */
    public final boolean getIsPinSet() {
        return this.isPinSet;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.chargeAccountId);
        parcel.writeTypedList(this.cards);
        parcel.writeByte(this.isPinSet ? (byte) 1 : (byte) 0);
    }

    public PaymentAccountInformation(@Nullable String str, @Nullable List<CardInformation> list, boolean z) {
        this.chargeAccountId = str;
        this.cards = list;
        this.isPinSet = z;
    }

    private PaymentAccountInformation(Parcel parcel) {
        this(parcel.readString(), parcel.createTypedArrayList(CardInformation.CREATOR), parcel.readByte() != 0);
    }
}
