package com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.common.model.ContentModel;
import com.go.disney.disneycruise.common.model.TextItemModel;
import com.go.disney.disneycruise.onboard.childpermission.R;
import com.go.disney.disneycruise.onboard.model.minorpermission.PrivacyDisclosure;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChildPermissionScreenTermsConditionDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0011\u0012B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fH\u0016J \u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0018\u00010\u0002R\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionScreenTermsConditionDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionScreenTermsConditionDA$ViewHolder;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionScreenTermsConditionRM;", "onClickPrivacyPolicyLinkListener", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionScreenTermsConditionDA$OnClickPrivacyPolicyLinkListener;", "<init>", "(Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionScreenTermsConditionDA$OnClickPrivacyPolicyLinkListener;)V", "getOnClickPrivacyPolicyLinkListener", "()Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionScreenTermsConditionDA$OnClickPrivacyPolicyLinkListener;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "childPermissionTCRM", "ViewHolder", "OnClickPrivacyPolicyLinkListener", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nChildPermissionScreenTermsConditionDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChildPermissionScreenTermsConditionDA.kt\ncom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionScreenTermsConditionDA\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,82:1\n1#2:83\n*E\n"})
public final class ChildPermissionScreenTermsConditionDA implements DelegateAdapter<ViewHolder, ChildPermissionScreenTermsConditionRM> {
    private final OnClickPrivacyPolicyLinkListener onClickPrivacyPolicyLinkListener;

