package com.disney.wdpro.family_and_friends_ui.adapter.base;

import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.family_and_friends_ui.ui.view.FadeRecyclerViewType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/base/FadeBaseRecyclerViewAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/base/FnFRecyclerViewAdapter;", "<init>", "()V", "", "fade", "Lcom/disney/wdpro/commons/adapter/g;", "viewType", "", "changeFadeOutAllExcept", "(ZLcom/disney/wdpro/commons/adapter/g;)V", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFadeBaseRecyclerViewAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FadeBaseRecyclerViewAdapter.kt\ncom/disney/wdpro/family_and_friends_ui/adapter/base/FadeBaseRecyclerViewAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,35:1\n1869#2,2:36\n*S KotlinDebug\n*F\n+ 1 FadeBaseRecyclerViewAdapter.kt\ncom/disney/wdpro/family_and_friends_ui/adapter/base/FadeBaseRecyclerViewAdapter\n*L\n24#1:36,2\n*E\n"})
public class FadeBaseRecyclerViewAdapter extends FnFRecyclerViewAdapter {
    protected static final int FIRST_POSITION = 0;

    public final void changeFadeOutAllExcept(boolean fade, @NotNull g viewType) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        List<g> list = ((e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        for (g gVar : list) {
            if ((gVar instanceof FadeRecyclerViewType) && gVar != viewType) {
                ((FadeRecyclerViewType) gVar).setFade(fade);
            }
        }
        notifyItemRangeChanged(0, ((e) this).items.size());
    }
}
