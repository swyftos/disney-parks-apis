package com.disney.commerce.hkdlcommercelib.utilities;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/utilities/LinearLayoutManagerWithAccurateOffset;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroidx/recyclerview/widget/RecyclerView$b0;", "state", C4Constants.LogDomain.DEFAULT, "onLayoutCompleted", "(Landroidx/recyclerview/widget/RecyclerView$b0;)V", C4Constants.LogDomain.DEFAULT, "computeVerticalScrollOffset", "(Landroidx/recyclerview/widget/RecyclerView$b0;)I", C4Constants.LogDomain.DEFAULT, "childSizesMap", "Ljava/util/Map;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nLinearLayoutManagerWithAccurateOffset.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinearLayoutManagerWithAccurateOffset.kt\ncom/disney/commerce/hkdlcommercelib/utilities/LinearLayoutManagerWithAccurateOffset\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,34:1\n1#2:35\n*E\n"})
public final class LinearLayoutManagerWithAccurateOffset extends LinearLayoutManager {
    public static final int $stable = 8;
    private final Map<Integer, Integer> childSizesMap;

    public LinearLayoutManagerWithAccurateOffset(Context context) {
        super(context);
        this.childSizesMap = new LinkedHashMap();
    }

    public int computeVerticalScrollOffset(RecyclerView.b0 state) {
        int iFindFirstVisibleItemPosition;
        View viewFindViewByPosition;
        Intrinsics.checkNotNullParameter(state, "state");
        if (getChildCount() == 0 || (viewFindViewByPosition = findViewByPosition((iFindFirstVisibleItemPosition = findFirstVisibleItemPosition()))) == null) {
            return 0;
        }
        int iIntValue = -((int) viewFindViewByPosition.getY());
        for (int i = 0; i < iFindFirstVisibleItemPosition; i++) {
            Integer num = this.childSizesMap.get(Integer.valueOf(i));
            iIntValue += num != null ? num.intValue() : 0;
        }
        return iIntValue;
    }

    public void onLayoutCompleted(RecyclerView.b0 state) {
        super.onLayoutCompleted(state);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != null) {
                this.childSizesMap.put(Integer.valueOf(getPosition(childAt)), Integer.valueOf(childAt.getHeight()));
            }
        }
    }
}
