package com.disney.id.android.ui;

import androidx.activity.s;
import androidx.lifecycle.u1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Landroidx/lifecycle/u1$c;", "invoke", "()Landroidx/lifecycle/u1$c;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
@SourceDebugExtension({"SMAP\nActivityViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt$viewModels$factoryPromise$2\n*L\n1#1,74:1\n*E\n"})
public final class BiometricActivity$special$$inlined$viewModels$default$1 extends Lambda implements Function0<u1.c> {
    final /* synthetic */ s $this_viewModels;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricActivity$special$$inlined$viewModels$default$1(s sVar) {
        super(0);
        this.$this_viewModels = sVar;
    }

    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final u1.c m220invoke() {
        return this.$this_viewModels.getDefaultViewModelProviderFactory();
    }
}
