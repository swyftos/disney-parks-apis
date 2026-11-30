package com.disney.wdpro.mmdp.data.dynamic_data;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001b\u0012\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0002\u0010\u000bR\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicDataChangeNotifier;", "T", "", "documentChangeListeners", "", "Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicDataChangeListener;", "<init>", "(Ljava/util/Set;)V", "onRefresh", "", "document", "(Ljava/lang/Object;)V", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpDynamicDataChangeNotifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpDynamicDataChangeNotifier.kt\ncom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicDataChangeNotifier\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,15:1\n1869#2,2:16\n*S KotlinDebug\n*F\n+ 1 MmdpDynamicDataChangeNotifier.kt\ncom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicDataChangeNotifier\n*L\n11#1:16,2\n*E\n"})
public abstract class MmdpDynamicDataChangeNotifier<T> {

    @NotNull
    private final Set<MmdpDynamicDataChangeListener<T>> documentChangeListeners;

    /* JADX WARN: Multi-variable type inference failed */
    public MmdpDynamicDataChangeNotifier(@NotNull Set<? extends MmdpDynamicDataChangeListener<T>> set) {
        Intrinsics.checkNotNullParameter(set, "documentChangeListeners");
        this.documentChangeListeners = set;
    }

    public final void onRefresh(T document) {
        Iterator<T> it = this.documentChangeListeners.iterator();
        while (it.hasNext()) {
            ((MmdpDynamicDataChangeListener) it.next()).onRefresh(document);
        }
    }
}
