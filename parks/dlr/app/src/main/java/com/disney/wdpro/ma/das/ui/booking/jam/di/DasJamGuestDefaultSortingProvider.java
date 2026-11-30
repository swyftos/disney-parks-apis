package com.disney.wdpro.ma.das.ui.booking.jam.di;

import com.disney.wdpro.ma.das.ui.booking.jam.model.DasJamGuestModel;
import com.disney.wdpro.ma.view_commons.providers.MASortingProvider;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0016J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0002¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/di/DasJamGuestDefaultSortingProvider;", "Lcom/disney/wdpro/ma/view_commons/providers/MASortingProvider;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/model/DasJamGuestModel;", "<init>", "()V", "getSortingComparator", "Ljava/util/Comparator;", "getGuestPassesOnTopComparator", "comparator", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class DasJamGuestDefaultSortingProvider implements MASortingProvider<DasJamGuestModel> {
    public static final int $stable = 0;

    private final Comparator<DasJamGuestModel> getGuestPassesOnTopComparator(final Comparator<DasJamGuestModel> comparator) {
        return new Comparator() { // from class: com.disney.wdpro.ma.das.ui.booking.jam.di.DasJamGuestDefaultSortingProvider$getGuestPassesOnTopComparator$$inlined$thenByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator.compare(t, t2);
                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Boolean.valueOf(((DasJamGuestModel) t2).isCastIssuedPass()), Boolean.valueOf(((DasJamGuestModel) t).isCastIssuedPass()));
            }
        };
    }

    @NotNull
    public Comparator<DasJamGuestModel> getSortingComparator() {
        final Comparator<DasJamGuestModel> guestPassesOnTopComparator = getGuestPassesOnTopComparator(new Comparator() { // from class: com.disney.wdpro.ma.das.ui.booking.jam.di.DasJamGuestDefaultSortingProvider$getSortingComparator$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Boolean.valueOf(((DasJamGuestModel) t2).isAccountHolder()), Boolean.valueOf(((DasJamGuestModel) t).isAccountHolder()));
            }
        });
        return new Comparator() { // from class: com.disney.wdpro.ma.das.ui.booking.jam.di.DasJamGuestDefaultSortingProvider$getSortingComparator$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = guestPassesOnTopComparator.compare(t, t2);
                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(((DasJamGuestModel) t).getDisplayedText(), ((DasJamGuestModel) t2).getDisplayedText());
            }
        };
    }
}
