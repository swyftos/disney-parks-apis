package com.disney.wdpro.commons.monitor;

import com.disney.wdpro.commons.adapter.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.ext.AdapterExtKt, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\u001a+\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a3\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0005\u0010\t\u001a1\u0010\f\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/commons/adapter/g;", "T", "Lcom/disney/wdpro/commons/adapter/e;", "recyclerViewType", "", "addIfPresent", "(Lcom/disney/wdpro/commons/adapter/e;Lcom/disney/wdpro/commons/adapter/g;)V", "", "index", "(Lcom/disney/wdpro/commons/adapter/e;ILcom/disney/wdpro/commons/adapter/g;)V", "", "recyclerViewTypeList", "addAllIfPresent", "(Lcom/disney/wdpro/commons/adapter/e;Ljava/util/List;)V", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class g {
    public static final <T extends com.disney.wdpro.commons.adapter.g> void addAllIfPresent(@NotNull e<T> eVar, @Nullable List<? extends T> list) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        if (list != null) {
            eVar.getItems().addAll(list);
        }
    }

    public static final <T extends com.disney.wdpro.commons.adapter.g> void addIfPresent(@NotNull e<T> eVar, @Nullable T t) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        if (t != null) {
            eVar.getItems().add(t);
        }
    }

    public static final <T extends com.disney.wdpro.commons.adapter.g> void addIfPresent(@NotNull e<T> eVar, int i, @Nullable T t) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        if (t != null) {
            eVar.getItems().add(i, t);
        }
    }
}
