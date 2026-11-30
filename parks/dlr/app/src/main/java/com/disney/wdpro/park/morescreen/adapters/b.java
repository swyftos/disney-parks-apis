package com.disney.wdpro.park.morescreen.adapters;

import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.park.model.ActionItemWithStringIcon;
import com.disney.wdpro.park.morescreen.adapters.delegates.f;
import d40.d;
import e40.FeatureMenuItem;
import e40.MoreMenuItem;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B,\b\u0007\u0012!\b\u0001\u0010\u0007\u001a\u001b\u0012\u0004\u0012\u00020\u0004\u0012\u0011\u0012\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0005¢\u0006\u0002\b\u00060\u0003¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R-\u0010\u0007\u001a\u001b\u0012\u0004\u0012\u00020\u0004\u0012\u0011\u0012\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0005¢\u0006\u0002\b\u00060\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R=\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\n0\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/park/morescreen/adapters/b;", "Lcom/disney/wdpro/commons/adapter/b;", "Ld40/d;", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "Lkotlin/jvm/JvmSuppressWildcards;", "sectionAdapters", "<init>", "(Ljava/util/Map;)V", "", "clearItems", "()V", "", "Lcom/disney/wdpro/commons/adapter/g;", "sections", "M", "(Ljava/util/List;)V", "Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;", "actionItem", "q", "(Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;)V", "Ljava/util/Map;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "onNavigationRequest", "Lkotlin/jvm/functions/Function1;", "getOnNavigationRequest", "()Lkotlin/jvm/functions/Function1;", "O", "(Lkotlin/jvm/functions/Function1;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b extends com.disney.wdpro.commons.adapter.b implements d {
    public static final int $stable = 8;

    @NotNull
    private Function1<? super ActionItemWithStringIcon, Unit> onNavigationRequest;

    @NotNull
    private final Map<Integer, c<?, ?>> sectionAdapters;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/park/morescreen/adapters/b$a", "Landroidx/recyclerview/widget/RecyclerView$j;", "", "onChanged", "()V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMoreAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoreAdapter.kt\ncom/disney/wdpro/park/morescreen/adapters/MoreAdapter$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,87:1\n1869#2,2:88\n*S KotlinDebug\n*F\n+ 1 MoreAdapter.kt\ncom/disney/wdpro/park/morescreen/adapters/MoreAdapter$1\n*L\n35#1:88,2\n*E\n"})
    public static final class a extends RecyclerView.j {
        a() {
        }

        public void onChanged() {
            List<g> list = ((e) b.this).items;
            Intrinsics.checkNotNullExpressionValue(list, "access$getItems$p(...)");
            int i = 0;
            int i2 = 0;
            for (g gVar : list) {
                if (gVar instanceof FeatureMenuItem) {
                    FeatureMenuItem featureMenuItem = (FeatureMenuItem) gVar;
                    if (featureMenuItem.a().getFirst() != null) {
                        i2++;
                        ActionItemWithStringIcon actionItemWithStringIcon = (ActionItemWithStringIcon) featureMenuItem.a().getFirst();
                        if (actionItemWithStringIcon != null) {
                            actionItemWithStringIcon.setAccessibilityPosition(i2);
                        }
                    }
                    if (featureMenuItem.a().getSecond() != null) {
                        i2++;
                        ActionItemWithStringIcon actionItemWithStringIcon2 = (ActionItemWithStringIcon) featureMenuItem.a().getSecond();
                        if (actionItemWithStringIcon2 != null) {
                            actionItemWithStringIcon2.setAccessibilityPosition(i2);
                        }
                    }
                } else if (gVar instanceof MoreMenuItem) {
                    i++;
                    ((MoreMenuItem) gVar).getActionItem().setAccessibilityPosition(i);
                }
            }
            for (Map.Entry entry : b.this.sectionAdapters.entrySet()) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                c cVar = (c) entry.getValue();
                if (cVar instanceof com.disney.wdpro.park.morescreen.adapters.delegates.a) {
                    ((com.disney.wdpro.park.morescreen.adapters.delegates.a) cVar).f(i2);
                } else if (cVar instanceof f) {
                    ((f) cVar).g(i);
                }
                d40.b bVar = cVar instanceof d40.b ? (d40.b) cVar : null;
                if (bVar != null) {
                    bVar.u(b.this);
                }
                ((e) b.this).delegateAdapters.k(iIntValue, cVar);
            }
        }
    }

    @Inject
    public b(@Named("more_adapters") @NotNull Map<Integer, c<?, ?>> map) {
        Intrinsics.checkNotNullParameter(map, "sectionAdapters");
        this.sectionAdapters = map;
        this.onNavigationRequest = new Function1() { // from class: com.disney.wdpro.park.morescreen.adapters.a
            public final Object invoke(Object obj) {
                return b.N((ActionItemWithStringIcon) obj);
            }
        };
        ((e) this).delegateAdapters = new m1(0, 1, (DefaultConstructorMarker) null);
        registerAdapterDataObserver(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N(ActionItemWithStringIcon actionItemWithStringIcon) {
        Intrinsics.checkNotNullParameter(actionItemWithStringIcon, "it");
        return Unit.INSTANCE;
    }

    private final void clearItems() {
        ((e) this).items.clear();
        notifyDataSetChanged();
    }

    public final void M(@NotNull List<? extends g> sections) {
        Intrinsics.checkNotNullParameter(sections, "sections");
        clearItems();
        ((e) this).items.addAll(sections);
        notifyDataSetChanged();
    }

    public final void O(@NotNull Function1<? super ActionItemWithStringIcon, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onNavigationRequest = function1;
    }

    @Override // d40.d
    public void q(@NotNull ActionItemWithStringIcon actionItem) {
        Intrinsics.checkNotNullParameter(actionItem, "actionItem");
        this.onNavigationRequest.invoke(actionItem);
    }
}
