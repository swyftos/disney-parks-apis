package com.disney.wdpro.ma.orion.ui.experiences.adapters;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import c1.h1;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAImageComposableKt;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeDelegateAdapter;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeViewHolder;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.orion.compose.ui.experiences.toggle.OrionLightningLaneToggleComposableData;
import com.disney.wdpro.ma.orion.compose.ui.experiences.toggle.OrionLightningLaneToggleComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.experiences.toggle.OrionLightningLaneToggleTextConfiguration;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import g3.u;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.h;
import n1.i0;
import n1.m;
import n1.w;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00132\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0011\u0012\u0013B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionLightningLaneToggleDelegateAdapter;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeDelegateAdapter;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionLightningLaneToggleDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionLightningLaneToggleDelegateAdapter$Model;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "Model", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionLightningLaneToggleDelegateAdapter implements MAComposeDelegateAdapter<ViewHolder, Model> {
    public static final int VIEW_TYPE = 850;

    @NotNull
    private final Context context;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionLightningLaneToggleDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeViewHolder;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionLightningLaneToggleDelegateAdapter;Landroidx/compose/ui/platform/ComposeView;)V", "bind", "", "model", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionLightningLaneToggleDelegateAdapter$Model;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOrionLightningLaneToggleDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionLightningLaneToggleDelegateAdapter.kt\ncom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionLightningLaneToggleDelegateAdapter$ViewHolder\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,114:1\n70#2:115\n66#2,10:116\n77#2:207\n80#3,6:126\n87#3,3:141\n90#3,2:150\n80#3,6:164\n87#3,3:179\n90#3,2:188\n94#3:202\n94#3:206\n391#4,9:132\n400#4:152\n391#4,9:170\n400#4:190\n401#4,2:200\n401#4,2:204\n4360#5,6:144\n4360#5,6:182\n87#6:153\n83#6,10:154\n94#6:203\n1282#7,6:191\n113#8:197\n113#8:198\n113#8:199\n*S KotlinDebug\n*F\n+ 1 OrionLightningLaneToggleDelegateAdapter.kt\ncom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionLightningLaneToggleDelegateAdapter$ViewHolder\n*L\n49#1:115\n49#1:116,10\n49#1:207\n49#1:126,6\n49#1:141,3\n49#1:150,2\n59#1:164,6\n59#1:179,3\n59#1:188,2\n59#1:202\n49#1:206\n49#1:132,9\n49#1:152\n59#1:170,9\n59#1:190\n59#1:200,2\n49#1:204,2\n49#1:144,6\n59#1:182,6\n59#1:153\n59#1:154,10\n59#1:203\n62#1:191,6\n66#1:197\n67#1:198\n79#1:199\n*E\n"})
    public final class ViewHolder extends MAComposeViewHolder {

        @NotNull
        private final ComposeView composeView;
        final /* synthetic */ OrionLightningLaneToggleDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull OrionLightningLaneToggleDelegateAdapter orionLightningLaneToggleDelegateAdapter, ComposeView composeView) {
            super(composeView);
            Intrinsics.checkNotNullParameter(composeView, "composeView");
            this.this$0 = orionLightningLaneToggleDelegateAdapter;
            this.composeView = composeView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(Model model, m mVar, int i) {
            if (mVar.e((i & 3) != 2, i & 1)) {
                if (w.P()) {
                    w.Y(-728663504, i, -1, "com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionLightningLaneToggleDelegateAdapter.ViewHolder.bind.<anonymous> (OrionLightningLaneToggleDelegateAdapter.kt:48)");
                }
                androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                b2.e.a aVar2 = b2.e.a;
                d0 d0VarI = q.i(aVar2.o(), false);
                int iHashCode = Long.hashCode(h.b(mVar, 0));
                i0 i0VarF = mVar.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, aVar);
                g.a aVar3 = g.k0;
                Function0 function0A = aVar3.a();
                if (mVar.B() == null) {
                    h.d();
                }
                mVar.k();
                if (mVar.z()) {
                    mVar.T(function0A);
                } else {
                    mVar.g();
                }
                m mVarA = z4.a(mVar);
                z4.b(mVarA, d0VarI, aVar3.e());
                z4.b(mVarA, i0VarF, aVar3.g());
                Function2 function2B = aVar3.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar3.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                MAAssetType.MAImageAsset backgroundImage = model.getBackgroundImage();
                if (backgroundImage == null) {
                    mVar.s(-1718562552);
                } else {
                    mVar.s(-1718562551);
                    if (backgroundImage instanceof MAAssetType.MAImageAsset) {
                        mVar.s(-1555375268);
                        MAImageComposableKt.MAImageTypeComposable(wVar.i(aVar), backgroundImage, (String) null, x2.h.a.a(), mVar, 3072, 4);
                    } else {
                        mVar.s(-1557797143);
                    }
                    mVar.q();
                }
                mVar.q();
                d0 d0VarA = c0.a(j.a.k(), aVar2.k(), mVar, 0);
                int iHashCode2 = Long.hashCode(h.b(mVar, 0));
                i0 i0VarF2 = mVar.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar, aVar);
                Function0 function0A2 = aVar3.a();
                if (mVar.B() == null) {
                    h.d();
                }
                mVar.k();
                if (mVar.z()) {
                    mVar.T(function0A2);
                } else {
                    mVar.g();
                }
                m mVarA2 = z4.a(mVar);
                z4.b(mVarA2, d0VarA, aVar3.e());
                z4.b(mVarA2, i0VarF2, aVar3.g());
                Function2 function2B2 = aVar3.b();
                if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE2, aVar3.f());
                g0 g0Var = g0.a;
                Object objN = mVar.N();
                if (objN == m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.adapters.c
                        public final Object invoke(Object obj) {
                            return OrionLightningLaneToggleDelegateAdapter.ViewHolder.bind$lambda$0$0$1$0$0((g3.g0) obj);
                        }
                    };
                    mVar.G(objN);
                }
                OrionLightningLaneToggleComposableKt.OrionLightningLaneToggleComposable(new OrionLightningLaneToggleComposableData(model.getChecked(), model.getTextConfiguration(), model.getContentDescription(), model.getOnCheckedChange()), p2.o(u.e(aVar, true, (Function1) objN), x3.h.h(16), x3.h.h(6)), mVar, OrionLightningLaneToggleComposableData.$stable, 0);
                h1.b(p2.p(aVar, 0.0f, 0.0f, 3, (Object) null), MAHyperionColors.INSTANCE.getCoolGrey().getColor300-0d7_KjU(), x3.h.h(1), 0.0f, mVar, 390, 8);
                mVar.i();
                mVar.i();
                if (w.P()) {
                    w.X();
                }
            } else {
                mVar.n();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0$0$1$0$0(g3.g0 g0Var) {
            Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
            g3.d0.f0(g0Var, "");
            return Unit.INSTANCE;
        }

        public final void bind(@NotNull final Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.composeView.setContent(v.c(-728663504, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.experiences.adapters.d
                public final Object invoke(Object obj, Object obj2) {
                    return OrionLightningLaneToggleDelegateAdapter.ViewHolder.bind$lambda$0(model, (m) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    public OrionLightningLaneToggleDelegateAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        onBindViewHolder((ViewHolder) g0Var, (Model) gVar, (List<? extends Object>) list);
    }

    public /* bridge */ void onViewRecycled(@NotNull ViewHolder viewHolder) {
        super.onViewRecycled(viewHolder);
    }

    @NotNull
    /* JADX INFO: renamed from: onCreateViewHolder, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public ViewHolder m242onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new ViewHolder(this, new ComposeView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null));
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(MAComposeViewHolder mAComposeViewHolder, com.disney.wdpro.commons.adapter.g gVar, List list) {
        onBindViewHolder((ViewHolder) mAComposeViewHolder, (Model) gVar, (List<? extends Object>) list);
    }

    public /* bridge */ void onBindViewHolder(@NotNull ViewHolder viewHolder, @NotNull Model model, @Nullable List<? extends Object> list) {
        super.onBindViewHolder(viewHolder, model, list);
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0001H\u0016J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0001H\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0015\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003JI\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001J\u0013\u0010$\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\u001dHÖ\u0001J\t\u0010'\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionLightningLaneToggleDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "checked", "", "textConfiguration", "Lcom/disney/wdpro/ma/orion/compose/ui/experiences/toggle/OrionLightningLaneToggleTextConfiguration;", "contentDescription", "", "backgroundImage", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "onCheckedChange", "Lkotlin/Function1;", "", "<init>", "(ZLcom/disney/wdpro/ma/orion/compose/ui/experiences/toggle/OrionLightningLaneToggleTextConfiguration;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lkotlin/jvm/functions/Function1;)V", "getChecked", "()Z", "getTextConfiguration", "()Lcom/disney/wdpro/ma/orion/compose/ui/experiences/toggle/OrionLightningLaneToggleTextConfiguration;", "getContentDescription", "()Ljava/lang/String;", "getBackgroundImage", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getOnCheckedChange", "()Lkotlin/jvm/functions/Function1;", "compareContentTo", "other", "isTheSameAs", "getViewType", "", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @Nullable
        private final MAAssetType backgroundImage;
        private final boolean checked;

        @NotNull
        private final String contentDescription;

        @NotNull
        private final Function1<Boolean, Unit> onCheckedChange;

        @NotNull
        private final OrionLightningLaneToggleTextConfiguration textConfiguration;

        /* JADX WARN: Multi-variable type inference failed */
        public Model(boolean z, @NotNull OrionLightningLaneToggleTextConfiguration orionLightningLaneToggleTextConfiguration, @NotNull String str, @Nullable MAAssetType mAAssetType, @NotNull Function1<? super Boolean, Unit> function1) {
            Intrinsics.checkNotNullParameter(orionLightningLaneToggleTextConfiguration, "textConfiguration");
            Intrinsics.checkNotNullParameter(str, "contentDescription");
            Intrinsics.checkNotNullParameter(function1, "onCheckedChange");
            this.checked = z;
            this.textConfiguration = orionLightningLaneToggleTextConfiguration;
            this.contentDescription = str;
            this.backgroundImage = mAAssetType;
            this.onCheckedChange = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, boolean z, OrionLightningLaneToggleTextConfiguration orionLightningLaneToggleTextConfiguration, String str, MAAssetType mAAssetType, Function1 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                z = model.checked;
            }
            if ((i & 2) != 0) {
                orionLightningLaneToggleTextConfiguration = model.textConfiguration;
            }
            if ((i & 4) != 0) {
                str = model.contentDescription;
            }
            if ((i & 8) != 0) {
                mAAssetType = model.backgroundImage;
            }
            if ((i & 16) != 0) {
                function1 = model.onCheckedChange;
            }
            Function1 function2 = function1;
            String str2 = str;
            return model.copy(z, orionLightningLaneToggleTextConfiguration, str2, mAAssetType, function2);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(((Model) other).textConfiguration.getText(), this.textConfiguration.getText());
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getChecked() {
            return this.checked;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionLightningLaneToggleTextConfiguration getTextConfiguration() {
            return this.textConfiguration;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getContentDescription() {
            return this.contentDescription;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final MAAssetType getBackgroundImage() {
            return this.backgroundImage;
        }

        @NotNull
        public final Function1<Boolean, Unit> component5() {
            return this.onCheckedChange;
        }

        @NotNull
        public final Model copy(boolean checked, @NotNull OrionLightningLaneToggleTextConfiguration textConfiguration, @NotNull String contentDescription, @Nullable MAAssetType backgroundImage, @NotNull Function1<? super Boolean, Unit> onCheckedChange) {
            Intrinsics.checkNotNullParameter(textConfiguration, "textConfiguration");
            Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
            Intrinsics.checkNotNullParameter(onCheckedChange, "onCheckedChange");
            return new Model(checked, textConfiguration, contentDescription, backgroundImage, onCheckedChange);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return this.checked == model.checked && Intrinsics.areEqual(this.textConfiguration, model.textConfiguration) && Intrinsics.areEqual(this.contentDescription, model.contentDescription) && Intrinsics.areEqual(this.backgroundImage, model.backgroundImage) && Intrinsics.areEqual(this.onCheckedChange, model.onCheckedChange);
        }

        @Nullable
        public final MAAssetType getBackgroundImage() {
            return this.backgroundImage;
        }

        public final boolean getChecked() {
            return this.checked;
        }

        @NotNull
        public final String getContentDescription() {
            return this.contentDescription;
        }

        @NotNull
        public final Function1<Boolean, Unit> getOnCheckedChange() {
            return this.onCheckedChange;
        }

        @NotNull
        public final OrionLightningLaneToggleTextConfiguration getTextConfiguration() {
            return this.textConfiguration;
        }

        public int getViewType() {
            return 850;
        }

        public int hashCode() {
            int iHashCode = ((((Boolean.hashCode(this.checked) * 31) + this.textConfiguration.hashCode()) * 31) + this.contentDescription.hashCode()) * 31;
            MAAssetType mAAssetType = this.backgroundImage;
            return ((iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31) + this.onCheckedChange.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(((Model) other).textConfiguration.getText(), this.textConfiguration.getText());
        }

        @NotNull
        public String toString() {
            return "Model(checked=" + this.checked + ", textConfiguration=" + this.textConfiguration + ", contentDescription=" + this.contentDescription + ", backgroundImage=" + this.backgroundImage + ", onCheckedChange=" + this.onCheckedChange + ")";
        }

        public /* synthetic */ Model(boolean z, OrionLightningLaneToggleTextConfiguration orionLightningLaneToggleTextConfiguration, String str, MAAssetType mAAssetType, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, orionLightningLaneToggleTextConfiguration, (i & 4) != 0 ? "" : str, (i & 8) != 0 ? null : mAAssetType, function1);
        }
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
