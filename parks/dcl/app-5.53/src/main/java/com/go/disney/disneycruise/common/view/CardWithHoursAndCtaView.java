package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.R;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.BlankSpaceDelegate;
import com.go.disney.disneycruise.common.adapter.DiningRotationTimeTextDA;
import com.go.disney.disneycruise.common.adapter.DiningRotationTimeTextRM;
import com.go.disney.disneycruise.common.adapter.OperatingHoursTextRM;
import com.go.disney.disneycruise.common.adapter.TimeTextAdapter;
import com.go.disney.disneycruise.common.adapter.TimeTextRM;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CardWithHoursAndCtaView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001PB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0014\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u0010J\u0015\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\"\u001a\u00020\u000e2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u000e0\u001f¢\u0006\u0004\b\"\u0010#R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010\u0015R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010,R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00104R\"\u00105\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u0010\u001eR(\u00109\u001a\u0004\u0018\u00010\n2\b\u00108\u001a\u0004\u0018\u00010\n8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b9\u0010,\"\u0004\b:\u0010\u0010R*\u0010;\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R*\u0010A\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010<\u001a\u0004\bB\u0010>\"\u0004\bC\u0010@R\u0014\u0010E\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010H\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010K\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010M\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010/R\u0014\u0010O\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bN\u0010\f¨\u0006Q"}, d2 = {"Lcom/go/disney/disneycruise/common/view/CardWithHoursAndCtaView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "generateContentDescription", "()Ljava/lang/String;", "title", "", "setTitle", "(Ljava/lang/String;)V", "", "Lcom/go/disney/disneycruise/common/adapter/TimeTextRM;", "times", "setTimesArray", "(Ljava/util/List;)V", "Lcom/go/disney/disneycruise/common/view/CardWithHoursAndCtaView$CardWithHoursAndCtaViewListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setCardWithHoursAndCtaViewListener", "(Lcom/go/disney/disneycruise/common/view/CardWithHoursAndCtaView$CardWithHoursAndCtaViewListener;)V", "setTitleCTA", "", "isHidden", "hideMenuCTA", "(Z)V", "Lkotlin/Function1;", "Landroid/view/View;", "actionsListener", "setOnMenuCTAClick", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/go/disney/disneycruise/common/view/CardWithHoursAndCtaView$CardWithHoursAndCtaViewListener;", "Lcom/go/disney/disneycruise/common/adapter/TimeTextAdapter;", "timeTextAdapter", "Lcom/go/disney/disneycruise/common/adapter/TimeTextAdapter;", "Ljava/util/List;", "getTimes", "()Ljava/util/List;", "setTimes", "Ljava/lang/String;", "Landroidx/cardview/widget/CardView;", "rootCardView", "Landroidx/cardview/widget/CardView;", "getRootCardView", "()Landroidx/cardview/widget/CardView;", "setRootCardView", "(Landroidx/cardview/widget/CardView;)V", "Z", "isPreAssignedSeating", "()Z", "setPreAssignedSeating", "value", "viewMenuButtonContentDescription", "setViewMenuButtonContentDescription", "viewMenuCtaAccessibilityState", "I", "getViewMenuCtaAccessibilityState", "()I", "setViewMenuCtaAccessibilityState", "(I)V", "timeTextRecyclerViewAccessibilityState", "getTimeTextRecyclerViewAccessibilityState", "setTimeTextRecyclerViewAccessibilityState", "Lcom/go/disney/disneycruise/common/view/RoundedButton;", "viewMenuCta", "Lcom/go/disney/disneycruise/common/view/RoundedButton;", "Landroidx/recyclerview/widget/RecyclerView;", "timeTextRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/widget/TextView;", "titleTextView", "Landroid/widget/TextView;", "root", "getAccessibilityCopy", "accessibilityCopy", "CardWithHoursAndCtaViewListener", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nCardWithHoursAndCtaView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardWithHoursAndCtaView.kt\ncom/go/disney/disneycruise/common/view/CardWithHoursAndCtaView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,202:1\n1#2:203\n1872#3,3:204\n1863#3,2:207\n*S KotlinDebug\n*F\n+ 1 CardWithHoursAndCtaView.kt\ncom/go/disney/disneycruise/common/view/CardWithHoursAndCtaView\n*L\n122#1:204,3\n183#1:207,2\n*E\n"})
public final class CardWithHoursAndCtaView extends ConstraintLayout {
    private boolean isHidden;
    private boolean isPreAssignedSeating;
    private CardWithHoursAndCtaViewListener listener;
    private final CardView root;
    private CardView rootCardView;
    private TimeTextAdapter timeTextAdapter;
    private final RecyclerView timeTextRecyclerView;
    private int timeTextRecyclerViewAccessibilityState;
    private List<? extends TimeTextRM> times;
    private String title;
    private final TextView titleTextView;
    private String viewMenuButtonContentDescription;
    private final RoundedButton viewMenuCta;
    private int viewMenuCtaAccessibilityState;

    /* JADX INFO: compiled from: CardWithHoursAndCtaView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/common/view/CardWithHoursAndCtaView$CardWithHoursAndCtaViewListener;", "", "navigateToLearnMore", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface CardWithHoursAndCtaViewListener {
        void navigateToLearnMore();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CardWithHoursAndCtaView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CardWithHoursAndCtaView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public CardWithHoursAndCtaView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.times = CollectionsKt.emptyList();
        this.viewMenuCtaAccessibilityState = 2;
        this.timeTextRecyclerViewAccessibilityState = 1;
        LayoutInflater.from(context).inflate(R$layout.view_card_with_hours_and_cta, (ViewGroup) this, true);
        this.viewMenuCta = (RoundedButton) findViewById(R$id.viewMenuCta);
        RecyclerView recyclerViewFindViewById = findViewById(R$id.timeTextRecyclerView);
        this.timeTextRecyclerView = recyclerViewFindViewById;
        this.titleTextView = (TextView) findViewById(R$id.titleTextView);
        CardView cardViewFindViewById = findViewById(R$id.root);
        this.root = cardViewFindViewById;
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(context));
        TimeTextAdapter timeTextAdapter = new TimeTextAdapter(new DiningRotationTimeTextDA.DiningRotationTimeTextDAListener() { // from class: com.go.disney.disneycruise.common.view.CardWithHoursAndCtaView.1
            @Override // com.go.disney.disneycruise.common.adapter.DiningRotationTimeTextDA.DiningRotationTimeTextDAListener
            public void navigateToLearnMore() {
                CardWithHoursAndCtaViewListener cardWithHoursAndCtaViewListener = CardWithHoursAndCtaView.this.listener;
                if (cardWithHoursAndCtaViewListener != null) {
                    cardWithHoursAndCtaViewListener.navigateToLearnMore();
                }
            }
        });
        this.timeTextAdapter = timeTextAdapter;
        recyclerViewFindViewById.setAdapter(timeTextAdapter);
        this.rootCardView = cardViewFindViewById;
    }

    public final List<TimeTextRM> getTimes() {
        return this.times;
    }

    public final void setTimes(List<? extends TimeTextRM> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.times = list;
    }

    private final String getAccessibilityCopy() {
        return generateContentDescription();
    }

    public final CardView getRootCardView() {
        return this.rootCardView;
    }

    public final void setRootCardView(CardView cardView) {
        Intrinsics.checkNotNullParameter(cardView, "<set-?>");
        this.rootCardView = cardView;
    }

    public final void setPreAssignedSeating(boolean z) {
        this.isPreAssignedSeating = z;
    }

    private final void setViewMenuButtonContentDescription(String str) {
        this.viewMenuButtonContentDescription = str;
        AppCompatButton appCompatButton = this.viewMenuCta;
        if (appCompatButton == null || str == null) {
            return;
        }
        appCompatButton.setContentDescription(str);
    }

    public final int getViewMenuCtaAccessibilityState() {
        return this.viewMenuCtaAccessibilityState;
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
    public final void setViewMenuCtaAccessibilityState(int i) {
        this.viewMenuCtaAccessibilityState = i;
        AppCompatButton appCompatButton = this.viewMenuCta;
        if (appCompatButton != null) {
            if (i == 1 || i == 2) {
                appCompatButton.setImportantForAccessibility(i);
            } else {
                appCompatButton.setImportantForAccessibility(2);
            }
        }
    }

    public final int getTimeTextRecyclerViewAccessibilityState() {
        return this.timeTextRecyclerViewAccessibilityState;
    }

    public final void setTimeTextRecyclerViewAccessibilityState(int i) {
        this.timeTextRecyclerViewAccessibilityState = i;
        RecyclerView recyclerView = this.timeTextRecyclerView;
        if (recyclerView != null) {
            if (i == 1 || i == 2) {
                recyclerView.setImportantForAccessibility(i);
            } else {
                recyclerView.setImportantForAccessibility(1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        this.titleTextView.setText(title);
        setViewMenuButtonContentDescription(getResources().getString(R$string.accessibility_view_menu_cta_event, title));
    }

    public final void setTimesArray(List<? extends TimeTextRM> times) {
        TimeTextAdapter timeTextAdapter;
        List items;
        List items2;
        List items3;
        Intrinsics.checkNotNullParameter(times, "times");
        this.times = times;
        TimeTextAdapter timeTextAdapter2 = this.timeTextAdapter;
        if (timeTextAdapter2 != null && (items3 = timeTextAdapter2.getItems()) != null) {
            items3.clear();
        }
        int i = 0;
        for (Object obj : times) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TimeTextRM timeTextRM = (TimeTextRM) obj;
            TimeTextAdapter timeTextAdapter3 = this.timeTextAdapter;
            if (timeTextAdapter3 != null && (items2 = timeTextAdapter3.getItems()) != null) {
                items2.add(timeTextRM);
            }
            if (i < times.size() - 1 && (timeTextAdapter = this.timeTextAdapter) != null && (items = timeTextAdapter.getItems()) != null) {
                items.add(new BlankSpaceDelegate.Dimension(Integer.valueOf(R.dimen.margin_small), null, 2, null));
            }
            i = i2;
        }
        TimeTextAdapter timeTextAdapter4 = this.timeTextAdapter;
        if (timeTextAdapter4 != null) {
            timeTextAdapter4.notifyDataSetChanged();
        }
    }

    public final void setCardWithHoursAndCtaViewListener(CardWithHoursAndCtaViewListener listener) {
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.listener = listener;
    }

    public final void setTitleCTA(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.viewMenuCta.setText(title);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void hideMenuCTA(boolean isHidden) {
        this.isHidden = isHidden;
        if (isHidden) {
            this.viewMenuCta.setVisibility(8);
        } else {
            this.viewMenuCta.setVisibility(0);
        }
        if (!this.isPreAssignedSeating) {
            this.rootCardView.setContentDescription(generateContentDescription());
        } else {
            this.rootCardView.setContentDescription(getResources().getString(R$string.accessibility_menu_reserved_dining_time, this.titleTextView.getText()));
        }
    }

    public final void setOnMenuCTAClick(final Function1<? super View, Unit> actionsListener) {
        Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
        this.viewMenuCta.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.view.CardWithHoursAndCtaView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                actionsListener.invoke(view);
            }
        });
        if (!this.isHidden && !this.isPreAssignedSeating) {
            this.root.setClickable(true);
            this.root.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.view.CardWithHoursAndCtaView$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    actionsListener.invoke(view);
                }
            });
        } else {
            this.root.setOnClickListener(null);
            this.root.setClickable(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String generateContentDescription() {
        StringBuilder sb = new StringBuilder();
        String str = this.title;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("title");
            str = null;
        }
        sb.append(str);
        String string = this.viewMenuCta.getVisibility() == 0 ? getContext().getString(R$string.accessibility_menu_details_cta_name) : ".";
        Intrinsics.checkNotNull(string);
        for (TimeTextRM timeTextRM : this.times) {
            if (timeTextRM instanceof OperatingHoursTextRM) {
                sb.append(getContext().getString(R$string.accessibility_meal_type_time_event, timeTextRM.getValue(), ((OperatingHoursTextRM) timeTextRM).getEndTime()));
            } else if (timeTextRM instanceof DiningRotationTimeTextRM) {
                sb.append(getContext().getResources().getString(R$string.accessibility_meal_type_seating_time_event, ((DiningRotationTimeTextRM) timeTextRM).getLabel(), timeTextRM.getValue()));
            }
        }
        sb.append(string);
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }
}
