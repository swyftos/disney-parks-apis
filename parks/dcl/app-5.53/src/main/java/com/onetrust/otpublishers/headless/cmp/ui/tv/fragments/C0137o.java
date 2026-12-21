package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.text.Spannable;
import android.text.style.ClickableSpan;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 OTCMPTVPCGroupDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVPCGroupDetailFragment\n*L\n1#1,328:1\n1631#2:329\n*E\n"})
public final class C0137o<T> implements Comparator {
    public final /* synthetic */ Spannable a;

    public C0137o(Spannable spannable) {
        this.a = spannable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        return ComparisonsKt.compareValues(Integer.valueOf(this.a.getSpanStart((ClickableSpan) t2)), Integer.valueOf(this.a.getSpanStart((ClickableSpan) t)));
    }
}
