package com.disney.wdpro.park.morescreen.adapters.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.park.a7;
import com.disney.wdpro.park.model.ActionItemWithStringIcon;
import com.disney.wdpro.park.w6;
import com.disney.wdpro.park.y6;
import com.disney.wdpro.park.z6;
import com.disney.wdpro.support.views.n;
import e40.FeatureMenuItem;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u0000 \u001d2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0012\u0019B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0010\u001a\u00020\u000f8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00168\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/park/morescreen/adapters/delegates/a;", "Ld40/b;", "Lcom/disney/wdpro/park/morescreen/adapters/delegates/a$b;", "Le40/b;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "e", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/park/morescreen/adapters/delegates/a$b;", "holder", "item", "", "d", "(Lcom/disney/wdpro/park/morescreen/adapters/delegates/a$b;Le40/b;)V", "Ld40/d;", "navigationRequestListener", "Ld40/d;", "a", "()Ld40/d;", "u", "(Ld40/d;)V", "", "sizeList", "I", "b", "()I", "f", "(I)V", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements d40.b<b, FeatureMenuItem> {
    private static final long DEBOUNCE_INTERVAL = 1000;
    private static final long POST_DELAY = 200;
    public d40.d navigationRequestListener;
    private int sizeList;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000e\u001a\u00020\t2\u0016\u0010\r\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R$\u0010\u0017\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u001d\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001c¨\u0006 "}, d2 = {"Lcom/disney/wdpro/park/morescreen/adapters/delegates/a$b;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/park/morescreen/adapters/delegates/a;Landroid/view/View;)V", "view", "Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;", "actionItem", "", "c", "(Landroid/view/View;Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;)V", "Lkotlin/Pair;", "actionItems", "d", "(Lkotlin/Pair;)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "leftFeatureItem", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getLeftFeatureItem", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "rightFeatureItem", "getRightFeatureItem", "leftActionItem", "Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;", "e", "()Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;", "setLeftActionItem", "(Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;)V", "rightActionItem", "f", "setRightActionItem", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFeatureMenuItemDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeatureMenuItemDelegateAdapter.kt\ncom/disney/wdpro/park/morescreen/adapters/delegates/FeatureMenuItemDelegateAdapter$ViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n299#2,2:123\n1#3:125\n*S KotlinDebug\n*F\n+ 1 FeatureMenuItemDelegateAdapter.kt\ncom/disney/wdpro/park/morescreen/adapters/delegates/FeatureMenuItemDelegateAdapter$ViewHolder\n*L\n80#1:123,2\n*E\n"})
    public final class b extends RecyclerView.g0 {

        @Nullable
        private ActionItemWithStringIcon leftActionItem;

        @NotNull
        private final ConstraintLayout leftFeatureItem;

        @Nullable
        private ActionItemWithStringIcon rightActionItem;

        @NotNull
        private final ConstraintLayout rightFeatureItem;
        final /* synthetic */ a this$0;

        /* JADX INFO: renamed from: com.disney.wdpro.park.morescreen.adapters.delegates.a$b$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/park/morescreen/adapters/delegates/a$b$a", "Lcom/disney/wdpro/support/views/n;", "Landroid/view/View;", "v", "", "onDebouncedClick", "(Landroid/view/View;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nFeatureMenuItemDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeatureMenuItemDelegateAdapter.kt\ncom/disney/wdpro/park/morescreen/adapters/delegates/FeatureMenuItemDelegateAdapter$ViewHolder$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1#2:123\n*E\n"})
        public static final class C0021a extends n {
            final /* synthetic */ a this$1;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0021a(a aVar) {
                super(a.DEBOUNCE_INTERVAL);
                this.this$1 = aVar;
            }

            public void onDebouncedClick(View v) {
                ActionItemWithStringIcon leftActionItem = b.this.getLeftActionItem();
                if (leftActionItem != null) {
                    this.this$1.a().q(leftActionItem);
                }
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.park.morescreen.adapters.delegates.a$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/park/morescreen/adapters/delegates/a$b$b", "Lcom/disney/wdpro/support/views/n;", "Landroid/view/View;", "v", "", "onDebouncedClick", "(Landroid/view/View;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nFeatureMenuItemDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeatureMenuItemDelegateAdapter.kt\ncom/disney/wdpro/park/morescreen/adapters/delegates/FeatureMenuItemDelegateAdapter$ViewHolder$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1#2:123\n*E\n"})
        public static final class C0022b extends n {
            final /* synthetic */ a this$1;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0022b(a aVar) {
                super(a.DEBOUNCE_INTERVAL);
                this.this$1 = aVar;
            }

            public void onDebouncedClick(View v) {
                ActionItemWithStringIcon rightActionItem = b.this.getRightActionItem();
                if (rightActionItem != null) {
                    this.this$1.a().q(rightActionItem);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull a aVar, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = aVar;
            ConstraintLayout constraintLayoutFindViewById = view.findViewById(w6.leftFeatureItem);
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
            ConstraintLayout constraintLayout = constraintLayoutFindViewById;
            this.leftFeatureItem = constraintLayout;
            ConstraintLayout constraintLayoutFindViewById2 = view.findViewById(w6.rightFeatureItem);
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
            ConstraintLayout constraintLayout2 = constraintLayoutFindViewById2;
            this.rightFeatureItem = constraintLayout2;
            constraintLayout.setOnClickListener(new C0021a(aVar));
            constraintLayout2.setOnClickListener(new C0022b(aVar));
        }

        private final void c(View view, ActionItemWithStringIcon actionItem) {
            if (actionItem == null) {
                view.setVisibility(4);
                return;
            }
            view.setVisibility(0);
            ((TextView) view.findViewById(w6.featureIcon)).setText(actionItem.getStringIcon());
            ((TextView) view.findViewById(w6.featureTitle)).setText(actionItem.getTitle());
            View viewFindViewById = view.findViewById(w6.badge_message);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            TextView textView = (TextView) viewFindViewById;
            Integer messages = actionItem.getMessages();
            textView.setVisibility(messages != null && messages.intValue() == 0 ? 8 : 0);
            String maxMessageString = actionItem.getMaxMessageString();
            if (StringsKt.isBlank(maxMessageString)) {
                maxMessageString = null;
            }
            if (maxMessageString == null) {
                maxMessageString = String.valueOf(actionItem.getMessages());
            }
            textView.setText(maxMessageString);
            Integer messages2 = actionItem.getMessages();
            int iIntValue = messages2 != null ? messages2.intValue() : 0;
            if (iIntValue <= 0) {
                com.disney.wdpro.support.util.b.z(view, new String[]{actionItem.getAccessibilityText(), m.e(view.getContext().getString(a7.finder_list_adapter_position_in_list), new Object[]{Integer.valueOf(actionItem.getAccessibilityPosition()), Integer.valueOf(this.this$0.getSizeList())}), view.getContext().getString(a7.accessibility_button_suffix)});
                return;
            }
            String quantityString = view.getContext().getResources().getQuantityString(z6.new_badges, iIntValue, Integer.valueOf(iIntValue));
            Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
            com.disney.wdpro.support.util.b.z(view, new String[]{actionItem.getAccessibilityText(), m.e(view.getContext().getString(a7.finder_list_adapter_position_in_list_with_badges), new Object[]{Integer.valueOf(actionItem.getAccessibilityPosition()), Integer.valueOf(this.this$0.getSizeList()), Integer.valueOf(iIntValue), quantityString}), view.getContext().getString(a7.accessibility_button_suffix)});
        }

        public final void d(@NotNull Pair<ActionItemWithStringIcon, ActionItemWithStringIcon> actionItems) {
            Intrinsics.checkNotNullParameter(actionItems, "actionItems");
            this.leftActionItem = (ActionItemWithStringIcon) actionItems.getFirst();
            this.rightActionItem = (ActionItemWithStringIcon) actionItems.getSecond();
            c(this.leftFeatureItem, (ActionItemWithStringIcon) actionItems.getFirst());
            c(this.rightFeatureItem, (ActionItemWithStringIcon) actionItems.getSecond());
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final ActionItemWithStringIcon getLeftActionItem() {
            return this.leftActionItem;
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: from getter */
        public final ActionItemWithStringIcon getRightActionItem() {
            return this.rightActionItem;
        }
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
    public void onBindViewHolder(@NotNull b holder, @NotNull FeatureMenuItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.d(item.a());
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(y6.feature_menu_row, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new b(this, viewInflate);
    }

    public void f(int i) {
        this.sizeList = i;
    }

    @Override // d40.b
    public void u(@NotNull d40.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<set-?>");
        this.navigationRequestListener = dVar;
    }
}
