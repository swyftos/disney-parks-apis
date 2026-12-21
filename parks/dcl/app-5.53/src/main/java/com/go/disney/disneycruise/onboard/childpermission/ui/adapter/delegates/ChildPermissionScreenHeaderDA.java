package com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates;

import android.content.res.Resources;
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
import com.go.disney.disneycruise.common.view.CommonLottieView;
import com.go.disney.disneycruise.onboard.childpermission.R;
import com.go.disney.disneycruise.onboard.model.minorpermission.PrivacyInterstitialScreen;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ChildPermissionScreenHeaderDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\r\u000eB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016J \u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0018\u00010\u0002R\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionScreenHeaderDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionScreenHeaderDA$ViewHolder;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionScreenHeaderRM;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "childPermissionHeaderRM", "ViewHolder", "Companion", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nChildPermissionScreenHeaderDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChildPermissionScreenHeaderDA.kt\ncom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionScreenHeaderDA\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,53:1\n1#2:54\n*E\n"})
public final class ChildPermissionScreenHeaderDA implements DelegateAdapter<ViewHolder, ChildPermissionScreenHeaderRM> {
    public static final String CHILD_PERMISSION_PRELOADING_LOTTIE_FILE_PATH = "child_permission_preloading_data.json";

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, RecyclerViewType recyclerViewType, List list) {
        super.onBindViewHolder(viewHolder, recyclerViewType, list);
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    public void onBindViewHolder(ViewHolder holder, ChildPermissionScreenHeaderRM childPermissionHeaderRM) {
        PrivacyInterstitialScreen item;
        if (childPermissionHeaderRM == null || (item = childPermissionHeaderRM.getItem()) == null || holder == null) {
            return;
        }
        holder.bind(item);
    }

    /* JADX INFO: compiled from: ChildPermissionScreenHeaderDA.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionScreenHeaderDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionScreenHeaderDA;Landroid/view/ViewGroup;)V", "getParent", "()Landroid/view/ViewGroup;", "title", "Landroid/widget/TextView;", "getTitle", "()Landroid/widget/TextView;", "setTitle", "(Landroid/widget/TextView;)V", "content", "getContent", "setContent", "lottieImage", "Lcom/go/disney/disneycruise/common/view/CommonLottieView;", "getLottieImage", "()Lcom/go/disney/disneycruise/common/view/CommonLottieView;", "setLottieImage", "(Lcom/go/disney/disneycruise/common/view/CommonLottieView;)V", "bind", "", "item", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/PrivacyInterstitialScreen;", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private TextView content;
        private CommonLottieView lottieImage;
        private final ViewGroup parent;
        final /* synthetic */ ChildPermissionScreenHeaderDA this$0;
        private TextView title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ChildPermissionScreenHeaderDA childPermissionScreenHeaderDA, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.child_permission_pd_header_view, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = childPermissionScreenHeaderDA;
            this.parent = viewGroup;
            View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.title = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.content);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.content = (TextView) viewFindViewById2;
            Object objFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.lottie_animation_set_permission);
            Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
            this.lottieImage = (CommonLottieView) objFindViewById;
        }

        public final ViewGroup getParent() {
            return this.parent;
        }

        public final TextView getTitle() {
            return this.title;
        }

        public final void setTitle(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.title = textView;
        }

        public final TextView getContent() {
            return this.content;
        }

        public final void setContent(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.content = textView;
        }

        public final CommonLottieView getLottieImage() {
            return this.lottieImage;
        }

        public final void setLottieImage(CommonLottieView commonLottieView) {
            Intrinsics.checkNotNullParameter(commonLottieView, "<set-?>");
            this.lottieImage = commonLottieView;
        }

        public final void bind(PrivacyInterstitialScreen item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.title.setText(item.getContent().getTitle());
            this.content.setText(item.getContent().getSubtitle());
            TextView textView = this.title;
            Resources resources = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources();
            int i = R$string.accessibility_label_comma_separate_heading;
            String title = item.getContentAccessibility().getTitle();
            if (title == null) {
                title = item.getContent().getTitle();
            }
            textView.setContentDescription(resources.getString(i, title));
            TextView textView2 = this.content;
            String subtitle = item.getContentAccessibility().getSubtitle();
            if (subtitle == null) {
                subtitle = item.getContent().getSubtitle();
            }
            textView2.setContentDescription(subtitle);
            ConstraintLayout constraintLayout = this.lottieImage;
            CharSequence alt = item.getMedia().getAlt();
            if (alt == null) {
                alt = item.getContent().getTitle();
            }
            constraintLayout.setContentDescription(alt);
            this.lottieImage.setLottieFile(ChildPermissionScreenHeaderDA.CHILD_PERMISSION_PRELOADING_LOTTIE_FILE_PATH);
            this.lottieImage.playAnimation();
            String url = item.getMedia().getUrl();
            if (url != null) {
                this.lottieImage.setLottieUrl(url, false);
            }
        }
    }
}
