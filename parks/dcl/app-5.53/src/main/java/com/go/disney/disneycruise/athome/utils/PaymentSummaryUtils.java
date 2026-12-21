package com.go.disney.disneycruise.athome.utils;

import androidx.core.util.Pair;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PaymentSummaryUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u001a\u0010\b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0005¨\u0006\t"}, d2 = {"Lcom/go/disney/disneycruise/athome/utils/PaymentSummaryUtils;", "", "<init>", "()V", "removeEmptyValues", "", "Landroidx/core/util/Pair;", "", "source", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nPaymentSummaryUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentSummaryUtils.kt\ncom/go/disney/disneycruise/athome/utils/PaymentSummaryUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,13:1\n774#2:14\n865#2,2:15\n*S KotlinDebug\n*F\n+ 1 PaymentSummaryUtils.kt\ncom/go/disney/disneycruise/athome/utils/PaymentSummaryUtils\n*L\n10#1:14\n10#1:15,2\n*E\n"})
public final class PaymentSummaryUtils {
    public static final int $stable = 0;
    public static final PaymentSummaryUtils INSTANCE = new PaymentSummaryUtils();

    private PaymentSummaryUtils() {
    }

    public final List<Pair<String, String>> removeEmptyValues(List<? extends Pair<String, String>> source) {
        Intrinsics.checkNotNullParameter(source, "source");
        ArrayList arrayList = new ArrayList();
        for (Object obj : source) {
            CharSequence charSequence = (CharSequence) ((Pair) obj).second;
            if (!(charSequence == null || charSequence.length() == 0)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
