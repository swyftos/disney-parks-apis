package com.disney.wdpro.mmdp.common.viewmodel;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.lifecycle.e0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aF\u0010\t\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0019\b\u0002\u0010\b\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007H\u0080\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001aF\u0010\t\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0019\b\u0002\u0010\b\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007H\u0080\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\f\u001aQ\u0010\u0012\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\r\"\u000e\b\u0001\u0010\u000f*\b\u0012\u0004\u0012\u00028\u00000\u000e*\u00020\u00102\u0006\u0010\u0011\u001a\u00028\u00012\u0016\b\u0004\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a5\u0010\u0014\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\r\"\u000e\b\u0001\u0010\u000f*\b\u0012\u0004\u0012\u00028\u00000\u000e*\u00020\u00102\u0006\u0010\u0011\u001a\u00028\u0001H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001aQ\u0010\u0016\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\r\"\u000e\b\u0001\u0010\u000f*\b\u0012\u0004\u0012\u00028\u00000\u000e*\u00020\u00102\u0006\u0010\u0011\u001a\u00028\u00012\u0016\b\u0004\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0013\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0017"}, d2 = {"Landroidx/lifecycle/r1;", "T", "Landroidx/fragment/app/Fragment;", "Landroidx/lifecycle/u1$c;", "factory", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "body", "getViewModel", "(Landroidx/fragment/app/Fragment;Landroidx/lifecycle/u1$c;Lkotlin/jvm/functions/Function1;)Landroidx/lifecycle/r1;", "Landroidx/fragment/app/r;", "(Landroidx/fragment/app/r;Landroidx/lifecycle/u1$c;Lkotlin/jvm/functions/Function1;)Landroidx/lifecycle/r1;", "", "Landroidx/lifecycle/m0;", "L", "Landroidx/lifecycle/e0;", "liveData", "observe", "(Landroidx/lifecycle/e0;Landroidx/lifecycle/m0;Lkotlin/jvm/functions/Function1;)V", "unObserve", "(Landroidx/lifecycle/e0;Landroidx/lifecycle/m0;)V", "reObserve", "mmdp-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewModelExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExtensions.kt\ncom/disney/wdpro/mmdp/common/viewmodel/ViewModelExtensionsKt\n*L\n1#1,44:1\n29#1:45\n*S KotlinDebug\n*F\n+ 1 ViewModelExtensions.kt\ncom/disney/wdpro/mmdp/common/viewmodel/ViewModelExtensionsKt\n*L\n42#1:45\n*E\n"})
public final class ViewModelExtensionsKt {

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.common.viewmodel.ViewModelExtensionsKt$observe$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nViewModelExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExtensions.kt\ncom/disney/wdpro/mmdp/common/viewmodel/ViewModelExtensionsKt$observe$1\n*L\n1#1,44:1\n*E\n"})
    public static final class C00011<T> implements s0 {
        final /* synthetic */ Function1<T, Unit> $body;

        /* JADX WARN: Multi-variable type inference failed */
        public C00011(Function1<? super T, Unit> function1) {
            this.$body = function1;
        }

        public final void onChanged(T t) {
            this.$body.invoke(t);
        }
    }

    public static final /* synthetic */ <T extends r1> T getViewModel(Fragment fragment, u1.c cVar, Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(cVar, "factory");
        Intrinsics.checkNotNullParameter(function1, "body");
        u1 u1VarD = v1.d(fragment, cVar);
        Intrinsics.reifiedOperationMarker(4, "T");
        T t = (T) u1VarD.a(r1.class);
        function1.invoke(t);
        return t;
    }

    public static /* synthetic */ r1 getViewModel$default(Fragment fragment, u1.c cVar, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            Intrinsics.needClassReification();
            function1 = AnonymousClass1.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(cVar, "factory");
        Intrinsics.checkNotNullParameter(function1, "body");
        u1 u1VarD = v1.d(fragment, cVar);
        Intrinsics.reifiedOperationMarker(4, "T");
        r1 r1VarA = u1VarD.a(r1.class);
        function1.invoke(r1VarA);
        return r1VarA;
    }

    public static final <T, L extends m0<T>> void observe(@NotNull e0 e0Var, @NotNull L l, @NotNull Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(e0Var, "<this>");
        Intrinsics.checkNotNullParameter(l, "liveData");
        Intrinsics.checkNotNullParameter(function1, "body");
        l.observe(e0Var, new C00011(function1));
    }

    public static final <T, L extends m0<T>> void reObserve(@NotNull e0 e0Var, @NotNull L l, @NotNull Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(e0Var, "<this>");
        Intrinsics.checkNotNullParameter(l, "liveData");
        Intrinsics.checkNotNullParameter(function1, "body");
        unObserve(e0Var, l);
        l.observe(e0Var, new C00011(function1));
    }

    public static final <T, L extends m0<T>> void unObserve(@NotNull e0 e0Var, @NotNull L l) {
        Intrinsics.checkNotNullParameter(e0Var, "<this>");
        Intrinsics.checkNotNullParameter(l, "liveData");
        l.removeObservers(e0Var);
    }

    public static final /* synthetic */ <T extends r1> T getViewModel(r rVar, u1.c cVar, Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        Intrinsics.checkNotNullParameter(cVar, "factory");
        Intrinsics.checkNotNullParameter(function1, "body");
        u1 u1VarF = v1.f(rVar, cVar);
        Intrinsics.reifiedOperationMarker(4, "T");
        T t = (T) u1VarF.a(r1.class);
        function1.invoke(t);
        return t;
    }

    public static /* synthetic */ r1 getViewModel$default(r rVar, u1.c cVar, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            Intrinsics.needClassReification();
            function1 = AnonymousClass2.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        Intrinsics.checkNotNullParameter(cVar, "factory");
        Intrinsics.checkNotNullParameter(function1, "body");
        u1 u1VarF = v1.f(rVar, cVar);
        Intrinsics.reifiedOperationMarker(4, "T");
        r1 r1VarA = u1VarF.a(r1.class);
        function1.invoke(r1VarA);
        return r1VarA;
    }
}
