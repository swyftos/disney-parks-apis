package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$styleable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.AccordionViewState;
import com.go.disney.disneycruise.common.model.Collapsed;
import com.go.disney.disneycruise.common.model.Expanded;
import com.go.disney.disneycruise.widget.AccordionViewStateListener;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AccordionView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001fR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010 R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010!R4\u0010#\u001a\u0004\u0018\u00010\u00152\b\u0010\"\u001a\u0004\u0018\u00010\u00158\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0004\b#\u0010$\u0012\u0004\b(\u0010\u001a\u001a\u0004\b%\u0010&\"\u0004\b'\u0010\u0018R.\u0010)\u001a\u0004\u0018\u00010\u00152\b\u0010\"\u001a\u0004\u0018\u00010\u00158\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&\"\u0004\b+\u0010\u0018R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00065"}, d2 = {"Lcom/go/disney/disneycruise/common/view/AccordionView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "", "readAttributes", "(Landroid/util/AttributeSet;I)V", "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", "hyperlinkClickListener", "setHyperLinkClickListener", "(Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;)V", "Lcom/go/disney/disneycruise/widget/AccordionViewStateListener;", "accordionViewStateListener", "setAccordionViewStateListener", "(Lcom/go/disney/disneycruise/widget/AccordionViewStateListener;)V", "", "titleContentDescription", "setTitleContentDescription", "(Ljava/lang/String;)V", "registerMotionLayoutListener", "()V", "Lcom/go/disney/disneycruise/common/model/AccordionViewState;", "accordionViewState", "render", "(Lcom/go/disney/disneycruise/common/model/AccordionViewState;)V", "Lcom/go/disney/disneycruise/common/model/AccordionViewState;", "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", "Lcom/go/disney/disneycruise/widget/AccordionViewStateListener;", "value", "titleText", "Ljava/lang/String;", "getTitleText", "()Ljava/lang/String;", "setTitleText", "getTitleText$annotations", "messageText", "getMessageText", "setMessageText", "Landroid/widget/TextView;", "title_view", "Landroid/widget/TextView;", "Lcom/go/disney/disneycruise/common/view/RichTextView;", "rich_text_view", "Lcom/go/disney/disneycruise/common/view/RichTextView;", "Landroidx/constraintlayout/motion/widget/MotionLayout;", "motion_layout", "Landroidx/constraintlayout/motion/widget/MotionLayout;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nAccordionView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccordionView.kt\ncom/go/disney/disneycruise/common/view/AccordionView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,173:1\n1#2:174\n*E\n"})
public final class AccordionView extends ConstraintLayout {
    private AccordionViewState accordionViewState;
    private AccordionViewStateListener accordionViewStateListener;
    private OnHyperlinkClickListener hyperlinkClickListener;
    private String messageText;
    private final MotionLayout motion_layout;
    private final RichTextView rich_text_view;
    private String titleText;
    private final TextView title_view;

    public static /* synthetic */ void getTitleText$annotations() {
    }

    public final String getTitleText() {
        return this.titleText;
    }

    public final void setTitleText(String str) {
        int i;
        this.titleText = str;
        TextView textView = this.title_view;
        if (textView != null) {
            if (str != null) {
                if (textView != null) {
                    textView.setText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    public final String getMessageText() {
        return this.messageText;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, com.go.disney.disneycruise.common.view.RichTextView] */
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
    public final void setMessageText(String str) {
        int i;
        this.messageText = str;
        this.rich_text_view.setHyperLinkClickListener(this.hyperlinkClickListener);
        ?? r2 = this.rich_text_view;
        if (r2 != 0) {
            if (str != null) {
                if (r2 != 0) {
                    r2.setRichText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            r2.setVisibility(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AccordionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        LayoutInflater.from(getContext()).inflate(R$layout.view_accordion, (ViewGroup) this, true);
        this.title_view = (TextView) findViewById(R$id.title_view);
        this.rich_text_view = (RichTextView) findViewById(R$id.rich_text_view);
        this.motion_layout = findViewById(R$id.motion_layout);
        registerMotionLayoutListener();
        readAttributes(attributeSet, 0);
    }

    public final void setHyperLinkClickListener(OnHyperlinkClickListener hyperlinkClickListener) {
        this.hyperlinkClickListener = hyperlinkClickListener;
    }

    public final void setAccordionViewStateListener(AccordionViewStateListener accordionViewStateListener) {
        this.accordionViewStateListener = accordionViewStateListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void readAttributes(AttributeSet attrs, int defStyle) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R$styleable.AccordionView, defStyle, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        setTitleText(typedArrayObtainStyledAttributes.getString(R$styleable.AccordionView_AccordionViewTitleText));
        setMessageText(typedArrayObtainStyledAttributes.getString(R$styleable.AccordionView_AccordionViewSubtitleText));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setTitleContentDescription(String titleContentDescription) {
        Intrinsics.checkNotNullParameter(titleContentDescription, "titleContentDescription");
        this.title_view.setContentDescription(titleContentDescription);
    }

    public final void registerMotionLayoutListener() {
        this.motion_layout.setTransitionListener(new MotionLayout.TransitionListener() { // from class: com.go.disney.disneycruise.common.view.AccordionView.registerMotionLayoutListener.1
            public void onTransitionChange(MotionLayout motionLayout, int startId, int endId, float progress) {
            }

            public void onTransitionStarted(MotionLayout motionLayout, int startId, int endId) {
            }

            public void onTransitionTrigger(MotionLayout motionLayout, int triggerId, boolean positive, float progress) {
            }

            public void onTransitionCompleted(MotionLayout motionLayout, int currentId) {
                if (currentId == R$id.expanded) {
                    AccordionViewStateListener accordionViewStateListener = AccordionView.this.accordionViewStateListener;
                    if (accordionViewStateListener != null) {
                        AccordionViewState accordionViewState = AccordionView.this.accordionViewState;
                        String title = accordionViewState != null ? accordionViewState.getTitle() : null;
                        AccordionViewState accordionViewState2 = AccordionView.this.accordionViewState;
                        accordionViewStateListener.onToggle(new Expanded(title, accordionViewState2 != null ? accordionViewState2.getMessage() : null));
                        return;
                    }
                    return;
                }
                AccordionViewStateListener accordionViewStateListener2 = AccordionView.this.accordionViewStateListener;
                if (accordionViewStateListener2 != null) {
                    AccordionViewState accordionViewState3 = AccordionView.this.accordionViewState;
                    String title2 = accordionViewState3 != null ? accordionViewState3.getTitle() : null;
                    AccordionViewState accordionViewState4 = AccordionView.this.accordionViewState;
                    accordionViewStateListener2.onToggle(new Collapsed(title2, accordionViewState4 != null ? accordionViewState4.getMessage() : null));
                }
            }
        });
    }

    public final void render(AccordionViewState accordionViewState) {
        Intrinsics.checkNotNullParameter(accordionViewState, "accordionViewState");
        this.accordionViewState = accordionViewState;
        setTitleText(accordionViewState.getTitle());
        setMessageText(accordionViewState.getMessage());
    }
}
