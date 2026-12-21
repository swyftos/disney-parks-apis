package com.adobe.marketing.mobile.services.ui.common;

import com.adobe.marketing.mobile.services.ui.Presentation;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AEPPresentable.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0017\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\tH\u0001¢\u0006\u0002\b\nJ\u0019\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0001¢\u0006\u0002\b\u000eJ\u0019\u0010\u000f\u001a\u00020\f2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0001¢\u0006\u0002\b\u0010R$\u0010\u0003\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/common/PresentationObserver;", "", "()V", "visiblePresentations", "", "", "Ljava/lang/ref/WeakReference;", "Lcom/adobe/marketing/mobile/services/ui/Presentation;", "getVisiblePresentations", "", "getVisiblePresentations$core_phoneRelease", "onPresentationInvisible", "", "presentation", "onPresentationInvisible$core_phoneRelease", "onPresentationVisible", "onPresentationVisible$core_phoneRelease", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nAEPPresentable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AEPPresentable.kt\ncom/adobe/marketing/mobile/services/ui/common/PresentationObserver\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,513:1\n483#2,7:514\n1855#3,2:521\n1603#3,9:523\n1855#3:532\n1856#3:534\n1612#3:535\n1#4:533\n*S KotlinDebug\n*F\n+ 1 AEPPresentable.kt\ncom/adobe/marketing/mobile/services/ui/common/PresentationObserver\n*L\n506#1:514,7\n507#1:521,2\n510#1:523,9\n510#1:532\n510#1:534\n510#1:535\n510#1:533\n*E\n"})
public final class PresentationObserver {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<PresentationObserver> INSTANCE$delegate = LazyKt.lazy(new Function0<PresentationObserver>() { // from class: com.adobe.marketing.mobile.services.ui.common.PresentationObserver$Companion$INSTANCE$2
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final PresentationObserver m399invoke() {
            return new PresentationObserver(null);
        }
    });
    private final Map<String, WeakReference<Presentation<?>>> visiblePresentations;

    public /* synthetic */ PresentationObserver(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PresentationObserver() {
        this.visiblePresentations = new LinkedHashMap();
    }

    /* JADX INFO: compiled from: AEPPresentable.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/common/PresentationObserver$Companion;", "", "()V", "INSTANCE", "Lcom/adobe/marketing/mobile/services/ui/common/PresentationObserver;", "getINSTANCE$core_phoneRelease", "()Lcom/adobe/marketing/mobile/services/ui/common/PresentationObserver;", "INSTANCE$delegate", "Lkotlin/Lazy;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PresentationObserver getINSTANCE$core_phoneRelease() {
            return (PresentationObserver) PresentationObserver.INSTANCE$delegate.getValue();
        }
    }

    public final void onPresentationVisible$core_phoneRelease(Presentation<?> presentation) {
        Intrinsics.checkNotNullParameter(presentation, "presentation");
        this.visiblePresentations.put(presentation.getId(), new WeakReference<>(presentation));
    }

    public final void onPresentationInvisible$core_phoneRelease(Presentation<?> presentation) {
        Intrinsics.checkNotNullParameter(presentation, "presentation");
        this.visiblePresentations.remove(presentation.getId());
    }

    public final List<Presentation<?>> getVisiblePresentations$core_phoneRelease() {
        Map<String, WeakReference<Presentation<?>>> map = this.visiblePresentations;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, WeakReference<Presentation<?>>> entry : map.entrySet()) {
            if (entry.getValue().get() == null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            this.visiblePresentations.remove((String) it.next());
        }
        Collection<WeakReference<Presentation<?>>> collectionValues = this.visiblePresentations.values();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = collectionValues.iterator();
        while (it2.hasNext()) {
            Presentation presentation = (Presentation) ((WeakReference) it2.next()).get();
            if (presentation != null) {
                arrayList.add(presentation);
            }
        }
        return arrayList;
    }
}
