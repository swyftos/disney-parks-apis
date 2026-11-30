package com.adobe.marketing.mobile.internal.eventhub;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: EventHub.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u001f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u001a2\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¨\u0006\u0006"}, d2 = {"filterRemove", "", "T", "predicate", "Lkotlin/Function1;", "", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class EventHubKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> Collection<T> filterRemove(Collection<T> collection, final Function1<? super T, Boolean> function1) {
        final ArrayList arrayList = new ArrayList();
        CollectionsKt.removeAll(collection, new Function1<T, Boolean>() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHubKt.filterRemove.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m110invoke(T t) {
                boolean z;
                if (((Boolean) function1.invoke(t)).booleanValue()) {
                    arrayList.add(t);
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        return arrayList;
    }
}
