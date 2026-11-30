package com.disney.wdpro.ma.orion.ui.hub;

import androidx.fragment.app.Fragment;
import com.disney.wdpro.ma.orion.hub.OrionHubFactory;
import com.disney.wdpro.ma.orion.hub.OrionHubTabSource;
import com.disney.wdpro.ma.orion.hub.OrionHubTabType;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001c\b\u0007\u0012\u0011\u0010\u0002\u001a\r\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rH\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\tH\u0016R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/hub/OrionDefaultHubFactory;", "Lcom/disney/wdpro/ma/orion/hub/OrionHubFactory;", "tabSources", "", "Lcom/disney/wdpro/ma/orion/hub/OrionHubTabSource;", "Lkotlin/jvm/JvmSuppressWildcards;", "<init>", "(Ljava/util/Set;)V", "_tabSources", "", "createFragment", "Landroidx/fragment/app/Fragment;", "position", "", "getType", "Lcom/disney/wdpro/ma/orion/hub/OrionHubTabType;", "getSources", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionDefaultHubFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionDefaultHubFactory.kt\ncom/disney/wdpro/ma/orion/ui/hub/OrionDefaultHubFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,18:1\n1056#2:19\n*S KotlinDebug\n*F\n+ 1 OrionDefaultHubFactory.kt\ncom/disney/wdpro/ma/orion/ui/hub/OrionDefaultHubFactory\n*L\n11#1:19\n*E\n"})
public final class OrionDefaultHubFactory implements OrionHubFactory {
    public static final int $stable = 8;

    @NotNull
    private final List<OrionHubTabSource> _tabSources;

    @Inject
    public OrionDefaultHubFactory(@NotNull Set<OrionHubTabSource> set) {
        Intrinsics.checkNotNullParameter(set, "tabSources");
        this._tabSources = CollectionsKt.sortedWith(CollectionsKt.toList(set), new Comparator() { // from class: com.disney.wdpro.ma.orion.ui.hub.OrionDefaultHubFactory$special$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((OrionHubTabSource) t).getType().ordinal()), Integer.valueOf(((OrionHubTabSource) t2).getType().ordinal()));
            }
        });
    }

    @NotNull
    public Fragment createFragment(int position) {
        return ((OrionHubTabSource) CollectionsKt.toList(this._tabSources).get(position)).createFragment();
    }

    @NotNull
    public List<OrionHubTabSource> getSources() {
        return this._tabSources;
    }

    @NotNull
    public OrionHubTabType getType(int position) {
        return ((OrionHubTabSource) CollectionsKt.toList(this._tabSources).get(position)).getType();
    }
}
