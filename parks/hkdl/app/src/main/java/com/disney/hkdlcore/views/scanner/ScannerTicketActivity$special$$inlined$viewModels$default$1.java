package com.disney.hkdlcore.views.scanner;

import androidx.lifecycle.u1;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nActivityViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt$viewModels$factoryPromise$2\n*L\n1#1,83:1\n*E\n"})
public final class ScannerTicketActivity$special$$inlined$viewModels$default$1 implements Function0<u1.c> {
    final /* synthetic */ androidx.activity.s $this_viewModels;

    public ScannerTicketActivity$special$$inlined$viewModels$default$1(androidx.activity.s sVar) {
        this.$this_viewModels = sVar;
    }

    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final u1.c m337invoke() {
        return this.$this_viewModels.getDefaultViewModelProviderFactory();
    }
}
