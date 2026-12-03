package jp.tokyodisneyresort.portalapp.ui.main.my;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.utils.ViewOnClickListenerC1270a0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: ExperienceShareView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\"B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R6\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/ExperienceShareView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "userAvatarUrl", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "group", "Lza/G;", "I", "(Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;)V", "Lx7/z1;", "y", "Lx7/z1;", "binding", "Ljp/tokyodisneyresort/portalapp/ui/main/my/p;", "z", "Ljp/tokyodisneyresort/portalapp/ui/main/my/p;", "memberListAdapter", "Lkotlin/Function0;", "value", "A", "LKa/a;", "getOnClickView", "()LKa/a;", "setOnClickView", "(LKa/a;)V", "onClickView", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class ExperienceShareView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private Ka.a<p079za.G> onClickView;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final x7.z1 binding;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private C1213p memberListAdapter;

    /* JADX INFO: compiled from: ExperienceShareView.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/ExperienceShareView$a;", "Landroidx/recyclerview/widget/RecyclerView$o;", "", "spacing", "<init>", "(I)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$B;", "state", "Lza/G;", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$B;)V", "a", "I", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a extends RecyclerView.o {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int spacing;

        public a(int i) {
            this.spacing = i;
        }

        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.B state) {
            C1346t.f(outRect, "outRect");
            C1346t.f(view, "view");
            C1346t.f(parent, "parent");
            C1346t.f(state, "state");
            int iQ0 = parent.q0(view);
            super.getItemOffsets(outRect, view, parent, state);
            RecyclerView.h adapter = parent.getAdapter();
            if (adapter == null || iQ0 >= adapter.getItemCount() - 1) {
                return;
            }
            outRect.right = this.spacing;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExperienceShareView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G H() {
        return p079za.G.a;
    }

    public final void I(String userAvatarUrl, PartyGroup group) {
        if (group == null) {
            RecyclerView memberRecyclerView = this.binding.x;
            C1346t.e(memberRecyclerView, "memberRecyclerView");
            memberRecyclerView.setVisibility(8);
            TextView buttonCreateGroup = this.binding.w;
            C1346t.e(buttonCreateGroup, "buttonCreateGroup");
            buttonCreateGroup.setVisibility(0);
            return;
        }
        RecyclerView memberRecyclerView2 = this.binding.x;
        C1346t.e(memberRecyclerView2, "memberRecyclerView");
        memberRecyclerView2.setVisibility(0);
        TextView buttonCreateGroup2 = this.binding.w;
        C1346t.e(buttonCreateGroup2, "buttonCreateGroup");
        buttonCreateGroup2.setVisibility(8);
        this.memberListAdapter.p(new ExperienceShareMemberData(userAvatarUrl, group.bn()));
        this.memberListAdapter.notifyDataSetChanged();
    }

    public final Ka.a<p079za.G> getOnClickView() {
        return this.onClickView;
    }

    public final void setOnClickView(Ka.a<p079za.G> value) {
        C1346t.f(value, "value");
        this.onClickView = value;
        this.memberListAdapter.q(value);
        TextView buttonCreateGroup = this.binding.w;
        C1346t.e(buttonCreateGroup, "buttonCreateGroup");
        buttonCreateGroup.setOnClickListener(new ViewOnClickListenerC1270a0(buttonCreateGroup, value));
    }

    public /* synthetic */ ExperienceShareView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ExperienceShareView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.onClickView = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.s
            @Override // Ka.a
            public final Object invoke() {
                return ExperienceShareView.H();
            }
        };
        x7.z1 z1VarE = androidx.databinding.f.e(LayoutInflater.from(context), R.layout.custom_experience_share_member_list, this, true);
        this.binding = z1VarE;
        C1213p c1213p = new C1213p(context);
        this.memberListAdapter = c1213p;
        z1VarE.x.setAdapter(c1213p);
        z1VarE.x.n(new a(U7.P0.c(R.dimen.experience_share_member_spacing, context)));
    }
}
