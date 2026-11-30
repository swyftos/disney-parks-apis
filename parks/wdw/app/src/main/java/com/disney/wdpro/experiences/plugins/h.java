package com.disney.wdpro.experiences.plugins;

import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J=\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/experiences/plugins/h;", "", "Lcom/disney/wdpro/experiences/plugins/m;", "newRelicReporter", "<init>", "(Lcom/disney/wdpro/experiences/plugins/m;)V", "Lcom/disney/wdpro/experiences/plugins/k;", "module", "Lcom/disney/wdpro/experiences/plugins/l;", "eventType", "Lcom/disney/wdpro/experiences/plugins/j;", CallDialogFragment.MESSAGE_ARGS, "", "", "attributes", "", "a", "(Lcom/disney/wdpro/experiences/plugins/k;Lcom/disney/wdpro/experiences/plugins/l;Lcom/disney/wdpro/experiences/plugins/j;Ljava/util/Map;)V", "Lcom/disney/wdpro/experiences/plugins/m;", "experiences-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExperienceLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExperienceLogger.kt\ncom/disney/wdpro/experiences/plugins/ExperienceLogger\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,190:1\n463#2:191\n413#2:192\n1252#3,4:193\n*S KotlinDebug\n*F\n+ 1 ExperienceLogger.kt\ncom/disney/wdpro/experiences/plugins/ExperienceLogger\n*L\n19#1:191\n19#1:192\n19#1:193,4\n*E\n"})
public final class h {
    public static final int $stable = 8;

    @NotNull
    private final m newRelicReporter;

    @Inject
    public h(@NotNull m mVar) {
        Intrinsics.checkNotNullParameter(mVar, "newRelicReporter");
        this.newRelicReporter = mVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void b(h hVar, k kVar, l lVar, j jVar, Map map, int i, Object obj) {
        if ((i & 8) != 0) {
            map = MapsKt.emptyMap();
        }
        hVar.a(kVar, lVar, jVar, map);
    }

    public final void a(@NotNull k module, @NotNull l eventType, @NotNull j message, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(message, CallDialogFragment.MESSAGE_ARGS);
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(attributes.size()));
        Iterator<T> it = attributes.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (!(value instanceof Integer) && !(value instanceof Double) && !(value instanceof Boolean) && !(value instanceof String)) {
                value = String.valueOf(value);
            }
            linkedHashMap.put(key, value);
        }
        this.newRelicReporter.a("Mobile_Experiences", module.name(), MapsKt.plus(MapsKt.mapOf(new Pair[]{TuplesKt.to("Type", eventType.getRawValue()), TuplesKt.to("Message", message.getValue())}), linkedHashMap));
    }
}
