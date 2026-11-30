package com.disney.wdpro.dinecheckin.services.checkin.model;

import com.disney.wdpro.commons.adapter.g;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a7\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a9\u0010\r\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\u0002H\u0086\bø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a9\u0010\u000f\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\u0002H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u000e\u001a9\u0010\u0010\u001a\u00020\u0005\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\b\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\u0002H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0007\u001a?\u0010\u0010\u001a\u00020\u0005\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\b\u0012\u0004\u0012\u00020\t0\b2\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0011H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0012\u001a9\u0010\u0013\u001a\u00020\u0005\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\b\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\u0002H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0007\u001a+\u0010\u0015\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\u0015\u0010\u0016\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0017"}, d2 = {"T", "", "Lkotlin/Function1;", "", "predicate", "", "removeOfLast", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "", "Lcom/disney/wdpro/commons/adapter/g;", "model", "", "block", "onModelPosition", "(Ljava/util/List;Lcom/disney/wdpro/commons/adapter/g;Lkotlin/jvm/functions/Function1;)V", "onModelLastPosition", "onTypePosition", "Lkotlin/Function2;", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;)V", "onTypeLastPosition", "list", "containsOnly", "(Ljava/util/List;Ljava/util/List;)Z", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nListExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/ext/ListExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,83:1\n391#2,7:84\n363#2,7:91\n363#2,7:98\n391#2,7:105\n*S KotlinDebug\n*F\n+ 1 ListExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/ext/ListExtensionsKt\n*L\n17#1:84,7\n49#1:91,7\n61#1:98,7\n72#1:105,7\n*E\n"})
public final class ListExtensionsKt {
    public static final <T> boolean containsOnly(@NotNull List<? extends T> list, @NotNull List<? extends T> list2) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(list2, "list");
        return list.size() == list2.size() && list.containsAll(list2);
    }

    public static final void onModelLastPosition(@NotNull List<? extends g> list, @NotNull g gVar, @NotNull Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(gVar, "model");
        Intrinsics.checkNotNullParameter(function1, "block");
        int iLastIndexOf = list.lastIndexOf(gVar);
        if (iLastIndexOf != -1) {
            function1.invoke(Integer.valueOf(iLastIndexOf));
        }
    }

    public static final void onModelPosition(@NotNull List<? extends g> list, @NotNull g gVar, @NotNull Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(gVar, "model");
        Intrinsics.checkNotNullParameter(function1, "block");
        int iIndexOf = list.indexOf(gVar);
        if (iIndexOf != -1) {
            function1.invoke(Integer.valueOf(iIndexOf));
        }
    }

    public static final /* synthetic */ <T> void onTypeLastPosition(List<? extends g> list, Function1<? super Integer, Unit> function1) {
        int iNextIndex;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        ListIterator<? extends g> listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            g gVarPrevious = listIterator.previous();
            Intrinsics.reifiedOperationMarker(3, "T");
            if (gVarPrevious instanceof Object) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex != -1) {
            function1.invoke(Integer.valueOf(iNextIndex));
        }
    }

    public static final /* synthetic */ <T> void onTypePosition(List<? extends g> list, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        Iterator<? extends g> it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            g next = it.next();
            Intrinsics.reifiedOperationMarker(3, "T");
            if (next instanceof Object) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            function1.invoke(Integer.valueOf(i));
        }
    }

    public static final <T> void removeOfLast(@NotNull List<T> list, @NotNull Function1<? super T, Boolean> function1) {
        int iNextIndex;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(function1, "predicate");
        ListIterator<T> listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            } else if (((Boolean) function1.invoke(listIterator.previous())).booleanValue()) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex >= 0) {
            list.remove(iNextIndex);
        }
    }

    public static final /* synthetic */ <T> void onTypePosition(List<? extends g> list, Function2<? super Integer, ? super T, Unit> function2) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(function2, "block");
        Iterator<? extends g> it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            g next = it.next();
            Intrinsics.reifiedOperationMarker(3, "T");
            if (next instanceof Object) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            Integer numValueOf = Integer.valueOf(i);
            g gVar = list.get(i);
            Intrinsics.reifiedOperationMarker(1, "T");
            function2.invoke(numValueOf, gVar);
        }
    }
}
