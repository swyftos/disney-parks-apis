package co.ujet.android.common.util;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.style.ClickableSpan;
import android.view.View;
import co.ujet.android.UjetEventType;
import co.ujet.android.app.chat.LinkableElement;
import co.ujet.android.clean.presentation.deflectedevent.DeflectedEventManager;
import co.ujet.android.internal.Injection;
import co.ujet.android.internal.UjetEventNotificationManager;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"co/ujet/android/common/util/TextViewUtil$setClickableSpan$clickableSpan$1", "Landroid/text/style/ClickableSpan;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class TextViewUtil$setClickableSpan$clickableSpan$1 extends ClickableSpan {
    public final /* synthetic */ String a;
    public final /* synthetic */ LinkableElement b;

    public TextViewUtil$setClickableSpan$clickableSpan$1(String str, LinkableElement linkableElement) {
        this.a = str;
        this.b = linkableElement;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Intent intent;
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        String str = this.a;
        if (str != null && str.length() != 0) {
            Intrinsics.checkNotNullExpressionValue(context, "context");
            DeflectedEventManager deflectedEventManagerE = Injection.e(context);
            String str2 = this.b.b;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(MessagingConstants.ContentCard.UIKeys.TEXT);
                str2 = null;
            }
            deflectedEventManagerE.e(str2, this.a);
        }
        String str3 = this.b.b;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MessagingConstants.ContentCard.UIKeys.TEXT);
            str3 = null;
        }
        Injection.c();
        HashMap mapA = EventNotificationDataHelper.a(UjetEventType.MessageLinkClicked, str3);
        Intrinsics.checkNotNullExpressionValue(mapA, "generateLinkClickedEvent…MessageLinkClicked, link)");
        UjetEventNotificationManager.a(mapA);
        LinkableElement linkableElement = this.b;
        String str4 = linkableElement.b;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MessagingConstants.ContentCard.UIKeys.TEXT);
            str4 = null;
        }
        if (linkableElement.a == 2) {
            intent = new Intent("android.intent.action.SENDTO", Uri.fromParts("mailto", str4, null));
            intent.putExtra("android.intent.extra.TEXT", "");
        } else {
            intent = new Intent("android.intent.action.VIEW", Uri.parse(str4));
        }
        context.startActivity(intent);
    }
}
