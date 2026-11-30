package com.disney.wdpro.commerce.admissionsoverview.ui.delegates;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commerce.admissionsoverview.R;
import com.disney.wdpro.commerce.admissionsoverview.ui.linkhelper.RichTextView;
import com.disney.wdpro.commerce.admissionsoverview.ui.model.AuthenticationCTAItem;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.google.common.base.y;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u001b\u001c\u001dB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\u00020\u00142\n\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AuthenticationCTADelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AuthenticationCTADelegateAdapter$AffiliationViewHolder;", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AuthenticationCTAItem;", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AuthenticationCTADelegateAdapter$AuthenticationListener;", "authenticationListener", "<init>", "(Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AuthenticationCTADelegateAdapter$AuthenticationListener;)V", "", "residentMessage", "ctaMessage", "Landroid/text/Spannable;", "createSpannableString", "(Ljava/lang/String;Ljava/lang/String;)Landroid/text/Spannable;", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AuthenticationCTADelegateAdapter$AffiliationViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AuthenticationCTADelegateAdapter$AffiliationViewHolder;Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AuthenticationCTAItem;)V", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AuthenticationCTADelegateAdapter$AuthenticationListener;", "Landroid/text/style/ClickableSpan;", "clickableSpan", "Landroid/text/style/ClickableSpan;", "AffiliationCTAClickableSpan", "AffiliationViewHolder", "AuthenticationListener", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AuthenticationCTADelegateAdapter implements c<AffiliationViewHolder, AuthenticationCTAItem> {

    @NotNull
    private final AuthenticationListener authenticationListener;

    @Nullable
    private ClickableSpan clickableSpan;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AuthenticationCTADelegateAdapter$AffiliationCTAClickableSpan;", "Landroid/text/style/ClickableSpan;", "context", "Landroid/content/Context;", "<init>", "(Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AuthenticationCTADelegateAdapter;Landroid/content/Context;)V", "onClick", "", "widget", "Landroid/view/View;", "updateDrawState", "textPaint", "Landroid/text/TextPaint;", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class AffiliationCTAClickableSpan extends ClickableSpan {

        @NotNull
        private final Context context;
        final /* synthetic */ AuthenticationCTADelegateAdapter this$0;

        public AffiliationCTAClickableSpan(@NotNull AuthenticationCTADelegateAdapter authenticationCTADelegateAdapter, Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = authenticationCTADelegateAdapter;
            this.context = context;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NotNull View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            this.this$0.authenticationListener.navigateToAuthentication();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NotNull TextPaint textPaint) {
            Intrinsics.checkNotNullParameter(textPaint, "textPaint");
            super.updateDrawState(textPaint);
            textPaint.setUnderlineText(false);
            textPaint.setColor(this.context.getResources().getColor(R.color.disney_blue));
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AuthenticationCTADelegateAdapter$AffiliationViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AuthenticationCTADelegateAdapter;Landroid/view/ViewGroup;)V", "Landroid/widget/ImageView;", "authenticationIcon", "Landroid/widget/ImageView;", "getAuthenticationIcon", "()Landroid/widget/ImageView;", "setAuthenticationIcon", "(Landroid/widget/ImageView;)V", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/linkhelper/RichTextView;", "authenticationMessage", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/linkhelper/RichTextView;", "getAuthenticationMessage", "()Lcom/disney/wdpro/commerce/admissionsoverview/ui/linkhelper/RichTextView;", "setAuthenticationMessage", "(Lcom/disney/wdpro/commerce/admissionsoverview/ui/linkhelper/RichTextView;)V", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class AffiliationViewHolder extends RecyclerView.g0 {

        @NotNull
        private ImageView authenticationIcon;

        @NotNull
        private RichTextView authenticationMessage;
        final /* synthetic */ AuthenticationCTADelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AffiliationViewHolder(@NotNull AuthenticationCTADelegateAdapter authenticationCTADelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.admission_overview_item_authentication_cta, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = authenticationCTADelegateAdapter;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.ao_authentication_affiliation_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.authenticationIcon = (ImageView) viewFindViewById;
            Object objFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.ao_authentication_affiliation_message);
            Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
            this.authenticationMessage = (RichTextView) objFindViewById;
        }

        @NotNull
        public final ImageView getAuthenticationIcon() {
            return this.authenticationIcon;
        }

        @NotNull
        public final RichTextView getAuthenticationMessage() {
            return this.authenticationMessage;
        }

        public final void setAuthenticationIcon(@NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(imageView, "<set-?>");
            this.authenticationIcon = imageView;
        }

        public final void setAuthenticationMessage(@NotNull RichTextView richTextView) {
            Intrinsics.checkNotNullParameter(richTextView, "<set-?>");
            this.authenticationMessage = richTextView;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/delegates/AuthenticationCTADelegateAdapter$AuthenticationListener;", "", "navigateToAuthentication", "", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface AuthenticationListener {
        void navigateToAuthentication();
    }

    public AuthenticationCTADelegateAdapter(@NotNull AuthenticationListener authenticationListener) {
        Intrinsics.checkNotNullParameter(authenticationListener, "authenticationListener");
        this.authenticationListener = authenticationListener;
    }

    private final Spannable createSpannableString(String residentMessage, String ctaMessage) {
        if (residentMessage == null || ctaMessage == null) {
            throw new NullPointerException(y.c("resident message or cta message cannot be null", new Object[0]));
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(residentMessage, Arrays.copyOf(new Object[]{ctaMessage}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        SpannableString spannableString = new SpannableString(str);
        int length = spannableString.length() - ctaMessage.length();
        spannableString.setSpan(this.clickableSpan, length >= 0 ? length : 0, spannableString.length(), 33);
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(AuthenticationCTADelegateAdapter authenticationCTADelegateAdapter, View view) {
        authenticationCTADelegateAdapter.authenticationListener.navigateToAuthentication();
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public AffiliationViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.clickableSpan = new AffiliationCTAClickableSpan(this, context);
        return new AffiliationViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull AffiliationViewHolder holder, @NotNull AuthenticationCTAItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getAuthenticationIcon().setImageResource(item.getAffiliationIcon());
        holder.getAuthenticationMessage().setText(createSpannableString(item.getAffiliationResidence(), item.getAuthenticationCTA()), TextView.BufferType.SPANNABLE);
        holder.getAuthenticationMessage().setMovementMethod(LinkMovementMethod.getInstance());
        if (com.disney.wdpro.support.util.b.u(((RecyclerView.g0) holder).itemView.getContext()).w()) {
            ((RecyclerView.g0) holder).itemView.setFocusable(true);
            ((RecyclerView.g0) holder).itemView.setClickable(true);
            ((RecyclerView.g0) holder).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.commerce.admissionsoverview.ui.delegates.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AuthenticationCTADelegateAdapter.onBindViewHolder$lambda$0(this.a, view);
                }
            });
            holder.getAuthenticationMessage().setFocusable(false);
            holder.getAuthenticationMessage().setClickable(false);
        }
    }
}
