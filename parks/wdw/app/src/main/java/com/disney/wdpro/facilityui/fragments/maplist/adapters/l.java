package com.disney.wdpro.facilityui.fragments.maplist.adapters;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.dashboard.ActionHandler;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001+B;\u00122\u0010\b\u001a.\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u0005\u0012\u001a\u0012\u0018\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\u0005\u0012\t\u0012\u00070\u0002¢\u0006\u0002\b\u00050\u00060\u0003¢\u0006\u0002\b\u0005¢\u0006\u0004\b\t\u0010\nJB\u0010\u0011\u001a\u00020\u000f21\u0010\u0010\u001a-\u0012#\u0012!\u0012\u0006\b\u0000\u0012\u00020\u0007\u0012\u0006\b\u0000\u0012\u00020\u00020\u0006¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u001b\u0010&\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00060%¢\u0006\u0004\b&\u0010'R$\u0010)\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/l;", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/m;", "Lcom/disney/wdpro/commons/adapter/g;", "", "", "Lkotlin/jvm/JvmSuppressWildcards;", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/n;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "delegateAdapters", "<init>", "(Ljava/util/Map;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "adapter", "", "method", "p0", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "l0", "(Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/o$a;", "imageDownloadListener", "n0", "(Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/o$a;)V", "g0", "()V", "", "isDisplayingForStack", "i0", "(Z)V", "Lbp/a;", "mapBubbleCtaStyle", "q0", "(Lbp/a;)V", "", "k0", "()Ljava/util/List;", "Lso/k;", "onItemClickListener", "Lkotlin/jvm/functions/Function1;", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGenericMapListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericMapListAdapter.kt\ncom/disney/wdpro/facilityui/fragments/maplist/adapters/GenericMapListAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,79:1\n1586#2:80\n1661#2,3:81\n*S KotlinDebug\n*F\n+ 1 GenericMapListAdapter.kt\ncom/disney/wdpro/facilityui/fragments/maplist/adapters/GenericMapListAdapter\n*L\n68#1:80\n68#1:81,3\n*E\n"})
public final class l extends m<com.disney.wdpro.commons.adapter.g> {

    @Nullable
    private Function1<? super so.k, Unit> onItemClickListener;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J%\u0010\u0006\u001a\u00020\u00042\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/l$a;", "", "Lkotlin/Function1;", "Lso/k;", "", "listener", "d", "(Lkotlin/jvm/functions/Function1;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void d(@Nullable Function1<? super so.k, Unit> listener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(@NotNull Map<Integer, n<RecyclerView.g0, com.disney.wdpro.commons.adapter.g>> map) {
        super(map);
        Intrinsics.checkNotNullParameter(map, "delegateAdapters");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h0(n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "it");
        if (nVar instanceof o) {
            ((o) nVar).b();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j0(boolean z, n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "it");
        nVar.j(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m0(ActionHandler actionHandler, n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "it");
        if (nVar instanceof f) {
            ((f) nVar).c(actionHandler);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o0(o.a aVar, n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "it");
        if (nVar instanceof o) {
            ((o) nVar).a(aVar);
        }
        return Unit.INSTANCE;
    }

    private final void p0(Function1<? super n<? super RecyclerView.g0, ? super com.disney.wdpro.commons.adapter.g>, Unit> method) {
        int iP = getDelegateAdapters().p();
        for (int i = 0; i < iP; i++) {
            n nVar = (n) getDelegateAdapters().e(getDelegateAdapters().j(i));
            if (nVar != null) {
                method.invoke(nVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r0(bp.a aVar, n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "it");
        nVar.l(aVar);
        return Unit.INSTANCE;
    }

    public final void g0() {
        p0(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.maplist.adapters.k
            public final Object invoke(Object obj) {
                return l.h0((n) obj);
            }
        });
    }

    public final void i0(final boolean isDisplayingForStack) {
        p0(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.maplist.adapters.g
            public final Object invoke(Object obj) {
                return l.j0(isDisplayingForStack, (n) obj);
            }
        });
    }

    @NotNull
    public final List<n<?, ?>> k0() {
        IntRange intRangeUntil = RangesKt.until(0, getDelegateAdapters().p());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        IntIterator it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add((n) getDelegateAdapters().r(it.nextInt()));
        }
        return arrayList;
    }

    public final void l0(@Nullable final ActionHandler actionHandler) {
        p0(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.maplist.adapters.i
            public final Object invoke(Object obj) {
                return l.m0(actionHandler, (n) obj);
            }
        });
    }

    public final void n0(@NotNull final o.a imageDownloadListener) {
        Intrinsics.checkNotNullParameter(imageDownloadListener, "imageDownloadListener");
        p0(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.maplist.adapters.h
            public final Object invoke(Object obj) {
                return l.o0(imageDownloadListener, (n) obj);
            }
        });
    }

    public final void q0(@NotNull final bp.a mapBubbleCtaStyle) {
        Intrinsics.checkNotNullParameter(mapBubbleCtaStyle, "mapBubbleCtaStyle");
        p0(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.maplist.adapters.j
            public final Object invoke(Object obj) {
                return l.r0(mapBubbleCtaStyle, (n) obj);
            }
        });
    }
}
