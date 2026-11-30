package com.disney.wdpro.eservices_ui.folio.detail.adapter.view;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.core.view.a;
import androidx.core.view.r0;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.folio.R;
import com.disney.wdpro.eservices_ui.folio.detail.adapter.FolioAdapter;
import com.disney.wdpro.eservices_ui.folio.detail.listener.DisclaimerListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/view/FooterViewModel;", "Lcom/disney/wdpro/commons/adapter/g;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/eservices_ui/folio/detail/listener/DisclaimerListener;", "disclaimerListener", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/folio/detail/listener/DisclaimerListener;)V", "Landroid/text/SpannableString;", "getContactUsInfo", "()Landroid/text/SpannableString;", "Landroid/view/View;", "disclaimerView", "", "setAccessibilityDelegate", "(Landroid/view/View;)V", "", "getViewType", "()I", "Landroid/content/Context;", "Lcom/disney/wdpro/eservices_ui/folio/detail/listener/DisclaimerListener;", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FooterViewModel implements g {

    @NotNull
    private final Context context;

    @Nullable
    private final DisclaimerListener disclaimerListener;

    public FooterViewModel(@NotNull Context context, @Nullable DisclaimerListener disclaimerListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.disclaimerListener = disclaimerListener;
    }

    @NotNull
    public final SpannableString getContactUsInfo() {
        String strAsEServicesGlueText = GlueTextUtilKt.asEServicesGlueText(this.context.getString(R.string.folio_contact_us));
        SpannableString spannableString = new SpannableString(strAsEServicesGlueText);
        final String strAsEServicesGlueText2 = GlueTextUtilKt.asEServicesGlueText(this.context.getString(R.string.folio_contact_phone));
        ClickableSpan clickableSpan = new ClickableSpan() { // from class: com.disney.wdpro.eservices_ui.folio.detail.adapter.view.FooterViewModel$getContactUsInfo$phoneNumberClick$1
            @Override // android.text.style.ClickableSpan
            public void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                DisclaimerListener disclaimerListener = this.this$0.disclaimerListener;
                if (disclaimerListener != null) {
                    String str = strAsEServicesGlueText2;
                    if (str.length() > 0) {
                        disclaimerListener.onPhoneNumberClicked(str);
                    }
                }
            }
        };
        int iIndexOf$default = StringsKt.indexOf$default(strAsEServicesGlueText, strAsEServicesGlueText2, 0, false, 6, (Object) null);
        if (iIndexOf$default < 0) {
            return spannableString;
        }
        spannableString.setSpan(clickableSpan, iIndexOf$default, strAsEServicesGlueText2.length() + iIndexOf$default, 33);
        return spannableString;
    }

    public int getViewType() {
        return FolioAdapter.FOOTER_VIEW_TYPE;
    }

    public final void setAccessibilityDelegate(@NotNull View disclaimerView) {
        Intrinsics.checkNotNullParameter(disclaimerView, "disclaimerView");
        r0.n0(disclaimerView, new a() { // from class: com.disney.wdpro.eservices_ui.folio.detail.adapter.view.FooterViewModel$setAccessibilityDelegate$delegateCompat$1
            public boolean performAccessibilityAction(View host, int action, Bundle args) {
                Intrinsics.checkNotNullParameter(host, "host");
                if (action != 16) {
                    return super.performAccessibilityAction(host, action, args);
                }
                DisclaimerListener disclaimerListener = this.this$0.disclaimerListener;
                if (disclaimerListener == null) {
                    return true;
                }
                disclaimerListener.onPhoneNumberClicked(GlueTextUtilKt.asEServicesGlueText(this.this$0.context.getString(R.string.folio_contact_phone)));
                return true;
            }
        });
    }
}
