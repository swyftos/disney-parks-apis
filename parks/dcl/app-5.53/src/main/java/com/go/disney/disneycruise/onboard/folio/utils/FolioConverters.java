package com.go.disney.disneycruise.onboard.folio.utils;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.onboard.model.folio.Disclaimer;
import com.go.disney.disneycruise.onboard.model.folio.Discount;
import com.go.disney.disneycruise.onboard.model.folio.GratuityOption;
import com.go.disney.disneycruise.onboard.model.folio.ItemDetail;
import com.go.disney.disneycruise.onboard.model.folio.LedgerDetails;
import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FolioConverters.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007J\u001a\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0007J\u001a\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007J\u001a\u0010\r\u001a\u0004\u0018\u00010\b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005H\u0007J\u001a\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007J\u001a\u0010\u0010\u001a\u0004\u0018\u00010\b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0005H\u0007J\u001a\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007J\u001a\u0010\u0013\u001a\u0004\u0018\u00010\b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0005H\u0007J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0007\u001a\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0002\u0010\u0017J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0015H\u0007¢\u0006\u0002\u0010\u001aJ\u001a\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007J\u001a\u0010\u001d\u001a\u0004\u0018\u00010\b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0005H\u0007¨\u0006\u001e"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/utils/FolioConverters;", "", "<init>", "()V", "fromDisclaimerString", "", "Lcom/go/disney/disneycruise/onboard/model/folio/Disclaimer;", "value", "", "fromDisclaimerList", "list", "fromDiscountString", "Lcom/go/disney/disneycruise/onboard/model/folio/Discount;", "fromDiscountList", "fromGratuityOptionString", "Lcom/go/disney/disneycruise/onboard/model/folio/GratuityOption;", "fromGratuityOption", "fromItemDetailString", "Lcom/go/disney/disneycruise/onboard/model/folio/ItemDetail;", "fromItemDetailList", "fromTimestamp", "Ljava/util/Date;", "", "(Ljava/lang/Long;)Ljava/util/Date;", "dateToTimestamp", WebConstants.DATE, "(Ljava/util/Date;)Ljava/lang/Long;", "fromLedgerDetailsString", "Lcom/go/disney/disneycruise/onboard/model/folio/LedgerDetails;", "fromLedgerDetailsList", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
@SourceDebugExtension({"SMAP\nFolioConverters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FolioConverters.kt\ncom/go/disney/disneycruise/onboard/folio/utils/FolioConverters\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,116:1\n1#2:117\n*E\n"})
public final class FolioConverters {
    public final List<Disclaimer> fromDisclaimerString(String value) {
        if (value == null) {
            return CollectionsKt.emptyList();
        }
        return (List) GsonInstrumentation.fromJson(new Gson(), value, new TypeToken<List<? extends Disclaimer>>() { // from class: com.go.disney.disneycruise.onboard.folio.utils.FolioConverters$fromDisclaimerString$listType$1
        }.getType());
    }

    public final String fromDisclaimerList(List<Disclaimer> list) {
        if (list == null) {
            return "";
        }
        return GsonInstrumentation.toJson(new Gson(), list);
    }

    public final List<Discount> fromDiscountString(String value) {
        if (value == null) {
            return CollectionsKt.emptyList();
        }
        return (List) GsonInstrumentation.fromJson(new Gson(), value, new TypeToken<List<? extends Discount>>() { // from class: com.go.disney.disneycruise.onboard.folio.utils.FolioConverters$fromDiscountString$listType$1
        }.getType());
    }

    public final String fromDiscountList(List<Discount> list) {
        if (list == null) {
            return "";
        }
        return GsonInstrumentation.toJson(new Gson(), list);
    }

    public final List<GratuityOption> fromGratuityOptionString(String value) {
        if (value == null) {
            return CollectionsKt.emptyList();
        }
        return (List) GsonInstrumentation.fromJson(new Gson(), value, new TypeToken<List<? extends GratuityOption>>() { // from class: com.go.disney.disneycruise.onboard.folio.utils.FolioConverters$fromGratuityOptionString$listType$1
        }.getType());
    }

    public final String fromGratuityOption(List<GratuityOption> list) {
        if (list == null) {
            return "";
        }
        return GsonInstrumentation.toJson(new Gson(), list);
    }

    public final List<ItemDetail> fromItemDetailString(String value) {
        if (value == null) {
            return CollectionsKt.emptyList();
        }
        return (List) GsonInstrumentation.fromJson(new Gson(), value, new TypeToken<List<? extends ItemDetail>>() { // from class: com.go.disney.disneycruise.onboard.folio.utils.FolioConverters$fromItemDetailString$listType$1
        }.getType());
    }

    public final String fromItemDetailList(List<ItemDetail> list) {
        if (list == null) {
            return "";
        }
        return GsonInstrumentation.toJson(new Gson(), list);
    }

    public final Date fromTimestamp(Long value) {
        if (value != null) {
            return new Date(value.longValue());
        }
        return null;
    }

    public final Long dateToTimestamp(Date date) {
        if (date != null) {
            return Long.valueOf(date.getTime());
        }
        return null;
    }

    public final List<LedgerDetails> fromLedgerDetailsString(String value) {
        if (value == null) {
            return CollectionsKt.emptyList();
        }
        return (List) GsonInstrumentation.fromJson(new Gson(), value, new TypeToken<List<? extends LedgerDetails>>() { // from class: com.go.disney.disneycruise.onboard.folio.utils.FolioConverters$fromLedgerDetailsString$listType$1
        }.getType());
    }

    public final String fromLedgerDetailsList(List<LedgerDetails> list) {
        if (list == null) {
            return "";
        }
        return GsonInstrumentation.toJson(new Gson(), list);
    }
}
