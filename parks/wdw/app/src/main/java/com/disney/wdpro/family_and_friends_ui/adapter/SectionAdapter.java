package com.disney.wdpro.family_and_friends_ui.adapter;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.model.Section;
import com.disney.wdpro.family_and_friends_ui.ui.view.FadeViewHolder;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.family_and_friends_ui.util.RecyclerViewConstants;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0016\u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u0016\u0012\f\u0012\n0\u0004R\u0006\u0012\u0002\b\u00030\u0000\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u001dB\u0011\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ7\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\t\u001a\n0\u0004R\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\f0\u0004R\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u00020\u00162\u000e\u0010\t\u001a\n0\u0004R\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001b\u001a\u00020\u00162\u000e\u0010\t\u001a\n0\u0004R\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001b\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/SectionAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/model/Section;", "T", "Lcom/disney/wdpro/support/sticky_header/f;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/SectionAdapter$SectionViewHolder;", "", "layout", "<init>", "(I)V", "holder", "item", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Landroid/content/res/Resources;", "resources", "Lcom/disney/wdpro/support/accessibility/d;", "getContentDescriptionBuilder", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/SectionAdapter$SectionViewHolder;Lcom/disney/wdpro/family_and_friends_ui/model/Section;Ljava/lang/String;Landroid/content/res/Resources;)Lcom/disney/wdpro/support/accessibility/d;", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/family_and_friends_ui/adapter/SectionAdapter$SectionViewHolder;", "", "onBindViewHolder", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/SectionAdapter$SectionViewHolder;Lcom/disney/wdpro/family_and_friends_ui/model/Section;)V", "getText", "(Lcom/disney/wdpro/family_and_friends_ui/model/Section;Landroid/content/res/Resources;)Ljava/lang/String;", "onBindStickyHeaderViewHolder", "I", "SectionViewHolder", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class SectionAdapter<T extends Section<?>> implements com.disney.wdpro.support.sticky_header.f<SectionAdapter<?>.SectionViewHolder, T> {
    private final int layout;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\n \n*\u0004\u0018\u00010\u000e0\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/SectionAdapter$SectionViewHolder;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/FadeViewHolder;", "parent", "Landroid/view/ViewGroup;", "layoutId", "", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/SectionAdapter;Landroid/view/ViewGroup;I)V", "headerTitle", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "getHeaderTitle$family_and_friends_ui_release", "()Landroid/widget/TextView;", "bottomLine", "Landroid/view/View;", "getBottomLine$family_and_friends_ui_release", "()Landroid/view/View;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class SectionViewHolder extends FadeViewHolder {
        private final View bottomLine;
        private final TextView headerTitle;
        final /* synthetic */ SectionAdapter<T> this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public SectionViewHolder(@NotNull SectionAdapter sectionAdapter, ViewGroup viewGroup, int i) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = sectionAdapter;
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            super(viewInflate);
            this.headerTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.header_title);
            this.bottomLine = ((RecyclerView.g0) this).itemView.findViewById(R.id.header_bottom_line);
        }

        /* JADX INFO: renamed from: getBottomLine$family_and_friends_ui_release, reason: from getter */
        public final View getBottomLine() {
            return this.bottomLine;
        }

        /* JADX INFO: renamed from: getHeaderTitle$family_and_friends_ui_release, reason: from getter */
        public final TextView getHeaderTitle() {
            return this.headerTitle;
        }
    }

    public SectionAdapter() {
        this(0, 1, null);
    }

    private final com.disney.wdpro.support.accessibility.d getContentDescriptionBuilder(SectionAdapter<?>.SectionViewHolder holder, T item, String text, Resources resources) {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(holder.getHeaderTitle().getContext());
        dVar.f(text);
        switch (item.getViewType()) {
            case RecyclerViewConstants.WITH_PLANS_SECTION /* 5009 */:
                int size = item.size() - 1;
                dVar.k(R.string.fnf_accessibility_shared_plans_me_plus);
                dVar.f(String.valueOf(size));
                dVar.f(resources.getQuantityString(R.plurals.fnf_accessibility_sections_guest_plural, size));
                break;
            case RecyclerViewConstants.WITHOUT_PLANS_SECTION /* 5010 */:
            case RecyclerViewConstants.FRIENDS_CONNECTION_SECTION /* 5011 */:
                int size2 = item.size();
                dVar.k(R.string.fnf_accessibility_no_shared_plans_list_of_guests);
                dVar.f(String.valueOf(size2));
                dVar.f(resources.getQuantityString(R.plurals.fnf_accessibility_sections_guest_plural, size2));
                break;
        }
        return dVar;
    }

    @NotNull
    protected String getText(@NotNull T item, @NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(resources, "resources");
        return item.getIsCountVisible() ? ProfileGlueTextUtilsKt.resolveGlueTextForPluralsRes(resources, item.getTextResId(), item.size(), String.valueOf(item.size())) : ProfileGlueTextUtilsKt.resolveGlueTextForRes(resources, item.getTextResId(), new String[0]);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super/*com.disney.wdpro.commons.adapter.c*/.onBindViewHolder(g0Var, gVar, list);
    }

    public SectionAdapter(int i) {
        this.layout = i;
    }

    public void onBindStickyHeaderViewHolder(@NotNull SectionAdapter<?>.SectionViewHolder holder, @NotNull T item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        onBindViewHolder(holder, (Section) item);
    }

    @NotNull
    public SectionAdapter<T>.SectionViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new SectionViewHolder(this, parent, this.layout);
    }

    public /* synthetic */ SectionAdapter(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? R.layout.item_section : i);
    }

    public void onBindViewHolder(@NotNull SectionAdapter<?>.SectionViewHolder holder, @NotNull T item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Resources resources = holder.getHeaderTitle().getContext().getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        String text = getText(item, resources);
        holder.getHeaderTitle().setText(text);
        ((RecyclerView.g0) holder).itemView.setContentDescription(getContentDescriptionBuilder(holder, item, text, resources).toString());
        holder.getBottomLine().setVisibility(item.getShowBottomLine() ? 0 : 8);
        holder.changeFade(item.getFade());
    }
}
