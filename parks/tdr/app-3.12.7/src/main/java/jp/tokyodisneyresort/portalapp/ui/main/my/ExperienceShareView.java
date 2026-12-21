package jp.tokyodisneyresort.portalapp.ui.main.my;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$dimen;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.utils.ViewOnClickListenerC4365c0;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC5103x1;

/* JADX INFO: compiled from: ExperienceShareView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\"B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R6\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/ExperienceShareView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "userAvatarUrl", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "group", "Lza/G;", "J", "(Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;)V", "Lt7/x1;", "y", "Lt7/x1;", "binding", "Ljp/tokyodisneyresort/portalapp/ui/main/my/p;", "z", "Ljp/tokyodisneyresort/portalapp/ui/main/my/p;", "memberListAdapter", "Lkotlin/Function0;", "value", "A", "LKa/a;", "getOnClickView", "()LKa/a;", "setOnClickView", "(LKa/a;)V", "onClickView", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExperienceShareView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private Ka.a<p337za.G> onClickView;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final AbstractC5103x1 binding;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private C4304p memberListAdapter;

    /* JADX INFO: compiled from: ExperienceShareView.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/ExperienceShareView$a;", "Landroidx/recyclerview/widget/RecyclerView$o;", "", "spacing", "<init>", "(I)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$B;", "state", "Lza/G;", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$B;)V", "a", "I", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends RecyclerView.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int spacing;

        public a(int i10) {
            this.spacing = i10;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.B state) {
            C4448t.f(outRect, "outRect");
            C4448t.f(view, "view");
            C4448t.f(parent, "parent");
            C4448t.f(state, "state");
            int iS0 = parent.s0(view);
            super.getItemOffsets(outRect, view, parent, state);
            RecyclerView.h adapter = parent.getAdapter();
            if (adapter == null || iS0 >= adapter.getItemCount() - 1) {
                return;
            }
            outRect.right = this.spacing;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExperienceShareView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G I() {
        return p337za.G.f62060a;
    }

    public final void J(String userAvatarUrl, PartyGroup group) {
        if (group == null) {
            RecyclerView memberRecyclerView = this.binding.f54307x;
            C4448t.e(memberRecyclerView, "memberRecyclerView");
            memberRecyclerView.setVisibility(8);
            TextView buttonCreateGroup = this.binding.f54306w;
            C4448t.e(buttonCreateGroup, "buttonCreateGroup");
            buttonCreateGroup.setVisibility(0);
            return;
        }
        RecyclerView memberRecyclerView2 = this.binding.f54307x;
        C4448t.e(memberRecyclerView2, "memberRecyclerView");
        memberRecyclerView2.setVisibility(0);
        TextView buttonCreateGroup2 = this.binding.f54306w;
        C4448t.e(buttonCreateGroup2, "buttonCreateGroup");
        buttonCreateGroup2.setVisibility(8);
        this.memberListAdapter.p(new ExperienceShareMemberData(userAvatarUrl, group.Hn()));
        this.memberListAdapter.notifyDataSetChanged();
    }

    public final Ka.a<p337za.G> getOnClickView() {
        return this.onClickView;
    }

    public final void setOnClickView(Ka.a<p337za.G> value) {
        C4448t.f(value, "value");
        this.onClickView = value;
        this.memberListAdapter.q(value);
        TextView buttonCreateGroup = this.binding.f54306w;
        C4448t.e(buttonCreateGroup, "buttonCreateGroup");
        buttonCreateGroup.setOnClickListener(new ViewOnClickListenerC4365c0(buttonCreateGroup, value));
    }

    public /* synthetic */ ExperienceShareView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExperienceShareView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.onClickView = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.s
            @Override // Ka.a
            public final Object invoke() {
                return ExperienceShareView.I();
            }
        };
        AbstractC5103x1 abstractC5103x1 = (AbstractC5103x1) androidx.databinding.f.e(LayoutInflater.from(context), R$layout.custom_experience_share_member_list, this, true);
        this.binding = abstractC5103x1;
        C4304p c4304p = new C4304p(context);
        this.memberListAdapter = c4304p;
        abstractC5103x1.f54307x.setAdapter(c4304p);
        abstractC5103x1.f54307x.o(new a(p311xa.R0.c(R$dimen.experience_share_member_spacing, context)));
    }
}
