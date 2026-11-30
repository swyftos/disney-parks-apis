package com.disney.wdpro.dinecheckin.partymix.sections;

import android.animation.LayoutTransition;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.disney.wdpro.dinecheckin.checkin.view.MultipleSelectionSectionOptionView;
import com.disney.wdpro.dinecheckin.model.SelectableOptionWrapper;
import com.disney.wdpro.dinecheckin.partymix.sections.MultipleSelectionSectionView;
import com.disney.wdpro.dinecheckin.views.SectionInlineMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import op.d;
import op.e;
import oq.a;
import pq.l;
import pq.m;
import xq.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J;\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\tH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001cH\u0016¢\u0006\u0004\b!\u0010 J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u000eH\u0016¢\u0006\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00100\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010;\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00101R\u0014\u0010<\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010>\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00101R\u0014\u0010?\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010=R\u0014\u0010A\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006C"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/sections/MultipleSelectionSectionView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lpq/m;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "<init>", "(Landroid/content/Context;)V", "", "sectionId", "", "Lcom/disney/wdpro/dinecheckin/model/SelectableOptionWrapper;", "selectableOptions", "Lpq/l;", "listener", "", "m", "(Ljava/lang/String;Ljava/util/List;Lpq/l;)V", "Lxq/b;", "model", "", "zLayer", "nextCta", "f", "(Lxq/b;Ljava/util/List;Lpq/l;FLjava/lang/String;)V", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$b;", "k", "(Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$b;)V", "Landroid/view/View;", "getViews", "()Ljava/util/List;", "getBottomDividerView", "()Landroid/view/View;", "getRootLayout", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader;", "getCollapsibleSectionHeader", "()Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader;", "subtitle", "a", "(Ljava/lang/String;)V", "Loq/a;", "state", "b", "(Loq/a;)V", "d", "()V", "collapsibleHeader", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader;", "contentLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/TableLayout;", "tableLayout", "Landroid/widget/TableLayout;", "Landroid/widget/TextView;", "header", "Landroid/widget/TextView;", "Landroid/widget/Button;", "nextButton", "Landroid/widget/Button;", "nextButtonLayout", "bottomDivider", "Landroid/view/View;", "dividerLayout", "headerDivider", "Lcom/disney/wdpro/dinecheckin/views/SectionInlineMessage;", "inlineMessage", "Lcom/disney/wdpro/dinecheckin/views/SectionInlineMessage;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultipleSelectionSectionView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultipleSelectionSectionView.kt\ncom/disney/wdpro/dinecheckin/partymix/sections/MultipleSelectionSectionView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,141:1\n1573#2:142\n1604#2,4:143\n1869#2,2:147\n*S KotlinDebug\n*F\n+ 1 MultipleSelectionSectionView.kt\ncom/disney/wdpro/dinecheckin/partymix/sections/MultipleSelectionSectionView\n*L\n97#1:142\n97#1:143,4\n105#1:147,2\n*E\n"})
public final class MultipleSelectionSectionView extends ConstraintLayout implements m {
    private final View bottomDivider;
    private final CheckInCollapsibleSectionHeader collapsibleHeader;
    private final ConstraintLayout contentLayout;
    private final ConstraintLayout dividerLayout;
    private final TextView header;
    private final View headerDivider;
    private final SectionInlineMessage inlineMessage;
    private final Button nextButton;
    private final ConstraintLayout nextButtonLayout;
    private final TableLayout tableLayout;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MultipleSelectionSectionView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        LayoutInflater.from(getContext()).inflate(e.dine_check_in_questionnaire_multi_selection_section, (ViewGroup) this, true);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        setLayoutTransition(layoutTransition);
        View viewFindViewById = findViewById(d.collapsibleSectionHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.collapsibleHeader = (CheckInCollapsibleSectionHeader) viewFindViewById;
        ConstraintLayout constraintLayoutFindViewById = findViewById(d.contentLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.contentLayout = constraintLayoutFindViewById;
        View viewFindViewById2 = findViewById(d.tableLayout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tableLayout = (TableLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(d.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.header = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(d.nextButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.nextButton = (Button) viewFindViewById4;
        ConstraintLayout constraintLayoutFindViewById2 = findViewById(d.nextButtonLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.nextButtonLayout = constraintLayoutFindViewById2;
        View viewFindViewById5 = findViewById(d.divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.bottomDivider = viewFindViewById5;
        ConstraintLayout constraintLayoutFindViewById3 = findViewById(d.dividerLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById3, "findViewById(...)");
        this.dividerLayout = constraintLayoutFindViewById3;
        View viewFindViewById6 = findViewById(d.headerDivider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.headerDivider = viewFindViewById6;
        Object objFindViewById = findViewById(d.inlineMessage);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.inlineMessage = (SectionInlineMessage) objFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(l lVar, b bVar, MultipleSelectionSectionView multipleSelectionSectionView, View view) {
        String id = bVar.getId();
        pp.b.Companion companion = pp.b.INSTANCE;
        CharSequence text = multipleSelectionSectionView.nextButton.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        lVar.t(id, companion.a(text));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void m(String sectionId, List<SelectableOptionWrapper> selectableOptions, l listener) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        TableRow tableRow = new TableRow(getContext());
        tableRow.setLayoutParams(new TableRow.LayoutParams(2));
        objectRef.element = tableRow;
        this.tableLayout.addView(tableRow);
        List<SelectableOptionWrapper> list = selectableOptions;
        ArrayList<MultipleSelectionSectionOptionView.b> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(new MultipleSelectionSectionOptionView.b((SelectableOptionWrapper) obj, i2, selectableOptions.size()));
            i = i2;
        }
        while (true) {
            int i3 = 0;
            for (MultipleSelectionSectionOptionView.b bVar : arrayList) {
                Context context = getContext();
                if (context != null) {
                    MultipleSelectionSectionOptionView multipleSelectionSectionOptionView = new MultipleSelectionSectionOptionView(context, null, 0, 6, null);
                    multipleSelectionSectionOptionView.setId(View.generateViewId());
                    multipleSelectionSectionOptionView.b(bVar, sectionId, listener);
                    ((TableRow) objectRef.element).addView(multipleSelectionSectionOptionView);
                    i3++;
                    if (i3 == 2) {
                        TableRow tableRow2 = new TableRow(getContext());
                        tableRow2.setLayoutParams(new TableRow.LayoutParams(2));
                        objectRef.element = tableRow2;
                        this.tableLayout.addView(tableRow2);
                    }
                }
            }
            return;
        }
    }

    @Override // pq.m
    public void a(String subtitle) {
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        this.collapsibleHeader.H(subtitle);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // pq.m
    public void b(a state) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof a.b) {
            this.nextButton.setEnabled(true);
            this.nextButton.setText(((a.b) state).getText());
        } else {
            if (!(state instanceof a.C0108a)) {
                throw new NoWhenBranchMatchedException();
            }
            this.nextButton.setEnabled(false);
            this.nextButton.setText(((a.C0108a) state).getText());
        }
    }

    @Override // pq.m
    public void d() {
        gq.m.r(this.headerDivider);
    }

    public final void f(final b model, List<SelectableOptionWrapper> selectableOptions, final l listener, float zLayer, String nextCta) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(selectableOptions, "selectableOptions");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(nextCta, "nextCta");
        this.collapsibleHeader.setElevation(zLayer);
        this.contentLayout.setElevation(zLayer);
        this.nextButtonLayout.setElevation(zLayer);
        this.dividerLayout.setElevation(zLayer + 1);
        this.header.setText(model.getTitle());
        m(model.getId(), selectableOptions, listener);
        Button button = this.nextButton;
        button.setText(nextCta);
        button.setOnClickListener(new View.OnClickListener() { // from class: pq.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MultipleSelectionSectionView.g(listener, model, this, view);
            }
        });
        zq.a.a(this.inlineMessage, model.getInlineMessage());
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

    public void k(CheckInCollapsibleSectionHeader.SummaryModel model, CheckInCollapsibleSectionHeader.b listener) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.collapsibleHeader.n(model, listener);
    }
}
