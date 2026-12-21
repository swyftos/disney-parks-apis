package com.go.disney.disneycruise.common.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.model.sdui.Template414;
import com.go.disney.disneycruise.common.view.LayoutViewHolder;
import com.go.disney.disneycruise.common.view.ListItemCta;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ListItemCtaDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0013\u0014B\u001f\b\u0007\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001c\u0010\u000f\u001a\u00020\u00102\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0003H\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/ListItemCtaDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/ListItemCtaDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/ListItemCtaRM;", "actionsListener", "Lcom/go/disney/disneycruise/common/adapter/ListItemCtaDA$ActionsListener;", "delegateClickEventListener", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/ListItemCtaDA$ActionsListener;Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;)V", "getActionsListener", "()Lcom/go/disney/disneycruise/common/adapter/ListItemCtaDA$ActionsListener;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "ActionsListener", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ListItemCtaDA implements DelegateAdapter<ViewHolder, ListItemCtaRM> {
    private final ActionsListener actionsListener;
    private final DelegateClickEventListener delegateClickEventListener;

    /* JADX INFO: compiled from: ListItemCtaDA.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/ListItemCtaDA$ActionsListener;", "", "onListItemCtaClicked", "", "item", "Lcom/go/disney/disneycruise/common/adapter/ListItemCtaRM;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface ActionsListener {
        void onListItemCtaClicked(ListItemCtaRM item);
    }

    @Inject
    public ListItemCtaDA(ActionsListener actionsListener, DelegateClickEventListener delegateClickEventListener) {
        this.actionsListener = actionsListener;
        this.delegateClickEventListener = delegateClickEventListener;
    }

    public /* synthetic */ ListItemCtaDA(ActionsListener actionsListener, DelegateClickEventListener delegateClickEventListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(actionsListener, (i & 2) != 0 ? null : delegateClickEventListener);
    }

    public final ActionsListener getActionsListener() {
        return this.actionsListener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    public void onBindViewHolder(ViewHolder holder, ListItemCtaRM item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dcl_commons_release(item);
    }

    /* JADX INFO: compiled from: ListItemCtaDA.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0010¢\u0006\u0002\b\u000eR\u0018\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/ListItemCtaDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/view/LayoutViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/ListItemCtaRM;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/ListItemCtaDA;Landroid/view/ViewGroup;)V", "listItemCta", "Lcom/go/disney/disneycruise/common/view/ListItemCta;", "kotlin.jvm.PlatformType", "Lcom/go/disney/disneycruise/common/view/ListItemCta;", "bind", "", "item", "bind$dcl_commons_release", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nListItemCtaDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListItemCtaDA.kt\ncom/go/disney/disneycruise/common/adapter/ListItemCtaDA$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n1#2:99\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<ListItemCtaRM> {
        private final ListItemCta listItemCta;
        final /* synthetic */ ListItemCtaDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ListItemCtaDA listItemCtaDA, ViewGroup viewGroup) {
            super(viewGroup, R$layout.layout_common_list_item_cta);
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = listItemCtaDA;
            this.listItemCta = (ListItemCta) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.list_item_cta);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public void bind$dcl_commons_release(final ListItemCtaRM item) {
            Intrinsics.checkNotNullParameter(item, "item");
            ListItemCta listItemCta = this.listItemCta;
            final ListItemCtaDA listItemCtaDA = this.this$0;
            listItemCta.setIcon(item.getIcon());
            Integer iconAppearance = item.getIconAppearance();
            if (iconAppearance != null) {
                listItemCta.setIconAppearance(iconAppearance.intValue());
            }
            listItemCta.setTitle(item.getTitle());
            Integer titleAppearance = item.getTitleAppearance();
            if (titleAppearance != null) {
                listItemCta.setTitleAppearance(titleAppearance.intValue());
            }
            if (Intrinsics.areEqual(item.getWithoutTopAndBottomMargins(), Boolean.TRUE)) {
                listItemCta.removeTopAndBottomMargins();
            }
            Integer marginBetweenIconAndTitle = item.getMarginBetweenIconAndTitle();
            if (marginBetweenIconAndTitle != null) {
                listItemCta.setMarginBetweenIconAndTitle(marginBetweenIconAndTitle.intValue());
            }
            listItemCta.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.adapter.ListItemCtaDA$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ListItemCtaDA.ViewHolder.bind$lambda$12$lambda$4(listItemCtaDA, item, view);
                }
            });
            if (item.getContentDescription() != null) {
                listItemCta.setContentDescription(item.getContentDescription());
            }
            if (item.getMarkAsAccessibilityHeading()) {
                ViewCompat.setAccessibilityDelegate(listItemCta, new AccessibilityDelegateCompat() { // from class: com.go.disney.disneycruise.common.adapter.ListItemCtaDA$ViewHolder$bind$1$6
                    public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                        Intrinsics.checkNotNullParameter(host, "host");
                        Intrinsics.checkNotNullParameter(info, "info");
                        super.onInitializeAccessibilityNodeInfo(host, info);
                        info.setHeading(true);
                    }
                });
            }
            Integer marginTop = item.getMarginTop();
            if (marginTop != null) {
                int iIntValue = marginTop.intValue();
                ViewGroup.LayoutParams layoutParams = listItemCta.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = listItemCta.getResources().getDimensionPixelSize(iIntValue);
                listItemCta.setLayoutParams(marginLayoutParams);
            }
            Integer marginBottom = item.getMarginBottom();
            if (marginBottom != null) {
                int iIntValue2 = marginBottom.intValue();
                ViewGroup.LayoutParams layoutParams2 = listItemCta.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.bottomMargin = listItemCta.getResources().getDimensionPixelSize(iIntValue2);
                listItemCta.setLayoutParams(marginLayoutParams2);
            }
            Boolean isNotificationIconVisible = item.getIsNotificationIconVisible();
            if (isNotificationIconVisible != null) {
                listItemCta.setNotificationIconVisibility(isNotificationIconVisible.booleanValue());
            }
            String theme = item.getTheme();
            if (theme != null) {
                listItemCta.applyTheme(theme);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$12$lambda$4(ListItemCtaDA listItemCtaDA, ListItemCtaRM listItemCtaRM, View view) {
            DelegateClickEventListener delegateClickEventListener;
            ActionsListener actionsListener = listItemCtaDA.getActionsListener();
            if (actionsListener != null) {
                actionsListener.onListItemCtaClicked(listItemCtaRM);
            }
            Template414 action = listItemCtaRM.getAction();
            if (action == null || (delegateClickEventListener = listItemCtaDA.delegateClickEventListener) == null) {
                return;
            }
            delegateClickEventListener.onClickEvent(1105, action);
        }
    }
}
