package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.IconTextDA;
import com.go.disney.disneycruise.common.adapter.TitleRM;
import com.go.disney.disneycruise.common.model.sdui.templates.Template430;
import com.go.disney.disneycruise.common.model.sdui.templates.Template455;
import com.go.disney.disneycruise.common.model.sdui.templates.Template456;
import com.go.disney.disneycruise.more.adapter.DclBaseAdapter;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapperUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GroupedListView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/common/view/GroupedListView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "groupViewAdapter", "Lcom/go/disney/disneycruise/more/adapter/DclBaseAdapter;", "render", "", "template455", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template455;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nGroupedListView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupedListView.kt\ncom/go/disney/disneycruise/common/view/GroupedListView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,66:1\n1557#2:67\n1628#2,3:68\n*S KotlinDebug\n*F\n+ 1 GroupedListView.kt\ncom/go/disney/disneycruise/common/view/GroupedListView\n*L\n62#1:67\n62#1:68,3\n*E\n"})
public final class GroupedListView extends ConstraintLayout {
    private final DclBaseAdapter groupViewAdapter;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GroupedListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ GroupedListView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public GroupedListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        DclBaseAdapter dclBaseAdapter = new DclBaseAdapter(MapsKt.mapOf(TuplesKt.to(183, new IconTextDA())), context);
        this.groupViewAdapter = dclBaseAdapter;
        LayoutInflater.from(context).inflate(R$layout.view_grouped_list, (ViewGroup) this, true);
        findViewById(R$id.groupRecyclerView).setLayoutManager(new LinearLayoutManager(context, 1, false));
        findViewById(R$id.groupRecyclerView).setAdapter(dclBaseAdapter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void render(Template455 template455) {
        List<Template456> items;
        Template430 title;
        if (template455 != null && template455.getTheme() != null) {
            String theme = template455.getTheme();
            if (Intrinsics.areEqual(theme, "default") || Intrinsics.areEqual(theme, "blueGradient")) {
                findViewById(R$id.groupViewContainer).setBackgroundColor(getContext().getColor(R$color.grouped_bg_blue));
            }
        }
        TitleView titleView = (TitleView) findViewById(R$id.groupedViewTitleText);
        RecyclerViewType rm = (template455 == null || (title = template455.getTitle()) == null) ? null : GenericSectionsMapperUtilsKt.toRM(title);
        titleView.render(rm instanceof TitleRM ? (TitleRM) rm : null);
        if (template455 == null || (items = template455.getItems()) == null) {
            return;
        }
        DclBaseAdapter dclBaseAdapter = this.groupViewAdapter;
        List<Template456> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(GenericSectionsMapperUtilsKt.toRM((Template456) it.next()));
        }
        dclBaseAdapter.setItems(arrayList);
    }
}
