package com.disney.commerce.hkdlcommercelib.features.checkout.payment;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.extensions.PaymentMethodXKt;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.entity.PaymentMethodItemDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.entity.PaymentProfileDisplayModel;
import com.disney.hkdlcore.data.datasource.RemotePaymentProfileDataSource;
import com.disney.hkdlcore.data.model.PaymentMethod;
import com.disney.hkdlcore.data.model.PaymentProfileResponse;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/payment/PaymentProfileUseCase;", C4Constants.LogDomain.DEFAULT, "paymentProfileRepository", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/payment/PaymentProfileRepository;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/features/checkout/payment/PaymentProfileRepository;)V", "getPaymentProfileById", "Lcom/disney/hkdlcore/data/model/PaymentProfileResponse;", "paymentProfileId", C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class PaymentProfileUseCase {
    public static final String PAYMENT_METHOD_APPLE_PAY = "APPLEPAY";
    private final PaymentProfileRepository paymentProfileRepository;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = RemotePaymentProfileDataSource.$stable;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0006\u001a\u00020\u0007*\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/payment/PaymentProfileUseCase$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "PAYMENT_METHOD_APPLE_PAY", C4Constants.LogDomain.DEFAULT, "toDisplayModel", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/payment/entity/PaymentProfileDisplayModel;", "Lcom/disney/hkdlcore/data/model/PaymentProfileResponse;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nPaymentProfileUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentProfileUseCase.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/payment/PaymentProfileUseCase$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,51:1\n1563#2:52\n1634#2,3:53\n774#2:56\n865#2,2:57\n1056#2:59\n3301#2,10:60\n1#3:70\n*S KotlinDebug\n*F\n+ 1 PaymentProfileUseCase.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/payment/PaymentProfileUseCase$Companion\n*L\n22#1:52\n22#1:53,3\n34#1:56\n34#1:57,2\n35#1:59\n36#1:60,10\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PaymentProfileDisplayModel toDisplayModel(PaymentProfileResponse paymentProfileResponse) {
            Intrinsics.checkNotNullParameter(paymentProfileResponse, "<this>");
            List<PaymentMethod> paymentProfileResponseList = paymentProfileResponse.getPaymentProfileResponseList();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(paymentProfileResponseList, 10));
            for (PaymentMethod paymentMethod : paymentProfileResponseList) {
                String paymentMethod2 = paymentMethod.getPaymentMethod();
                String strLocalizedName = PaymentMethodXKt.localizedName(paymentMethod);
                String imageUrl = paymentMethod.getImageUrl();
                Integer numValueOf = Integer.valueOf(PaymentMethodXKt.fallbackImage(paymentMethod));
                int displayOrder = paymentMethod.getDisplayOrder();
                boolean zIsOfficialPartner = paymentMethod.isOfficialPartner();
                String lowerCase = paymentMethod.getPaymentMethod().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                arrayList.add(new PaymentMethodItemDisplayModel(paymentMethod2, strLocalizedName, imageUrl, numValueOf, displayOrder, zIsOfficialPartner, false, lowerCase));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!Intrinsics.areEqual(((PaymentMethodItemDisplayModel) obj).getPaymentMethod(), PaymentProfileUseCase.PAYMENT_METHOD_APPLE_PAY)) {
                    arrayList2.add(obj);
                }
            }
            List listSortedWith = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.payment.PaymentProfileUseCase$Companion$toDisplayModel$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((PaymentMethodItemDisplayModel) t).getDisplayOrder()), Integer.valueOf(((PaymentMethodItemDisplayModel) t2).getDisplayOrder()));
                }
            });
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : listSortedWith) {
                if (((PaymentMethodItemDisplayModel) obj2).isOfficialPartner()) {
                    arrayList3.add(obj2);
                } else {
                    arrayList4.add(obj2);
                }
            }
            Pair pair = new Pair(arrayList3, arrayList4);
            List list = (List) pair.component1();
            List list2 = (List) pair.component2();
            List list3 = list;
            if (list3.isEmpty()) {
                list3 = null;
            }
            return new PaymentProfileDisplayModel(list3, list2);
        }

        private Companion() {
        }
    }

    @Inject
    public PaymentProfileUseCase(PaymentProfileRepository paymentProfileRepository) {
        Intrinsics.checkNotNullParameter(paymentProfileRepository, "paymentProfileRepository");
        this.paymentProfileRepository = paymentProfileRepository;
    }

    public final Object getPaymentProfileById(String str, Continuation<? super PaymentProfileResponse> continuation) {
        return this.paymentProfileRepository.getPaymentProfileById(str, continuation);
    }
}
