package com.disney.wdpro.ma.orion.ui.jam.commons.providers;

import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.view_commons.providers.MASortingProvider;
import java.util.Comparator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0016J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0002¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/jam/commons/providers/OrionGuestDefaultSortingProvider;", "Lcom/disney/wdpro/ma/view_commons/providers/MASortingProvider;", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "<init>", "()V", "getSortingComparator", "Ljava/util/Comparator;", "getGuestPassesOnTopComparator", "comparator", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGuestDefaultSortingProvider implements MASortingProvider<OrionGuestModel> {
    public static final int $stable = 0;

    @Inject
    public OrionGuestDefaultSortingProvider() {
    }

    private final Comparator<OrionGuestModel> getGuestPassesOnTopComparator(final Comparator<OrionGuestModel> comparator) {
        return new Comparator() { // from class: com.disney.wdpro.ma.orion.ui.jam.commons.providers.OrionGuestDefaultSortingProvider$getGuestPassesOnTopComparator$$inlined$thenByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator.compare(t, t2);
                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Boolean.valueOf(((OrionGuestModel) t2).isCastIssuedPass()), Boolean.valueOf(((OrionGuestModel) t).isCastIssuedPass()));
            }
        };
    }

    @NotNull
    public Comparator<OrionGuestModel> getSortingComparator() {
        final Comparator<OrionGuestModel> guestPassesOnTopComparator = getGuestPassesOnTopComparator(new Comparator() { // from class: com.disney.wdpro.ma.orion.ui.jam.commons.providers.OrionGuestDefaultSortingProvider$getSortingComparator$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Boolean.valueOf(((OrionGuestModel) t2).isAccountHolder()), Boolean.valueOf(((OrionGuestModel) t).isAccountHolder()));
            }
        });
        return new Comparator() { // from class: com.disney.wdpro.ma.orion.ui.jam.commons.providers.OrionGuestDefaultSortingProvider$getSortingComparator$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = guestPassesOnTopComparator.compare(t, t2);
                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(((OrionGuestModel) t).getDisplayedText(), ((OrionGuestModel) t2).getDisplayedText());
            }
        };
    }
}
