package com.disney.wdpro.paymentsui.viewmodel;

import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000e\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "Landroidx/lifecycle/u1$c;", "Ljavax/inject/Provider;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "provider", "<init>", "(Ljavax/inject/Provider;)V", "", "clearViewModel", "()V", "Landroidx/lifecycle/r1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/r1;", "Ljavax/inject/Provider;", "getProvider", "()Ljavax/inject/Provider;", "", "viewModel", "Ljava/lang/Object;", "getViewModel$dpay_ui_release", "()Ljava/lang/Object;", "setViewModel$dpay_ui_release", "(Ljava/lang/Object;)V", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentViewModel.kt\ncom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1446:1\n1#2:1447\n*E\n"})
public final class PaymentViewModelFactory implements u1.c {

    @NotNull
    private final Provider<PaymentViewModel> provider;

    @Nullable
    private Object viewModel;

    public PaymentViewModelFactory(@NotNull Provider<PaymentViewModel> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.provider = provider;
    }

    public final void clearViewModel() {
        this.viewModel = null;
    }

    @NotNull
    public /* bridge */ <T extends r1> T create(@NotNull Class<T> cls, @NotNull z5.a aVar) {
        return (T) super.create(cls, aVar);
    }

    @NotNull
    public final Provider<PaymentViewModel> getProvider() {
        return this.provider;
    }

    @Nullable
    /* JADX INFO: renamed from: getViewModel$dpay_ui_release, reason: from getter */
    public final Object getViewModel() {
        return this.viewModel;
    }

    public final void setViewModel$dpay_ui_release(@Nullable Object obj) {
        this.viewModel = obj;
    }

    @NotNull
    public /* bridge */ <T extends r1> T create(@NotNull KClass<T> kClass, @NotNull z5.a aVar) {
        return (T) super.create(kClass, aVar);
    }

    @NotNull
    public <T extends r1> T create(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Object obj = this.viewModel;
        if (obj != null) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory.create");
            T t = (T) obj;
            if (t != null) {
                return t;
            }
        }
        Object obj2 = this.provider.get();
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type T of com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory.create");
        T t2 = (T) obj2;
        this.viewModel = t2;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory.create");
        return t2;
    }
}
