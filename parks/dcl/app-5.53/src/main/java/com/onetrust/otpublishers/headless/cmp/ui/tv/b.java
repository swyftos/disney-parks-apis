package com.onetrust.otpublishers.headless.cmp.ui.tv;

import java.util.Comparator;
import kotlin.Triple;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 OTCMPTVButtonOrderingHelper.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/OTCMPTVButtonOrderingHelper\n*L\n1#1,328:1\n190#2:329\n*E\n"})
public final class b<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        return ComparisonsKt.compareValues((Integer) ((Triple) t).getFirst(), (Integer) ((Triple) t2).getFirst());
    }
}
