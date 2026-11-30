package com.disney.wdpro.ma.support.core.vm;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aF\u0010\t\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0019\b\u0002\u0010\b\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001aF\u0010\t\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0019\b\u0002\u0010\b\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\f\u001aN\u0010\t\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0019\b\u0002\u0010\b\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\u000e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, d2 = {"Landroidx/lifecycle/r1;", "T", "Landroidx/fragment/app/Fragment;", "Landroidx/lifecycle/u1$c;", "factory", "Lkotlin/Function1;", MMEConstants.EMPTY, "Lkotlin/ExtensionFunctionType;", "body", "getViewModel", "(Landroidx/fragment/app/Fragment;Landroidx/lifecycle/u1$c;Lkotlin/jvm/functions/Function1;)Landroidx/lifecycle/r1;", "Landroidx/fragment/app/r;", "(Landroidx/fragment/app/r;Landroidx/lifecycle/u1$c;Lkotlin/jvm/functions/Function1;)Landroidx/lifecycle/r1;", "activity", "(Landroidx/fragment/app/Fragment;Landroidx/fragment/app/r;Landroidx/lifecycle/u1$c;Lkotlin/jvm/functions/Function1;)Landroidx/lifecycle/r1;", "ma-core_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class ViewComponentExtensionsKt {
    public static final /* synthetic */ <T extends r1> T getViewModel(Fragment fragment, u1.c cVar, Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(cVar, "factory");
        Intrinsics.checkNotNullParameter(function1, "body");
        u1 u1VarC = v1.c(fragment, cVar);
        Intrinsics.reifiedOperationMarker(4, "T");
        T t = (T) u1VarC.a(r1.class);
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
        u1 u1VarC = v1.c(fragment, cVar);
        Intrinsics.reifiedOperationMarker(4, "T");
        r1 r1VarA = u1VarC.a(r1.class);
        function1.invoke(r1VarA);
        return r1VarA;
    }

    public static final /* synthetic */ <T extends r1> T getViewModel(r rVar, u1.c cVar, Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        Intrinsics.checkNotNullParameter(cVar, "factory");
        Intrinsics.checkNotNullParameter(function1, "body");
        u1 u1VarD = v1.d(rVar, cVar);
        Intrinsics.reifiedOperationMarker(4, "T");
        T t = (T) u1VarD.a(r1.class);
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
        u1 u1VarD = v1.d(rVar, cVar);
        Intrinsics.reifiedOperationMarker(4, "T");
        r1 r1VarA = u1VarD.a(r1.class);
        function1.invoke(r1VarA);
        return r1VarA;
    }

    public static final /* synthetic */ <T extends r1> T getViewModel(Fragment fragment, r rVar, u1.c cVar, Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(rVar, "activity");
        Intrinsics.checkNotNullParameter(cVar, "factory");
        Intrinsics.checkNotNullParameter(function1, "body");
        u1 u1VarD = v1.d(rVar, cVar);
        Intrinsics.reifiedOperationMarker(4, "T");
        T t = (T) u1VarD.a(r1.class);
        function1.invoke(t);
        return t;
    }

    public static /* synthetic */ r1 getViewModel$default(Fragment fragment, r rVar, u1.c cVar, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            Intrinsics.needClassReification();
            function1 = AnonymousClass3.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(rVar, "activity");
        Intrinsics.checkNotNullParameter(cVar, "factory");
        Intrinsics.checkNotNullParameter(function1, "body");
        u1 u1VarD = v1.d(rVar, cVar);
        Intrinsics.reifiedOperationMarker(4, "T");
        r1 r1VarA = u1VarD.a(r1.class);
        function1.invoke(r1VarA);
        return r1VarA;
    }
}
