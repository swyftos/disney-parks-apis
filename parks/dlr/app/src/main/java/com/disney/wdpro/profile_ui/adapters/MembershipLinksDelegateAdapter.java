package com.disney.wdpro.profile_ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.model.adapter_items.LinkItem;
import com.disney.wdpro.profile_ui.model.adapter_items.LinkMembershipItem;
import com.disney.wdpro.profile_ui.utils.ProfileGlueTextUtilsKt;
import com.disney.wdpro.profile_ui.utils.ProfileUIViewUtils;
import com.disney.wdpro.service.model.Affiliations;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0012\u0013B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/MembershipLinksDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/profile_ui/adapters/MembershipLinksDelegateAdapter$LinkItemsViewHolder;", "Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem;", "Lcom/disney/wdpro/profile_ui/adapters/MembershipLinksDelegateAdapter$OnMembershipLinkClickedListener;", "onLinkClickedListener", "<init>", "(Lcom/disney/wdpro/profile_ui/adapters/MembershipLinksDelegateAdapter$OnMembershipLinkClickedListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/profile_ui/adapters/MembershipLinksDelegateAdapter$LinkItemsViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/profile_ui/adapters/MembershipLinksDelegateAdapter$LinkItemsViewHolder;Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem;)V", "Lcom/disney/wdpro/profile_ui/adapters/MembershipLinksDelegateAdapter$OnMembershipLinkClickedListener;", "LinkItemsViewHolder", "OnMembershipLinkClickedListener", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MembershipLinksDelegateAdapter implements com.disney.wdpro.commons.adapter.c<LinkItemsViewHolder, LinkMembershipItem> {

    @NotNull
    private OnMembershipLinkClickedListener onLinkClickedListener;

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\t0\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018R#\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR2\u0010\"\u001a \u0012\u0004\u0012\u00020\u000f\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160!0\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001b¨\u0006#"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/MembershipLinksDelegateAdapter$LinkItemsViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parentView", "<init>", "(Lcom/disney/wdpro/profile_ui/adapters/MembershipLinksDelegateAdapter;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkItem;", "item", "parent", "Landroid/view/View;", "cachedInflate", "(Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkItem;Landroid/view/ViewGroup;)Landroid/view/View;", "view", "setItemView", "(Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkItem;Landroid/view/View;)Landroid/view/View;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "itemType", "kotlin.jvm.PlatformType", "inflateView", "(Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;Landroid/view/ViewGroup;)Landroid/view/View;", "Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem;", "membershipItem", "", "bind", "(Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem;)V", "", "views", "Ljava/util/Map;", "getViews", "()Ljava/util/Map;", "", "Lkotlin/Pair;", "", "Lkotlin/reflect/KFunction0;", "layouts", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMembershipLinksDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MembershipLinksDelegateAdapter.kt\ncom/disney/wdpro/profile_ui/adapters/MembershipLinksDelegateAdapter$LinkItemsViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,88:1\n1617#2,9:89\n1869#2:98\n1870#2:100\n1626#2:101\n1869#2,2:102\n1#3:99\n1#3:104\n*S KotlinDebug\n*F\n+ 1 MembershipLinksDelegateAdapter.kt\ncom/disney/wdpro/profile_ui/adapters/MembershipLinksDelegateAdapter$LinkItemsViewHolder\n*L\n49#1:89,9\n49#1:98\n49#1:100\n49#1:101\n53#1:102,2\n49#1:99\n*E\n"})
    public final class LinkItemsViewHolder extends RecyclerView.g0 {

        @NotNull
        private final Map<Affiliations.Affiliation.AffiliationType, Pair<Integer, KFunction<Unit>>> layouts;
        final /* synthetic */ MembershipLinksDelegateAdapter this$0;

        @NotNull
        private final Map<Affiliations.Affiliation.AffiliationType, View> views;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LinkItemsViewHolder(@NotNull MembershipLinksDelegateAdapter membershipLinksDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.row_link_ap_mep, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parentView");
            this.this$0 = membershipLinksDelegateAdapter;
            this.views = new HashMap();
            this.layouts = MapsKt.mapOf(new Pair[]{TuplesKt.to(Affiliations.Affiliation.AffiliationType.PASSHOLDER, new Pair(Integer.valueOf(R.layout.link_ap_view), new MembershipLinksDelegateAdapter$LinkItemsViewHolder$layouts$1(membershipLinksDelegateAdapter.onLinkClickedListener))), TuplesKt.to(Affiliations.Affiliation.AffiliationType.MAIN_ENTRANCE_PASS, new Pair(Integer.valueOf(R.layout.link_mep_view), new MembershipLinksDelegateAdapter$LinkItemsViewHolder$layouts$2(membershipLinksDelegateAdapter.onLinkClickedListener)))});
        }

        private final View cachedInflate(LinkItem item, ViewGroup parent) {
            View view = this.views.get(item.getType());
            if (view != null) {
                return view;
            }
            View viewInflateView = inflateView(item.getType(), parent);
            if (viewInflateView == null) {
                return null;
            }
            this.views.put(item.getType(), viewInflateView);
            return viewInflateView;
        }

        private final View inflateView(Affiliations.Affiliation.AffiliationType itemType, ViewGroup parent) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(((RecyclerView.g0) this).itemView.getContext());
            Pair<Integer, KFunction<Unit>> pair = this.layouts.get(itemType);
            Intrinsics.checkNotNull(pair);
            return layoutInflaterFrom.inflate(((Number) pair.getFirst()).intValue(), parent, false);
        }

        private final View setItemView(LinkItem item, View view) {
            TextView textView = (TextView) view.findViewById(R.id.link_text);
            textView.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(textView.getContext(), item.getLinkTextRes(), new String[0]));
            textView.setEnabled(!item.getIsLinked());
            Pair<Integer, KFunction<Unit>> pair = this.layouts.get(item.getType());
            Intrinsics.checkNotNull(pair);
            final KFunction kFunction = (KFunction) pair.getSecond();
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.profile_ui.adapters.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MembershipLinksDelegateAdapter.LinkItemsViewHolder.setItemView$lambda$0$0(kFunction, view2);
                }
            });
            if (item.getIsLinked()) {
                textView.setImportantForAccessibility(2);
                Intrinsics.checkNotNull(textView);
                ProfileUIViewUtils.setTextAppearance(textView, R.style.TWDCFont_Heavy_C1_L);
                return view;
            }
            textView.setImportantForAccessibility(1);
            Intrinsics.checkNotNull(textView);
            ProfileUIViewUtils.setTextAppearance(textView, R.style.TWDCFont_Heavy_C1_N);
            return view;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setItemView$lambda$0$0(KFunction kFunction, View view) {
            ((Function0) kFunction).invoke();
        }

        public final void bind(@NotNull LinkMembershipItem membershipItem) {
            Intrinsics.checkNotNullParameter(membershipItem, "membershipItem");
            LinearLayout linearLayout = (LinearLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.link_passes_list);
            linearLayout.removeAllViews();
            List<LinkItem> items = membershipItem.getItems();
            ArrayList arrayList = new ArrayList();
            for (LinkItem linkItem : items) {
                Intrinsics.checkNotNull(linearLayout);
                View viewCachedInflate = cachedInflate(linkItem, linearLayout);
                if (viewCachedInflate != null) {
                    setItemView(linkItem, viewCachedInflate);
                } else {
                    viewCachedInflate = null;
                }
                if (viewCachedInflate != null) {
                    arrayList.add(viewCachedInflate);
                }
            }
            Intrinsics.checkNotNull(linearLayout);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                linearLayout.addView((View) it.next());
            }
        }

        @NotNull
        public final Map<Affiliations.Affiliation.AffiliationType, View> getViews() {
            return this.views;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/MembershipLinksDelegateAdapter$OnMembershipLinkClickedListener;", "", "onLinkAnnualPassClick", "", "onLinkMainEntrancePassClick", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnMembershipLinkClickedListener {
        void onLinkAnnualPassClick();

        void onLinkMainEntrancePassClick();
    }

    public MembershipLinksDelegateAdapter(@NotNull OnMembershipLinkClickedListener onMembershipLinkClickedListener) {
        Intrinsics.checkNotNullParameter(onMembershipLinkClickedListener, "onLinkClickedListener");
        this.onLinkClickedListener = onMembershipLinkClickedListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public LinkItemsViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new LinkItemsViewHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull LinkItemsViewHolder holder, @NotNull LinkMembershipItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
