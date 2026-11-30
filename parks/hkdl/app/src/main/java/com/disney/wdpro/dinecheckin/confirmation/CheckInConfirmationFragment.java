package com.disney.wdpro.dinecheckin.confirmation;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.navigation.z;
import com.disney.wdpro.dinecheckin.checkin.CheckInActivity;
import com.disney.wdpro.dinecheckin.confirmation.CheckInConfirmationFragment;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import gq.m;
import gq.n;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import pu.i;
import qp.d;
import wp.e;
import wp.f;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0012\u001a\u00020\u0007*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u0007*\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010!\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0007H\u0016¢\u0006\u0004\b#\u0010\u0004J\u0019\u0010&\u001a\u00020\u00072\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u001b\u00106\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R(\u00108\u001a\b\u0012\u0004\u0012\u000201078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006>"}, d2 = {"Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationFragment;", "Lqp/c;", "Lqp/d;", "<init>", "()V", "Lcom/disney/wdpro/dinecheckin/confirmation/b;", "state", "", "X2", "(Lcom/disney/wdpro/dinecheckin/confirmation/b;)V", "Lcom/disney/wdpro/dinecheckin/confirmation/a;", "modelWrapper", "Y2", "(Lcom/disney/wdpro/dinecheckin/confirmation/a;)V", "Landroidx/constraintlayout/widget/c;", "Landroid/view/View;", "summary", "viewAbove", "S2", "(Landroidx/constraintlayout/widget/c;Landroid/view/View;Landroid/view/View;)V", "W2", "(Landroid/view/View;)V", "Lsp/b;", "G2", "()Lsp/b;", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Y0", "", "error", "B0", "(Ljava/lang/Throwable;)V", "Lwp/e;", "args$delegate", "Landroidx/navigation/z;", "T2", "()Lwp/e;", "args", "Lyp/b;", "binding", "Lyp/b;", "Lcom/disney/wdpro/dinecheckin/confirmation/c;", "checkInConfirmationViewModel$delegate", "Lkotlin/Lazy;", "U2", "()Lcom/disney/wdpro/dinecheckin/confirmation/c;", "checkInConfirmationViewModel", "Lpu/i;", "checkInConfirmationViewModelFactory", "Lpu/i;", "V2", "()Lpu/i;", "setCheckInConfirmationViewModelFactory", "(Lpu/i;)V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInConfirmationFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInConfirmationFragment.kt\ncom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationFragment\n+ 2 FragmentNavArgsLazy.kt\nandroidx/navigation/fragment/FragmentNavArgsLazyKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,163:1\n42#2,3:164\n41#3,2:167\n29#3:169\n43#3:170\n13#3,3:175\n16#3:179\n1869#4,2:171\n1869#4,2:173\n13#5:178\n*S KotlinDebug\n*F\n+ 1 CheckInConfirmationFragment.kt\ncom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationFragment\n*L\n31#1:164,3\n44#1:167,2\n44#1:169\n44#1:170\n39#1:175,3\n39#1:179\n102#1:171,2\n114#1:173,2\n39#1:178\n*E\n"})
public final class CheckInConfirmationFragment extends qp.c implements d {
    private yp.b binding;

    /* JADX INFO: renamed from: args$delegate, reason: from kotlin metadata */
    private final z args = new z(Reflection.getOrCreateKotlinClass(e.class), new b(this));

