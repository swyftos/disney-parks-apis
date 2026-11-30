package r20;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import bp.m;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.model.ActionItemWithStringIcon;
import com.disney.wdpro.support.views.n;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import u20.FeatureMenuItem;
import w00.k6;
import w00.m6;
import w00.n6;
import w00.o6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u0000 \u001d2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u001e\u0014B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0010\u001a\u00020\u000f8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00168\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lr20/a;", "Ls20/b;", "Lr20/a$b;", "Lu20/b;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "f", "(Landroid/view/ViewGroup;)Lr20/a$b;", "holder", "item", "", "e", "(Lr20/a$b;Lu20/b;)V", "Ls20/d;", "navigationRequestListener", "Ls20/d;", "c", "()Ls20/d;", "b", "(Ls20/d;)V", "", "sizeList", "I", "d", "()I", "g", "(I)V", "Companion", "a", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class a implements s20.b<b, FeatureMenuItem> {
    public s20.d navigationRequestListener;
    private int sizeList;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000e\u001a\u00020\t2\u0016\u0010\r\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R$\u0010\u0017\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u001d\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001c¨\u0006 "}, d2 = {"Lr20/a$b;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/view/View;", "itemView", "<init>", "(Lr20/a;Landroid/view/View;)V", "view", "Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;", "actionItem", "", "f", "(Landroid/view/View;Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;)V", "Lkotlin/Pair;", "actionItems", "g", "(Lkotlin/Pair;)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "leftFeatureItem", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getLeftFeatureItem", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "rightFeatureItem", "getRightFeatureItem", "leftActionItem", "Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;", "h", "()Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;", "setLeftActionItem", "(Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;)V", "rightActionItem", "i", "setRightActionItem", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFeatureMenuItemDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeatureMenuItemDelegateAdapter.kt\ncom/disney/wdpro/park/morescreen/adapters/delegates/FeatureMenuItemDelegateAdapter$ViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n299#2,2:123\n1#3:125\n*S KotlinDebug\n*F\n+ 1 FeatureMenuItemDelegateAdapter.kt\ncom/disney/wdpro/park/morescreen/adapters/delegates/FeatureMenuItemDelegateAdapter$ViewHolder\n*L\n80#1:123,2\n*E\n"})
    public final class b extends RecyclerView.f0 {
        private ActionItemWithStringIcon leftActionItem;
        private final ConstraintLayout leftFeatureItem;
        private ActionItemWithStringIcon rightActionItem;
        private final ConstraintLayout rightFeatureItem;
        final /* synthetic */ a this$0;

        /* JADX INFO: renamed from: r20.a$b$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"r20/a$b$a", "Lcom/disney/wdpro/support/views/n;", "Landroid/view/View;", "v", "", "onDebouncedClick", "(Landroid/view/View;)V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nFeatureMenuItemDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeatureMenuItemDelegateAdapter.kt\ncom/disney/wdpro/park/morescreen/adapters/delegates/FeatureMenuItemDelegateAdapter$ViewHolder$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1#2:123\n*E\n"})
        public static final class C0067a extends n {
            final /* synthetic */ a this$1;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0067a(a aVar) {
                super(1000L);
                this.this$1 = aVar;
            }

            public void onDebouncedClick(View v) {
                ActionItemWithStringIcon leftActionItem = b.this.getLeftActionItem();
                if (leftActionItem != null) {
                    this.this$1.c().n(leftActionItem);
                }
            }
        }

        /* JADX INFO: renamed from: r20.a$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"r20/a$b$b", "Lcom/disney/wdpro/support/views/n;", "Landroid/view/View;", "v", "", "onDebouncedClick", "(Landroid/view/View;)V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nFeatureMenuItemDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeatureMenuItemDelegateAdapter.kt\ncom/disney/wdpro/park/morescreen/adapters/delegates/FeatureMenuItemDelegateAdapter$ViewHolder$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1#2:123\n*E\n"})
        public static final class C0068b extends n {
            final /* synthetic */ a this$1;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0068b(a aVar) {
                super(1000L);
                this.this$1 = aVar;
            }

            public void onDebouncedClick(View v) {
                ActionItemWithStringIcon rightActionItem = b.this.getRightActionItem();
                if (rightActionItem != null) {
                    this.this$1.c().n(rightActionItem);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = aVar;
            ConstraintLayout constraintLayoutFindViewById = view.findViewById(k6.leftFeatureItem);
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
            ConstraintLayout constraintLayout = constraintLayoutFindViewById;
            this.leftFeatureItem = constraintLayout;
            ConstraintLayout constraintLayoutFindViewById2 = view.findViewById(k6.rightFeatureItem);
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
            ConstraintLayout constraintLayout2 = constraintLayoutFindViewById2;
            this.rightFeatureItem = constraintLayout2;
            constraintLayout.setOnClickListener(new C0067a(aVar));
            constraintLayout2.setOnClickListener(new C0068b(aVar));
        }

        private final void f(View view, ActionItemWithStringIcon actionItem) {
            if (actionItem == null) {
                view.setVisibility(4);
                return;
            }
            view.setVisibility(0);
            ((TextView) view.findViewById(k6.featureIcon)).setText(actionItem.getStringIcon());
            ((TextView) view.findViewById(k6.featureTitle)).setText(actionItem.getTitle());
            View viewFindViewById = view.findViewById(k6.badge_message);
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
                v80.b.r(view, new String[]{actionItem.getAccessibilityText(), m.e(view.getContext().getString(o6.finder_list_adapter_position_in_list), new Object[]{Integer.valueOf(actionItem.getAccessibilityPosition()), Integer.valueOf(this.this$0.getSizeList())}), view.getContext().getString(o6.accessibility_button_suffix)});
                return;
            }
            String quantityString = view.getContext().getResources().getQuantityString(n6.new_badges, iIntValue, Integer.valueOf(iIntValue));
            Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
            v80.b.r(view, new String[]{actionItem.getAccessibilityText(), m.e(view.getContext().getString(o6.finder_list_adapter_position_in_list_with_badges), new Object[]{Integer.valueOf(actionItem.getAccessibilityPosition()), Integer.valueOf(this.this$0.getSizeList()), Integer.valueOf(iIntValue), quantityString}), view.getContext().getString(o6.accessibility_button_suffix)});
        }

        public final void g(Pair<ActionItemWithStringIcon, ActionItemWithStringIcon> actionItems) {
            Intrinsics.checkNotNullParameter(actionItems, "actionItems");
            this.leftActionItem = (ActionItemWithStringIcon) actionItems.getFirst();
            this.rightActionItem = (ActionItemWithStringIcon) actionItems.getSecond();
            f(this.leftFeatureItem, (ActionItemWithStringIcon) actionItems.getFirst());
            f(this.rightFeatureItem, (ActionItemWithStringIcon) actionItems.getSecond());
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final ActionItemWithStringIcon getLeftActionItem() {
            return this.leftActionItem;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final ActionItemWithStringIcon getRightActionItem() {
            return this.rightActionItem;
        }
    }

    @Override // s20.b
    public void b(s20.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<set-?>");
        this.navigationRequestListener = dVar;
    }

    public s20.d c() {
        s20.d dVar = this.navigationRequestListener;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationRequestListener");
        return null;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public int getSizeList() {
        return this.sizeList;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b holder, FeatureMenuItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.g(item.a());
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(m6.feature_menu_row, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new b(this, viewInflate);
    }

    public void g(int i) {
        this.sizeList = i;
    }
}
