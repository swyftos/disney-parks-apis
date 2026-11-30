package com.disney.wdpro.ma.compose.party.avatars_party_section;

import android.content.Context;
import android.util.AttributeSet;
import androidx.compose.ui.e;
import androidx.compose.ui.platform.AbstractComposeView;
import com.disney.wdpro.ma.compose.party.avatars_party_section.RecommenderAvatarStackComposeUI;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.m;
import n1.w;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\u000b\u0010\fR7\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/compose/RecommenderAvatarStackComposeUI;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Content", "(Ln1/m;I)V", "", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<set-?>", "avatars$delegate", "Ln1/b2;", "getAvatars", "()Ljava/util/List;", "setAvatars", "(Ljava/util/List;)V", "avatars", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderAvatarStackComposeUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderAvatarStackComposeUI.kt\ncom/disney/wdpro/recommender/ui/common/compose/RecommenderAvatarStackComposeUI\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,44:1\n85#2:45\n117#2,2:46\n*S KotlinDebug\n*F\n+ 1 RecommenderAvatarStackComposeUI.kt\ncom/disney/wdpro/recommender/ui/common/compose/RecommenderAvatarStackComposeUI\n*L\n25#1:45\n25#1:46,2\n*E\n"})
public final class RecommenderAvatarStackComposeUI extends AbstractComposeView {
    public static final int $stable = AbstractComposeView.$stable;

    /* JADX INFO: renamed from: avatars$delegate, reason: from kotlin metadata */
    @NotNull
    private final b2 avatars;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RecommenderAvatarStackComposeUI(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$0(RecommenderAvatarStackComposeUI recommenderAvatarStackComposeUI, int i, m mVar, int i2) {
        recommenderAvatarStackComposeUI.Content(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public void Content(@Nullable m mVar, final int i) {
        int i2;
        m mVarA = mVar.A(-831201498);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? mVarA.changed(this) : mVarA.P(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-831201498, i2, -1, "com.disney.wdpro.recommender.ui.common.compose.RecommenderAvatarStackComposeUI.Content (RecommenderAvatarStackComposeUI.kt:27)");
            }
            MAAvatarsPartySectionComposableKt.MAAvatarsPartySectionComposable((e) null, new MAAvatarsPartySectionComposableConfig(getAvatars()), mVarA, MAAvatarsPartySectionComposableConfig.$stable << 3, 1);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: o50.a
                public final Object invoke(Object obj, Object obj2) {
                    return RecommenderAvatarStackComposeUI.Content$lambda$0(this.a, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    public final List<MAAssetType> getAvatars() {
        return (List) this.avatars.getValue();
    }

    public final void setAvatars(@NotNull List<? extends MAAssetType> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.avatars.setValue(list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RecommenderAvatarStackComposeUI(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RecommenderAvatarStackComposeUI(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.avatars = j4.i(CollectionsKt.emptyList(), (i4) null, 2, (Object) null);
    }

    public /* synthetic */ RecommenderAvatarStackComposeUI(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
