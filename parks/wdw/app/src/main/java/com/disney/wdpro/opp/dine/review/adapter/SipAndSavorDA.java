package com.disney.wdpro.opp.dine.review.adapter;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.review.model.SipAndSavorRecyclerModel;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00142\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0015\u0014\u0016\u0017B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/SipAndSavorDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/review/adapter/SipAndSavorDA$ViewHolder;", "Lcom/disney/wdpro/opp/dine/review/model/SipAndSavorRecyclerModel;", "Lcom/disney/wdpro/opp/dine/review/adapter/SipAndSavorDA$ActionListener;", "learMoreAction", "<init>", "(Lcom/disney/wdpro/opp/dine/review/adapter/SipAndSavorDA$ActionListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/review/adapter/SipAndSavorDA$ViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/review/adapter/SipAndSavorDA$ViewHolder;Lcom/disney/wdpro/opp/dine/review/model/SipAndSavorRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/review/adapter/SipAndSavorDA$ActionListener;", "getLearMoreAction", "()Lcom/disney/wdpro/opp/dine/review/adapter/SipAndSavorDA$ActionListener;", "Companion", "ViewHolder", "ActionListener", "SipAndSavorSpan", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SipAndSavorDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, SipAndSavorRecyclerModel> {
    public static final int VIEW_TYPE = 2041;

    @NotNull
    private final ActionListener learMoreAction;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/SipAndSavorDA$ActionListener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onLearnMoreLinkClicked", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onApplySipAndSavorCardClicked", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionListener {
        void onApplySipAndSavorCardClicked();

        void onLearnMoreLinkClicked();
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/SipAndSavorDA$SipAndSavorSpan;", "Landroid/text/style/ClickableSpan;", "context", "Landroid/content/Context;", "clickCallBack", "Lkotlin/Function0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Lcom/disney/wdpro/opp/dine/review/adapter/SipAndSavorDA;Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "getContext", "()Landroid/content/Context;", "getClickCallBack", "()Lkotlin/jvm/functions/Function0;", "typefaceB2", "Landroid/graphics/Typeface;", "kotlin.jvm.PlatformType", "onClick", "widget", "Landroid/view/View;", "updateDrawState", "textPaint", "Landroid/text/TextPaint;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class SipAndSavorSpan extends ClickableSpan {

        @NotNull
        private final Function0<Unit> clickCallBack;

        @NotNull
        private final Context context;
        final /* synthetic */ SipAndSavorDA this$0;
        private final Typeface typefaceB2;

        public SipAndSavorSpan(@NotNull SipAndSavorDA sipAndSavorDA, @NotNull Context context, Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(function0, "clickCallBack");
            this.this$0 = sipAndSavorDA;
            this.context = context;
            this.clickCallBack = function0;
            this.typefaceB2 = com.disney.wdpro.support.font.a.e(context);
        }

        @NotNull
        public final Function0<Unit> getClickCallBack() {
            return this.clickCallBack;
        }

        @NotNull
        public final Context getContext() {
            return this.context;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NotNull View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            this.clickCallBack.invoke();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NotNull TextPaint textPaint) {
            Intrinsics.checkNotNullParameter(textPaint, "textPaint");
            textPaint.setUnderlineText(false);
            textPaint.setTypeface(this.typefaceB2);
            textPaint.setTextSize(this.context.getResources().getDimension(R.dimen.font_size_B2));
            textPaint.setColor(androidx.core.content.a.getColor(this.context, R.color.sb_AB));
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0015\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u001c\u0010\u0018\u001a\n \u0014*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0010R\u001c\u0010\u0019\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u0018\u0010\u001c\u001a\u00060\u001aR\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/SipAndSavorDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "view", "<init>", "(Lcom/disney/wdpro/opp/dine/review/adapter/SipAndSavorDA;Landroid/view/View;)V", "Lcom/disney/wdpro/opp/dine/review/model/SipAndSavorRecyclerModel;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/review/model/SipAndSavorRecyclerModel;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "charSequence", "setAccessibilityContent", "(Ljava/lang/CharSequence;)V", "setAccessibilityToHeader", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "sipAndSavorHeader", "Landroid/widget/TextView;", "sipAndSavorCta", "backgroundHeader", "sipAndSavorContentView", "Lcom/disney/wdpro/opp/dine/review/adapter/SipAndSavorDA$SipAndSavorSpan;", "Lcom/disney/wdpro/opp/dine/review/adapter/SipAndSavorDA;", "learMoreClickableSpan", "Lcom/disney/wdpro/opp/dine/review/adapter/SipAndSavorDA$SipAndSavorSpan;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 {
        private final View backgroundHeader;

        @NotNull
        private final SipAndSavorSpan learMoreClickableSpan;
        private final TextView sipAndSavorContentView;
        private final TextView sipAndSavorCta;
        private final TextView sipAndSavorHeader;
        final /* synthetic */ SipAndSavorDA this$0;

        @NotNull
        private final View view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull final SipAndSavorDA sipAndSavorDA, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = sipAndSavorDA;
            this.view = view;
            this.sipAndSavorHeader = (TextView) view.findViewById(R.id.opp_dine_sip_and_savor_header);
            this.sipAndSavorCta = (TextView) view.findViewById(R.id.opp_dine_sip_and_savor_button);
            this.backgroundHeader = view.findViewById(R.id.view_sip_and_savor_background);
            TextView textView = (TextView) view.findViewById(R.id.opp_dine_sip_and_savor_content_text);
            if (textView.getLinksClickable()) {
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            }
            textView.setHighlightColor(androidx.core.content.a.getColor(view.getContext(), R.color.sb_SB));
            this.sipAndSavorContentView = textView;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.learMoreClickableSpan = new SipAndSavorSpan(sipAndSavorDA, context, new Function0() { // from class: com.disney.wdpro.opp.dine.review.adapter.i
                public final Object invoke() {
                    return SipAndSavorDA.ViewHolder.learMoreClickableSpan$lambda$0(sipAndSavorDA);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(SipAndSavorDA sipAndSavorDA, View view) {
            sipAndSavorDA.getLearMoreAction().onApplySipAndSavorCardClicked();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit learMoreClickableSpan$lambda$0(SipAndSavorDA sipAndSavorDA) {
            sipAndSavorDA.getLearMoreAction().onLearnMoreLinkClicked();
            return Unit.INSTANCE;
        }

        public final void bind(@NotNull SipAndSavorRecyclerModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            final SipAndSavorDA sipAndSavorDA = this.this$0;
            this.sipAndSavorHeader.setText(model.getHeaderText());
            this.sipAndSavorCta.setText(model.getCtaText());
            this.sipAndSavorCta.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.review.adapter.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SipAndSavorDA.ViewHolder.bind$lambda$0$0(sipAndSavorDA, view);
                }
            });
            TextView textView = this.sipAndSavorContentView;
            SpannableString spannableString = new SpannableString(model.getContentText() + " " + model.getLearnMoreText());
            spannableString.setSpan(this.learMoreClickableSpan, model.getContentText().length() + 1, spannableString.length(), 33);
            textView.setText(spannableString);
        }

        @NotNull
        public final View getView() {
            return this.view;
        }

        public final void setAccessibilityContent(@Nullable CharSequence charSequence) {
            this.sipAndSavorContentView.setContentDescription(charSequence);
        }

        public final void setAccessibilityToHeader(@Nullable CharSequence charSequence) {
            this.backgroundHeader.setContentDescription(charSequence);
        }
    }

    public SipAndSavorDA(@NotNull ActionListener actionListener) {
        Intrinsics.checkNotNullParameter(actionListener, "learMoreAction");
        this.learMoreAction = actionListener;
    }

    @NotNull
    public final ActionListener getLearMoreAction() {
        return this.learMoreAction;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, ViewExtensionKt.inflate(parent, R.layout.opp_dine_sip_and_savor, false));
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull SipAndSavorRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
