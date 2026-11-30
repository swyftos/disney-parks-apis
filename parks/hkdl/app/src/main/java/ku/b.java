package ku;

import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.collect.u0;
import h4.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ls.f2;
import ls.g2;
import ls.i2;
import ls.j2;
import ls.l2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001fB%\u0012\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u00020\u00062\n\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u000fR(\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0016\u0010\u001b\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001e¨\u0006 "}, d2 = {"Lku/b;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lku/b$a;", "Lkotlin/Function2;", "Lku/e;", "", "", "itemClickListener", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "", "items", "P", "(Ljava/util/List;)V", "M", "()I", "Landroid/view/ViewGroup;", "parent", "viewType", "O", "(Landroid/view/ViewGroup;I)Lku/b$a;", "holder", "position", "N", "(Lku/b$a;I)V", "getItemCount", "Lkotlin/jvm/functions/Function2;", "selectedPosition", "I", "", "Ljava/util/List;", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCategoriesAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CategoriesAdapter.kt\ncom/disney/wdpro/facilityui/views/category_selector/CategoriesAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,118:1\n363#2,7:119\n1#3:126\n*S KotlinDebug\n*F\n+ 1 CategoriesAdapter.kt\ncom/disney/wdpro/facilityui/views/category_selector/CategoriesAdapter\n*L\n36#1:119,7\n*E\n"})
public final class b extends RecyclerView.h<a> {
    private final Function2<CategorySelectorItem, Integer, Unit> itemClickListener;
    private final List<CategorySelectorItem> items;
    private int selectedPosition = -1;

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\n\u0010\u0007\u001a\u00060\u0000R\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010\"\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001dR\u0014\u0010#\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001dR\u001c\u0010&\u001a\n %*\u0004\u0018\u00010$0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001c\u0010(\u001a\n %*\u0004\u0018\u00010$0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010'¨\u0006)"}, d2 = {"Lku/b$a;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/view/View;", "itemView", "<init>", "(Lku/b;Landroid/view/View;)V", "Lku/b;", "holder", "", "selected", "", "k", "(Lku/b$a;Z)V", "", "i", "()I", "j", "Lku/e;", "item", "h", "(Lku/e;)V", "Landroid/widget/ImageView;", "selectedItem", "Landroid/widget/ImageView;", "Landroid/widget/TextView;", "categoryIcon", "Landroid/widget/TextView;", "categoryName", "rowMargin", "I", "", "selectedIconSize", "F", "unSelectedIconSize", "selectedColor", "unSelectedColor", "Landroid/graphics/Typeface;", "kotlin.jvm.PlatformType", "selectedFont", "Landroid/graphics/Typeface;", "unSelectedFont", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCategoriesAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CategoriesAdapter.kt\ncom/disney/wdpro/facilityui/views/category_selector/CategoriesAdapter$ViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,118:1\n1915#2,2:119\n*S KotlinDebug\n*F\n+ 1 CategoriesAdapter.kt\ncom/disney/wdpro/facilityui/views/category_selector/CategoriesAdapter$ViewHolder\n*L\n73#1:119,2\n*E\n"})
    public final class a extends RecyclerView.f0 {
        private final TextView categoryIcon;
        private final TextView categoryName;
        private final int rowMargin;
        private final int selectedColor;
        private final Typeface selectedFont;
        private final float selectedIconSize;
        private final ImageView selectedItem;
        final /* synthetic */ b this$0;
        private final int unSelectedColor;
        private final Typeface unSelectedFont;
        private final float unSelectedIconSize;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(final b bVar, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = bVar;
            View viewFindViewById = view.findViewById(j2.iv_category_selector_icon_selected);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.selectedItem = (ImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(j2.tv_category_selector_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.categoryIcon = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(j2.tv_category_selector_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.categoryName = (TextView) viewFindViewById3;
            this.rowMargin = view.getResources().getDimensionPixelSize(g2.margin_xsmall);
            this.selectedIconSize = view.getResources().getDimension(g2.category_selector_icon_textsize_selected);
            this.unSelectedIconSize = view.getResources().getDimension(g2.category_selector_icon_textsize_unselected);
            this.selectedColor = androidx.core.content.a.getColor(view.getContext(), f2.disney_actionable_blue);
            this.unSelectedColor = androidx.core.content.a.getColor(view.getContext(), f2.hyperion_slate_900);
            Typeface typefaceH = h.h(view.getContext(), i2.twdc_font_black_900);
            this.selectedFont = typefaceH == null ? Typeface.DEFAULT : typefaceH;
            Typeface typefaceH2 = h.h(view.getContext(), i2.twdc_font_roman);
            this.unSelectedFont = typefaceH2 == null ? Typeface.DEFAULT : typefaceH2;
            view.setOnClickListener(new View.OnClickListener() { // from class: ku.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    b.a.g(this.a, bVar, view2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(a aVar, b bVar, View view) {
            int bindingAdapterPosition = aVar.getBindingAdapterPosition();
            if (bindingAdapterPosition == -1 || bVar.selectedPosition == bindingAdapterPosition) {
                return;
            }
            Iterator it = bVar.items.iterator();
            while (it.hasNext()) {
                ((CategorySelectorItem) it.next()).d(false);
            }
            ((CategorySelectorItem) bVar.items.get(bindingAdapterPosition)).d(true);
            bVar.selectedPosition = bindingAdapterPosition;
            bVar.notifyItemRangeChanged(0, bVar.items.size());
            Function2 function2 = bVar.itemClickListener;
            if (function2 != null) {
                function2.invoke(bVar.items.get(bindingAdapterPosition), Integer.valueOf(bindingAdapterPosition));
            }
        }

        private final int i() {
            if (getBindingAdapterPosition() == 0) {
                return 0;
            }
            return this.rowMargin;
        }

        private final int j() {
            if (getBindingAdapterPosition() == this.this$0.items.size() - 1) {
                return 0;
            }
            return this.rowMargin;
        }

        private final void k(a holder, boolean selected) {
            int i = selected ? 0 : 4;
            float f = selected ? this.selectedIconSize : this.unSelectedIconSize;
            int i2 = selected ? this.selectedColor : this.unSelectedColor;
            Typeface typeface = selected ? this.selectedFont : this.unSelectedFont;
            holder.selectedItem.setVisibility(i);
            holder.categoryIcon.setTextSize(0, f);
            holder.categoryIcon.setTextColor(i2);
            holder.categoryName.setTextColor(i2);
            holder.categoryName.setTypeface(typeface);
        }

        public final void h(CategorySelectorItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            k(this, item.getIsSelected());
            RecyclerView.r layoutParams = ((RecyclerView.f0) this).itemView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            RecyclerView.r rVar = layoutParams;
            rVar.setMargins(i(), 0, j(), 0);
            ((RecyclerView.f0) this).itemView.setLayoutParams(rVar);
            ((RecyclerView.f0) this).itemView.setSelected(item.getIsSelected());
            this.categoryIcon.setText(item.getCategoryIcon());
            this.categoryName.setText(item.getCategoryName());
            v80.b.e(((RecyclerView.f0) this).itemView, item.getCategoryName());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(Function2<? super CategorySelectorItem, ? super Integer, Unit> function2) {
        this.itemClickListener = function2;
        ArrayList arrayListH = u0.h();
        Intrinsics.checkNotNullExpressionValue(arrayListH, "newArrayList(...)");
        this.items = arrayListH;
    }

    public final int M() {
        Iterator<CategorySelectorItem> it = this.items.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (it.next().getIsSelected()) {
                break;
            }
            i++;
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.h(this.items.get(position));
    }

    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(l2.row_category_selector, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new a(this, viewInflate);
    }

    public final void P(List<CategorySelectorItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items.clear();
        this.items.addAll(items);
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.items.size();
    }
}
