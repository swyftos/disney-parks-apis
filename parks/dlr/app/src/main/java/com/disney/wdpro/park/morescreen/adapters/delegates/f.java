package com.disney.wdpro.park.morescreen.adapters.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.park.a7;
import com.disney.wdpro.park.model.ActionItemWithStringIcon;
import com.disney.wdpro.park.u6;
import com.disney.wdpro.park.w6;
import com.disney.wdpro.park.y6;
import com.disney.wdpro.park.z6;
import com.disney.wdpro.support.views.n;
import e40.MoreMenuItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000  2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u001c\u0017B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\f\u001a\u00020\u000b2\n\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0012\u001a\u00020\u000b2\n\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u00020\u00148\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\n\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/park/morescreen/adapters/delegates/f;", "Ld40/b;", "Lcom/disney/wdpro/park/morescreen/adapters/delegates/f$b;", "Le40/g;", "<init>", "()V", "holder", "row", "", "accessibilityPosition", "sizeList", "", "f", "(Lcom/disney/wdpro/park/morescreen/adapters/delegates/f$b;Le40/g;II)V", "Landroid/view/ViewGroup;", "parent", "e", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/park/morescreen/adapters/delegates/f$b;", "d", "(Lcom/disney/wdpro/park/morescreen/adapters/delegates/f$b;Le40/g;)V", "Ld40/d;", "navigationRequestListener", "Ld40/d;", "a", "()Ld40/d;", "u", "(Ld40/d;)V", "I", "b", "()I", "g", "(I)V", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMoreMenuItemDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoreMenuItemDelegateAdapter.kt\ncom/disney/wdpro/park/morescreen/adapters/delegates/MoreMenuItemDelegateAdapter\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,128:1\n299#2,2:129\n299#2,2:131\n327#2,4:134\n1#3:133\n*S KotlinDebug\n*F\n+ 1 MoreMenuItemDelegateAdapter.kt\ncom/disney/wdpro/park/morescreen/adapters/delegates/MoreMenuItemDelegateAdapter\n*L\n37#1:129,2\n39#1:131,2\n42#1:134,4\n*E\n"})
public final class f implements d40.b<b, MoreMenuItem> {
    private static final long DEBOUNCE_INTERVAL = 1000;
    public d40.d navigationRequestListener;
    private int sizeList;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\b\u001a\u0004\b\u0012\u0010\nR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/park/morescreen/adapters/delegates/f$b;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/park/morescreen/adapters/delegates/f;Landroid/view/View;)V", "Landroid/widget/TextView;", "content", "Landroid/widget/TextView;", "d", "()Landroid/widget/TextView;", "icon", "g", "divider", "Landroid/view/View;", "f", "()Landroid/view/View;", "badgeMessage", "c", "Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;", "currentActionItem", "Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;", "e", "()Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;", "h", "(Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends RecyclerView.g0 {

        @NotNull
        private final TextView badgeMessage;

        @NotNull
        private final TextView content;

        @Nullable
        private ActionItemWithStringIcon currentActionItem;

        @NotNull
        private final View divider;

        @NotNull
        private final TextView icon;
        final /* synthetic */ f this$0;

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/park/morescreen/adapters/delegates/f$b$a", "Lcom/disney/wdpro/support/views/n;", "Landroid/view/View;", "v", "", "onDebouncedClick", "(Landroid/view/View;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a extends n {
            final /* synthetic */ f this$1;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(f fVar) {
                super(f.DEBOUNCE_INTERVAL);
                this.this$1 = fVar;
            }

            public void onDebouncedClick(View v) {
                ActionItemWithStringIcon currentActionItem = b.this.getCurrentActionItem();
                if (currentActionItem != null) {
                    f fVar = this.this$1;
                    if (currentActionItem.getNavigationEntry() != null) {
                        fVar.a().q(currentActionItem);
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull f fVar, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = fVar;
            View viewFindViewById = view.findViewById(w6.content);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.content = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(w6.icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.icon = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(w6.divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.divider = viewFindViewById3;
            View viewFindViewById4 = view.findViewById(w6.badge_message);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.badgeMessage = (TextView) viewFindViewById4;
            view.setOnClickListener(new a(fVar));
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final TextView getBadgeMessage() {
            return this.badgeMessage;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final TextView getContent() {
            return this.content;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final ActionItemWithStringIcon getCurrentActionItem() {
            return this.currentActionItem;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final View getDivider() {
            return this.divider;
        }

        @NotNull
        /* JADX INFO: renamed from: g, reason: from getter */
        public final TextView getIcon() {
            return this.icon;
        }

        public final void h(@Nullable ActionItemWithStringIcon actionItemWithStringIcon) {
            this.currentActionItem = actionItemWithStringIcon;
        }
    }

    private final void f(b holder, MoreMenuItem row, int accessibilityPosition, int sizeList) {
        Integer messages = row.getActionItem().getMessages();
        int iIntValue = messages != null ? messages.intValue() : 0;
        if (iIntValue <= 0) {
            com.disney.wdpro.support.util.b.z(((RecyclerView.g0) holder).itemView, new String[]{row.getActionItem().getAccessibilityText(), m.e(((RecyclerView.g0) holder).itemView.getContext().getString(a7.finder_list_adapter_position_in_list), new Object[]{Integer.valueOf(accessibilityPosition), Integer.valueOf(sizeList)}), ((RecyclerView.g0) holder).itemView.getContext().getString(a7.accessibility_button_suffix)});
            return;
        }
        String quantityString = ((RecyclerView.g0) holder).itemView.getContext().getResources().getQuantityString(z6.new_badges, iIntValue, Integer.valueOf(iIntValue));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        com.disney.wdpro.support.util.b.z(((RecyclerView.g0) holder).itemView, new String[]{row.getActionItem().getAccessibilityText(), m.e(((RecyclerView.g0) holder).itemView.getContext().getString(a7.finder_list_adapter_position_in_list_with_badges), new Object[]{Integer.valueOf(accessibilityPosition), Integer.valueOf(sizeList), Integer.valueOf(iIntValue), quantityString}), ((RecyclerView.g0) holder).itemView.getContext().getString(a7.accessibility_button_suffix)});
    }

    @NotNull
    public d40.d a() {
        d40.d dVar = this.navigationRequestListener;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationRequestListener");
        return null;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public int getSizeList() {
        return this.sizeList;
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull b holder, @NotNull MoreMenuItem row) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(row, "row");
        holder.h(row.getActionItem());
        ActionItemWithStringIcon actionItem = row.getActionItem();
        holder.getContent().setText(actionItem.getTitle());
        holder.getIcon().setText(actionItem.getStringIcon());
        holder.getDivider().setVisibility(row.getIsLastItem() ? 8 : 0);
        TextView badgeMessage = holder.getBadgeMessage();
        Integer messages = actionItem.getMessages();
        badgeMessage.setVisibility(messages != null && messages.intValue() == 0 ? 8 : 0);
        String maxMessageString = actionItem.getMaxMessageString();
        if (StringsKt.isBlank(maxMessageString)) {
            maxMessageString = null;
        }
        if (maxMessageString == null) {
            maxMessageString = String.valueOf(actionItem.getMessages());
        }
        badgeMessage.setText(maxMessageString);
        TextView content = holder.getContent();
        ViewGroup.LayoutParams layoutParams = content.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = ((RecyclerView.g0) holder).itemView.getResources().getDimensionPixelSize(row.getIsLastItem() ? u6.more_menu_item_bottom_margin : u6.more_menu_divider_margin);
        content.setLayoutParams(marginLayoutParams);
        f(holder, row, actionItem.getAccessibilityPosition(), getSizeList());
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(y6.more_menu_item, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new b(this, viewInflate);
    }

    public void g(int i) {
        this.sizeList = i;
    }

    @Override // d40.b
    public void u(@NotNull d40.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<set-?>");
        this.navigationRequestListener = dVar;
    }
}