    /* JADX INFO: renamed from: checkInConfirmationViewModel$delegate, reason: from kotlin metadata */
    private final Lazy checkInConfirmationViewModel = LazyKt.lazy(new Function0() { // from class: wp.d
        public final Object invoke() {
            return CheckInConfirmationFragment.R2(this.a);
        }
    });

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$observe$1\n+ 2 CheckInConfirmationFragment.kt\ncom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationFragment\n*L\n1#1,43:1\n44#2:44\n*E\n"})
    public static final class a<T> implements s0 {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void onChanged(T t) {
            CheckInConfirmationFragment.this.X2((com.disney.wdpro.dinecheckin.confirmation.b) t);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/navigation/y;", "Args", "Landroid/os/Bundle;", "invoke", "()Landroid/os/Bundle;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentNavArgsLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentNavArgsLazy.kt\nandroidx/navigation/fragment/FragmentNavArgsLazyKt$navArgs$1\n*L\n1#1,45:1\n*E\n"})
    public static final class b extends Lambda implements Function0<Bundle> {
        final /* synthetic */ Fragment $this_navArgs;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Fragment fragment) {
            super(0);
            this.$this_navArgs = fragment;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Bundle m246invoke() {
            Bundle arguments = this.$this_navArgs.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.$this_navArgs + " has null arguments");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c R2(CheckInConfirmationFragment checkInConfirmationFragment) {
        checkInConfirmationFragment.V2();
        return (c) v1.c(checkInConfirmationFragment, (u1.c) null).a(c.class);
    }

    private final void S2(androidx.constraintlayout.widget.c cVar, View view, View view2) {
        cVar.s(view.getId(), 3, view2.getId(), 4);
        cVar.s(view.getId(), 6, 0, 6);
        cVar.s(view.getId(), 7, 0, 7);
    }

    private final e T2() {
        return (e) this.args.getValue();
    }

    private final c U2() {
        return (c) this.checkInConfirmationViewModel.getValue();
    }

    private final void W2(View view) {
        view.setId(View.generateViewId());
        yp.b bVar = this.binding;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bVar = null;
        }
        bVar.confirmationContentLayout.addView(view, -1, -2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X2(com.disney.wdpro.dinecheckin.confirmation.b state) {
        if (state instanceof com.disney.wdpro.dinecheckin.confirmation.b.C0040b) {
            Y2(((com.disney.wdpro.dinecheckin.confirmation.b.C0040b) state).a());
        } else if (state instanceof com.disney.wdpro.dinecheckin.confirmation.b.a) {
            CheckInActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.checkin.CheckInActivity");
            com.disney.wdpro.dinecheckin.confirmation.b.a aVar = (com.disney.wdpro.dinecheckin.confirmation.b.a) state;
            activity.c2(aVar.b(), aVar.a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.view.View, com.disney.wdpro.dinecheckin.confirmation.CheckInConfirmationSummaryView, java.lang.Object] */
    private final void Y2(final com.disney.wdpro.dinecheckin.confirmation.a modelWrapper) {
        yp.b bVar = this.binding;
        yp.b bVar2 = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bVar = null;
        }
        bVar.headerText.setText(modelWrapper.e());
        yp.b bVar3 = this.binding;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bVar3 = null;
        }
        bVar3.subHeaderText.setText(modelWrapper.g());
        yp.b bVar4 = this.binding;
        if (bVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bVar4 = null;
        }
        bVar4.facilityName.setText(modelWrapper.i().b());
        yp.b bVar5 = this.binding;
        if (bVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bVar5 = null;
        }
        bVar5.facilityLocation.setText(modelWrapper.i().a());
        f fVarD = modelWrapper.i().d();
        if (fVarD.c()) {
            yp.b bVar6 = this.binding;
            if (bVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                bVar6 = null;
            }
            LinearLayout linearLayout = bVar6.timeContainer;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "timeContainer");
            m.r(linearLayout);
            yp.b bVar7 = this.binding;
            if (bVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                bVar7 = null;
            }
            bVar7.time.setText(fVarD.a());
            yp.b bVar8 = this.binding;
            if (bVar8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                bVar8 = null;
            }
            bVar8.timeSubtitle.setText(fVarD.b());
        } else {
            yp.b bVar9 = this.binding;
            if (bVar9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                bVar9 = null;
            }
            ViewExtKt.f(bVar9.timeContainer);
        }
        String strK = modelWrapper.k();
        if (strK != null) {
            yp.b bVar10 = this.binding;
            if (bVar10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                bVar10 = null;
            }
            bVar10.walkUpTimeChangeText.setText(strK);
            yp.b bVar11 = this.binding;
            if (bVar11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                bVar11 = null;
            }
            TextView textView = bVar11.walkUpTimeChangeText;
            Intrinsics.checkNotNullExpressionValue(textView, "walkUpTimeChangeText");
            m.r(textView);
            yp.b bVar12 = this.binding;
            if (bVar12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                bVar12 = null;
            }
            TextView textView2 = bVar12.walkUpTimeChangeIcon;
            Intrinsics.checkNotNullExpressionValue(textView2, "walkUpTimeChangeIcon");
            m.r(textView2);
        }
        String strE = modelWrapper.i().e();
        if (strE != null) {
            yp.b bVar13 = this.binding;
            if (bVar13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                bVar13 = null;
            }
            bVar13.walkUpMealPeriodWarning.setText(strE);
            yp.b bVar14 = this.binding;
            if (bVar14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                bVar14 = null;
            }
            TextView textView3 = bVar14.walkUpMealPeriodWarning;
            Intrinsics.checkNotNullExpressionValue(textView3, "walkUpMealPeriodWarning");
            m.r(textView3);
        }
        ArrayList<ConstraintLayout> arrayList = new ArrayList();
        for (CheckInConfirmationSummaryView.SummaryModel summaryModel : modelWrapper.c()) {
            Context context = getContext();
            if (context != null) {
                ?? checkInConfirmationSummaryView = new CheckInConfirmationSummaryView(context);
                checkInConfirmationSummaryView.f(summaryModel);
                W2(checkInConfirmationSummaryView);
                arrayList.add(checkInConfirmationSummaryView);
            }
        }
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        yp.b bVar15 = this.binding;
        if (bVar15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bVar15 = null;
        }
        cVar.p(bVar15.confirmationContentLayout);
        yp.b bVar16 = this.binding;
        if (bVar16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bVar16 = null;
        }
        ConstraintLayout constraintLayout = bVar16.timeBottomDivider;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "timeBottomDivider");
        for (ConstraintLayout constraintLayout2 : arrayList) {
            S2(cVar, constraintLayout2, constraintLayout);
            constraintLayout = constraintLayout2;
        }
        yp.b bVar17 = this.binding;
        if (bVar17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bVar17 = null;
        }
        ConstraintLayout constraintLayout3 = bVar17.contactNameSummary;
        Intrinsics.checkNotNullExpressionValue(constraintLayout3, "contactNameSummary");
        S2(cVar, constraintLayout3, constraintLayout);
        yp.b bVar18 = this.binding;
        if (bVar18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bVar18 = null;
        }
        cVar.i(bVar18.confirmationContentLayout);
        CheckInConfirmationSummaryView.SummaryModel summaryModelA = modelWrapper.a();
        if (summaryModelA != null) {
            yp.b bVar19 = this.binding;
            if (bVar19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                bVar19 = null;
            }
            ConstraintLayout constraintLayout4 = bVar19.contactNameSummary;
            Intrinsics.checkNotNullExpressionValue(constraintLayout4, "contactNameSummary");
            m.r(constraintLayout4);
            yp.b bVar20 = this.binding;
            if (bVar20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                bVar20 = null;
            }
            bVar20.contactNameSummary.f(summaryModelA);
        }
        yp.b bVar21 = this.binding;
        if (bVar21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bVar21 = null;
        }
        bVar21.noTextMessageWarning.setText(modelWrapper.f());
        yp.b bVar22 = this.binding;
        if (bVar22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bVar22 = null;
        }
        bVar22.viewMenuContainer.setOnClickListener(new View.OnClickListener() { // from class: wp.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CheckInConfirmationFragment.Z2(this.a, modelWrapper, view);
            }
        });
        yp.b bVar23 = this.binding;
        if (bVar23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bVar23 = null;
        }
        bVar23.viewMenuContainer.setContentDescription(modelWrapper.h());
        String strC = modelWrapper.i().c();
        if (strC != null) {
            yp.b bVar24 = this.binding;
            if (bVar24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                bVar24 = null;
            }
            ConstraintLayout constraintLayout5 = bVar24.viewMenuContainer;
            Intrinsics.checkNotNullExpressionValue(constraintLayout5, "viewMenuContainer");
            m.r(constraintLayout5);
            yp.b bVar25 = this.binding;
            if (bVar25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                bVar25 = null;
            }
            bVar25.viewMenuText.setText(strC);
        } else {
            yp.b bVar26 = this.binding;
            if (bVar26 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                bVar26 = null;
            }
            ViewExtKt.f(bVar26.viewMenuContainer);
        }
        yp.b bVar27 = this.binding;
        if (bVar27 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bVar27 = null;
        }
        bVar27.doneButton.setText(modelWrapper.b());
        yp.b bVar28 = this.binding;
        if (bVar28 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bVar28 = null;
        }
        bVar28.doneButton.setOnClickListener(new View.OnClickListener() { // from class: wp.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CheckInConfirmationFragment.a3(this.a, view);
            }
        });
        String strJ = modelWrapper.j();
        if (strJ != null) {
            yp.b bVar29 = this.binding;
            if (bVar29 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                bVar29 = null;
            }
            Button button = bVar29.walkUpCancelButton;
            Intrinsics.checkNotNullExpressionValue(button, "walkUpCancelButton");
            m.r(button);
            yp.b bVar30 = this.binding;
            if (bVar30 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                bVar30 = null;
            }
            bVar30.walkUpCancelButton.setText(strJ);
            yp.b bVar31 = this.binding;
            if (bVar31 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                bVar2 = bVar31;
            }
            bVar2.walkUpCancelButton.setOnClickListener(new View.OnClickListener() { // from class: wp.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CheckInConfirmationFragment.b3(this.a, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z2(CheckInConfirmationFragment checkInConfirmationFragment, com.disney.wdpro.dinecheckin.confirmation.a aVar, View view) {
        CheckInActivity activity = checkInConfirmationFragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.checkin.CheckInActivity");
        activity.t2(aVar.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a3(CheckInConfirmationFragment checkInConfirmationFragment, View view) {
        CheckInActivity activity = checkInConfirmationFragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.checkin.CheckInActivity");
        activity.g2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b3(CheckInConfirmationFragment checkInConfirmationFragment, View view) {
        checkInConfirmationFragment.U2().E();
    }

    @Override // qp.d
    public void B0(Throwable error) {
        U2().F(error);
    }

    @Override // qp.c
    public sp.b G2() {
        return sp.b.a.INSTANCE;
    }

    public final i<c> V2() {
        Intrinsics.throwUninitializedPropertyAccessException("checkInConfirmationViewModelFactory");
        return null;
    }

    @Override // qp.d
    public void Y0() {
        U2().G();
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m0<com.disney.wdpro.dinecheckin.confirmation.b> stateLiveData = U2().getStateLiveData();
        n.a(this, stateLiveData);
        stateLiveData.observe(this, new a());
        U2().H(T2().a());
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        yp.b bVarC = yp.b.c(inflater);
        Intrinsics.checkNotNullExpressionValue(bVarC, "inflate(...)");
        this.binding = bVarC;
        if (bVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bVarC = null;
        }
        RelativeLayout root = bVarC.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }
}
