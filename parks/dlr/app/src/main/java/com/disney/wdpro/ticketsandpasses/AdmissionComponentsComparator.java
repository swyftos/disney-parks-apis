package com.disney.wdpro.ticketsandpasses;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Component;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesDateUtils;
import java.util.Comparator;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/AdmissionComponentsComparator;", "Ljava/util/Comparator;", "Lcom/disney/wdpro/ticketsandpasses/service/model/evas/Component;", "Lkotlin/Comparator;", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/commons/x;)V", "Ljava/util/Date;", "startDateOne", "startDateTwo", "", "standardDateSort", "(Ljava/util/Date;Ljava/util/Date;)I", "component", "getStartDate", "(Lcom/disney/wdpro/ticketsandpasses/service/model/evas/Component;)Ljava/util/Date;", "componentOne", "componentTwo", "compare", "(Lcom/disney/wdpro/ticketsandpasses/service/model/evas/Component;Lcom/disney/wdpro/ticketsandpasses/service/model/evas/Component;)I", "Lcom/disney/wdpro/commons/x;", "tickets-and-passes-ui_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
@SourceDebugExtension({"SMAP\nAdmissionComponentsComparator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdmissionComponentsComparator.kt\ncom/disney/wdpro/ticketsandpasses/AdmissionComponentsComparator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,38:1\n1#2:39\n*E\n"})
public final class AdmissionComponentsComparator implements Comparator<Component> {

    @NotNull
    private final x time;

    public AdmissionComponentsComparator(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.time = xVar;
    }

    private final Date getStartDate(Component component) {
        String validStartDate = component.getValidStartDate();
        if (validStartDate != null) {
            if (StringsKt.isBlank(validStartDate)) {
                validStartDate = null;
            }
            if (validStartDate != null) {
                return TicketsAndPassesDateUtils.getDate(this.time, validStartDate, "yyyy-MM-dd");
            }
        }
        return null;
    }

    private final int standardDateSort(Date startDateOne, Date startDateTwo) {
        if (startDateOne == null && startDateTwo == null) {
            return 0;
        }
        if (startDateOne == null) {
            return 1;
        }
        if (startDateTwo == null) {
            return -1;
        }
        return startDateOne.compareTo(startDateTwo);
    }

    @Override // java.util.Comparator
    public int compare(@NotNull Component componentOne, @NotNull Component componentTwo) {
        Intrinsics.checkNotNullParameter(componentOne, "componentOne");
        Intrinsics.checkNotNullParameter(componentTwo, "componentTwo");
        return standardDateSort(getStartDate(componentOne), getStartDate(componentTwo));
    }
}
