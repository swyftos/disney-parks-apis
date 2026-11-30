package com.disney.wdpro.opp.dine.mvvm.core.ext;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import i0.c0;
import i0.s;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Li0/c0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getSpaceLeftToFill", "(Li0/c0;)I", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyListExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListExtensions.kt\ncom/disney/wdpro/opp/dine/mvvm/core/ext/LazyListExtensionsKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,22:1\n59#2:23\n90#3:24\n*S KotlinDebug\n*F\n+ 1 LazyListExtensions.kt\ncom/disney/wdpro/opp/dine/mvvm/core/ext/LazyListExtensionsKt\n*L\n14#1:23\n14#1:24\n*E\n"})
public final class LazyListExtensionsKt {
    public static final int getSpaceLeftToFill(@NotNull c0 c0Var) {
        Intrinsics.checkNotNullParameter(c0Var, "<this>");
        s sVar = (s) CollectionsKt.lastOrNull(c0Var.h());
        if (sVar == null) {
            return -1;
        }
        int offset = sVar.getOffset() + sVar.getSize();
        int iA = (int) (c0Var.a() & 4294967295L);
        if (iA >= offset) {
            return iA - offset;
        }
        return 0;
    }
}