    /* JADX INFO: compiled from: ChildPermissionScreenTermsConditionDA.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionScreenTermsConditionDA$OnClickPrivacyPolicyLinkListener;", "", "onPrivacyPolicyLinkClick", "", "assemblyButtonModel", "Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "onChildrenOnlinePrivacyPolicyLinkClick", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface OnClickPrivacyPolicyLinkListener {
        void onChildrenOnlinePrivacyPolicyLinkClick(AssemblyButtonModel assemblyButtonModel);

        void onPrivacyPolicyLinkClick(AssemblyButtonModel assemblyButtonModel);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, RecyclerViewType recyclerViewType, List list) {
        super.onBindViewHolder(viewHolder, recyclerViewType, list);
    }

    public ChildPermissionScreenTermsConditionDA(OnClickPrivacyPolicyLinkListener onClickPrivacyPolicyLinkListener) {
        Intrinsics.checkNotNullParameter(onClickPrivacyPolicyLinkListener, "onClickPrivacyPolicyLinkListener");
        this.onClickPrivacyPolicyLinkListener = onClickPrivacyPolicyLinkListener;
    }

    public final OnClickPrivacyPolicyLinkListener getOnClickPrivacyPolicyLinkListener() {
        return this.onClickPrivacyPolicyLinkListener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    public void onBindViewHolder(ViewHolder holder, ChildPermissionScreenTermsConditionRM childPermissionTCRM) {
        PrivacyDisclosure item;
        if (childPermissionTCRM == null || (item = childPermissionTCRM.getItem()) == null || holder == null) {
            return;
        }
        holder.bind(item);
    }

    /* JADX INFO: compiled from: ChildPermissionScreenTermsConditionDA.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\rR\u001a\u0010\u001a\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\r¨\u0006!"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionScreenTermsConditionDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionScreenTermsConditionDA;Landroid/view/ViewGroup;)V", "getParent", "()Landroid/view/ViewGroup;", "privacyDisclosureTitle", "Landroid/widget/TextView;", "getPrivacyDisclosureTitle", "()Landroid/widget/TextView;", "setPrivacyDisclosureTitle", "(Landroid/widget/TextView;)V", "privacyDisclosureSubTitle", "getPrivacyDisclosureSubTitle", "setPrivacyDisclosureSubTitle", "accessibilityContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getAccessibilityContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "setAccessibilityContainer", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "privacyPolicyCTA", "getPrivacyPolicyCTA", "setPrivacyPolicyCTA", "childrenOnlinePrivacyPolicyCTA", "getChildrenOnlinePrivacyPolicyCTA", "setChildrenOnlinePrivacyPolicyCTA", "bind", "", "item", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/PrivacyDisclosure;", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private ConstraintLayout accessibilityContainer;
        private TextView childrenOnlinePrivacyPolicyCTA;
        private final ViewGroup parent;
        private TextView privacyDisclosureSubTitle;
        private TextView privacyDisclosureTitle;
        private TextView privacyPolicyCTA;
        final /* synthetic */ ChildPermissionScreenTermsConditionDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ChildPermissionScreenTermsConditionDA childPermissionScreenTermsConditionDA, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.child_permission_pd_terms_conditions, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = childPermissionScreenTermsConditionDA;
            this.parent = viewGroup;
            View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.tv_privacy_disclosure);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.privacyDisclosureTitle = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.privacy_disclosure_subtitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.privacyDisclosureSubTitle = (TextView) viewFindViewById2;
            ConstraintLayout constraintLayoutFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.accessibility_container);
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
            this.accessibilityContainer = constraintLayoutFindViewById;
            View viewFindViewById3 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.privacyPolicy_cta);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.privacyPolicyCTA = (TextView) viewFindViewById3;
            View viewFindViewById4 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.childrenOnlinePrivacyPolicy_cta);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.childrenOnlinePrivacyPolicyCTA = (TextView) viewFindViewById4;
        }

        public final ViewGroup getParent() {
            return this.parent;
        }

        public final TextView getPrivacyDisclosureTitle() {
            return this.privacyDisclosureTitle;
        }

        public final void setPrivacyDisclosureTitle(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.privacyDisclosureTitle = textView;
        }

        public final TextView getPrivacyDisclosureSubTitle() {
            return this.privacyDisclosureSubTitle;
        }

        public final void setPrivacyDisclosureSubTitle(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.privacyDisclosureSubTitle = textView;
        }

        public final ConstraintLayout getAccessibilityContainer() {
            return this.accessibilityContainer;
        }

        public final void setAccessibilityContainer(ConstraintLayout constraintLayout) {
            Intrinsics.checkNotNullParameter(constraintLayout, "<set-?>");
            this.accessibilityContainer = constraintLayout;
        }

        public final TextView getPrivacyPolicyCTA() {
            return this.privacyPolicyCTA;
        }

        public final void setPrivacyPolicyCTA(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.privacyPolicyCTA = textView;
        }

        public final TextView getChildrenOnlinePrivacyPolicyCTA() {
            return this.childrenOnlinePrivacyPolicyCTA;
        }

        public final void setChildrenOnlinePrivacyPolicyCTA(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.childrenOnlinePrivacyPolicyCTA = textView;
        }

        public final void bind(final PrivacyDisclosure item) {
            String title;
            AssemblyButtonModel assemblyButtonModel;
            AssemblyButtonModel assemblyButtonModel2;
            List<TextItemModel> descriptions;
            AssemblyButtonModel assemblyButtonModel3;
            AssemblyButtonModel assemblyButtonModel4;
            Intrinsics.checkNotNullParameter(item, "item");
            TextView textView = this.privacyDisclosureTitle;
            ContentModel content = item.getContent();
            String alt = null;
            textView.setText(content != null ? content.getTitle() : null);
            TextView textView2 = this.privacyPolicyCTA;
            Map<String, AssemblyButtonModel> ctas = item.getCtas();
            int i = 8;
            textView2.setVisibility((ctas == null || !ctas.containsKey("privacyPolicy")) ? 8 : 0);
            TextView textView3 = this.childrenOnlinePrivacyPolicyCTA;
            Map<String, AssemblyButtonModel> ctas2 = item.getCtas();
            if (ctas2 != null && ctas2.containsKey("childrensOnlinePrivacyPolicy")) {
                i = 0;
            }
            textView3.setVisibility(i);
            TextView textView4 = this.privacyPolicyCTA;
            Map<String, AssemblyButtonModel> ctas3 = item.getCtas();
            textView4.setText((ctas3 == null || (assemblyButtonModel4 = ctas3.get("privacyPolicy")) == null) ? null : assemblyButtonModel4.getLabel());
            TextView textView5 = this.childrenOnlinePrivacyPolicyCTA;
            Map<String, AssemblyButtonModel> ctas4 = item.getCtas();
            textView5.setText((ctas4 == null || (assemblyButtonModel3 = ctas4.get("childrensOnlinePrivacyPolicy")) == null) ? null : assemblyButtonModel3.getLabel());
            TextView textView6 = this.privacyPolicyCTA;
            final ChildPermissionScreenTermsConditionDA childPermissionScreenTermsConditionDA = this.this$0;
            textView6.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates.ChildPermissionScreenTermsConditionDA$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChildPermissionScreenTermsConditionDA.ViewHolder.bind$lambda$0(childPermissionScreenTermsConditionDA, item, view);
                }
            });
            TextView textView7 = this.childrenOnlinePrivacyPolicyCTA;
            final ChildPermissionScreenTermsConditionDA childPermissionScreenTermsConditionDA2 = this.this$0;
            textView7.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates.ChildPermissionScreenTermsConditionDA$ViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChildPermissionScreenTermsConditionDA.ViewHolder.bind$lambda$1(childPermissionScreenTermsConditionDA2, item, view);
                }
            });
            ContentModel content2 = item.getContent();
            List<TextItemModel> descriptions2 = content2 != null ? content2.getDescriptions() : null;
            Intrinsics.checkNotNull(descriptions2);
            Iterator<TextItemModel> it = descriptions2.iterator();
            String str = "";
            while (it.hasNext()) {
                str = str + it.next().getText() + "\n\n";
            }
            this.privacyDisclosureSubTitle.setText(StringsKt.trimEnd(str).toString());
            ContentModel contentAccessibility = item.getContentAccessibility();
            if (contentAccessibility == null || (title = contentAccessibility.getTitle()) == null) {
                ContentModel content3 = item.getContent();
                title = content3 != null ? content3.getTitle() : null;
            }
            ContentModel contentAccessibility2 = item.getContentAccessibility();
            this.accessibilityContainer.setContentDescription(title + "\n" + ((contentAccessibility2 == null || (descriptions = contentAccessibility2.getDescriptions()) == null) ? null : CollectionsKt.joinToString$default(descriptions, "\n\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates.ChildPermissionScreenTermsConditionDA$ViewHolder$$ExternalSyntheticLambda2
                public final Object invoke(Object obj) {
                    return ChildPermissionScreenTermsConditionDA.ViewHolder.bind$lambda$2((TextItemModel) obj);
                }
            }, 30, (Object) null)));
            TextView textView8 = this.privacyPolicyCTA;
            Context context = this.parent.getContext();
            int i2 = R$string.accessibility_label_comma_separate_link;
            Map<String, AssemblyButtonModel> ctas5 = item.getCtas();
            textView8.setContentDescription(context.getString(i2, (ctas5 == null || (assemblyButtonModel2 = ctas5.get("privacyPolicy")) == null) ? null : assemblyButtonModel2.getAlt()));
            TextView textView9 = this.childrenOnlinePrivacyPolicyCTA;
            if (textView9 != null) {
                Context context2 = this.parent.getContext();
                int i3 = R$string.accessibility_label_comma_separate_link;
                Map<String, AssemblyButtonModel> ctas6 = item.getCtas();
                if (ctas6 != null && (assemblyButtonModel = ctas6.get("childrensOnlinePrivacyPolicy")) != null) {
                    alt = assemblyButtonModel.getAlt();
                }
                textView9.setContentDescription(context2.getString(i3, alt));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(ChildPermissionScreenTermsConditionDA childPermissionScreenTermsConditionDA, PrivacyDisclosure privacyDisclosure, View view) {
            OnClickPrivacyPolicyLinkListener onClickPrivacyPolicyLinkListener = childPermissionScreenTermsConditionDA.getOnClickPrivacyPolicyLinkListener();
            Map<String, AssemblyButtonModel> ctas = privacyDisclosure.getCtas();
            onClickPrivacyPolicyLinkListener.onPrivacyPolicyLinkClick(ctas != null ? ctas.get("privacyPolicy") : null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$1(ChildPermissionScreenTermsConditionDA childPermissionScreenTermsConditionDA, PrivacyDisclosure privacyDisclosure, View view) {
            OnClickPrivacyPolicyLinkListener onClickPrivacyPolicyLinkListener = childPermissionScreenTermsConditionDA.getOnClickPrivacyPolicyLinkListener();
            Map<String, AssemblyButtonModel> ctas = privacyDisclosure.getCtas();
            onClickPrivacyPolicyLinkListener.onChildrenOnlinePrivacyPolicyLinkClick(ctas != null ? ctas.get("childrensOnlinePrivacyPolicy") : null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence bind$lambda$2(TextItemModel textItemModel) {
            Intrinsics.checkNotNullParameter(textItemModel, "it");
            String text = textItemModel.getText();
            return text == null ? "" : text;
        }
    }
}
