package q70;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.dashboard.RecommenderCardType;
import com.disney.wdpro.support.dashboard.RecommenderCellCardItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\"\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010$R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010$R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010$R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010%¨\u0006&"}, d2 = {"Lq70/e;", "Landroidx/recyclerview/widget/RecyclerView$p;", "", "verticalSpaceHeightTop", "verticalSpaceHeightBottom", "horizontalSpaceHeightLeft", "horizontalSpaceHeightRight", "sectionCardTopSpace", "extendedVerticalSpaceHeightBottom", "", "Lcom/disney/wdpro/support/dashboard/RecommenderCellCardItem;", "cards", "<init>", "(IIIIIILjava/util/List;)V", "Lkotlin/Function0;", "", "predicate", "d", "(Lkotlin/jvm/functions/Function0;)I", "currentPosition", "i", "(ILjava/util/List;)Z", "cardSize", "h", "(II)Z", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$c0;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$c0;)V", "I", "Ljava/util/List;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e extends RecyclerView.p {
    public static final int $stable = 8;

    @NotNull
    private final List<RecommenderCellCardItem> cards;
    private final int extendedVerticalSpaceHeightBottom;
    private final int horizontalSpaceHeightLeft;
    private final int horizontalSpaceHeightRight;
    private final int sectionCardTopSpace;
    private final int verticalSpaceHeightBottom;
    private final int verticalSpaceHeightTop;

    public e(int i, int i2, int i3, int i4, int i5, int i6, @NotNull List<RecommenderCellCardItem> list) {
        Intrinsics.checkNotNullParameter(list, "cards");
        this.verticalSpaceHeightTop = i;
        this.verticalSpaceHeightBottom = i2;
        this.horizontalSpaceHeightLeft = i3;
        this.horizontalSpaceHeightRight = i4;
        this.sectionCardTopSpace = i5;
        this.extendedVerticalSpaceHeightBottom = i6;
        this.cards = list;
    }

    private final int d(Function0<Boolean> predicate) {
        return ((Boolean) predicate.invoke()).booleanValue() ? this.verticalSpaceHeightBottom : this.extendedVerticalSpaceHeightBottom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(e eVar, int i) {
        return !eVar.h(i, eVar.cards.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(e eVar, int i) {
        return eVar.i(i, eVar.cards);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(e eVar, int i) {
        return eVar.i(i, eVar.cards);
    }

    private final boolean h(int currentPosition, int cardSize) {
        return currentPosition == cardSize - 1;
    }

    private final boolean i(int currentPosition, List<RecommenderCellCardItem> cards) {
        try {
            return cards.get(currentPosition + 1).getCardType() == RecommenderCardType.rightAligned;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.c0 state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        final int childAdapterPosition = parent.getChildAdapterPosition(view);
        RecommenderCellCardItem recommenderCellCardItem = this.cards.get(childAdapterPosition);
        if (recommenderCellCardItem.getCardType() == RecommenderCardType.onboarding && childAdapterPosition == 0 && this.cards.size() == 1) {
            outRect.setEmpty();
            return;
        }
        if (recommenderCellCardItem.getCardType() == RecommenderCardType.fullWidth && childAdapterPosition == 0) {
            outRect.setEmpty();
            outRect.top = 1;
            outRect.bottom = d(new Function0() { // from class: q70.b
                public final Object invoke() {
                    return Boolean.valueOf(e.e(this.a, childAdapterPosition));
                }
            });
            return;
        }
        String sectionTitle = recommenderCellCardItem.getSectionTitle();
        if (sectionTitle != null && !StringsKt.isBlank(sectionTitle) && recommenderCellCardItem.getCardType() == RecommenderCardType.rightAligned && childAdapterPosition != 0) {
            outRect.setEmpty();
            outRect.top = this.sectionCardTopSpace;
            outRect.bottom = d(new Function0() { // from class: q70.c
                public final Object invoke() {
                    return Boolean.valueOf(e.f(this.a, childAdapterPosition));
                }
            });
            return;
        }
        String sectionTitle2 = recommenderCellCardItem.getSectionTitle();
        if ((sectionTitle2 == null || StringsKt.isBlank(sectionTitle2)) && recommenderCellCardItem.getCardType() == RecommenderCardType.rightAligned) {
            outRect.setEmpty();
            outRect.bottom = d(new Function0() { // from class: q70.d
                public final Object invoke() {
                    return Boolean.valueOf(e.g(this.a, childAdapterPosition));
                }
            });
        } else {
            if (h(childAdapterPosition, this.cards.size())) {
                outRect.setEmpty();
                outRect.bottom = this.extendedVerticalSpaceHeightBottom;
                return;
            }
            outRect.setEmpty();
            outRect.bottom = this.verticalSpaceHeightBottom;
            outRect.top = this.verticalSpaceHeightTop;
            outRect.left = this.horizontalSpaceHeightLeft;
            outRect.right = this.horizontalSpaceHeightRight;
        }
    }

    public /* synthetic */ e(int i, int i2, int i3, int i4, int i5, int i6, List list, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 0 : i, i2, (i7 & 4) != 0 ? 0 : i3, (i7 & 8) != 0 ? 0 : i4, i5, i6, list);
    }
}
