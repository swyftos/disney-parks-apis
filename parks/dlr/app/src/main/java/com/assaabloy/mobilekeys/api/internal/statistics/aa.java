package com.assaabloy.mobilekeys.api.internal.statistics;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface aa extends k {

    public static final class a {
        @NotNull
        public static List<z> c(@NotNull aa aaVar, @NotNull Iterable<? extends z> iterable) {
            Intrinsics.checkNotNullParameter(iterable, "");
            ArrayList arrayList = new ArrayList();
            Iterator<? extends z> it = iterable.iterator();
            while (it.hasNext()) {
                z zVarC = aaVar.c(it.next());
                if (zVarC != null) {
                    arrayList.add(zVarC);
                }
            }
            return arrayList;
        }
    }

    @Nullable
    z c(@NotNull z zVar);
}
