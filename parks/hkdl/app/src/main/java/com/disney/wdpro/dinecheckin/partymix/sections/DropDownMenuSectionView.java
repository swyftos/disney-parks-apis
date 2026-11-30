package com.disney.wdpro.dinecheckin.partymix.sections;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.disney.wdpro.dinecheckin.model.SingleSelectionWrapper;
import com.disney.wdpro.dinecheckin.partymix.sections.DropDownMenuSectionView;
import com.disney.wdpro.dinecheckin.views.SectionInlineMessage;
import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import gq.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import op.d;
import op.e;
import pq.l;
import pq.m;
import wq.f;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J5\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u000fH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00112\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0011H\u0016¢\u0006\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00105\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00101R\u0014\u00106\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u00108\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010.R\u0014\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010<\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010.R\u0014\u0010=\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00107R\u0014\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006A"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/sections/DropDownMenuSectionView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lpq/m;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "<init>", "(Landroid/content/Context;)V", "Lxq/a;", "model", "Lcom/disney/wdpro/dinecheckin/model/SingleSelectionWrapper;", "optionWrapper", "Lpq/l;", "listener", "", "zLayer", "", "nextCta", "", "g", "(Lxq/a;Lcom/disney/wdpro/dinecheckin/model/SingleSelectionWrapper;Lpq/l;FLjava/lang/String;)V", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$b;", "m", "(Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$b;)V", "", "Landroid/view/View;", "getViews", "()Ljava/util/List;", "getBottomDividerView", "()Landroid/view/View;", "getRootLayout", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader;", "getCollapsibleSectionHeader", "()Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader;", "subtitle", "a", "(Ljava/lang/String;)V", "Loq/a;", "state", "b", "(Loq/a;)V", "d", "()V", "collapsibleHeader", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader;", "contentLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/TextView;", "title", "Landroid/widget/TextView;", "Landroid/widget/Spinner;", "spinner", "Landroid/widget/Spinner;", "disclaimer", "bottomDivider", "Landroid/view/View;", "nextButtonLayout", "Landroid/widget/Button;", "nextButton", "Landroid/widget/Button;", "dividerLayout", "headerDivider", "Lcom/disney/wdpro/dinecheckin/views/SectionInlineMessage;", "inlineMessage", "Lcom/disney/wdpro/dinecheckin/views/SectionInlineMessage;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDropDownMenuSectionView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DropDownMenuSectionView.kt\ncom/disney/wdpro/dinecheckin/partymix/sections/DropDownMenuSectionView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,137:1\n1563#2:138\n1634#2,3:139\n*S KotlinDebug\n*F\n+ 1 DropDownMenuSectionView.kt\ncom/disney/wdpro/dinecheckin/partymix/sections/DropDownMenuSectionView\n*L\n90#1:138\n90#1:139,3\n*E\n"})
public final class DropDownMenuSectionView extends ConstraintLayout implements m {
    private final View bottomDivider;
    private final CheckInCollapsibleSectionHeader collapsibleHeader;
    private final ConstraintLayout contentLayout;
    private final TextView disclaimer;
    private final ConstraintLayout dividerLayout;
    private final View headerDivider;
    private final SectionInlineMessage inlineMessage;
    private final Button nextButton;
    private final ConstraintLayout nextButtonLayout;
    private final Spinner spinner;
    private final TextView title;

    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J7\u0010\r\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/disney/wdpro/dinecheckin/partymix/sections/DropDownMenuSectionView$a", "Landroid/widget/AdapterView$OnItemSelectedListener;", "Landroid/widget/AdapterView;", "parent", "", "onNothingSelected", "(Landroid/widget/AdapterView;)V", "Landroid/view/View;", "view", "", "position", "", NotificationCenterActivity.NOTIFICATION_ID, "onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements AdapterView.OnItemSelectedListener {
        final /* synthetic */ l $listener;
        final /* synthetic */ xq.a $model;
        final /* synthetic */ SingleSelectionWrapper $optionWrapper;
        final /* synthetic */ DropDownMenuSectionView this$0;

        a(SingleSelectionWrapper singleSelectionWrapper, l lVar, xq.a aVar, DropDownMenuSectionView dropDownMenuSectionView) {
            this.$optionWrapper = singleSelectionWrapper;
            this.$listener = lVar;
            this.$model = aVar;
            this.this$0 = dropDownMenuSectionView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(DropDownMenuSectionView dropDownMenuSectionView) {
            gq.m.m(dropDownMenuSectionView.spinner, 0L, 1, null);
            return Unit.INSTANCE;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
            SingleSelectionWrapper singleSelectionWrapper = this.$optionWrapper;
            singleSelectionWrapper.c(singleSelectionWrapper.a().get(position).getValue());
            this.$listener.q(this.$model.getId());
            Context context = this.this$0.getContext();
            if (context != null) {
                final DropDownMenuSectionView dropDownMenuSectionView = this.this$0;
                b.d(context, new Function0() { // from class: pq.c
                    public final Object invoke() {
                        return DropDownMenuSectionView.a.b(dropDownMenuSectionView);
                    }
                });
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> parent) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DropDownMenuSectionView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        LayoutInflater.from(getContext()).inflate(e.dine_check_in_questionnaire_drop_down_menu_section, (ViewGroup) this, true);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        setLayoutTransition(layoutTransition);
        View viewFindViewById = findViewById(d.collapsibleHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.collapsibleHeader = (CheckInCollapsibleSectionHeader) viewFindViewById;
        ConstraintLayout constraintLayoutFindViewById = findViewById(d.contentLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.contentLayout = constraintLayoutFindViewById;
        View viewFindViewById2 = findViewById(d.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.title = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(d.spinner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.spinner = (Spinner) viewFindViewById3;
        View viewFindViewById4 = findViewById(d.footer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.disclaimer = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(d.divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.bottomDivider = viewFindViewById5;
        ConstraintLayout constraintLayoutFindViewById2 = findViewById(d.nextButtonLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.nextButtonLayout = constraintLayoutFindViewById2;
        View viewFindViewById6 = findViewById(d.nextButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.nextButton = (Button) viewFindViewById6;
        ConstraintLayout constraintLayoutFindViewById3 = findViewById(d.dividerLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById3, "findViewById(...)");
        this.dividerLayout = constraintLayoutFindViewById3;
        View viewFindViewById7 = findViewById(d.headerDivider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.headerDivider = viewFindViewById7;
        Object objFindViewById = findViewById(d.inlineMessage);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.inlineMessage = (SectionInlineMessage) objFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(l lVar, xq.a aVar, View view) {
        lVar.t(aVar.getId(), pp.b.Next);
    }

    @Override // pq.m
    public void a(String subtitle) {
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        this.collapsibleHeader.H(subtitle);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // pq.m
    public void b(oq.a state) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof oq.a.b) {
            this.nextButton.setEnabled(true);
            this.nextButton.setText(((oq.a.b) state).getText());
        } else {
            if (!(state instanceof oq.a.C0108a)) {
                throw new NoWhenBranchMatchedException();
            }
            this.nextButton.setEnabled(false);
            this.nextButton.setText(((oq.a.C0108a) state).getText());
        }
    }

    @Override // pq.m
    public void d() {
        gq.m.r(this.headerDivider);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(final xq.a model, SingleSelectionWrapper optionWrapper, final l listener, float zLayer, String nextCta) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(optionWrapper, "optionWrapper");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(nextCta, "nextCta");
        this.collapsibleHeader.setTranslationZ(zLayer);
        this.contentLayout.setTranslationZ(zLayer);
        this.nextButtonLayout.setTranslationZ(zLayer);
        this.dividerLayout.setTranslationZ(zLayer + 1);
        this.title.setText(model.getTitle());
        this.disclaimer.setText(model.getFullFooter());
        Button button = this.nextButton;
        button.setText(nextCta);
        button.setOnClickListener(new View.OnClickListener() { // from class: pq.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DropDownMenuSectionView.k(listener, model, view);
            }
        });
        zq.a.a(this.inlineMessage, model.getInlineMessage());
        Context context = getContext();
        if (context != null) {
            int i = e.dine_check_in_questionnaire_drop_down_menu_section_item;
            List<f> listA = optionWrapper.a();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
            Iterator<T> it = listA.iterator();
            while (it.hasNext()) {
                arrayList.add(((f) it.next()).getText());
            }
            ArrayAdapter arrayAdapter = new ArrayAdapter(context, i, arrayList);
            arrayAdapter.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
            this.spinner.setAdapter((SpinnerAdapter) arrayAdapter);
            this.spinner.setOnItemSelectedListener(new a(optionWrapper, listener, model, this));
        }
    }

    @Override // pq.m
    /* JADX INFO: renamed from: getBottomDividerView, reason: from getter */
    public View getBottomDivider() {
        return this.bottomDivider;
    }

    @Override // pq.m
    /* JADX INFO: renamed from: getCollapsibleSectionHeader, reason: from getter */
    public CheckInCollapsibleSectionHeader getCollapsibleHeader() {
        return this.collapsibleHeader;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pq.m
    public View getRootLayout() {
        return this;
    }

    @Override // pq.m
    public List<View> getViews() {
        return CollectionsKt.listOf(new ConstraintLayout[]{this.contentLayout, this.nextButtonLayout});
    }

    public void m(CheckInCollapsibleSectionHeader.SummaryModel model, CheckInCollapsibleSectionHeader.b listener) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.collapsibleHeader.n(model, listener);
    }
}
