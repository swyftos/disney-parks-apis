package com.disney.wdpro.opp.dine.mvvm.router.presentation;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.disney.wdpro.opp.dine.databinding.MobileOrderHomeLoaderBinding;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.router.presentation.ComposableSingletons$MobileOrderRouterActivityKt$lambda$-1462529529$1$1$1$1, reason: invalid class name */
/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class ComposableSingletons$MobileOrderRouterActivityKt$lambda$1462529529$1$1$1$1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, MobileOrderHomeLoaderBinding> {
    public static final ComposableSingletons$MobileOrderRouterActivityKt$lambda$1462529529$1$1$1$1 INSTANCE = new ComposableSingletons$MobileOrderRouterActivityKt$lambda$1462529529$1$1$1$1();

    ComposableSingletons$MobileOrderRouterActivityKt$lambda$1462529529$1$1$1$1() {
        super(3, MobileOrderHomeLoaderBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/disney/wdpro/opp/dine/databinding/MobileOrderHomeLoaderBinding;", 0);
    }

    public final MobileOrderHomeLoaderBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        Intrinsics.checkNotNullParameter(layoutInflater, "p0");
        return MobileOrderHomeLoaderBinding.inflate(layoutInflater, viewGroup, z);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((LayoutInflater) obj, (ViewGroup) obj2, ((Boolean) obj3).booleanValue());
    }
}
